plugins {
    kotlin("jvm")
    `java-library`
    jacoco
    id("org.jlleitschuh.gradle.ktlint")
}

group = rootProject.group
version = rootProject.version

kotlin {
    val jdkVersion = libs.versions.jdk.get()
    jvmToolchain(jdkVersion.toInt())
    explicitApi()
}

dependencies {
    api(project(":"))
    api(libs.springDataJpa4)
    api(libs.persistenceApi2)
    api(libs.springTx)

    testImplementation(libs.springOrm)
    testImplementation(libs.hibernateCore7)
    testRuntimeOnly(libs.h2)
    testImplementation(libs.bundles.kotest)
}

tasks.test {
    useJUnitPlatform()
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
