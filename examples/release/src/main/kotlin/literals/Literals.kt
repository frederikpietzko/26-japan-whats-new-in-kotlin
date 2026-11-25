package literals

enum class Role { ADMIN, USER }
class User

fun grant(user: User, roles: Set<Role>) {
    println("$user $roles")
}

fun before(user: User) {
    val ids = listOf(1, 2, 3)
    val tags: MutableList<String> = mutableListOf()
    grant(user, setOf(Role.ADMIN, Role.USER))
    println("$ids $tags")
}

fun after(user: User) {
    val ids = [1, 2, 3]
    val tags: MutableList<String> = []
    grant(user, [Role.ADMIN, Role.USER])
    println("$ids $tags")
}

class Path(val segments: List<String>) {
    companion object {
        operator fun of(vararg segments: String) = Path(segments.toList())
    }
}

val api: Path = ["api", "v1", "users"]
