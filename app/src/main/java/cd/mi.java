package cd;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.cloudinject.feature.ann.Dex2C;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

@Dex2C
/* loaded from: classes6.dex */
public class mi {
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 4;
    public List<a> a = new ArrayList();

    public static class a {
        public String a;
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

        public void A(String str) {
            this.e = str;
        }

        public void B(int i) {
            this.b = i;
        }

        public int a() {
            return this.c;
        }

        public int b() {
            return this.m;
        }

        public String c() {
            return this.n;
        }

        public String d() {
            return this.l;
        }

        public String e() {
            return this.d;
        }

        public int f() {
            return this.j;
        }

        public String g() {
            return this.k;
        }

        public String h() {
            return this.i;
        }

        public String i() {
            return this.a;
        }

        public String j() {
            return this.h;
        }

        public String k() {
            return this.f;
        }

        public int l() {
            return this.g;
        }

        public String m() {
            return this.e;
        }

        public int n() {
            return this.b;
        }

        public void o(int i) {
            this.c = i;
        }

        public void p(int i) {
            this.m = i;
        }

        public void q(String str) {
            this.n = str;
        }

        public void r(String str) {
            this.l = str;
        }

        public void s(String str) {
            this.d = str;
        }

        public void t(int i) {
            this.j = i;
        }

        public void u(String str) {
            this.k = str;
        }

        public void v(String str) {
            this.i = str;
        }

        public void w(String str) {
            this.a = str;
        }

        public void x(String str) {
            this.h = str;
        }

        public void y(String str) {
            this.f = str;
        }

        public void z(int i) {
            this.g = i;
        }
    }

    public static String b(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str);
    }

    public static mi c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        mi miVar = new mi();
        JSONArray optJSONArray = jSONObject.optJSONArray("data");
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                a aVar = new a();
                aVar.w(b(optJSONObject, "packageName"));
                aVar.B(optJSONObject.optInt(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY));
                aVar.o(optJSONObject.optInt("actionType"));
                aVar.s(b(optJSONObject, "message"));
                aVar.A(b(optJSONObject, "title"));
                aVar.y(b(optJSONObject, "positiveText"));
                aVar.z(optJSONObject.optInt("positiveType"));
                aVar.x(b(optJSONObject, "positiveExt"));
                aVar.r(b(optJSONObject, "cancelText"));
                aVar.p(optJSONObject.optInt("cancelActionType"));
                aVar.q(b(optJSONObject, "cancelExt"));
                aVar.v(b(optJSONObject, "neutralText"));
                aVar.t(optJSONObject.optInt("neutralActionType"));
                aVar.u(b(optJSONObject, "neutralExt"));
                miVar.a().add(aVar);
            }
        }
        return miVar;
    }

    public List<a> a() {
        return this.a;
    }

    public void d(List<a> list) {
        this.a = list;
    }
}
