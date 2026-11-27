# AGENTS.md

Slidev deck for "What's new in Kotlin" (Japan, 2026), `theme: kotlin`.

- Read the `slidev` and `slidev-theme-kotlin` skills before touching slide syntax, and the
  `talk-slides` skill for how the author wants slides to look and read (one idea per slide, short titles,
  no bullets on screen, speaker notes as `-` bullet lists, 1 slide per minute).
- Skills live in `.agents/skills/`; `.claude/skills` is a symlink to it.
- Layout: `slides.md` (headmatter, cover, agenda, `src:` includes), `pages/NN-topic.md` (one per agenda
  section), `components/` (Vue diagrams), `styles.css` (+ `diagram.css`, `deck.css`),
  `setup/routes.ts` (keeps Slidev's presenter view on phones; see its comment).
- Run: `pnpm dev`. Build: `pnpm build`. PDF: `pnpm export`.
