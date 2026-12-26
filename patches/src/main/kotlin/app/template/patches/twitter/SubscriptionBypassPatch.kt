package app.template.patches.twitter

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch

@Suppress("unused")
val subscriptionBypassPatch = patch(
    name = "Unlock premium features",
    description = "Bypasses subscription checks to unlock premium features like downloads and long posts.",
    default = true,
) {
    compatibleWith(TWITTER_COMPATIBILITY)
    category("Twitter")

    execute {
        // f0.g() - hasAnyPremium
        HasAnyPremiumFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        // f0.j() - hasPremium (non-basic)
        HasPremiumFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        // f0.i() - hasPremiumPlus
        HasPremiumPlusFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        // q0.a(String...) - claims resolver, always return true
        ClaimsCheckFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}
