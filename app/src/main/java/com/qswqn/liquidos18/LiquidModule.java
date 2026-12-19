package com.qswqn.liquidos18;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import de.robv.android.xposed.XposedBridge;

/** Safe bootstrap only. No SystemUI methods are hooked in this alpha. */
public class LiquidModule implements IXposedHookLoadPackage {
  @Override public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
    if ("com.android.systemui".equals(lpparam.packageName)) {
      XposedBridge.log("LiquidOS 18: SystemUI detected; compatibility hooks are disabled in 0.2.0-alpha.");
    }
  }
}
