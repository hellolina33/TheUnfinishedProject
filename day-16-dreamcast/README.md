# Day 16 · DreamCast

A **Vintage Illustrated Storybook Nightlight** bedtime story & kids podcast creator designed to work 100% locally in the browser—deep velvet midnight (`#131629`), candle-gold (`#F4C97A`), and warm parchment storybook pages (`#FFF9EE`) for calm, high-contrast bedtime reading.

## 80/20 AI Verdict: **KEEP AI**
- **80% Local Core (Zero Friction)**: The procedural 4-chapter bedtime story engine (EN & FR, 3 age tiers, custom cozy detail), Web SpeechSynthesis slow narration, 5 Web Audio ambiences (pentatonic chimes + pink-noise rain/ocean/wind/fire), sleep fade-out timer, Night-Light clock overlay, and saved favorites all work instantly offline with zero API calls.
- **20% Optional AI Enhancer**: Keeps `/api/ai` Free Lives + 5-provider BYOK (Gemini, Anthropic, OpenAI, Grok, Custom) so parents can generate truly infinite original plots on demand—never blocking the core offline experience.

## 20 Improvements Implemented

### Features (5)
1. **Cozy Detail woven into offline stories**: Custom details/morals entered in the builder are now woven directly into Chapter 2 in both EN and FR offline stories (previously AI-only).
2. **Keyboard shortcuts**: `Space` toggles play/pause narration, `N` opens Night-Light mode, `R` generates a Surprise episode, and `Esc` closes modals or wakes the Night-Light screen.
3. **Live reading progress bar & dynamic chapter counts**: Added a candle-gold progress bar in the player and dynamic `idx / chapters.length` counters instead of hardcoded `/4`.
4. **JSON backup & restore for saved favorites**: Added `⬇ JSON` / `⬆ JSON` buttons on the Saved Bedtime Stories shelf with strict schema and size validation.
5. **Confirm-before-delete + 1-click Copy Text**: Prevents accidental one-tap deletion of saved stories (3-second inline confirmation) and adds a `Copy Text` button alongside `.txt` export.

### UX & 80/20 Flow (4)
6. **Accessible live toast & keyboard-navigable chapters**: Added `role="status" aria-live="polite"` to the toast, `aria-pressed` states on ambience toggles, and `tabindex="0"` + Enter/Space playback on story chapters.
7. **Bedtime-friendly touch targets**: Enlarged pill controls, close buttons, and action buttons for comfortable thumb taps on phones in dim rooms.
8. **Auto-start ambience on mode tap**: Tapping Rain, Ocean, Wind, or Fire automatically turns ambience ON instead of silently switching a muted mode.
9. **Offline-graceful AI credits bar**: Displays a calm *Local Mode* status when `/api/ai` is unreachable (e.g. local `file://` usage) instead of a red *Game Over* banner.

### Design & UI (4)
10. **Vintage Illustrated Storybook Nightlight art direction**: Replaced generic dark-purple gradients with deep velvet midnight (`#131629`), candle-gold (`#F4C97A`), hand-drawn star glyphs, and warm parchment story pages (`#FFF9EE`) with sepia ink.
11. **`prefers-reduced-motion` support**: Disables star twinkle, moon breathing, and heart animations for users who prefer reduced motion.
12. **High-contrast `:focus-visible` outlines & 360px layout polish**: Fixed grid `minmax(0, ...)` overflow on narrow screens and added crisp gold keyboard focus rings.
13. **Enhanced Night-Light overlay**: Displays live chapter progress and sleep timer countdown subtly under the breathing moon without brightening the room.

### Security & Privacy (4)
14. **Strict HTML escaping everywhere**: Escaped provider names, model strings, and saved-story language codes inside `innerHTML` templates to block stored XSS via manipulated `localStorage`.
15. **`rel="noopener noreferrer"` on all external links**: Hardened header author link and all BYOK provider guide links.
16. **Safe `localStorage` wrapper (`safeStore`)**: Wraps all storage reads/writes/removals to handle private-browsing quota/security exceptions gracefully with user feedback.
17. **Custom endpoint HTTPS guard & JSON import limits**: Blocks non-HTTPS custom AI endpoints (allowing `localhost`/`127.0.0.1` for local models) and caps imported story backups at 512 KB with structure checks.

### Copywriting (3)
18. **Direct, anti-slop EN & FR hero copy**: Tightened headlines, subtitles, and badges into Salah's clear, warm voice.
19. **Localized placeholder switching**: `Cozy Detail / Moral` input placeholder now switches cleanly between EN and FR.
20. **Updated honest "What's still unfinished" section**: Clearly separates what now works locally from real browser limitations (OS voice quality, no MP3 export, no lock-screen media session).

## Still unfinished
- Browser `SpeechSynthesis` voices vary widely across operating systems; studio-grade neural voices would require a paid TTS backend.
- The offline story engine mixes modular scenes, so after 10–15 nights you may recognize familiar rhythms unless using the optional AI Story button.
- No native MP3 export or mobile lock-screen background audio session yet.
