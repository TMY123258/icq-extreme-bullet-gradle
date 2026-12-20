package cd;

import android.os.Process;
import androidx.media3.exoplayer.ExoPlayer;
import com.cloudinject.feature.ann.Dex2C;
import com.sadfxg.fasg.App;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

@Dex2C
/* loaded from: classes6.dex */
public class w9 {
    public static boolean a;

    public static boolean b() {
        File file;
        String readLine;
        int myPid = Process.myPid();
        if (myPid < 0) {
            file = new File("/proc/self/maps");
        } else {
            file = new File("/proc/" + myPid + "/maps");
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            do {
                readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return false;
                }
                if (readLine.contains("libdexposed") || readLine.contains("libsubstrate.so") || readLine.contains("libepic.so")) {
                    break;
                }
            } while (!readLine.contains("libxposed"));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public static boolean c() {
        try {
            throw new Exception("blah");
        } catch (Exception e) {
            boolean z = false;
            int i = 0;
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().equals("com.android.internal.os.ZygoteInit") && (i = i + 1) == 2) {
                    z = true;
                }
                if (stackTraceElement.getClassName().equals("com.saurik.substrate.MS$2") && stackTraceElement.getMethodName().equals("invoked")) {
                    z = true;
                }
                if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("main")) {
                    z = true;
                }
                if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("handleHookedMethod")) {
                    z = true;
                }
            }
            return z;
        }
    }

    public static /* synthetic */ void d(x9 x9Var) {
        while (true) {
            if (x9Var.b() != 1 || (!bp.e(App.getContext()) && !bp.c())) {
                try {
                    Thread.sleep(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                } catch (InterruptedException unused) {
                }
            }
        }
        System.exit(0);
        throw null;
    }

    public static void e(final x9 x9Var) {
        a = x9Var.e() == 1;
        App.sExecutorService.execute(new Runnable() { // from class: cd.v9
            @Override // java.lang.Runnable
            public final void run() {
                w9.d(x9.this);
            }
        });
        if (x9Var.d() == 1 && (b() || c())) {
            System.exit(0);
            throw null;
        }
        if (x9Var.a() == 1 && !bp.a(App.getContext())) {
            System.exit(0);
            throw null;
        }
        if (x9Var.c() == 1 && App.getContext().getApplicationInfo().dataDir.split("/").length >= 6) {
            System.exit(0);
        }
        m2.k().c.set(x9Var.f() == 1);
    }
}
