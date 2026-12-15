plugins {
    kotlin("jvm")
    `java-library`
}
repositories { mavenCentral() }
kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
dependencies { api("org.jetbrains.kotlinx:kotlinx-serialization-json:1.8.1") }
