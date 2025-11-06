package persistence

import model.Company
import model.Employed
import model.Loggin
import constants.CommonConstants
import interfaces.IActionsFiles
import java.io.File

object HandlingPersistence {

    object LoginPersistence : IActionsFiles<Loggin> {
        private val file = File(CommonConstants.USERS_FILE)

        init {
            file.parentFile.mkdirs()
        }

        // Método para generar código automático
        private fun generateNextCode(): Int {
            val users = readAll()
            return if (users.isEmpty()) 1 else users.maxByOrNull { it.code }!!.code + 1
        }

        override fun create(entity: Loggin): Boolean {
            if (findById(entity.name) != null) {
                return false
            }

            return try {
                file.appendText("${entity.code}${CommonConstants.SEMICOLON}${entity.name}${CommonConstants.SEMICOLON}${entity.password}${CommonConstants.SEMICOLON}${entity.securityWord}${CommonConstants.LINE_SEPARATOR}")
                true
            } catch (e: Exception) {
                false
            }
        }

        // Método para crear con código automático
        fun createAutoCode(name: String, password: String, securityWord: String): Boolean {
            val code = generateNextCode()
            val newUser = Loggin(code, name, password, securityWord)
            return create(newUser)
        }

        override fun readAll(): List<Loggin> {
            return if (file.exists()) {
                file.readLines().map { line ->
                    val parts = line.split(CommonConstants.SEMICOLON)
                    Loggin(parts[0].toInt(), parts[1], parts[2], parts[3])
                }.sortedBy { it.name }
            } else {
                emptyList()
            }
        }

        override fun update(entity: Loggin): Boolean {
            val logins = readAll().toMutableList()
            val index = binarySearch(logins, entity.name) { login, name -> login.name.compareTo(name) }

            if (index != -1) {
                logins[index] = entity
                return writeAll(logins)
            }
            return false
        }

        override fun delete(id: String): Boolean {
            val logins = readAll().toMutableList()
            val index = binarySearch(logins, id) { login, name -> login.name.compareTo(name) }

            if (index != -1) {
                logins.removeAt(index)
                return writeAll(logins)
            }
            return false
        }

        override fun findById(id: String): Loggin? {
            val logins = readAll()
            val index = binarySearch(logins, id) { login, name -> login.name.compareTo(name) }
            return if (index != -1) logins[index] else null
        }

        override fun findAll(): List<Loggin> = readAll()

        private fun writeAll(logins: List<Loggin>): Boolean {
            return try {
                file.writeText("")
                logins.forEach { login ->
                    file.appendText("${login.code}${CommonConstants.SEMICOLON}${login.name}${CommonConstants.SEMICOLON}${login.password}${CommonConstants.SEMICOLON}${login.securityWord}${CommonConstants.LINE_SEPARATOR}")
                }
                true
            } catch (e: Exception) {
                println("Error escribiendo archivo de usuarios: ${e.message}")
                false
            }
        }
    }

    object CompanyPersistence : IActionsFiles<Company> {
        private val file = File(CommonConstants.COMPANY_FILE)

        init {
            file.parentFile.mkdirs()
        }

        // Método para generar código automático
        private fun generateNextCode(): Int {
            val companies = readAll()
            return if (companies.isEmpty()) 1 else companies.maxByOrNull { it.code }!!.code + 1
        }

        override fun create(entity: Company): Boolean {
            if (findById(entity.code.toString()) != null) {
                return false
            }

            return try {
                file.appendText("${entity.code}${CommonConstants.SEMICOLON}${entity.name}${CommonConstants.SEMICOLON}${entity.address}${CommonConstants.SEMICOLON}${entity.city}${CommonConstants.SEMICOLON}${entity.phone}${CommonConstants.SEMICOLON}${entity.email}${CommonConstants.LINE_SEPARATOR}")
                true
            } catch (e: Exception) {
                println("Error creando empresa: ${e.message}")
                false
            }
        }

        // Método para crear con código automático
        fun createAutoCode(name: String, address: String, city: String, phone: String, email: String): Boolean {
            val code = generateNextCode()
            val company = Company(code, name, address, city, phone, email)
            return create(company)
        }

        override fun readAll(): List<Company> {
            return if (file.exists()) {
                file.readLines().map { line ->
                    val parts = line.split(CommonConstants.SEMICOLON)
                    Company(parts[0].toInt(), parts[1], parts[2], parts[3], parts[4], parts[5])
                }.sortedBy { it.code }
            } else {
                emptyList()
            }
        }

        override fun update(entity: Company): Boolean {
            val companies = readAll().toMutableList()
            val index = binarySearch(companies, entity.code) { company, code -> company.code.compareTo(code) }

            if (index != -1) {
                companies[index] = entity
                return writeAll(companies)
            }
            return false
        }

