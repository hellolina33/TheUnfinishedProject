# Day 29 · Infinite Webtoon

A Risograph-styled 4-panel indie comic & webtoon strip builder in the browser — preloaded with **"The 15-Minute Quick Sync"** so you can edit, rearrange, or export a high-res PNG strip offline in seconds.

## 80/20 AI Verdict: **KEEP AI**
The 4-panel studio, illustrated characters, speech/thought/caption bubbles, SFX stickers, 3 offline script templates, and high-res Canvas PNG export deliver **80% of the experience 100% offline**. Keeping `/api/ai` Free Lives + the 5-provider BYOK modal as an *optional enhancer* adds genuine creative magic for generating witty 4-panel scripts on any custom topic.

## 20 Improvements Implemented

### Features (5)
1. **Image Upload Size/Type Guard & Canvas Downscale** — validates MIME type (`PNG`, `JPEG`, `WebP`, `GIF`), enforces a 4 MB max size limit, and downscales uploaded panel photos onto an offscreen canvas (`max 960px`, JPEG 0.82) to stay friendly to `localStorage`.
2. **Panel Swap & Duplicate Controls** — added `◀ Swap`, `Swap ▶`, and `Copy → Next` right in the Panel Inspector to reorder punchlines or clone setups in one click.
3. **Undo History Stack (up to 20 edits)** — tracks panel edits, swaps, duplicates, uploads, script generation, and resets with an *Undo* button and `Ctrl/⌘+Z` shortcut.
4. **Crisp Canvas Text Wrapping & Auto-Fit** — breaks overly long unbroken words/URLs cleanly inside bubbles and steps font size down slightly when text exceeds 4 lines.
5. **JSON Strip Backup/Restore + Keyboard Panel Navigation** — export/import full 4-panel strips as `.json` (512 KB max), press `1`–`4` to switch panels, and press `Escape` to close modals.

### UX & 80/20 Flow (4)
6. **Optional AI Enhancer Flow** — core comic builder and 3 instant offline script templates work with zero API friction; AI scriptwriting sits cleanly in its modal with topic autofocus and clear fallback feedback.
7. **Two-Click Reset Confirmation** — *Reset Demo* arms for 3 seconds before overwriting your strip.
8. **Accessible Toast Region (`aria-live="polite"`)** — announces exports, undos, uploads, and validation errors to assistive tech.
9. **Mobile Touch Targets (≥44px)** — enlarged topbar controls, layout pills, panel tabs, SFX chips, and upload buttons on mobile screens.

### Design & UI (4)
10. **Risograph Indie Comic Zine Identity** — comic paper `#FFFDF7`, halftone dot texture, thick `3px solid #111111` ink frames, hard `5px 5px 0 #111111` shadows, pop cyan `#00B4D8`, riso magenta `#FF2A85`, and zine yellow `#FFD60A`.
11. **WCAG AA Contrast & Crisp Focus Rings** — deepened muted ink (`#4A4656`) and added high-visibility cyan `:focus-visible` outlines.
12. **`prefers-reduced-motion` Support** — disables hover shifts and motion transitions for reduced-motion users.
13. **Responsive 360px Layout Polish** — single-column inspector rows and compact stage padding on narrow viewports.

### Security & Privacy (4)
14. **XSS-Safe Bubbles, SFX & AI Output Sanitization** — strict `escapeHtml()`, `sanitizePanel()`, and `sanitizeComic()` whitelist all enums, strip control characters, clamp lengths, and validate `data:image/` prefixes on imported/AI data.
15. **Hardened External Links** — added `rel="noopener noreferrer"` on LinkedIn and all BYOK provider key links.
16. **Safe `localStorage` Wrapper** — gracefully handles private-mode/quota errors and notifies the user if an image is kept in-session only.
17. **Hardened AI Error & Endpoint Validation** — enforces `https://` on custom BYOK endpoints, safely parses non-JSON error bodies, and keeps API keys out of exported comic JSON.

### Copywriting (3)
18. **Direct EN & FR Zine Voice** — tightened hero subtitle, modal titles, and button copy in both languages.
19. **Third Offline Script Template ("AI Meeting Summary")** — expands built-in bilingual offline humor without requiring an API key.
20. **Honest "What's Still Unfinished" Scope** — reflects downscaled local uploads, fixed character slots, and optional BYOK CORS boundaries.
