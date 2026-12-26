package app.template.patches.twitter

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch

@Suppress("unused")
val disableTelemetryPatch = patch(
    name = "Disable telemetry",
    description = "Prevents the app from sending analytics and scribe events.",
    default = true,
) {
    compatibleWith(TWITTER_COMPATIBILITY)
    category("Twitter")

    execute {
        ScribeLogEventFingerprint.method.addInstructions(
            0,
            """
                return-void
            """
        )
    }
}
