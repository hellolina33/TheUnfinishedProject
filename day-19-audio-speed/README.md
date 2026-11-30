# Day 19 · Audio Speed Editor

An OP-1 inspired, 100% in-browser audio speed, trim, and WAV export hardware deck built with Web Audio API — zero uploads, zero API calls, zero latency.

## 80/20 AI Verdict: **REMOVE AI**
Waveform trimming, pitch-preserved speed shifting, and offline 16-bit WAV rendering deliver **100% of the core value locally** in the browser. The previous AI Pacing Advisor, `/api/ai` calls, Free Lives hearts, and BYOK modal added network friction for advice that is faster and more actionable as instant one-click **Smart Pacing Presets** (`Podcast 1.25x`, `Study 0.85x`, `Voice Note 1.5x`, `Slow-Mo 0.6x`) paired with a live **Time Saved / Added** readout.

## 20 Improvements Implemented

### Features
1. **Smart Pacing Presets**: One-click preset cards (`Podcast 1.25x`, `Study 0.85x`, `Voice Note 1.5x`, `Slow-Mo 0.6x`) that instantly configure speed, Preserve Pitch, and Loop state with zero API latency.
2. **Live Time-Saved / Added Readout**: Real-time pill showing exact seconds/minutes saved or added (and percentage shift) from your current trim + speed.
3. **A/B Trim Markers (`Set A` / `Set B`)**: Drop trim start and end points directly at the live playhead via buttons or `[A]` / `[B]` keys.
4. **Click-Free Fade-In / Fade-Out Safety**: Optional 25ms linear micro-fade applied during offline WAV export to eliminate boundary clicks and pops.
5. **Full Keyboard Control**: `Space` (Play/Pause), `R` (Reset trim & speed), `L` (Toggle Loop), `A`/`B` (Set Trim Start/End), and `←`/`→` (Seek ±1s, or ±5s with `Shift`).

### UX & 80/20 Flow
6. **Zero-Friction Local Deck**: Cleanly removed `U30AI`, `/api/ai`, Free Lives bar, and BYOK modal so every control responds instantaneously offline.
7. **Estimated WAV File Size Preview**: Displays live estimated 16-bit PCM WAV size (`~MB`) right beside the Export button before rendering.
8. **44px+ Mobile Touch Targets & Wider Trim Hitboxes**: Upgraded transport buttons, preset pills, and waveform handle hitboxes (`24px`) for comfortable touch editing.
9. **Persisted Deck Preferences**: Remembers language, volume, loop state, preserve-pitch, and fade-safety across visits.

### Design & UI (OP-1 Hardware Deck Art Direction)
10. **Teenage Engineering / OP-1 Aesthetic**: Anodized light aluminum chassis (`#EAECEB`), matte charcoal hardware keys (`#202224`), and crisp `#0B0D0F` OLED display with `#FF6B00` orange trim markers and `#00D4AA` cyan waveform bars.
11. **WCAG AA Contrast & Focus-Visible Rings**: Improved muted label contrast on both light chassis and dark OLED surfaces, plus high-visibility orange `:focus-visible` outlines.
12. **`prefers-reduced-motion` Support**: Automatically disables transitions and animations for users who prefer reduced motion.
13. **360px Mobile Layout Polish**: Cleanly stacks transport controls, volume bar, duration cards, and Smart Pacing cards without horizontal overflow.

### Security & Privacy
14. **Strict File Type & 100 MB Memory Guard**: Validates MIME types and audio extensions and blocks files over 100 MB before `decodeAudioData` to prevent browser tab crashes.
15. **Safe `localStorage` Wrapper**: Guards all preference reads/writes with `try/catch` to handle private-browsing quota/security restrictions cleanly.
16. **Zero `innerHTML` with Untrusted Data & Safe Links**: All dynamic UI updates use `textContent`, zero remote API calls remain, and external links enforce `rel="noopener noreferrer"`.

### Copywriting
17. **Direct, Anti-Slop EN & FR Voice**: Tightened hero eyebrow, subtitle, and dropzone labels in both English and French.
18. **Actionable Outcome Microcopy**: Replaced generic advisor copy with concrete listening outcomes on each Smart Pacing card.
19. **Inline Shortcut Cheat-Sheet**: Updated the OLED footer with a scannable keyboard shortcut bar in EN & FR.
20. **Honest "What's still unfinished" Note**: Updated to reflect the newly shipped fade-safety envelope while staying candid about pure-JS OLA limits and uncompressed WAV file sizes.

## Still unfinished
- Pitch-preserved WAV export uses a lightweight Hann-windowed overlap-add (OLA) time-stretcher in pure JS; extreme speeds (`0.5x` or `2.5x`) on sharp drums can sound slightly metallic compared to RubberBand WASM.
- Exports uncompressed 16-bit WAV only (no MP3/AAC encoder bundled), so long podcasts produce larger files.
- No waveform zoom or multi-clip splicing yet — single-clip trim, fade safety, and speed only.
