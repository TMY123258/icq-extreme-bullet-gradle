package cd;

import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class wq {
    public final HashMap<String, uq> a = new HashMap<>();

    public final void a() {
        Iterator<uq> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().onCleared();
        }
        this.a.clear();
    }

    public final uq b(String str) {
        return this.a.get(str);
    }

    public final void c(String str, uq uqVar) {
        uq put = this.a.put(str, uqVar);
        if (put != null) {
            put.onCleared();
        }
    }
}
