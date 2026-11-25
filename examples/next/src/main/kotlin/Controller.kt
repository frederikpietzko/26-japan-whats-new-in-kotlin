package richerrors

import org.springframework.http.HttpStatus.FORBIDDEN
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
class UserController {
    @GetMapping("/users/{id}")
    fun get(@PathVariable id: Long): ResponseEntity<User> =
        when (val user = loadUser(id)) {
            is User -> ResponseEntity.ok(user)
            is NotFound -> ResponseEntity.notFound().build()
            is PermissionDenied -> ResponseEntity.status(FORBIDDEN).build()
        }
}
