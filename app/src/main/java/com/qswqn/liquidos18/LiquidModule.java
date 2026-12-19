package com.qswqn.liquidos18;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * LiquidOS 18 v0.3.0-alpha.
 *
 * This stage deliberately performs read-only SystemUI class discovery.
 * Realme UI is a vendor-modified SystemUI; changing guessed classes blindly
 * can crash the notification shade or leave the device without a usable UI.
 */
public class LiquidModule implements IXposedHookLoadPackage {
    private static final Set<String> SEEN = ConcurrentHashMap.newKeySet();
    private static final String[] TOKENS = {
        "NotificationShade", "QSPanel", "QuickSettings", "VolumeDialog",
        "StatusBar", "Keyguard", "BrightnessSlider", "TileLayout",
        "PanelView", "NotificationPanel"
    };

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"com.android.systemui".equals(lpparam.packageName)) return;

        XposedBridge.log("LiquidOS18: diagnostic discovery active for SystemUI; no visual hooks enabled yet.");

        try {
            XposedBridge.hookAllMethods(ClassLoader.class, "loadClass", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    Object result = param.getResult();
                    if (!(result instanceof Class<?>)) return;
                    String name = ((Class<?>) result).getName();
                    for (String token : TOKENS) {
                        if (name.contains(token) && SEEN.add(name)) {
                            XposedBridge.log("LiquidOS18_CLASS: " + name);
                            break;
                        }
                    }
                }
            });
        } catch (Throwable t) {
            XposedBridge.log("LiquidOS18: class discovery hook failed: " + t);
        }
    }
}
