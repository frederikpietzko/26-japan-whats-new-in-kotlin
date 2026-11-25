---
name: code-marks
description: Code marks (0.14.0+) - trailing `// [!kind ...]` comments inside a Kotlin fence that request IDE decorations on that line
---

# Code Marks

A code mark is a trailing `// [!kind …]` comment inside a Kotlin fence. It asks for an
IDE decoration on the line it sits on, and the markdown transformer wraps the fence in
the matching [code-decorations](code-decorations.md) component with `:line` and
`:occurrence` computed for you.

````md
```kotlin
fun Application.users() = routing { // [!this Routing]
  route(Api.Users.create) { // [!this TypedRespondScope<CreateUser, User>]
    when (val result = insertUser(body)) {
      is Success -> respond(result.user) // [!smartcast result]
      AlreadyExists -> fail(UserAlreadyExists)
    }
  }
}
```
````

The comment never reaches the slide, the handout, or the generated Kotlin sources.
Because a mark sits on its line, it **moves with that line through a Magic Move
chain** — no line counting, no nested closing tags, no quote escaping. Prefer marks
over hand-written wrappers.

## Kinds

| Mark | What appears |
|------|--------------|
| `[!smartcast TEXT]` | `SmartCast` on every occurrence of `TEXT` on the line |
| `[!warning TEXT MESSAGE]` | `Warning` on the first occurrence, with the message |
| `[!error TEXT MESSAGE]` | `InlineCompilerError`; the fence stays out of the generated Kotlin |
| `[!this TYPE]` / `[!context TYPE]` | `TypeHint` after the line's last `{` |
| `[!type NAME TYPE]` | `TypeHint` with the inferred type after `NAME` |
| `[!value TEXT VALUE]` | `InlineValue` after the line |
| `[!suspend]` | the `SuspendGutter` icon beside the line |

## Arguments

- The first argument is one word. Quote it with `"…"` or `` `…` `` when it holds
  spaces or brackets: `` [!error `["a", "bb"]` No `of` operator] ``.
- The last argument runs to the closing `]`, so a message or a type with spaces needs
  no quotes.
- Quotes and brackets inside a mark must balance.

## Options

`key=value` options right after the kind pass through as attributes of the component:

```
[!smartcast on=1 result]
[!smartcast occurrence=3 user]
[!this occurrence=1 Routing]
[!error color=red email2 Unresolved reference]
```

## Several marks, and marks on their own line

- Several marks share one comment: `// [!context ResourceScope] [!suspend]`.
- A comment line that holds nothing but marks applies to the **next** code line and
  leaves the slide entirely. Use it for a diagnostic too long to sit after the code.

## Output panels

A `console` or `sql` fence that starts on the line right after the marked Kotlin fence
stays attached to it, as inside a hand-written wrapper. Any other following fence
stands on its own.

## What is not a mark

- A `[!…]` comment with an unknown kind stays in the code — including Shiki's own
  `[!code …]` notation.
- A mark whose text is not on its line, or that does not parse, is reported on the
  console when the slide is built.
- Marks inside a classic ````md magic-move```` block are **not supported**; wrap that
  block in the component instead. Marks and components can be mixed in one deck.

Upstream: `node_modules/slidev-theme-kotlin/docs/code-marks.md`.
