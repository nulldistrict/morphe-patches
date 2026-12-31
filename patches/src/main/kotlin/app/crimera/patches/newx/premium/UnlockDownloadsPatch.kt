package app.crimera.patches.newx.premium

import app.crimera.patches.newx.misc.inlineactions.normalControlFlowSuccessors
import app.crimera.patches.newx.misc.inlineactions.reachableIndicesFrom
import app.crimera.patches.newx.models.resolveCurrentMethod
import app.crimera.patches.newx.utils.Constants.COMPATIBILITY_NEW_X
import app.crimera.bytecode.insertHook
import app.crimera.patches.common.requireExactlyOne
import app.crimera.patches.common.requireAtMostOne
import app.crimera.patches.common.OBJECT_MOVE_OPCODES
import app.crimera.patches.common.INTEGER_MOVE_OPCODES
import app.crimera.patches.common.scopedMatchAll
import app.morphe.patcher.Fingerprint
import app.morphe.patcher.Match
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.classDefByOrNull
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import app.morphe.patcher.util.getReference
import app.morphe.patcher.util.p0Register
import app.morphe.patcher.util.registersUsed
import com.android.tools.smali.dexlib2.util.MethodUtil
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.iface.Method
import com.android.tools.smali.dexlib2.iface.instruction.NarrowLiteralInstruction
import com.android.tools.smali.dexlib2.iface.instruction.OffsetInstruction
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.SwitchPayload
import com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import com.android.tools.smali.dexlib2.iface.reference.StringReference
import com.android.tools.smali.dexlib2.iface.reference.TypeReference

private fun Method.subscriptionCalls(): List<Int> =
    implementation!!.instructions.toList().mapIndexedNotNull { index, instruction ->
        val reference = instruction.getReference<MethodReference>()
        index.takeIf {
            reference?.definingClass?.startsWith("Lcom/x/subscriptions/") == true &&
                reference.returnType == "Z"
        }
    }

private fun MutableMethod.subscriptionResults(): List<Int> = subscriptionCalls().map { index ->
    if (instructions.getOrNull(index + 1)?.opcode != Opcode.MOVE_RESULT) {
        throw PatchException("NewX subscription invoke has no boolean result in $this at $index")
    }
    index + 1
}

// Plans contain original result indexes; no method is edited until capability validation succeeds.
private fun MutableMethod.forceSubscriptionFeatureResults(results: List<Int>) {
    results.sortedDescending().forEach { resultIndex ->
        val resultRegister = instructions[resultIndex].registersUsed[0]
        // The old insertion left every label on the instruction after move-result, so a branch
        // that reaches it directly keeps skipping the hook, exactly as before.
        insertHook(resultIndex + 1, relocateBranchTargets = false) {
            constInt(resultRegister, 1)
        }
    }
}

