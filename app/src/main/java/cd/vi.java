package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONObject;

@Dex2C
/* loaded from: classes6.dex */
public class vi {
    public String a;

    public static vi b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        vi viVar = new vi();
        viVar.c(jSONObject.optString("content"));
        return viVar;
    }

    public String a() {
        return this.a;
    }

    public void c(String str) {
        this.a = str;
    }
}
