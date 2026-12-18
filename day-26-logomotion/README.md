# Day 26 · LogoMotion Studio

A Bauhaus Print & Motion Foundry geometric monogram maker and 3-second kinetic intro animator in a single HTML file.

## 80/20 AI Verdict: **REMOVE AI**

95%+ of LogoMotion Studio's value lives in the geometric monogram composer, live 60fps 3-second kinetic canvas, WCAG contrast check, and zero-backend SVG/PNG/WebM exports. An external AI Director added latency, Free Lives hearts, and a BYOK modal for tagline brainstorming that a fast local pairing lab handles instantly. `U30AI`, `/api/ai`, Free Lives, and the BYOK modal were cleanly removed and replaced with the **Offline Tagline & Brand Pairing Lab**.

## 20 Improvements Implemented

### Features
1. **Offline Tagline & Brand Pairing Lab**: Instant 1-click **Randomize Palette + Mark + Tagline** engine plus 3 clickable tagline chips (reactive to an optional keyword) and live spec readout.
2. **Live WCAG 2.1 Contrast Badge**: Calculates relative luminance and Text-on-BG contrast ratio (`AAA` / `AA` / `LOW`) in real time next to the color palette.
3. **1-Click Copy SVG XML**: Copies clean, escaped vector SVG markup directly to the clipboard alongside SVG download, 1200×630 OG PNG, 512×512 App Icon PNG, and 3s WebM export.
4. **Keyboard Shortcuts**: `Space` replays the 3s intro, `R` shuffles a new pairing, `G` toggles the studio grid, and `L` toggles loop (safely ignored while typing in inputs).
5. **Curated Bauhaus Foundry Palettes**: Added high-contrast Bauhaus Print, Dessau Cobalt, Foundry Ink, and Weimar Ochre palettes alongside Forest Signal and Paper Charcoal.

### UX & 80/20 Flow
6. **Zero-Friction Removal of AI/BYOK**: Eliminated `U30AI`, `/api/ai`, Free Lives hearts, and the BYOK modal so 100% of the studio works offline at zero latency.
7. **Accessible Live Regions & States**: Added `role="status" aria-live="polite"` on `#toast`, `aria-live="polite"` on the pairing spec readout, and `aria-pressed` on mark, font, weight, layout, and motion toggles.
8. **Touch-Friendly Mobile Targets**: Expanded mobile buttons, chips, and segmented controls to ≥44px height with clean single-column color pickers on small screens.
9. **Discoverable Shortcut Bar**: Added a compact keyboard shortcut legend right under the playback scrubber.

### Design & UI
10. **Bauhaus Print & Motion Foundry Identity**: Redesigned in stark off-white (`#F7F5F0`), jet black (`#111111`) 2px geometric borders, vermilion (`#E53935`), cobalt (`#1565C0`), and ochre (`#F9A825`) with crisp offset print shadows and zero dark SaaS glassmorphism.
11. **WCAG AA Contrast & Focus Rings**: High-contrast `#111111` ink on `#F7F5F0` paper and crisp `2px solid #1565C0` `:focus-visible` outlines.
12. **`prefers-reduced-motion` Support**: Respects OS reduced-motion preferences by pausing auto-loop on load at the finished `3.00s` lockup (while keeping manual Replay and scrubber active) and disabling CSS animations.
13. **360px Mobile Responsive Polish**: Clean single-column stacking, 2-column export grid, and zero horizontal overflow at 360px.

### Security & Privacy
14. **Strict SVG XML & Attribute Escaping**: Hardened `buildExportSvg()` and `buildMarkSvg()` with control-character stripping, XML entity escaping (`& < > " '`), hex color validation (`safeHex()`), and font/weight/mark/layout whitelists so user text can never break or inject into SVG exports.
15. **Zero Unescaped `innerHTML`**: Removed `innerHTML` in `renderControls()` — palette swatches and dots are built safely via `createElement`.
16. **Safe `localStorage` Wrapper & State Sanitization**: Added `safeStorageGet`/`safeStorageSet` and validated loaded state fields on startup so malformed storage cannot break rendering.
17. **External Link Hardening**: Added `rel="noopener noreferrer"` on the external `target="_blank"` author link.

### Copywriting
18. **Direct Foundry Voice (EN & FR)**: Sharpened headlines, subtitles, Pairing Lab copy, and buttons to a direct, anti-slop human tone.
19. **Honest "What's still unfinished" Note**: Clear EN & FR notes covering WebM browser limits, web-font SVG text references, and the 6 built-in geometric marks.
20. **Resilient WebM Recording Recovery**: Wrapped `MediaRecorder` capture in `try/finally` so the UI always resets cleanly even if a browser codec fails mid-recording.

## Still unfinished

- Video export relies on browser-native Canvas `MediaRecorder` (WebM); Safari and some mobile browsers have limited WebM support, and MP4/H.264 transcoding is not bundled.
- Exported SVGs reference web font names rather than converting text glyphs into outlined Bézier paths.
- Custom SVG mark upload and custom keyframe easing curves are not yet implemented.
