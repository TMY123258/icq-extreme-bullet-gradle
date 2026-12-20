package cd;

import android.support.annotation.RestrictTo;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes6.dex */
public class rj<K, V> implements Iterable<Map.Entry<K, V>> {
    public d<K, V> a;
    public d<K, V> b;
    public WeakHashMap<g<K, V>, Boolean> c = new WeakHashMap<>();
    public int d = 0;

    public static class b<K, V> extends f<K, V> {
        public b(d<K, V> dVar, d<K, V> dVar2) {
            super(dVar, dVar2);
        }

        @Override // cd.rj.f
        public d<K, V> b(d<K, V> dVar) {
            return dVar.d;
        }

        @Override // cd.rj.f
        public d<K, V> c(d<K, V> dVar) {
            return dVar.c;
        }
    }

    public static class c<K, V> extends f<K, V> {
        public c(d<K, V> dVar, d<K, V> dVar2) {
            super(dVar, dVar2);
        }

        @Override // cd.rj.f
        public d<K, V> b(d<K, V> dVar) {
            return dVar.c;
        }

        @Override // cd.rj.f
        public d<K, V> c(d<K, V> dVar) {
            return dVar.d;
        }
    }

    public static class d<K, V> implements Map.Entry<K, V> {

        @dd
        public final K a;

        @dd
        public final V b;
        public d<K, V> c;
        public d<K, V> d;

        public d(@dd K k, @dd V v) {
            this.a = k;
            this.b = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.a.equals(dVar.a) && this.b.equals(dVar.b);
        }

        @Override // java.util.Map.Entry
        @dd
        public K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        @dd
        public V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.a + "=" + this.b;
        }
    }

    public class e implements Iterator<Map.Entry<K, V>>, g<K, V> {
        public d<K, V> a;
        public boolean b;

        public e() {
            this.b = true;
        }

        @Override // cd.rj.g
        public void a(@dd d<K, V> dVar) {
            d<K, V> dVar2 = this.a;
            if (dVar == dVar2) {
                d<K, V> dVar3 = dVar2.d;
                this.a = dVar3;
                this.b = dVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.b) {
                this.b = false;
                this.a = rj.this.a;
            } else {
                d<K, V> dVar = this.a;
                this.a = dVar != null ? dVar.c : null;
            }
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b) {
                return rj.this.a != null;
            }
            d<K, V> dVar = this.a;
            return (dVar == null || dVar.c == null) ? false : true;
        }
    }

    public static abstract class f<K, V> implements Iterator<Map.Entry<K, V>>, g<K, V> {
        public d<K, V> a;
        public d<K, V> b;

        public f(d<K, V> dVar, d<K, V> dVar2) {
            this.a = dVar2;
            this.b = dVar;
        }

        @Override // cd.rj.g
        public void a(@dd d<K, V> dVar) {
            if (this.a == dVar && dVar == this.b) {
                this.b = null;
                this.a = null;
            }
            d<K, V> dVar2 = this.a;
            if (dVar2 == dVar) {
                this.a = b(dVar2);
            }
            if (this.b == dVar) {
                this.b = e();
            }
        }

        public abstract d<K, V> b(d<K, V> dVar);

        public abstract d<K, V> c(d<K, V> dVar);

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            d<K, V> dVar = this.b;
            this.b = e();
            return dVar;
        }

        public final d<K, V> e() {
            d<K, V> dVar = this.b;
            d<K, V> dVar2 = this.a;
            if (dVar == dVar2 || dVar2 == null) {
                return null;
            }
            return c(dVar);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b != null;
        }
    }

    public interface g<K, V> {
        void a(@dd d<K, V> dVar);
    }

    public Map.Entry<K, V> b() {
        return this.a;
    }

    public d<K, V> c(K k) {
        d<K, V> dVar = this.a;
        while (dVar != null && !dVar.a.equals(k)) {
            dVar = dVar.c;
        }
        return dVar;
    }

    public rj<K, V>.e d() {
        rj<K, V>.e eVar = new e();
        this.c.put(eVar, Boolean.FALSE);
        return eVar;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        c cVar = new c(this.b, this.a);
        this.c.put(cVar, Boolean.FALSE);
        return cVar;
    }

    public Map.Entry<K, V> e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rj)) {
            return false;
        }
        rj rjVar = (rj) obj;
        if (size() != rjVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = rjVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public d<K, V> f(@dd K k, @dd V v) {
        d<K, V> dVar = new d<>(k, v);
        this.d++;
        d<K, V> dVar2 = this.b;
        if (dVar2 == null) {
            this.a = dVar;
            this.b = dVar;
            return dVar;
        }
        dVar2.c = dVar;
        dVar.d = dVar2;
        this.b = dVar;
        return dVar;
    }

    public V g(@dd K k, @dd V v) {
        d<K, V> c2 = c(k);
        if (c2 != null) {
            return c2.b;
        }
        f(k, v);
        return null;
    }

    public V h(@dd K k) {
        d<K, V> c2 = c(k);
        if (c2 == null) {
            return null;
        }
        this.d--;
        if (!this.c.isEmpty()) {
            Iterator<g<K, V>> it = this.c.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(c2);
            }
        }
        d<K, V> dVar = c2.d;
        if (dVar != null) {
            dVar.c = c2.c;
        } else {
            this.a = c2.c;
        }
        d<K, V> dVar2 = c2.c;
        if (dVar2 != null) {
            dVar2.d = dVar;
        } else {
            this.b = dVar;
        }
        c2.c = null;
        c2.d = null;
        return c2.b;
    }

    @Override // java.lang.Iterable
    @dd
    public Iterator<Map.Entry<K, V>> iterator() {
        b bVar = new b(this.a, this.b);
        this.c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public int size() {
        return this.d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
