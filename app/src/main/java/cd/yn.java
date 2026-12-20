package cd;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.support.annotation.RestrictTo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
/* loaded from: classes6.dex */
public class yn extends ContextWrapper {
    public static final Object c = new Object();
    public static ArrayList<WeakReference<yn>> d;
    public final Resources a;
    public final Resources.Theme b;

    public yn(@dd Context context) {
        super(context);
        if (!ip.c()) {
            this.a = new ao(this, context.getResources());
            this.b = null;
            return;
        }
        ip ipVar = new ip(this, context.getResources());
        this.a = ipVar;
        Resources.Theme newTheme = ipVar.newTheme();
        this.b = newTheme;
        newTheme.setTo(context.getTheme());
    }

    public static boolean a(@dd Context context) {
        return ((context instanceof yn) || (context.getResources() instanceof ao) || (context.getResources() instanceof ip) || !ip.c()) ? false : true;
    }

    public static Context b(@dd Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (c) {
            ArrayList<WeakReference<yn>> arrayList = d;
            if (arrayList == null) {
                d = new ArrayList<>();
            } else {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    WeakReference<yn> weakReference = d.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        d.remove(size);
                    }
                }
                for (int size2 = d.size() - 1; size2 >= 0; size2--) {
                    WeakReference<yn> weakReference2 = d.get(size2);
                    yn ynVar = weakReference2 != null ? weakReference2.get() : null;
                    if (ynVar != null && ynVar.getBaseContext() == context) {
                        return ynVar;
                    }
                }
            }
            yn ynVar2 = new yn(context);
            d.add(new WeakReference<>(ynVar2));
            return ynVar2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.b;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }
}
