package cd;

import androidx.core.app.NotificationCompat;
import com.cloudinject.feature.ann.Dex2C;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

@Dex2C
/* loaded from: classes6.dex */
public class f3<T> {
    public static final int e = 1;
    public int a;
    public String b;
    public T c;
    public List<T> d;

    public static f3 i(String str) {
        f3 f3Var = new f3();
        try {
            JSONObject jSONObject = (JSONObject) new JSONTokener(str).nextValue();
            f3Var.e(jSONObject.optInt("code"));
            f3Var.g(jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return f3Var;
    }

    public int a() {
        return this.a;
    }

    public List<T> b() {
        return this.d;
    }

    public String c() {
        return this.b;
    }

    public T d() {
        return this.c;
    }

    public void e(int i) {
        this.a = i;
    }

    public void f(List<T> list) {
        this.d = list;
    }

    public void g(String str) {
        this.b = str;
    }

    public void h(T t) {
        this.c = t;
    }
}
