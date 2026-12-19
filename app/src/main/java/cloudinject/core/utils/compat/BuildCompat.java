package com.cloudinject.core.utils.compat;

import android.os.Build;
import cd.zm;

/* loaded from: classes6.dex */
public class BuildCompat {
    public static ROMType a;

    public enum ROMType {
        EMUI,
        MIUI,
        FLYME,
        COLOR_OS,
        LETV,
        VIVO,
        _360,
        SAMSUNG,
        OTHER
    }

    public static int a() {
        int i;
        if (Build.VERSION.SDK_INT < 23) {
            return 0;
        }
        try {
            i = Build.VERSION.PREVIEW_SDK_INT;
            return i;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static ROMType b() {
        if (a == null) {
            if (e()) {
                a = ROMType.EMUI;
            } else if (j()) {
                a = ROMType.MIUI;
            } else if (f()) {
                a = ROMType.FLYME;
            } else if (d()) {
                a = ROMType.COLOR_OS;
            } else if (c()) {
                a = ROMType._360;
            } else if (h()) {
                a = ROMType.LETV;
            } else if (s()) {
                a = ROMType.VIVO;
            } else if (r()) {
                a = ROMType.SAMSUNG;
            } else {
                a = ROMType.OTHER;
            }
        }
        return a;
    }

    public static boolean c() {
        String a2 = zm.a("ro.build.uiversion");
        return a2 != null && a2.toUpperCase().contains("360UI");
    }

    public static boolean d() {
        return zm.d("ro.build.version.opporom") || zm.d("ro.rom.different.version");
    }

    public static boolean e() {
        if (Build.DISPLAY.toUpperCase().startsWith("EMUI")) {
            return true;
        }
        String a2 = zm.a("ro.build.version.emui");
        return a2 != null && a2.contains("EmotionUI");
    }

    public static boolean f() {
        return Build.DISPLAY.toLowerCase().contains("flyme");
    }

    public static boolean g() {
        return true;
    }

    public static boolean h() {
        return Build.MANUFACTURER.equalsIgnoreCase("Letv");
    }

    public static boolean i() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public static boolean j() {
        return zm.c("ro.miui.ui.version.code", 0) > 0;
    }

    public static boolean k() {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            return true;
        }
        if (i2 >= 23) {
            i = Build.VERSION.PREVIEW_SDK_INT;
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean l() {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25) {
            return true;
        }
        if (i2 >= 24) {
            i = Build.VERSION.PREVIEW_SDK_INT;
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean m() {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            return true;
        }
        if (i2 >= 25) {
            i = Build.VERSION.PREVIEW_SDK_INT;
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean n() {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return true;
        }
        if (i2 >= 27) {
            i = Build.VERSION.PREVIEW_SDK_INT;
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean o() {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            return true;
        }
        if (i2 >= 28) {
            i = Build.VERSION.PREVIEW_SDK_INT;
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean p() {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            return true;
        }
        if (i2 >= 29) {
            i = Build.VERSION.PREVIEW_SDK_INT;
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean q() {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            return true;
        }
        if (i2 >= 30) {
            i = Build.VERSION.PREVIEW_SDK_INT;
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean r() {
        return "samsung".equalsIgnoreCase(Build.BRAND) || "samsung".equalsIgnoreCase(Build.MANUFACTURER);
    }

    public static boolean s() {
        return zm.d("ro.vivo.os.build.display.id");
    }
}
