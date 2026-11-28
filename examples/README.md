# Examples

Real compiler output for the snippets on the slides (house rule: every warning, error or
result shown on a slide is reproduced here first).

| Build | Kotlin | What it covers |
|-------|--------|----------------|
| `release/` | 2.5.0-RC2 | everything that ships in 2.5.0, plus the 2.3 / 2.4 features (strict equality and context-sensitive resolution behind their flags) |
| `next/` | 2.5.20-dev (bootstrap) | rich errors, inline value classes, `lateinit val` |
| `complete/` | 2.5.0-RC2 | `-Xname-based-destructuring=complete`: `val (a, b)` matches by name |
| `legacy/` | 2.3.21 | "before" behaviour: compile-time constants, annotation targets |

`src/main` compiles (warnings are expected and are what the slides show);
`src/broken` holds code that is broken on purpose and is compiled on demand to read its errors.

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 25) ./gradlew -p release build
JAVA_HOME=$(/usr/libexec/java_home -v 25) ./gradlew -p release compileBrokenKotlin --continue
```
