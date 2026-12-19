# Realme LiquidOS 18 — iOS Liquid Glass Edition

**Current stage: 0.3.0-alpha (SystemUI discovery build)**

Target device: Realme Note 50 (RMX3834), Android 15 / Realme UI.

## What this build does
- Registers as an LSPosed/Xposed module.
- Runs only in `com.android.systemui`.
- Safely records names of loaded SystemUI classes related to Quick Settings, notifications, volume, status bar and keyguard.
- Keeps a small in-app visual preview.

## What it does NOT do yet
This build does **not** apply Liquid Glass styling to SystemUI. It does not yet change Quick Settings, notification cards, volume UI, blur, or animations. Class discovery is required first because Realme modifies AOSP SystemUI and guessed hooks can crash the interface.

## Test procedure
1. Build and install the latest APK.
2. In LSPosed, enable LiquidOS 18 and include **System UI** (`com.android.systemui`) in its scope.
3. Reboot the phone.
4. Open Quick Settings, expand it fully, open notifications, and change volume once.
5. Open LSPosed Manager → Logs and filter for `LiquidOS18_CLASS:`.
6. Share those log lines. They identify the actual classes on this firmware and are used to implement version-specific visual hooks.

If the module does not appear in LSPosed, confirm that the installed APK is the latest Actions artifact and that the manifest contains Xposed metadata.

## Safety
No SystemUI visual hooks are enabled in this diagnostic build. Keep a way to disable the module in LSPosed if later experimental builds cause problems.