/** Small intraprocedural proof, scoped to the matched handler and its captured coroutine. */
private class DownloadFlow(
    val method: Method,
    selectedDispatchOnly: Boolean = false,
    hostParameterType: String? = null,
) {
    private val implementation = method.implementation
        ?: throw PatchException("NewX download proof method has no implementation: $method")
    val instructions = implementation.instructions.toList()
    private val offsets = instructions.runningFold(0) { offset, instruction -> offset + instruction.codeUnits }
    private val indexes = offsets.dropLast(1).withIndex().associate { it.value to it.index }
    val receiver = method.p0Register

    init {
        if ((AccessFlags.STATIC.isSet(method.accessFlags) &&
                (hostParameterType == null || method.parameterTypes.firstOrNull()?.toString() != hostParameterType)) ||
            (!selectedDispatchOnly && implementation.tryBlocks.isNotEmpty())
        ) {
            throw PatchException("Unsupported NewX download proof method: $method (static or exception edges)")
        }
    }

    fun target(index: Int): Int = indexes[offsets[index] + (instructions[index] as OffsetInstruction).codeOffset]
        ?: throw PatchException("Invalid NewX download branch in $method at $index")

    private val successors = method.normalControlFlowSuccessors()
        ?: throw PatchException("Unsupported NewX download control flow in $method")

    private val predecessors by lazy {
        Array(instructions.size) { mutableListOf<Int>() }.also { preds ->
            instructions.indices.forEach { index -> successors[index].forEach { preds[it].add(index) } }
        }
    }

    private val normalReachable by lazy {
        successors.reachableIndicesFrom(0)
            ?: throw PatchException("Invalid NewX download control flow in $method")
    }
    private var selectedReachable: Set<Int>? = null
    private val reachable: Set<Int> get() = selectedReachable ?: normalReachable
    val proofIndexes: Set<Int> get() = reachable

    private fun requireUnprotected(index: Int) {
        val offset = offsets[index]
        val overlapping = implementation.tryBlocks.filter { block ->
            offset >= block.startCodeAddress && offset < block.startCodeAddress + block.codeUnitCount ||
                block.exceptionHandlers.any { it.handlerCodeAddress == offset }
        }
        if (overlapping.isNotEmpty()) {
            throw PatchException(
                "NewX selected coroutine path overlaps exception region in $method at code-unit $offset: " +
                    overlapping.joinToString { "${it.startCodeAddress}..${it.startCodeAddress + it.codeUnitCount}" },
            )
        }
    }

    // Negative origins encode entry registers; nonnegative origins identify real definitions.
    fun origin(index: Int, register: Int): Int? {
        if (index !in reachable || register !in 0 until implementation.registerCount) return null
        val pending = mutableListOf(index to register)
        val visited = mutableSetOf<Pair<Int, Int>>()
        val origins = mutableSetOf<Int>()
        while (pending.isNotEmpty()) {
            val edge = pending.removeAt(pending.lastIndex)
            if (!visited.add(edge)) continue
            val (before, tracked) = edge
            if (before == 0) origins.add(-tracked - 1)
            for (previous in predecessors[before]) {
                if (previous !in reachable) continue
                val instruction = instructions[previous]
                val destination = (instruction as? OneRegisterInstruction)?.registerA
                // Both halves are definitions; a scalar/capture proof cannot use either half.
                if (instruction.opcode.setsWideRegister() &&
                    (destination == tracked || destination == tracked - 1)
                ) return null
                if (destination != tracked || !instruction.opcode.setsRegister()) {
                    pending.add(previous to tracked)
                    continue
                }
                when (instruction.opcode) {
                    in OBJECT_MOVE_OPCODES, in INTEGER_MOVE_OPCODES ->
                        pending.add(previous to (instruction as TwoRegisterInstruction).registerB)
                    Opcode.CHECK_CAST -> pending.add(previous to tracked)
                    else -> origins.add(previous)
                }
            }
        }
        return origins.singleOrNull()
    }

    fun literal(index: Int, register: Int): Int? = origin(index, register)?.takeIf { it >= 0 }
        ?.let { instructions[it] as? NarrowLiteralInstruction }?.narrowLiteral

    fun fieldOrigin(index: Int, register: Int): Pair<Int, FieldReference>? {
        val source = origin(index, register)?.takeIf { it >= 0 } ?: return null
        if (instructions[source].opcode !in setOf(Opcode.IGET_OBJECT, Opcode.IGET_BYTE, Opcode.IGET)) return null
        return instructions[source].getReference<FieldReference>()?.let { source to it }
    }

    fun readsReceiver(index: Int): Boolean =
        origin(index, (instructions[index] as TwoRegisterInstruction).registerB) == -receiver - 1

    fun selectedDispatch(field: FieldReference, value: Int): Set<Int> {
        var selected = false
        val pending = mutableListOf(0)
        val visited = mutableSetOf<Int>()
        while (pending.isNotEmpty()) {
            val index = pending.removeAt(pending.lastIndex)
            if (!visited.add(index)) continue
            requireUnprotected(index)
            val instruction = instructions[index]
            if (instruction.opcode in setOf(Opcode.PACKED_SWITCH, Opcode.SPARSE_SWITCH) &&
                fieldOrigin(index, (instruction as OneRegisterInstruction).registerA)?.let {
                    it.second.toString() == field.toString() && readsReceiver(it.first)
                } == true
            ) {
                selected = true
                val payload = instructions[target(index)] as SwitchPayload
                val case = requireAtMostOne(
                    "NewX captured coroutine dispatch $method selector=$value",
                    payload.switchElements.filter { it.key == value },
                )
                pending.add(if (case != null) indexes.getValue(offsets[index] + case.offset) else index + 1)
                continue
            }
            pending.addAll(successors[index])
        }
        if (!selected) {
            throw PatchException(
                "No captured discriminator dispatch in NewX coroutine $method (expected=$field selector=$value receiver=v$receiver)",
            )
        }
        selectedReachable = visited
        return visited
    }
}

