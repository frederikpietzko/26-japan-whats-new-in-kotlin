---
name: slidev-theme-kotlin
description: Author Slidev decks with the Kotlin theme (slidev-theme-kotlin) - Kodee mascot, IntelliJ-style code windows, folded imports, cross-slide magic move, hand-drawn annotations, inline compiler diagnostics, code marks, suspend gutter icons, compilable Kotlin snippets, the phone remote, and the static handout/llms.txt build output. Use when writing or editing slides of a deck whose headmatter says `theme: kotlin`.
---

# Slidev Theme Kotlin

A [Slidev](https://sli.dev) theme for Kotlin talks: the Kodee mascot, Kotlin-tuned
Shiki highlighting, IntelliJ-looking code windows, and authoring tools that keep the
code on the slides real (compilable snippets, a crawlable handout).

Package: `slidev-theme-kotlin` · Repo: <https://github.com/nomisRev/slidev-theme-kotlin>
· License: Apache-2.0 · Node >= 20.12.0 · Written for **0.14.1**

## When to Use

- The deck's headmatter contains `theme: kotlin`
- Adding Kotlin/Java/SQL/Gradle code slides that should look like IntelliJ
- Animating code across slides, not just inside one slide
- Annotating code by hand-drawn mark, smart-cast highlight, warning, inlay hint,
  inline debugger value, compiler error, or suspend gutter icon — usually through a
  code mark (`// [!smartcast result]`) inside the fence
- Presenting with the phone as a clicker (`slidev-kotlin-present`)
- Placing or configuring the Kodee mascot
- Making the deck crawlable (handout, `llms.txt`) or countable (GoatCounter)
- Compiling the deck's snippets in a Gradle module, or quoting a local Gradle
  project's Kotlin files on the slides

This skill covers the **theme**. For base Slidev syntax (`v-click`, transitions,
export, headmatter), use the `slidev` skill.

## Quick Start

```yaml
---
theme: kotlin
title: My Kotlin Talk
transition: fade
themeConfig:
  kodee: greeting
---

# My Kotlin Talk
```

```bash
pnpm add slidev-theme-kotlin   # npm install also fine; pnpm needs shamefully-hoist=true
pnpm run dev
```

## Cheat Sheet

| Want | Write |
|------|-------|
| Kodee on every slide | `themeConfig: { kodee: greeting }` in headmatter |
| Different Kodee here | `kodee: wink` in slide frontmatter |
| No Kodee here | `kodee: false` |
| Kotlin code window | a ``kotlin`` fence (icon chosen from the fence language/meta) |
| Program output panel | a ``console`` fence right under the Kotlin fence |
| Keep imports visible | ``show-imports`` in the fence meta |
| Hide setup code | put `// Example` where the example starts |
| Hide an exercise's solution (also from the handout) | solution above a `// Solution` line |
| Arrow / Ktor window icon | ``kotlin arrow`` / ``kotlin ktor`` in the fence meta |
| Don't compile this fence | ``no-compile`` in the fence meta |
| Quote a file from the Gradle demo project | `<<< @/demo/src/main/kotlin/demo/Talks.kt#talks` |
| Morph code into the next slide | `magic-move` as the slide separator body |
| Hand-drawn mark | `<DrawnAnnotation type="circle" text="fun main" label="…" :on="1">` |
| Compiler error squiggle | `println(x) // [!error x Unresolved reference: x]` |
| Smart-cast green | `nullable.length // [!smartcast nullable]` |
| Warning yellow | `// [!warning tags Property with 'Array' type ...]` |
| Receiver / context inlay | `html { // [!this HTML]` / `// [!context Clock]` |
| Inferred type inlay | `val customer by column { // [!type customer Column<String>]` |
| Debugger inline value | `println(x) // [!value x x: 1]` |
| Suspend gutter icon | `delay(100) // [!suspend]` |
| Same, as a wrapper (e.g. classic `md magic-move`) | `<SmartCast>`, `<InlineCompilerError>`, `<TypeHint>`, `<SuspendGutter :lines="[2]">` ... |
| Phone as the clicker | `slidev build && npx slidev-kotlin-present` |

## References

| Topic | Reference |
|-------|-----------|
| Layouts (`default`, `cover`, `intro`) and the cover text column | [layouts](references/layouts.md) |
| Kodee mascot: variants, size, position, scale | [kodee](references/kodee.md) |
| Code windows: identity icons, `console` panel, sizing, CSS variables | [code-windows](references/code-windows.md) |
| Folded imports, the `// Example` and `// Solution` markers | [folded-imports](references/folded-imports.md) |
| Magic Move **between** slides | [magic-move-between](references/magic-move-between.md) |
| `DrawnAnnotation`: marks, labels, connectors, click timing | [drawn-annotation](references/drawn-annotation.md) |
| Code marks: `// [!kind ...]` comments that request decorations | [code-marks](references/code-marks.md) |
| `InlineCompilerError`, `SmartCast`, `Warning`, `TypeHint`, `InlineValue`, `SuspendGutter` | [code-decorations](references/code-decorations.md) |
| The development-only visual annotation editor | [annotation-editor](references/annotation-editor.md) |
| `slidev-kotlin-snippets`: compilable snippet files | [snippets-cli](references/snippets-cli.md) |
| A local Kotlin Gradle project as the source of truth (`<<<` imports) | [gradle-snippet-imports](references/gradle-snippet-imports.md) |
| Handout, `llms.txt`, sitemap, analytics, hash-mode links | [static-content](references/static-content.md) |
| Phone remote: `slidev-kotlin-present`, secrets, options | [presenting](references/presenting.md) |
| Full `themeConfig` reference, fonts, IntelliJ formatting guard | [theme-config](references/theme-config.md) |

## Authoring Rules

- **Prefer `fade` over `view-transition`.** With `transition: view-transition`,
  Slidev 52 remounts every preloaded slide on a click-then-navigate sequence and
  stalls for 150 ms+.
- **Write the imports.** The theme folds them off the slide but keeps them in the
  handout and in generated snippet sources, so fences stay compilable.
- **Prefer code marks over wrappers.** A `// [!kind ...]` mark sits on its line, so it
  follows the line through a Magic Move chain without counting lines. Marks do not
  work inside a classic ````md magic-move```` block — use wrappers there.
- **One fence per decoration wrapper.** `InlineCompilerError`, `SmartCast`,
  `Warning`, `TypeHint`, `InlineValue`, and `SuspendGutter` each wrap exactly one code
  block; nest wrappers for several hints on one fence.
- **Code broken on purpose gets an `[!error ...]` mark or `InlineCompilerError`** —
  the snippet CLI skips those fences, while a fence with a warning still has to compile.
- **Nothing is drawn on a guess.** An annotation whose target is missing stays off
  the slide, warns on the console, and (while serving) shows a red chip in the
  slide's top-left corner.
- **Line numbers and highlight ranges count from the first line of real code**,
  after folding — folding never shifts `{1|2-3}` or an annotation's `:line`.

## Commands

```bash
pnpm run dev                                 # serve the deck
pnpm run build                               # build + handout + llms.txt + sitemap
pnpm run export                              # PDF (needs playwright-chromium)
npx slidev-kotlin-snippets                   # generate compilable snippet sources
npx slidev-kotlin-snippets --check           # CI: fail when sources are stale
npx slidev-kotlin-present                    # serve ./dist on the LAN, phone remote via QR
slidev build --base /my-deck/ --router-mode hash   # GitHub Pages deep links
```

This repo's `package.json` defines `dev`, `build`, and `export`. `export:slide`,
`screenshot`, `lint`, `visual:review`, and `test:remote` are scripts of the **theme
repository**, not of a consuming deck.

## Resources

- Theme repo: <https://github.com/nomisRev/slidev-theme-kotlin>
- npm: <https://www.npmjs.com/package/slidev-theme-kotlin>
- Slidev docs: <https://sli.dev>
- Installed copy (authoritative for the pinned version): `node_modules/slidev-theme-kotlin/README.md`,
  `components/README.md`, `CHANGELOG.md`, and `docs/` (`code-marks.md`, `snippets.md`,
  `publishing.md`, `presenting.md`)
