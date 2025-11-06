package gui

import model.Company
import model.Employed
import model.Loggin
import persistence.HandlingPersistence
import org.jfree.chart.ChartFactory
import org.jfree.chart.ChartPanel
import org.jfree.chart.JFreeChart
import org.jfree.data.category.DefaultCategoryDataset
import org.jfree.data.general.DefaultPieDataset
import javax.swing.JFrame
import javax.swing.SwingUtilities
import java.util.*
import kotlin.system.exitProcess

object View {
    private val scanner = Scanner(System.`in`)
    private var currentUser: Loggin? = null

    @JvmStatic
    fun main(args: Array<String>) {
        showMainMenu()
    }

    private fun showMainMenu() {
        while (true) {
            println("=== SISTEMA DE GESTIÓN ===")
            println("1. Login")
            println("2. Registrar nuevo usuario")
            println("3. Salir")
            print("Seleccione una opción: ")

            when (scanner.nextLine().trim()) {
                "1" -> login()
                "2" -> registerUser()
                "3" -> exitProcess(0)
                else -> println("Opción inválida")
            }
        }
    }

    private fun login() {
        println("\n=== LOGIN ===")
        print("Usuario: ")
        val username = scanner.nextLine().trim()
        print("Contraseña: ")
        val password = scanner.nextLine().trim()

        val user = HandlingPersistence.LoginPersistence.findById(username)
        if (user != null && user.password == password) {
            currentUser = user
            println("Login exitoso!")
            showManagementMenu()
        } else {
            println("Usuario o contraseña incorrectos")
        }
    }

    private fun registerUser() {
        println("\n=== REGISTRAR USUARIO ===")
        print("Usuario: ")
        val username = scanner.nextLine().trim()
        print("Contraseña: ")
        val password = scanner.nextLine().trim()
        print("Palabra de seguridad: ")
        val securityWord = scanner.nextLine().trim()

        if (HandlingPersistence.LoginPersistence.createAutoCode(username, password, securityWord)) {
            // Obtener el usuario recién creado para mostrar el código
            val user = HandlingPersistence.LoginPersistence.findById(username)
            println("Usuario registrado exitosamente! Código asignado: ${user?.code}")
        } else {
            println("Error: El usuario ya existe")
        }
    }

    private fun showManagementMenu() {
        while (currentUser != null) {
            println("\n=== MENÚ PRINCIPAL ===")
            println("1. Gestión de Usuarios")
            println("2. Gestión de Empresas")
            println("3. Gestión de Empleados")
            println("4. Reportes Gráficos")
            println("5. Cerrar Sesión")
            print("Seleccione una opción: ")

            when (scanner.nextLine().trim()) {
                "1" -> showUserManagementMenu()
                "2" -> showCompanyManagementMenu()
                "3" -> showEmployedManagementMenu()
                "4" -> showReportsMenu()
                "5" -> {
                    currentUser = null
                    println("Sesión cerrada")
                }
                else -> println("Opción inválida")
            }
        }
    }

    private fun showUserManagementMenu() {
        while (true) {
            println("\n=== GESTIÓN DE USUARIOS ===")
            println("1. Listar usuarios")
            println("2. Actualizar usuario")
            println("3. Eliminar usuario")
            println("4. Volver")
            print("Seleccione una opción: ")

            when (scanner.nextLine().trim()) {
                "1" -> listUsers()
                "2" -> updateUser()
                "3" -> deleteUser()
                "4" -> return
                else -> println("Opción inválida")
            }
        }
    }

    private fun listUsers() {
        val users = HandlingPersistence.LoginPersistence.findAll()
        if (users.isEmpty()) {
            println("No hay usuarios registrados")
        } else {
            println("\n=== LISTA DE USUARIOS ===")
            users.forEach { user ->
                println("Código: ${user.code}, Usuario: ${user.name}")
            }
        }
    }

    private fun updateUser() {
        print("Usuario a actualizar: ")
        val username = scanner.nextLine().trim()
        val user = HandlingPersistence.LoginPersistence.findById(username)

        if (user != null) {
            print("Palabra de seguridad: ")
            val securityWord = scanner.nextLine().trim()

            if (user.securityWord == securityWord) {
                print("Nueva contraseña: ")
                val newPassword = scanner.nextLine().trim()
                val updatedUser = Loggin(user.code, user.name, newPassword, user.securityWord)

                if (HandlingPersistence.LoginPersistence.update(updatedUser)) {
                    println("Contraseña actualizada exitosamente!")
                } else {
                    println("Error al actualizar la contraseña")
                }
            } else {
                println("Palabra de seguridad incorrecta")
            }
        } else {
            println("Usuario no encontrado")
        }
    }

