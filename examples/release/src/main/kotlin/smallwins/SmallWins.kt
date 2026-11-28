package smallwins

import java.util.concurrent.ConcurrentHashMap

enum class Status { OPEN, PAID, CANCELLED }

fun label(status: Status): String {
    if (status == Status.CANCELLED) return "cancelled"
    return when (status) {
        Status.OPEN -> "open"
        Status.PAID -> "paid"
    }
}

class User(val name: String)

object users {
    private val all = mapOf(1L to User("alice"))
    fun findByIdOrNull(id: Long): User? = all[id]
}

fun findUserBefore(id: String?): User? =
    id?.toLongOrNull()?.let { users.findByIdOrNull(it) }

fun findUser(id: String?): User? =
    users.findByIdOrNull(id?.toLongOrNull() ?: return null)

class UserCache {
    typealias Entries = MutableMap<Long, User>

    private val entries: Entries = ConcurrentHashMap()

    fun put(id: Long, user: User) {
        entries[id] = user
    }
}

fun main() {
    println(label(Status.PAID))
    println(findUserBefore("1")?.name + " " + findUserBefore("x"))
    println(findUser("1")?.name + " " + findUser("x"))
}
