package inlinevalues

inline value class UserId(val raw: Long)

fun main() {
    println(UserId(42))
}
