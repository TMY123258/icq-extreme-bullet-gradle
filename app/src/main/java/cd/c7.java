package cd;

import android.support.annotation.RestrictTo;
import cd.rj;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes6.dex */
public class c7<K, V> extends rj<K, V> {
    public HashMap<K, rj.d<K, V>> e = new HashMap<>();

    @Override // cd.rj
    public rj.d<K, V> c(K k) {
        return this.e.get(k);
    }

    public boolean contains(K k) {
        return this.e.containsKey(k);
    }

    @Override // cd.rj
    public V g(@dd K k, @dd V v) {
        rj.d<K, V> c = c(k);
        if (c != null) {
            return c.b;
        }
        this.e.put(k, f(k, v));
        return null;
    }

    @Override // cd.rj
    public V h(@dd K k) {
        V v = (V) super.h(k);
        this.e.remove(k);
        return v;
    }

    public Map.Entry<K, V> i(K k) {
        if (contains(k)) {
            return this.e.get(k).d;
        }
        return null;
    }
}
