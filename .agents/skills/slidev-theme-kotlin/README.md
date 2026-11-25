# slidev-theme-kotlin Skill

A locally authored Agent Skill for [`slidev-theme-kotlin`](https://github.com/nomisRev/slidev-theme-kotlin),
the Slidev theme this deck uses (`theme: kotlin` in `slides.md`).

It complements the upstream `slidev` skill: that one covers base Slidev, this one
covers everything the Kotlin theme adds on top.

## Contents

| File | Topic |
|------|-------|
| `SKILL.md` | entry point: quick start, cheat sheet, authoring rules |
| `references/layouts.md` | `default`, `cover`, `intro`, the cover text column |
| `references/kodee.md` | Kodee mascot variants, size, position, scale |
| `references/code-windows.md` | IntelliJ code windows, identity icons, `console` panel, sizing |
| `references/folded-imports.md` | folded imports, the `// Example` and `// Solution` markers |
| `references/magic-move-between.md` | morphing code across slide boundaries |
| `references/drawn-annotation.md` | `DrawnAnnotation` props, placement, timing, styling |
| `references/code-marks.md` | `// [!kind ...]` code marks that request decorations from inside a fence |
| `references/code-decorations.md` | `InlineCompilerError`, `SmartCast`, `Warning`, `TypeHint`, `InlineValue`, `SuspendGutter` |
| `references/annotation-editor.md` | the development-only visual geometry editor |
| `references/snippets-cli.md` | `slidev-kotlin-snippets` compilable sources |
| `references/static-content.md` | handout, `llms.txt`, sitemap, analytics, hash links |
| `references/presenting.md` | `slidev-kotlin-present` phone remote |
| `references/theme-config.md` | full `themeConfig`, fonts, IntelliJ formatter guard |

## Source

Written from the theme's own documentation at version **0.13.0** and updated for
**0.14.1** from `node_modules/slidev-theme-kotlin/CHANGELOG.md`, `README.md`,
`components/README.md`, and `docs/`. When the theme is upgraded, read the new
CHANGELOG entries and re-check those files for changes.

This skill is maintained in-repo and is **not** managed by `skills-lock.json`.
