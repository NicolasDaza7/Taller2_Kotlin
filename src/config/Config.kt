package config

import java.util.Properties
import java.io.FileInputStream

object Config {
    private val properties = Properties()

    init {
        try {
            val configFile = javaClass.classLoader.getResource("appconfig.properties")
            if (configFile != null) {
                properties.load(FileInputStream(configFile.file))
            } else {
                // Fallback si no encuentra el resource
                properties.setProperty("app.config.path.files", "resource/data/")
                properties.setProperty("app.config.path.file.name.txt", "empresa.txt")
                properties.setProperty("app.config.path.file.name.LOGIN.txt", "login.txt")
                properties.setProperty("app.config.path.file.name.EMPLOYED.txt", "empleado.txt")
            }
        } catch (e: Exception) {
            println("Error cargando configuración: ${e.message}")
            // Valores por defecto
            properties.setProperty("app.config.path.files", "resource/data/")
            properties.setProperty("app.config.path.file.name.txt", "empresa.txt")
            properties.setProperty("app.config.path.file.name.LOGIN.txt", "login.txt")
            properties.setProperty("app.config.path.file.name.EMPLOYED.txt", "empleado.txt")
        }
    }

    fun getProperty(key: String): String {
        return properties.getProperty(key) ?: ""
    }

    // Métodos específicos para obtener las rutas completas
    fun getCompanyFilePath(): String {
        return getProperty("app.config.path.files") + getProperty("app.config.path.file.name.txt")
    }

    fun getLoginFilePath(): String {
        return getProperty("app.config.path.files") + getProperty("app.config.path.file.name.LOGIN.txt")
    }

    fun getEmployedFilePath(): String {
        return getProperty("app.config.path.files") + getProperty("app.config.path.file.name.EMPLOYED.txt")
    }
}