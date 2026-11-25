# What's new in Kotlin - Japan 2026

Slidev deck using `slidev-theme-kotlin`.

- `pnpm install`, then `pnpm dev`, then visit <http://localhost:3030>
- `pnpm build` builds the static site into `dist/`, `pnpm export` writes a PDF

Slide conventions live in [AGENTS.md](./AGENTS.md); the agent skills are in `.agents/skills/`
(`.claude/skills` is a symlink to it).

Deployed to GitHub Pages on every push to `main` (`.github/workflows/deploy.yaml`):
<https://frederikpietzko.github.io/26-japan-whats-new-in-kotlin/>. The QR code on the Q&A slide
(`public/assets/qrcode.svg`) points there.
