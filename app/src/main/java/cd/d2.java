package cd;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.v4.graphics.drawable.DrawableCompat;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.widget.SeekBar;
import cd.lh;

/* loaded from: classes6.dex */
public class d2 extends b2 {
    public final SeekBar d;
    public Drawable e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public boolean h;
    public boolean i;

    public d2(SeekBar seekBar) {
        super(seekBar);
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = false;
        this.d = seekBar;
    }

    @Override // cd.b2
    public void c(AttributeSet attributeSet, int i) {
        super.c(attributeSet, i);
        bo F = bo.F(this.d.getContext(), attributeSet, lh.l.AppCompatSeekBar, i, 0);
        Drawable i2 = F.i(lh.l.AppCompatSeekBar_android_thumb);
        if (i2 != null) {
            this.d.setThumb(i2);
        }
        m(F.h(lh.l.AppCompatSeekBar_tickMark));
        int i3 = lh.l.AppCompatSeekBar_tickMarkTintMode;
        if (F.B(i3)) {
            this.g = m6.e(F.o(i3, -1), this.g);
            this.i = true;
        }
        int i4 = lh.l.AppCompatSeekBar_tickMarkTint;
        if (F.B(i4)) {
            this.f = F.d(i4);
            this.h = true;
        }
        F.H();
        f();
    }

    public final void f() {
        Drawable drawable = this.e;
        if (drawable != null) {
            if (this.h || this.i) {
                Drawable wrap = DrawableCompat.wrap(drawable.mutate());
                this.e = wrap;
                if (this.h) {
                    DrawableCompat.setTintList(wrap, this.f);
                }
                if (this.i) {
                    DrawableCompat.setTintMode(this.e, this.g);
                }
                if (this.e.isStateful()) {
                    this.e.setState(this.d.getDrawableState());
                }
            }
        }
    }

    public void g(Canvas canvas) {
        if (this.e != null) {
            int max = this.d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.e.getIntrinsicWidth();
                int intrinsicHeight = this.e.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.e.setBounds(-i, -i2, i, i2);
                float width = ((this.d.getWidth() - this.d.getPaddingLeft()) - this.d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.d.getPaddingLeft(), this.d.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    public void h() {
        Drawable drawable = this.e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.d.getDrawableState())) {
            this.d.invalidateDrawable(drawable);
        }
    }

    @ge
    public Drawable i() {
        return this.e;
    }

    @ge
    public ColorStateList j() {
        return this.f;
    }

    @ge
    public PorterDuff.Mode k() {
        return this.g;
    }

    public void l() {
        Drawable drawable = this.e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public void m(@ge Drawable drawable) {
        Drawable drawable2 = this.e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.d);
            DrawableCompat.setLayoutDirection(drawable, ViewCompat.getLayoutDirection(this.d));
            if (drawable.isStateful()) {
                drawable.setState(this.d.getDrawableState());
            }
            f();
        }
        this.d.invalidate();
    }

    public void n(@ge ColorStateList colorStateList) {
        this.f = colorStateList;
        this.h = true;
        f();
    }

    public void o(@ge PorterDuff.Mode mode) {
        this.g = mode;
        this.i = true;
        f();
    }
}
