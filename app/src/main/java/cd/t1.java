package cd;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import cd.lh;

/* loaded from: classes6.dex */
public class t1 {
    public final View a;
    public zn d;
    public zn e;
    public zn f;
    public int c = -1;
    public final y1 b = y1.n();

    public t1(View view) {
        this.a = view;
    }

    public final boolean a(@dd Drawable drawable) {
        if (this.f == null) {
            this.f = new zn();
        }
        zn znVar = this.f;
        znVar.a();
        ColorStateList backgroundTintList = ViewCompat.getBackgroundTintList(this.a);
        if (backgroundTintList != null) {
            znVar.d = true;
            znVar.a = backgroundTintList;
        }
        PorterDuff.Mode backgroundTintMode = ViewCompat.getBackgroundTintMode(this.a);
        if (backgroundTintMode != null) {
            znVar.c = true;
            znVar.b = backgroundTintMode;
        }
        if (!znVar.d && !znVar.c) {
            return false;
        }
        y1.D(drawable, znVar, this.a.getDrawableState());
        return true;
    }

    public void b() {
        Drawable background = this.a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            zn znVar = this.e;
            if (znVar != null) {
                y1.D(background, znVar, this.a.getDrawableState());
                return;
            }
            zn znVar2 = this.d;
            if (znVar2 != null) {
                y1.D(background, znVar2, this.a.getDrawableState());
            }
        }
    }

    public ColorStateList c() {
        zn znVar = this.e;
        if (znVar != null) {
            return znVar.a;
        }
        return null;
    }

    public PorterDuff.Mode d() {
        zn znVar = this.e;
        if (znVar != null) {
            return znVar.b;
        }
        return null;
    }

    public void e(AttributeSet attributeSet, int i) {
        bo F = bo.F(this.a.getContext(), attributeSet, lh.l.ViewBackgroundHelper, i, 0);
        try {
            int i2 = lh.l.ViewBackgroundHelper_android_background;
            if (F.B(i2)) {
                this.c = F.u(i2, -1);
                ColorStateList s = this.b.s(this.a.getContext(), this.c);
                if (s != null) {
                    h(s);
                }
            }
            int i3 = lh.l.ViewBackgroundHelper_backgroundTint;
            if (F.B(i3)) {
                ViewCompat.setBackgroundTintList(this.a, F.d(i3));
            }
            int i4 = lh.l.ViewBackgroundHelper_backgroundTintMode;
            if (F.B(i4)) {
                ViewCompat.setBackgroundTintMode(this.a, m6.e(F.o(i4, -1), null));
            }
        } finally {
            F.H();
        }
    }

    public void f(Drawable drawable) {
        this.c = -1;
        h(null);
        b();
    }

    public void g(int i) {
        this.c = i;
        y1 y1Var = this.b;
        h(y1Var != null ? y1Var.s(this.a.getContext(), i) : null);
        b();
    }

    public void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.d == null) {
                this.d = new zn();
            }
            zn znVar = this.d;
            znVar.a = colorStateList;
            znVar.d = true;
        } else {
            this.d = null;
        }
        b();
    }

    public void i(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new zn();
        }
        zn znVar = this.e;
        znVar.a = colorStateList;
        znVar.d = true;
        b();
    }

    public void j(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new zn();
        }
        zn znVar = this.e;
        znVar.b = mode;
        znVar.c = true;
        b();
    }

    public final boolean k() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.d != null : i == 21;
    }
}
