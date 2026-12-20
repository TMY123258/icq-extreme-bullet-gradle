package cd;

import android.content.SharedPreferences;
import com.cloudinject.feature.net.probe.NetworkProbeConfig;
import com.sadfxg.fasg.App;

/* loaded from: classes6.dex */
public class s4 {
    public static final String a = "a";
    public static final String b = "b";
    public static final String c = "c";
    public static final String d = "f";
    public static final String e = "g";
    public static final String f = "h";
    public static final String g = "i";
    public static final String h = "j";
    public static final SharedPreferences i = App.getContext().getSharedPreferences("CBGr2", 0);

    public static void a() {
        i.edit().putInt(h, j() + 1).apply();
    }

    public static String b() {
        return r5.e(i.getString("h", ""));
    }

    public static String c() {
        return com.cloudinject.feature.net.probe.a.f().g(NetworkProbeConfig.Scope.API);
    }

    public static String d() {
        return i.getString("a", "");
    }

    public static String e() {
        return com.cloudinject.feature.net.probe.a.f().g(NetworkProbeConfig.Scope.JAR);
    }

    public static String f() {
        return i.getString(c, "0");
    }

    public static String g() {
        return i.getString(d, "");
    }

    public static String h() {
        return i.getString("i", "");
    }

    public static String i() {
        return i.getString(b, "");
    }

    public static int j() {
        return i.getInt(h, 0);
    }

    public static String k() {
        return i.getString(e, "");
    }

    public static void l(String str) {
        i.edit().putString("h", r5.f(str)).apply();
    }

    public static void m(String str) {
        com.cloudinject.feature.net.probe.a.f().n(NetworkProbeConfig.Scope.API, str);
        uo.a();
    }

    public static String n(String str) {
        i.edit().putString("a", str).apply();
        return str;
    }

    public static void o(String str) {
        com.cloudinject.feature.net.probe.a.f().n(NetworkProbeConfig.Scope.JAR, str);
        uo.a();
    }

    public static void p(String str) {
        i.edit().putString(c, str).apply();
    }

    public static void q(String str) {
        i.edit().putString(d, str).apply();
        uo.a();
    }

    public static void r(String str) {
        i.edit().putString("i", str).apply();
    }

    public static void s(String str) {
        i.edit().putString(b, str).apply();
    }

    public static void t(String str) {
        i.edit().putString(e, str).apply();
    }
}
