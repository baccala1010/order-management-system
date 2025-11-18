/**
 * Configuration for a Kotlin-based Spring Boot project.
 *
 * This script configures the Gradle build for a project using Kotlin and Spring Boot.
 * It sets up necessary plugins, dependencies, and build settings.
 *
 * Plugins:
 * - Applies the Kotlin JVM plugin for building Kotlin applications.
 * - Applies the Kotlin Spring plugin for enhanced Spring integration.
 * - Applies the Spring Boot plugin for managing Spring Boot tasks.
 * - Applies the Spring Dependency Management plugin for dependency version management.
 *
 * Project Properties:
 * - Defines group and version for the project.
 * - Sets a project description.
 *
 * Java Toolchain:
 * - Configures the project to use Java 17.
 *
 * Repositories:
 * - Configures Maven Central as the source of dependencies.
 *
 * Dependencies:
 * - Adds implementation dependencies for Kotlin, Spring Boot, Jackson for JSON processing, and PostgreSQL as a runtime database.
 * - Configures test dependencies for Spring Boot testing, Kotlin testing, and the JUnit platform.
 * - Adds support for the H2 in-memory database during tests.
 *
 * Kotlin Compiler Options:
 * - Configures compiler arguments to enable strict null safety interoperability.
 *
 * Test Task:
 * - Configures the test task to use the JUnit Platform for running tests.
 */
/**
 *
 */
plugins {
    kotlin("jvm") version "1.9.25"
    kotlin("plugin.spring") version "1.9.25"
    id("org.springframework.boot") version "3.5.7"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.example"
version = "0.0.1-SNAPSHOT"
description = "event-handler-service"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
