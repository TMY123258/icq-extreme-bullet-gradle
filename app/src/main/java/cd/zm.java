package cd;

import android.text.TextUtils;

/* loaded from: classes6.dex */
public class zm {
    public static String a(String str) {
        try {
            return (String) gi.o("android.os.SystemProperties").l("get", String.class).b(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String b(String str, String str2) {
        try {
            return (String) gi.o("android.os.SystemProperties").l("get", String.class, String.class).b(str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    public static int c(String str, int i) {
        try {
            return ((Integer) gi.o("android.os.SystemProperties").l("getInt", String.class, Integer.TYPE).b(str, Integer.valueOf(i))).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }

    public static boolean d(String str) {
        return !TextUtils.isEmpty(a(str));
    }
}