        override fun delete(id: String): Boolean {
            val companies = readAll().toMutableList()
            val index = binarySearch(companies, id.toInt()) { company, code -> company.code.compareTo(code) }

            if (index != -1) {
                companies.removeAt(index)
                return writeAll(companies)
            }
            return false
        }

        override fun findById(id: String): Company? {
            val companies = readAll()
            val index = binarySearch(companies, id.toInt()) { company, code -> company.code.compareTo(code) }
            return if (index != -1) companies[index] else null
        }

        override fun findAll(): List<Company> = readAll()

        private fun writeAll(companies: List<Company>): Boolean {
            return try {
                file.writeText("")
                companies.forEach { company ->
                    file.appendText("${company.code}${CommonConstants.SEMICOLON}${company.name}${CommonConstants.SEMICOLON}${company.address}${CommonConstants.SEMICOLON}${company.city}${CommonConstants.SEMICOLON}${company.phone}${CommonConstants.SEMICOLON}${company.email}${CommonConstants.LINE_SEPARATOR}")
                }
                true
            } catch (e: Exception) {
                println("Error escribiendo archivo de empresas: ${e.message}")
                false
            }
        }
    }

    object EmployedPersistence : IActionsFiles<Employed> {
        private val file = File(CommonConstants.EMPLOYED_FILE)

        init {
            file.parentFile.mkdirs()
        }

        // Método para generar código automático
        private fun generateNextCode(): Int {
            val employees = readAll()
            return if (employees.isEmpty()) 1 else employees.maxByOrNull { it.code }!!.code + 1
        }

        override fun create(entity: Employed): Boolean {
            if (findById(entity.code.toString()) != null) {
                return false
            }

            return try {
                file.appendText("${entity.code}${CommonConstants.SEMICOLON}${entity.name}${CommonConstants.SEMICOLON}${entity.placeWork}${CommonConstants.SEMICOLON}${entity.salary}${CommonConstants.SEMICOLON}${entity.oldInCompany}${CommonConstants.SEMICOLON}${entity.codeCompany}${CommonConstants.LINE_SEPARATOR}")
                true
            } catch (e: Exception) {
                println("Error creando empleado: ${e.message}")
                false
            }
        }

        // Método para crear con código automático
        fun createAutoCode(name: String, placeWork: String, salary: String, oldInCompany: String, codeCompany: Int): Boolean {
            val code = generateNextCode()
            val employed = Employed(code, name, placeWork, salary, oldInCompany, codeCompany)
            return create(employed)
        }

        override fun readAll(): List<Employed> {
            return if (file.exists()) {
                file.readLines().map { line ->
                    val parts = line.split(CommonConstants.SEMICOLON)
                    Employed(parts[0].toInt(), parts[1], parts[2], parts[3], parts[4], parts[5].toInt())
                }.sortedBy { it.code }
            } else {
                emptyList()
            }
        }

        override fun update(entity: Employed): Boolean {
            val employees = readAll().toMutableList()
            val index = binarySearch(employees, entity.code) { employed, code -> employed.code.compareTo(code) }

            if (index != -1) {
                employees[index] = entity
                return writeAll(employees)
            }
            return false
        }

        override fun delete(id: String): Boolean {
            val employees = readAll().toMutableList()
            val index = binarySearch(employees, id.toInt()) { employed, code -> employed.code.compareTo(code) }

            if (index != -1) {
                employees.removeAt(index)
                return writeAll(employees)
            }
            return false
        }

        override fun findById(id: String): Employed? {
            val employees = readAll()
            val index = binarySearch(employees, id.toInt()) { employed, code -> employed.code.compareTo(code) }
            return if (index != -1) employees[index] else null
        }

        override fun findAll(): List<Employed> = readAll()

        private fun writeAll(employees: List<Employed>): Boolean {
            return try {
                file.writeText("")
                employees.forEach { employed ->
                    file.appendText("${employed.code}${CommonConstants.SEMICOLON}${employed.name}${CommonConstants.SEMICOLON}${employed.placeWork}${CommonConstants.SEMICOLON}${employed.salary}${CommonConstants.SEMICOLON}${employed.oldInCompany}${CommonConstants.SEMICOLON}${employed.codeCompany}${CommonConstants.LINE_SEPARATOR}")
                }
                true
            } catch (e: Exception) {
                println("Error escribiendo archivo de empleados: ${e.message}")
                false
            }
        }
    }

    private fun <T, K : Comparable<K>> binarySearch(
        list: List<T>,
        key: K,
        comparator: (T, K) -> Int
    ): Int {
        var low = 0
        var high = list.size - 1

        while (low <= high) {
            val mid = (low + high) / 2
            val cmp = comparator(list[mid], key)

            when {
                cmp < 0 -> low = mid + 1
                cmp > 0 -> high = mid - 1
                else -> return mid
            }
        }
        return -1
    }
}