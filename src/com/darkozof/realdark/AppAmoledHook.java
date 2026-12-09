package com.darkozof.realdark;

import android.app.ActivityThread;
import android.app.Application;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;

public class AppAmoledHook {

    private static boolean isDarkMode() {
        try {
            Application app = ActivityThread.currentApplication();
            if (app != null && app.getResources() != null) {
                int night = app.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
                return night == Configuration.UI_MODE_NIGHT_YES;
            }
        } catch (Throwable ignored) {}
        return true;
    }

    // Surgically converts low-saturation dark-gray / warm-dark backgrounds to pure AMOLED black (#000000)
    // and elevated dark bars/chips/search boxes to deep neutral (#0B0B0B / #0D0D0D).
    // Leaves light mode, text, icons, photos, and accent buttons completely untouched.
    private static int mapDarkColor(int c) {
        if ((c & 0xFF000000) != 0xFF000000) return c;
        if (c == 0xFF000000) return c;

        switch (c) {
            case 0xFF1E1F20:
            case 0xFF1F1F1F:
            case 0xFF1F2C34:
            case 0xFF202C33:
                return 0xFF0B0B0B;
            case 0xFF0B141A:
            case 0xFF111B21:
                return 0xFF000000;
            default:
                break;
        }

        int r = (c >> 16) & 0xFF;
        int g = (c >> 8) & 0xFF;
        int b = c & 0xFF;
        int max = Math.max(r, Math.max(g, b));
        int min = Math.min(r, Math.min(g, b));
        int sat = max - min;

        if (max <= 42 && sat <= 14) {
            return 0xFF000000;
        }
        if (max <= 58 && sat <= 14) {
            return 0xFF0D0D0D;
        }
        return c;
    }

    private static void safeHook(Class<?> cls, String method, XC_MethodHook hook) {
        if (cls == null) return;
        try {
            XposedBridge.hookAllMethods(cls, method, hook);
        } catch (Throwable ignored) {}
    }

    private static void safeHookCtors(Class<?> cls, XC_MethodHook hook) {
        if (cls == null) return;
        try {
            XposedBridge.hookAllConstructors(cls, hook);
        } catch (Throwable ignored) {}
    }

    public static void init(String pkgName, ClassLoader cl) {
        try {
            XC_MethodHook afterColorHook = new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    if (!isDarkMode()) return;
                    Object res = param.getResult();
                    if (res instanceof Integer) {
                        int orig = ((Integer) res).intValue();
                        int mapped = mapDarkColor(orig);
                        if (mapped != orig) {
                            param.setResult(Integer.valueOf(mapped));
                        }
                    }
                }
            };

            XC_MethodHook firstArgColorHook = new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    if (!isDarkMode()) return;
                    if (param.args == null || param.args.length == 0) return;
                    Object a0 = param.args[0];
                    if (a0 instanceof Integer) {
                        int orig = ((Integer) a0).intValue();
                        int mapped = mapDarkColor(orig);
                        if (mapped != orig) {
                            param.args[0] = Integer.valueOf(mapped);
                        }
                    } else if (a0 instanceof Long && Build.VERSION.SDK_INT >= 29) {
                        int orig = Color.toArgb(((Long) a0).longValue());
                        int mapped = mapDarkColor(orig);
                        if (mapped != orig) {
                            param.args[0] = Long.valueOf(Color.pack(mapped));
                        }
                    } else if (a0 instanceof ColorStateList) {
                        ColorStateList csl = (ColorStateList) a0;
                        if (!csl.isStateful()) {
                            int orig = csl.getDefaultColor();
                            int mapped = mapDarkColor(orig);
                            if (mapped != orig) {
                                param.args[0] = ColorStateList.valueOf(mapped);
                            }
                        }
                    }
                }
            };

            safeHook(Resources.class, "getColor", afterColorHook);
            safeHook(TypedArray.class, "getColor", afterColorHook);
            safeHook(ColorDrawable.class, "setColor", firstArgColorHook);
            safeHookCtors(ColorDrawable.class, firstArgColorHook);
            safeHook(GradientDrawable.class, "setColor", firstArgColorHook);
            safeHook(View.class, "setBackgroundColor", firstArgColorHook);
            safeHook(Canvas.class, "drawColor", firstArgColorHook);
            safeHook(Paint.class, "setColor", firstArgColorHook);

            Class<?> phoneWinCls = XposedHelpers.findClassIfExists("com.android.internal.policy.PhoneWindow", cl);
            safeHook(phoneWinCls, "setStatusBarColor", firstArgColorHook);
            safeHook(phoneWinCls, "setNavigationBarColor", firstArgColorHook);

            XposedBridge.log("RealAmoledDark v1.0: AppAmoledHook applied to " + pkgName);
        } catch (Throwable t) {
            XposedBridge.log(t);
        }
    }
}
