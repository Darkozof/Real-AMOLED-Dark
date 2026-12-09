package com.darkozof.realdark;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class MainHook implements IXposedHookLoadPackage {

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (lpparam == null || lpparam.packageName == null) {
            return;
        }
        if ("com.android.systemui".equals(lpparam.packageName)) {
            SystemAmoledHook.init(lpparam.classLoader);
            XposedBridge.log("RealAmoledDark v1.0: SystemUI Monet AMOLED hook applied");
        } else if (!"android".equals(lpparam.packageName)) {
            AppAmoledHook.init(lpparam.packageName, lpparam.classLoader);
        }
    }
}