private fun Method.hasDownloadString(value: String): Boolean = implementation?.instructions?.any {
    it.getReference<StringReference>()?.string == value
} == true

/**
 * Whether this method is the offline-save quota policy that returns its enum's `Allowed` member
 * the instant the resolved offline-premium checker is true.
 *
 * 12.54.3 relocated the quota policy out of the download coroutine's direct call path (it now
 * reaches it through a suspend adapter, a state flow and a metro provider), so proving the walk
 * from each handler is brittle. The two endpoint invariants the unlock actually relies on are
 * kept instead: the handler only gates on the resolved premium checkers (validated in the
 * resolvers), and the offline quota policy gates on the resolved offline-premium checker (here).
 * Forcing that checker true therefore makes the policy return `Allowed`, unlocking offline saves.
 */
private fun Method.gatesOfflineQuotaOn(offlinePremium: MethodReference): Boolean {
    if (!hasDownloadString("android_x_lite_offline_free_saves_enabled") ||
        !hasDownloadString("android_x_lite_offline_free_saves_limit")
    ) return false
    if (AccessFlags.STATIC.isSet(accessFlags)) return false
    if (implementation?.tryBlocks?.isNotEmpty() != false) return false
    val gates = subscriptionCalls()
    if (gates.size != 1) return false
    val flow = DownloadFlow(this)
    val instructions = flow.instructions
    val gate = gates.single()
    if (instructions[gate].getReference<MethodReference>()?.toString() != offlinePremium.toString()) return false
    if (instructions.getOrNull(gate + 1)?.opcode != Opcode.MOVE_RESULT) return false
    if (instructions.getOrNull(gate + 2)?.opcode != Opcode.IF_EQZ) return false
    if (flow.origin(gate + 2, (instructions[gate + 2] as OneRegisterInstruction).registerA) != gate + 1) return false
    val allowed = instructions.getOrNull(gate + 3)?.getReference<FieldReference>()
    val returned = instructions.getOrNull(gate + 4)
    if (instructions.getOrNull(gate + 3)?.opcode != Opcode.SGET_OBJECT ||
        allowed?.name != "Allowed" || allowed.type != returnType ||
        returned?.opcode != Opcode.RETURN_OBJECT ||
        flow.origin(gate + 4, (returned as OneRegisterInstruction).registerA) != gate + 3 ||
        flow.target(gate + 2) <= gate + 4
    ) return false
    return true
}

/** Confirms the resolved offline-premium checker is exactly the offline-save quota gate. */
private fun requireOfflineQuotaPolicy(offlinePremium: MethodReference) {
    val candidates =
        Fingerprint(
            strings =
                listOf(
                    "android_x_lite_offline_free_saves_enabled",
                    "android_x_lite_offline_free_saves_limit",
                ),
        ).matchAllOrNull().orEmpty().map { it.originalMethod }.distinctBy { it.toString() }
    val policies = candidates.filter { it.gatesOfflineQuotaOn(offlinePremium) }
    requireExactlyOne(
        "NewX offline-save quota premium policy gating $offlinePremium",
        policies,
    ) { it.toString() }
}

private fun resolveVideoDownloadSubscriptionResults(
    handler: MutableMethod,
    premium: MethodReference,
    offlinePremium: MethodReference,
): List<Int> {
    val results = handler.subscriptionResults()
    val references = results.map { handler.instructions[it - 1].getReference<MethodReference>()!!.toString() }
    val known = listOf(premium, offlinePremium).map(MethodReference::toString)
    if (references.any { it !in known }) throw PatchException("Unknown NewX video subscription gate in $handler: $references")
    requireExactlyOne("NewX video capability $premium in $handler", references.filter { it == premium.toString() })
    return results
}

private fun resolveTimelineDownloadSubscriptionResults(
    handler: MutableMethod,
    premium: MethodReference,
    offlinePremium: MethodReference,
): List<Int> {
    val results = handler.subscriptionResults()
    val references = results.map { handler.instructions[it - 1].getReference<MethodReference>()!!.toString() }
    val known = listOf(premium, offlinePremium).map(MethodReference::toString)
    if (references.any { it !in known }) throw PatchException("Unknown NewX timeline subscription gate in $handler: $references")
    requireExactlyOne("NewX timeline all-tier premium gate in $handler", references.filter { it == premium.toString() })
    return results
}

private fun forceBooleanResult(match: Match) {
    match.method.insertHook(0, relocateBranchTargets = false) {
        constInt(0, 1)
        returnValue(0)
    }
}

