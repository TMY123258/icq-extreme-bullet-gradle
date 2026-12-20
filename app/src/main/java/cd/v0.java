package cd;

import android.content.Intent;
import com.cloudinject.core.utils.compat.BuildCompat;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public class v0 {
    public static final String a = "CommonStub";

    @vg(name = "activityDestroyed")
    public static class a extends wc {
        @Override // cd.wc
        public Object d(Object obj, Method method, Object[] objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }
    }

    @vg(name = "activityResumed")
    public static class b extends wc {
        @Override // cd.wc
        public Object d(Object obj, Method method, Object[] objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }
    }

    @vg(name = "finishActivity")
    public static class c extends wc {
        @Override // cd.wc
        public Object d(Object obj, Method method, Object[] objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }
    }

    @vg(name = "startActivity")
    public static class d extends wc {
        @Override // cd.wc
        public Object d(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2 = objArr[e()];
            if (obj2 instanceof Intent) {
                if (mf.a().c().size() <= 0) {
                    return 0;
                }
            }
            return method.invoke(obj, objArr);
        }

        public final int e() {
            return BuildCompat.p() ? 3 : 2;
        }
    }
}
