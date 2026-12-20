package cd;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.v4.widget.ImageViewCompat;
import android.util.AttributeSet;
import android.widget.ImageView;
import cd.lh;
/* loaded from: classes6.dex */
public class a2 {
    public final ImageView a;
    public zn b;
    public zn c;
    public zn d;

    public a2(ImageView imageView) {
        this.a = imageView;
    }

    public final boolean a(@dd Drawable drawable) {
        if (this.d == null) {
            this.d = new zn();
        }
        zn znVar = this.d;
        znVar.a();
        ColorStateList imageTintList = ImageViewCompat.getImageTintList(this.a);
        if (imageTintList != null) {
            znVar.d = true;
            znVar.a = imageTintList;
        }
        PorterDuff.Mode imageTintMode = ImageViewCompat.getImageTintMode(this.a);
        if (imageTintMode != null) {
            znVar.c = true;
            znVar.b = imageTintMode;
        }
        if (!znVar.d && !znVar.c) {
            return false;
        }
        y1.D(drawable, znVar, this.a.getDrawableState());
        return true;
    }

    public void b() {
        Drawable drawable = this.a.getDrawable();
        if (drawable != null) {
            m6.b(drawable);
        }
        if (drawable != null) {
            if (k() && a(drawable)) {
                return;
            }
            zn znVar = this.c;
            if (znVar != null) {
                y1.D(drawable, znVar, this.a.getDrawableState());
                return;
            }
            zn znVar2 = this.b;
            if (znVar2 != null) {
                y1.D(drawable, znVar2, this.a.getDrawableState());
            }
        }
    }

    public ColorStateList c() {
        zn znVar = this.c;
        if (znVar != null) {
            return znVar.a;
        }
        return null;
    }

    public PorterDuff.Mode d() {
        zn znVar = this.c;
        if (znVar != null) {
            return znVar.b;
        }
        return null;
    }

    public boolean e() {
        return !(this.a.getBackground() instanceof RippleDrawable);
    }

    public void f(AttributeSet attributeSet, int i) {
        int u;
        bo F = bo.F(this.a.getContext(), attributeSet, lh.l.AppCompatImageView, i, 0);
        try {
            Drawable drawable = this.a.getDrawable();
            if (drawable == null && (u = F.u(lh.l.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = c2.d(this.a.getContext(), u)) != null) {
                this.a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                m6.b(drawable);
            }
            int i2 = lh.l.AppCompatImageView_tint;
            if (F.B(i2)) {
                ImageViewCompat.setImageTintList(this.a, F.d(i2));
            }
            int i3 = lh.l.AppCompatImageView_tintMode;
            if (F.B(i3)) {
                ImageViewCompat.setImageTintMode(this.a, m6.e(F.o(i3, -1), null));
            }
        } finally {
            F.H();
        }
    }

    public void g(int i) {
        if (i != 0) {
            Drawable d = c2.d(this.a.getContext(), i);
            if (d != null) {
                m6.b(d);
            }
            this.a.setImageDrawable(d);
        } else {
            this.a.setImageDrawable(null);
        }
        b();
    }

    public void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.b == null) {
                this.b = new zn();
            }
            zn znVar = this.b;
            znVar.a = colorStateList;
            znVar.d = true;
        } else {
            this.b = null;
        }
        b();
    }

    public void i(ColorStateList colorStateList) {
        if (this.c == null) {
            this.c = new zn();
        }
        zn znVar = this.c;
        znVar.a = colorStateList;
        znVar.d = true;
        b();
    }

    public void j(PorterDuff.Mode mode) {
        if (this.c == null) {
            this.c = new zn();
        }
        zn znVar = this.c;
        znVar.b = mode;
        znVar.c = true;
        b();
    }

    public final boolean k() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.b != null : i == 21;
    }
}
