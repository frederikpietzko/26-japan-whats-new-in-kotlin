---
layout: intro
class: section-intro
---

# Language

## What changed in your code this year

<!--
- Fewer silent bugs, less boilerplate
- All compiled with 2.5.0-RC2
-->

---
class: code-slide code-large
kodee: false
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

<div v-click="3" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xreturn-value-checker=full")
}
```

</div>

<!--
- Strings are immutable: both results are thrown away
- 2.5: checker on by default, stdlib results are must-use (preview since 2.3)
- [click] Fix: use the result
- [click] Your own code: @MustUseReturnValues on a file or class
- [click] Or the whole project at once: -Xreturn-value-checker=full
- Opt out: @IgnorableReturnValue, or val _ = at the call site
-->

---
class: code-slide
---

# Strict equality

<Warning text="order.id == user.id" message="Comparison is always unsuccessful because 'OrderId' and 'UserId' are incompatible types with structural equality." :at="1" :until="2">

````md magic-move
```kotlin no-compile
data class UserId(val value: Long)
data class OrderId(val value: Long)

if (order.id == user.id) {
    refund(order)
}
```
```kotlin no-compile
data class UserId(val value: Long)
data class OrderId(val value: Long)

if (order.id == user.id) {
    refund(order)
}
```
```kotlin no-compile
data class UserId(val value: Long)
data class OrderId(val value: Long)

if (order.ownerId == user.id) {
    refund(order)
}
```
````

</Warning>

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xstrict-equality-for-structural-classes")
}
```

</div>

<!--
- Say it: typed IDs, and still comparing the wrong ones: it compiles, it is always false, nobody gets a refund
- Today: no warning, == calls equals and the compiler can't know what a hand-written equals accepts
- [click] 2.5, opt-in: -Xstrict-equality-for-structural-classes, a warning
  - Structural classes: data classes, data objects, final value classes, enums
  - Their equals only matches the same class, so different types are always unequal (!= always true)
  - New here are data classes and data objects; enums and @JvmInline value classes were already errors
- [click] The fix: the owner, not the order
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
```kotlin no-compile
data class User(val username: String, val email: String)

val (email, username) = user
println(email) // alice@example.com
```
````

<div v-click="4" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xname-based-destructuring=complete")
}
```

</div>

<!--
- Positional: reorder a DTO and the values swap silently
- [click] (val ...) matches property names, stable in 2.5
- [click] Rename inside the parentheses
- [click] Positional stays, explicit with brackets
- [click] Back to the first line, now with -Xname-based-destructuring=complete: the short form matches by name too
  - Same code, prints alice@example.com instead of alice
  - The plan: this becomes the default later, positional destructuring keeps the brackets
  - In between: name-mismatch mode warns when the names don't match the properties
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
class: code-slide code-large
---

# Stable since 2.3

````md magic-move
```kotlin no-compile
fun label(status: Status): String {
    if (status == Status.CANCELLED) return "cancelled"
    return when (status) {
        Status.OPEN -> "open"
        Status.PAID -> "paid"
    }
}
```
```kotlin no-compile
fun findUser(id: String?): User? =
    id?.toLongOrNull()?.let { users.findByIdOrNull(it) }
```
```kotlin no-compile
fun findUser(id: String?): User? =
    users.findByIdOrNull(id?.toLongOrNull() ?: return null)
```
```kotlin no-compile
class UserCache {
    typealias Entries = MutableMap<Long, User>

    private val entries: Entries = ConcurrentHashMap()
}
```
````

<!--
- Three small ones that went stable in 2.3, no flags
- Data-flow exhaustiveness: CANCELLED was handled above, so the when needs no else
- [click] Guarding an argument today: ?.let, and the actual call ends up in a lambda
- [click] 2.3: return inside an expression body, when the return type is explicit
  - The call reads straight, the guard sits on the argument it guards
  - findUser("1") is alice, findUser("x") is null
  - Kotlin 2.1 said: Returns are prohibited for functions with an expression body. Use block body
- [click] Nested type aliases: the alias lives where it's used, not at file level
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

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xcollection-literals")
}
```

</div>

<!--
- Experimental since 2.4, Beta planned for 2.6
- [click] -Xcollection-literals; the expected type picks the collection, no expected type means List
- [click] Your own types: operator fun of in the companion
- Java collection types can't be targets yet (KT-80494)
-->

---
class: code-slide code-large
---

# Context-sensitive resolution

````md magic-move
```kotlin no-compile
fun label(status: Status) = when (status) {
    Status.OPEN -> "open"
    Status.PAID -> "paid"
    Status.CANCELLED -> "cancelled"
}
```
```kotlin no-compile
fun label(status: Status) = when (status) {
    OPEN -> "open"
    PAID -> "paid"
    CANCELLED -> "cancelled"
}
```
```kotlin no-compile
fun cancel(order: Order) = order.copy(status = CANCELLED)

fun isOpen(order: Order) = order.status == OPEN
```
````

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xcontext-sensitive-resolution")
}
```

</div>

<!--
- Say it: the compiler knows the type, so the Status. prefix is noise
- [click] Experimental since 2.2: -Xcontext-sensitive-resolution
  - Enum entries and sealed subclasses of the expected type
- [click] Also for arguments and comparisons: the expected type is known there too
- 2.3: a warning when an import makes it ambiguous (KT-77821)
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

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xexplicit-context-arguments")
}
```

</div>

<!--
- Stable since 2.4: current user, tenant, transaction, without threading parameters through
- Context receivers are gone since 2.3.20; this is the replacement
- [click] Explicit context argument by name, no context block: -Xexplicit-context-arguments (experimental, stable planned for 2.6)
- 2.3.20 changed overload resolution: same signature with and without context is now ambiguous
-->
