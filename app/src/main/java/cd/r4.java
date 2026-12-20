package cd;

import com.cloudinject.feature.ann.Dex2C;
import com.cloudinject.feature.model.RemoteShareInfo;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

@Dex2C
/* loaded from: classes6.dex */
public class r4 {
    public ui a;
    public zi b;
    public aj c;
    public yi d;
    public xi e;
    public mi f;
    public vi g;
    public wi h;
    public RemoteShareInfo i;

    public static r4 j(String str) {
        r4 r4Var = new r4();
        try {
            JSONObject optJSONObject = ((JSONObject) new JSONTokener(str).nextValue()).optJSONObject("result");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("notice");
            JSONObject optJSONObject3 = optJSONObject.optJSONObject("stat");
            JSONObject optJSONObject4 = optJSONObject.optJSONObject("version");
            JSONObject optJSONObject5 = optJSONObject.optJSONObject("splash");
            JSONObject optJSONObject6 = optJSONObject.optJSONObject("register");
            JSONObject optJSONObject7 = optJSONObject.optJSONObject("bind");
            JSONObject optJSONObject8 = optJSONObject.optJSONObject("onlineDialog");
            JSONObject optJSONObject9 = optJSONObject.optJSONObject("enterPassword");
            JSONObject optJSONObject10 = optJSONObject.optJSONObject("share");
            r4Var.l(ui.p(optJSONObject2));
            r4Var.r(zi.b(optJSONObject3));
            r4Var.s(aj.l(optJSONObject4));
            r4Var.q(yi.e(optJSONObject5));
            r4Var.o(xi.m(optJSONObject6));
            r4Var.k(mi.c(optJSONObject7));
            r4Var.n(wi.i(optJSONObject9));
            r4Var.m(vi.b(optJSONObject8));
            r4Var.p(RemoteShareInfo.parse(optJSONObject10));
            s4.l(str);
            return r4Var;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public mi a() {
        return this.f;
    }

    public ui b() {
        return this.a;
    }

    public vi c() {
        return this.g;
    }

    public wi d() {
        return this.h;
    }

    public xi e() {
        return this.e;
    }

    public RemoteShareInfo f() {
        return this.i;
    }

    public yi g() {
        return this.d;
    }

    public zi h() {
        return this.b;
    }

    public aj i() {
        return this.c;
    }

    public void k(mi miVar) {
        this.f = miVar;
    }

    public void l(ui uiVar) {
        this.a = uiVar;
    }

    public void m(vi viVar) {
        this.g = viVar;
    }

    public void n(wi wiVar) {
        this.h = wiVar;
    }

    public void o(xi xiVar) {
        this.e = xiVar;
    }

    public void p(RemoteShareInfo remoteShareInfo) {
        this.i = remoteShareInfo;
    }

    public void q(yi yiVar) {
        this.d = yiVar;
    }

    public void r(zi ziVar) {
        this.b = ziVar;
    }

    public void s(aj ajVar) {
        this.c = ajVar;
    }
}
