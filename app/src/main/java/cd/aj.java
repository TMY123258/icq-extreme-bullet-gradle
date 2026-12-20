package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONObject;

@Dex2C
/* loaded from: classes6.dex */
public class aj {
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 4;
    public int a;
    public int b;
    public String c;
    public String d;
    public String e;
    public String f;
    public int g;
    public String h;
    public String i;
    public int j;
    public String k;

    public static aj l(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        aj ajVar = new aj();
        ajVar.m(jSONObject.optInt("actionType"));
        ajVar.r(jSONObject.optInt("forceType"));
        ajVar.q(jSONObject.optString("ext"));
        ajVar.w(jSONObject.optString("title"));
        ajVar.s(jSONObject.optString("message"));
        ajVar.v(jSONObject.optString("neutralText"));
        ajVar.t(jSONObject.optInt("neutralActionType"));
        ajVar.u(jSONObject.optString("neutralExt"));
        ajVar.p(jSONObject.optString("cancelText"));
        ajVar.n(jSONObject.optInt("cancelActionType"));
        ajVar.o(jSONObject.optString("cancelExt"));
        return ajVar;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.j;
    }

    public String c() {
        return this.k;
    }

    public String d() {
        return this.i;
    }

    public String e() {
        return this.c;
    }

    public int f() {
        return this.b;
    }

    public String g() {
        return this.e;
    }

    public int h() {
        return this.g;
    }

    public String i() {
        return this.h;
    }

    public String j() {
        return this.f;
    }

    public String k() {
        return this.d;
    }

    public void m(int i) {
        this.a = i;
    }

    public void n(int i) {
        this.j = i;
    }

    public void o(String str) {
        this.k = str;
    }

    public void p(String str) {
        this.i = str;
    }

    public void q(String str) {
        this.c = str;
    }

    public void r(int i) {
        this.b = i;
    }

    public void s(String str) {
        this.e = str;
    }

    public void t(int i) {
        this.g = i;
    }

    public void u(String str) {
        this.h = str;
    }

    public void v(String str) {
        this.f = str;
    }

    public void w(String str) {
        this.d = str;
    }
}
