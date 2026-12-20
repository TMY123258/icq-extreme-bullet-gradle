package cd;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.cloudinject.customview.FeatureButton;
import com.cloudinject.customview.FeatureLinearLayout;

/* loaded from: classes6.dex */
public class o4 extends z2 implements a3 {
    public TextView h;
    public EditText i;
    public ImageView j;
    public TextView k;
    public FeatureButton l;
    public FeatureButton m;
    public FeatureButton n;
    public FeatureLinearLayout o;

    public o4(Context context, gb gbVar) {
        super(context);
        View inflate = LayoutInflater.from(gbVar.i()).inflate(gbVar.l().d("cloudinject_input_common"), (ViewGroup) null, false);
        this.k = (TextView) inflate.findViewById(gbVar.l().c("tv_name"));
        this.h = (TextView) inflate.findViewById(gbVar.l().c("tv_message"));
        this.i = (EditText) inflate.findViewById(gbVar.l().c("edit_key"));
        this.l = (FeatureButton) inflate.findViewById(gbVar.l().c("btn_submit"));
        this.m = (FeatureButton) inflate.findViewById(gbVar.l().c("btn_extra_1"));
        this.n = (FeatureButton) inflate.findViewById(gbVar.l().c("btn_extra_2"));
        this.o = (FeatureLinearLayout) inflate.findViewById(gbVar.l().c("root_linear"));
        this.j = (ImageView) inflate.findViewById(gbVar.l().c("icon"));
        ((TextView) inflate.findViewById(gbVar.l().c("tv_desc"))).setText(yo.e(context));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f});
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        this.o.setBackground(gradientDrawable);
        this.i.setVisibility(8);
        setView(inflate);
    }

    @Override // cd.a3
    public AlertDialog a() {
        show();
        return this;
    }

    @Override // cd.z2, cd.a3
    public void b(String str, View.OnClickListener onClickListener) {
        this.l.setText(str);
        this.l.setOnClickListener(onClickListener);
    }

    @Override // cd.a3
    public EditText c() {
        this.i.setVisibility(0);
        return this.i;
    }

    @Override // cd.z2, cd.a3
    public void d(String str, View.OnClickListener onClickListener) {
        if (a7.c0(str)) {
            this.n.setVisibility(0);
            this.n.setText(str);
        } else {
            this.n.setVisibility(8);
        }
        this.n.setOnClickListener(onClickListener);
    }

    @Override // cd.a3
    public void e(String str) {
        this.k.setText(str);
    }

    @Override // cd.z2
    public void f(String str) {
        this.h.setText(str);
    }

    @Override // cd.z2, cd.a3
    public void g(String str, View.OnClickListener onClickListener) {
        if (a7.c0(str)) {
            this.m.setVisibility(0);
            this.m.setText(str);
        } else {
            this.m.setVisibility(8);
        }
        this.m.setOnClickListener(onClickListener);
    }

    @Override // cd.a3
    public void h(String str, String str2) {
        this.i.setHint(str2);
    }

    @Override // cd.a3
    public void i(String str) {
        this.l.setColor(str);
        this.m.setColor(str);
        this.n.setColor(str);
        this.o.setColor(str);
    }

    @Override // cd.a3
    public void j(int i) {
        FeatureButton featureButton;
        if (i == -3) {
            featureButton = this.m;
        } else if (i == -2) {
            featureButton = this.n;
        } else if (i != -1) {
            return;
        } else {
            featureButton = this.l;
        }
        featureButton.performClick();
    }

    @Override // android.app.AlertDialog, cd.a3
    public void setIcon(Drawable drawable) {
        this.j.setImageDrawable(drawable);
    }
}
