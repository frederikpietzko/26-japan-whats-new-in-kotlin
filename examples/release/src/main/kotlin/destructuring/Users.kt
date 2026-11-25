package destructuring

data class User(val username: String, val email: String)

fun positional(user: User) {
    val (email, username) = user
    println(email)
    println(username)
}

fun nameBased(user: User) {
    (val email, val username) = user
    println(email)
    println(username)
}

fun renamed(user: User) {
    (val mail = email, val name = username) = user
    println(mail)
    println(name)
}

fun main() {
    val user = User("alice", "alice@example.com")
    positional(user)
    nameBased(user)
    renamed(user)
}

fun brackets(user: User) {
    val [username, email] = user
    println(username)
    println(email)
}
