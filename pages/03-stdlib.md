---
layout: intro
class: section-intro
---

# Standard library

## Small things, every day

<!--
- Two slides: types you need in every service, then small helpers
-->

---
class: code-slide
---

# Uuid and time

```kotlin no-compile
val id = Uuid.generateV7() // [!value id id: 01a211ed-e03a-700e-b9f1-71aed2f7bcc1]
val header = Uuid.parseOrNull("not-a-uuid") // [!value header header: null]
val now: Instant = Clock.System.now() // [!value now now: 2026-11-25T08:58:51.835492Z]

val javaId: java.util.UUID = id.toJavaUuid()
```

<!--
- Uuid stable in 2.4; generateV4 and generateV7 still need an opt-in
- v7 is time-ordered: index-friendly primary keys
- parseOrNull instead of try/catch (2.3)
- kotlin.time Instant and Clock stable since 2.3, no extra dependency for timestamps
- toJavaUuid for JPA and JDBC
-->

---
class: code-slide code-large
---

# Small helpers

````md magic-move
```kotlin no-compile
users.isSortedBy { it.createdAt }               // true
```
```kotlin no-compile
users.isSortedBy { it.createdAt }               // true
responses.allDistinctBy { it.participantId }    // false
```
```kotlin no-compile
users.isSortedBy { it.createdAt }               // true
responses.allDistinctBy { it.participantId }    // false
cache.getOrPutIfNull("alice") { "loaded" }      // loaded
```
```kotlin no-compile
users.isSortedBy { it.createdAt }               // true
responses.allDistinctBy { it.participantId }    // false
cache.getOrPutIfNull("alice") { "loaded" }      // loaded
tags.add("spring").onTrue { println("tag added") }
```
````

<!--
- isSorted, isSortedBy: stable in 2.4
- [click] allDistinct, allEqual and their By variants: experimental in 2.4.20
- [click] getOrPutIfNull vs getOrPutIfMissing: a null value is not a missing key (experimental, 2.4)
- [click] onTrue, onFalse, ifOrNull for Boolean results: experimental in 2.5
-->
