package interfaces

interface IActionsFiles<T> {
    fun create(entity: T): Boolean
    fun readAll(): List<T>
    fun update(entity: T): Boolean
    fun delete(id: String): Boolean
    fun findById(id: String): T?
    fun findAll(): List<T>
}