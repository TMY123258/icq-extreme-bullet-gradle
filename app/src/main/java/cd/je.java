package cd;

import android.app.Application;

/* loaded from: classes6.dex */
public class je extends Application {
    public static Application a;

    public static Application a() {
        return a;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        a = this;
    }
}
