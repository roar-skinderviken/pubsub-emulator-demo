import io.micronaut.gradle.MicronautExtension
import org.gradle.api.artifacts.VersionCatalogsExtension

plugins {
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
    add("runtimeOnly", "org.yaml:snakeyaml")
    add("implementation", "io.micronaut.serde:micronaut-serde-jackson")
    add("implementation", "io.micronaut:micronaut-http-server-netty")
    add("implementation", "io.micronaut.gcp:micronaut-gcp-pubsub")

    add("testImplementation", "io.micronaut:micronaut-http-client")
    add("testImplementation", catalog.findLibrary("testcontainers-gcloud").get())
}
