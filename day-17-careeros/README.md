# Day 17 · CareerOS

A **Crisp Financial Times / Editorial Desk** job search & freelance pipeline OS built as a single standalone HTML file—salmon-tinted newsprint (`#FDF7F2`), deep ink (`#18181B`), forest-green (`#166534`) offer tags, razor-thin column rules, zero accounts, and instant browser persistence.

## 80/20 AI Verdict: **KEEP AI**
- **80% Local Core (Zero Friction)**: The 5-stage Kanban board, live metrics ledger, overdue follow-up counter & filter, per-role interview prep checklist, 4 outreach templates (EN/FR), CSV export, and JSON backup/restore all run 100% locally offline.
- **20% Optional AI Enhancer**: Keeps `/api/ai` Free Lives + 5-provider BYOK (Gemini, Anthropic, OpenAI, Grok, Custom) for role-specific outreach pitches and tailored interview prep questions on demand—never gating the local desk.

## 20 Improvements Implemented

### Features (5)
1. **Overdue follow-up counter & 1-click "Overdue" filter**: Added an `Overdue (N)` filter pill with live count next to `All` / `Full-time` / `Freelance` so urgent follow-ups surface immediately.
2. **Keyboard shortcuts (`N`, `/`, `Esc`)**: Press `N` to add a new opportunity, `/` to jump to search, and `Esc` to dismiss any open modal.
3. **2-step inline confirmation for Reset Demo & Delete**: Prevents accidental pipeline wipe or opportunity deletion with a 3-second confirmation guard.
4. **CSV formula-injection-safe export**: Neutralizes spreadsheet formula prefixes (`=`, `+`, `-`, `@`, `\t`, `\r`) before quoting cells so exported CSVs are safe in Excel and Google Sheets.
5. **Strict JSON import schema & 512 KB size validation**: Sanitizes imported opportunities (coercing invalid stages safely to `wishlist`, enforcing date format and checklist structure) and rejects oversized/malformed files.

### UX & 80/20 Flow (4)
6. **Accessible live toast & keyboard-navigable cards**: Added `role="status" aria-live="polite"` to the toast, `tabindex="0"` + Enter/Space card opening, and `aria-label` on `←` / `→` stage controls.
7. **Comfortable touch targets & undefined CSS variable fix**: Fixed undefined `var(--line)` / `var(--surface-2)` in the BYOK modal and enlarged stage-move buttons, filter pills, and modal close buttons.
8. **Offline-graceful AI credits bar**: Displays a calm *Local Desk* notice when `/api/ai` is unreachable instead of a red *Game Over* banner.
9. **Persisted sender profile**: Automatically remembers your name and 1-line proof point in `localStorage` across sessions.

### Design & UI (4)
10. **Crisp Financial Times / Editorial Desk art direction**: Replaced generic SaaS purple cards with salmon-tinted newsprint (`#FDF7F2`), deep ink (`#18181B`), forest green (`#166534`) offer accents, `Newsreader` editorial serif headlines, and razor-thin column rules.
11. **`prefers-reduced-motion` & `:focus-visible` outlines**: Disables animations when requested by the OS and adds sharp high-contrast focus outlines.
12. **360px mobile & narrow-screen polish**: Full-width search on small screens and horizontal scroll-snap on the 5-column Kanban ledger.
13. **Editorial empty-column state**: Displays a clean dashed empty-column notice instead of blank voids when a stage has zero leads.

### Security & Privacy (4)
14. **Strict HTML escaping everywhere**: Escaped provider names, model names, follow-up date strings, and card badges inside `innerHTML` templates.
15. **`rel="noopener noreferrer"` on all external links**: Hardened header author link and all BYOK provider guide links.
16. **Safe `localStorage` wrapper (`safeStore`)**: Handles private-browsing quota and security errors gracefully with a user-visible warning.
17. **Custom AI endpoint HTTPS guard**: Requires `https://` (or `localhost` / `127.0.0.1`) before sending a user's API key to a custom endpoint.

### Copywriting (3)
18. **Removed duplicate `byokAiPitch` i18n key & sharpened EN/FR copy**: Cleaned up duplicate translation key and tightened copy to direct editorial prose.
19. **Localized search & checklist placeholders**: Automatically switches `searchInput` and `newCheckItemInput` placeholders between EN and FR.
20. **Updated honest "What's still unfinished" section**: Clearly documents local capabilities vs. real limitations (no email/calendar sync, no ATS scraper).

## Still unfinished
- No calendar/email sync or push notifications for follow-up dates; reminders are visible when you open the desk.
- Data lives strictly in browser `localStorage`—use **⬇ JSON** periodically to back up your pipeline.
- No automatic job-board URL scraper yet; opportunities are entered manually.
