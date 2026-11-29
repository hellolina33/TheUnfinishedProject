# Day 23 · Guitar Tuner

A tactile, in-browser guitar tuner combining real-time Web Audio microphone pitch detection with Karplus-Strong physical-modeling reference strings — styled like a Luthier's Workshop Bench.

## 80/20 AI Verdict: NO AI (Pure Acoustic)
Pitch detection and string synthesis are deterministic signal-processing tasks. Zero AI, zero APIs, zero network calls — 100% Web Audio running locally in browser RAM.

## 20 Improvements Implemented

### Features (5)
1. **Adjustable Noise Gate Slider**: Tune RMS sensitivity (`0.004`–`0.045`) with a live threshold marker on the input level bar to suppress room hum.
2. **Auto String / String Lock / Chromatic Modes**: Dedicated 3-way mode selector so you can track guitar strings automatically, lock onto one string, or tune freely in Chromatic mode.
3. **Keyboard Shortcuts (`1`–`6`, `Space`, `L`, `A`)**: Press `1`–`6` to pluck strings 6→1, `Space` to toggle the mic, `L` to toggle String Lock, and `A` to strum all 6 strings.
4. **Mic Permission & Error Recovery Guide**: Contextual recovery card when mic access is denied or opened over `file://`, with exact browser steps and instant ear-tuning fallback.
5. **Local Preferences Persistence**: Remembers tuning preset, A4 calibration, noise gate threshold, detection mode, and language across sessions.

### UX & 80/20 Flow (4)
6. **Accessible Live Status (`aria-live="polite"`)**: Announces mic activation, tab-hide auto-stop, and permission errors clearly.
7. **44px+ Mobile Touch Targets**: String pills, fretboard rows, mode toggles, and calibration buttons meet mobile tap ergonomics.
8. **Zero-Friction Ear Tuning**: Plucking any string on the fretboard or pressing `1`–`6` works immediately with zero microphone permission needed.
9. **Clean Strum & Loop Lifecycle**: Cancels overlapping arpeggio timers and updates loop reference notes when switching tunings.

### Design & UI (4)
10. **Luthier's Workshop Bench Identity**: Warm dark walnut bench (`#1C1510`), bone-ivory analog dial (`#E9DFD1`), brass (`#D4A24C`) markings, and grained rosewood fretboard with pearl inlays.
11. **High-Contrast Emerald Tuning Lock (`#22C55E`)**: Unmistakable green dial halo, LED lock, and crisp note readout within ±3.5 cents.
12. **360px Responsive Fretboard & Dial Fit**: Scales cleanly on narrow phones with zero horizontal overflow.
13. **`prefers-reduced-motion` Support**: Disables string vibration and glow animations when reduced motion is enabled.

### Security & Privacy (4)
14. **Explicit Zero-Recording AudioContext Cleanup**: Automatically stops mic tracks, disconnects `MediaStreamAudioSourceNode`, cancels animation frames, and suspends `AudioContext` on Stop, `visibilitychange` (tab hide), and `pagehide`.
15. **`rel="noopener noreferrer"`**: Applied to all `target="_blank"` external links.
16. **Zero Unescaped `innerHTML` Sinks**: Replaced `innerHTML` in string rendering, mic buttons, and translations with safe DOM nodes and `textContent`.
17. **Safe `localStorage` Wrapper**: All storage reads/writes are guarded with `try/catch` for private browsing resilience.

### Copywriting (3)
18. **Direct EN & FR Luthier Voice**: Accurate, concise acoustic terminology in both languages without filler.
19. **Clear Shortcut & Recovery Copy**: Plain-language EN & FR mic recovery checklist and keyboard legend.
20. **Honest "What's still unfinished" Note**: Clearly documents autocorrelation octave harmonics, monophonic tracking, and the 6 built-in presets.
