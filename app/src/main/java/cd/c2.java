package cd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.content.ContextCompat;
import android.support.v4.content.res.ColorStateListInflaterCompat;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public final class c2 {
    public static final String a = "AppCompatResources";
    public static final ThreadLocal<TypedValue> b = new ThreadLocal<>();
    public static final WeakHashMap<Context, SparseArray<a>> c = new WeakHashMap<>(0);
    public static final Object d = new Object();

    public static class a {
        public final ColorStateList a;
        public final Configuration b;

        public a(@dd ColorStateList colorStateList, @dd Configuration configuration) {
            this.a = colorStateList;
            this.b = configuration;
        }
    }

    public static void a(@dd Context context, @f4 int i, @dd ColorStateList colorStateList) {
        synchronized (d) {
            WeakHashMap<Context, SparseArray<a>> weakHashMap = c;
            SparseArray<a> sparseArray = weakHashMap.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(context, sparseArray);
            }
            sparseArray.append(i, new a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    @ge
    public static ColorStateList b(@dd Context context, @f4 int i) {
        a aVar;
        synchronized (d) {
            SparseArray<a> sparseArray = c.get(context);
            if (sparseArray != null && sparseArray.size() > 0 && (aVar = sparseArray.get(i)) != null) {
                if (aVar.b.equals(context.getResources().getConfiguration())) {
                    return aVar.a;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    public static ColorStateList c(@dd Context context, @f4 int i) {
        ColorStateList colorStateList;
        if (Build.VERSION.SDK_INT >= 23) {
            colorStateList = context.getColorStateList(i);
            return colorStateList;
        }
        ColorStateList b2 = b(context, i);
        if (b2 != null) {
            return b2;
        }
        ColorStateList f = f(context, i);
        if (f == null) {
            return ContextCompat.getColorStateList(context, i);
        }
        a(context, i, f);
        return f;
    }

    @ge
    public static Drawable d(@dd Context context, @k6 int i) {
        return y1.n().p(context, i);
    }

    @dd
    public static TypedValue e() {
        ThreadLocal<TypedValue> threadLocal = b;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    @ge
    public static ColorStateList f(Context context, int i) {
        if (g(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return ColorStateListInflaterCompat.createFromXml(resources, resources.getXml(i), context.getTheme());
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean g(@dd Context context, @f4 int i) {
        Resources resources = context.getResources();
        TypedValue e = e();
        resources.getValue(i, e, true);
        int i2 = e.type;
        return i2 >= 28 && i2 <= 31;
    }
}
