package app.template.patches.instants

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

val INSTANTS_COMPATIBILITY = Compatibility(
    name = "Instants",
    packageName = "com.instagram.moonshot",
    apkFileType = ApkFileType.APK,
    appIconColor = 0x7B2BF9,
    targets = listOf(
        AppTarget(
            version = null,
            isExperimental = true
        ),
        AppTarget(version = "460.0.0.51.74"),
    )
)
