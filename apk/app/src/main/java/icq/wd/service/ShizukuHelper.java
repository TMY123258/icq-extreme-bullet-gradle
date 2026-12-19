package com.icq.wd.service;

import android.util.Log;
import androidx.core.os.EnvironmentCompat;
import androidx.media3.exoplayer.ExoPlayer;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import rikka.shizuku.Shizuku;

/* compiled from: ShizukuHelper.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u0013\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001bJ \u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u0007J\u001e\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$H\u0086@¢\u0006\u0002\u0010%R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006'"}, d2 = {"Lcom/icq/wd/service/ShizukuHelper;", "", "<init>", "()V", "TAG", "", "PROCESS_TIMEOUT_MS", "", "newProcessMethod", "Ljava/lang/reflect/Method;", "getNewProcessMethod", "()Ljava/lang/reflect/Method;", "newProcessMethod$delegate", "Lkotlin/Lazy;", "lastAvailLogged", "", "Ljava/lang/Boolean;", "lastPermLogged", "isAvailable", "isPermissionGranted", "requestPermission", "", "requestCode", "", "execCommand", "Lcom/icq/wd/service/ShizukuHelper$ShellResult;", "command", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitProcessOutput", "process", "Ljava/lang/Process;", "label", "timeoutMs", "execCatWrite", "destPath", "inputStream", "Ljava/io/InputStream;", "(Ljava/lang/String;Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ShellResult", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ShizukuHelper {
    private static final long PROCESS_TIMEOUT_MS = 120000;
    private static final String TAG = "ShizukuHelper";
    private static volatile Boolean lastAvailLogged;
    private static volatile Boolean lastPermLogged;
    public static final ShizukuHelper INSTANCE = new ShizukuHelper();

    /* renamed from: newProcessMethod$delegate, reason: from kotlin metadata */
    private static final Lazy newProcessMethod = LazyKt.lazy(new Function0() { // from class: com.icq.wd.service.ShizukuHelper$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ShizukuHelper.newProcessMethod_delegate$lambda$1();
        }
    });
    public static final int $stable = 8;

    private ShizukuHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Method getNewProcessMethod() {
        return (Method) newProcessMethod.getValue();
    }

    static final Method newProcessMethod_delegate$lambda$1() {
        try {
            Method declaredMethod = Shizuku.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Exception e) {
            Log.e(TAG, "reflect newProcess fail", e);
            return null;
        }
    }

    public final boolean isAvailable() {
        boolean z;
        try {
            z = Shizuku.pingBinder();
        } catch (Exception unused) {
            z = false;
        }
        if (!Intrinsics.areEqual(lastAvailLogged, Boolean.valueOf(z))) {
            lastAvailLogged = Boolean.valueOf(z);
            Logger.INSTANCE.i("Shizuku.isAvailable: " + z);
        }
        return z;
    }

    public final boolean isPermissionGranted() {
        boolean z = false;
        try {
            if (Shizuku.checkSelfPermission() == 0) {
                z = true;
            }
        } catch (Exception unused) {
        }
        if (!Intrinsics.areEqual(lastPermLogged, Boolean.valueOf(z))) {
            lastPermLogged = Boolean.valueOf(z);
            Logger.INSTANCE.i("Shizuku.isPermissionGranted: " + z);
        }
        return z;
    }

    public final void requestPermission(int requestCode) {
        try {
            if (Shizuku.checkSelfPermission() != 0) {
                Logger.INSTANCE.i("Shizuku.requestPermission (code=" + requestCode + ")");
                Shizuku.requestPermission(requestCode);
            } else {
                Logger.INSTANCE.i("Shizuku 已授权，无需重复请求");
            }
        } catch (Exception e) {
            Logger.INSTANCE.e("Shizuku.requestPermission 异常", e);
        }
    }

    public final Object execCommand(String str, Continuation<? super ShellResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ShizukuHelper$execCommand$2(str, null), continuation);
    }

    public static /* synthetic */ ShellResult awaitProcessOutput$default(ShizukuHelper shizukuHelper, Process process, String str, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = PROCESS_TIMEOUT_MS;
        }
        return shizukuHelper.awaitProcessOutput(process, str, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ShellResult awaitProcessOutput(final Process process, String label, long timeoutMs) {
        String str;
        Ref.ObjectRef objectRef;
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(label, "label");
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = "";
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        Thread thread = new Thread(new Runnable() { // from class: com.icq.wd.service.ShizukuHelper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ShizukuHelper.awaitProcessOutput$lambda$2(Ref.ObjectRef.this, process);
            }
        });
        Thread thread2 = new Thread(new Runnable() { // from class: com.icq.wd.service.ShizukuHelper$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ShizukuHelper.awaitProcessOutput$lambda$3(Ref.ObjectRef.this, process);
            }
        });
        Thread thread3 = new Thread(new Runnable() { // from class: com.icq.wd.service.ShizukuHelper$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ShizukuHelper.awaitProcessOutput$lambda$4(Ref.IntRef.this, process);
            }
        });
        thread.start();
        thread2.start();
        thread3.start();
        try {
            thread3.join(timeoutMs);
            str = "";
        } catch (Exception e) {
            e = e;
            str = "";
        }
        try {
            if (thread3.isAlive()) {
                try {
                    process.destroy();
                } catch (Exception unused) {
                }
                thread3.join(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                thread.join(1000L);
                thread2.join(1000L);
                Log.e(TAG, "cmd timeout(" + timeoutMs + "ms): " + label);
                return new ShellResult(false, (String) objectRef2.element, "命令超时(" + (timeoutMs / 1000) + "s): " + StringsKt.take(label, 200));
            }
            thread.join(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            thread2.join(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            if (intRef.element != 0) {
                objectRef = objectRef3;
                Log.w(TAG, "cmd[" + label + "] exit=" + intRef.element + " err=" + objectRef.element);
            } else {
                objectRef = objectRef3;
            }
            return new ShellResult(intRef.element == 0, (String) objectRef2.element, (String) objectRef.element);
        } catch (Exception e2) {
            e = e2;
            try {
                process.destroy();
            } catch (Exception unused2) {
            }
            Log.e(TAG, "awaitProcess fail: " + label, e);
            String message = e.getMessage();
            if (message == null) {
                message = EnvironmentCompat.MEDIA_UNKNOWN;
            }
            return new ShellResult(false, str, message);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void awaitProcessOutput$lambda$2(Ref.ObjectRef objectRef, Process process) {
        T t;
        try {
            InputStream inputStream = process.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            t = StringsKt.trim((CharSequence) TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192))).toString();
        } catch (Exception unused) {
            t = "";
        }
        objectRef.element = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void awaitProcessOutput$lambda$3(Ref.ObjectRef objectRef, Process process) {
        T t;
        try {
            InputStream errorStream = process.getErrorStream();
            Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
            Reader inputStreamReader = new InputStreamReader(errorStream, Charsets.UTF_8);
            t = StringsKt.trim((CharSequence) TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192))).toString();
        } catch (Exception unused) {
            t = "";
        }
        objectRef.element = t;
    }

    static final void awaitProcessOutput$lambda$4(Ref.IntRef intRef, Process process) {
        int i;
        try {
            i = process.waitFor();
        } catch (Exception unused) {
            i = -1;
        }
        intRef.element = i;
    }

    /* compiled from: ShizukuHelper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/icq/wd/service/ShizukuHelper$ShellResult;", "", "success", "", "output", "", "error", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getSuccess", "()Z", "getOutput", "()Ljava/lang/String;", "getError", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ShellResult {
        public static final int $stable = 0;
        private final String error;
        private final String output;
        private final boolean success;

        public static /* synthetic */ ShellResult copy$default(ShellResult shellResult, boolean z, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = shellResult.success;
            }
            if ((i & 2) != 0) {
                str = shellResult.output;
            }
            if ((i & 4) != 0) {
                str2 = shellResult.error;
            }
            return shellResult.copy(z, str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* renamed from: component2, reason: from getter */
        public final String getOutput() {
            return this.output;
        }

        /* renamed from: component3, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final ShellResult copy(boolean success, String output, String error) {
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(error, "error");
            return new ShellResult(success, output, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShellResult)) {
                return false;
            }
            ShellResult shellResult = (ShellResult) other;
            return this.success == shellResult.success && Intrinsics.areEqual(this.output, shellResult.output) && Intrinsics.areEqual(this.error, shellResult.error);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.success) * 31) + this.output.hashCode()) * 31) + this.error.hashCode();
        }

        public String toString() {
            return "ShellResult(success=" + this.success + ", output=" + this.output + ", error=" + this.error + ")";
        }

        public ShellResult(boolean z, String output, String error) {
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(error, "error");
            this.success = z;
            this.output = output;
            this.error = error;
        }

    }

    public final Object execCatWrite(String str, InputStream inputStream, Continuation<? super ShellResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ShizukuHelper$execCatWrite$2(str, inputStream, null), continuation);
    }
}
