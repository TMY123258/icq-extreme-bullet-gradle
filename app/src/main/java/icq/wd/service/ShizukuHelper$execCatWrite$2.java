package com.icq.wd.service;

import android.util.Log;
import androidx.core.os.EnvironmentCompat;
import androidx.media3.exoplayer.ExoPlayer;
import com.icq.wd.service.ShizukuHelper;
import com.icq.wd.utils.FileUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShizukuHelper.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/ShizukuHelper$ShellResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.ShizukuHelper$execCatWrite$2", f = "ShizukuHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ShizukuHelper$execCatWrite$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ShizukuHelper.ShellResult>, Object> {
    final /* synthetic */ String $destPath;
    final /* synthetic */ InputStream $inputStream;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ShizukuHelper$execCatWrite$2(String str, InputStream inputStream, Continuation<? super ShizukuHelper$execCatWrite$2> continuation) {
        super(2, continuation);
        this.$destPath = str;
        this.$inputStream = inputStream;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShizukuHelper$execCatWrite$2(this.$destPath, this.$inputStream, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ShizukuHelper.ShellResult> continuation) {
        return ((ShizukuHelper$execCatWrite$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Method newProcessMethod;
        String str;
        String str2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                newProcessMethod = ShizukuHelper.INSTANCE.getNewProcessMethod();
                if (newProcessMethod == null) {
                    return new ShizukuHelper.ShellResult(false, "", "Shizuku newProcess not available");
                }
                boolean z = true;
                Object invoke = newProcessMethod.invoke(null, new String[]{"sh", "-c", "cat > " + FileUtils.INSTANCE.shellQuote(this.$destPath)}, null, null);
                Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type java.lang.Process");
                final Process process = (Process) invoke;
                Thread thread = new Thread(new Runnable() { // from class: com.icq.wd.service.ShizukuHelper$execCatWrite$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ShizukuHelper$execCatWrite$2.invokeSuspend$lambda$0(process);
                    }
                });
                Thread thread2 = new Thread(new Runnable() { // from class: com.icq.wd.service.ShizukuHelper$execCatWrite$2$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ShizukuHelper$execCatWrite$2.invokeSuspend$lambda$1(process);
                    }
                });
                thread.start();
                thread2.start();
                InputStream outputStream = process.getOutputStream();
                try {
                    OutputStream outputStream2 = outputStream;
                    outputStream = this.$inputStream;
                    try {
                        Intrinsics.checkNotNull(outputStream2);
                        ByteStreamsKt.copyTo(outputStream, outputStream2, 8192);
                        CloseableKt.closeFinally(outputStream, null);
                        outputStream2.flush();
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStream, null);
                        int waitFor = process.waitFor();
                        thread.join(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                        thread2.join(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                        try {
                            InputStream inputStream = process.getInputStream();
                            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                            str = StringsKt.trim((CharSequence) TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192))).toString();
                        } catch (Exception unused) {
                            str = "";
                        }
                        try {
                            InputStream errorStream = process.getErrorStream();
                            Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
                            Reader inputStreamReader2 = new InputStreamReader(errorStream, Charsets.UTF_8);
                            str2 = StringsKt.trim((CharSequence) TextStreamsKt.readText(inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192))).toString();
                        } catch (Exception unused2) {
                            str2 = "";
                        }
                        if (waitFor != 0) {
                            Log.w("ShizukuHelper", "catWrite[" + this.$destPath + "] exit=" + waitFor + " err=" + str2);
                        }
                        if (waitFor != 0) {
                            z = false;
                        }
                        return new ShizukuHelper.ShellResult(z, str, str2);
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e) {
                Log.e("ShizukuHelper", "catWrite fail: " + this.$destPath, e);
                String message = e.getMessage();
                if (message == null) {
                    message = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                return new ShizukuHelper.ShellResult(false, "", message);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static final void invokeSuspend$lambda$0(Process process) {
        try {
            InputStream inputStream = process.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            StringsKt.trim((CharSequence) TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192))).toString();
        } catch (Exception unused) {
        }
    }

    static final void invokeSuspend$lambda$1(Process process) {
        try {
            InputStream errorStream = process.getErrorStream();
            Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
            Reader inputStreamReader = new InputStreamReader(errorStream, Charsets.UTF_8);
            StringsKt.trim((CharSequence) TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192))).toString();
        } catch (Exception unused) {
        }
    }
}
