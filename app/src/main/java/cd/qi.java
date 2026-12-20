package cd;

import android.app.Activity;
import android.widget.Toast;
import cd.fi;
import com.cloudinject.feature.ann.Dex2C;
import com.cloudinject.feature.net.HttpModule;
import com.cloudinject.feature.net.probe.NetworkProbeConfig;
import com.cloudinject.feature.net.probe.a;
import com.sadfxg.fasg.App;
import java.util.Hashtable;

@Dex2C
/* loaded from: classes6.dex */
public class qi {
    public static qi b;
    public final fi<r4> a;

    public class a implements d {
        public a() {
        }

        @Override // cd.qi.d
        public void a(Throwable th) {
            HttpModule.m("get config error.", f5.a(App.getContext(), th));
        }

        @Override // cd.qi.d
        public void b(r4 r4Var) {
            qi.this.g(r4Var);
        }

        @Override // cd.qi.d
        public boolean c() {
            return App.isActiveNetwork;
        }

        @Override // cd.qi.d
        public r4 d() {
            return qi.l(s4.b());
        }

        @Override // cd.qi.d
        public void e() {
            Toast.makeText(App.getContext(), "啊偶，好像获取配置失败了，请检查网络并请重试！", 1).show();
            for (Activity activity : App.sActivities) {
                if (activity != null) {
                    activity.finish();
                }
            }
        }

        @Override // cd.qi.d
        public boolean f() {
            return w9.a;
        }
    }

    public class b extends e3<String> {
        public final /* synthetic */ fi.b a;

        public b(fi.b bVar) {
            this.a = bVar;
        }

        @Override // cd.e3
        public void b(Throwable th) {
            this.a.a(th);
        }

        @Override // cd.e3
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void c(String str) {
            r4 l = qi.l(str);
            if (l == null) {
                this.a.a(new IllegalArgumentException("Invalid configuration"));
            } else {
                this.a.b(l);
            }
        }
    }

    public class c implements fi.c<r4> {
        public final /* synthetic */ d a;

        public c(d dVar) {
            this.a = dVar;
        }

        @Override // cd.fi.c
        public void a(Throwable th) {
            r4 r4Var;
            if (this.a.f()) {
                return;
            }
            try {
                this.a.a(th);
            } catch (Throwable unused) {
            }
            try {
                r4Var = this.a.d();
            } catch (Throwable unused2) {
                r4Var = null;
            }
            if (r4Var != null) {
                this.a.b(r4Var);
            } else {
                if (this.a.c()) {
                    return;
                }
                this.a.e();
            }
        }

        @Override // cd.fi.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(r4 r4Var, Runnable runnable) {
            if (r4Var != null) {
                try {
                    this.a.b(r4Var);
                } finally {
                    runnable.run();
                }
            }
        }
    }

    public interface d {
        void a(Throwable th);

        void b(r4 r4Var);

        boolean c();

        r4 d();

        void e();

        boolean f();
    }

    public qi() {
        this.a = f(new fi.f() { // from class: cd.ni
            @Override // cd.fi.f
            public final void a(fi.b bVar) {
                qi.this.j(bVar);
            }
        }, new fi.d() { // from class: cd.oi
            @Override // cd.fi.d
            public final void a(NetworkProbeConfig.Scope scope, fi.e eVar) {
                qi.m(scope, eVar);
            }
        }, new a());
    }

    public static synchronized qi h() {
        qi qiVar;
        synchronized (qi.class) {
            if (b == null) {
                b = new qi();
            }
            qiVar = b;
        }
        return qiVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(fi.b bVar) {
        com.cloudinject.feature.net.a.k(uo.a, new Hashtable(), new b(bVar));
    }

    public static /* synthetic */ void k(fi.e eVar, boolean z) {
        uo.a();
        eVar.a(z);
    }

    public static r4 l(String str) {
        if (a7.r(str)) {
            return null;
        }
        try {
            return r4.j(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void m(NetworkProbeConfig.Scope scope, final fi.e eVar) {
        com.cloudinject.feature.net.probe.a.f().m(scope, new a.b() { // from class: cd.pi
            @Override // com.cloudinject.feature.net.probe.a.b
            public final void a(boolean z) {
                qi.k(fi.e.this, z);
            }
        });
    }

    public final fi<r4> f(fi.f<r4> fVar, fi.d dVar, d dVar2) {
        return new fi<>(NetworkProbeConfig.Scope.API, 2, fVar, dVar, new c(dVar2));
    }

    @Dex2C
    public final void g(r4 r4Var) {
        boolean z;
        boolean z2 = true;
        if (r4Var.g() != null) {
            bm.i().g(r4Var.g());
            z = true;
        } else {
            z = false;
        }
        if (r4Var.b() != null) {
            gd.h().f(r4Var.b());
            z = true;
        }
        if (r4Var.c() != null) {
            ie.b().a(r4Var.c());
        }
        if (r4Var.i() != null) {
            lp.h().f(r4Var.i());
            z = true;
        }
        if (r4Var.a() != null) {
            h3.f().d(r4Var.a());
            z = true;
        }
        if (r4Var.e() != null) {
            li.k().i(r4Var.e());
            z = true;
        }
        if (r4Var.d() != null) {
            se.k().i(r4Var.d());
            z = true;
        }
        if (r4Var.f() != null) {
            xj.k().i(r4Var.f());
        } else {
            z2 = z;
        }
        if (z2) {
            return;
        }
        an.b(this);
    }

    public void i() {
        this.a.n();
    }

    public qi(fi.f<r4> fVar, fi.d dVar, d dVar2) {
        this.a = f(fVar, dVar, dVar2);
    }
}
