package cd;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PaintDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes6.dex */
public class cr extends z2 implements a3 {
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final Button k;
    public final Button l;
    public final Button m;
    public final View n;
    public final View o;
    public final View p;
    public final LinearLayout q;
    public final EditText r;
    public final Context s;

    public cr(Context context, gb gbVar) {
        super(context);
        this.s = context;
        View inflate = LayoutInflater.from(gbVar.i()).inflate(gbVar.l().d("cloudinject_input_weui"), (ViewGroup) null, false);
        this.h = (TextView) inflate.findViewById(gbVar.l().c("alertTitle"));
        this.i = (TextView) inflate.findViewById(gbVar.l().c("message"));
        this.j = (TextView) inflate.findViewById(gbVar.l().c("hintText"));
        this.r = (EditText) inflate.findViewById(gbVar.l().c("input"));
        this.k = (Button) inflate.findViewById(gbVar.l().c("positive"));
        this.m = (Button) inflate.findViewById(gbVar.l().c("neutral"));
        this.l = (Button) inflate.findViewById(gbVar.l().c("negative"));
        this.n = inflate.findViewById(gbVar.l().c("negativeDriver"));
        this.o = inflate.findViewById(gbVar.l().c("neutralDriver"));
        View findViewById = inflate.findViewById(gbVar.l().c("inputDriver"));
        this.p = findViewById;
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(gbVar.l().c("inputLayout"));
        this.q = linearLayout;
        findViewById.setVisibility(8);
        linearLayout.setVisibility(8);
        setView(inflate);
    }

    @Override // cd.a3
    public AlertDialog a() {
        show();
        PaintDrawable paintDrawable = new PaintDrawable(0);
        paintDrawable.setCornerRadius(l(12));
        getWindow().setBackgroundDrawable(paintDrawable);
        return this;
    }

    @Override // cd.z2, cd.a3
    public void b(String str, View.OnClickListener onClickListener) {
        this.k.setText(str);
        this.k.setOnClickListener(onClickListener);
    }

    @Override // cd.a3
    public EditText c() {
        this.q.setVisibility(0);
        this.p.setVisibility(0);
        return this.r;
    }

    @Override // cd.z2, cd.a3
    public void d(String str, View.OnClickListener onClickListener) {
        if (a7.r(str)) {
            this.l.setVisibility(8);
            this.n.setVisibility(8);
        } else {
            this.l.setVisibility(0);
            this.n.setVisibility(0);
            this.l.setText(str);
            this.l.setOnClickListener(onClickListener);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface, cd.a3
    public void dismiss() {
        super.dismiss();
    }

    @Override // cd.a3
    public void e(String str) {
        this.h.setText(str);
    }

    @Override // cd.z2
    public void f(String str) {
        this.i.setText(str);
    }

    @Override // cd.z2, cd.a3
    public void g(String str, View.OnClickListener onClickListener) {
        if (a7.r(str)) {
            this.m.setVisibility(8);
            this.o.setVisibility(8);
        } else {
            this.m.setVisibility(0);
            this.o.setVisibility(0);
            this.m.setText(str);
            this.m.setOnClickListener(onClickListener);
        }
    }

    @Override // cd.a3
    public void h(String str, String str2) {
        this.r.setHint(str2);
        this.j.setText(str);
    }

    @Override // cd.a3
    public void i(String str) {
        this.k.setTextColor(Color.parseColor(str));
    }

    @Override // cd.a3
    public void j(int i) {
        Button button;
        if (i == -3) {
            button = this.m;
        } else if (i == -2) {
            button = this.l;
        } else if (i != -1) {
            return;
        } else {
            button = this.k;
        }
        button.performClick();
    }

    public final int l(int i) {
        return (int) ((this.s.getResources().getDisplayMetrics().density * i) + 0.5f);
    }

    @Override // android.app.AlertDialog, cd.a3
    public void setIcon(Drawable drawable) {
    }
}
