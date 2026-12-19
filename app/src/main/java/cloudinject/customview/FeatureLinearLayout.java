package com.cloudinject.customview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* loaded from: classes6.dex */
public class FeatureLinearLayout extends LinearLayout {
    public PaintFlagsDrawFilter a;
    public Paint b;
    public Paint c;
    public Paint d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public String k;
    public Context l;

    public FeatureLinearLayout(Context context) {
        this(context, null);
    }

    public void a() {
        if (TextUtils.isEmpty(this.k) || "null".equals(this.k)) {
            this.k = "00c783";
        }
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        this.b.setStyle(Paint.Style.FILL);
        this.b.setColor(Color.parseColor("#1d" + this.k));
        Paint paint2 = new Paint();
        this.c = paint2;
        paint2.setAntiAlias(true);
        this.c.setStyle(Paint.Style.FILL);
        this.c.setColor(Color.parseColor("#14" + this.k));
        Paint paint3 = new Paint();
        this.d = paint3;
        paint3.setAntiAlias(true);
        this.d.setStyle(Paint.Style.FILL);
        this.d.setColor(Color.parseColor("#0d" + this.k));
        this.a = new PaintFlagsDrawFilter(0, 3);
    }

    public String getColor() {
        return this.k;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.setDrawFilter(this.a);
        for (int i = 0; i < getWidth(); i++) {
            double d = i;
            float f = i;
            canvas.drawLine(f, 0.0f, f, (float) ((Math.sin(((3.141592653589793d / getWidth()) * d) + this.e) * 20.0d) + 80.0d), this.b);
            canvas.drawLine(f, 0.0f, f, (float) ((Math.sin(((6.283185307179586d / getWidth()) * d) + this.f) * 30.0d) + 80.0d), this.c);
            canvas.drawLine(f, 0.0f, f, (float) ((Math.sin(((6.283185307179586d / getWidth()) * d) + this.g) * 30.0d) + 80.0d), this.d);
        }
        if (this.e > Float.MAX_VALUE) {
            this.e = 0.0f;
        }
        this.e += this.h;
        if (this.f > Float.MAX_VALUE) {
            this.f = 0.0f;
        }
        this.f += this.i;
        if (this.g > Float.MAX_VALUE) {
            this.g = 0.0f;
        }
        this.g += this.j;
        postInvalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), getMeasuredHeight());
    }

    public void setColor(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("#")) {
            return;
        }
        String replace = str.replace("#", "");
        if (replace.length() > 6) {
            replace = replace.substring(replace.length() - 6, replace.length());
        }
        this.k = replace;
        a();
    }

    public FeatureLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = 0.0f;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = 0.03f;
        this.i = 0.05f;
        this.j = 0.02f;
        this.k = "00c783";
        this.l = context;
        a();
    }
}
