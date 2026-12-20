package cd;

import android.arch.lifecycle.LiveData;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public class zb<T> extends yc<T> {
    public rj<LiveData<?>, a<?>> a = new rj<>();

    public static class a<V> implements he<V> {
        public final LiveData<V> a;
        public final he<V> b;
        public int c = -1;

        public a(LiveData<V> liveData, he<V> heVar) {
            this.a = liveData;
            this.b = heVar;
        }

        public void a() {
            this.a.observeForever(this);
        }

        public void b() {
            this.a.removeObserver(this);
        }

        @Override // cd.he
        public void onChanged(@ge V v) {
            if (this.c != this.a.getVersion()) {
                this.c = this.a.getVersion();
                this.b.onChanged(v);
            }
        }
    }

    @xb
    public <S> void a(@dd LiveData<S> liveData, @dd he<S> heVar) {
        a<?> aVar = new a<>(liveData, heVar);
        a<?> g = this.a.g(liveData, aVar);
        if (g != null && g.b != heVar) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (g == null && hasActiveObservers()) {
            aVar.a();
        }
    }

    @xb
    public <S> void b(@dd LiveData<S> liveData) {
        a<?> h = this.a.h(liveData);
        if (h != null) {
            h.b();
        }
    }

    @Override // android.arch.lifecycle.LiveData
    @v3
    public void onActive() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().getValue().a();
        }
    }

    @Override // android.arch.lifecycle.LiveData
    @v3
    public void onInactive() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().getValue().b();
        }
    }
}
