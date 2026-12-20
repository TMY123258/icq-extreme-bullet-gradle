package cd;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.v4.content.ContextCompat;
import android.support.v4.graphics.ColorUtils;
import android.support.v4.graphics.drawable.DrawableCompat;
import android.support.v4.util.ArrayMap;
import android.support.v4.util.LongSparseArray;
import android.support.v4.util.LruCache;
import android.support.v4.util.SparseArrayCompat;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import cd.lh;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes6.dex */
public final class y1 {
    public static final String g = "AppCompatDrawableManag";
    public static final boolean h = false;
    public static final String j = "appcompat_skip_skip";
    public static final String k = "android.graphics.drawable.VectorDrawable";
    public static y1 l;
    public WeakHashMap<Context, SparseArrayCompat<ColorStateList>> a;
    public ArrayMap<String, d> b;
    public SparseArrayCompat<String> c;
    public final WeakHashMap<Context, LongSparseArray<WeakReference<Drawable.ConstantState>>> d = new WeakHashMap<>(0);
    public TypedValue e;
    public boolean f;
    public static final PorterDuff.Mode i = PorterDuff.Mode.SRC_IN;
    public static final c m = new c(6);
    public static final int[] n = {lh.f.abc_textfield_search_default_mtrl_alpha, lh.f.abc_textfield_default_mtrl_alpha, lh.f.abc_ab_share_pack_mtrl_alpha};
    public static final int[] o = {lh.f.abc_ic_commit_search_api_mtrl_alpha, lh.f.abc_seekbar_tick_mark_material, lh.f.abc_ic_menu_share_mtrl_alpha, lh.f.abc_ic_menu_copy_mtrl_am_alpha, lh.f.abc_ic_menu_cut_mtrl_alpha, lh.f.abc_ic_menu_selectall_mtrl_alpha, lh.f.abc_ic_menu_paste_mtrl_am_alpha};
    public static final int[] p = {lh.f.abc_textfield_activated_mtrl_alpha, lh.f.abc_textfield_search_activated_mtrl_alpha, lh.f.abc_cab_background_top_mtrl_alpha, lh.f.abc_text_cursor_material, lh.f.abc_text_select_handle_left_mtrl_dark, lh.f.abc_text_select_handle_middle_mtrl_dark, lh.f.abc_text_select_handle_right_mtrl_dark, lh.f.abc_text_select_handle_left_mtrl_light, lh.f.abc_text_select_handle_middle_mtrl_light, lh.f.abc_text_select_handle_right_mtrl_light};
    public static final int[] q = {lh.f.abc_popup_background_mtrl_mult, lh.f.abc_cab_background_internal_bg, lh.f.abc_menu_hardkey_panel_mtrl_mult};
    public static final int[] r = {lh.f.abc_tab_indicator_material, lh.f.abc_textfield_search_material};
    public static final int[] s = {lh.f.abc_btn_check_material, lh.f.abc_btn_radio_material};

