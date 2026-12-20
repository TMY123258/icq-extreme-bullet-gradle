package cd;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class ao extends jj {
    public final WeakReference<Context> b;

    public ao(@dd Context context, @dd Resources resources) {
        super(resources);
        this.b = new WeakReference<>(context);
    }

    @Override // cd.jj, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = super.getDrawable(i);
        Context context = this.b.get();
        if (drawable != null && context != null) {
            y1.n();
            y1.E(context, i, drawable);
        }
        return drawable;
    }
}
