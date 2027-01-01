import io.micronaut.gradle.MicronautExtension
import org.gradle.api.artifacts.VersionCatalogsExtension

plugins {
    java
    id("io.micronaut.application")
}

val catalog = extensions.getByType<VersionCatalogsExtension>().named("libs")

repositories {
    mavenCentral()
}

configure<MicronautExtension> {
    version = catalog.findVersion("micronaut-platform-version").get().requiredVersion
    runtime("netty")
    processing {
        incremental(true)
    }
}

dependencies {
    runtimeOnly(catalog.findLibrary("snakeyaml").get())
    implementation(catalog.findLibrary("micronaut-serde-jackson").get())
    implementation(catalog.findLibrary("micronaut-http-server-netty").get())
    implementation(catalog.findLibrary("micronaut-gcp-pubsub").get())

    testImplementation(catalog.findLibrary("micronaut-http-client").get())
    testImplementation(catalog.findLibrary("testcontainers-gcloud").get())
}
