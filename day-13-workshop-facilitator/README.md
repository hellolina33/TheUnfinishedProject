# Day 13 · Workshop Facilitator

A tactile, offline-first team workshop wall: timed run-of-show builder, interactive sticky-note canvas, facilitator field notes, and a calm live room timer — all in one local HTML file.

## 80/20 AI Verdict: **KEEP AI (Optional Enhancer)**

The 4 curated workshop templates, run-of-show builder, sticky-note board, and Live Room Timer deliver 80%+ of the value completely offline with zero API dependency. We keep `/api/ai` Free Lives + 5-provider BYOK tucked into a collapsible optional panel for bespoke facilitation scripts & icebreakers on any arbitrary team topic.

## 20 Improvements Implemented

### Features
1. **Undo deleted block + Reset confirmation**: Deleting a block offers an instant Undo button in the toast; resetting a template asks for confirmation first.
2. **Duplicate block button (`⧉`)**: Clone any activity block in one click with its duration, type, and notes.
3. **Sticky Board Enter-to-add & Markdown export**: Press `Enter` to pin a sticky note in Frame 2 and export the entire Keep/Stop/Start + Charter board to `.md`.
4. **Drift-free wall-clock Live Room Timer**: Uses `Date.now()` target timestamps instead of pure `setInterval` ticks so background tab throttling won't drift the countdown.
5. **Expanded Live & Modal keyboard shortcuts**: Added `R` (reset block), `M` (mute chime), `F` (fullscreen), `Esc` (closes BYOK modal too), and `Enter` in the AI topic field.

### UX & 80/20 Flow
6. **Collapsible optional AI panel**: Collapsed by default below templates so the core offline run-of-show and Live Room Timer sit immediately above the fold.
7. **Accessible `aria-live="polite"` toast & modal backdrop close**: Screen-reader friendly status announcements and click-outside-to-close on the BYOK modal.
8. **Symmetric duration stepper**: Fixed asymmetric `-1` / `+5` buttons to consistent `-1` / `+1` (with `Shift`-click for `-5` / `+5`).
9. **Auto-focus new blocks & ≥44px mobile touch targets**: Clicking `+ Add Block` scrolls to and focuses the new block title; primary controls meet mobile tap-target guidelines.

### Design & UI
10. **Tactile Facilitator Studio Wall identity**: Warm cork/kraft pinboard canvas (`#F4EFE6`), matte post-it accents (butter `#FDE047`, coral `#FB7185`, sage `#86EFAC`), physical index-card borders (`2px solid #1C1917`), hard 3px offset shadows, and chalkboard field notes (no generic purple gradients).
11. **Fixed broken `@media print` CSS block**: Closed a malformed `@media print` rule that had leaked into the main stylesheet, restoring clean print output.
12. **`prefers-reduced-motion` & `:focus-visible` rings**: Respects reduced-motion preferences and adds crisp high-contrast keyboard focus outlines.
13. **360px responsive polish & block counter**: Clean stacking on narrow screens plus a live block-count pill next to Run of Show.

### Security & Privacy
14. **Strict `escapeHtml()` & block-type whitelist**: Escapes single quotes (`&#39;`), whitelists `block.type` before interpolating into CSS classes, and sanitizes every block field.
15. **JSON import size & schema guard**: Rejects files over 512 KB, caps blocks at 50, validates types/durations/times, and truncates oversized strings.
16. **Safe `localStorage` wrapper & zero key leakage**: Handles private-mode quota errors gracefully and clears the BYOK key input before exporting standalone HTML.
17. **`rel="noopener noreferrer"` & HTTPS BYOK validation**: Applied to all external `target="_blank"` links and enforces `https://` on custom AI endpoints.

### Copywriting
18. **Direct, anti-slop EN & FR copy**: Tightened hero headline, subtitle, tabs, and buttons into Salah's straightforward human voice.
19. **Updated honest "What's still unfinished" notes**: Accurately reflects the local sticky board, Markdown export, and offline-first architecture.
20. **Clear offline AI status**: Displays an explicit offline badge and reassuring EN/FR message when `/api/ai` is unavailable.

## Still unfinished

- No multi-device sync yet — the room timer and sticky board live in this browser tab (share your screen for remote folks).
- Sticky notes stay local to your browser; you can export the board to Markdown, but there is no live Miro/FigJam API push yet.
- Optional AI prompts need either a free life or your own API key; every template, board, and timer works 100% offline.

Part of [The Unfinished 30](https://the-unfinished-30.vercel.app/) by [Salah Khenissi](https://www.linkedin.com/in/salahkhenissi/).
