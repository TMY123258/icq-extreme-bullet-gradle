package cd;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Toast;
import cd.uj;
import com.cloudinject.feature.ann.Dex2C;
import com.sadfxg.fasg.App;
import java.util.Hashtable;
import java.util.Map;

@Dex2C
/* loaded from: classes6.dex */
public class gd {
    public static gd c;
    public boolean a = false;
    public Map<Activity, z2> b = new Hashtable();

    public class a implements View.OnClickListener {
        public ui a;
        public String b;
        public int c;
        public Activity d;
        public AlertDialog e;

        public a(ui uiVar, String str, int i, Activity activity, AlertDialog alertDialog) {
            this.b = str;
            this.a = uiVar;
            this.c = i;
            this.d = activity;
            this.e = alertDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = this.c;
            if (i == 1) {
                ep.a(this.d, this.b);
            } else if (i == 2) {
                ro.d(this.d, this.b);
            } else if (i == 3) {
                System.exit(0);
            } else if (i == 4) {
                new uj.b(this.d).l(vj.d).p(this.b).q("分享").j().c();
            }
            s4.q(wb.f(this.a.h()));
            gd.this.a = true;
            this.e.dismiss();
            gd.this.e();
        }
    }

    public static gd h() {
        if (c == null) {
            c = new gd();
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(DialogInterface dialogInterface) {
        j(true);
    }

    public final z2 d(ui uiVar) {
        z2 z2Var;
        Activity topActivity = App.getTopActivity();
        int m = uiVar.m();
        if (m == 2) {
            z2Var = new z2(topActivity);
        } else if (m == 3) {
            z2Var = new n4(topActivity, uiVar.n());
        } else if (m == 4) {
            z2Var = new f9(topActivity);
        } else if (m == 5) {
            z2Var = new br(topActivity, uiVar.h().trim());
        } else {
            if (m != 6) {
                return null;
            }
            z2Var = new i8(topActivity, uiVar.h());
        }
        z2 z2Var2 = z2Var;
        if (a7.c0(uiVar.l())) {
            z2Var2.b(uiVar.l(), new a(uiVar, uiVar.f(), uiVar.a(), topActivity, z2Var2));
        }
        if (a7.c0(uiVar.e())) {
            z2Var2.d(uiVar.e(), new a(uiVar, uiVar.d(), uiVar.c(), topActivity, z2Var2));
        }
        if (a7.c0(uiVar.k())) {
            z2Var2.g(uiVar.k(), new a(uiVar, uiVar.j(), uiVar.i(), topActivity, z2Var2));
        }
        z2Var2.setTitle(uiVar.o());
        z2Var2.f(uiVar.h());
        z2Var2.setCancelable(uiVar.g() == 0);
        z2Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cd.fd
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                gd.this.i(dialogInterface);
            }
        });
        this.b.put(topActivity, z2Var2);
        return z2Var2;
    }

    public final void e() {
        this.b.clear();
    }

    public void f(ui uiVar) {
        if (uiVar.b() == 1 && s4.g().equals(wb.f(uiVar.h()))) {
        }
        switch (uiVar.m()) {
            case 1:
                if (!this.a) {
                    j(false);
                    Toast.makeText(App.getContext(), uiVar.h(), 1).show();
                    s4.q(wb.f(uiVar.h()));
                    j(true);
                    break;
                }
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                d(uiVar);
                k();
                break;
        }
    }

    public final z2 g() {
        if (a7.t(this.b)) {
            return null;
        }
        return this.b.get(App.getTopActivity());
    }

    public void j(boolean z) {
        this.a = z;
        if (z) {
            an.b(this);
        } else {
            an.a(this);
        }
    }

    public final void k() {
        if (this.a) {
            return;
        }
        j(false);
        z2 g = g();
        if (g == null) {
            return;
        }
        try {
            g.show();
        } catch (Exception unused) {
        }
    }
}
