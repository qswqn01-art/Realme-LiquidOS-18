# Realme LiquidOS 18 — 0.2.0 Alpha

Target: Realme RMX3834 / Android 15.

This alpha contains:
- An app-side animated glass preview and preference controls.
- A safe LSPosed bootstrap that detects SystemUI but does not hook or modify it yet.
- A GitHub Actions workflow to build a debug APK.

Important: The settings switches currently affect the app preview only. They do not activate system-wide glass effects. Whole-system integration requires firmware-specific reverse engineering and on-device testing before enabling hooks.

Build: GitHub Actions → Build LiquidOS APK → download artifact `LiquidOS-18-0.2.0-alpha`.
