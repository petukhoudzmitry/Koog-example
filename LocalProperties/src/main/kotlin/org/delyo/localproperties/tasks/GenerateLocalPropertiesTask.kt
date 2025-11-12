package org.delyo.localproperties.tasks

import org.gradle.api.DefaultTask
import org.gradle.api.Project
import org.gradle.api.tasks.CacheableTask
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.TaskAction
import java.io.File
import java.io.FileInputStream
import java.nio.file.Files
import java.util.*

@CacheableTask
open class GenerateLocalPropertiesTask : DefaultTask() {
    @get:Input
    var resourceFile: String = ""

    @get:Input
    var packageName: String = ""

    @get:Input
    var className: String = ""

    @get:Input
    var buildDir: String = ""


    init {
        group = "build"
        description = "Generate data class for local properties"
    }

    fun Project.findFileInTree(fileName: String): File? {
        return projectDir
            .walkTopDown()
            .firstOrNull { it.isFile && it.name == fileName }
    }

    @TaskAction
    fun generateLocalProperties() {
        val properties = Properties()

        val file = project.findFileInTree(resourceFile) ?: return

        FileInputStream(file).use {
            properties.load(it)
        }

        val outputDir = project.projectDir.resolve(buildDir)

        if (!outputDir.exists()) {
            outputDir.mkdirs()
        }

        val outputFile = File(outputDir, packageName.replace(".", "/") + "/$className.kt")
        outputFile.parentFile.mkdirs()

        Files.newBufferedWriter(outputFile.toPath()).use { writer ->
            writer.write("package $packageName\n\n")
            writer.write("import java.util.*\nimport java.io.FileInputStream\n\n")
            writer.write("object $className {\n")
            writer.write("    private val properties = Properties()\n\n")
            writer.write("    init {\n")
            writer.write("        FileInputStream(\"${file.relativeTo(project.projectDir)}\").use {\n")
            writer.write("            properties.load(it)\n")
            writer.write("        }\n")
            writer.write("    }\n\n")
            properties.forEach { (key, _) ->
                writer.write("    fun $key() = properties[\"$key\"] as String\n")
            }
            writer.write("}\n")
        }

        logger.lifecycle("Generated local properties class at ${outputFile.path}")
    }
}