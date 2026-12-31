package app.template.patches.atoms

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch

/**
 * PRO_ANDROID — the "paid on this platform" subscription status singleton.
 * Every feature gate resolves to Pro when the status producers yield this value.
 */
private const val PRO_ANDROID_STATUS = "Ljb0;"

@Suppress("unused")
val unlockProPatch = patch(
    name = "Unlock pro",
    description = "Unlocks pro subscription features.",
    default = true
) {
    compatibleWith(ATOMS_COMPATIBILITY)

    execute {
        // Primary producer: make the status computer always resolve to PRO_ANDROID.
        // The result is cached into the status StateFlow that every consumer reads.
        SubscriptionStatusComputerFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, $PRO_ANDROID_STATUS->a:$PRO_ANDROID_STATUS
                return-object v0
            """
        )

        // Backend refresh: return PRO_ANDROID without writing a (possibly FREE)
        // status back into the StateFlow, so the forced Pro status is never downgraded.
        SubscriptionBackendRefreshFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, $PRO_ANDROID_STATUS->a:$PRO_ANDROID_STATUS
                return-object v0
            """
        )

        // Reset: never clear the status back to UNDETERMINED (e.g. on sign-out).
        SubscriptionStatusResetFingerprint.method.addInstructions(
            0,
            """
                return-void
            """
        )
    }
}
