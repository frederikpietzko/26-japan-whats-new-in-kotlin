---
layout: intro
class: section-intro
---

# Java and the JVM

## Spring, JPA, Maven, Lombok

<!--
- The section for people with a pom.xml and a lot of Java next door
- Annotations, entities, build setup, migration from Java and Lombok
-->

---
class: code-slide code-large
---

# Annotation targets

````md magic-move
```kotlin no-compile
data class SignUp(
    @field:NotBlank val email: String,
    @field:Size(min = 12) val password: String,
)
```
```kotlin no-compile
data class SignUp(
    @NotBlank val email: String,
    @Size(min = 12) val password: String,
)
```
```kotlin no-compile
data class SignUp(
    @all:NotBlank val email: String,
    @all:Size(min = 12) val password: String,
)
```
````

<div class="dg targets">
  <span class="dg-label">lands on</span>
  <span class="dg-chip" :class="{ hot: $clicks >= 1 }">constructor parameter</span>
  <span class="dg-chip hot">field</span>
  <span class="dg-chip" :class="{ hot: $clicks >= 2 }">getter</span>
</div>

<!--
- Bean Validation reads fields and getters, not constructor parameters
- Before 2.4, plain @NotBlank went to the parameter only: no validation, no error
- [click] 2.4: parameter and field by default (stable)
- [click] @all: every target at once, getter included
-->

---
class: code-slide code-large
---

# kotlin-jpa opens entities

````md magic-move
```kts gradle no-compile
plugins {
    kotlin("plugin.jpa") version "2.3.0"
    kotlin("plugin.allopen") version "2.3.0"
}

allOpen {
    annotation("jakarta.persistence.Entity")
    annotation("jakarta.persistence.Embeddable")
    annotation("jakarta.persistence.MappedSuperclass")
}
```
```kts gradle no-compile
plugins {
    kotlin("plugin.jpa") version "2.3.20"
}
```
````

<!--
- Final classes, no Hibernate proxies: lazy associations load eagerly, silently
- Every Spring + JPA build carried this allOpen block
- [click] 2.3.20: plugin.jpa brings no-arg and all-open with the JPA preset
- Maven: kotlin-maven-noarg now pulls in allopen
- IntelliJ 2026.1 sets it up and removes redundant no-arg constructors
-->

---
class: code-slide
---

# Backing fields in entities

<InlineCompilerError text="val books: List<Book>" message="Properties with explicit backing fields must be final." :until="1">

````md magic-move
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
```kotlin no-compile
@Entity
class Author {
    @Id @GeneratedValue
    var id: Long? = null

    @OneToMany(mappedBy = "author")
    final val books: List<Book>
        field = mutableListOf()
}
```
```java no-compile
@Entity
public class Author {
    @Id @GeneratedValue
    private Long id;

    @OneToMany(mappedBy = "author")
    private final List<Book> books;

    public final List<Book> getBooks() { return books; }
}
```
```java no-compile
@Entity
public class Author {
    @Id @GeneratedValue
    private Long id;

    @OneToMany(mappedBy = "author")
    private List<Book> books;

    public final List<Book> getBooks() { return books; }
}
```
````

</InlineCompilerError>

<!--
- all-open makes the property open, backing fields need final: error (KT-85197, kotlin-spring too)
- [click] Workaround: final by hand
- [click] Bytecode: the field is final too, which can break Hibernate enhancement and proxies (KT-87375)
- [click] Plan for 2.5.20: property stays final, only the field loses final (KT-90583)
- My tickets, feedback welcome
-->

---
class: code-slide code-dense
---

# Maven, the short version

````md magic-move
```xml maven no-compile
<plugin>
  <groupId>org.jetbrains.kotlin</groupId>
  <artifactId>kotlin-maven-plugin</artifactId>
  <version>${kotlin.version}</version>
  <executions>
    <execution><id>compile</id><goals><goal>compile</goal></goals></execution>
    <execution><id>test-compile</id><goals><goal>test-compile</goal></goals></execution>
  </executions>
  <configuration>
    <jvmTarget>21</jvmTarget>
    <sourceDirs><sourceDir>src/main/kotlin</sourceDir></sourceDirs>
  </configuration>
</plugin>
```
```xml maven no-compile
<properties>
  <maven.compiler.release>21</maven.compiler.release>
</properties>

<plugin>
  <groupId>org.jetbrains.kotlin</groupId>
  <artifactId>kotlin-maven-plugin</artifactId>
  <version>${kotlin.version}</version>
  <extensions>true</extensions>
</plugin>
```
````

