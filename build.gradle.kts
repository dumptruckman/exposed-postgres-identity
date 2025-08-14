plugins {
    kotlin("jvm") version "2.2.0"
}

repositories {
    mavenCentral()
}

val exposedVersion = "1.0.0-beta-5"
val postgresDriverVersion = "42.7.7"
val testcontainersVersion = "1.21.3"

dependencies {
    implementation("org.jetbrains.exposed:exposed-core:${exposedVersion}")
    implementation("org.jetbrains.exposed:exposed-jdbc:${exposedVersion}")
    implementation("org.jetbrains.exposed:exposed-dao:${exposedVersion}")
    implementation("org.jetbrains.exposed:exposed-migration:${exposedVersion}")

    runtimeOnly("org.postgresql:postgresql:${postgresDriverVersion}")

    testImplementation(kotlin("test"))
    testImplementation ("org.testcontainers:postgresql:${testcontainersVersion}")
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(21)
}
