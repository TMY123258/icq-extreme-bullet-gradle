package cd;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class zi {
    public String a;

    public static zi b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        zi ziVar = new zi();
        ziVar.c(jSONObject.optString("appkey"));
        return ziVar;
    }

    public String a() {
        return this.a;
    }

    public void c(String str) {
        this.a = str;
    }
}
