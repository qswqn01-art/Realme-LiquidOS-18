# Realme LiquidOS 18 — OneFluid-inspired Realme UI edition

**Version 0.4.0-alpha — GPU shader foundation**

Target: Realme Note 50 RMX3834, Android 15 / Realme UI, rooted + LSPosed.

## Added in 0.4.0
- Animated OpenGL ES 2.0 fragment shader (liquid_glass.frag).
- Dedicated GLSurfaceView renderer for the live in-app GPU preview.
- Realme porting notes and shader asset documentation.
- LSPosed class discovery remains read-only.

## Important limitations
The animated shader currently renders inside the LiquidOS companion app only. It is not yet injected into Quick Settings, notifications, volume, lock screen or SurfaceFlinger. The LSPosed bridge still gathers real firmware class names. A SystemUI port must be implemented against the exact RMX3834 class/method signatures before enabling hooks.

## Build and test
Build with GitHub Actions, install the new 0.4.0-alpha APK, open LiquidOS 18 and check the live animated GPU preview. Keep the LSPosed module enabled only for class discovery. Do not expect system-wide appearance changes in this build.

## Performance
The preview uses a continuous OpenGL ES 2.0 render loop. On a 4 GB device, close the preview when not testing. This build intentionally avoids large dummy files: APK size is not a measure of shader quality or system integration.
