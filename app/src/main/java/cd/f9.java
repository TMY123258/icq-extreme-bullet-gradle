package cd;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cloudinject.feature.ann.Dex2C;

@Dex2C
/* loaded from: classes6.dex */
public class f9 extends z2 {
    public LinearLayout h;
    public boolean i;
    public TextView j;
    public TextView k;
    public View l;
    public View m;
    public View n;
    public Context o;
    public TextView p;
    public TextView q;
    public TextView r;
    public View s;

    public f9(Context context) {
        this(context, true);
    }

    @Override // cd.z2, cd.a3
    public void b(String str, View.OnClickListener onClickListener) {
        TextView textView = this.p;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        this.p.setText(str);
        this.p.setOnClickListener(onClickListener);
    }

    @Override // cd.z2, cd.a3
    public void d(String str, View.OnClickListener onClickListener) {
        if (this.q == null) {
            return;
        }
        if (this.p.getVisibility() == 0) {
            this.m.setVisibility(0);
        } else {
            this.m.setVisibility(8);
        }
        if (this.r.getVisibility() == 0) {
            this.n.setVisibility(0);
        } else {
            this.n.setVisibility(8);
        }
        this.q.setVisibility(0);
        this.q.setText(str);
        this.q.setOnClickListener(onClickListener);
    }

    @Override // cd.z2
    public void f(String str) {
        TextView textView = this.j;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // cd.z2, cd.a3
    public void g(String str, View.OnClickListener onClickListener) {
        if (this.r == null) {
            return;
        }
        if (this.p.getVisibility() == 0) {
            this.m.setVisibility(0);
        } else {
            this.m.setVisibility(8);
        }
        if (this.q.getVisibility() == 0) {
            this.n.setVisibility(0);
        } else {
            this.n.setVisibility(8);
        }
        this.r.setVisibility(0);
        this.r.setText(str);
        this.r.setOnClickListener(onClickListener);
    }

    public final void l() {
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        gb b = mf.a().b(kf.a);
        View inflate = LayoutInflater.from(b.i()).inflate(b.l().d("cloudinject_ios_dialog"), (ViewGroup) null, false);
        this.l = inflate;
        this.k = (TextView) inflate.findViewById(b.l().c("tv_title"));
        this.j = (TextView) this.l.findViewById(b.l().c("tv_message"));
        this.p = (TextView) this.l.findViewById(b.l().c("btn_extra_0"));
        this.q = (TextView) this.l.findViewById(b.l().c("btn_extra_1"));
        this.r = (TextView) this.l.findViewById(b.l().c("btn_extra_2"));
        this.h = (LinearLayout) this.l.findViewById(b.l().c("root_linear"));
        this.m = this.l.findViewById(b.l().c("sp_0"));
        this.n = this.l.findViewById(b.l().c("sp_1"));
        this.m.setVisibility(8);
        this.n.setVisibility(8);
        this.p.setVisibility(8);
        this.q.setVisibility(8);
        this.r.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f, 30.0f});
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        this.h.setBackground(gradientDrawable);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.app.AlertDialog
    public void setView(View view) {
        this.s = view;
    }

    @Override // cd.z2, android.app.Dialog
    public void show() {
        View view = this.s;
        if (view == null) {
            super.setView(this.l);
        } else {
            super.setView(view);
        }
        super.show();
    }

    public f9(Context context, boolean z) {
        super(context);
        this.i = z;
        this.o = context;
        l();
    }
}
