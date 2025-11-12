plugins {
    kotlin("jvm") version "2.2.20"
    id("org.delyo.localproperties") version "1.0-SNAPSHOT"
}

group = "org.delyo"
version = "1.0-SNAPSHOT"

repositories {
    mavenLocal()
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))

    implementation(libs.koog)
    implementation(libs.ktor)
}

generateLocalProperties {
    resourceFile = "local.properties"
    packageName = "org.delyo.config"
    className = "LocalProperties"
    outputDir = "src/main/kotlin"
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(23)
}