    private fun deleteUser() {
        print("Usuario a eliminar: ")
        val username = scanner.nextLine().trim()

        if (HandlingPersistence.LoginPersistence.delete(username)) {
            println("Usuario eliminado exitosamente!")
        } else {
            println("Error: Usuario no encontrado")
        }
    }

    private fun showCompanyManagementMenu() {
        while (true) {
            println("\n=== GESTIÓN DE EMPRESAS ===")
            println("1. Agregar empresa")
            println("2. Buscar empresa")
            println("3. Listar empresas")
            println("4. Actualizar empresa")
            println("5. Eliminar empresa")
            println("6. Volver")
            print("Seleccione una opción: ")

            when (scanner.nextLine().trim()) {
                "1" -> addCompany()
                "2" -> findCompany()
                "3" -> listCompanies()
                "4" -> updateCompany()
                "5" -> deleteCompany()
                "6" -> return
                else -> println("Opción inválida")
            }
        }
    }

    private fun addCompany() {
        println("\n=== AGREGAR EMPRESA ===")
        print("Nombre: ")
        val name = scanner.nextLine().trim()
        print("Dirección: ")
        val address = scanner.nextLine().trim()
        print("Ciudad: ")
        val city = scanner.nextLine().trim()
        print("Teléfono: ")
        val phone = scanner.nextLine().trim()
        print("Email: ")
        val email = scanner.nextLine().trim()

        if (HandlingPersistence.CompanyPersistence.createAutoCode(name, address, city, phone, email)) {
            // Buscar la empresa recién creada para mostrar el código
            val companies = HandlingPersistence.CompanyPersistence.findAll()
            val lastCompany = companies.lastOrNull { it.name == name }
            println("Empresa agregada exitosamente! Código asignado: ${lastCompany?.code}")
        } else {
            println("Error: No se pudo crear la empresa")
        }
    }

    private fun findCompany() {
        print("Código de empresa a buscar: ")
        val code = scanner.nextLine().trim()
        val company = HandlingPersistence.CompanyPersistence.findById(code)

        if (company != null) {
            println("\n=== EMPRESA ENCONTRADA ===")
            println("Código: ${company.code}")
            println("Nombre: ${company.name}")
            println("Dirección: ${company.address}")
            println("Ciudad: ${company.city}")
            println("Teléfono: ${company.phone}")
            println("Email: ${company.email}")
        } else {
            println("Empresa no encontrada")
        }
    }

    private fun listCompanies() {
        val companies = HandlingPersistence.CompanyPersistence.findAll()
        if (companies.isEmpty()) {
            println("No hay empresas registradas")
        } else {
            println("\n=== LISTA DE EMPRESAS ===")
            companies.forEach { company ->
                println("Código: ${company.code}, Nombre: ${company.name}, Ciudad: ${company.city}")
            }
        }
    }

    private fun updateCompany() {
        print("Código de empresa a actualizar: ")
        val code = scanner.nextLine().trim()
        val company = HandlingPersistence.CompanyPersistence.findById(code)

        if (company != null) {
            println("Deje en blanco para mantener el valor actual")
            print("Nombre (${company.name}): ")
            val name = scanner.nextLine().trim().ifBlank { company.name }
            print("Dirección (${company.address}): ")
            val address = scanner.nextLine().trim().ifBlank { company.address }
            print("Ciudad (${company.city}): ")
            val city = scanner.nextLine().trim().ifBlank { company.city }
            print("Teléfono (${company.phone}): ")
            val phone = scanner.nextLine().trim().ifBlank { company.phone }
            print("Email (${company.email}): ")
            val email = scanner.nextLine().trim().ifBlank { company.email }

            val updatedCompany = Company(company.code, name, address, city, phone, email)
            if (HandlingPersistence.CompanyPersistence.update(updatedCompany)) {
                println("Empresa actualizada exitosamente!")
            } else {
                println("Error al actualizar la empresa")
            }
        } else {
            println("Empresa no encontrada")
        }
    }

    private fun deleteCompany() {
        print("Código de empresa a eliminar: ")
        val code = scanner.nextLine().trim()

        if (HandlingPersistence.CompanyPersistence.delete(code)) {
            println("Empresa eliminada exitosamente!")
        } else {
            println("Error: Empresa no encontrada")
        }
    }

