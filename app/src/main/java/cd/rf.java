package cd;

import android.content.Context;
import android.support.annotation.RestrictTo;
import android.support.v7.view.menu.e;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow;
import cd.lh;

/* loaded from: classes6.dex */
public class rf {
    public final Context a;
    public final android.support.v7.view.menu.e b;
    public final View c;
    public final android.support.v7.view.menu.j d;
    public e e;
    public d f;
    public View.OnTouchListener g;

    public class a implements e.a {
        public a() {
        }

        public boolean a(android.support.v7.view.menu.e eVar, MenuItem menuItem) {
            e eVar2 = rf.this.e;
            if (eVar2 != null) {
                return eVar2.onMenuItemClick(menuItem);
            }
            return false;
        }

        public void b(android.support.v7.view.menu.e eVar) {
        }
    }

    public class b implements PopupWindow.OnDismissListener {
        public b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            rf rfVar = rf.this;
            d dVar = rfVar.f;
            if (dVar != null) {
                dVar.a(rfVar);
            }
        }
    }

    public class c extends android.support.v7.widget.c {
        public c(View view) {
            super(view);
        }

        public ik b() {
            return rf.this.d.e();
        }

        public boolean c() {
            rf.this.k();
            return true;
        }

        public boolean d() {
            rf.this.a();
            return true;
        }
    }

    public interface d {
        void a(rf rfVar);
    }

    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public rf(@dd Context context, @dd View view) {
        this(context, view, 0);
    }

    public void a() {
        this.d.dismiss();
    }

    @dd
    public View.OnTouchListener b() {
        if (this.g == null) {
            this.g = new c(this.c);
        }
        return this.g;
    }

    public int c() {
        return this.d.c();
    }

    @dd
    public Menu d() {
        return this.b;
    }

    @dd
    public MenuInflater e() {
        return new sm(this.a);
    }
    public ListView f() {
        if (this.d.f()) {
            return this.d.d();
        }
        return null;
    }

    public void g(@sc int i) {
        e().inflate(i, this.b);
    }

    public void h(int i) {
        this.d.j(i);
    }

    public void i(@ge d dVar) {
        this.f = dVar;
    }

    public void j(@ge e eVar) {
        this.e = eVar;
    }

    public void k() {
        this.d.l();
    }

    public rf(@dd Context context, @dd View view, int i) {
        this(context, view, i, lh.b.popupMenuStyle, 0);
    }

    public rf(@dd Context context, @dd View view, int i, @v2 int i2, @nm int i3) {
        this.a = context;
        this.c = view;
        android.support.v7.view.menu.e eVar = new android.support.v7.view.menu.e(context);
        this.b = eVar;
        eVar.X(new a());
        android.support.v7.view.menu.j jVar = new android.support.v7.view.menu.j(context, eVar, view, false, i2, i3);
        this.d = jVar;
        jVar.j(i);
        jVar.k(new b());
    }
}
