data class User(val username: String, val email: String)

val user = User("alice", "alice@example.com")

fun main() {
    // Same line as the positional example in release/, prints the email here
    val (email, username) = user
    println(email)
}
