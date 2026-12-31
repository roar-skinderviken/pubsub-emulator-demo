plugins {
    java
    id("groovy")
    id("pubsub.micronaut-conventions")
}

application {
    mainClass = "no.javatec.pubsubemulator.spock.Application"
}

java {
    toolchain { languageVersion = JavaLanguageVersion.of(25) }
}

micronaut {
    testRuntime("spock2")
    processing {
        annotations("no.javatec.pubsubemulator.spock.*")
    }
}
