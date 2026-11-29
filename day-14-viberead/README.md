# Day 14 · VibeRead

A Vintage Penguin Classics + Hi-Fi Cassette browser audiobook player: drop a PDF, Markdown file, or pasted essay to turn it into a chapterized audiobook with live sentence tracking — zero backend required.

## 80/20 AI Verdict: **KEEP AI (Optional Enhancer)**

Local PDF/MD/TXT parsing, chapter detection, SpeechSynthesis narration, sentence highlighting, sleep timer, and Quick Local Summary deliver 80%+ of the value offline. We keep `/api/ai` Free Lives + 5-provider BYOK as an optional enhancer for chapter summaries and spoken podcast intros without ever blocking offline listening.

## 20 Improvements Implemented

### Features
1. **PDF & text file size guard**: Enforces a 20 MB cap on PDFs and 2 MB cap on `.txt`/`.md` uploads with clear error toasts so oversized files never freeze the tab.
2. **Keyboard playback & chapter navigation**: `Space` (Play/Pause), `←` / `→` (previous/next sentence), `Shift+←` / `Shift+→` (previous/next chapter), and `Esc` (close modal), ignored while typing in inputs.
3. **Overall book reading progress bar**: Added a terracotta book-wide progress bar and live percentage alongside the per-chapter sentence progress bar.
4. **Saved Pins (safe multi-bookmarks)**: Pin any chapter + sentence spot in `localStorage`, jump back in one click, or remove pins cleanly.
5. **Reader font size (`A−` / `A+`) & Copy summary**: Adjust serif reading size (`15px–26px`, persisted) and copy local or AI summaries to clipboard.

### UX & 80/20 Flow
6. **Zero-friction Play above the fold**: Immediate Hi-Fi Cassette Play deck and inline keyboard shortcut legend so users press Play in one tap.
7. **Accessible `aria-live="polite"` toast & backdrop-click close**: Polite screen-reader announcements and click-outside/`Esc` dismissal on the BYOK modal.
8. **AI loading lock & offline clarity**: Disables AI buttons during generation and displays a clear offline badge when `/api/ai` is unreachable.
9. **≥44px mobile touch targets**: Upgraded transport buttons and primary controls for comfortable thumb tapping on phones.

### Design & UI
10. **Vintage Penguin Classics + Hi-Fi Cassette identity**: Warm book-cloth cream (`#FAF6EE`), Penguin terracotta (`#D95B26`) top bar and chapter rule, deep ink (`#1C1B19`), walnut & brushed brass (`#231A14` / `#C9A24D`) cassette player deck, and 68ch literary serif measure.
11. **`prefers-reduced-motion` & `:focus-visible` rings**: Stops continuous waveform `requestAnimationFrame` animation when reduced motion is enabled and adds crisp keyboard focus outlines.
12. **360px mobile responsive polish**: Clean stacking of player deck, reader header, and sidebar on narrow viewports with zero horizontal overflow.
13. **WCAG AA contrast & brass VU visualizer**: Tuned muted ink (`#574E45`), warm brass active-sentence highlight with terracotta underline, and brass VU waveform bars.

### Security & Privacy
14. **Strict `escapeHtml()`**: Added missing `"` and `'` escaping alongside `&`, `<`, `>` for all rendered chapter and UI strings.
15. **Safe `localStorage` wrapper & state validation**: Handles private-browsing quota errors and validates loaded `rate`, `pitch`, `fontSize`, indices, and bookmark arrays.
16. **`rel="noopener noreferrer"`, HTTPS endpoint check & safe HTML export**: Hardened all external links, enforced `https://` on custom AI endpoints, and cleared the API key field before exporting standalone HTML.
17. **Cleaned duplicate keys in FR I18N**: Removed duplicate `byokTitle`, `geminiStudio`, and `saveKey` keys from the French translation map.

### Copywriting
18. **Sharper anti-slop EN & FR copy**: Removed hardcoded "Gemini" labels in favor of multi-provider "Optional AI" and tightened hero/button copy in Salah's direct voice.
19. **Honest updated "What's still unfinished" notes**: Crisp, accurate notes on OS SpeechSynthesis voices, scanned PDFs without OCR, and mobile lock-screen pauses.
20. **Clear offline & file-error feedback**: Human EN/FR messages for offline PDF fallback, oversized uploads, and offline AI state.

## Still unfinished

- Audio relies on your OS and browser's built-in SpeechSynthesis voices — no cloud neural TTS MP3 export yet.
- Scanned image-only PDFs cannot be extracted without OCR; PDF parsing needs selectable text and pdf.js access.
- Some mobile browsers pause SpeechSynthesis when the screen locks.

Part of [The Unfinished 30](https://the-unfinished-30.vercel.app/) by [Salah Khenissi](https://www.linkedin.com/in/salahkhenissi/).
