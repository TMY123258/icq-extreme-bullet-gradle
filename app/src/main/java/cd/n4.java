package cd;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.cloudinject.customview.FeatureButton;
import com.cloudinject.customview.FeatureLinearLayout;
import com.cloudinject.feature.ann.Dex2C;

@Dex2C
/* loaded from: classes6.dex */
public class n4 extends z2 {
    public FeatureLinearLayout h;
    public TextView i;
    public TextView j;
    public TextView k;
    public View l;
    public Context m;
    public FeatureButton n;
    public FeatureButton o;
    public FeatureButton p;
    public View q;
    public ImageView r;
    public TextView s;
    public String t;

    public n4(Context context) {
        this(context, null);
    }

    @Override // cd.z2, cd.a3
    public void b(String str, View.OnClickListener onClickListener) {
        FeatureButton featureButton = this.n;
        if (featureButton == null) {
            return;
        }
        featureButton.setVisibility(0);
        this.n.setText(str);
        this.n.setOnClickListener(onClickListener);
    }

    @Override // cd.z2, cd.a3
    public void d(String str, View.OnClickListener onClickListener) {
        FeatureButton featureButton = this.o;
        if (featureButton == null) {
            return;
        }
        featureButton.setVisibility(0);
        this.o.setText(str);
        this.o.setOnClickListener(onClickListener);
    }

    @Override // cd.z2
    public void f(String str) {
        TextView textView = this.i;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // cd.z2, cd.a3
    public void g(String str, View.OnClickListener onClickListener) {
        FeatureButton featureButton = this.p;
        if (featureButton == null) {
            return;
        }
        featureButton.setVisibility(0);
        this.p.setText(str);
        this.p.setOnClickListener(onClickListener);
    }

    public final void l() {
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        gb b = mf.a().b(kf.a);
        View inflate = LayoutInflater.from(b.i()).inflate(b.l().d("cloudinject_common_dialog"), (ViewGroup) null, false);
        this.l = inflate;
        this.j = (TextView) inflate.findViewById(b.l().c("tv_name"));
        this.k = (TextView) this.l.findViewById(b.l().c("tv_title"));
        this.i = (TextView) this.l.findViewById(b.l().c("tv_message"));
        this.n = (FeatureButton) this.l.findViewById(b.l().c("btn_extra_0"));
        this.o = (FeatureButton) this.l.findViewById(b.l().c("btn_extra_1"));
        this.p = (FeatureButton) this.l.findViewById(b.l().c("btn_extra_2"));
        this.h = (FeatureLinearLayout) this.l.findViewById(b.l().c("root_linear"));
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        this.p.setVisibility(8);
        this.n.setColor(this.t);
        this.o.setColor(this.t);
        this.p.setColor(this.t);
        this.h.setColor(this.t);
        this.r = (ImageView) this.l.findViewById(b.l().c("icon"));
        TextView textView = (TextView) this.l.findViewById(b.l().c("tv_desc"));
        this.s = textView;
        textView.setText(yo.e(this.m));
        this.j.setText(yo.h(this.m));
        Drawable c = yo.c(this.m);
        if (c != null) {
            this.r.setImageDrawable(c);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f});
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        this.h.setBackground(gradientDrawable);
    }

    public void m(String str) {
        this.t = str;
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
        this.q = view;
    }

    @Override // cd.z2, android.app.Dialog
    public void show() {
        View view = this.q;
        if (view == null) {
            super.setView(this.l);
        } else {
            super.setView(view);
        }
        super.show();
    }

    public n4(Context context, String str) {
        super(context);
        this.t = str;
        this.m = context;
        l();
    }
}
