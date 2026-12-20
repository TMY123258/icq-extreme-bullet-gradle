package cd;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.annotation.RestrictTo;
import android.support.v4.content.res.TypedArrayUtils;
import android.util.AttributeSet;
import android.util.StateSet;
import cd.h6;
import cd.lh;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes6.dex */
public class fm extends h6 {
    public static final String s = "StateListDrawable";
    public static final boolean t = false;
    public a q;
    public boolean r;

    public static class a extends h6.c {
        public int[][] J;

        public a(a aVar, fm fmVar, Resources resources) {
            super(aVar, fmVar, resources);
            if (aVar != null) {
                this.J = aVar.J;
            } else {
                this.J = new int[g()][];
            }
        }

        public int D(int[] iArr, Drawable drawable) {
            int a = a(drawable);
            this.J[a] = iArr;
            return a;
        }

        public int E(int[] iArr) {
            int[][] iArr2 = this.J;
            int i = i();
            for (int i2 = 0; i2 < i; i2++) {
                if (StateSet.stateSetMatches(iArr2[i2], iArr)) {
                    return i2;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @dd
        public Drawable newDrawable() {
            return new fm(this, null);
        }

        @Override // cd.h6.c
        public void r(int i, int i2) {
            super.r(i, i2);
            int[][] iArr = new int[i2][];
            System.arraycopy(this.J, 0, iArr, 0, i);
            this.J = iArr;
        }

        @Override // cd.h6.c
        public void v() {
            int[][] iArr = this.J;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.J[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.J = iArr2;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @dd
        public Drawable newDrawable(Resources resources) {
            return new fm(this, resources);
        }
    }

    public fm() {
        this(null, null);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    @bj(21)
    public void applyTheme(@dd Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // cd.h6
    public void b() {
        super.b();
        this.r = false;
    }

    @Override // cd.h6
    public void i(@dd h6.c cVar) {
        super.i(cVar);
        if (cVar instanceof a) {
            this.q = (a) cVar;
        }
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    @dd
    public Drawable mutate() {
        if (!this.r && super.mutate() == this) {
            this.q.v();
            this.r = true;
        }
        return this;
    }

    public void n(int[] iArr, Drawable drawable) {
        if (drawable != null) {
            this.q.D(iArr, drawable);
            onStateChange(getState());
        }
    }

    @Override // cd.h6
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public a c() {
        return new a(this.q, this, null);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int E = this.q.E(iArr);
        if (E < 0) {
            E = this.q.E(StateSet.WILD_CARD);
        }
        return h(E) || onStateChange;
    }

    public int[] p(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i = 0;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i2);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i3 = i + 1;
                if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i] = attributeNameResource;
                i = i3;
            }
        }
        return StateSet.trimStateSet(iArr, i);
    }

    public int q() {
        return this.q.i();
    }

    public Drawable r(int i) {
        return this.q.h(i);
    }

    public int s(int[] iArr) {
        return this.q.E(iArr);
    }

    public a t() {
        return this.q;
    }

    public int[] u(int i) {
        return this.q.J[i];
    }

    public void v(@dd Context context, @dd Resources resources, @dd XmlPullParser xmlPullParser, @dd AttributeSet attributeSet, @ge Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, lh.l.StateListDrawable);
        setVisible(obtainAttributes.getBoolean(lh.l.StateListDrawable_android_visible, true), true);
        x(obtainAttributes);
        m(resources);
        obtainAttributes.recycle();
        w(context, resources, xmlPullParser, attributeSet, theme);
        onStateChange(getState());
    }

    public final void w(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        a aVar = this.q;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next2 == 3) {
                return;
            }
            if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, lh.l.StateListDrawableItem);
                int resourceId = obtainAttributes.getResourceId(lh.l.StateListDrawableItem_android_drawable, -1);
                Drawable d = resourceId > 0 ? c2.d(context, resourceId) : null;
                obtainAttributes.recycle();
                int[] p = p(attributeSet);
                if (d == null) {
                    do {
                        next = xmlPullParser.next();
                    } while (next == 4);
                    if (next != 2) {
                        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                    }
                    d = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                }
                aVar.D(p, d);
            }
        }
    }

    public final void x(TypedArray typedArray) {
        a aVar = this.q;
        aVar.d |= typedArray.getChangingConfigurations();
        aVar.i = typedArray.getBoolean(lh.l.StateListDrawable_android_variablePadding, aVar.i);
        aVar.l = typedArray.getBoolean(lh.l.StateListDrawable_android_constantSize, aVar.l);
        aVar.A = typedArray.getInt(lh.l.StateListDrawable_android_enterFadeDuration, aVar.A);
        aVar.B = typedArray.getInt(lh.l.StateListDrawable_android_exitFadeDuration, aVar.B);
        aVar.x = typedArray.getBoolean(lh.l.StateListDrawable_android_dither, aVar.x);
    }

    public fm(a aVar, Resources resources) {
        i(new a(aVar, this, resources));
        onStateChange(getState());
    }

    public fm(@ge a aVar) {
        if (aVar != null) {
            i(aVar);
        }
    }
}
