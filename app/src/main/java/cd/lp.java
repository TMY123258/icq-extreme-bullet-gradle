package cd;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import cd.uj;
import com.cloudinject.feature.ann.Dex2C;
import com.sadfxg.fasg.App;
import java.util.Hashtable;
import java.util.Map;

@Dex2C
/* loaded from: classes6.dex */
public class lp {
    public static lp c;
    public volatile boolean a = false;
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
            if (this.d.k()) {
                this.d.dismiss();
                lp.this.l(true);
                lp.this.e();
            }
        }
    }

    public static lp h() {
        if (c == null) {
            c = new lp();
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(boolean z, DialogInterface dialogInterface) {
        if (!z) {
            l(true);
        }
        e();
    }

    public static /* synthetic */ void k(aj ajVar, boolean z, n4 n4Var, View view) {
        ro.d(App.getContext(), ajVar.e());
        if (z) {
            return;
        }
        n4Var.dismiss();
    }

    public final void d(final aj ajVar) {
        Activity topActivity = App.getTopActivity();
        final boolean z = ajVar.f() == 1;
        final n4 n4Var = new n4(topActivity);
        n4Var.setTitle(ajVar.k());
        n4Var.f(ajVar.g());
        n4Var.setCancelable(!z);
        n4Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cd.jp
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                lp.this.j(z, dialogInterface);
            }
        });
        n4Var.b("升级", new View.OnClickListener() { // from class: cd.kp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lp.k(aj.this, z, n4Var, view);
            }
        });
        if (a7.c0(ajVar.d())) {
            n4Var.d(ajVar.d(), new a(ajVar.c(), ajVar.b(), topActivity, n4Var));
        }
        if (a7.c0(ajVar.j())) {
            n4Var.g(ajVar.j(), new a(ajVar.i(), ajVar.h(), topActivity, n4Var));
        }
        this.b.put(topActivity, n4Var);
    }

    public final void e() {
        this.b.clear();
    }

    public void f(aj ajVar) {
        if (this.a) {
            return;
        }
        l(false);
        d(ajVar);
        i();
    }

    public final z2 g() {
        return this.b.get(App.getTopActivity());
    }

    public final void i() {
        z2 g = g();
        if (g == null) {
            return;
        }
        try {
            g.show();
        } catch (Exception unused) {
        }
    }

    public void l(boolean z) {
        this.a = z;
        if (z) {
            an.b(this);
        } else {
            an.a(this);
        }
    }
}
