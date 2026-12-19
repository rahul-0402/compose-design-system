// Convention plugins and the version catalog come from android-build-logic, served by JitPack.
pluginManagement {
    val buildLogic = providers.gradleProperty("buildLogic.version").get()
    repositories {
        maven("https://jitpack.io") {
            content { includeGroup("com.github.rahul-0402.android-build-logic") }
        }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    resolutionStrategy {
        eachPlugin {
            if (requested.id.id.startsWith("convention.")) {
                useModule("com.github.rahul-0402.android-build-logic:convention:$buildLogic")
            }
        }
    }
}

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        maven("https://jitpack.io") {
            content { includeGroup("com.github.rahul-0402.android-build-logic") }
        }
        google()
        mavenCentral()
    }
    versionCatalogs {
        create("libs") {
            val buildLogic = providers.gradleProperty("buildLogic.version").get()
            from("com.github.rahul-0402.android-build-logic:catalog:$buildLogic")
        }
    }
}

rootProject.name = "compose-design-system"
include(":designsystem")
include(":catalog")

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
