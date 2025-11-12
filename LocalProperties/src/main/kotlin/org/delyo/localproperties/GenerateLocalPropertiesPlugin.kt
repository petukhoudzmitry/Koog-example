package org.delyo.localproperties

import org.delyo.localproperties.tasks.GenerateLocalPropertiesTask
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.tasks.SourceSetContainer
import java.io.File

class GenerateLocalPropertiesPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        val taskName = "generateLocalProperties"
        val extension = target.extensions.create(taskName, GenerateLocalPropertiesPluginExtension::class.java)
        target.tasks.register(taskName, GenerateLocalPropertiesTask::class.java) { task ->
            task.apply {
                resourceFile = extension.resourceFile
                packageName = extension.packageName
                className = extension.className
                buildDir = extension.outputDir
            }
        }

        target.afterEvaluate {
            val generatedFile = File(extension.outputDir)
            val sourceSetContainer = target.extensions.getByType(SourceSetContainer::class.java)
            sourceSetContainer.getByName("main").java.srcDir(generatedFile)
        }

        target.tasks.findByName("processResources")?.dependsOn(taskName)
        target.tasks.findByName("compileKotlin")?.dependsOn(taskName)
    }
}