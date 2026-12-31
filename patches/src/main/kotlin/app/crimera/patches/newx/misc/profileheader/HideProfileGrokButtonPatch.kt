/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.crimera.patches.newx.misc.profileheader

import app.crimera.patches.common.requireExactlyOne
import app.crimera.patches.common.scopedMatchAllOrNull
import app.crimera.patches.newx.models.clearFieldsInConstructorWhenEnabled
import app.crimera.patches.newx.models.fieldForOutlinedToStringLabelOrNull
import app.crimera.patches.newx.settings.Categories
import app.crimera.patches.newx.settings.newXToggle
import app.crimera.patches.newx.utils.Constants.COMPATIBILITY_NEW_X
import app.crimera.patches.newx.utils.unsupportedOnMount
import app.crimera.patches.settings.settingStrings
import app.morphe.patcher.Fingerprint
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.getReference
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.reference.StringReference

private const val STRING_DESCRIPTOR = "Ljava/lang/String;"
private const val PROFILE_MENU_ITEMS_MARKER = "ProfileMenuItems("
private val GROK_ITEM_LABELS =
    listOf(
        "${PROFILE_MENU_ITEMS_MARKER}grokBotOfferItem=",
        ", askGrokItem=",
        "${PROFILE_MENU_ITEMS_MARKER}askGrokItem=",
    )

private val profileMenuItemsToStringFingerprint =
    Fingerprint(
        definingClass = "Lcom/x/profile/header/",
        name = "toString",
        returnType = STRING_DESCRIPTOR,
        parameters = emptyList(),
        custom = { method, _ ->
            method.implementation?.instructions?.any { instruction ->
                (instruction.opcode == Opcode.CONST_STRING || instruction.opcode == Opcode.CONST_STRING_JUMBO) &&
                    instruction.getReference<StringReference>()?.string?.startsWith(PROFILE_MENU_ITEMS_MARKER) == true
            } == true
        },
    )

@Suppress("unused")
val newXHideProfileGrokButtonPatch =
    patch(
        name = "NewX: Hide profile Grok button",
        description = "Hides the Grok button from NewX profile headers.",
    ) {
        unsupportedOnMount()
        compatibleWith(COMPATIBILITY_NEW_X)
        category("NewX patches")

        val hideProfileGrokButton =
            newXToggle(
                id = "newx.post_actions_media.hide_profile_grok_button",
                category = Categories.POST_ACTIONS_MEDIA,
                strings = settingStrings("piko_newx_hide_profile_grok_button_title", summary = "piko_newx_hide_profile_grok_button_summary"),
                order = 165,
                defaultValue = false,
            )

        execute {
            val menuItemsMatch =
                requireExactlyOne(
                    "NewX ProfileMenuItems.toString",
                    profileMenuItemsToStringFingerprint.scopedMatchAllOrNull().orEmpty(),
                ) { it.originalClassDef.type }
            val grokFields =
                GROK_ITEM_LABELS.mapNotNull { label ->
                    menuItemsMatch.originalMethod.fieldForOutlinedToStringLabelOrNull(label)
                }.distinct()
            if (grokFields.isEmpty()) {
                throw PatchException("NewX ProfileMenuItems has no Grok item fields")
            }
            mutableClassDefBy(menuItemsMatch.originalClassDef.type).clearFieldsInConstructorWhenEnabled(
                settingId = hideProfileGrokButton.id,
                fields = grokFields,
                label = "NewX ProfileMenuItems",
            )
        }
    }
