package cd;

import android.content.Context;
import android.support.annotation.RestrictTo;
import android.support.v4.internal.view.SupportMenu;
import android.support.v4.internal.view.SupportMenuItem;
import android.support.v4.util.SimpleArrayMap;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import cd.o0;
import java.util.ArrayList;
/* loaded from: classes6.dex */
public class rm extends ActionMode {
    public final Context a;
    public final o0 b;
    public static class a implements o0.a {
        public final ActionMode.Callback a;
        public final Context b;
        public final ArrayList<rm> c = new ArrayList<>();
        public final SimpleArrayMap<Menu, Menu> d = new SimpleArrayMap<>();

        public a(Context context, ActionMode.Callback callback) {
            this.b = context;
            this.a = callback;
        }

        @Override // cd.o0.a
        public boolean a(o0 o0Var, MenuItem menuItem) {
            return this.a.onActionItemClicked(e(o0Var), tc.b(this.b, (SupportMenuItem) menuItem));
        }

        @Override // cd.o0.a
        public boolean b(o0 o0Var, Menu menu) {
            return this.a.onCreateActionMode(e(o0Var), f(menu));
        }

        @Override // cd.o0.a
        public boolean c(o0 o0Var, Menu menu) {
            return this.a.onPrepareActionMode(e(o0Var), f(menu));
        }

        @Override // cd.o0.a
        public void d(o0 o0Var) {
            this.a.onDestroyActionMode(e(o0Var));
        }

        public ActionMode e(o0 o0Var) {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                rm rmVar = this.c.get(i);
                if (rmVar != null && rmVar.b == o0Var) {
                    return rmVar;
                }
            }
            rm rmVar2 = new rm(this.b, o0Var);
            this.c.add(rmVar2);
            return rmVar2;
        }

        public final Menu f(Menu menu) {
            Menu menu2 = (Menu) this.d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            Menu a = tc.a(this.b, (SupportMenu) menu);
            this.d.put(menu, a);
            return a;
        }
    }

    public rm(Context context, o0 o0Var) {
        this.a = context;
        this.b = o0Var;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return tc.a(this.a, this.b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.b.n(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.b.p(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.b.q(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.b.s(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.b.t(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.b.o(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.b.r(i);
    }
}
