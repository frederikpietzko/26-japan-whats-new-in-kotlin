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

val users = mapOf(1L to User("alice"))

fun greeting(id: Long): String =
    "Hello, ${users[id]?.name ?: return "Hello, stranger!"}!"

class UserCache {
    typealias Entries = MutableMap<Long, User>

    private val entries: Entries = ConcurrentHashMap()

    fun put(id: Long, user: User) {
        entries[id] = user
    }
}

fun main() {
    println(label(Status.PAID))
    println(greeting(1))
    println(greeting(2))
}
