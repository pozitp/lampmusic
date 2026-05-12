import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("jvm") version "1.6.10"
    kotlin("plugin.serialization") version "1.6.10"
    application
}

group = "com.pozitp"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven {
        url = uri("https://m2.dv8tion.net/releases")
    }
}

dependencies {
    testImplementation("org.jetbrains.kotlin:kotlin-test:1.6.10")
    implementation("net.dv8tion:JDA:5.0.0-alpha.4")
    implementation("com.sedmelluq:lavaplayer:1.3.78")
    implementation("ch.qos.logback:logback-classic:1.2.10")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.3.2")
}

tasks.test {
    useJUnit()
}

tasks.withType<KotlinCompile> {
    kotlinOptions.jvmTarget = "17"
}

application {
    mainClass.set("com.pozitp.lampmusic.BotKt")
}