package cd;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public class yb extends z2 implements a3 {
    public View h;
    public EditText i;
    public final AtomicBoolean j;
    public int k;

    public yb(Context context, gb gbVar) {
        super(context);
        this.j = new AtomicBoolean(false);
        this.k = 0;
        l(gbVar);
    }

    @Override // cd.a3
    public AlertDialog a() {
        show();
        if (this.k != 0) {
            getButton(-1).setTextColor(this.k);
            getButton(-3).setTextColor(this.k);
            getButton(-2).setTextColor(this.k);
            this.i.setBackgroundTintList(ColorStateList.valueOf(this.k));
        }
        return this;
    }

    @Override // cd.z2, cd.a3
    public void b(String str, View.OnClickListener onClickListener) {
        super.b(str, onClickListener);
    }

    @Override // cd.a3
    public EditText c() {
        if (!this.j.getAndSet(true)) {
            setView(this.h);
        }
        return this.i;
    }

    @Override // cd.z2, cd.a3
    public void d(String str, View.OnClickListener onClickListener) {
        super.d(str, onClickListener);
    }

    @Override // android.app.Dialog, android.content.DialogInterface, cd.a3
    public void dismiss() {
        super.dismiss();
    }

    @Override // cd.a3
    public void e(String str) {
        super.setTitle(str);
    }

    @Override // cd.z2
    public void f(String str) {
        super.f(str);
    }

    @Override // cd.z2, cd.a3
    public void g(String str, View.OnClickListener onClickListener) {
        super.g(str, onClickListener);
    }

    @Override // cd.a3
    public void h(String str, String str2) {
        this.i.setHint(str2);
    }

    @Override // cd.a3
    public void i(String str) {
        try {
            this.k = Color.parseColor(str);
        } catch (Exception unused) {
        }
    }

    @Override // cd.a3
    public void j(int i) {
        getButton(i).performClick();
    }

    public final void l(gb gbVar) {
        this.h = LayoutInflater.from(gbVar.i()).inflate(gbVar.l().d("cloudinject_input_md"), (ViewGroup) null, false);
        this.i = (EditText) this.h.findViewById(gbVar.l().c("input"));
    }

    @Override // android.app.AlertDialog, cd.a3
    public void setIcon(Drawable drawable) {
        super.setIcon(drawable);
    }
}
