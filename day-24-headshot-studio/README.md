# Day 24 · Headshot Studio

A Leica / Parisian photo gallery lightbox in your browser that frames, color-grades, and exports crisp 1024×1024 LinkedIn-ready headshots locally — plus an optional AI 85mm Prompt Director.

## 80/20 AI Verdict: KEEP AI (Optional Enhancer)
Canvas crop/pan/zoom, 6 studio lighting presets, brand accent rings, hold-to-compare, and 1024×1024 PNG export deliver 80%+ of the value offline with zero API calls. Keeping `/api/ai` Free Lives + 5-provider BYOK as an optional text-only **AI 85mm Prompt & Retouch Director** adds bespoke art direction without ever touching your photo pixels or blocking the core workflow.

## 20 Improvements Implemented

### Features (5)
1. **Image File Type & Size Guard (≤ 20 MB)**: Validates uploaded/dropped files (`JPG`, `PNG`, `WebP`, `AVIF`, max 20 MB) with graceful load-error recovery.
2. **Hold-to-Compare Before/After Toggle**: Press and hold "Hold: Original" (or hold `C`) to inspect the ungraded source photo with an `ORIGINAL` overlay badge.
3. **Keyboard Shortcuts (`R`, `G`, `C`, Arrows, `+/-`)**: Reset framing, toggle rule-of-thirds guides, hold-compare original, nudge pan ±12px, and zoom from the keyboard.
4. **Hardened Optional AI Director**: Keeps Free Lives + 5-provider BYOK, adds a 25s `AbortController` timeout, `Escape` to close modal, and safe numeric clamping on AI-suggested grades.
5. **Local Preferences Persistence**: Remembers crop shape, studio preset, ring color/width, guides toggle, and language via safe `localStorage`.

### UX & 80/20 Flow (4)
6. **Accessible Status Line (`aria-live="polite"`)**: Live-region feedback with clear `ok`, `warn`, and `error` visual states.
7. **44px+ Mobile Touch Targets**: Buttons, presets, shape toggles, and ring swatches meet mobile tap ergonomics.
8. **Zero-Friction Offline Studio**: Loads Demo Portrait immediately; resets file input so re-uploading the same file works; "Instant Offline Prompt" works with zero keys.
9. **Double-Click Canvas Reset**: Double-clicking the lightbox stage snaps framing and zoom back to center.

### Design & UI (4)
10. **Leica / Parisian Photo Gallery Lightbox Identity**: Museum white `#FAF9F7`, hairline silver `#E2E0DC` frames, stark `#111111` ink, Instrument Serif italic display, and subtle Leica red dot `#E11D48` accent.
11. **WCAG AA Contrast Polish**: Crisp `#111111` / `#52504C` text hierarchy on `#FAF9F7` with zero SaaS clutter.
12. **360px Responsive Lightbox Layout**: Stacks cleanly on narrow screens with full-width export and zero horizontal overflow.
13. **`prefers-reduced-motion` Support**: Disables animations and transitions when reduced motion is preferred.

### Security & Privacy (4)
14. **`rel="noopener noreferrer"`**: Applied to all `target="_blank"` links, including dynamic BYOK provider key links.
15. **Zero Unescaped `innerHTML` Sinks**: Replaced `innerHTML` in `applyTranslations()`, `renderLives()`, `renderModal()`, and `guidesBtn` with safe DOM nodes and `textContent`.
16. **Safe `localStorage` Wrapper & HTTPS Endpoint Guard**: Guards storage access in `try/catch` and requires `https://` (or `http://localhost`) for custom AI endpoints.
17. **Local-Only Pixel Guarantee**: Portrait pixels stay 100% on the local HTML5 Canvas; the optional AI Director sends only role/wardrobe/lighting text selections.

### Copywriting (3)
18. **Gallery-Editorial EN & FR Voice**: Sharp, direct photography copy in both languages without filler.
19. **Clear Shortcut & Compare Hints**: Concise EN & FR canvas legend (`Drag · Scroll · Double-click reset · Hold C compare`).
20. **Honest "What's still unfinished" Note**: Clearly documents why local background segmentation and pixel-level image generation are out of scope for a single HTML file.
