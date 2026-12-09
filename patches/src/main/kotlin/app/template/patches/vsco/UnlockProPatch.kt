package app.template.patches.vsco

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch

@Suppress("unused")
val unlockProPatch = patch(
    name = "Unlock pro",
    description = "Unlocks pro subscription features.",
    default = true
) {
    compatibleWith(VSCO_COMPATIBILITY)

    execute {
        GetMembershipStatusFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, Lcom/vsco/cam/subscription/MembershipStatus;->h:Lcom/vsco/cam/subscription/MembershipStatus;
                return-object v0
            """
        )

        IsSubscribedFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        IsSubscribedSecondaryFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        EntitlementInfoIsActiveFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        SuperwallSubscriptionStatusIsActiveFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        IsMemberOnlyToolFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )

        IsMemberOnlyToolExtendedFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )

        PresetAccessTypeIsAuthorizedForUseFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        PresetAccessTypeIsAuthorizedForDownloadFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        RevCatIsSubscribedFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        RevCatIsSubscribedSecondaryFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        RevCatGetMembershipStatusFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, Lcom/vsco/cam/subscription/MembershipStatus;->h:Lcom/vsco/cam/subscription/MembershipStatus;
                return-object v0
            """
        )
    }
}
