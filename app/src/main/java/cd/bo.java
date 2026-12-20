package cd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.annotation.RestrictTo;
import android.support.v4.content.res.ResourcesCompat;
import android.util.AttributeSet;
import android.util.TypedValue;
/* loaded from: classes6.dex */
public class bo {
    public final Context a;
    public final TypedArray b;
    public TypedValue c;

    public bo(Context context, TypedArray typedArray) {
        this.a = context;
        this.b = typedArray;
    }

    public static bo D(Context context, int i, int[] iArr) {
        return new bo(context, context.obtainStyledAttributes(i, iArr));
    }

    public static bo E(Context context, AttributeSet attributeSet, int[] iArr) {
        return new bo(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static bo F(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new bo(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public boolean A(int i, TypedValue typedValue) {
        return this.b.getValue(i, typedValue);
    }

    public boolean B(int i) {
        return this.b.hasValue(i);
    }

    public int C() {
        return this.b.length();
    }

    public TypedValue G(int i) {
        return this.b.peekValue(i);
    }

    public void H() {
        this.b.recycle();
    }

    public boolean a(int i, boolean z) {
        return this.b.getBoolean(i, z);
    }

    @bj(21)
    public int b() {
        return this.b.getChangingConfigurations();
    }

    public int c(int i, int i2) {
        return this.b.getColor(i, i2);
    }

    public ColorStateList d(int i) {
        int resourceId;
        ColorStateList c;
        return (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0 || (c = c2.c(this.a, resourceId)) == null) ? this.b.getColorStateList(i) : c;
    }

    public float e(int i, float f) {
        return this.b.getDimension(i, f);
    }

    public int f(int i, int i2) {
        return this.b.getDimensionPixelOffset(i, i2);
    }

    public int g(int i, int i2) {
        return this.b.getDimensionPixelSize(i, i2);
    }

    public Drawable h(int i) {
        int resourceId;
        return (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0) ? this.b.getDrawable(i) : c2.d(this.a, resourceId);
    }

    public Drawable i(int i) {
        int resourceId;
        if (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return y1.n().q(this.a, resourceId, true);
    }

    public float j(int i, float f) {
        return this.b.getFloat(i, f);
    }

    @ge
    public Typeface k(@om int i, int i2, @ge ResourcesCompat.FontCallback fontCallback) {
        int resourceId = this.b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.c == null) {
            this.c = new TypedValue();
        }
        return ResourcesCompat.getFont(this.a, resourceId, this.c, i2, fontCallback);
    }

    public float l(int i, int i2, int i3, float f) {
        return this.b.getFraction(i, i2, i3, f);
    }

    public int m(int i) {
        return this.b.getIndex(i);
    }

    public int n() {
        return this.b.getIndexCount();
    }

    public int o(int i, int i2) {
        return this.b.getInt(i, i2);
    }

    public int p(int i, int i2) {
        return this.b.getInteger(i, i2);
    }

    public int q(int i, int i2) {
        return this.b.getLayoutDimension(i, i2);
    }

    public int r(int i, String str) {
        return this.b.getLayoutDimension(i, str);
    }

    public String s(int i) {
        return this.b.getNonResourceString(i);
    }

    public String t() {
        return this.b.getPositionDescription();
    }

    public int u(int i, int i2) {
        return this.b.getResourceId(i, i2);
    }

    public Resources v() {
        return this.b.getResources();
    }

    public String w(int i) {
        return this.b.getString(i);
    }

    public CharSequence x(int i) {
        return this.b.getText(i);
    }

    public CharSequence[] y(int i) {
        return this.b.getTextArray(i);
    }

    public int z(int i) {
        return this.b.getType(i);
    }
}
