package avans.avd.fsa.models

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val username: String,
    val password: String,
    val email: String,
    val role: Role = Role.USER,

    val id: Long = 0L,
)

enum class Role {
    USER,
    OFFICIAL,
    ADMIN
}