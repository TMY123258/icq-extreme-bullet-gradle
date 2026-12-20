package cd;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.content.res.TypedArrayUtils;
import android.support.v4.util.LongSparseArray;
import android.support.v4.util.SparseArrayCompat;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import cd.fm;
import cd.h6;
import cd.lh;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes6.dex */
public class i1 extends fm {
    public static final String A = "transition";
    public static final String B = "item";
    public static final String C = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable";
    public static final String D = ": <transition> tag requires 'fromId' & 'toId' attributes";
    public static final String E = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable";
    public static final String z = "i1";
    public c u;
    public g v;
    public int w;
    public int x;
    public boolean y;

    public static class b extends g {
        public final Animatable a;

        public b(Animatable animatable) {
            super();
            this.a = animatable;
        }

        @Override // cd.i1.g
        public void c() {
            this.a.start();
        }

        @Override // cd.i1.g
        public void d() {
            this.a.stop();
        }
    }

    public static class c extends fm.a {
        public static final long M = 4294967296L;
        public static final long N = 8589934592L;
        public LongSparseArray<Long> K;
        public SparseArrayCompat<Integer> L;

        public c(@ge c cVar, @dd i1 i1Var, @ge Resources resources) {
            super(cVar, i1Var, resources);
            if (cVar != null) {
                this.K = cVar.K;
                this.L = cVar.L;
            } else {
                this.K = new LongSparseArray<>();
                this.L = new SparseArrayCompat<>();
            }
        }

        public static long H(int i, int i2) {
            return i2 | (i << 32);
        }

        public int F(@dd int[] iArr, @dd Drawable drawable, int i) {
            int D = super.D(iArr, drawable);
            this.L.put(D, Integer.valueOf(i));
            return D;
        }

        public int G(int i, int i2, @dd Drawable drawable, boolean z) {
            int a = super.a(drawable);
            long H = H(i, i2);
            long j = z ? N : 0L;
            long j2 = a;
            this.K.append(H, Long.valueOf(j2 | j));
            if (z) {
                this.K.append(H(i2, i), Long.valueOf(M | j2 | j));
            }
            return a;
        }

        public int I(int i) {
            if (i < 0) {
                return 0;
            }
            return ((Integer) this.L.get(i, 0)).intValue();
        }

        public int J(@dd int[] iArr) {
            int E = super.E(iArr);
            return E >= 0 ? E : super.E(StateSet.WILD_CARD);
        }

        public int K(int i, int i2) {
            return (int) ((Long) this.K.get(H(i, i2), -1L)).longValue();
        }

        public boolean L(int i, int i2) {
            return (((Long) this.K.get(H(i, i2), -1L)).longValue() & M) != 0;
        }

        public boolean M(int i, int i2) {
            return (((Long) this.K.get(H(i, i2), -1L)).longValue() & N) != 0;
        }

        @Override // cd.fm.a, android.graphics.drawable.Drawable.ConstantState
        @dd
        public Drawable newDrawable() {
            return new i1(this, null);
        }

        @Override // cd.fm.a, cd.h6.c
        public void v() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        @Override // cd.fm.a, android.graphics.drawable.Drawable.ConstantState
        @dd
        public Drawable newDrawable(Resources resources) {
            return new i1(this, resources);
        }
    }

    public static class d extends g {
        public final m1 a;

        public d(m1 m1Var) {
            super();
            this.a = m1Var;
        }

        @Override // cd.i1.g
        public void c() {
            this.a.start();
        }

        @Override // cd.i1.g
        public void d() {
            this.a.stop();
        }
    }

    public static class e extends g {
        public final ObjectAnimator a;
        public final boolean b;

        public e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            ofInt.setAutoCancel(true);
            ofInt.setDuration(fVar.a());
            ofInt.setInterpolator(fVar);
            this.b = z2;
            this.a = ofInt;
        }

        @Override // cd.i1.g
        public boolean a() {
            return this.b;
        }

        @Override // cd.i1.g
        public void b() {
            this.a.reverse();
        }

        @Override // cd.i1.g
        public void c() {
            this.a.start();
        }