<!--
- Classic: executions, source dirs, jvmTarget, kotlin-stdlib, plus compiler-plugin phase juggling for mixed Java
- [click] extensions (2.3.20): binds the goals, Kotlin before Java, adds kotlin-stdlib, finds src/main/kotlin
- 2.4: jvmTarget from maven.compiler.release, Maven toolchains respected
- Next on the roadmap: one bundle for all compiler plugins (KT-88545)
-->

---
class: code-slide code-large
kodee: false
---

# Lombok in Kotlin classes

````md magic-move
```java no-compile
@Slf4j
@ToString
@EqualsAndHashCode
@AllArgsConstructor
public class Robot {
    private final String model;
    private int batteryLevel;

    public void charge() {
        log.info("Charging {}", model);
        batteryLevel = 100;
    }
}
```
```kotlin no-compile
@Slf4j
@ToString
@EqualsAndHashCode
class Robot(val model: String, var batteryLevel: Int) {
    fun charge() {
        log.info("Charging {}", model)
        batteryLevel = 100
    }
}
```
````

<!--
- Plugin is Alpha since 2.3.20: Kotlin calls Lombok-generated Java code
- [click] 2.5: Lombok annotations on Kotlin classes, so Java + Lombok moves to Kotlin file by file
- Supported: @ToString, @EqualsAndHashCode, @Log, @Slf4j and the other loggers
- Java callers keep log, toString, equals; idiomatic Kotlin can come later
-->

---
class: code-slide
---

# @Builder, not yet

<Warning text="@Builder" message="Lombok annotation 'Builder' is not supported in Kotlin.">

```kotlin no-compile
@Builder
class Robot(val model: String, var batteryLevel: Int)
```

</Warning>

<div v-click class="reveal-below">

```java no-compile
Robot robot = Robot.builder()
        .model("R2")
        .batteryLevel(100)
        .build();
```

</div>

<!--
- 2.5.0 warns and generates nothing
- Held back on purpose: surprisingly hard to get 100% right (generics, inheritance, naming)
- [click] Goal for 2.5.20: Java callers keep their builder after the class moves to Kotlin
- @Data on Kotlin classes also lands in 2.5.20
- From Kotlin, named arguments with defaults already do the job
-->

---
class: code-slide code-tight
---

# Read-only means read-only

```java no-compile
public class Catalog {
    public static @Unmodifiable List<String> products() {
        return List.of("Kotlin", "Ktor", "Exposed");
    }
}
```

<InlineCompilerError text="Catalog.products()" message="Initializer type mismatch: expected 'MutableList<String>', actual 'List<String!>!'." :at="1">

```kotlin no-compile
val products: MutableList<String> =
    Catalog.products()
products.add("Spring")
```

</InlineCompilerError>

<!--
- A Java List looks mutable from Kotlin: compiles, then UnsupportedOperationException
- 2.3.20 reads JetBrains @Unmodifiable and @UnmodifiableView: read-only List
- [click] Warning in 2.3.20, an error in 2.5.0
- Vert.x @Nullable is understood too (2.3.20)
-->

---
class: diagram-slide
---

# Keeping up with Java

<Timeline :items="[
  { when: '2.3.0', title: 'Java 25', sub: 'bytecode target' },
  { when: '2.4.0', title: 'Java 26', sub: 'bytecode target' },
  { when: '2.4.20', title: 'when → invokedynamic', sub: 'default on JVM 21+' },
  { when: '2.5.0', title: 'Java 28', sub: 'compiler runs on JDK 17+', accent: true },
]" :scale="1.55" :offset="7" />

<!--
- Every release adds the newest JDK as bytecode target
- 2.4.20: when compiles to invokedynamic, like Java's pattern switch
- 2.5.0: the compiler needs JDK 17 to run, your bytecode can still be older
- Java 28 also unlocks the Valhalla preview, coming up later
-->
