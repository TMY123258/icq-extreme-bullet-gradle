package cd;

import android.arch.lifecycle.LiveData;

/* loaded from: classes6.dex */
public class ho {

    /* JADX INFO: Add missing generic type declarations: [X] */
    public static class a<X> implements he<X> {
        public final /* synthetic */ zb a;
        public final /* synthetic */ t7 b;

        public a(zb zbVar, t7 t7Var) {
            this.a = zbVar;
            this.b = t7Var;
        }

        @Override // cd.he
        public void onChanged(@ge X x) {
            this.a.setValue(this.b.apply(x));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [X] */
    public static class b<X> implements he<X> {
        public LiveData<Y> a;
        public final /* synthetic */ t7 b;
        public final /* synthetic */ zb c;

        /* JADX INFO: Add missing generic type declarations: [Y] */
        public class a<Y> implements he<Y> {
            public a() {
            }

            @Override // cd.he
            public void onChanged(@ge Y y) {
                b.this.c.setValue(y);
            }
        }

        public b(t7 t7Var, zb zbVar) {
            this.b = t7Var;
            this.c = zbVar;
        }

        @Override // cd.he
        public void onChanged(@ge X x) {
            LiveData<Y> liveData = (LiveData) this.b.apply(x);
            Object obj = this.a;
            if (obj == liveData) {
                return;
            }
            if (obj != null) {
                this.c.b(obj);
            }
            this.a = liveData;
            if (liveData != 0) {
                this.c.a(liveData, new a());
            }
        }
    }

    @xb
    public static <X, Y> LiveData<Y> a(@dd LiveData<X> liveData, @dd t7<X, Y> t7Var) {
        zb zbVar = new zb();
        zbVar.a(liveData, new a(zbVar, t7Var));
        return zbVar;
    }

    @xb
    public static <X, Y> LiveData<Y> b(@dd LiveData<X> liveData, @dd t7<X, LiveData<Y>> t7Var) {
        zb zbVar = new zb();
        zbVar.a(liveData, new b(t7Var, zbVar));
        return zbVar;
    }
}
