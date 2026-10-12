pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
rootProject.name = "PedroPathingDSL"

include("callback-runner-jvm")
include(":callback-runner-ivy")
include(":callback-runner-solverslib")