    private fun showEmployedManagementMenu() {
        while (true) {
            println("\n=== GESTIÓN DE EMPLEADOS ===")
            println("1. Agregar empleado")
            println("2. Buscar empleado")
            println("3. Listar empleados")
            println("4. Actualizar empleado")
            println("5. Eliminar empleado")
            println("6. Volver")
            print("Seleccione una opción: ")

            when (scanner.nextLine().trim()) {
                "1" -> addEmployed()
                "2" -> findEmployed()
                "3" -> listEmployed()
                "4" -> updateEmployed()
                "5" -> deleteEmployed()
                "6" -> return
                else -> println("Opción inválida")
            }
        }
    }

    private fun addEmployed() {
        println("\n=== AGREGAR EMPLEADO ===")
        print("Nombre: ")
        val name = scanner.nextLine().trim()
        print("Lugar de trabajo: ")
        val placeWork = scanner.nextLine().trim()
        print("Salario: ")
        val salary = scanner.nextLine().trim()
        print("Antigüedad en la empresa: ")
        val oldInCompany = scanner.nextLine().trim()
        print("Código de empresa: ")
        val codeCompany = scanner.nextLine().trim().toInt()

        // Verificar que la empresa existe
        if (HandlingPersistence.CompanyPersistence.findById(codeCompany.toString()) == null) {
            println("Error: La empresa con código $codeCompany no existe")
            return
        }

        if (HandlingPersistence.EmployedPersistence.createAutoCode(name, placeWork, salary, oldInCompany, codeCompany)) {
            // Buscar el empleado recién creado para mostrar el código
            val employees = HandlingPersistence.EmployedPersistence.findAll()
            val lastEmployee = employees.lastOrNull { it.name == name && it.codeCompany == codeCompany }
            println("Empleado agregado exitosamente! Código asignado: ${lastEmployee?.code}")
        } else {
            println("Error: No se pudo crear el empleado")
        }
    }

    private fun findEmployed() {
        print("Código de empleado a buscar: ")
        val code = scanner.nextLine().trim()
        val employed = HandlingPersistence.EmployedPersistence.findById(code)

        if (employed != null) {
            println("\n=== EMPLEADO ENCONTRADO ===")
            println("Código: ${employed.code}")
            println("Nombre: ${employed.name}")
            println("Lugar de trabajo: ${employed.placeWork}")
            println("Salario: ${employed.salary}")
            println("Antigüedad: ${employed.oldInCompany}")
            println("Código empresa: ${employed.codeCompany}")
        } else {
            println("Empleado no encontrado")
        }
    }

    private fun listEmployed() {
        val employees = HandlingPersistence.EmployedPersistence.findAll()
        if (employees.isEmpty()) {
            println("No hay empleados registrados")
        } else {
            println("\n=== LISTA DE EMPLEADOS ===")
            employees.forEach { employed ->
                println("Código: ${employed.code}, Nombre: ${employed.name}, Lugar: ${employed.placeWork}")
            }
        }
    }

    private fun updateEmployed() {
        print("Código de empleado a actualizar: ")
        val code = scanner.nextLine().trim()
        val employed = HandlingPersistence.EmployedPersistence.findById(code)

        if (employed != null) {
            println("Deje en blanco para mantener el valor actual")
            print("Nombre (${employed.name}): ")
            val name = scanner.nextLine().trim().ifBlank { employed.name }
            print("Lugar de trabajo (${employed.placeWork}): ")
            val placeWork = scanner.nextLine().trim().ifBlank { employed.placeWork }
            print("Salario (${employed.salary}): ")
            val salary = scanner.nextLine().trim().ifBlank { employed.salary }
            print("Antigüedad (${employed.oldInCompany}): ")
            val oldInCompany = scanner.nextLine().trim().ifBlank { employed.oldInCompany }
            print("Código empresa (${employed.codeCompany}): ")
            val codeCompanyStr = scanner.nextLine().trim()
            val codeCompany = if (codeCompanyStr.isBlank()) employed.codeCompany else codeCompanyStr.toInt()

            // Verificar que la nueva empresa existe
            if (HandlingPersistence.CompanyPersistence.findById(codeCompany.toString()) == null) {
                println("Error: La empresa con código $codeCompany no existe")
                return
            }

            val updatedEmployed = Employed(employed.code, name, placeWork, salary, oldInCompany, codeCompany)
            if (HandlingPersistence.EmployedPersistence.update(updatedEmployed)) {
                println("Empleado actualizado exitosamente!")
            } else {
                println("Error al actualizar el empleado")
            }
        } else {
            println("Empleado no encontrado")
        }
    }

