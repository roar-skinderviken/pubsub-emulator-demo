group = "no.javatec.pubsubemulator"
version = "0.0.1-SNAPSHOT"

plugins {
    alias(libs.plugins.graalvm) apply false
    alias(libs.plugins.docker.remote.api) apply false
}

repositories { mavenCentral() }
