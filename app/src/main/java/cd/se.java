package cd;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import cd.uj;
import com.cloudinject.feature.ann.Dex2C;
import com.cloudinject.feature.net.HttpModule;
import com.sadfxg.fasg.App;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@Dex2C
/* loaded from: classes6.dex */
public class se {
    public static se d;
    public boolean a = false;
    public AtomicBoolean c = new AtomicBoolean(false);
    public Map<Activity, AlertDialog> b = new Hashtable();

    public class a extends e3<String> {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // cd.e3
        public void b(Throwable th) {
            HttpModule.m("Register onError:", f5.a(App.getContext(), th));
            Toast.makeText(App.getContext(), "网络状态异常，请重试！", 0).show();
            if (se.this.c.get()) {
                se.this.p();
            }
        }

        @Override // cd.e3
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void c(String str) {
            d3 d = d3.d(str);
            if (!d.h()) {
                se.this.p();
                Toast.makeText(App.getContext(), d.a().c(), 1).show();
            } else {
                se.this.o(true);
                s4.r(this.a);
                se.this.h();
            }
        }
    }

    public class b implements View.OnClickListener {
        public String a;
        public int b;
        public Context c;

        public b(String str, int i, Context context) {
            this.a = str;
            this.b = i;
            this.c = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = this.b;
            if (i == 1) {
                ep.a(this.c, this.a);
                return;
            }
            if (i == 2) {
                ro.d(this.c, this.a);
            } else if (i == 3) {
                System.exit(0);
            } else {
                if (i != 4) {
                    return;
                }
                new uj.b(App.getTopActivity()).l(vj.d).p(this.a).q("分享").j().c();
            }
        }
    }

    public static se k() {
        if (d == null) {
            d = new se();
        }
        return d;
    }

    public static /* synthetic */ boolean l(a3 a3Var, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        a3Var.j(-1);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(EditText editText, Context context, View view) {
        String obj = editText.getText().toString();
        if (a7.r(obj)) {
            Toast.makeText(context, "请输入密码", 0).show();
        } else {
            q(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(DialogInterface dialogInterface) {
        if (!this.a) {
            System.exit(Integer.parseInt("a"));
        }
        h();
    }

    public final AlertDialog g(wi wiVar) {
        Activity topActivity = App.getTopActivity();
        final Context context = App.getContext();
        final a3 a2 = ha.a(mf.a().b(kf.a), topActivity, wiVar.g());
        final EditText c = a2.c();
        c.setText(a7.r(s4.h()) ? "" : s4.h());
        c.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: cd.pe
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean l;
                l = se.l(a3.this, textView, i, keyEvent);
                return l;
            }
        });
        Drawable c2 = yo.c(context);
        if (c2 != null) {
            a2.setIcon(c2);
        }
        if (!a7.r(wiVar.h())) {
            a2.i(wiVar.h());
        }
        a2.h("密码", "请输入密码");
        a2.e(yo.h(context));
        a2.f(wiVar.b());
        a2.g(wiVar.e(), new b(wiVar.d(), wiVar.c().intValue(), context));
        a2.b(a7.r(wiVar.a()) ? "提交" : wiVar.a(), new View.OnClickListener() { // from class: cd.qe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                se.this.m(c, context, view);
            }
        });
        AlertDialog a3 = a2.a();
        a3.setCancelable(false);
        a3.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cd.re
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                se.this.n(dialogInterface);
            }
        });
        this.b.put(topActivity, a3);
        return a3;
    }

    public final void h() {
        if (a7.e0(this.b)) {
            for (AlertDialog alertDialog : this.b.values()) {
                if (alertDialog != null) {
                    try {
                        alertDialog.dismiss();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        this.b.clear();
    }

    public void i(wi wiVar) {
        if (this.a) {
            return;
        }
        o(false);
        g(wiVar);
        if (a7.r(s4.h())) {
            p();
        } else {
            this.c.set(true);
            q(s4.h());
        }
    }

    public final AlertDialog j() {
        return this.b.get(App.getTopActivity());
    }

    public void o(boolean z) {
        this.a = z;
        if (z) {
            an.b(this);
        } else {
            an.a(this);
        }
    }

    public final void p() {
        AlertDialog j = j();
        if (j != null) {
            try {
                j.show();
            } catch (Throwable unused) {
            }
            this.c.set(false);
        }
    }

    public final void q(String str) {
        Hashtable hashtable = new Hashtable();
        hashtable.put("secret", str.trim());
        com.cloudinject.feature.net.a.k(uo.c, hashtable, new a(str));
    }
}
