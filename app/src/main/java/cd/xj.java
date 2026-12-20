package cd;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Toast;
import cd.ab;
import cd.uj;
import com.cloudinject.feature.ann.Dex2C;
import com.cloudinject.feature.model.RemoteShareInfo;
import com.sadfxg.fasg.App;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@Dex2C
/* loaded from: classes6.dex */
public class xj {
    public static xj f;
    public ab c;
    public volatile boolean a = false;
    public long d = 0;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public Map<Activity, AlertDialog> b = new Hashtable();

    public class a extends ab.a {
        public final /* synthetic */ RemoteShareInfo a;
        public final /* synthetic */ a3 b;

        public a(RemoteShareInfo remoteShareInfo, a3 a3Var) {
            this.a = remoteShareInfo;
            this.b = a3Var;
        }

        @Override // cd.ab.a
        public void e() {
            long currentTimeMillis = (System.currentTimeMillis() - xj.this.d) / 1000;
            if (xj.this.d != 0 && currentTimeMillis >= 2 && xj.this.e.get()) {
                s4.a();
            }
            if (s4.j() >= this.a.getShareCount().intValue()) {
                xj.this.h();
                xj.this.n(true);
            } else {
                if (a7.r(this.a.getMessage())) {
                    return;
                }
                this.b.f(this.a.getMessage().replace("#{count}", s4.j() + ""));
            }
        }

        @Override // cd.ab.a
        public void f() {
            xj.this.d = System.currentTimeMillis();
        }
    }

    public class b implements View.OnClickListener {
        public String a;
        public int b;
        public Activity c;

        public b(String str, int i, Activity activity) {
            this.a = str;
            this.b = i;
            this.c = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            xj.this.e.set(this.b == 4);
            int i = this.b;
            if (i == 0) {
                ro.d(App.getContext(), this.a);
                return;
            }
            if (i == 1) {
                ep.a(App.getContext(), this.a);
                return;
            }
            if (i == 2) {
                ro.d(App.getContext(), "https://wpa.qq.com/msgrd?v=1&uin=" + this.a + "&site=miaoka.la&menu=yes%27");
                return;
            }
            if (i == 3) {
                wo.a(this.a);
                Toast.makeText(App.getContext(), "内容已复制", 0).show();
            } else {
                if (i != 4) {
                    return;
                }
                new uj.b(this.c).l(vj.d).p(this.a).q("分享").j().c();
            }
        }
    }

    public static xj k() {
        if (f == null) {
            f = new xj();
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(DialogInterface dialogInterface) {
        if (!this.a) {
            System.exit(Integer.parseInt("a"));
        }
        h();
    }

    public final AlertDialog f(RemoteShareInfo remoteShareInfo) {
        Activity topActivity = App.getTopActivity();
        a3 a2 = ha.a(mf.a().b(kf.a), topActivity, remoteShareInfo.getShowType().intValue());
        Drawable c = yo.c(topActivity);
        if (c != null) {
            a2.setIcon(c);
        }
        if (!a7.r(remoteShareInfo.getThemeColor())) {
            a2.i(remoteShareInfo.getThemeColor());
        }
        if (!a7.r(remoteShareInfo.getMessage())) {
            a2.f(remoteShareInfo.getMessage().replace("#{count}", s4.j() + ""));
        }
        a2.e(remoteShareInfo.getTitle());
        a2.d(remoteShareInfo.getCancelText(), new b(remoteShareInfo.getCancelExt(), remoteShareInfo.getCancelActionType().intValue(), topActivity));
        a2.g(remoteShareInfo.getNeutralText(), new b(remoteShareInfo.getNeutralExt(), remoteShareInfo.getNeutralActionType().intValue(), topActivity));
        a2.b("分享", new b(remoteShareInfo.getShareContent(), 4, topActivity));
        AlertDialog a3 = a2.a();
        a3.setCancelable(false);
        a3.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cd.wj
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                xj.this.l(dialogInterface);
            }
        });
        m(remoteShareInfo, a2);
        this.b.put(topActivity, a3);
        return a3;
    }

    public final void g(ab.a aVar) {
        if (this.c == null) {
            ab abVar = new ab();
            this.c = abVar;
            abVar.a(aVar);
        }
        if (this.c.getFragmentManager() != null) {
            this.c.getFragmentManager().beginTransaction().remove(this.c).commit();
        }
        App.getTopActivity().getFragmentManager().beginTransaction().add(this.c, "Lifecycle").commit();
    }

    public final void h() {
        ab abVar = this.c;
        if (abVar != null && abVar.getFragmentManager() != null) {
            this.c.getFragmentManager().beginTransaction().remove(this.c).commit();
        }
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

    public void i(RemoteShareInfo remoteShareInfo) {
        if (this.a) {
            return;
        }
        n(false);
        if (s4.j() >= remoteShareInfo.getShareCount().intValue()) {
            n(true);
        } else {
            f(remoteShareInfo);
            o();
        }
    }

    public final AlertDialog j() {
        return this.b.get(App.getTopActivity());
    }

    public final void m(RemoteShareInfo remoteShareInfo, a3 a3Var) {
        g(new a(remoteShareInfo, a3Var));
    }

    public void n(boolean z) {
        this.a = z;
        if (z) {
            an.b(this);
        } else {
            an.a(this);
        }
    }

    public final void o() {
        AlertDialog j = j();
        if (j != null) {
            try {
                j.show();
            } catch (Throwable unused) {
            }
        }
    }
}
