---
name: presenting
description: Presenting from a phone (0.14.1+) - `slidev-kotlin-present` serves a built deck on the LAN and turns the phone into a clicker
---

# Presenting From Your Phone

`slidev-kotlin-present` serves a **built** deck on the local network and turns a phone
into the clicker. No internet connection needed.

```bash
slidev build
npx slidev-kotlin-present            # [dist] [--port 4174] [--new-secret]
```

It prints a **Display** link (open on the laptop, put on the projector) and a
**Remote** link with a QR code per network address. Scanning the code opens the remote
on the slide the talk is on; tap the right half to advance, the left half to go back.

- Laptop and phone must be on the same network and able to reach each other.
  Conference Wi-Fi often isn't: use the phone's hotspot and restart the command so the
  code carries the new address.
- The phone shows the next reveal or slide, a slide counter, the speaker notes, and a
  status line (`Connected · 1 display`, `No display connected`, `Reconnecting…`,
  `View only`, `This remote link has expired`).
- The phone stays awake from the first tap. Stepping back onto a slide with reveals
  lands on its last click.
- On a laptop, `/presenter/1` is still Slidev's presenter console; phones and tablets
  get the remote.

## Who can move the slides

The remote link ends in `?k=<secret>`; only a page opened from it can drive the deck.
Everybody else on the network can read it, **speaker notes included**.

- The secret lives in `node_modules/.cache/slidev-kotlin-present/secret`, so a
  restarted server keeps the phone connected. `--new-secret` expires old links.
- The link travels over plain HTTP: present over a hotspot or a password-protected
  network.

## Options

| Option | Default | What it does |
|--------|---------|--------------|
| `dist` | `./dist` | the built deck to serve |
| `--port`, `-p`, or `PORT` | `4174` | port to listen on |
| `--new-secret` | — | replace the saved secret |

A deck built with `--base /my-deck/ --router-mode hash` presents as it is. After
another `slidev build`, reload the display and the phone; the command keeps running.

Suggested script for a deck's `package.json`:

```json
{ "scripts": { "present": "slidev build && slidev-kotlin-present" } }
```

## Colours

The remote follows the deck's light or dark scheme; override with
`--remote-control-color`, `--remote-control-muted-color`,
`--remote-control-background`, `--remote-control-preview-background`, and
`--remote-control-edge-color` on `.remote-control`.

## While writing

`slidev --remote` serves the same remote from the dev server: open `/presenter/1` on
the phone. There, display and phone follow each other in both directions.

Upstream: `node_modules/slidev-theme-kotlin/docs/presenting.md`.
