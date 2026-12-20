package com.icq.wd.service;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import cd.s4;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: Logger.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014J\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014J\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0005J\u000e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0005J\u000e\u0010 \u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0005J\u0018\u0010 \u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\"J\u0018\u0010#\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/icq/wd/service/Logger;", "", "<init>", "()V", "TAG", "", "FILE_NAME", "dateFormat", "Ljava/text/SimpleDateFormat;", "fileDateFormat", "file", "Ljava/io/File;", "writeHandler", "Landroid/os/Handler;", "initLock", "buffer", "", "maxBufferLines", "", "getLogs", "", "getFilteredLogs", "level", "getLogLevels", "clearLogs", "", "init", "context", "Landroid/content/Context;", "i", NotificationCompat.CATEGORY_MESSAGE, "w", "e", "throwable", "", "write", "trimFile", s4.d, "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Logger {
    private static final String FILE_NAME = "ICQ";
    private static final String TAG = "QuanJiang";
    private static volatile File file;
    private static volatile Handler writeHandler;
    public static final Logger INSTANCE = new Logger();
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
    private static final SimpleDateFormat fileDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    private static final Object initLock = new Object();
    private static final List<String> buffer = new ArrayList();
    private static final int maxBufferLines = 300;
    public static final int $stable = 8;

    private Logger() {
    }

    public final List<String> getLogs() {
        List<String> list;
        List<String> list2 = buffer;
        synchronized (list2) {
            list = CollectionsKt.toList(list2);
        }
        return list;
    }

    public static /* synthetic */ List getFilteredLogs$default(Logger logger, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return logger.getFilteredLogs(str);
    }

    public final List<String> getFilteredLogs(String level) {
        ArrayList arrayList;
        List<String> list = buffer;
        synchronized (list) {
            if (level == null) {
                arrayList = CollectionsKt.toList(list);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (StringsKt.contains$default((CharSequence) obj, (CharSequence) ("[" + level + "]"), false, 2, (Object) null)) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            }
        }
        return arrayList;
    }

    public final List<String> getLogLevels() {
        return CollectionsKt.listOf((Object[]) new String[]{"INFO", "WARN", "ERROR"});
    }

    public final void clearLogs() {
        List<String> list = buffer;
        synchronized (list) {
            list.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void init(Context context) {
        File file2;
        File parentFile;
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (initLock) {
            if (file != null) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            try {
                file2 = applicationContext.getExternalFilesDir(null);
            } catch (Exception unused) {
                file2 = null;
            }
            if (file2 == null) {
                file2 = applicationContext.getFilesDir();
            }
            file = new File(file2, FILE_NAME);
            try {
                File file3 = file;
                if (file3 != null && (parentFile = file3.getParentFile()) != null) {
                    parentFile.mkdirs();
                }
            } catch (Exception unused2) {
            }
            HandlerThread handlerThread = new HandlerThread("QuanJiangLogger");
            handlerThread.start();
            writeHandler = new Handler(handlerThread.getLooper());
            Unit unit = Unit.INSTANCE;
            i("===== ICQ 极致子弹 启动 =====");
            i("设备: " + Build.MANUFACTURER + " " + Build.MODEL);
            i("系统: Android " + Build.VERSION.RELEASE + " (SDK " + Build.VERSION.SDK_INT + ")");
            File file4 = file;
            i("日志: " + (file4 != null ? file4.getAbsolutePath() : null));
        }
    }

    public final void i(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.i(TAG, msg);
        write("INFO", msg);
    }

    public final void w(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.w(TAG, msg);
        write("WARN", msg);
    }

    public final void e(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.e(TAG, msg);
        write("ERROR", msg);
    }

    public final void e(String msg, Throwable throwable) {
        String str;
        StackTraceElement[] stackTrace;
        List<StackTraceElement> take;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.e(TAG, msg, throwable);
        if (throwable == null || (str = throwable.getMessage()) == null) {
            str = "";
        }
        write("ERROR", msg + " | " + str);
        if (throwable == null || (stackTrace = throwable.getStackTrace()) == null || (take = ArraysKt.take(stackTrace, 5)) == null) {
            return;
        }
        for (StackTraceElement stackTraceElement : take) {
            Logger logger = INSTANCE;
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            logger.write("  ", "at " + StringsKt.substringAfterLast$default(className, '.', (String) null, 2, (Object) null) + "." + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")");
        }
    }

    private final void write(String level, String msg) {
        String format;
        String str;
        final File file2;
        String format2;
        final String str2;
        SimpleDateFormat simpleDateFormat = dateFormat;
        synchronized (simpleDateFormat) {
            format = simpleDateFormat.format(new Date());
        }
        String str3 = level;
        if (str3.length() == 0) {
            str = "  " + msg;
        } else {
            str = "[" + format + "] [" + level + "] " + msg;
        }
        List<String> list = buffer;
        synchronized (list) {
            list.add(str);
            if (list.size() > maxBufferLines) {
                list.remove(0);
            }
            Unit unit = Unit.INSTANCE;
        }
        Handler handler = writeHandler;
        if (handler == null || (file2 = file) == null) {
            return;
        }
        SimpleDateFormat simpleDateFormat2 = fileDateFormat;
        synchronized (simpleDateFormat2) {
            format2 = simpleDateFormat2.format(new Date());
        }
        if (str3.length() == 0) {
            str2 = "  " + msg;
        } else {
            str2 = format2 + " [" + level + "] " + msg;
        }
        handler.post(new Runnable() { // from class: com.icq.wd.service.Logger$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Logger.write$lambda$10(file2, str2);
            }
        });
    }

    static final void write$lambda$10(File file2, String str) {
        try {
            FilesKt.appendText$default(file2, str + "\n", null, 2, null);
            if (file2.length() > PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                INSTANCE.trimFile(file2);
            }
        } catch (Exception unused) {
        }
    }

    private final void trimFile(File f) {
        try {
            List readLines$default = FilesKt.readLines$default(f, null, 1, null);
            if (readLines$default.size() > 2000) {
                FilesKt.writeText$default(f, CollectionsKt.joinToString$default(CollectionsKt.takeLast(readLines$default, 1000), "\n", null, null, 0, null, null, 62, null) + "\n", null, 2, null);
            }
        } catch (Exception unused) {
        }
    }
}
