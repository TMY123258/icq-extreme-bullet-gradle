package cd;

import androidx.core.app.NotificationCompat;
import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

@Dex2C
/* loaded from: classes6.dex */
public class d3 {
    public static final short d = 1;
    public static final short e = 0;
    public f3 a;
    public int b;
    public long c;

    public static d3 d(String str) {
        d3 d3Var = new d3();
        try {
            JSONObject jSONObject = (JSONObject) new JSONTokener(str).nextValue();
            d3Var.f(jSONObject.optInt(NotificationCompat.CATEGORY_STATUS));
            d3Var.g(jSONObject.optLong("ts"));
            d3Var.e(f3.i(jSONObject.getJSONObject("result").toString()));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return d3Var;
    }

    public f3 a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public long c() {
        return this.c;
    }

    public void e(f3 f3Var) {
        this.a = f3Var;
    }

    public void f(int i) {
        this.b = i;
    }

    public void g(long j) {
        this.c = j;
    }

    public boolean h() {
        return this.b == 1;
    }
}
