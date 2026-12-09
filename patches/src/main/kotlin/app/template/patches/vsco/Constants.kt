package app.template.patches.vsco

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

val VSCO_COMPATIBILITY = Compatibility(
    name = "VSCO: Photo & Video Editor",
    packageName = "com.vsco.cam",
    apkFileType = ApkFileType.XAPK,
    appIconColor = 0x000000,
    targets = listOf(
        AppTarget(
            version = null,
            isExperimental = true
        ),
        AppTarget(version = "489.1"),
        AppTarget(version = "501.2"),
    )
)
