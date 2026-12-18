# Day 15 · CommuniDeck

A Dieter Rams / Braun-inspired offline travel phrase instrument: 6-language high-contrast flashcards, instant fullscreen show cards, SpeechSynthesis voice playback, and a 1-tap emergency card — zero backend, zero AI required, works in airplane mode.

## 80/20 AI Verdict: **REMOVE AI**

Curated 6-language visual flashcards, giant fullscreen show cards, SpeechSynthesis pronunciation, cultural tips, and offline custom cards deliver 90%+ of real-world travel value instantly with zero connectivity. We cleanly removed `U30AI`, `/api/ai`, Free Lives hearts, and the BYOK modal, replacing them with an instant **Quick Custom Card Builder** and a **1-Tap Braun Red Emergency Card**.

## 20 Improvements Implemented

### Features
1. **Removed unnecessary AI (`U30AI`, `/api/ai`, Free Lives, BYOK modal)**: Zero network calls, zero API keys, instant 100% offline reliability.
2. **Instant Offline Quick Custom Card Builder**: Type any phrase + icon directly on the main screen to save locally or flash fullscreen immediately (`Enter` flashes big).
3. **1-Tap Braun Red Emergency Card**: Launches the high-contrast emergency doctor/hospital card fullscreen in the active destination language in one tap from the hero bar.
4. **Fullscreen `Space`-to-speak & Copy Phrase button**: Press `Space` in fullscreen to speak aloud, `←`/`→` to browse, `Esc` to close, and copy any card's native phrase with one click.
5. **Custom Deck JSON Backup/Restore & Undo Delete**: Export/import favorites and custom cards as JSON, plus an instant Undo button in the toast when deleting a custom card.

### UX & 80/20 Flow
6. **Zero-friction controls above the fold**: Destination language strip, 1-tap Emergency Card, and Quick Card Builder sit immediately above the cards grid.
7. **Accessible `aria-live="polite"` toast & modal backdrop close**: Polite screen-reader announcements plus click-outside and `Esc` dismissal on modals.
8. **Search clear button & `/` keyboard shortcut**: Press `/` anywhere to jump to search, with a quick `✕` clear button.
9. **≥44px mobile touch targets**: Upgraded language pills, category chips, card actions, and fullscreen buttons for one-handed travel tapping.

### Design & UI
10. **Dieter Rams / Braun Travel Instrument identity**: Crisp matte white (`#F8F9FA`), precision dark graphite (`#1F2328`), international airport signage yellow (`#FFCC00`), Braun red (`#E03131`) emergency accent, and ultra-legible big-type cards.
11. **`prefers-reduced-motion` & `:focus-visible` rings**: Respects reduced-motion preferences and adds sharp high-contrast keyboard focus outlines.
12. **360px mobile responsive polish**: Single-column card stack, full-width search, and clean fullscreen scaling on narrow phone viewports.
13. **WCAG AA contrast & Print Pocket Sheet polish**: High-contrast muted graphite (`#4B5563`), RTL Arabic support, and clean 2-column pocket cheat-sheet printing.

### Security & Privacy
14. **Strict `escapeHtml()` & category/language whitelists**: Escapes `"` and `'` alongside `&`, `<`, `>`, whitelists categories and languages, and sanitizes all custom card inputs.
15. **Safe `localStorage` wrapper & validated state hydration**: Handles private-mode quota errors gracefully and caps custom cards at 100.
16. **JSON backup import size & schema guard**: Rejects files over 256 KB and sanitizes every imported card and favorite ID.
17. **`rel="noopener noreferrer"` & zero external API calls**: Hardened external links and eliminated all outbound API/key handling.

### Copywriting
18. **Direct, anti-slop EN & FR copy**: Sharpened hero eyebrow, subtitle, and button labels into Salah's concise human voice.
19. **Updated honest "What's still unfinished" notes**: Clearly reflects the 100% offline zero-AI architecture and OS voice limitations.
20. **Airport-signage Cultural Tip strip**: High-visibility yellow etiquette bar rendered safely via DOM `textContent`.

## Still unfinished

- Voice playback uses your device's built-in SpeechSynthesis voices — some OSes require downloading Thai or Arabic offline voices in system settings.
- Custom cards are saved for the active language only and are not auto-translated across all 6 languages.
- No two-way speech-to-text reply capture yet — CommuniDeck is built for clear, zero-internet showing and speaking.

Part of [The Unfinished 30](https://the-unfinished-30.vercel.app/) by [Salah Khenissi](https://www.linkedin.com/in/salahkhenissi/).
