package cd;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes6.dex */
public class hb {
    public static final String b = ":LTS:";
    public static volatile hb c;
    public SharedPreferences a;

    public static hb a() {
        if (c == null) {
            synchronized (hb.class) {
                c = new hb();
            }
        }
        return c;
    }

    public String b(String str) {
        try {
            String string = this.a.getString(str, null);
            if (a7.r(string)) {
                return null;
            }
            String[] split = string.split("[:LTS:]");
            if (split.length < 2) {
                return null;
            }
            String str2 = split[0];
            long parseLong = Long.parseLong(split[1]);
            if (parseLong == 0) {
                return str2;
            }
            if (parseLong > System.currentTimeMillis()) {
                return str2;
            }
            e(str);
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String c(String str, String str2) {
        try {
            String string = this.a.getString(str, null);
            if (a7.r(string)) {
                return str2;
            }
            String[] split = string.split(b);
            if (split.length < 2) {
                return str2;
            }
            String str3 = split[0];
            long parseLong = Long.parseLong(split[1]);
            if (parseLong == 0) {
                return str3;
            }
            tb.a("到期时间：" + parseLong + ",当前时间：" + System.currentTimeMillis());
            if (parseLong > System.currentTimeMillis()) {
                return str3;
            }
            e(str);
            return str2;
        } catch (Throwable th) {
            th.printStackTrace();
            return str2;
        }
    }

    public void d(Context context) {
        this.a = context.getSharedPreferences("eysFvaLOxnPc9vLZ", 0);
    }

    public void e(String str) {
        this.a.edit().remove(str).apply();
    }

    public void f(String str, String str2, int i) {
        if (i == 0) {
            this.a.edit().putString(str, str2 + b + i).apply();
            return;
        }
        this.a.edit().putString(str, str2 + b + (System.currentTimeMillis() + (i * 1000))).apply();
    }
}
