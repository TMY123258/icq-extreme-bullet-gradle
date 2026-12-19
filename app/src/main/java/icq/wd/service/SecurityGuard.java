package com.icq.wd.service;

import android.os.Debug;
import android.util.Log;
import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.text.StringsKt;

/* compiled from: SecurityGuard.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\u0007J\b\u0010\n\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\u0007H\u0002J\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/icq/wd/service/SecurityGuard;", "", "<init>", "()V", "TAG", "", "isCompromised", "", "checksDone", "isEnvironmentSafe", "detectXposed", "detectFrida", "isDebuggerAttached", "assertSafe", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SecurityGuard {
    private static final String TAG = "SecurityGuard";
    private static boolean checksDone;
    private static boolean isCompromised;
    public static final SecurityGuard INSTANCE = new SecurityGuard();
    public static final int $stable = 8;

    private SecurityGuard() {
    }

    public final boolean isEnvironmentSafe() {
        boolean z;
        if (checksDone) {
            z = isCompromised;
        } else {
            checksDone = true;
            boolean z2 = detectXposed() || detectFrida() || isDebuggerAttached();
            isCompromised = z2;
            if (z2) {
                Log.e(TAG, "运行环境不安全");
            }
            z = isCompromised;
        }
        return !z;
    }

    private final boolean detectXposed() {
        try {
            ClassLoader.getSystemClassLoader().loadClass("de.robv.android.xposed.XposedBridge");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private final boolean detectFrida() {
        try {
            File file = new File("/proc/self/maps");
            if (file.exists()) {
                String readText$default = FilesKt.readText$default(file, null, 1, null);
                if (!StringsKt.contains$default((CharSequence) readText$default, (CharSequence) "frida-agent", false, 2, (Object) null)) {
                    if (StringsKt.contains$default((CharSequence) readText$default, (CharSequence) "frida-", false, 2, (Object) null)) {
                    }
                }
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private final boolean isDebuggerAttached() {
        return Debug.isDebuggerConnected();
    }

    public final void assertSafe() {
        if (isEnvironmentSafe()) {
            return;
        }
        Log.e(TAG, "检测到不安全环境，终止操作");
        throw new SecurityException("运行环境不安全");
    }
}
