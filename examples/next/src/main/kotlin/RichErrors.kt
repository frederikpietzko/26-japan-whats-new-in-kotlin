package richerrors

data class User(val id: Long, val email: String)

error object NotFound
error class PermissionDenied(val reason: String)

fun loadUser(id: Long): User | NotFound | PermissionDenied =
    when {
        id < 0 -> PermissionDenied("admins only")
        id == 0L -> NotFound
        else -> User(id, "alice@example.com")
    }

fun describe(id: Long): String =
    when (val user = loadUser(id)) {
        is User -> "Hello, ${user.email}"
        is NotFound -> "404"
        is PermissionDenied -> "403"
    }

fun emailOf(id: Long): String | NotFound | PermissionDenied =
    loadUser(id)|.email

fun ignored() {
    loadUser(1)
}

fun main() {
    println(describe(1))
    println(describe(0))
    println(describe(-1))
    println(emailOf(1))
    println(emailOf(0))
}
