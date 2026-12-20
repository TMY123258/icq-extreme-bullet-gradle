package cd;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.annotation.RestrictTo;
import java.lang.ref.WeakReference;
/* loaded from: classes6.dex */
public class ip extends Resources {
    public static boolean b = false;
    public static final int c = 20;
    public final WeakReference<Context> a;

    public ip(@dd Context context, @dd Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.a = new WeakReference<>(context);
    }

    public static boolean a() {
        return b;
    }

    public static void b(boolean z) {
        b = z;
    }

    public static boolean c() {
        a();
        return false;
    }

    public final Drawable d(int i) {
        return super.getDrawable(i);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Context context = this.a.get();
        return context != null ? y1.n().z(context, this, i) : super.getDrawable(i);
    }
}
