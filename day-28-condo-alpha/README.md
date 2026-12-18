# Day 28 · BKK Yield Alpha

Architectural real-estate yield & daily livability ledger — preloaded with 3 Bangkok condos (**Thonglor**, **Ari**, **Asoke**) plus 5 Hipflat quick-load projects, and customizable for any city or currency (`THB`, `EUR`, `USD`).

## 80/20 AI Verdict: **REMOVE AI**
Bangkok condo presets + exact Gross/Net/Cash-on-Cash/Cashflow math + Lifestyle Alpha Score + deterministic Risk Flags deliver **95%+ of the value locally with zero API latency**. `U30AI`, `/api/ai`, Free Lives hearts, and the BYOK modal were cleanly removed and replaced by a live, zero-click **Due-Diligence & Risk Flag Engine**.

## 20 Improvements Implemented

### Features (5)
1. **Live Deterministic Due-Diligence & Risk Flag Engine** — automatically flags CAM/rent drag (>12% watch, >18% critical), negative or thin cashflow, low transit/resale liquidity, `-15% rent / +6% vacancy` shock sensitivity, and negative leverage / break-even risk, paired with 5 interactive due-diligence checks and a 1-click plain-text report copy.
2. **CSV Formula-Injection Protection** — prefixes spreadsheet-active leading characters (`=`, `+`, `-`, `@`, tab, CR) before quoting in exported CSVs.
3. **Currency Switcher FX Auto-Scaling & Step Precision** — dynamically adjusts numeric input `step` sizes per currency (`THB`, `EUR`, `USD`) and offers an optional static-FX auto-scale toggle when switching currencies.
4. **JSON Backup & Restore + Contextual Save UX** — export/import saved comparison units as JSON and dynamically toggle the primary button between *Save to Comparison* and *Update Saved Unit*.
5. **Keyboard Shortcuts** — `Ctrl/⌘+S` saves the current unit to the comparison ledger, `Ctrl/⌘+E` exports CSV, and `Escape` cancels an armed reset.

### UX & 80/20 Flow (4)
6. **Zero-API Friction** — removed all network calls, API keys, and wait states so every calculation and risk check updates instantaneously on input.
7. **Two-Click Reset Confirmation** — *Reset Demo* arms for 3.2 seconds (*Click again to reset*) to prevent accidental loss of custom deals.
8. **Accessible Live Regions** — added `role="status"` and `aria-live="polite"` to toast feedback and `aria-live="polite"` to the Due-Diligence Engine.
9. **Mobile Touch Targets (≥44px)** — enlarged topbar buttons, currency tabs, Hipflat chips, and action buttons on narrow screens.

### Design & UI (4)
10. **Architectural Real-Estate Ledger Identity (Monocle / Bangkok Modernism)** — warm concrete `#F4F2EE`, deep teak `#1E1B18`, Thai celadon `#2D6A4F`, warm brass `#B8860B`, crisp 4px architectural radii, top rules, and `tabular-nums` alignment.
11. **WCAG AA Contrast Polish** — tuned muted ink (`#524C44`), celadon, brass-amber, and crimson tokens for crisp legibility on light surfaces.
12. **Focus-Visible & `prefers-reduced-motion` Support** — visible keyboard focus rings across all interactive controls and reduced-motion media query handling.
13. **Responsive 360px Layout Polish** — tightened padding and single-column KPI stacking on compact mobile viewports.

### Security & Privacy (4)
14. **Strict XSS Escaping Audit** — escaped every dynamic string and attribute (`p.id`, `p.name`, `p.area`, `p.meta`, formatted currency, and checklist text) before DOM insertion.
15. **Hardened External Links** — added `rel="noopener noreferrer"` on all `target="_blank"` links.
16. **Safe `localStorage` Wrapper & Schema Sanitization** — guarded storage reads/writes against private-mode/quota errors and clamped all loaded fields to safe numeric ranges.
17. **Safe JSON Import Guards** — enforces `.json` type check, 256 KB max size limit, and full schema sanitization before restoring state.

### Copywriting (3)
18. **Direct EN & FR Voice** — tightened hero copy, button labels, and comparison guidance to a crisp, anti-slop voice in both languages.
19. **Actionable Bangkok & Global Due-Diligence Checks** — adapts the 5 checklist items to Thai Freehold 49% foreign quota / Chanote title vs. international HOA bylaws and debt-rate stress tests.
20. **Honest "What's Still Unfinished" Scope** — documents exact excluded items (Thai 2% transfer / 3.3% SBT taxes, static reference FX rates, manual lifestyle scores).
