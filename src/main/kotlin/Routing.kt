package avans.avd.fsa

import avans.avd.fsa.models.InMemoryIncidentRepository
import avans.avd.fsa.models.InMemoryUserRepository
import avans.avd.fsa.routes.incidentRoutes
import avans.avd.fsa.routes.userRoutes
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        userRoutes(InMemoryUserRepository)
        incidentRoutes(InMemoryIncidentRepository)

        get("/") {
            call.respondText("""
                Welcome to the incident app!
                This app allows you to manage incidents efficiently.
                
                user-routes: /users or /users/{id}
                incident-routes: /incidents or /incidents/{id}
                
                """.trimIndent())
        }
        // the tailcard pattern matches anything:
        get("{...}") {
            call.respondRedirect("/", permanent = false)
        }
    }
}
