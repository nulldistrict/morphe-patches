package app.template.patches.instants

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

/**
 * Calls `xig_ig_moonshot_onboard_user` and maps the returned onboarding status
 * (`ALREADY_ONBOARDED`, `COMPLETE`, `FAILED`, ...) into the repository result.
 * When the server rejects the account (for example due to region gating) the
 * status is `FAILED`, which surfaces the "currently unavailable" bottom sheet.
 */
internal object OnboardUserMutationFingerprint : Fingerprint(
    definingClass = "Lcom/instagram/moonshot/data/api/graphql/MoonshotUserApi;",
    name = "A00",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Ljava/lang/Object;",
    parameters = listOf("LX/0VlO;"),
    filters = listOf(
        string("MoonshotOnboardUserMutation"),
    )
)
