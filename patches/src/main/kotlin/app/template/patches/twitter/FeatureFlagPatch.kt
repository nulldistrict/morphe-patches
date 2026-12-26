package app.template.patches.twitter

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch

private const val EXTENSION_CLASS =
    "Lapp/template/extension/twitter/FeatureFlagHook;"

@Suppress("unused")
val featureFlagPatch = patch(
    name = "Hook feature flags",
    description = "Hooks the feature flag system to override specific flags (disable ads, paywalls).",
    default = true,
) {
    compatibleWith(TWITTER_COMPATIBILITY)
    category("Twitter")

    execute {
        // Hook getBoolean to check overrides first
        // Method signature: getBoolean(String key, boolean defaultValue) -> boolean
        // p0 = this, p1 = key, p2 = defaultValue
        FeatureSwitchGetBooleanFingerprint.method.addInstructions(
            0,
            """
                invoke-static {p1}, $EXTENSION_CLASS->getOverride(Ljava/lang/String;)Ljava/lang/Boolean;
                move-result-object v0
                if-eqz v0, :no_override
                invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z
                move-result v0
                return v0
                :no_override
                nop
            """
        )

        // Hook peekBoolean with same logic
        FeatureSwitchPeekBooleanFingerprint.method.addInstructions(
            0,
            """
                invoke-static {p1}, $EXTENSION_CLASS->getOverride(Ljava/lang/String;)Ljava/lang/Boolean;
                move-result-object v0
                if-eqz v0, :no_override
                invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z
                move-result v0
                return v0
                :no_override
                nop
            """
        )
    }
}
