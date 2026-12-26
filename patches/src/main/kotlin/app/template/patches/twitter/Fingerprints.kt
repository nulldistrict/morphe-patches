package app.template.patches.twitter

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

// --- Feature Switches ---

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

// --- Subscription (com.x.subscriptions.f0 — classes3.dex) ---

internal object HasAnyPremiumFingerprint : Fingerprint(
    definingClass = "Lcom/x/subscriptions/f0;",
    name = "g",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        string("feature/premium_basic"),
    ),
)

internal object HasPremiumFingerprint : Fingerprint(
    definingClass = "Lcom/x/subscriptions/f0;",
    name = "j",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        string("feature/twitter_blue_verified"),
    ),
)

internal object HasPremiumPlusFingerprint : Fingerprint(
    definingClass = "Lcom/x/subscriptions/f0;",
    name = "i",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        string("feature/premium_plus"),
    ),
)

// --- Claims resolver (com.x.subscriptions.q0 — classes3.dex) ---

internal object ClaimsCheckFingerprint : Fingerprint(
    definingClass = "Lcom/x/subscriptions/q0;",
    name = "a",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf("[Ljava/lang/String;"),
    filters = listOf(
        string("subscriptions"),
    ),
)

// --- Share URL (com.x.models.r6 — classes2.dex) ---

internal object SharePostUrlFingerprint : Fingerprint(
    definingClass = "Lcom/x/models/r6;",
    name = "r",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Ljava/lang/String;",
    filters = listOf(
        string("https://x.com/"),
        string("/status/"),
    ),
)

internal object ShareBroadcastUrlFingerprint : Fingerprint(
    definingClass = "Lcom/x/models/r6;",
    name = "i",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Ljava/lang/String;",
    filters = listOf(
        string("https://x.com/i/broadcasts/"),
    ),
)

// --- Share profile (com.x.share.api.f — classes13.dex) ---

internal object ShareProfileUrlFingerprint : Fingerprint(
    definingClass = "Lcom/x/share/api/f;",
    name = "a",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Ljava/lang/String;",
    filters = listOf(
        string("https://x.com/"),
    ),
)

// --- Share dispatcher (com.x.share.impl.w0 — classes13.dex) ---

internal object ShareDispatcherFingerprint : Fingerprint(
    definingClass = "Lcom/x/share/impl/w0;",
    name = "c",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL),
    returnType = "Landroid/content/Intent;",
    filters = listOf(
        string("https://x.com/i/trending/"),
        string("https://x.com/i/lists/"),
        string("https://x.com/i/status/"),
    ),
)

// --- Sensitive media (AccountSettingsResponse — classes3.dex) ---

internal object DisplaySensitiveMediaFingerprint : Fingerprint(
    definingClass = "Lcom/x/thrift/account/api/thriftjava/AccountSettingsResponse;",
    name = "getDisplay_sensitive_media",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Ljava/lang/Boolean;",
    parameters = listOf(),
)

// --- Telemetry (com.x.scribing.p1 — classes3.dex) ---

internal object ScribeLogEventFingerprint : Fingerprint(
    definingClass = "Lcom/x/scribing/p1;",
    name = "n",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "V",
    filters = listOf(
        string("client_event"),
    ),
)
