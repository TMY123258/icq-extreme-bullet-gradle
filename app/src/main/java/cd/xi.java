package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONObject;

@Dex2C
/* loaded from: classes6.dex */
public class xi {
    public static final int m = 0;
    public static final int n = 1;
    public static final int o = 2;
    public static final int p = 3;
    public String a;
    public String b;
    public String c;
    public int d;
    public String e;
    public String f;
    public int g;
    public String h;
    public int i;
    public String j;
    public String k;
    public int l;

    public static xi m(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        xi xiVar = new xi();
        xiVar.q(jSONObject.optString("message"));
        xiVar.y(jSONObject.optString("useText"));
        xiVar.t(jSONObject.optString("neutralText"));
        xiVar.r(jSONObject.optInt("neutralActionType"));
        xiVar.s(jSONObject.optString("neutralExt"));
        xiVar.p(jSONObject.optString("cancelText"));
        xiVar.n(jSONObject.optInt("cancelActionType"));
        xiVar.o(jSONObject.optString("cancelExt"));
        xiVar.u(jSONObject.optInt("probation"));
        xiVar.v(jSONObject.optString("probationExt"));
        xiVar.x(jSONObject.optString("themeColor"));
        xiVar.w(jSONObject.optInt("showType"));
        return xiVar;
    }

    public int a() {
        return this.g;
    }

    public String b() {
        return this.h;
    }

    public String c() {
        return this.f;
    }

    public String d() {
        return this.a;
    }

    public int e() {
        return this.d;
    }

    public String f() {
        return this.e;
    }

    public String g() {
        return this.c;
    }

    public int h() {
        return this.i;
    }

    public String i() {
        return this.j;
    }

    public int j() {
        return this.l;
    }

    public String k() {
        return this.k;
    }

    public String l() {
        return this.b;
    }

    public void n(int i) {
        this.g = i;
    }

    public void o(String str) {
        this.h = str;
    }

    public void p(String str) {
        this.f = str;
    }

    public void q(String str) {
        this.a = str;
    }

    public void r(int i) {
        this.d = i;
    }

    public void s(String str) {
        this.e = str;
    }

    public void t(String str) {
        this.c = str;
    }

    public void u(int i) {
        this.i = i;
    }

    public void v(String str) {
        this.j = str;
    }

    public void w(int i) {
        this.l = i;
    }

    public void x(String str) {
        this.k = str;
    }

    public void y(String str) {
        this.b = str;
    }
}
