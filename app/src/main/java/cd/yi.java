package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONObject;

@Dex2C
/* loaded from: classes6.dex */
public class yi {
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 4;
    public String a;
    public int b;
    public int c;
    public String d;

    public static yi e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        yi yiVar = new yi();
        yiVar.i(jSONObject.optString("url"));
        yiVar.h(jSONObject.optInt("second"));
        yiVar.g(jSONObject.optInt("actionType"));
        yiVar.f(jSONObject.optString("actionExt"));
        return yiVar;
    }

    public String a() {
        return this.d;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public void f(String str) {
        this.d = str;
    }

    public void g(int i) {
        this.c = i;
    }

    public void h(int i) {
        this.b = i;
    }

    public void i(String str) {
        this.a = str;
    }
}
