package app.template.patches.twitter

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

internal object FeatureSwitchGetBooleanFingerprint : Fingerprint(
    definingClass = "Lcom/x/featureswitches/FeatureSwitchesRepositoryImpl;",
    name = "getBoolean",
    accessFlags = listOf(AccessFlags.PUBLIC),
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;", "Z"),
)

internal object FeatureSwitchPeekBooleanFingerprint : Fingerprint(
    definingClass = "Lcom/x/featureswitches/FeatureSwitchesRepositoryImpl;",
    name = "peekBoolean",
    accessFlags = listOf(AccessFlags.PUBLIC),
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;", "Z"),
)

internal object ShareDomainListFingerprint : Fingerprint(
    returnType = "Ljava/util/List;",
    filters = listOf(
        string("twitter.com"),
        string("x.com"),
    ),
)
