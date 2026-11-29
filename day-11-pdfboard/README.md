# Day 11 · PDFBoard

An Industrial Drafting Blueprint visual PDF workflow studio that runs 100% locally in your browser using `pdf-lib` — chain Merge, Extract, Rotate, Watermark, and Page Number nodes with zero uploads and zero servers.

## 80/20 AI Verdict: REMOVE AI

- **Why remove it:** PDFBoard only has 5 deterministic node types (`merge`, `split`, `rotate`, `watermark`, `numbers`). Wiring them from a user's goal takes <1ms locally with keyword + regex matching and 1-click recipes — calling an external LLM added latency, API keys, and failure states for zero extra capability. We cleanly removed `U30AI`, `/api/ai`, Free Lives hearts, and the BYOK modal, replacing them with an instant **Smart Recipe Matcher** (4 1-click recipes + instant natural-language keyword matcher).

## 20 Improvements Implemented

### Features (5)
1. **Smart Recipe Matcher (replaces AI Pipeline Architect)** — 4 1-click recipes (*Contract Pack*, *Draft Watermark*, *Extract & Clean*, *Scan Fix*) plus a 0ms keyword matcher that auto-wires nodes, detects page ranges/rotation angles/watermark stamps, and sets clean output filenames.
2. **Live estimated output page-count preview** — computes expected final page count before running the pipeline (accounting for Merge and Split page ranges).
3. **Input PDF stack reordering (`↑`/`↓`) & Clear All confirmation** — arrange uploaded PDFs in exact merge order before running.
4. **Auto-saved pipeline & JSON Export/Import** — persists your node configuration in `safeStorage` and lets you export/import reusable pipeline `.json` blueprints.
5. **Keyboard shortcuts** — `Ctrl/⌘+Enter` to run the pipeline immediately, and `D` to synthesize a 3-page demo PDF.

### UX & 80/20 Flow (4)
6. **Accessible keyboard dropzone & crisp drag-over highlight** — `role="button" tabindex="0"` dropzone with Enter/Space trigger and high-visibility burnt-orange drag-over state.
7. **Accessible toast notifications (`role="status" aria-live="polite"`) with Undo on node delete** — deleting a configured node offers a 5-second Undo button.
8. **Execution console with live `aria-live="polite"` & Clear Log button** — readable timestamped drafting console for every node step and file guard warning.
9. **Touch-friendly 40px+ mobile targets** — enlarged node buttons, toggles, and recipe controls on coarse pointers.

### Design & UI (4)
10. **Industrial Drafting Blueprint art direction** — architectural vellum `#F2EFE9` with 20px graph-paper grid, drafting navy `#0B1E36` headers & structural borders, burnt-orange `#D94E1F` connector wires & primary actions, and technical monospace node numbering (`01`, `02.1`, `03`).
11. **WCAG AA contrast audit** — high-contrast navy `#0B1E36` ink, darkened slate `#425268`, and clear status pills.
12. **`prefers-reduced-motion` support** — disables transitions and animations when OS reduced motion is active.
13. **360px responsive layout polish** — stacks the 3-column drafting studio cleanly and expands inputs cleanly on narrow screens.

### Security & Privacy (4)
14. **Strict PDF file size & type guards** — blocks non-PDFs, enforces a 35 MB per-file cap and 100 MB total in-memory cap to prevent browser OOM crashes, and catches encrypted/malformed PDFs gracefully.
15. **Safe output filename sanitization** — strips path separators and illegal characters before downloading.
16. **Safe `localStorage` wrapper (`safeStorage`) & validated JSON pipeline import** — survives Private Mode quota errors; validates imported pipeline JSON (max 100 KB, known node types only, clamped opacity/angles).
17. **Strict `rel="noopener noreferrer"` & XSS-safe DOM rendering** — upgraded LinkedIn link attributes and verified `escapeHtml()` across all filenames, watermark strings, and node fields.

### Copywriting (3)
18. **Direct, anti-slop EN & FR blueprint copy** — crisp technical labels (`01 · Input Stack`, `03 · Output & Run`, `Smart Recipes`) with zero AI filler.
19. **Honest updated "What's still unfinished" note (EN & FR)** — documents linear-only pipelines, no visual page thumbnails, and the jsDelivr `pdf-lib` dependency.
20. **Clearer operational hints & error messages** — explains why multi-PDF runs need an enabled Merge node and clearly flags oversized or encrypted files.

## Still unfinished
- Linear pipeline only — branching/parallel wires (exporting multiple PDFs simultaneously) are not supported yet.
- No visual page thumbnail preview inside the canvas; inspect estimated page counts and download the output PDF directly.
- Relies on `pdf-lib` loaded from jsDelivr CDN; password-protected/encrypted PDFs cannot be decrypted locally by this prototype.

Part of [The Unfinished 30](https://the-unfinished-30.vercel.app/) by [Salah Khenissi](https://www.linkedin.com/in/salahkhenissi/).
