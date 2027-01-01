package app.template.patches.instants

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch

@Suppress("unused")
val bypassRegionLockPatch = patch(
    name = "Bypass region lock",
    description = "Skips the eligibility check that blocks access after login.",
    default = true
) {
    compatibleWith(INSTANTS_COMPATIBILITY)

    execute {
        // `MoonshotUserApi.A00` returns a `C0FJA` result wrapping the onboarding status.
        // Treat every account as successfully onboarded (`C0GLX.COMPLETE`, static field A04)
        // without sending the eligibility mutation to the server.
        OnboardUserMutationFingerprint.method.addInstructions(
            0,
            """
                new-instance v0, LX/0FJA;
                invoke-direct {v0}, LX/0FJA;-><init>()V
                sget-object v1, LX/0GLX;->A04:LX/0GLX;
                iput-object v1, v0, LX/0FJA;->A00:LX/0GLX;
                return-object v0
            """
        )
    }
}
