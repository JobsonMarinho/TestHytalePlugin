plugins {
    kotlin("jvm") version "2.3.0"
    id("com.gradleup.shadow") version "9.3.1"
}

group = "me.jobs"
version = "1.0.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    //compileOnly("com.hypixel.hytale:HytaleServer-parent:1.0-SNAPSHOT") -> For some reason it's not available yet.
    compileOnly(files("libs/HytaleServer.jar")) // -> For now, copy HytaleServer.jar and place it in the libs folder.
}

tasks {
}

kotlin {
    jvmToolchain(25) // Hytale need Java 25
}
