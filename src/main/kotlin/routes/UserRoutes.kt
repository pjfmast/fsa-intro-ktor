package avans.avd.fsa.routes

import avans.avd.fsa.models.User
import avans.avd.fsa.models.UserRepository
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route

// when business logic is needed: routing depends on service (and service depends on repository)
fun Route.userRoutes(userRepository: UserRepository) {
    route("/users") {
        get {
            val users = userRepository.findAll()
            call.respond(users)
        }

        /**
         * Get a single user.
         *
         * @path id The ID of the user\
         * @response 400 The user ID must be a valid number
         * @response 404 The user was not found
         * @response 200 [User] The user.
         */
        get("/{id}") {

            val id: Long = call.parameters["id"]?.toLongOrNull()
                ?: return@get call.respond(HttpStatusCode.BadRequest)

            val user = userRepository.findById(id)
                ?: return@get call.respond(HttpStatusCode.NotFound)

            call.respond(status = HttpStatusCode.OK, message = user)
        }

        /**
         * Create a new user.
         *
         * @response 400 The user data is invalid
         * @response 201 [User] The created user.
         */
        post {
            val user = call.receive<User>()

            val createdUser = userRepository.create(user)
            call.respond(HttpStatusCode.Created, createdUser)
        }

    }
}