package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONObject;

@Dex2C
/* loaded from: classes6.dex */
public class wi {
    public static final int i = 1;
    public static final int j = 2;
    public static final int k = 3;
    public static final int l = 4;
    public String a;
    public String b;
    public String c;
    public String d;
    public Integer e;
    public String f;
    public String g;
    public int h;

    public static wi i(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        wi wiVar = new wi();
        wiVar.k(jSONObject.optString("message"));
        wiVar.n(jSONObject.optString("neutralText"));
        wiVar.l(Integer.valueOf(jSONObject.optInt("neutralActionType")));
        wiVar.m(jSONObject.optString("neutralExt"));
        wiVar.j(jSONObject.optString("buttonText"));
        wiVar.q(jSONObject.optString("themeColor"));
        wiVar.p(jSONObject.optInt("showType"));
        return wiVar;
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public Integer c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }

    public String e() {
        return this.d;
    }

    public String f() {
        return this.a;
    }

    public int g() {
        return this.h;
    }

    public String h() {
        return this.g;
    }

    public void j(String str) {
        this.c = str;
    }

    public void k(String str) {
        this.b = str;
    }

    public void l(Integer num) {
        this.e = num;
    }

    public void m(String str) {
        this.f = str;
    }

    public void n(String str) {
        this.d = str;
    }

    public void o(String str) {
        this.a = str;
    }

    public void p(int i2) {
        this.h = i2;
    }

    public void q(String str) {
        this.g = str;
    }
}
