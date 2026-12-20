package cd;

import com.cloudinject.core.utils.compat.BuildCompat;
import mirrorb.android.app.ActivityManagerNative;
import mirrorb.android.app.ActivityManagerOreo;
import mirrorb.android.util.Singleton;

@sj({v0.class})
/* loaded from: classes6.dex */
public class v8 extends a4 {
    public static final String e = "ActivityManagerStub";

    @Override // cd.a9
    public void a() {
    }

    @Override // cd.a9
    public boolean b() {
        return false;
    }

    @Override // cd.a4
    public Object h() {
        return Singleton.get.call(BuildCompat.m() ? ActivityManagerOreo.IActivityManagerSingleton.get() : BuildCompat.g() ? ActivityManagerNative.gDefault.get() : null, new Object[0]);
    }

    @Override // cd.a4
    public void j(Object obj, Object obj2) {
        Singleton.mInstance.set(BuildCompat.m() ? ActivityManagerOreo.IActivityManagerSingleton.get() : BuildCompat.g() ? ActivityManagerNative.gDefault.get() : null, obj2);
    }
}
