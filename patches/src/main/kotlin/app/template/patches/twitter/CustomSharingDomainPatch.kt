package app.template.patches.twitter

import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.patch
import com.android.tools.smali.dexlib2.iface.instruction.formats.Instruction21c
import com.android.tools.smali.dexlib2.iface.reference.StringReference

private fun replaceStringConstants(
    fingerprint: app.morphe.patcher.Fingerprint,
    replacements: Map<String, String>,
) {
    val method = fingerprint.method
    method.instructions.forEachIndexed { index, instruction ->
        if (instruction is Instruction21c && instruction.reference is StringReference) {
            val original = (instruction.reference as StringReference).string
            val replacement = replacements[original]
            if (replacement != null) {
                method.replaceInstruction(
                    index,
                    "const-string v${instruction.registerA}, \"$replacement\""
                )
            }
        }
    }
}

@Suppress("unused")
val customSharingDomainPatch = patch(
    name = "Use twitter.com for sharing",
    description = "Replaces x.com with twitter.com in shared URLs.",
    default = true,
) {
    compatibleWith(TWITTER_COMPATIBILITY)
    category("Twitter")

    execute {
        val replacements = mapOf(
            "https://x.com/" to "https://twitter.com/",
            "https://x.com/i/broadcasts/" to "https://twitter.com/i/broadcasts/",
            "https://x.com/i/trending/" to "https://twitter.com/i/trending/",
            "https://x.com/i/lists/" to "https://twitter.com/i/lists/",
            "https://x.com/i/status/" to "https://twitter.com/i/status/",
        )

        replaceStringConstants(SharePostUrlFingerprint, replacements)
        replaceStringConstants(ShareBroadcastUrlFingerprint, replacements)
        replaceStringConstants(ShareProfileUrlFingerprint, replacements)
        replaceStringConstants(ShareDispatcherFingerprint, replacements)
    }
}
