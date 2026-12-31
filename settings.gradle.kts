pluginManagement {
    includeBuild("build-logic")
}

rootProject.name = "pubsub-emulator-demo"

include(
    ":java-example",
    ":kotlin-example",
)
