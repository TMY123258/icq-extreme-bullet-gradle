package cd;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.RestrictTo;
import android.support.v4.view.KeyEventDispatcher;
import android.support.v7.app.ActionBar;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import cd.lh;
import cd.o0;

/* loaded from: classes6.dex */
public class w1 extends Dialog implements u1 {
    public android.support.v7.app.e a;
    public final KeyEventDispatcher.Component b;

    public class a implements KeyEventDispatcher.Component {
        public a() {
        }

        public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
            return w1.this.g(keyEvent);
        }
    }

    public w1(Context context) {
        this(context, 0);
    }

    public static int f(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(lh.b.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // cd.u1
    public void a(o0 o0Var) {
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d().c(view, layoutParams);
    }

    @Override // cd.u1
    @ge
    public o0 b(o0.a aVar) {
        return null;
    }

    @Override // cd.u1
    public void c(o0 o0Var) {
    }

    public android.support.v7.app.e d() {
        if (this.a == null) {
            this.a = android.support.v7.app.e.f(this, this);
        }
        return this.a;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return KeyEventDispatcher.dispatchKeyEvent(this.b, getWindow().getDecorView(), this, keyEvent);
    }

    public ActionBar e() {
        return d().m();
    }

    @Override // android.app.Dialog
    @ge
    public <T extends View> T findViewById(@u9 int i) {
        return (T) d().i(i);
    }

    boolean g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean h(int i) {
        return d().A(i);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        d().p();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        d().o();
        super.onCreate(bundle);
        d().t(bundle);
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        d().z();
    }

    @Override // android.app.Dialog
    public void setContentView(@za int i) {
        d().C(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        d().J(charSequence);
    }

    public w1(Context context, int i) {
        super(context, f(context, i));
        this.b = new a();
        d().t((Bundle) null);
        d().d();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        d().D(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d().E(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        d().J(getContext().getString(i));
    }

    public w1(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.b = new a();
    }
}
