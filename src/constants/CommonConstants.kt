package constants

import config.Config

object CommonConstants {
    const val SEMICOLON = ";"
    const val LINE_SEPARATOR = "\n"

    // Archivos usando Config
    val USERS_FILE: String = Config.getLoginFilePath()
    val COMPANY_FILE: String = Config.getCompanyFilePath()
    val EMPLOYED_FILE: String = Config.getEmployedFilePath()
}