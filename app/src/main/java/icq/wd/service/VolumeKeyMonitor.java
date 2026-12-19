package com.icq.wd.service;

import android.content.Context;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* compiled from: VolumeKeyMonitor.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\rJ\b\u0010\u0011\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/icq/wd/service/VolumeKeyMonitor;", "", "<init>", "()V", "TAG", "", "process", "Ljava/lang/Process;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "isRunning", "", TtmlNode.START, "", "context", "Landroid/content/Context;", "stop", "cleanup", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class VolumeKeyMonitor {
    private static final String TAG = "VolumeKeyMonitor";
    private static boolean isRunning;
    private static Process process;
    private static CoroutineScope scope;
    public static final VolumeKeyMonitor INSTANCE = new VolumeKeyMonitor();
    public static final int $stable = 8;

    private VolumeKeyMonitor() {
    }

    public final boolean isRunning() {
        return isRunning;
    }

    public final void start(Context context) {
        CompletableJob Job$default;
        Intrinsics.checkNotNullParameter(context, "context");
        if (isRunning) {
            Log.d(TAG, "already running");
            return;
        }
        if (!ShizukuHelper.INSTANCE.isAvailable()) {
            Log.w(TAG, "Shizuku not available");
            return;
        }
        if (!ShizukuHelper.INSTANCE.isPermissionGranted()) {
            Log.w(TAG, "Shizuku permission not granted");
            ShizukuHelper.INSTANCE.requestPermission(10002);
            return;
        }
        isRunning = true;
        Log.d(TAG, "starting volume key monitor via Shizuku");
        CoroutineDispatcher io = Dispatchers.getIO();
        Job$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(io.plus(Job$default));
        scope = CoroutineScope;
        if (CoroutineScope != null) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new VolumeKeyMonitor$start$1(context, null), 3, null);
        }
    }

    public final void stop() {
        Log.d(TAG, "stopping volume key monitor");
        isRunning = false;
        CoroutineScope coroutineScope = scope;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        scope = null;
        cleanup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanup() {
        try {
            Process process2 = process;
            if (process2 != null) {
                process2.destroy();
            }
        } catch (Exception unused) {
        }
        process = null;
    }
}
