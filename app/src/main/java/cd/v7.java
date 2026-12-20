package cd;

import android.content.pm.ActivityInfo;
import android.os.Handler;
import com.cloudinject.core.utils.compat.BuildCompat;
import java.util.concurrent.atomic.AtomicBoolean;
import mirrorb.android.app.ActivityThread;
import mirrorb.android.app.servertransaction.ClientTransaction;
import mirrorb.android.app.servertransaction.LaunchActivityItem;

/* loaded from: classes6.dex */
public class v7 implements a9, Handler.Callback {
    public static final String c = "HCallbackStub";
    public Handler.Callback a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    @Override // cd.a9
    public void a() {
    }

    @Override // cd.a9
    public boolean b() {
        Handler.Callback e = e();
        return (e == null || e == this) ? false : true;
    }

    @Override // cd.a9
    public void c() {
        Handler.Callback e = e();
        this.a = e;
        if (e != null && (e == this || e.getClass().getName().equals(getClass().getName()))) {
            this.a = null;
        }
        mirrorb.android.os.Handler.mCallback.set(d(), this);
    }

    public final Handler d() {
        return ActivityThread.mH.get(y9.j());
    }

    public final Handler.Callback e() {
        return mirrorb.android.os.Handler.mCallback.get(d());
    }

    public final Object f(Object obj) {
        for (Object obj2 : ClientTransaction.mActivityCallbacks.get(obj)) {
            if (LaunchActivityItem.TYPE.getName().equals(obj2.getClass().getCanonicalName())) {
                return obj2;
            }
        }
        return null;
    }

    public final boolean g(Object obj) {
        ActivityInfo activityInfo;
        Object f = BuildCompat.n() ? f(obj) : obj;
        if (f == null) {
            return false;
        }
        if (BuildCompat.n()) {
            LaunchActivityItem.mIntent.get(f);
            ClientTransaction.mActivityToken.get(obj);
            activityInfo = LaunchActivityItem.mInfo.get(f);
        } else {
            ActivityThread.ActivityClientRecord.intent.get(f);
            ActivityThread.ActivityClientRecord.token.get(f);
            activityInfo = ActivityThread.ActivityClientRecord.activityInfo.get(f);
        }
        if (mf.a().c().size() <= 0 || u3.d().h()) {
            return false;
        }
        u3.d().b(activityInfo.packageName, activityInfo.processName);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0055 A[Catch: all -> 0x0065, TRY_LEAVE, TryCatch #0 {all -> 0x0065, blocks: (B:6:0x000a, B:8:0x0010, B:10:0x001a, B:12:0x0022, B:15:0x0051, B:17:0x0055, B:22:0x0033, B:24:0x003d, B:26:0x0045), top: B:5:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f A[DONT_GENERATE] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleMessage(android.os.Message r5) {
        /*
            r4 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.b
            r1 = 1
            boolean r0 = r0.getAndSet(r1)
            r2 = 0
            if (r0 != 0) goto L6c
            boolean r0 = com.cloudinject.core.utils.compat.BuildCompat.n()     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L33
            int r0 = r5.what     // Catch: java.lang.Throwable -> L65
            mirrorb.RefStaticInt r3 = mirrorb.android.app.ActivityThread.H.EXECUTE_TRANSACTION     // Catch: java.lang.Throwable -> L65
            int r3 = r3.get()     // Catch: java.lang.Throwable -> L65
            if (r0 != r3) goto L51
            java.lang.Object r0 = r5.obj     // Catch: java.lang.Throwable -> L65
            boolean r0 = r4.g(r0)     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L51
            android.os.Handler r0 = r4.d()     // Catch: java.lang.Throwable -> L65
            android.os.Message r5 = android.os.Message.obtain(r5)     // Catch: java.lang.Throwable -> L65
            r0.sendMessageAtFrontOfQueue(r5)     // Catch: java.lang.Throwable -> L65
        L2d:
            java.util.concurrent.atomic.AtomicBoolean r5 = r4.b
            r5.set(r2)
            return r1
        L33:
            int r0 = r5.what     // Catch: java.lang.Throwable -> L65
            mirrorb.RefStaticInt r3 = mirrorb.android.app.ActivityThread.H.LAUNCH_ACTIVITY     // Catch: java.lang.Throwable -> L65
            int r3 = r3.get()     // Catch: java.lang.Throwable -> L65
            if (r0 != r3) goto L51
            java.lang.Object r0 = r5.obj     // Catch: java.lang.Throwable -> L65
            boolean r0 = r4.g(r0)     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L51
            android.os.Handler r0 = r4.d()     // Catch: java.lang.Throwable -> L65
            android.os.Message r5 = android.os.Message.obtain(r5)     // Catch: java.lang.Throwable -> L65
            r0.sendMessageAtFrontOfQueue(r5)     // Catch: java.lang.Throwable -> L65
            goto L2d
        L51:
            android.os.Handler$Callback r0 = r4.a     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L5f
            boolean r5 = r0.handleMessage(r5)     // Catch: java.lang.Throwable -> L65
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.b
            r0.set(r2)
            return r5
        L5f:
            java.util.concurrent.atomic.AtomicBoolean r5 = r4.b
            r5.set(r2)
            return r2
        L65:
            r5 = move-exception
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.b
            r0.set(r2)
            throw r5
        L6c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.v7.handleMessage(android.os.Message):boolean");
    }
}
