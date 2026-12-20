package cd;

import android.content.Context;
import android.support.annotation.RestrictTo;
import android.support.v7.view.menu.e;
import android.support.v7.widget.ActionBarContextView;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import cd.o0;
import java.lang.ref.WeakReference;
/* loaded from: classes6.dex */
public class cm extends o0 implements e.a {
    public Context c;
    public ActionBarContextView d;
    public o0.a e;
    public WeakReference<View> f;
    public boolean g;
    public boolean h;
    public android.support.v7.view.menu.e i;

    public cm(Context context, ActionBarContextView actionBarContextView, o0.a aVar, boolean z) {
        this.c = context;
        this.d = actionBarContextView;
        this.e = aVar;
        android.support.v7.view.menu.e Z = new android.support.v7.view.menu.e(actionBarContextView.getContext()).Z(1);
        this.i = Z;
        Z.X(this);
        this.h = z;
    }

    public boolean a(android.support.v7.view.menu.e eVar, MenuItem menuItem) {
        return this.e.a(this, menuItem);
    }

    public void b(android.support.v7.view.menu.e eVar) {
        k();
        this.d.o();
    }

    @Override // cd.o0
    public void c() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.d.sendAccessibilityEvent(32);
        this.e.d(this);
    }

    @Override // cd.o0
    public View d() {
        WeakReference<View> weakReference = this.f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // cd.o0
    public Menu e() {
        return this.i;
    }

    @Override // cd.o0
    public MenuInflater f() {
        return new sm(this.d.getContext());
    }

    @Override // cd.o0
    public CharSequence g() {
        return this.d.getSubtitle();
    }

    @Override // cd.o0
    public CharSequence i() {
        return this.d.getTitle();
    }

    @Override // cd.o0
    public void k() {
        this.e.c(this, this.i);
    }

    @Override // cd.o0
    public boolean l() {
        return this.d.s();
    }

    @Override // cd.o0
    public boolean m() {
        return this.h;
    }

    @Override // cd.o0
    public void n(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // cd.o0
    public void o(int i) {
        p(this.c.getString(i));
    }

    @Override // cd.o0
    public void p(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // cd.o0
    public void r(int i) {
        s(this.c.getString(i));
    }

    @Override // cd.o0
    public void s(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // cd.o0
    public void t(boolean z) {
        super.t(z);
        this.d.setTitleOptional(z);
    }

    public void u(android.support.v7.view.menu.e eVar, boolean z) {
    }

    public void v(android.support.v7.view.menu.n nVar) {
    }

    public boolean w(android.support.v7.view.menu.n nVar) {
        if (!nVar.hasVisibleItems()) {
            return true;
        }
        new android.support.v7.view.menu.j(this.d.getContext(), nVar).l();
        return true;
    }
}
