# Day 18 · Burnout: Le Hamster sous Stéroïdes

A **Raw Punk Zine / Underground Manifesto** interactive book chapter & self-reflection tool built from Salah Khenissi's writing on Stage I of burnout—stark newsprint (`#F6F4EF`), heavy black ink (`#0D0D0D`), hazard-red (`#D92626`) warning stamps, and monospace diagnostics paired with sharp editorial serif.

## 80/20 AI Verdict: **KEEP AI**
- **80% Local Core (Zero Friction)**: Salah's full Stage I interactive chapter (EN & FR), private expandable reflection notes, 8-slider Wheel Speed Self-Check, deterministic offline Inner Saboteur diagnosis, animated SVG wheel meter, zine PNG Reflection Card, and Markdown (`.md`) notes export all work 100% locally offline.
- **20% Optional AI Enhancer**: Keeps `/api/ai` Free Lives + 5-provider BYOK (Gemini, Anthropic, OpenAI, Grok, Custom) for the optional *AI Inner Saboteur Coach* that reads your specific notes and scores to craft a deeper response—never gating the local experience.

## 20 Improvements Implemented

### Features (5)
1. **Deterministic offline Inner Saboteur diagnosis**: Maps your 8 slider scores directly to one of Salah's 3 archetypes (*The Compulsive Overachiever*, *The Anxious Perfectionist*, or *The Corporate People-Pleaser*) instantly offline—no API call required.
2. **2-step inline confirmation for Reset Private Answers**: Protects your private reflections and scores from accidental one-tap erasure with a 3-second confirmation guard.
3. **Export Private Notes as Markdown (`.md`)**: Downloads your Wheel Speed score, detected saboteur, 3 micro-brakes, weekly promise, and all 4 private chapter reflections in clean Markdown.
4. **Keyboard shortcuts (`P`, `Esc`)**: Press `P` to pause/resume the hamster wheel animation, and `Esc` to dismiss the Connect AI modal.
5. **Auto-respect `prefers-reduced-motion` on SVG wheel**: Automatically pauses the wheel animation on load when the user's OS prefers reduced motion.

### UX & 80/20 Flow (4)
6. **Accessible live toast (`aria-live="polite"`)**: Added zine-styled toast feedback for PNG downloads, Markdown exports, key saves/clears, and private resets.
7. **Accessible reflect toggles & slider labels**: Added `aria-expanded` on chapter reflection toggles and descriptive `aria-label` attributes on all 8 range sliders.
8. **Comfortable mobile touch targets**: Enlarged top-bar controls, rail button, and action buttons for effortless thumb taps.
9. **Offline-graceful AI credits bar**: Displays a calm *Offline Zine* notice when `/api/ai` is unreachable instead of a red *Game Over* banner.

### Design & UI (4)
10. **Raw Punk Zine / Underground Manifesto art direction**: Replaced soft pastel cards with stark newsprint (`#F6F4EF`), heavy `#0D0D0D` ink, hazard-red (`#D92626`) stamped badges, hard `2px` black rules, and photocopy offset shadows.
11. **Matching Zine PNG Reflection Card**: Updated `<canvas>` PNG export with stark `#0D0D0D` ink, `#D92626` hazard-red border, and the detected Inner Saboteur stamp.
12. **High-contrast `:focus-visible` outlines & reduced-motion CSS**: Crisp hazard-red keyboard focus rings and CSS transition fallbacks.
13. **360px mobile & slider-pole polish**: Stacks opposing slider poles cleanly on narrow phones so nothing wraps awkwardly or overflows horizontally.

### Security & Privacy (4)
14. **Strict HTML escaping & safe textarea assignment**: Escaped provider names, model names, and dynamic template strings inside `innerHTML`, and assigned reflection notes via `textarea.value` instead of raw HTML interpolation.
15. **`rel="noopener noreferrer"` on all external links**: Hardened header author link and all BYOK provider guide links.
16. **Safe `localStorage` wrapper (`safeStore`)**: Handles private-browsing quota/security errors gracefully with a user-visible warning.
17. **Custom AI endpoint HTTPS guard**: Blocks non-HTTPS custom endpoints (while permitting `localhost` / `127.0.0.1` for local models).

### Copywriting (3)
18. **Direct underground-manifesto EN & FR copy**: Sharpened badges, labels, and CTAs to match Salah's anti-slop voice while preserving 100% of his authentic Chapter 1 prose.
19. **Honest updated "What's still unfinished" section**: Clearly separates what works 100% locally from draft chapters and multi-week trend tracking.
20. **Clear clinical boundary callout**: Keeps the non-clinical self-reflection boundary crisp and prominent in both EN and FR.

## Still unfinished
- This is a self-reflection mirror, not a clinical diagnostic tool.
- Only Stage I of the burnout arc is published here; later stages (cynicism, quiet detachment, recovery) are still in draft form.
- No multi-week trend history or reminder loop yet (use **Export Notes (.md)** to archive snapshots).
