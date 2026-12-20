package cd;

import com.cloudinject.feature.net.HttpModule;
import com.sadfxg.fasg.App;
import java.lang.Thread;

/* loaded from: classes6.dex */
public class to implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        HttpModule.m("App Exception：", f5.a(App.getContext(), th));
    }
}
