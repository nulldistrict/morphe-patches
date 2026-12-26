package app.template.patches.twitter

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch

@Suppress("unused")
val showSensitiveMediaPatch = patch(
    name = "Show sensitive media",
    description = "Bypasses sensitive content warnings so media is shown directly.",
    default = true,
) {
    compatibleWith(TWITTER_COMPATIBILITY)
    category("Twitter")

    execute {
        DisplaySensitiveMediaFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
                return-object v0
            """
        )
    }
}
