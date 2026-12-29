plugins {
    alias(libs.plugins.kotlin.jvm)
    `java-library`
    jacoco
    alias(libs.plugins.ktlint)
}

apply(from = "gradle/openhealth-library.gradle.kts")

kotlin {
    val jdkVersion = libs.versions.jdk.get()
    jvmToolchain(jdkVersion.toInt())
    explicitApi()
}

dependencies {
    testImplementation(kotlin("reflect"))
    testImplementation(libs.bundles.kotest)
}

jacoco {
    toolVersion = libs.versions.jacoco.get()
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
    reports {
        xml.required.set(true)
    }
}

tasks.register<Exec>("installGitHooks") {
    description = "Points git at the versioned hooks in .githooks."
    commandLine("git", "config", "core.hooksPath", ".githooks")
}
