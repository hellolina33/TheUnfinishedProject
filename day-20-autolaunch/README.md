# Day 20 · AutoLaunch

A Swiss Brutalist editorial launchpad for indie makers and freelancers that turns a short project brief into a landing page blueprint, 14-day launch plan, and ship-ready checklist — 80% instant offline, with optional AI copy polish.

## 80/20 AI Verdict: **KEEP AI (Optional Enhancer)**
The structured Landing Page Blueprint, 14-day multi-channel calendar, and 12-item Ship Checklist deliver **80%+ of the value offline with zero latency**. Keeping `/api/ai` Free Lives + 5-provider BYOK strictly as an **optional enhancer** lets founders sharpen hero copy and generate a bespoke Day-1 launch post without ever blocking the core local workflow.

## 20 Improvements Implemented

### Features
1. **Persisted Day-1 AI Launch Post + One-Click Copy**: Saves the AI-generated Day-1 launch post in state and adds a dedicated **Copy Post** button directly in the output panel.
2. **Two-Step Reset Confirmation Guard**: Arms Reset for 4 seconds (`Confirm Reset?`) so users never accidentally wipe their brief and 26 launch checkboxes.
3. **JSON Backup & Restore**: Export and re-import your entire brief, checklist progress, and Day-1 post as a portable `.json` file.
4. **Keyboard Shortcuts (`1` / `2` / `3` & `Escape`)**: Switch instantly between Blueprint, 14-Day Plan, and Checklist tabs, and close the AI modal with `Escape`.
5. **Hardened Custom BYOK Endpoint Validation**: Enforces `https://` on custom OpenAI-compatible endpoints and degrades gracefully when `/api/ai` is offline.

### UX & 80/20 Flow
6. **Non-Blocking Optional AI Framing**: Clearly separates the instant 80% offline launch kit from the optional AI Copy & Post enhancer.
7. **Live Pitch Character Meter**: Inline character counter on the 1-line pitch field with a visual `60–140 chars · crisp` sweet-spot cue.
8. **ARIA Tablist Semantics & 44px+ Touch Targets**: Added `role="tab"`, `aria-selected`, `aria-controls`, and 44px minimum touch heights across controls.
9. **Persisted Active Tab & Language**: Remembers active tab and EN/FR language across page reloads.

### Design & UI (Swiss Brutalist Editorial Art Direction)
10. **Swiss Brutalist Launch Sheet Identity**: Crisp `#FFFFFF` grid canvas, stark `#0A0A0A` 2px borders, electric Klein blue `#0044FF` accents, oversized Swiss grotesk display type, and numbered grid cells (`01`, `02`, `03`).
11. **WCAG AA Contrast & Focus-Visible Rings**: Improved muted ink contrast (`#4A4F5E` on `#FFFFFF`) and added crisp `#0044FF` `:focus-visible` outlines.
12. **`prefers-reduced-motion` Support**: Disables CSS transitions/animations when OS reduced motion is active.
13. **360px Mobile Responsive Polish**: Clean single-column stacking, full-width header actions, and zero horizontal overflow on narrow mobile screens.

### Security & Privacy
14. **Hardened XSS Escaping (`esc()`)**: Escapes `&`, `<`, `>`, `"`, and `'` across all user brief inputs (`name`, `pitch`, `audience`, `pricing`) and AI responses before rendering previews or HTML snippets.
15. **Safe JSON Import Size & Schema Guards**: Rejects backups over 512 KB, parses inside `try/catch`, validates expected `brief` fields, and clamps string lengths.
16. **Safe `localStorage` Wrapper + Safe External Links**: Guards all storage calls against private-mode quota exceptions and enforces `rel="noopener noreferrer"` on all external links.

### Copywriting
17. **Direct, Anti-Slop EN & FR Voice**: Tightened hero badge, lead copy, and action labels in both English and French.
18. **Clearer Offline & AI Status Messaging**: Transparent status copy explaining that core tools stay 100% functional even if Free Lives are depleted or offline.
19. **Crisp Export & Copy Toast Feedback**: Distinct, actionable confirmation messages for HTML, Markdown, JSON, and Day-1 Post actions.
20. **Honest "What's still unfinished" Update**: Updated EN & FR unfinished items to clearly reflect offline template limits, BYOK CORS/HTTPS rules, and unbuilt integrations.

## Still unfinished
- Offline generation uses structured copywriting frameworks rather than live competitor research — always edit drafts to match your own voice.
- Direct browser BYOK calls depend on provider CORS policies (Anthropic requires their direct-browser header; custom endpoints must use HTTPS).
- No direct social scheduling, OG image canvas exporter, or Stripe checkout link creator yet.