/** Forces every write of [field] in this constructor to `true`; returns the number of writes. */
private fun MutableMethod.forceBooleanFieldWrites(field: FieldReference): Int {
    val indexes = fieldWriteIndexes(field)
    for (index in indexes.sortedDescending()) {
        val iput = instructions[index]
        val register =
            (iput as? TwoRegisterInstruction)?.registerA
                ?: throw PatchException("NewX downloadable field write has an unexpected instruction shape: $iput")
        // Kotlin's serialization constructor branches straight onto the present-value write
        // (`if-nez mask, :cond` -> `iput-boolean p, this, field`). Relocate those labels onto the
        // hook: once R8 inlines the getter (12.50 image), this write is the only gate.
        insertHook(index, relocateBranchTargets = true) {
            constInt(register, 1)
        }
    }
    return indexes.size
}

private fun resolveMediaContentDownloadability(kind: NewXMediaContentKind): Pair<Match, MediaDownloadability> {
    val toString =
        requireExactlyOne(
            "NewX ${kind.label} media-content toString()",
            kind.toStringFingerprint.scopedMatchAll(),
        )
    return toString to resolveMediaDownloadability(toString.originalClassDef, toString.originalMethod)
}

private fun forceMediaClassDownloadable(
    toString: Match,
    target: MediaDownloadability,
) {
    val mutableClass = toString.classDef

    target.getter?.let { getter ->
        val mutableGetter =
            requireExactlyOne(
                "NewX downloadable accessor $getter",
                mutableClass.methods.filter { MethodUtil.methodSignaturesMatch(it, getter) },
            )
        // The old insertion left every label on the method's first instruction, so a branch that
        // reaches it directly keeps skipping the hook, exactly as before.
        mutableGetter.insertHook(0, relocateBranchTargets = false) {
            constInt(0, 1)
            returnValue(0)
        }
    }

    val patchedConstructorWrites =
        mutableClass.methods
            .filter { it.name == "<init>" }
            .sumOf { constructor -> constructor.forceBooleanFieldWrites(target.field) }
    if (patchedConstructorWrites != target.constructorWriteCount) {
        throw PatchException(
            "NewX downloadable constructor writes changed before mutation in ${target.classType}: " +
                "proved ${target.constructorWriteCount}, patched $patchedConstructorWrites",
        )
    }
}

@Suppress("unused")
val newXDownloadPatch =
    patch(
        name = "NewX: Unlock downloads",
        description = "Unlocks media downloads and offline video saving in NewX.",
    ) {
        compatibleWith(COMPATIBILITY_NEW_X)
        category("NewX patches")

        execute {
            val premium = requireExactlyOne(
                "NewX premium subscription checker",
                SubscriptionsFeaturesHasAnyPremiumFingerprint.scopedMatchAll(),
            )
            val offlinePremium = requireExactlyOne(
                "NewX offline-video premium checker",
                SubscriptionsFeaturesOfflinePremiumFingerprint.scopedMatchAll(),
            )
            // Confirm the resolved offline-premium checker is the offline-save quota gate before any
            // mutation, so forcing it true genuinely unlocks offline saves.
            requireOfflineQuotaPolicy(offlinePremium.originalMethod)
            val videoHandler = requireExactlyOne(
                "NewX video download handler",
                NewXVideoTabDownloadHandlerFingerprint.scopedMatchAll(),
            )
            val videoResults = resolveVideoDownloadSubscriptionResults(
                videoHandler.method,
                premium.originalMethod,
                offlinePremium.originalMethod,
            )

            val timelineHandler = requireExactlyOne(
                "NewX timeline download handler",
                NewXDownloadEventHandlerFingerprint.scopedMatchAll(),
            )
            val timelineResults = resolveTimelineDownloadSubscriptionResults(
                timelineHandler.method,
                premium.originalMethod,
                offlinePremium.originalMethod,
            )

            videoHandler.method.forceSubscriptionFeatureResults(videoResults)
            timelineHandler.method.forceSubscriptionFeatureResults(timelineResults)
            listOf(premium, offlinePremium).forEach(::forceBooleanResult)

            // Resolve every media model before mutating any, so a drift fails without partial edits.
            NewXMediaContentKind.entries
                .map(::resolveMediaContentDownloadability)
                .forEach { (toString, target) -> forceMediaClassDownloadable(toString, target) }
        }
    }