        @Override // cd.i1.g
        public void d() {
            this.a.cancel();
        }
    }

    public static class f implements TimeInterpolator {
        public int[] a;
        public int b;
        public int c;

        public f(AnimationDrawable animationDrawable, boolean z) {
            b(animationDrawable, z);
        }

        public int a() {
            return this.c;
        }

        public int b(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.b = numberOfFrames;
            int[] iArr = this.a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.a = new int[numberOfFrames];
            }
            int[] iArr2 = this.a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.c = i;
            return i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.c) + 0.5f);
            int i2 = this.b;
            int[] iArr = this.a;
            int i3 = 0;
            while (i3 < i2) {
                int i4 = iArr[i3];
                if (i < i4) {
                    break;
                }
                i -= i4;
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.c : 0.0f);
        }
    }

    public static abstract class g {
        public g() {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public i1() {
        this(null, null);
    }

    @ge
    public static i1 B(@dd Context context, @k6 int i, @ge Resources.Theme theme) {
        int next;
        try {
            Resources resources = context.getResources();
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return C(context, resources, xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException unused) {
            return null;
        }
    }

    public static i1 C(@dd Context context, @dd Resources resources, @dd XmlPullParser xmlPullParser, @dd AttributeSet attributeSet, @ge Resources.Theme theme) throws IOException, XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            i1 i1Var = new i1();
            i1Var.v(context, resources, xmlPullParser, attributeSet, theme);
            return i1Var;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void w(@dd Context context, @dd Resources resources, @dd XmlPullParser xmlPullParser, @dd AttributeSet attributeSet, @ge Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    E(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals(A)) {
                    F(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    private void x(TypedArray typedArray) {
        c cVar = this.u;
        cVar.d |= typedArray.getChangingConfigurations();
        cVar.B(typedArray.getBoolean(lh.l.AnimatedStateListDrawableCompat_android_variablePadding, cVar.i));
        cVar.x(typedArray.getBoolean(lh.l.AnimatedStateListDrawableCompat_android_constantSize, cVar.l));
        cVar.y(typedArray.getInt(lh.l.AnimatedStateListDrawableCompat_android_enterFadeDuration, cVar.A));
        cVar.z(typedArray.getInt(lh.l.AnimatedStateListDrawableCompat_android_exitFadeDuration, cVar.B));
        setDither(typedArray.getBoolean(lh.l.AnimatedStateListDrawableCompat_android_dither, cVar.x));
    }

    @Override // cd.fm
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public c c() {
        return new c(this.u, this, null);
    }

    public final void D() {
        onStateChange(getState());
    }

    public final int E(@dd Context context, @dd Resources resources, @dd XmlPullParser xmlPullParser, @dd AttributeSet attributeSet, @ge Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, lh.l.AnimatedStateListDrawableItem);
        int resourceId = obtainAttributes.getResourceId(lh.l.AnimatedStateListDrawableItem_android_id, 0);
        int resourceId2 = obtainAttributes.getResourceId(lh.l.AnimatedStateListDrawableItem_android_drawable, -1);
        Drawable d2 = resourceId2 > 0 ? c2.d(context, resourceId2) : null;
        obtainAttributes.recycle();
        int[] p = p(attributeSet);
        if (d2 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + E);
            }
            d2 = xmlPullParser.getName().equals(hp.p) ? hp.e(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
        }
        if (d2 != null) {
            return this.u.F(p, d2, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + E);
    }

    public final int F(@dd Context context, @dd Resources resources, @dd XmlPullParser xmlPullParser, @dd AttributeSet attributeSet, @ge Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, lh.l.AnimatedStateListDrawableTransition);
        int resourceId = obtainAttributes.getResourceId(lh.l.AnimatedStateListDrawableTransition_android_fromId, -1);
        int resourceId2 = obtainAttributes.getResourceId(lh.l.AnimatedStateListDrawableTransition_android_toId, -1);
        int resourceId3 = obtainAttributes.getResourceId(lh.l.AnimatedStateListDrawableTransition_android_drawable, -1);
        Drawable d2 = resourceId3 > 0 ? c2.d(context, resourceId3) : null;
        boolean z2 = obtainAttributes.getBoolean(lh.l.AnimatedStateListDrawableTransition_android_reversible, false);
        obtainAttributes.recycle();
        if (d2 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + C);
            }
            d2 = xmlPullParser.getName().equals(m1.j) ? m1.e(context, resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
        }
        if (d2 == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + C);
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.u.G(resourceId, resourceId2, d2, z2);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + D);
    }

    public final boolean G(int i) {
        int d2;
        int K;
        g bVar;
        g gVar = this.v;
        if (gVar == null) {
            d2 = d();
        } else {
            if (i == this.w) {
                return true;
            }
            if (i == this.x && gVar.a()) {
                gVar.b();
                this.w = this.x;
                this.x = i;
                return true;
            }
            d2 = this.w;
            gVar.d();
        }
        this.v = null;
        this.x = -1;
        this.w = -1;
        c cVar = this.u;
        int I = cVar.I(d2);
        int I2 = cVar.I(i);
        if (I2 == 0 || I == 0 || (K = cVar.K(I, I2)) < 0) {
            return false;
        }
        boolean M = cVar.M(I, I2);
        h(K);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.L(I, I2), M);
        } else {
            if (!(current instanceof m1)) {
                if (current instanceof Animatable) {
                    bVar = new b((Animatable) current);
                }
                return false;
            }
            bVar = new d((m1) current);
        }
        bVar.c();
        this.v = bVar;
        this.x = d2;
        this.w = i;
        return true;
    }

    @Override // cd.fm, cd.h6, android.graphics.drawable.Drawable
    @bj(21)
    public /* bridge */ /* synthetic */ void applyTheme(@dd Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // cd.fm, cd.h6
    public void b() {
        super.b();
        this.y = false;
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    @bj(21)
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(@dd Canvas canvas) {
        super.draw(canvas);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    @dd
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(@dd Rect rect) {
        super.getHotspotBounds(rect);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    @bj(21)
    public /* bridge */ /* synthetic */ void getOutline(@dd Outline outline) {
        super.getOutline(outline);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(@dd Rect rect) {
        return super.getPadding(rect);
    }

    @Override // cd.fm, cd.h6
    public void i(@dd h6.c cVar) {
        super.i(cVar);
        if (cVar instanceof c) {
            this.u = (c) cVar;
        }
    }

    @Override // cd.h6, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(@dd Drawable drawable) {
        super.invalidateDrawable(drawable);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // cd.fm, cd.h6, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.v;
        if (gVar != null) {
            gVar.d();
            this.v = null;
            h(this.w);
            this.w = -1;
            this.x = -1;
        }
    }

    @Override // cd.h6
    public /* bridge */ /* synthetic */ void k(int i) {
        super.k(i);
    }

    @Override // cd.h6
    public /* bridge */ /* synthetic */ void l(int i) {
        super.l(i);
    }

    @Override // cd.fm, cd.h6, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.y && super.mutate() == this) {
            this.u.v();
            this.y = true;
        }
        return this;
    }

    @Override // cd.fm
    public /* bridge */ /* synthetic */ void n(int[] iArr, Drawable drawable) {
        super.n(iArr, drawable);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int i) {
        return super.onLayoutDirectionChanged(i);
    }

    @Override // cd.fm, cd.h6, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int J = this.u.J(iArr);
        boolean z2 = J != d() && (G(J) || h(J));
        Drawable current = getCurrent();
        return current != null ? z2 | current.setState(iArr) : z2;
    }

    @Override // cd.h6, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(@dd Drawable drawable, @dd Runnable runnable, long j) {
        super.scheduleDrawable(drawable, runnable, j);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z2) {
        super.setAutoMirrored(z2);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean z2) {
        super.setDither(z2);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f2, float f3) {
        super.setHotspot(f2, f3);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintMode(@dd PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // cd.h6, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z2, boolean z3) {
        boolean visible = super.setVisible(z2, z3);
        g gVar = this.v;
        if (gVar != null && (visible || z3)) {
            if (z2) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    @Override // cd.h6, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(@dd Drawable drawable, @dd Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }

    @Override // cd.fm
    public void v(@dd Context context, @dd Resources resources, @dd XmlPullParser xmlPullParser, @dd AttributeSet attributeSet, @ge Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, lh.l.AnimatedStateListDrawableCompat);
        setVisible(obtainAttributes.getBoolean(lh.l.AnimatedStateListDrawableCompat_android_visible, true), true);
        x(obtainAttributes);
        m(resources);
        obtainAttributes.recycle();
        w(context, resources, xmlPullParser, attributeSet, theme);
        D();
    }

    public void y(@dd int[] iArr, @dd Drawable drawable, int i) {
        if (drawable == null) {
            throw new IllegalArgumentException("Drawable must not be null");
        }
        this.u.F(iArr, drawable, i);
        onStateChange(getState());
    }

    public <T extends Drawable & Animatable> void z(int i, int i2, @dd T t, boolean z2) {
        if (t == null) {
            throw new IllegalArgumentException("Transition drawable must not be null");
        }
        this.u.G(i, i2, t, z2);
    }

    public i1(@ge c cVar, @ge Resources resources) {
        super(null);
        this.w = -1;
        this.x = -1;
        i(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }
}
