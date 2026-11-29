rootProject.name = "MusicAssistantClient"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev") {
            mavenContent {
                includeGroupAndSubgroups("org.jetbrains")
            }
        }
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev") {
            mavenContent {
                includeGroupAndSubgroups("org.jetbrains")
            }
        }
    }
}

include(":composeApp")
include(":androidApp")
include(":shared-icons")
include(":nav")
include(":ui-utils")

// The phone-to-watch wire format. Pure Kotlin, used by :composeApp and mirrored by the
// watchOS app's `PhoneConfigReceiver.swift`, so the two sides cannot drift.
include(":watch-contract")

include(":sendspin-kmp")

// The watchOS client: `:watchShared` is its Kotlin Multiplatform half, linked into
// `watchApp/watchApp.xcodeproj` as the `MaWatchKit` framework.
include(":watchShared")
