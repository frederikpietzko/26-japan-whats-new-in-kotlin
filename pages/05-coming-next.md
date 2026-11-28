---
layout: intro
class: section-intro
---

# Coming next

## 2.5.20, 2.6 and beyond

<!--
- Experimental or still in design: syntax can change
- All of it compiles today, with flags, on 2.5.0-RC2 or a 2.5.20 dev build
-->

---
class: code-slide code-large
---

# Rich errors

````md magic-move
```kotlin no-compile
sealed interface UserResult
data class Found(val user: User) : UserResult
data object NotFound : UserResult
data object PermissionDenied : UserResult

fun loadUser(id: Long): UserResult
```
```kotlin no-compile
error object NotFound
error class PermissionDenied(val reason: String)

fun loadUser(id: Long): User | NotFound | PermissionDenied
```
````

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xrich-errors")
}
```

</div>

<!--
- Today: exceptions nobody sees in the signature, or a sealed wrapper around every success
- [click] Errors get their own hierarchy: error object for the plain case, error class when the error carries data
- The return type lists success and every error
- Experimental in 2.5.20, JVM only: -Xrich-errors in a 2.5.20 dev build, KEEP-0462
- Exceptions stay for bugs; rich errors are for expected failures
-->

---
class: code-slide code-dense
---

# Handling rich errors

<SmartCast text="user" :line="4" :until="1">
<InlineCompilerError text="when" :line="3" message="'when' expression must be exhaustive. Add the 'NotFound' branch or an 'else' branch." :on="1">

````md magic-move
```kotlin no-compile
@GetMapping("/users/{id}")
fun get(@PathVariable id: Long): ResponseEntity<User> =
    when (val user = loadUser(id)) {
        is User -> ResponseEntity.ok(user)
        is NotFound -> ResponseEntity.notFound().build()
        is PermissionDenied -> ResponseEntity.status(FORBIDDEN).build()
    }
```
```kotlin no-compile
@GetMapping("/users/{id}")
fun get(@PathVariable id: Long): ResponseEntity<User> =
    when (val user = loadUser(id)) {
        is User -> ResponseEntity.ok(user)
        is PermissionDenied -> ResponseEntity.status(FORBIDDEN).build()
    }
```
```kotlin no-compile
fun emailOf(id: Long): String | NotFound | PermissionDenied =
    loadUser(id)|.email
```
````

</InlineCompilerError>
</SmartCast>

<!--
- when over the union, smart cast to User in the success branch
- [click] Forget an error: compile error, not a 500 in production
- [click] |. maps the success and passes errors through; the type keeps them
- Planned: ifError { return it } for early exit, not in dev builds yet
- Java sees Object, such functions are hidden from Java for now
-->

---
class: code-slide
---

# inline value class

````md magic-move
```kotlin no-compile
@JvmInline
value class UserId(val raw: Long)

fun findUser(id: UserId): User?
```
```kotlin no-compile
inline value class UserId(val raw: Long)

fun findUser(id: UserId): User?
```
```kotlin no-compile
inline value class UserId(val raw: Long)

value class Money(val amount: BigDecimal, val currency: Currency)
```
````

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-XXLanguage:+ExplicitInlineValueClassesSyntax")
}
```

</div>

<!--
- Today: @JvmInline value class, one field, a plain Long at runtime
- [click] 2.5.20 Beta: inline value class, the same spelling on every platform; stable planned for 2.6
  - Dev builds need the language flag; the release flag may differ
- [click] A plain value class will mean a full value class with several fields
- 2.6: functions taking inline classes callable from Java without mangled names (@JvmExposeBoxed)
-->

---
class: code-slide code-dense
---

# Full value classes

<InlineCompilerError text="a === b" message="Identity equality for arguments of types 'Money' and 'Money' is prohibited." :on="1">
<InlineCompilerError text="a.copy(amount = ONE)" message="Unresolved reference 'copy' on receiver of type 'Money'." :on="1">

````md magic-move
```kotlin no-compile
data class Money(val amount: BigDecimal, val currency: Currency)

a == b
a === b
a.copy(amount = ONE)
```
```kotlin no-compile
value class Money(val amount: BigDecimal, val currency: Currency)

a == b
a === b
a.copy(amount = ONE)
```
```kotlin no-compile
sealed interface PaymentResult
value class Paid(val receipt: String) : PaymentResult
value object Declined : PaymentResult
```
````

