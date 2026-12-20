package com.cloudinject.customview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cloudinject.customview.FeatureButton;

@SuppressLint({"ClickableViewAccessibility"})
/* loaded from: classes6.dex */
public class FeatureButton extends TextView {
    public String a;

    public FeatureButton(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            animate().scaleX(0.97f).scaleY(0.97f).setDuration(100L).start();
        } else if (action == 1) {
            animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            view.performClick();
        }
        return true;
    }

    public final void b() {
        setOnTouchListener(new View.OnTouchListener() { // from class: cd.d7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean c;
                c = FeatureButton.this.c(view, motionEvent);
                return c;
            }
        });
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f});
        gradientDrawable.setColor(Color.parseColor(this.a));
        setBackgroundDrawable(gradientDrawable);
        setTextColor(Color.parseColor("#FFFFFF"));
        setGravity(17);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(0, 5, 0, 5);
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), 100);
    }

    public void setColor(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("#")) {
            return;
        }
        this.a = str;
    }

    public FeatureButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = "#008577";
        b();
    }
}
