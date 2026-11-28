---
name: talk-slides
description: Frederik's house style for conference talk decks built with Slidev and slidev-theme-kotlin - one idea per slide, short titles, no bullets on screen, speaker notes as bullet lists, code and diagrams as the argument. Use when creating, outlining, editing, reviewing or restructuring slides, speaker notes, diagrams or a deck's layout in this repo.
---

# talk-slides

The author's conventions for talk decks, distilled from the decks in `~/Workspace/26-agentic-engineering-korea`
(the most recent, built with Claude). Syntax questions are answered by the `slidev` and
`slidev-theme-kotlin` skills - read them before touching slide syntax. This skill only records **how the
slides should look and read**.

## Workflow for a new talk

1. Get the talk length. Budget **one slide per minute**: never more than N slides of main content for an
   N-minute talk (Q&A and feedback slides do not count).
2. Write the outline first as the agenda: 5-9 sections, one `pages/NN-topic.md` each. Show the outline to
   the user before generating slides.
3. Per section: opener, then the strongest concrete artifacts (code, diff, diagram, output), then notes.
4. Run the deck and look at every slide (see Verification).

## Deck layout

- `slides.md` holds only headmatter, cover, agenda and the `src:` includes. Content lives in
  `pages/NN-topic.md`, one file per agenda section, numbering kept continuous.
- Headmatter baseline: `theme: kotlin`, `transition: fade`, `comark: true`, `canvasWidth: 1440`,
  `aspectRatio: 16/9`, `colorSchema: both`, `duration`, Kodee on the cover (`class: presentation-cover`).
- Section openers: `layout: intro` + `class: section-intro` (h1 = section, h2 = one-line subtitle).
- Code slides: `class: code-slide` (`code-dense` / `code-tight` for long lines). Diagram slides:
  `class: diagram-slide`. Hide Kodee (`kodee: false`) on any slide whose content reaches the bottom-right.
- `styles.css` imports `diagram.css` (boxes, chips, arrows) and `deck.css` (cover, openers, code, agenda).
  Deck-specific styling goes into `styles.css` **with a comment explaining why the rule exists**.
- Diagram components in `components/` (`CardGrid`, `FlowSteps`, `DgIcon` come pre-installed; read their
  header comments for props). Diagrams are HTML/CSS Vue components scaled with `zoom` to fill the slide;
  check them at 1440x810 in light and dark mode.

## Slide design principles

- **One idea per slide.** If a slide carries two thoughts, split it.
- **Small slides.** Title plus a single code snippet or diagram - never a wall of text.
- **No bullet lists on slides.** Bullets belong in speaker notes. The only exception is the agenda slide.
- Code and diagrams are the argument; the spoken words are the explanation. If it can be *said*, don't
  put it on the slide.
- Prefer a real artifact (class, query log, diff, compiler output, DSL call) over describing it.
- Titles are **short** - a few words, not a sentence. Long "claim - consequence" titles read as
  AI-written. Consecutive slides on one topic may repeat a title. The argument goes into the notes as the
  first bullet (`- Say it: ...`).
- Never end a section with an "apology" or "fair and balanced" summary slide. End on the strongest
  concrete slide and put the handover into its notes.

## Speaker notes

- Every content slide has an HTML-comment note block at the end.
- Notes are **`-` bullet lists with sub-bullets**, never prose - they must be skimmable on stage.
- Notes carry: the framing, history/context, the punchline to say out loud, what *not* to explain twice,
  questions to ask the room, and the handover to the next slide.
- First person voice ("say it out loud", "point at the return type", "ask the room"). Use `click` as a
  bullet where a `<v-click>` reveal happens.
- Plain hyphens instead of em dashes; avoid special characters in notes.

## Code snippets

- Illustrative fragments are marked `no-compile`; only snippets that must compile go through the theme's
  snippet pipeline (`snippets/`).
- Short enough to read from the back row: strip imports, boilerplate and anything not part of the point.
- Snippets may be deliberately *bad* code when that is the point - keep it.
- Any compiler message, warning or runtime result shown on a slide must be reproduced for real (in an
  `examples/` project) before it goes on a slide. Change the example first, then the slide.
- Side-by-side snippets: `<div class="code-pair">` with a `.lang-label` per window.
- Use `sql` for query logs, not `console`.
- A feature that is switched on for the whole project by a compiler flag shows the flag as a Gradle code
  block on the click where the feature appears:
  `<div v-click="N" class="flag-block reveal-below">` around a `kts gradle no-compile` fence with
  `kotlin { compilerOptions.freeCompilerArgs.add("-X...") }`. `.flag-block` in `styles.css` renders it
  denser than the slide's code. Warnings that only appear with the flag show on that same click.

## Animation

- Cross-slide Magic Move (`magicMove: true` in the following slide's frontmatter) only when consecutive
  snippets are the *same example evolving*. Keep the fence count equal across chained slides; needs
  `transition: fade` in the headmatter.
- Reveal a punchline behind `<v-click>` so the audience first sees the innocent-looking code. Reveals fade
  and rise in (`.reveal-below`), they don't pop.

## Verification

- For visual or CSS changes, run the deck (`pnpm dev`, or `npx slidev slides.md --port <port>`) and
  inspect the slide in the browser - computed styles, not assumptions. Slidev's own rules often override
  custom CSS.
- Check the slide count against the time budget.
- Clean up screenshots and dev-server artifacts afterwards.

## Tone

- Talks are explicitly **subjective** ("what I find useful"); principles stay language-agnostic where
  possible and show where Kotlin and its tooling make them cheaper.
