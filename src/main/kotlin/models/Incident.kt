package avans.avd.fsa.models

import kotlinx.serialization.Serializable
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@Serializable
@OptIn(ExperimentalTime::class)
data class Incident(
    // the user who reported this Incident
    val reportedBy: Long?,

    val category: String,
    val description: String,

    val latitude: Double,
    val longitude: Double,

    val priority: Priority = Priority.NORMAL,
    val status: Status = Status.OPEN,
    val images: MutableList<String> = mutableListOf(),

    // metadata about creating, updating and completing the Incident report
    val createdAt: Instant = Clock.System.now(),
    val updatedAt: Instant = Clock.System.now(),
    val completedAt: Instant? = null,

    val id: Long = 0L
) {
    val dueAt: Instant
        // Apply the appropriate duration based on priority
        get() = when (priority) {
            Priority.LOW -> createdAt.plus(42.days)  // 6 weeks = 42 days
            Priority.NORMAL -> createdAt.plus(7.days)  // 1 week = 7 days
            Priority.HIGH -> createdAt.plus(3.days)
            Priority.CRITICAL -> createdAt.plus(12.hours)
        }
}

enum class Priority {
    LOW, NORMAL, HIGH, CRITICAL
}

enum class Status { OPEN, ASSIGNED, DONE }