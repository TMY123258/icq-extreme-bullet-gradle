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
import com.cloudinject.feature.ann.Dex2C;
import com.cloudinject.feature.net.HttpModule;
import com.sadfxg.fasg.App;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@Dex2C
/* loaded from: classes6.dex */
public class li {
    public static li d;
    public static AtomicBoolean e = new AtomicBoolean(false);
    public volatile boolean a = false;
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
            if (li.this.c.get()) {
                li.this.p();
            }
        }

        @Override // cd.e3
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void c(String str) {
            d3 d = d3.d(str);
            if (d.h()) {
                li.this.o(true);
                s4.s(this.a);
                li.this.h();
            } else {
                li.this.p();
            }
            Toast.makeText(App.getContext(), d.a().c(), 1).show();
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
            if (i == 0) {
                ro.d(App.getContext(), this.a);
                return;
            }
            if (i == 1) {
                ep.a(App.getContext(), this.a);
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                wo.a(this.a);
                Toast.makeText(App.getContext(), "内容已复制", 0).show();
                return;
            }
            ro.d(App.getContext(), "https://wpa.qq.com/msgrd?v=1&uin=" + this.a + "&site=miaoka.la&menu=yes%27");
        }
    }

    public static li k() {
        if (d == null) {
            d = new li();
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
            Toast.makeText(context, "请输入卡密", 0).show();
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

    public final AlertDialog g(xi xiVar) {
        Activity topActivity = App.getTopActivity();
        final Context context = App.getContext();
        final a3 a2 = ha.a(mf.a().b(kf.a), topActivity, xiVar.j());
        final EditText c = a2.c();
        c.setText(a7.r(s4.i()) ? "" : s4.i());
        c.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: cd.ii
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean l;
                l = li.l(a3.this, textView, i, keyEvent);
                return l;
            }
        });
        Drawable c2 = yo.c(context);
        if (c2 != null) {
            a2.setIcon(c2);
        }
        if (!a7.r(xiVar.k())) {
            a2.i(xiVar.k());
        }
        a2.h("卡密", "请输入卡密");
        a2.e(yo.h(context));
        a2.f(xiVar.d());
        a2.d(xiVar.c(), new b(xiVar.b(), xiVar.a(), context));
        a2.g(xiVar.g(), new b(xiVar.f(), xiVar.e(), context));
        a2.b(a7.r(xiVar.l()) ? "提交" : xiVar.l(), new View.OnClickListener() { // from class: cd.ji
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                li.this.m(c, context, view);
            }
        });
        AlertDialog a3 = a2.a();
        a3.setCancelable(false);
        a3.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cd.ki
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                li.this.n(dialogInterface);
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

    public void i(xi xiVar) {
        if (this.a) {
            return;
        }
        o(false);
        if (xiVar.h() == 1) {
            Toast.makeText(App.getContext(), xiVar.i(), 0).show();
            o(true);
            return;
        }
        g(xiVar);
        if (a7.r(s4.i())) {
            p();
        } else {
            this.c.set(true);
            q(s4.i());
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
        com.cloudinject.feature.net.a.k(uo.b, hashtable, new a(str));
    }
}