    @bj(11)
    public static class a implements d {
        @Override // cd.y1.d
        public Drawable a(@dd Context context, @dd XmlPullParser xmlPullParser, @dd AttributeSet attributeSet, @ge Resources.Theme theme) {
            try {
                return i1.C(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static class b implements d {
        @Override // cd.y1.d
        public Drawable a(@dd Context context, @dd XmlPullParser xmlPullParser, @dd AttributeSet attributeSet, @ge Resources.Theme theme) {
            try {
                return m1.e(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static class c extends LruCache<Integer, PorterDuffColorFilter> {
        public c(int i) {
            super(i);
        }

        public static int a(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }

        public PorterDuffColorFilter b(int i, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) get(Integer.valueOf(a(i, mode)));
        }

        public PorterDuffColorFilter c(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) put(Integer.valueOf(a(i, mode)), porterDuffColorFilter);
        }
    }

    public interface d {
        Drawable a(@dd Context context, @dd XmlPullParser xmlPullParser, @dd AttributeSet attributeSet, @ge Resources.Theme theme);
    }

    public static class e implements d {
        @Override // cd.y1.d
        public Drawable a(@dd Context context, @dd XmlPullParser xmlPullParser, @dd AttributeSet attributeSet, @ge Resources.Theme theme) {
            try {
                return hp.e(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static void B(Drawable drawable, int i2, PorterDuff.Mode mode) {
        if (m6.a(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = i;
        }
        drawable.setColorFilter(r(i2, mode));
    }

    public static void D(Drawable drawable, zn znVar, int[] iArr) {
        if (!m6.a(drawable) || drawable.mutate() == drawable) {
            boolean z = znVar.d;
            if (z || znVar.c) {
                drawable.setColorFilter(m(z ? znVar.a : null, znVar.c ? znVar.b : i, iArr));
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean E(@cd.dd android.content.Context r6, @cd.k6 int r7, @cd.dd android.graphics.drawable.Drawable r8) {
        /*
            android.graphics.PorterDuff$Mode r0 = cd.y1.i
            int[] r1 = cd.y1.n
            boolean r1 = d(r1, r7)
            r2 = 1
            r3 = 0
            r4 = -1
            if (r1 == 0) goto L13
            int r7 = cd.lh.b.colorControlNormal
        Lf:
            r1 = r0
        L10:
            r0 = -1
            r5 = 1
            goto L4e
        L13:
            int[] r1 = cd.y1.p
            boolean r1 = d(r1, r7)
            if (r1 == 0) goto L1e
            int r7 = cd.lh.b.colorControlActivated
            goto Lf
        L1e:
            int[] r1 = cd.y1.q
            boolean r1 = d(r1, r7)
            r5 = 16842801(0x1010031, float:2.3693695E-38)
            if (r1 == 0) goto L30
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
        L2b:
            r1 = r0
            r7 = 16842801(0x1010031, float:2.3693695E-38)
            goto L10
        L30:
            int r1 = cd.lh.f.abc_list_divider_mtrl_alpha
            if (r7 != r1) goto L45
            r7 = 1109603123(0x42233333, float:40.8)
            int r7 = java.lang.Math.round(r7)
            r1 = 16842800(0x1010030, float:2.3693693E-38)
            r1 = r0
            r5 = 1
            r0 = r7
            r7 = 16842800(0x1010030, float:2.3693693E-38)
            goto L4e
        L45:
            int r1 = cd.lh.f.abc_dialog_material_background
            if (r7 != r1) goto L4a
            goto L2b
        L4a:
            r1 = r0
            r7 = 0
            r0 = -1
            r5 = 0
        L4e:
            if (r5 == 0) goto L6b
            boolean r3 = cd.m6.a(r8)
            if (r3 == 0) goto L5a
            android.graphics.drawable.Drawable r8 = r8.mutate()
        L5a:
            int r6 = cd.wn.c(r6, r7)
            android.graphics.PorterDuffColorFilter r6 = r(r6, r1)
            r8.setColorFilter(r6)
            if (r0 == r4) goto L6a
            r8.setAlpha(r0)
        L6a:
            return r2
        L6b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.y1.E(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
    }

    public static boolean d(int[] iArr, int i2) {
        for (int i3 : iArr) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    public static long h(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    public static PorterDuffColorFilter m(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return r(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized y1 n() {
        y1 y1Var;
        synchronized (y1.class) {
            if (l == null) {
                y1 y1Var2 = new y1();
                l = y1Var2;
                v(y1Var2);
            }
            y1Var = l;
        }
        return y1Var;
    }

    public static synchronized PorterDuffColorFilter r(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter b2;
        synchronized (y1.class) {
            c cVar = m;
            b2 = cVar.b(i2, mode);
            if (b2 == null) {
                b2 = new PorterDuffColorFilter(i2, mode);
                cVar.c(i2, mode, b2);
            }
        }
        return b2;
    }

    public static PorterDuff.Mode u(int i2) {
        if (i2 == lh.f.abc_switch_thumb_material) {
            return PorterDuff.Mode.MULTIPLY;
        }
        return null;
    }

    public static void v(@dd y1 y1Var) {
        if (Build.VERSION.SDK_INT < 24) {
            y1Var.a(hp.p, new e());
            y1Var.a(m1.j, new b());
            y1Var.a("animated-selector", new a());
        }
    }

    public static boolean w(@dd Drawable drawable) {
        return (drawable instanceof hp) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    public final void A(@dd String str, @dd d dVar) {
        ArrayMap<String, d> arrayMap = this.b;
        if (arrayMap == null || arrayMap.get(str) != dVar) {
            return;
        }
        this.b.remove(str);
    }

    public final Drawable C(@dd Context context, @k6 int i2, boolean z, @dd Drawable drawable) {
        ColorStateList s2 = s(context, i2);
        if (s2 != null) {
            if (m6.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable wrap = DrawableCompat.wrap(drawable);
            DrawableCompat.setTintList(wrap, s2);
            PorterDuff.Mode u = u(i2);
            if (u == null) {
                return wrap;
            }
            DrawableCompat.setTintMode(wrap, u);
            return wrap;
        }
        if (i2 == lh.f.abc_seekbar_track_material) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
            int i3 = lh.b.colorControlNormal;
            int c2 = wn.c(context, i3);
            PorterDuff.Mode mode = i;
            B(findDrawableByLayerId, c2, mode);
            B(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), wn.c(context, i3), mode);
            B(layerDrawable.findDrawableByLayerId(R.id.progress), wn.c(context, lh.b.colorControlActivated), mode);
            return drawable;
        }
        if (i2 != lh.f.abc_ratingbar_material && i2 != lh.f.abc_ratingbar_indicator_material && i2 != lh.f.abc_ratingbar_small_material) {
            if (E(context, i2, drawable) || !z) {
                return drawable;
            }
            return null;
        }
        LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
        Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.background);
        int b2 = wn.b(context, lh.b.colorControlNormal);
        PorterDuff.Mode mode2 = i;
        B(findDrawableByLayerId2, b2, mode2);
        Drawable findDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
        int i4 = lh.b.colorControlActivated;
        B(findDrawableByLayerId3, wn.c(context, i4), mode2);
        B(layerDrawable2.findDrawableByLayerId(R.id.progress), wn.c(context, i4), mode2);
        return drawable;
    }

    public final void a(@dd String str, @dd d dVar) {
        if (this.b == null) {
            this.b = new ArrayMap<>();
        }
        this.b.put(str, dVar);
    }

    public final synchronized boolean b(@dd Context context, long j2, @dd Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.d.get(context);
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
            this.d.put(context, longSparseArray);
        }
        longSparseArray.put(j2, new WeakReference(constantState));
        return true;
    }

    public final void c(@dd Context context, @k6 int i2, @dd ColorStateList colorStateList) {
        if (this.a == null) {
            this.a = new WeakHashMap<>();
        }
        SparseArrayCompat<ColorStateList> sparseArrayCompat = this.a.get(context);
        if (sparseArrayCompat == null) {
            sparseArrayCompat = new SparseArrayCompat<>();
            this.a.put(context, sparseArrayCompat);
        }
        sparseArrayCompat.append(i2, colorStateList);
    }

    public final void e(@dd Context context) {
        if (this.f) {
            return;
        }
        this.f = true;
        Drawable p2 = p(context, lh.f.abc_vector_test);
        if (p2 == null || !w(p2)) {
            this.f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    public final ColorStateList f(@dd Context context) {
        return g(context, 0);
    }

    public final ColorStateList g(@dd Context context, @d4 int i2) {
        int c2 = wn.c(context, lh.b.colorControlHighlight);
        return new ColorStateList(new int[][]{wn.b, wn.e, wn.c, wn.i}, new int[]{wn.b(context, lh.b.colorButtonNormal), ColorUtils.compositeColors(c2, i2), ColorUtils.compositeColors(c2, i2), i2});
    }

    public final ColorStateList i(@dd Context context) {
        return g(context, wn.c(context, lh.b.colorAccent));
    }

    public final ColorStateList j(@dd Context context) {
        return g(context, wn.c(context, lh.b.colorButtonNormal));
    }

    public final Drawable k(@dd Context context, @k6 int i2) {
        if (this.e == null) {
            this.e = new TypedValue();
        }
        TypedValue typedValue = this.e;
        context.getResources().getValue(i2, typedValue, true);
        long h2 = h(typedValue);
        Drawable o2 = o(context, h2);
        if (o2 != null) {
            return o2;
        }
        if (i2 == lh.f.abc_cab_background_top_material) {
            o2 = new LayerDrawable(new Drawable[]{p(context, lh.f.abc_cab_background_internal_bg), p(context, lh.f.abc_cab_background_top_mtrl_alpha)});
        }
        if (o2 != null) {
            o2.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, h2, o2);
        }
        return o2;
    }

    public final ColorStateList l(Context context) {
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        int i2 = lh.b.colorSwitchThumbNormal;
        ColorStateList e2 = wn.e(context, i2);
        if (e2 == null || !e2.isStateful()) {
            iArr[0] = wn.b;
            iArr2[0] = wn.b(context, i2);
            iArr[1] = wn.f;
            iArr2[1] = wn.c(context, lh.b.colorControlActivated);
            iArr[2] = wn.i;
            iArr2[2] = wn.c(context, i2);
        } else {
            int[] iArr3 = wn.b;
            iArr[0] = iArr3;
            iArr2[0] = e2.getColorForState(iArr3, 0);
            iArr[1] = wn.f;
            iArr2[1] = wn.c(context, lh.b.colorControlActivated);
            iArr[2] = wn.i;
            iArr2[2] = e2.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public final synchronized Drawable o(@dd Context context, long j2) {
        LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.d.get(context);
        if (longSparseArray == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) longSparseArray.get(j2);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            longSparseArray.delete(j2);
        }
        return null;
    }

    public synchronized Drawable p(@dd Context context, @k6 int i2) {
        return q(context, i2, false);
    }

    public synchronized Drawable q(@dd Context context, @k6 int i2, boolean z) {
        Drawable x;
        e(context);
        x = x(context, i2);
        if (x == null) {
            x = k(context, i2);
        }
        if (x == null) {
            x = ContextCompat.getDrawable(context, i2);
        }
        if (x != null) {
            x = C(context, i2, z, x);
        }
        if (x != null) {
            m6.b(x);
        }
        return x;
    }

    public synchronized ColorStateList s(@dd Context context, @k6 int i2) {
        ColorStateList t;
        t = t(context, i2);
        if (t == null) {
            if (i2 == lh.f.abc_edit_text_material) {
                t = c2.c(context, lh.d.abc_tint_edittext);
            } else if (i2 == lh.f.abc_switch_track_mtrl_alpha) {
                t = c2.c(context, lh.d.abc_tint_switch_track);
            } else if (i2 == lh.f.abc_switch_thumb_material) {
                t = l(context);
            } else if (i2 == lh.f.abc_btn_default_mtrl_shape) {
                t = j(context);
            } else if (i2 == lh.f.abc_btn_borderless_material) {
                t = f(context);
            } else if (i2 == lh.f.abc_btn_colored_material) {
                t = i(context);
            } else {
                if (i2 != lh.f.abc_spinner_mtrl_am_alpha && i2 != lh.f.abc_spinner_textfield_background_material) {
                    if (d(o, i2)) {
                        t = wn.e(context, lh.b.colorControlNormal);
                    } else if (d(r, i2)) {
                        t = c2.c(context, lh.d.abc_tint_default);
                    } else if (d(s, i2)) {
                        t = c2.c(context, lh.d.abc_tint_btn_checkable);
                    } else if (i2 == lh.f.abc_seekbar_thumb_material) {
                        t = c2.c(context, lh.d.abc_tint_seek_thumb);
                    }
                }
                t = c2.c(context, lh.d.abc_tint_spinner);
            }
            if (t != null) {
                c(context, i2, t);
            }
        }
        return t;
    }

    public final ColorStateList t(@dd Context context, @k6 int i2) {
        SparseArrayCompat<ColorStateList> sparseArrayCompat;
        WeakHashMap<Context, SparseArrayCompat<ColorStateList>> weakHashMap = this.a;
        if (weakHashMap == null || (sparseArrayCompat = weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) sparseArrayCompat.get(i2);
    }

    public final Drawable x(@dd Context context, @k6 int i2) {
        int next;
        ArrayMap<String, d> arrayMap = this.b;
        if (arrayMap == null || arrayMap.isEmpty()) {
            return null;
        }
        SparseArrayCompat<String> sparseArrayCompat = this.c;
        if (sparseArrayCompat != null) {
            String str = (String) sparseArrayCompat.get(i2);
            if (j.equals(str) || (str != null && this.b.get(str) == null)) {
                return null;
            }
        } else {
            this.c = new SparseArrayCompat<>();
        }
        if (this.e == null) {
            this.e = new TypedValue();
        }
        TypedValue typedValue = this.e;
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        long h2 = h(typedValue);
        Drawable o2 = o(context, h2);
        if (o2 != null) {
            return o2;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i2);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.c.append(i2, name);
                d dVar = (d) this.b.get(name);
                if (dVar != null) {
                    o2 = dVar.a(context, xml, asAttributeSet, context.getTheme());
                }
                if (o2 != null) {
                    o2.setChangingConfigurations(typedValue.changingConfigurations);
                    b(context, h2, o2);
                }
            } catch (Exception unused) {
            }
        }
        if (o2 == null) {
            this.c.append(i2, j);
        }
        return o2;
    }

    public synchronized void y(@dd Context context) {
        LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.d.get(context);
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }

    public synchronized Drawable z(@dd Context context, @dd ip ipVar, @k6 int i2) {
        Drawable x = x(context, i2);
        if (x == null) {
            x = ipVar.d(i2);
        }
        if (x == null) {
            return null;
        }
        return C(context, i2, false, x);
    }
}
