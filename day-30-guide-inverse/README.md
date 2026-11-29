# Day 30/30 · Foutez-vous la Paix — Le Guide Inversé du Burn-Out

Interactive Bold French Literary Edition companion to **Foutez-vous la Paix — Le guide inversé du burn-out** (*The Reverse Burnout Guide*) by **Salah Khenissi**, built as the Day 30 finale of **The Unfinished 30**.

## 80/20 AI Verdict: **KEEP AI**
Salah's real book — all 8 mechanisms, Phase Diagnostic quizzes with global score tracking, searchable Dictionnaire, Guide de Survie, Arsenal du Rescapé, Gallimard Quote Card PNG, 60-Second Pause, and Carnet de Notes — delivers **80%+ of the value completely offline**. Keeping `/api/ai` Free Lives + the 5-provider BYOK modal for the personal *Décodeur de Team Intérieure* coach adds genuine, situation-specific reflection without ever blocking the offline reading experience.

## 20 Improvements Implemented

### Features (5)
1. **Persisted Global Diagnostic Score Summary** — saves all 8 Phase Diagnostic quizzes in `localStorage` and renders a live *Bilan Global* banner (`X/24` signals, `Y/8` missions, severity zone, top active saboteur, 1-click jump to decode it, and 2-click reset).
2. **Instant Search Highlight & Match Counter in Dictionnaire** — highlights matching terms safely with `<mark class="hl">`, displays live `X / 20` match counts, and shows a helpful empty state.
3. **Keyboard & Button Chapter Navigation** — step through Chapters 01–08 with `←` / `→` arrow keys or Prev/Next buttons at the bottom of each chapter, and close the BYOK modal with `Escape`.
4. **Carnet de Notes JSON + TXT Export & Restore** — exports the full survivor workbook (notes, missions, diagnostics, Holy Trinity) as `.json` with restore support alongside `.txt` notes export and a live word counter.
5. **Gallimard-Styled Quote Card PNG** — redesigned the Canvas quote card with cream book paper `#FAF6EE`, double hairline crimson `#C81E1E` border, and crimson bookmark ribbon.

### UX & 80/20 Flow (4)
6. **Optional AI Enhancer with Diagnostic Handoff** — clicking *Decode top profile →* from the Global Diagnostic jumps straight to the *Décodeur de Team Intérieure* with that saboteur pre-selected, alongside instant offline antidotes.
7. **Accessible Live Regions & Tab ARIA Roles** — added `role="status" aria-live="polite"` on toast notifications, `aria-live="polite"` on the Global Diagnostic bar, and `role="tab"` + `aria-selected` sync on navigation tabs.
8. **60-Second Pause Completion Feedback** — announces completion cleanly via toast when the 60-second breathing cycle finishes.
9. **Mobile Touch Targets (≥44px)** — enlarged topbar controls, navigation tabs, chapter buttons, saboteur pills, and Holy Trinity buttons on mobile screens.

### Design & UI (4)
10. **Bold French Literary Edition Identity (Gallimard meets Manifesto)** — warm cream book paper `#FAF6EE`, deep charcoal ink `#171614`, crimson manifesto red `#C81E1E` chapter numbers/borders, tactile crimson bookmark ribbon on the hero cover, and generous `65ch` reading measure.
11. **WCAG AA Contrast & Focus-Visible Outlines** — tuned muted sepia-ink (`#524D47`), crimson, and sage contrast tokens and added crisp crimson `:focus-visible` outlines.
12. **`prefers-reduced-motion` Support** — disables breathing circle scale transitions and animations for users who prefer reduced motion.
13. **Responsive 360px Layout Polish** — refined hero cover, chapter list, and card spacing on compact 360px viewports.

### Security & Privacy (4)
14. **Strict XSS Escaping Audit** — added `escapeHtml()` and escaped all dynamic content in chapters, dictionary `<mark>` highlighting, note prompts, saboteur pills, and BYOK links.
15. **Hardened External Links** — added `rel="noopener noreferrer"` on LinkedIn and all BYOK provider links.
16. **Safe `localStorage` Wrapper & Validated JSON Restore** — wrapped all 4 storage keys in safe try/catch helpers and enforced a 256 KB max size, `.json` type check, and strict schema sanitization on workbook restore.
17. **Hardened AI Error & Custom Endpoint Validation** — enforces `https://` on custom BYOK endpoints, safely handles non-JSON/offline responses, and keeps API keys out of workbook JSON exports.

### Copywriting (3)
18. **Sharper FR & EN Literary Manifesto Voice** — tightened hero copy, diagnostic verdicts, and section labels in Salah's direct, anti-slop style.
19. **Honest Medical Disclaimer & Unfinished Scope** — clear reminder that the AI coach is a reflective companion (not clinical care) and transparent local-storage boundaries.
20. **Bilingual Placeholders & Empty States** — dynamically switches dictionary search placeholder, notebook placeholder, and empty-search copy between FR and EN.
