plugins {
    kotlin("jvm")
    id("java-gradle-plugin")
    `maven-publish`
}

group = "org.delyo.localproperties"
version = "1.0-SNAPSHOT"

tasks.validatePlugins {
    enableStricterValidation.set(true)
}

gradlePlugin {
    plugins {
        create("generateLocalProperties") {
            id = "org.delyo.localproperties"
            implementationClass = "org.delyo.localproperties.GenerateLocalPropertiesPlugin"
        }
    }
}

publishing {
    repositories {
        mavenLocal()
    }
}

repositories {
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    testImplementation(kotlin("test"))

    implementation(gradleApi())
}


tasks.jar {
    archiveClassifier.set("")
    from({
        configurations.runtimeClasspath.get()
            .filter { it.name.endsWith("jar") }
            .map { zipTree(it) }
    })

    exclude("META-INF/*.SF", "META-INF/*.DSA", "META-INF/*.RSA")
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(23)
}