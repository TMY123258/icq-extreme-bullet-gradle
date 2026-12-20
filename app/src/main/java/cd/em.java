package cd;

import android.content.Context;

/* loaded from: classes6.dex */
public class em {
    public static em b;
    public boolean a = false;

    public static em b() {
        if (b == null) {
            b = new em();
        }
        return b;
    }

    public void a(Context context, zi ziVar) {
        if (a7.r(ziVar.a()) || this.a) {
            return;
        }
        this.a = true;
    }
}
