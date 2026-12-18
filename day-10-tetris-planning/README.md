# Day 10 · TetrisPlanning

A Retro Swiss Transit Timetable + Arcade Grid team timezone overlap finder that stacks every teammate's working hours, stretch hours, and off-hours on one 24-hour board — with instant bi-weekly fair rotation and real `.ics` calendar export.

## 80/20 AI Verdict: REMOVE AI

- **Why remove it:** Timezone overlap scoring and fair recurring rotations are 100% deterministic math. Calling an LLM for cadence advice added latency, API keys, and failure modes for something JavaScript computes instantaneously and with zero errors. We cleanly removed `U30AI`, `/api/ai`, Free Lives hearts, and the BYOK modal, replacing them with a live, zero-latency **Fair Bi-Weekly Rotation & Invite Generator** (with 1-click Slack/Email copy and recurring bi-weekly `.ics` download).

## 20 Improvements Implemented

### Features (5)
1. **Fair Bi-Weekly Rotation & Invite Generator (replaces AI Advisor)** — computes two alternating optimal slots (Odd Weeks vs Even Weeks) that minimize repeat stretch burden on the same teammates, plus live Slack/Email invite preview and recurring bi-weekly `RRULE:FREQ=WEEKLY;INTERVAL=2` `.ics` export.
2. **Keyboard navigation** — `←` / `→` to scrub hours on the 24h timetable, `G` to jump to the #1 Golden Overlap, and `C` to copy the slot summary.
3. **1-click Team Presets** — instant switches for *4-City Global*, *US + Europe*, and *Europe + APAC* topologies.
4. **Team JSON Export & Import** — save and share team rosters locally with strict schema validation.
5. **Undo toast on teammate removal & Reset confirmation** — 5-second Undo button when deleting a teammate, and a confirmation prompt before resetting the roster.

### UX & 80/20 Flow (4)
6. **Accessible toast notifications (`role="status" aria-live="polite"`)** — screen-reader-friendly feedback with integrated Undo action.
7. **Live-synced rotation panel** — rotation slots and Slack/Email invite text update in real time as you edit teammates, hours, duration, or meeting title.
8. **Touch-friendly 44px controls** — enlarged inputs, selects, buttons, and remove targets on coarse pointers.
9. **Full keyboard button semantics** — converted interactive `<div>` cells (golden cards, hour headers, Tetris blocks, score cells) to native `<button type="button">` elements with `:focus-visible` rings and `aria-pressed` states.

### Design & UI (4)
10. **Retro Swiss Transit Timetable + Arcade Grid art direction** — stark `#FAFAFA` paper, jet black `#111111` 2px rules, crisp offset shadows, cobalt `#1D4ED8` work blocks, signal yellow `#FFD400` stretch/highlight blocks, vermilion `#E63946` selection rings, and monospace timestamps.
11. **WCAG AA contrast audit** — high-contrast pairings (white on cobalt, jet black on signal yellow, darkened muted slate `#4A4F5C`).
12. **`prefers-reduced-motion` support** — disables hover shifts and animations when OS reduced motion is enabled.
13. **360px responsive layout polish** — hero controls, invite fields, and rotation cards stack cleanly with zero page-level horizontal overflow.

### Security & Privacy (4)
14. **Strict `rel="noopener noreferrer"` on external links** — upgraded LinkedIn link attributes.
15. **Safe `localStorage` wrapper (`safeStorage`)** — handles Safari Private Mode and storage quota errors gracefully.
16. **XSS-safe rendering & RFC 5545 `.ics` escaping** — `escapeHtml()` across all user strings, avatar color allowlist validation, and proper backslash escaping of commas, semicolons, and newlines in `.ics` files.
17. **Hardened JSON team import** — enforces 200 KB max size, validates IANA timezones against the `CITIES` allowlist, clamps start/end hours, and caps team size at 20.

### Copywriting (3)
18. **Direct, anti-slop EN & FR Swiss-timetable copy** — tightened hero subtitle, numbered section headers (`01`–`05`), and clear legend labels.
19. **Honest updated "What's still unfinished" note (EN & FR)** — documents half-hour grid snapping, no live calendar free/busy sync, and JSON export in place of URL sharing.
20. **Ready-to-paste EN & FR bi-weekly Slack/Email invite templates** — shows exact local time ranges and day offsets (`+1d`/`-1d`) for every teammate.

## Still unfinished
- Half-hour timezone offsets (such as India UTC+5:30) snap to the nearest hour column on the 24h grid, though exact local times appear in the slot inspector.
- No live Google Calendar or Outlook free/busy integration — scheduling is based solely on configured working windows.
- No shareable URL-encoded team links yet; use Export / Import JSON to share a roster.

Part of [The Unfinished 30](https://the-unfinished-30.vercel.app/) by [Salah Khenissi](https://www.linkedin.com/in/salahkhenissi/).
