---
layout: intro
class: section-intro
---

# Language

## What changed in your code this year

<!--
- Six features: fewer silent bugs, less boilerplate
- All compiled with 2.5.0-RC2
-->

---
class: code-slide code-large
---

# Unused return values

<Warning text="email.trim()" message="Unused return value of 'trim'." :until="1">
<Warning text="email.lowercase()" message="Unused return value of 'lowercase'." :until="1">
<Warning text="order.cancel()" message="Unused return value of 'cancel'." :at="2">

````md magic-move
```kotlin no-compile
fun normalize(email: String): String {
    email.trim()
    email.lowercase()
    return email
}
```
```kotlin no-compile
fun normalize(email: String): String =
    email.trim().lowercase()
```
```kotlin no-compile
@file:MustUseReturnValues

data class Order(val id: Long, val status: Status) {
    fun cancel(): Order = copy(status = Status.CANCELLED)
}

fun handle(order: Order, repository: OrderRepository) {
    order.cancel()
    repository.save(order)
}
```
````

</Warning>
</Warning>
</Warning>

<!--
- Strings are immutable: both results are thrown away
- 2.5: checker on by default, stdlib results are must-use (preview since 2.3)
- [click] Fix: use the result
- [click] Your own code: @MustUseReturnValues on a file or class, or -Xreturn-value-checker=full
- Opt out: @IgnorableReturnValue, or val _ = at the call site
-->

---
class: code-slide code-large
---

# Name-based destructuring

````md magic-move
```kotlin no-compile
data class User(val username: String, val email: String)

val (email, username) = user
println(email) // alice
```
```kotlin no-compile
data class User(val username: String, val email: String)

(val email, val username) = user
println(email) // alice@example.com
```
```kotlin no-compile
data class User(val username: String, val email: String)

(val mail = email, val name = username) = user
println(mail) // alice@example.com
```
```kotlin no-compile
data class User(val username: String, val email: String)

val [username, email] = user
println(email) // alice@example.com
```
````

<!--
- Positional: reorder a DTO and the values swap silently
- [click] (val ...) matches property names, stable in 2.5
- [click] Rename inside the parentheses
- [click] Positional stays, explicit with brackets
- Later: name-mismatch warnings, then val (a, b) itself becomes name-based
-->

---
class: code-slide code-large
---

# Explicit backing fields

<SmartCast text="lines" :line="6" :at="1">

````md magic-move
```kotlin no-compile
class Order {
    private val _lines = mutableListOf<OrderLine>()
    val lines: List<OrderLine> get() = _lines

    fun add(line: OrderLine) {
        _lines += line
    }
}
```
```kotlin no-compile
class Order {
    val lines: List<OrderLine>
        field = mutableListOf()

    fun add(line: OrderLine) {
        lines += line
    }
}
```
````

</SmartCast>

<!--
- The _lines pattern: two names for one thing
- [click] One property: public List, private MutableList field
- Smart cast to the field type inside the class
- Stable since 2.4; classic case is StateFlow over MutableStateFlow
- Only for val, field is always private
- Handover: one catch for JPA users, next slide
-->

---
class: code-slide code-large
---

# Backing fields in entities

<InlineCompilerError text="field = mutableListOf()" message="Properties with explicit backing fields must be final.">

```kotlin no-compile
@Entity
class Author {
    @Id @GeneratedValue
    var id: Long? = null

    @OneToMany(mappedBy = "author")
    val books: List<Book>
        field = mutableListOf()
}
```

</InlineCompilerError>

<!--
- Say it: being upfront, one place where this doesn't work yet: JPA entities
- kotlin-jpa (and kotlin-spring) make the property open, explicit backing fields need final: error on the field (KT-85197)
- We're working on it: this code should compile as written, no change on your side (KT-90583, planned for 2.5.20)
- My tickets, feedback welcome
-->

---
class: code-slide code-dense
---

# Compile-time constants

<InlineCompilerError text="&quot;&quot;&quot;\nSELECT u FROM User u\nWHERE u.active = true\n&quot;&quot;&quot;.trimIndent()" message="Annotation argument must be a compile-time constant." :until="1">

```kotlin no-compile
interface UserRepository : CrudRepository<User, Long> {
    @Query("""
        SELECT u FROM User u
        WHERE u.active = true
    """.trimIndent())
    fun findActive(): List<User>
}
```

</InlineCompilerError>

<div v-click="1" class="punchline reveal-below">Kotlin 2.5: evaluated at compile time</div>

<!--
- Annotation arguments must be constants; that's the 2.3 error
- Workarounds: one-line queries, or a const val without trimIndent
- [click] 2.5: pure stdlib calls run at compile time, like trimIndent and unsigned math
- Experimental in 2.4, stable in 2.5
- No user-defined const fun yet
-->

---
class: code-slide
---

# Collection literals

<TypeHint :line="1" text="ids" type="List<Int>" :at="1" :until="2">

````md magic-move
```kotlin no-compile
val ids = listOf(1, 2, 3)
val tags: MutableList<String> = mutableListOf()
grant(user, setOf(Role.ADMIN, Role.USER))
```
```kotlin no-compile
val ids = [1, 2, 3]
val tags: MutableList<String> = []
grant(user, [Role.ADMIN, Role.USER])
```
```kotlin no-compile
class Path(val segments: List<String>) {
    companion object {
        operator fun of(vararg segments: String) = Path(segments.toList())
    }
}

val api: Path = ["api", "v1", "users"]
```
````

</TypeHint>

<!--
- Experimental since 2.4 (-Xcollection-literals), Beta planned for 2.6
- [click] Expected type picks the collection; no expected type means List
- [click] Your own types: operator fun of in the companion
- Java collection types can't be targets yet (KT-80494)
-->

---
class: code-slide
---

# Context parameters

<TypeHint :line="8" context="CurrentUser" :until="1">

````md magic-move
```kotlin no-compile
context(user: CurrentUser)
fun placeOrder(cart: Cart): Order {
    require(user.canOrder)
    return Order(owner = user.id, lines = cart.lines)
}

fun checkout(currentUser: CurrentUser, cart: Cart): Order =
    context(currentUser) {
        placeOrder(cart)
    }
```
```kotlin no-compile
context(user: CurrentUser)
fun placeOrder(cart: Cart): Order {
    require(user.canOrder)
    return Order(owner = user.id, lines = cart.lines)
}

fun checkout(currentUser: CurrentUser, cart: Cart): Order =
    placeOrder(cart, user = currentUser)
```
````

</TypeHint>

<!--
- Stable since 2.4: current user, tenant, transaction, without threading parameters through
- Context receivers are gone since 2.3.20; this is the replacement
- [click] Explicit context argument by name, no context block (experimental, stable planned for 2.6)
- 2.3.20 changed overload resolution: same signature with and without context is now ambiguous
-->
