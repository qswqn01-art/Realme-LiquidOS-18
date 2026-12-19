# Realme LiquidOS 18 — Realme UI edition

**Version 0.5.0 — Device dashboard and diagnostics**

Target: Realme Note 50 RMX3834, Android 15 / Realme UI, rooted + LSPosed.

## Included in 0.5.0
- Device dashboard showing model, Android release and SDK.
- Root availability check initiated by the user.
- GPU liquid-glass preview inside the companion app.
- Persistent preview and low-power switches.
- Copyable device report and guided LSPosed log collection.
- LSPosed class discovery for SystemUI.

## Important status
This build improves the companion app and diagnostics. It does **not** yet inject liquid-glass rendering into Quick Settings, notifications, volume, lock screen or SurfaceFlinger. The switches control the in-app preview only. SystemUI hooks must be implemented against verified RMX3834 firmware classes and method signatures; guessed hooks are intentionally not enabled.

## Build
GitHub Actions builds the APK on every push to main. Download the artifact from the latest successful workflow run.

## Performance
The OpenGL ES 2.0 preview runs continuously only while visible. Use the low-power switch to stop it. No dummy assets are added to inflate APK size.
