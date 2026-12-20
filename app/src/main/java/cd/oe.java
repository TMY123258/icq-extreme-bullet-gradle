package cd;

import android.os.Parcelable;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import mirrorb.RefConstructor;
import mirrorb.android.content.pm.ParceledListSlice;
import mirrorb.android.content.pm.ParceledListSliceJBMR2;

/* loaded from: classes6.dex */
public class oe {
    public static Object a(List list) {
        RefConstructor<Parcelable> refConstructor = ParceledListSliceJBMR2.ctor;
        if (refConstructor != null) {
            return refConstructor.newInstance(list);
        }
        Parcelable newInstance = ParceledListSlice.ctor.newInstance();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ParceledListSlice.append.call(newInstance, it.next());
        }
        ParceledListSlice.setLastSlice.call(newInstance, Boolean.TRUE);
        return newInstance;
    }

    public static boolean b(Object obj) {
        return obj != null && obj.getClass() == ParceledListSlice.TYPE;
    }

    public static boolean c(Method method) {
        return method != null && method.getReturnType() == ParceledListSlice.TYPE;
    }
}
