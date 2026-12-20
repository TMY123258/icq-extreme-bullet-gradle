package cd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.cloudinject.feature.ann.Dex2C;
import java.util.Locale;
import java.util.UUID;

@Dex2C
/* loaded from: classes6.dex */
public class zo {
    public static String a() {
        return Build.BRAND;
    }

    @SuppressLint({"MissingPermission"})
    public static String b(Context context) {
        String str;
        String d;
        try {
            d = s4.d();
        } catch (Throwable unused) {
            str = "";
        }
        if (a7.c0(d)) {
            return d;
        }
        str = Settings.System.getString(context.getContentResolver(), "android_id");
        return (a7.r(str) || str.startsWith("00000")) ? a7.r(s4.d()) ? s4.n(UUID.randomUUID().toString()) : s4.d() : str;
    }

    public static String c() {
        return Locale.getDefault().getLanguage();
    }

    public static Locale[] d() {
        return Locale.getAvailableLocales();
    }

    public static String e() {
        return Build.MODEL;
    }

    public static String f() {
        return Build.VERSION.RELEASE;
    }
}
