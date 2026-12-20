package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

@Dex2C
/* loaded from: classes6.dex */
public class x9 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    public static int g(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return 0;
        }
        return jSONObject.optInt(str);
    }

    public static x9 h(String str) {
        x9 x9Var = new x9();
        if (a7.r(str)) {
            return x9Var;
        }
        try {
            JSONObject jSONObject = (JSONObject) new JSONTokener(str).nextValue();
            x9Var.l(jSONObject.optInt("disableXposed"));
            x9Var.j(jSONObject.optInt("disableVPN"));
            x9Var.i(jSONObject.optInt("disableNotNetwork"));
            x9Var.m(jSONObject.optInt("offline"));
            x9Var.k(jSONObject.optInt("disableVirtual"));
            x9Var.n(jSONObject.optInt("useFullscreenActivity"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return x9Var;
    }

    public int a() {
        return this.c;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.b;
    }

    public int e() {
        return this.d;
    }

    public int f() {
        return this.f;
    }

    public void i(int i) {
        this.c = i;
    }

    public void j(int i) {
        this.a = i;
    }

    public void k(int i) {
        this.e = i;
    }

    public void l(int i) {
        this.b = i;
    }

    public void m(int i) {
        this.d = i;
    }

    public void n(int i) {
        this.f = i;
    }
}