    private fun deleteEmployed() {
        print("Código de empleado a eliminar: ")
        val code = scanner.nextLine().trim()

        if (HandlingPersistence.EmployedPersistence.delete(code)) {
            println("Empleado eliminado exitosamente!")
        } else {
            println("Error: Empleado no encontrado")
        }
    }

    private fun showReportsMenu() {
        while (true) {
            println("\n=== REPORTES GRÁFICOS ===")
            println("Los gráficos se abrirán en ventanas separadas")
            println("1. Mostrar todos los gráficos")
            println("2. Gráfico de barras - Empleados por empresa")
            println("3. Gráfico de líneas - Salarios por lugar")
            println("4. Gráfico de torta - Distribución de empleados")
            println("5. Volver")
            print("Seleccione una opción: ")

            when (scanner.nextLine().trim()) {
                "1" -> {
                    showCompanyBarChart()
                    showEmployedLineChart()
                    showCompanyPieChart()
                }
                "2" -> showCompanyBarChart()
                "3" -> showEmployedLineChart()
                "4" -> showCompanyPieChart()
                "5" -> return
                else -> println("Opción inválida")
            }
        }
    }

    private fun showCompanyBarChart() {
        SwingUtilities.invokeLater {
            val dataset = DefaultCategoryDataset()
            val companies = HandlingPersistence.CompanyPersistence.findAll()

            if (companies.isEmpty()) {
                println("No hay empresas para mostrar en el gráfico de barras")
                return@invokeLater
            }

            companies.forEach { company ->
                val employeesCount = HandlingPersistence.EmployedPersistence.findAll()
                    .count { it.codeCompany == company.code }
                dataset.addValue(employeesCount.toDouble(), "Empleados", company.name)
            }

            val chart: JFreeChart = ChartFactory.createBarChart(
                "Número de Empleados por Empresa",
                "Empresa",
                "Cantidad de Empleados",
                dataset
            )

            displayChart(chart, "Gráfico de Barras - Empleados por Empresa")
        }
    }

    private fun showEmployedLineChart() {
        SwingUtilities.invokeLater {
            val dataset = DefaultCategoryDataset()
            val employees = HandlingPersistence.EmployedPersistence.findAll()

            if (employees.isEmpty()) {
                println("No hay empleados para mostrar en el gráfico de líneas")
                return@invokeLater
            }

            // Agrupar por lugar de trabajo
            val byPlace = employees.groupBy { it.placeWork }

            byPlace.forEach { (place, emps) ->
                val avgSalary = emps.map { it.salary.toDoubleOrNull() ?: 0.0 }.average()
                dataset.addValue(avgSalary, "Salario Promedio", place)
            }

            val chart: JFreeChart = ChartFactory.createLineChart(
                "Salario Promedio por Lugar de Trabajo",
                "Lugar de Trabajo",
                "Salario Promedio",
                dataset
            )

            displayChart(chart, "Gráfico de Líneas - Salarios por Lugar")
        }
    }

    private fun showCompanyPieChart() {
        SwingUtilities.invokeLater {
            val dataset = DefaultPieDataset<String>()
            val companies = HandlingPersistence.CompanyPersistence.findAll()

            if (companies.isEmpty()) {
                println("No hay empresas para mostrar en el gráfico de torta")
                return@invokeLater
            }

            companies.forEach { company ->
                val employeesCount = HandlingPersistence.EmployedPersistence.findAll()
                    .count { it.codeCompany == company.code }
                dataset.setValue("${company.name} ($employeesCount)", employeesCount.toDouble())
            }

            val chart: JFreeChart = ChartFactory.createPieChart(
                "Distribución de Empleados por Empresa",
                dataset,
                true,
                true,
                false
            )

            displayChart(chart, "Gráfico de Torta - Distribución de Empleados")
        }
    }

    private fun displayChart(chart: JFreeChart, title: String) {
        val frame = JFrame(title)
        frame.defaultCloseOperation = JFrame.DISPOSE_ON_CLOSE

        val chartPanel = ChartPanel(chart)
        chartPanel.preferredSize = java.awt.Dimension(800, 600)
        frame.contentPane.add(chartPanel)

        frame.pack()
        frame.setLocationRelativeTo(null)
        frame.isVisible = true

        println("Gráfico mostrado: $title")
    }
}