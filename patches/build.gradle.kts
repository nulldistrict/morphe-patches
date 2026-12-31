plugins {
    alias(libs.plugins.animalsniffer)
}

group = "app.template"

val smaliRevision = libs.versions.smali.get()
configurations.configureEach {
    // Older libraries request the GitHub Packages group, which would bundle a second Patcher in the MPP.
    exclude(group = "app.morphe", module = "morphe-patcher")

    // Gradle orders smali's commit hashes as versions, so older transitive revisions can win.
    resolutionStrategy.eachDependency {
        if (requested.group == "com.github.MorpheApp.smali") useVersion(smaliRevision)
    }
}

patches {
    about {
        name = "Morphe Patches"
        description = "VSCO and Twitter/X patches for Morphe"
        source = "git@github.com:nulldistrict/morphe-patches.git"
        author = "nulldistrict"
        contact = "na"
        website = "https://codeberg.org/erenkaplan/morphe-patches"
        license = "GPLv3"
    }
}

dependencies {
    // Patch code runs inside Morphe Manager on the devices that can run the supported X builds,
    // whose oldest supported minSdkVersion is 29. The Gummy Bears signature describes that
    // runtime: Android 29 plus D8 backports.
    add("signature", "com.toasttab.android:gummy-bears-api-29:0.15.0@signature")

    compileOnly("com.github.REAndroid:ARSCLib:a28c6fb2a7")

    // Used by JsonGenerator.
    implementation(libs.gson)

    implementation(libs.morphe.patches.library)

    // Typed Dalvik emission.
    implementation(libs.morphe.bytecode)

    // Settings DSL and registry injection.
    implementation(libs.piko.patches.library)

    testImplementation(kotlin("test"))
}

tasks {
    processResources {
        from(rootProject.file("NOTICE"))
    }

    matching { it.name == "check" || it.name == "buildAndroid" || it.name == "jar" }.configureEach {
        dependsOn("animalsnifferMain")
    }

    // The Morphe plugin unpacks runtime classpath archives during the jar task, so outputs of the
    // vendored included builds must exist before the jar task runs.
    named("jar") {
        dependsOn(gradle.includedBuild("piko-patches-library").task(":jar"))
        dependsOn(gradle.includedBuild("piko-patches-library").task(":extension:assembleRelease"))
        dependsOn(gradle.includedBuild("morphe-bytecode").task(":jar"))
    }

    register<JavaExec>("generatePatchesList") {
        description = "Build patch with patch list"

        dependsOn(build)

        classpath = sourceSets["main"].runtimeClasspath
        mainClass.set("app.morphe.util.PatchListGeneratorKt")
    }

    // Used by gradle-semantic-release-plugin.
    publish {
        dependsOn("generatePatchesList")
    }
}
