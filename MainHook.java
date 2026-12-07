package com.hyperunlocked.xposed;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public class MainHook implements IXposedHookLoadPackage {
    private static final String TAG = "HyperUnlockedX: ";

    @Override
    public void handleLoadPackage(LoadPackageParam lpparam) {
        if (lpparam.packageName.equals(BuildConfig.APPLICATION_ID)) return;
        hookSystemProperties(lpparam);
        hookFeatureParser(lpparam);
    }

    private static boolean toBool(String v) {
        return "true".equals(v) || "1".equals(v);
    }

    private void hookSystemProperties(LoadPackageParam p) {
        try {
            Class<?> sp = XposedHelpers.findClass("android.os.SystemProperties", p.classLoader);

            XC_MethodHook str = new XC_MethodHook() {
                @Override protected void beforeHookedMethod(MethodHookParam m) {
                    String v = Config.PROPS.get((String) m.args[0]);
                    if (v != null) m.setResult(v);
                }
            };
            XposedBridge.hookAllMethods(sp, "get", str);

            XposedBridge.hookAllMethods(sp, "getBoolean", new XC_MethodHook() {
                @Override protected void beforeHookedMethod(MethodHookParam m) {
                    String v = Config.PROPS.get((String) m.args[0]);
                    if (v != null) m.setResult(toBool(v));
                }
            });
            XposedBridge.hookAllMethods(sp, "getInt", new XC_MethodHook() {
                @Override protected void beforeHookedMethod(MethodHookParam m) {
                    String v = Config.PROPS.get((String) m.args[0]);
                    if (v == null) return;
                    try { m.setResult(Integer.parseInt(v)); } catch (NumberFormatException ignored) {}
                }
            });
            XposedBridge.hookAllMethods(sp, "getLong", new XC_MethodHook() {
                @Override protected void beforeHookedMethod(MethodHookParam m) {
                    String v = Config.PROPS.get((String) m.args[0]);
                    if (v == null) return;
                    try { m.setResult(Long.parseLong(v)); } catch (NumberFormatException ignored) {}
                }
            });
        } catch (Throwable t) {
            XposedBridge.log(TAG + "SystemProperties gagal di " + p.packageName + ": " + t);
        }
    }

    /** miui.util.FeatureParser membaca product_features (yang diubah xml.sh di modul Magisk). */
    private void hookFeatureParser(LoadPackageParam p) {
        Class<?> fp;
        try {
            fp = XposedHelpers.findClassIfExists("miui.util.FeatureParser", p.classLoader);
        } catch (Throwable t) {
            return;
        }
        if (fp == null) return;
        try {
            XposedBridge.hookAllMethods(fp, "getBoolean", new XC_MethodHook() {
                @Override protected void beforeHookedMethod(MethodHookParam m) {
                    if (!(m.args[0] instanceof String)) return;
                    String k = (String) m.args[0];
                    if (Config.FEATURE_TRUE.contains(k)) m.setResult(true);
                    else if (Config.FEATURE_FALSE.contains(k)) m.setResult(false);
                }
            });
            XposedBridge.hookAllMethods(fp, "getInteger", new XC_MethodHook() {
                @Override protected void beforeHookedMethod(MethodHookParam m) {
                    if (!(m.args[0] instanceof String)) return;
                    Integer v = Config.FEATURE_INT.get((String) m.args[0]);
                    if (v != null) m.setResult(v);
                }
            });
        } catch (Throwable t) {
            XposedBridge.log(TAG + "FeatureParser gagal di " + p.packageName + ": " + t);
        }
    }
}
