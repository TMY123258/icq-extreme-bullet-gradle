package cd;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.annotation.RestrictTo;
import android.support.v4.graphics.drawable.DrawableCompat;
import cd.lh;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes6.dex */
public class o6 extends Drawable {
    public static final int m = 0;
    public static final int n = 1;
    public static final int o = 2;
    public static final int p = 3;
    public static final float q = (float) Math.toRadians(45.0d);
    public final Paint a;
    public float b;
    public float c;
    public float d;
    public float e;
    public boolean f;
    public final Path g;
    public final int h;
    public boolean i;
    public float j;
    public float k;
    public int l;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public o6(Context context) {
        Paint paint = new Paint();
        this.a = paint;
        this.g = new Path();
        this.i = false;
        this.l = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, lh.l.DrawerArrowToggle, lh.b.drawerArrowStyle, lh.k.Base_Widget_AppCompat_DrawerArrowToggle);
        p(obtainStyledAttributes.getColor(lh.l.DrawerArrowToggle_color, 0));
        o(obtainStyledAttributes.getDimension(lh.l.DrawerArrowToggle_thickness, 0.0f));
        t(obtainStyledAttributes.getBoolean(lh.l.DrawerArrowToggle_spinBars, true));
        r(Math.round(obtainStyledAttributes.getDimension(lh.l.DrawerArrowToggle_gapBetweenBars, 0.0f)));
        this.h = obtainStyledAttributes.getDimensionPixelSize(lh.l.DrawerArrowToggle_drawableSize, 0);
        this.c = Math.round(obtainStyledAttributes.getDimension(lh.l.DrawerArrowToggle_barLength, 0.0f));
        this.b = Math.round(obtainStyledAttributes.getDimension(lh.l.DrawerArrowToggle_arrowHeadLength, 0.0f));
        this.d = obtainStyledAttributes.getDimension(lh.l.DrawerArrowToggle_arrowShaftLength, 0.0f);
        obtainStyledAttributes.recycle();
    }

    public static float k(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    public float a() {
        return this.b;
    }

    public float b() {
        return this.d;
    }

    public float c() {
        return this.c;
    }

    public float d() {
        return this.a.getStrokeWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = this.l;
        boolean z = false;
        if (i != 0 && (i == 1 || (i == 3 ? DrawableCompat.getLayoutDirection(this) == 0 : DrawableCompat.getLayoutDirection(this) == 1))) {
            z = true;
        }
        float f = this.b;
        float k = k(this.c, (float) Math.sqrt(f * f * 2.0f), this.j);
        float k2 = k(this.c, this.d, this.j);
        float round = Math.round(k(0.0f, this.k, this.j));
        float k3 = k(0.0f, q, this.j);
        float k4 = k(z ? 0.0f : -180.0f, z ? 180.0f : 0.0f, this.j);
        double d = k;
        double d2 = k3;
        boolean z2 = z;
        float round2 = Math.round(Math.cos(d2) * d);
        float round3 = Math.round(d * Math.sin(d2));
        this.g.rewind();
        float k5 = k(this.e + this.a.getStrokeWidth(), -this.k, this.j);
        float f2 = (-k2) / 2.0f;
        this.g.moveTo(f2 + round, 0.0f);
        this.g.rLineTo(k2 - (round * 2.0f), 0.0f);
        this.g.moveTo(f2, k5);
        this.g.rLineTo(round2, round3);
        this.g.moveTo(f2, -k5);
        this.g.rLineTo(round2, -round3);
        this.g.close();
        canvas.save();
        float strokeWidth = this.a.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (height - (2.0f * r5))) / 4) * 2) + (strokeWidth * 1.5f) + this.e);
        if (this.f) {
            canvas.rotate(k4 * (this.i ^ z2 ? -1 : 1));
        } else if (z2) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.g, this.a);
        canvas.restore();
    }

    @d4
    public int e() {
        return this.a.getColor();
    }

    public int f() {
        return this.l;
    }

    public float g() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final Paint h() {
        return this.a;
    }

    @n7(from = 0.0d, to = 1.0d)
    public float i() {
        return this.j;
    }

    public boolean j() {
        return this.f;
    }

    public void l(float f) {
        if (this.b != f) {
            this.b = f;
            invalidateSelf();
        }
    }

    public void m(float f) {
        if (this.d != f) {
            this.d = f;
            invalidateSelf();
        }
    }

    public void n(float f) {
        if (this.c != f) {
            this.c = f;
            invalidateSelf();
        }
    }

    public void o(float f) {
        if (this.a.getStrokeWidth() != f) {
            this.a.setStrokeWidth(f);
            this.k = (float) ((f / 2.0f) * Math.cos(q));
            invalidateSelf();
        }
    }

    public void p(@d4 int i) {
        if (i != this.a.getColor()) {
            this.a.setColor(i);
            invalidateSelf();
        }
    }

    public void q(int i) {
        if (i != this.l) {
            this.l = i;
            invalidateSelf();
        }
    }

    public void r(float f) {
        if (f != this.e) {
            this.e = f;
            invalidateSelf();
        }
    }

    public void s(@n7(from = 0.0d, to = 1.0d) float f) {
        if (this.j != f) {
            this.j = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.a.getAlpha()) {
            this.a.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void t(boolean z) {
        if (this.f != z) {
            this.f = z;
            invalidateSelf();
        }
    }

    public void u(boolean z) {
        if (this.i != z) {
            this.i = z;
            invalidateSelf();
        }
    }
}
