# Day 21 · HabitQuest

A cozy pixel-art field journal habit tracker that turns 3–5 daily habits into small winnable quests, with XP progression, Rest Day Shields, a 28-day heatmap, and instant local momentum insights — zero servers, zero API keys, zero guilt.

## 80/20 AI Verdict: **REMOVE AI**
RPG quests, XP leveling, Rest Day Shields, the 28-day heatmap, and deterministic **Momentum & Streak Insights** deliver **95%+ of the value locally with zero friction**. The previous AI Guild Coach, `/api/ai` calls, Free Lives hearts, and BYOK modal added network latency for reflections that are faster and more trustworthy when computed directly from your real completion stats.

## 20 Improvements Implemented

### Features
1. **Deterministic Momentum & Streak Insight Engine**: Computes real 7-day completion rate, week-over-week trend (`+X% 7d`), unbroken active/shielded streak, XP needed for next level, and your anchor habit of the week — instantaneously offline.
2. **Two-Step Reset Demo Confirmation Guard**: Arms Reset Demo for 4 seconds (`Confirm Reset?`) to prevent accidental history wipes.
3. **Keyboard Shortcuts (`1`–`9`, `S`, `N`, `Escape`)**: Toggle quests 1–9 from the keyboard, activate Rest Day Shield (`S`), focus the new quest input (`N`), or cancel editing (`Escape`).
4. **Cancel Edit Button**: Cleanly exit quest edit mode without modifying the quest.
5. **Markdown Weekly Summary Export**: One-click **Export Summary (.md)** button downloads a clean 7-day field report alongside JSON backup.

### UX & 80/20 Flow
6. **Zero-Latency Local Field Journal**: Cleanly removed `U30AI`, `/api/ai`, Free Lives bar, and BYOK modal — zero network requests or API friction.
7. **Tap-to-Inspect 28-Day Heatmap**: Clicking or tapping any heatmap cell highlights it and shows that day's XP, quest count, and 1-line log in a dedicated readout bar (works on mobile without hover).
8. **44px+ Mobile Touch Targets & Accessible Controls**: Enlarged quest rows, edit/delete buttons, and action buttons to ≥44px touch targets with `aria-pressed`, `role="button"`, and keyboard Enter/Space support.
9. **Persisted Language & Journal State**: Remembers EN/FR language and all journal history safely in `localStorage`.

### Design & UI (Cozy Pixel-Art Field Journal Art Direction)
10. **Stardew / Game Boy Color Inspired Field Journal**: Warm parchment (`#F5EEDC`), forest ink (`#1E2D24`), emerald (`#2E8B57`) & gold (`#D49B27`) pixel-crisp badges, lined-paper backdrop, and tactile 2px borders with offset shadows — zero generic dark-mode SaaS cards.
11. **WCAG AA Contrast & Focus-Visible Rings**: High-contrast forest ink and warm muted labels (`#46574C`) with crisp gold `:focus-visible` outlines.
12. **`prefers-reduced-motion` Support**: Disables CSS transitions and skips floating XP/confetti particle animations when reduced motion is enabled.
13. **360px Mobile Responsive Polish**: Crisp 7-column heatmap grid, stacked insight stats, and zero horizontal overflow on narrow mobile screens.

### Security & Privacy
14. **Strict XSS Escaping (`esc()`) & Weight Allowlist**: Escapes `&`, `<`, `>`, `"`, and `'` on all quest titles, hero names, and daily logs, and validates quest weights against `small | medium | boss`.
15. **Safe JSON Import Validation & 512 KB Size Guard**: Rejects oversized files, parses inside `try/catch`, sanitizes imported quests (max 20, clamped titles) and history (`YYYY-MM-DD` date keys, bounded XP/log lengths) before saving.
16. **Safe `localStorage` Wrapper + Safe Links**: Guards all storage calls against private-mode quota errors and enforces `rel="noopener noreferrer"` on external links.

### Copywriting
17. **Warm, Anti-Slop Field Journal Voice (EN & FR)**: Sharpened eyebrow, subtitle, and button copy in both English and French.
18. **Data-Backed Insight Copy**: Replaced generic motivational filler with concrete numbers-first momentum insights in EN & FR.
19. **Clear Heatmap & Shortcut Hints**: Concise legend copy explaining tap-to-inspect and `[1-9]` / `[S]` shortcuts.
20. **Honest "What's still unfinished" Update**: Removed outdated BYOK AI bullet and kept the unfinished list honest about local-only storage and unbuilt weekday schedules/campaigns.

## Still unfinished
- All quest history lives in your browser's `localStorage` (no cloud sync or push reminders) — use Backup JSON when switching devices.
- No multi-week boss campaigns, custom weekday schedules (e.g., Mon/Wed/Fri only), or shared party quests yet.
- Insights run 100% locally from your completion history — zero servers, zero API keys, zero accounts.
