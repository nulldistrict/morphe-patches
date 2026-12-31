package app.template.patches.atoms

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

/**
 * The subscription manager (`Lze8;`) is the only class that constructs the
 * subscription-status instances (`Ljb0;` PRO_ANDROID, `Lkb0;` PRO_CROSS_PLATFORM,
 * `Llb0;` TRIAL, `Lib0;` FREE, `Lmb0;` UNDETERMINED). Every consumer reads the
 * status from the manager's StateFlow and gates features with `instanceof` checks,
 * so forcing the producer to yield PRO_ANDROID unlocks the whole app.
 */
private const val SUBSCRIPTION_MANAGER = "Lze8;"

/**
 * Computes the current status from the store entitlements and returns it as the
 * sealed status type. Called by the one-shot access check and cached into the
 * status StateFlow.
 */
internal object SubscriptionStatusComputerFingerprint : Fingerprint(
    definingClass = SUBSCRIPTION_MANAGER,
    name = "n",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Ljava/lang/Object;",
    parameters = listOf("Z", "Lxz1;")
)

/**
 * Refreshes the status from the Atom backend subscription response and writes it
 * back into the status StateFlow (can downgrade to FREE).
 */
internal object SubscriptionBackendRefreshFingerprint : Fingerprint(
    definingClass = SUBSCRIPTION_MANAGER,
    name = "x",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Ljava/lang/Object;",
    parameters = listOf("Lxz1;")
)

/**
 * Resets the status StateFlow back to UNDETERMINED (e.g. on sign-out).
 */
internal object SubscriptionStatusResetFingerprint : Fingerprint(
    definingClass = SUBSCRIPTION_MANAGER,
    name = "v",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "V",
    parameters = listOf()
)
