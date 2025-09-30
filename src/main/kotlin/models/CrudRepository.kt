package avans.avd.fsa.models

interface CrudRepository<T, ID> {
    suspend fun findAll(): List<T>
    suspend fun findById(id: ID): T?
    suspend fun create(entity: T): T
    suspend fun update(entity: T)
    suspend fun delete(id: ID): Boolean
}

interface IncidentRepository: CrudRepository<Incident, Long> {
    suspend fun findIncidentsForUser(userID: Long): List<Incident>
    suspend fun changeStatus(incident: Incident, status: Status)
    suspend fun addImage(id: Long, imageFileName: String)
}

interface UserRepository: CrudRepository<User, Long> {
    suspend fun findByUsername(username: String): User?
}