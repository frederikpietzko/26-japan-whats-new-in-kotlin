@file:OptIn(ExperimentalUuidApi::class, ExperimentalStdlibApi::class)

package stdlib

import kotlin.time.Clock
import kotlin.time.Instant
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid
import kotlin.uuid.toJavaUuid

data class User(val name: String, val createdAt: Instant)
data class Response(val participantId: Int)

fun main() {
    val id = Uuid.generateV7()
    val header = Uuid.parseOrNull("not-a-uuid")
    val now: Instant = Clock.System.now()
    println("$id $header $now")
    println(id.toJavaUuid())

    val users = listOf(User("a", now), User("b", now + kotlin.time.Duration.parse("1s")))
    println(users.isSortedBy { it.createdAt })

    val responses = listOf(Response(1), Response(2), Response(1))
    println(responses.allDistinctBy { it.participantId })

    val cache = mutableMapOf<String, String?>("alice" to null)
    println(cache.getOrPutIfNull("alice") { "loaded" })

    val tags = mutableSetOf("kotlin", "jvm")
    val added = tags.add("spring").onTrue { println("tag added") }
    println(added)
    println(ifOrNull("spring" in tags) { "Spring tag" })
}
