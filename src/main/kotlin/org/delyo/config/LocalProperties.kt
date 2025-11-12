package org.delyo.config

import java.util.*
import java.io.FileInputStream

object LocalProperties {
    private val properties = Properties()

    init {
        FileInputStream("src/main/resources/local.properties").use {
            properties.load(it)
        }
    }

    fun API_KEY() = properties["API_KEY"] as String
}
