package cd;

import android.support.annotation.RestrictTo;
/* loaded from: classes6.dex */
public abstract class cn {
    public abstract void a(@dd Runnable runnable);

    public void b(@dd Runnable runnable) {
        if (c()) {
            runnable.run();
        } else {
            d(runnable);
        }
    }

    public abstract boolean c();

    public abstract void d(@dd Runnable runnable);
}
