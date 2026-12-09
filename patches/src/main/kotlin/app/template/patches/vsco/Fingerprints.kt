package app.template.patches.vsco

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

object GetMembershipStatusFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/subscription/SubscriptionSettings;",
    name = "c",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Lcom/vsco/cam/subscription/MembershipStatus;",
    parameters = listOf(),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/vsco/cam/subscription/SubscriptionSettings;",
            name = "q",
        ),
        methodCall(name = "c"),
    )
)

object IsSubscribedFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/subscription/SubscriptionSettings;",
    name = "k",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/vsco/cam/subscription/SubscriptionSettings;",
            name = "q",
        ),
        methodCall(name = "k"),
    )
)

object IsSubscribedSecondaryFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/subscription/SubscriptionSettings;",
    name = "o",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/vsco/cam/subscription/SubscriptionSettings;",
            name = "q",
        ),
        methodCall(name = "o"),
    )
)

object EntitlementInfoIsActiveFingerprint : Fingerprint(
    definingClass = "Lcom/revenuecat/purchases/EntitlementInfo;",
    name = "isActive",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
)

object SuperwallSubscriptionStatusIsActiveFingerprint : Fingerprint(
    definingClass = "Lcom/superwall/sdk/models/entitlements/SubscriptionStatus;",
    name = "isActive",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
)

object IsMemberOnlyToolFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/effects/EffectUtils;",
    name = "e",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;"),
)

object IsMemberOnlyToolExtendedFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/effects/EffectUtils;",
    name = "f",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;"),
)

object RevCatIsSubscribedFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/subscription/revcat/RevCatSubscriptionSettingsRepository;",
    name = "k",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        methodCall(
            definingClass = "Landroid/content/SharedPreferences;",
            name = "getBoolean",
        ),
    )
)

object RevCatIsSubscribedSecondaryFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/subscription/revcat/RevCatSubscriptionSettingsRepository;",
    name = "o",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        methodCall(
            definingClass = "Landroid/content/SharedPreferences;",
            name = "getBoolean",
        ),
    )
)

object PresetAccessTypeIsAuthorizedForUseFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/effect/preset/PresetAccessType;",
    name = "isAuthorizedForUse",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
)

object PresetAccessTypeIsAuthorizedForDownloadFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/effect/preset/PresetAccessType;",
    name = "isAuthorizedForDownload",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(),
)

object RevCatGetMembershipStatusFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/subscription/revcat/RevCatSubscriptionSettingsRepository;",
    name = "c",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Lcom/vsco/cam/subscription/MembershipStatus;",
    parameters = listOf(),
)

private const val MEDIA_DETAIL_VIEW = "Lcom/vsco/cam/detail/MediaDetailView;"
private const val IMAGE_MEDIA_MODEL =
    "Lco/vsco/vsn/response/models/media/image/ImageMediaModel;"

internal object SetUpImageFingerprint : Fingerprint(
    definingClass = MEDIA_DETAIL_VIEW,
    name = "setUpImage",
    returnType = "V",
    parameters = listOf(IMAGE_MEDIA_MODEL)
)

internal object SetupListenersFingerprint : Fingerprint(
    definingClass = MEDIA_DETAIL_VIEW,
    name = "setupListeners",
    returnType = "V",
    parameters = emptyList()
)

internal object ShowImageMenuFingerprint : Fingerprint(
    definingClass = MEDIA_DETAIL_VIEW,
    name = "showImageMenu",
    returnType = "V",
    parameters = listOf("Lcom/vsco/cam/bottommenu/BottomMenuState;")
)

internal object LithiumActivityOnCreateFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/navigation/LithiumActivity;",
    name = "onCreate",
    returnType = "V",
    parameters = listOf("Landroid/os/Bundle;")
)

internal object ProfileHeaderImageFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/profile/profiles/views/ProfileHeaderDelegate;",
    name = "setHeaderProfileImage",
    returnType = "V",
    parameters = listOf(
        "Lcom/vsco/cam/profile/profiles/views/ProfileHeaderDelegate\$ProfileHeaderViewHolder;",
        "Lcom/vsco/cam/account/UserModel;"
    )
)

internal object ProfileSpacesHeaderImageFingerprint : Fingerprint(
    definingClass = "Lcom/vsco/cam/profile/profiles/views/ProfileSpacesTabHeaderCardView;",
    name = "setHeaderProfileImage",
    returnType = "V",
    parameters = listOf("Lcom/vsco/cam/account/UserModel;")
)
