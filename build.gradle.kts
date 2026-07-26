plugins {
    kotlin("jvm") version "2.0.21"
    application
}

group = "io.github.riadhmnasri"
version = "0.1.0"

kotlin {
    jvmToolchain(17)
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.3")
    testImplementation("org.assertj:assertj-core:3.26.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass.set("io.github.riadhmnasri.cleanarchitectureorder.frameworksdrivers.MainKt")
}

tasks.test {
    useJUnitPlatform()
}
