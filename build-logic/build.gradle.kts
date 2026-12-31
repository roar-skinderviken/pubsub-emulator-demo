plugins {
    `kotlin-dsl`
}

repositories {
    gradlePluginPortal()
    mavenCentral()
}

dependencies {
    implementation("io.micronaut.gradle:micronaut-gradle-plugin:${libs.versions.micronaut.application.version.get()}")
}
