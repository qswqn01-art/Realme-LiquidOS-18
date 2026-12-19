# Realme UI porting notes

Target: RMX3834 / Android 15 / Realme UI.

## Rendering layers
- The GLSL demo is rendered by an OpenGL ES 2.0 surface inside the companion app.
- LSPosed currently performs class discovery only.
- The demo is not injected into SystemUI and does not alter SurfaceFlinger.
- SystemUI integration must be implemented only after collecting class names and method signatures from the exact firmware.

## Next engineering stage
1. Collect LSPosed class-discovery logs from the device.
2. Identify stable SystemUI entry points for shade, QS, volume and keyguard.
3. Prototype one reversible hook at a time.
4. Verify frame pacing and memory on the 4 GB device.
5. Add a disable switch and crash-safe rollback before expanding scope.

Do not add guessed SurfaceFlinger hooks or vendor-library replacements.
