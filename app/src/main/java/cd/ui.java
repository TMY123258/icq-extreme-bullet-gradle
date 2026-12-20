package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONObject;

@Dex2C
/* loaded from: classes6.dex */
public class ui {
    public static final int p = 1;
    public static final int q = 2;
    public static final int r = 3;
    public static final int s = 4;
    public static final int t = 5;
    public static final int u = 6;
    public static final int v = 1;
    public static final int w = 2;
    public static final int x = 3;
    public static final int y = 4;
    public int a;
    public int b;
    public int c;
    public String d;
    public String e;
    public String f;
    public int g;
    public String h;
    public String i;
    public int j;
    public String k;
    public String l;
    public int m;
    public String n;
    public String o;

    public static ui p(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ui uiVar = new ui();
        uiVar.C(jSONObject.optInt("showType"));
        uiVar.w(jSONObject.optInt("forceType"));
        uiVar.r(jSONObject.optInt("autoTips"));
        uiVar.E(jSONObject.optString("title"));
        uiVar.x(jSONObject.optString("message"));
        uiVar.A(jSONObject.optString("neutralText"));
        uiVar.y(jSONObject.optInt("neutralActionType"));
        uiVar.z(jSONObject.optString("neutralExt"));
        uiVar.u(jSONObject.optString("cancelText"));
        uiVar.s(jSONObject.optInt("cancelActionType"));
        uiVar.t(jSONObject.optString("cancelExt"));
        uiVar.B(jSONObject.optString("positiveText"));
        uiVar.q(jSONObject.optInt("actionType"));
        uiVar.v(jSONObject.optString("ext"));
        uiVar.D(jSONObject.optString("themeColor"));
        return uiVar;
    }

    public void A(String str) {
        this.f = str;
    }

    public void B(String str) {
        this.l = str;
    }

    public void C(int i) {
        this.a = i;
    }

    public void D(String str) {
        this.o = str;
    }

    public void E(String str) {
        this.d = str;
    }

    public int a() {
        return this.m;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.j;
    }

    public String d() {
        return this.k;
    }

    public String e() {
        return this.i;
    }

    public String f() {
        return this.n;
    }

    public int g() {
        return this.b;
    }

    public String h() {
        return this.e;
    }

    public int i() {
        return this.g;
    }

    public String j() {
        return this.h;
    }

    public String k() {
        return this.f;
    }

    public String l() {
        return this.l;
    }

    public int m() {
        return this.a;
    }

    public String n() {
        return this.o;
    }

    public String o() {
        return this.d;
    }

    public void q(int i) {
        this.m = i;
    }

    public void r(int i) {
        this.c = i;
    }

    public void s(int i) {
        this.j = i;
    }

    public void t(String str) {
        this.k = str;
    }

    public void u(String str) {
        this.i = str;
    }

    public void v(String str) {
        this.n = str;
    }

    public void w(int i) {
        this.b = i;
    }

    public void x(String str) {
        this.e = str;
    }

    public void y(int i) {
        this.g = i;
    }

    public void z(String str) {
        this.h = str;
    }
}
