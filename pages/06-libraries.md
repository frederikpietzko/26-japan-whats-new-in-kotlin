---
layout: intro
class: section-intro
---

# Libraries

## Two shoutouts

<!--
- Two libraries I work on, both aimed at Kotlin backends
-->

---
class: code-slide code-dense
---

# Exposed + Spring Data

````md magic-move
```kotlin no-compile
object Customers : LongIdTable("customers") {
    val name = varchar("name", 255)
    val email = varchar("email", 255).uniqueIndex()
    val age = integer("age")
}

data class Customer(
    val id: Long? = null,
    val name: String,
    val email: String,
    val age: Int,
)
```
```kotlin no-compile
@ExposedRepository(table = Customers::class)
interface CustomerRepository : ExposedCrudRepository<Customer, Long> {
    fun findByEmail(email: String): Customer?
    fun findByAgeGreaterThan(age: Int, pageable: Pageable): Page<Customer>

    fun olderThan(age: Int): List<Customer> = query {
        Customers.selectAll().where { Customers.age greater age }.toList()
    }
}
```
````

<!--
- Exposed: tables are Kotlin objects, rows map to plain data classes, no proxies
- [click] Coming: Spring Data repositories, with derived queries, paging, projections, auditing
- query { } drops into the type-safe DSL when a method name isn't enough
- Spring Boot 4 starter, works in a GraalVM native image
- In development (EXPOSED-1045)
-->

---
class: code-slide code-dense
---

# kotlinx.rpc for gRPC

````md magic-move
```proto no-compile
service ImageRecognizer {
  rpc recognize(Image) returns (RecogniseResult);
}
```
```kotlin no-compile
class ImageRecognizerImpl : ImageRecognizer {
    override suspend fun recognize(image: Image): RecogniseResult =
        RecogniseResult { category = if (image.data[0].toInt() == 0) 0 else 1 }
}

val server = GrpcServer(8080) {
    services { registerService<ImageRecognizer> { ImageRecognizerImpl() } }
}
```
```kotlin no-compile
val client = GrpcClient("localhost", 8080) { credentials = plaintext() }
val recognizer = client.withService<ImageRecognizer>()

val result = recognizer.recognize(Image { data = ByteString(0, 1, 2, 3) })
```
````

<!--
- .proto in, Kotlin out: suspend functions, Flow for streaming, builders for messages
- [click] Server: implement the generated interface, register it
- [click] Client: withService, same interface
- JVM, Android, Apple, Linux today; JS and Wasm not yet
- Spring Boot starter in progress (that's me)
-->
