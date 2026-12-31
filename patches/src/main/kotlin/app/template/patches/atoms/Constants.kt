package app.template.patches.atoms

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

val ATOMS_COMPATIBILITY = Compatibility(
    name = "Atoms.",
    packageName = "app.getatoms.android",
    apkFileType = ApkFileType.APKS,
    appIconColor = 0x000000,
    targets = listOf(
        AppTarget(
            version = null,
            isExperimental = true
        ),
        AppTarget(version = "3.3.6"),
    )
)
