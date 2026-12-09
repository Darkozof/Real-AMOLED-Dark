package com.darkozof.realdark;

import java.util.HashMap;
import java.util.Map;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;

public class SystemAmoledHook {
    private static final Map<String, Integer> OVERRIDES = new HashMap<>();

    static {
        // Pure AMOLED Pitch Black & neutral grays for Android 12-17 Material You / Monet
        putBoth("system_neutral1_900", 0xFF000000);
        putBoth("system_neutral1_800", 0xFF000000);
        putBoth("system_neutral1_700", 0xFF121212);
        putBoth("system_neutral1_600", 0xFF282828);
        putBoth("system_neutral1_500", 0xFF6E6E6E);
        putBoth("system_neutral1_400", 0xFF909090);
        putBoth("system_neutral1_300", 0xFFB0B0B0);
        putBoth("system_neutral1_200", 0xFFD0D0D0);
        putBoth("system_neutral1_100", 0xFFEBEBEB);
        putBoth("system_neutral1_50",  0xFFF5F5F5);

        putBoth("system_neutral2_900", 0xFF000000);
        putBoth("system_neutral2_800", 0xFF060606);
        putBoth("system_neutral2_700", 0xFF141414);
        putBoth("system_neutral2_600", 0xFF2C2C2C);
        putBoth("system_neutral2_500", 0xFF707070);
        putBoth("system_neutral2_400", 0xFF929292);
        putBoth("system_neutral2_300", 0xFFB2B2B2);
        putBoth("system_neutral2_200", 0xFFD2D2D2);
        putBoth("system_neutral2_100", 0xFFECECEC);
        putBoth("system_neutral2_50",  0xFFF6F6F6);

        // Dynamic dark surfaces -> Pure AMOLED black (including M3 Expressive surfaceContainer)
        OVERRIDES.put("system_background_dark", 0xFF000000);
        OVERRIDES.put("system_surface_dark", 0xFF000000);
        OVERRIDES.put("system_surface_dim_dark", 0xFF000000);
        OVERRIDES.put("system_surface_container_lowest_dark", 0xFF000000);
        OVERRIDES.put("system_surface_container_low_dark", 0xFF000000);
        OVERRIDES.put("system_surface_container_dark", 0xFF000000);
        OVERRIDES.put("system_surface_container_high_dark", 0xFF0A0A0A);
        OVERRIDES.put("system_surface_container_highest_dark", 0xFF141414);
        OVERRIDES.put("system_surface_bright_dark", 0xFF1A1A1A);
        OVERRIDES.put("system_surface_variant_dark", 0xFF0E0E0E);
        OVERRIDES.put("system_surface_tint_dark", 0xFF000000);

        // Clean neutral text & outlines in dark mode (removes warm/brownish tint)
        OVERRIDES.put("system_on_background_dark", 0xFFEEEEEE);
        OVERRIDES.put("system_on_surface_dark", 0xFFEEEEEE);
        OVERRIDES.put("system_on_surface_variant_dark", 0xFFA8A8A8);
        OVERRIDES.put("system_outline_dark", 0xFF555555);
        OVERRIDES.put("system_outline_variant_dark", 0xFF262626);
        OVERRIDES.put("system_control_normal_dark", 0xFFB0B0B0);
        OVERRIDES.put("system_palette_key_color_neutral_dark", 0xFF767676);
        OVERRIDES.put("system_palette_key_color_neutral_variant_dark", 0xFF767676);
        OVERRIDES.put("system_shade_disabled_dark", 0xFF000000);
        OVERRIDES.put("system_shade_inactive_dark", 0xFF141414);
        OVERRIDES.put("system_surface_effect_1_dark", 0x8A000000);
    }

    private static void putBoth(String base, int color) {
        OVERRIDES.put(base, color);
        OVERRIDES.put(base + "_dark", color);
        OVERRIDES.put(base + "_light", color);
    }

    public static void init(ClassLoader cl) {
        try {
            XC_MethodHook hook = new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    if (param.args == null || param.args.length < 3) return;
                    if (!(param.args[0] instanceof String)) return;
                    if (!(param.args[2] instanceof Integer)) return;
                    String resName = (String) param.args[0];
                    int slash = resName.lastIndexOf('/');
                    String key = (slash >= 0) ? resName.substring(slash + 1) : resName;
                    Integer replacement = OVERRIDES.get(key);
                    if (replacement != null) {
                        param.args[2] = replacement;
                    }
                }
            };

            Class<?> foCls = XposedHelpers.findClassIfExists("android.content.om.FabricatedOverlay", cl);
            if (foCls != null) {
                XposedBridge.hookAllMethods(foCls, "setResourceValue", hook);
            }
            Class<?> foBuilderCls = XposedHelpers.findClassIfExists("android.content.om.FabricatedOverlay$Builder", cl);
            if (foBuilderCls != null) {
                XposedBridge.hookAllMethods(foBuilderCls, "setResourceValue", hook);
            }
        } catch (Throwable t) {
            XposedBridge.log(t);
        }
    }
}
