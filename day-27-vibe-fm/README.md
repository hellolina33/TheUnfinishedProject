# Day 27 · VIBE-FM

A 1970s Japanese Hi-Fi Receiver (Marantz / Sansui inspired) procedural Web Audio focus radio with an illuminated analog dial, live FFT/oscilloscope visualizer, ambient texture mixer, and integrated Pomodoro deck — zero external audio files.

## 80/20 AI Verdict: **NO AI (already pure offline Web Audio)**

VIBE-FM delivers 100% of its value offline through live procedural Web Audio synthesis, DSP noise layers, an instant local mood tuner, and a built-in Pomodoro timer. Adding an external LLM would only introduce latency and API keys where instant hardware-like control is the entire point.

## 20 Improvements Implemented

### Features
1. **Smooth Station Crossfade**: Ramps `stationBus` gain down (`90ms`), swaps oscillators/timers, and fades smoothly back in (`220ms`) to eliminate clicks and pops when tuning channels.
2. **Smooth Mute Fade & Dedicated Metallic Mute Switch**: Added a physical-style **MUTE** toggle button (and `M` shortcut) with smooth gain ramping that preserves your master volume level.
3. **Clean `AudioContext` Suspend/Resume**: On Power Off, smoothly fades master gain to silence and calls `ctx.suspend()` so background vinyl/rain buffers use 0% CPU while idle; cleanly resumes on Power On.
4. **Persistent Focus Session Stats Counter**: Tracks both completed sessions and total focused minutes (`sessions · Xm`) in `localStorage`, plus a 1-click stats reset button.
5. **Fixed Auto-Tune on Pomodoro Start & DJ Narrator Station Name**: Fixed the listener-binding bug so "Auto-tune radio when focus session starts" actually powers on the receiver, and fixed `st.name` (`undefined`) → localized `getStationName(st)`.

### UX & 80/20 Flow
6. **Hardware Faceplate Ergonomics**: Grouped Power, Mute, Master Volume, and Visualizer toggle (`FFT BARS` / `OSCILLOSCOPE`) cleanly on the receiver deck.
7. **Accessible Live Regions & Toast**: Added `role="status" aria-live="polite"` on both the DJ narrator readout and toast notifications, plus `aria-pressed` states on station presets, Power, Mute, and Pomodoro tabs.
8. **Touch-Friendly Mobile Targets**: Expanded mobile buttons, preset switches, mood chips, and Pomodoro controls to ≥44px height.
9. **Persisted Auto-Tune Checkbox**: Saves the `pomoSync` checkbox preference in `localStorage` across sessions.

### Design & UI
10. **1970s Japanese Hi-Fi Receiver Identity (Marantz / Sansui)**: Restyled into brushed dark bronze/champagne (`#181614` / `#221E1A`), walnut side-panel trim (`#5C3A21`), recessed black dial glass, glowing amber (`#F5B041`) & cyan (`#4FD1C5`) readouts, and beveled metallic toggle switches.
11. **WCAG AA Dial & Faceplate Contrast**: Tuned warm ivory text (`#F5EFE6`), champagne labels (`#B5AA9C`), and luminous dial accents to pass AA contrast, with crisp `:focus-visible` outlines.
12. **`prefers-reduced-motion` Support**: Respects OS reduced-motion preferences by rendering a calm static dial baseline instead of animated bars and disabling CSS transitions.
13. **360px Console Polish**: Clean 2-column preset switch layout, full-width master volume slider, and compact receiver chassis padding at 360px.

### Security & Privacy
14. **Zero Unescaped `innerHTML`**: Replaced `innerHTML` in `renderPresets()` with `createElement` + `textContent`.
15. **Safe `localStorage` Wrapper & Clamped Prefs Validation**: Centralized `safeStorageGet`/`safeStorageSet` and clamped all persisted numeric values (`stationIdx`, `master`, `vinyl`, `rain`, `bass`, `sessions`, `focusMins`) so corrupted storage cannot break Web Audio nodes.
16. **External Link Hardening**: Added `rel="noopener noreferrer"` on the external `target="_blank"` author link.
17. **Web Audio Capability Guard**: Handles missing `AudioContext` / `webkitAudioContext` gracefully with a user-facing toast instead of throwing.

### Copywriting
18. **Direct Hi-Fi Receiver Copy (EN & FR)**: Sharpened faceplate labels, mood chips, and DJ narrator lines to a crisp hardware tone without filler buzzwords.
19. **Honest "What's still unfinished" Note**: Clear EN & FR notes covering procedural loops vs. studio tracks, mobile OS audio suspension, and local-only session stats.
20. **Live Browser Tab Countdown**: Updates `document.title` with the active Pomodoro timer (`24:59 · VIBE-FM`) while running and restores the base title on pause/reset.

## Still unfinished

- All 4 stations are lightweight procedural Web Audio loops rather than full human-produced studio tracks.
- Mobile browsers may pause Web Audio when the screen locks or the tab moves to the background.
- No audio export/recording of your custom mix yet, and the Pomodoro session counter lives only in browser `localStorage`.
