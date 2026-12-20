package cd;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.RestrictTo;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes6.dex */
public class o5 extends cn {
    public final Object a = new Object();
    public ExecutorService b = Executors.newFixedThreadPool(2);

    @ge
    public volatile Handler c;

    @Override // cd.cn
    public void a(Runnable runnable) {
        this.b.execute(runnable);
    }

    @Override // cd.cn
    public boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // cd.cn
    public void d(Runnable runnable) {
        if (this.c == null) {
            synchronized (this.a) {
                if (this.c == null) {
                    this.c = new Handler(Looper.getMainLooper());
                }
            }
        }
        this.c.post(runnable);
    }
}
