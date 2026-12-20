package cd;

import android.app.Activity;
import android.view.View;
import android.widget.Toast;
import cd.mi;
import cd.uj;
import com.cloudinject.feature.ann.Dex2C;
import com.sadfxg.fasg.App;
import java.util.Hashtable;
import java.util.Map;

@Dex2C
/* loaded from: classes6.dex */
public class h3 {
    public static h3 c;
    public boolean a = false;
    public Map<Activity, z2> b = new Hashtable();

    public class a implements View.OnClickListener {
        public String a;
        public int b;
        public Activity c;
        public z2 d;

        public a(String str, int i, Activity activity, z2 z2Var) {
            this.a = str;
            this.b = i;
            this.c = activity;
            this.d = z2Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = this.b;
            if (i == 1) {
                ep.a(this.c, this.a);
            } else if (i == 2) {
                ro.d(this.c, this.a);
            } else if (i == 3) {
                System.exit(0);
            } else if (i == 4) {
                new uj.b(this.c).l(vj.d).p(this.a).q("分享").j().c();
            }
            h3.this.h(true);
            if (this.d.k()) {
                this.d.dismiss();
            }
            h3.this.c();
        }
    }

    public static h3 f() {
        if (c == null) {
            synchronized (h3.class) {
                c = new h3();
            }
        }
        return c;
    }

    public final void b(mi.a aVar) {
        Activity topActivity = App.getTopActivity();
        z2 z2Var = new z2(topActivity);
        if (a7.c0(aVar.k())) {
            z2Var.b(aVar.k(), new a(aVar.j(), aVar.l(), topActivity, z2Var));
        }
        if (a7.c0(aVar.d())) {
            z2Var.d(aVar.d(), new a(aVar.c(), aVar.b(), topActivity, z2Var));
        }
        if (a7.c0(aVar.h())) {
            z2Var.g(aVar.h(), new a(aVar.g(), aVar.f(), topActivity, z2Var));
        }
        z2Var.setTitle(aVar.m());
        z2Var.f(aVar.e());
        z2Var.setCancelable(false);
        this.b.put(topActivity, z2Var);
    }

    public final void c() {
        this.b.clear();
    }

    public void d(mi miVar) {
        if (miVar.a().isEmpty()) {
            h(true);
        }
        if (this.a) {
            return;
        }
        h(false);
        for (mi.a aVar : miVar.a()) {
            boolean n = yo.n(App.getContext(), aVar.i());
            if (aVar.n() == 1 && n) {
                g(aVar);
            } else if (aVar.n() == 2 && !n) {
                g(aVar);
            }
        }
    }

    public final z2 e() {
        if (a7.t(this.b)) {
            return null;
        }
        return this.b.get(App.getTopActivity());
    }

    public final void g(mi.a aVar) {
        int a2 = aVar.a();
        if (a2 == 1) {
            System.exit(0);
            return;
        }
        if (a2 == 2) {
            Toast.makeText(App.getContext(), aVar.e(), 0).show();
            h(true);
        } else {
            if (a2 != 3) {
                return;
            }
            b(aVar);
            z2 e = e();
            if (e != null) {
                try {
                    e.show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public void h(boolean z) {
        this.a = z;
        if (z) {
            an.b(this);
        } else {
            an.a(this);
        }
    }
}
