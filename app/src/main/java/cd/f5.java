package cd;

import android.content.Context;
import android.os.Build;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class f5 implements Thread.UncaughtExceptionHandler {
    public static f5 c;
    public Context a;
    public Thread.UncaughtExceptionHandler b;

    public static String a(Context context, Throwable th) {
        String str;
        HashMap hashMap = new HashMap();
        try {
            if (context.getPackageManager().getPackageInfo(context.getPackageName(), 1) != null) {
                hashMap.put("system", zo.f());
                hashMap.put("systemModel", zo.e());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        for (Field field : Build.class.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                hashMap.put(field.getName(), field.get(null).toString());
            } catch (Exception unused) {
            }
        }
        if (th != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
                cause.printStackTrace(printWriter);
            }
            printWriter.close();
            str = stringWriter.toString();
        } else {
            str = "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry entry : hashMap.entrySet()) {
            stringBuffer.append(((String) entry.getKey()) + "=" + ((String) entry.getValue()) + "\n");
        }
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public static f5 b() {
        if (c == null) {
            synchronized (f5.class) {
                if (c == null) {
                    c = new f5();
                }
            }
        }
        return c;
    }

    public final boolean c(Throwable th) {
        if (th == null) {
            return false;
        }
        e(a(this.a, th));
        return true;
    }

    public void d(Context context) {
        this.a = context;
        this.b = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public final void e(String str) {
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        if (c(th) || (uncaughtExceptionHandler = this.b) == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
