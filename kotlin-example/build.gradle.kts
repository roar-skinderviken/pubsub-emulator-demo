plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.devtools.ksp)
    id("pubsub.micronaut-conventions")
}
application {
    mainClass = "no.javatec.pubsubemulator.kotest.ApplicationKt"
}

kotlin {
    jvmToolchain(25)
}

dependencies {
    testImplementation("io.micronaut.test:micronaut-test-kotest5")
    testImplementation(kotlin("test"))
}

micronaut {
    testRuntime("kotest5")
    processing {
        annotations("no.javatec.pubsubemulator.kotest.*")
    }
}

tasks.test {
    jvmArgs(
        "-Xshare:off",
        "-XX:+EnableDynamicAgentLoading",
        "-Dkotest.framework.classpath.scanning.autoscan.disable=true",
        "-Dkotest.framework.config.fqn=no.javatec.pubsubemulator.kotest.KotestConfig",
    )
    useJUnitPlatform()
}
