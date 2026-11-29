# Day 25 · Odyssey 1-6-4

A Muji / Kinfolk minimalist 1-page quarter architecture sheet built around the **1-6-4 framework**:

- **1 Annual North Star** — one guiding sentence + why it matters right now.
- **6 Quarterly Milestones** — one concrete outcome across Work, Health, Family, Craft, Finance, and Rest with 0%–100% progress steps.
- **4 Weekly Non-Negotiables** — four small rhythms with interactive Mon–Sun check dots and 1-click Monday reset.
- **Live Balance Radar & Instant 1-6-4 Balance Audit** — a 6-axis SVG radar paired with a zero-latency local diagnostic that flags neglected pillars and overcommitment automatically.
- **Weekly Reflection Journal** — "What gave energy?" / "What drained it?", clarity score (1–5), and local weekly snapshots.
- **Print-ready 1-page A4 sheet** (`window.print()`), Markdown copy, hardened JSON Export/Import, `localStorage` autosave, EN/FR toggle, and standalone HTML download.

## 80/20 AI Verdict: **REMOVE AI**

95%+ of Odyssey 1-6-4's value comes from the calm 1-page sheet, live Balance Radar, weekly non-negotiables, and A4 print layout. Calling an external LLM added API latency, Free Lives friction, and a BYOK modal for feedback that a deterministic local diagnostic calculates instantly. `U30AI`, `/api/ai`, Free Lives hearts, and the BYOK modal were cleanly removed and replaced with an always-live **1-6-4 Balance Audit**.

## 20 Improvements Implemented

### Features
1. **Live Deterministic 1-6-4 Balance Audit**: Auto-updates on every edit to flag the leading pillar, most neglected pillar, spread imbalance, Work-vs-Rest burnout risk, and one 45-minute weekly focus move (also fixing the prior `m.pillar` vs `m.id` bug).
2. **1-Click Copy Markdown Summary**: Exports the full 1-6-4 sheet and live Balance Audit to clipboard as clean Markdown for Notion, Obsidian, or email.
3. **Undo Toast Recovery**: "Start Blank", "New Week", "Example", and JSON Import store an in-memory undo snapshot with a 1-click **Undo** button in the toast.
4. **New Week Check-Dot Reset**: Dedicated button in Weekly Non-Negotiables clears all 28 Mon–Sun dots for Monday morning without erasing the 4 ritual titles.
5. **Keyboard Shortcuts**: `Ctrl/Cmd + S` confirms local save, `Alt + 1..4` jumps between sections, and `Escape` closes the Guided Setup modal.

### UX & 80/20 Flow
6. **Zero-Friction Removal of AI/BYOK**: Removed `U30AI`, `/api/ai`, Free Lives hearts, and the BYOK modal so 100% of the app works offline with zero latency.
7. **Accessible Toast Region**: Added `role="status"` and `aria-live="polite"` to `#toast` plus `aria-pressed` states on progress steps, day dots, and clarity buttons.
8. **Touch-Friendly Mobile Targets**: Scaled mobile buttons, wizard options, and day dots to ≥38–44px touch targets with full-width week-dot distribution on narrow screens.
9. **Streamlined 4-Step Localized Guided Setup**: Localized all wizard options into EN/FR, removed the obsolete "Mentor Tone" step, and added backdrop-click + `Escape` dismissal.

### Design & UI
10. **Muji / Kinfolk Architectural Identity**: Restyled into warm stone (`#F3F1EC`), paper (`#FAF8F4`), charcoal ink (`#262523`), terracotta (`#A65D43`), and sage (`#5E7461`) with crisp 1px architectural hairlines and zero SaaS gradients.
11. **Structured Audit Cards & Status Pills**: Replaced raw text output with 3-column color-coded diagnostic cards (Balanced / Uneven Spread / Overcommitment Risk / Draft Mode).
12. **WCAG AA Contrast & Focus Rings**: Tuned muted ink and accent contrasts to pass AA and added clear `:focus-visible` outlines across all interactive controls.
13. **`prefers-reduced-motion` & 360px Polish**: Disabled transitions/animations under reduced motion and tightened spacing so 360px phones render with zero horizontal overflow.

### Security & Privacy
14. **Strict XSS-Safe DOM Rendering**: Replaced interpolated `innerHTML` in milestones, balance bars, and saved reflection logs (including previously unescaped `entry.date` and `entry.clarity`) with `createElement` + `textContent`.
15. **Hardened JSON Import Guard**: Enforces a 512 KB file size limit and runs `sanitizeState()` to validate/clamp years, quarters, 6 pillar slots, 4 rituals, 7 booleans, and 8 reflection logs.
16. **Safe `localStorage` Wrapper**: Centralized `safeStorageGet`/`safeStorageSet` helpers to survive private-mode or quota errors without throwing.
17. **External Link Hardening**: Added `rel="noopener noreferrer"` on the external `target="_blank"` author link.

### Copywriting
18. **Direct, Anti-Slop EN & FR Voice**: Cut generic "Zen/XP" buzzwords (replaced the gamified XP pill with an honest active-pillars counter `X/6 active`) and sharpened all headlines and buttons.
19. **Honest "What's still unfinished" Note**: Updated EN & FR notes to accurately describe the local-only storage, single active quarter slot, and manual Sunday ritual.
20. **Crisp A4 Print Hygiene**: Excluded the interactive audit controls and keyboard hints from `@media print` so the printed sheet remains a clean 1-page A4 artifact.

## Still unfinished

- Data lives exclusively in browser `localStorage` (no cloud sync or multi-device accounts; use Export JSON to back up).
- Quarter switching updates the label on the same 6 milestone slots rather than archiving separate per-quarter databases.
- No automated Sunday reminders or calendar integration.
