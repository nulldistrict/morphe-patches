rootProject.name = "morphe-patches"

buildCache {
    local {
        isEnabled = !System.getenv().containsKey("CI")
    }
}

pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/MorpheApp/registry")
            credentials {
                username = providers.gradleProperty("gpr.user").orNull ?: System.getenv("GITHUB_ACTOR")
                password = providers.gradleProperty("gpr.key").orNull ?: System.getenv("GITHUB_TOKEN")
            }
        }
        maven { url = uri("https://jitpack.io") }
    }
}

plugins {
    id("software.morphe.patches") version "2.3.1"
}

dependencyResolutionManagement {
    repositories {
        maven { url = uri("https://jitpack.io") }
    }
}

settings {
    extensions {
        defaultNamespace = "app.morphe.extension"

        // Must resolve to an absolute path (not relative),
        // otherwise the extensions in subfolders will fail to find the proguard config.
        proguardFiles(rootProject.projectDir.resolve("extensions/proguard-rules.pro").toString())
    }
}

// Typed bytecode emission lives in its own repository. The vendored source substitutes the
// published crimera:morphe-bytecode artifact.
val bytecodeBuild = listOf("libraries/morphe-bytecode")
    .map { rootDir.resolve(it) }
    .firstOrNull { it.resolve("settings.gradle.kts").exists() }
if (bytecodeBuild != null) {
    includeBuild(bytecodeBuild)
}

// Shared in-app code and patch-side infrastructure. The vendored source substitutes the published
// app.crimera:piko-patches-library and app.crimera:piko-extension-library artifacts.
val pikoLibraryBuild = listOf("libraries/piko-patches-library")
    .map { rootDir.resolve(it) }
    .firstOrNull { it.resolve("settings.gradle.kts").exists() }
if (pikoLibraryBuild != null) {
    includeBuild(pikoLibraryBuild) {
        dependencySubstitution {
            substitute(module("app.crimera:piko-patches-library")).using(project(":"))
            substitute(module("app.crimera:piko-extension-library")).using(project(":extension"))
        }
    }
}
