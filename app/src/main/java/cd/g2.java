package cd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.v4.content.res.ResourcesCompat;
import android.support.v4.widget.AutoSizeableTextView;
import android.widget.TextView;
import cd.lh;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class g2 {
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 3;
    public final TextView a;
    public zn b;
    public zn c;
    public zn d;
    public zn e;
    public zn f;
    public zn g;

    @dd
    public final l2 h;
    public int i = 0;
    public Typeface j;
    public boolean k;

    public class a extends ResourcesCompat.FontCallback {
        public final /* synthetic */ WeakReference a;

        public a(WeakReference weakReference) {
            this.a = weakReference;
        }

        public void onFontRetrievalFailed(int i) {
        }

        public void onFontRetrieved(@dd Typeface typeface) {
            g2.this.l(this.a, typeface);
        }
    }

    public g2(TextView textView) {
        this.a = textView;
        this.h = new l2(textView);
    }

    public static zn d(Context context, y1 y1Var, int i) {
        ColorStateList s = y1Var.s(context, i);
        if (s == null) {
            return null;
        }
        zn znVar = new zn();
        znVar.d = true;
        znVar.a = s;
        return znVar;
    }

    public final void a(Drawable drawable, zn znVar) {
        if (drawable == null || znVar == null) {
            return;
        }
        y1.D(drawable, znVar, this.a.getDrawableState());
    }

    public void b() {
        if (this.b != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = this.a.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }
    public void c() {
        this.h.a();
    }

    public int e() {
        return this.h.g();
    }

    public int f() {
        return this.h.h();
    }

    public int g() {
        return this.h.i();
    }

    public int[] h() {
        return this.h.j();
    }

    public int i() {
        return this.h.k();
    }
    public boolean j() {
        return this.h.n();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00e5  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k(android.util.AttributeSet r19, int r20) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.g2.k(android.util.AttributeSet, int):void");
    }

    public void l(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.k) {
            this.j = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                textView.setTypeface(typeface, this.i);
            }
        }
    }
    public void m(boolean z, int i, int i2, int i3, int i4) {
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            return;
        }
        c();
    }

    public void n(Context context, int i) {
        ColorStateList d;
        bo D = bo.D(context, i, lh.l.TextAppearance);
        int i2 = lh.l.TextAppearance_textAllCaps;
        if (D.B(i2)) {
            o(D.a(i2, false));
        }
        if (Build.VERSION.SDK_INT < 23) {
            int i3 = lh.l.TextAppearance_android_textColor;
            if (D.B(i3) && (d = D.d(i3)) != null) {
                this.a.setTextColor(d);
            }
        }
        int i4 = lh.l.TextAppearance_android_textSize;
        if (D.B(i4) && D.g(i4, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        u(context, D);
        D.H();
        Typeface typeface = this.j;
        if (typeface != null) {
            this.a.setTypeface(typeface, this.i);
        }
    }

    public void o(boolean z) {
        this.a.setAllCaps(z);
    }

    public void p(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.h.p(i, i2, i3, i4);
    }

    public void q(@dd int[] iArr, int i) throws IllegalArgumentException {
        this.h.q(iArr, i);
    }

    public void r(int i) {
        this.h.r(i);
    }
    public void s(int i, float f) {
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE || j()) {
            return;
        }
        t(i, f);
    }

    public final void t(int i, float f) {
        this.h.t(i, f);
    }

    public final void u(Context context, bo boVar) {
        String w;
        this.i = boVar.o(lh.l.TextAppearance_android_textStyle, this.i);
        int i = lh.l.TextAppearance_android_fontFamily;
        if (boVar.B(i) || boVar.B(lh.l.TextAppearance_fontFamily)) {
            this.j = null;
            int i2 = lh.l.TextAppearance_fontFamily;
            if (boVar.B(i2)) {
                i = i2;
            }
            if (!context.isRestricted()) {
                try {
                    Typeface k = boVar.k(i, this.i, new a(new WeakReference(this.a)));
                    this.j = k;
                    this.k = k == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.j != null || (w = boVar.w(i)) == null) {
                return;
            }
            this.j = Typeface.create(w, this.i);
            return;
        }
        int i3 = lh.l.TextAppearance_android_typeface;
        if (boVar.B(i3)) {
            this.k = false;
            int o = boVar.o(i3, 1);
            if (o == 1) {
                this.j = Typeface.SANS_SERIF;
            } else if (o == 2) {
                this.j = Typeface.SERIF;
            } else {
                if (o != 3) {
                    return;
                }
                this.j = Typeface.MONOSPACE;
            }
        }
    }
}