</InlineCompilerError>
</InlineCompilerError>

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xfull-value-classes")
}
```

</div>

<!--
- A data class has identity: ===, synchronized, copy, componentN
- [click] value class: no identity, === is an error; equals, hashCode, toString generated
- No copy, no componentN: name-based destructuring now, copy vars later
- [click] value object, sealed value hierarchies
- 2.5.0 with -Xfull-value-classes, Beta planned for 2.6
-->

---
class: diagram-slide
---

# Valhalla

<ValhallaLayout />

<div class="dg flags">
  <span class="dg-chip code">-Xvalhalla-value-classes</span>
  <span class="dg-chip code">jvmTarget 28</span>
  <span class="dg-chip code">--enable-preview</span>
</div>

<!--
- No identity promised today, so the JVM can flatten later
- Today: every Money is its own heap object behind a pointer
- JEP 401: value classes without identity, the JVM can store the fields inline
- KEEP-0471: same source, recompile for a Valhalla JDK (preview flags at the bottom)
- @WillBecomeValue: warns on === and synchronized for classes that will turn into values
-->

---
class: code-slide
---

# Companion blocks

````md magic-move
```kotlin no-compile
data class Money(val amount: BigDecimal, val currency: Currency) {
    companion object {
        val Zero = Money(BigDecimal.ZERO, EUR)
        fun euros(amount: String) = Money(BigDecimal(amount), EUR)
    }
}
```
```kotlin no-compile
data class Money(val amount: BigDecimal, val currency: Currency) {
    companion {
        val Zero = Money(BigDecimal.ZERO, EUR)
        fun euros(amount: String) = Money(BigDecimal(amount), EUR)
    }
}
```
```kotlin no-compile
companion val UUID.Nil: UUID get() = UUID(0, 0)

println(UUID.Nil) // 00000000-0000-0000-0000-000000000000
```
````

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-Xcompanion-blocks-and-extensions")
}
```

</div>

<!--
- companion object: a real object, allocated, Money.Companion from Java
- [click] companion block: static-like members, no object behind them
- [click] companion extensions: "static" members on any type, Java classes too
- Alpha in 2.5.0 (-Xcompanion-blocks-and-extensions), Beta 2.5.20, stable planned for 2.6
- KEEP-0449
-->

---
class: code-slide code-large
---

# lateinit val

````md magic-move
```kotlin no-compile
@Component
class ReportJob {
    @Autowired
    lateinit var mailer: Mailer

    fun run() = mailer.send("weekly report")
}
```
```kotlin no-compile
@Component
class ReportJob {
    @set:Autowired
    lateinit val mailer: Mailer

    fun run() = mailer.send("weekly report")
}
```
````

<div v-click="1" class="flag-block reveal-below">

```kts gradle no-compile
kotlin {
    compilerOptions.freeCompilerArgs.add("-XXLanguage:+LateinitVals")
}
```

</div>

<!--
- lateinit var: anyone can reassign it, any time
- [click] lateinit val: written once, checked on read (KEEP-0455)
- The field is hidden, so DI annotations go on the setter: @set:Autowired
- Alpha planned for 2.5.20; not thread-safe, no smart casts
- Dev builds compile it with the language flag, the runtime part isn't finished yet; the release flag may differ
-->

---
class: diagram-slide
kodee: false
---

# What lands when

<ReleasePlan :scale="1.35" :releases="[
  { version: '2.5.0', when: 'Dec 2026', items: [
    { name: 'Name-based destructuring', level: 'stable' },
    { name: 'Unused return value checker', level: 'stable' },
    { name: 'Compile-time constants', level: 'stable' },
    { name: '@IntroducedAt overloads', level: 'stable' },
    { name: 'Companion blocks', level: 'alpha' },
    { name: 'Full value classes', level: 'alpha' },
  ] },
  { version: '2.5.20', when: 'Mar 2027', items: [
    { name: 'Companion blocks', level: 'beta' },
    { name: 'Inline value classes', level: 'beta' },
    { name: '@WillBecomeValue', level: 'beta' },
    { name: 'lateinit val', level: 'alpha' },
    { name: 'Rich errors (JVM)', level: 'experimental' },
  ] },
  { version: '2.6.0', when: '~Jun 2027', items: [
    { name: 'Explicit context arguments', level: 'stable' },
    { name: 'Inline value classes', level: 'stable' },
    { name: 'Companion blocks', level: 'stable' },
    { name: 'Inline classes from Java', level: 'stable' },
    { name: 'Collection literals', level: 'beta' },
    { name: 'Full value classes', level: 'beta' },
  ] },
]" />

<!--
- A plan, not a promise: 2.6 dates are rough
- Full value classes and collection literals: stable maybe in 2.7
- Rich errors and lateinit val: no stable date yet
- Try them now with the flags, feedback in YouTrack and the KEEP discussions
-->
