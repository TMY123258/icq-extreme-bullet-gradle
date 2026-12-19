package com.icq.wd.service;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: VolumeKeyMonitor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.VolumeKeyMonitor$start$1", f = "VolumeKeyMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class VolumeKeyMonitor$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VolumeKeyMonitor$start$1(Context context, Continuation<? super VolumeKeyMonitor$start$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VolumeKeyMonitor$start$1 volumeKeyMonitor$start$1 = new VolumeKeyMonitor$start$1(this.$context, continuation);
        volumeKeyMonitor$start$1.L$0 = obj;
        return volumeKeyMonitor$start$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VolumeKeyMonitor$start$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Method method;
        Process process;
        String readLine;
        Class<?> loadClass;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            try {
                ClassLoader classLoader = ShizukuHelper.class.getClassLoader();
                if (classLoader == null || (loadClass = classLoader.loadClass("rikka.shizuku.Shizuku")) == null || (method = loadClass.getDeclaredMethod("newProcess", String[].class, String[].class, String.class)) == null) {
                    method = null;
                } else {
                    method.setAccessible(true);
                }
            } catch (Exception e) {
                Log.e("VolumeKeyMonitor", "monitor error", e);
            }
            if (method == null) {
                Log.e("VolumeKeyMonitor", "Shizuku newProcess method not found");
                VolumeKeyMonitor volumeKeyMonitor = VolumeKeyMonitor.INSTANCE;
                VolumeKeyMonitor.isRunning = false;
                return Unit.INSTANCE;
            }
            VolumeKeyMonitor volumeKeyMonitor2 = VolumeKeyMonitor.INSTANCE;
            Object invoke = method.invoke(null, new String[]{"sh", "-c", "getevent -l 2>&1"}, null, null);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type java.lang.Process");
            VolumeKeyMonitor.process = (Process) invoke;
            process = VolumeKeyMonitor.process;
            Intrinsics.checkNotNull(process);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            while (CoroutineScopeKt.isActive(coroutineScope) && (readLine = bufferedReader.readLine()) != null) {
                if (StringsKt.contains$default((CharSequence) readLine, (CharSequence) "KEY_VOLUMEUP", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) readLine, (CharSequence) "DOWN", false, 2, (Object) null)) {
                    Log.d("VolumeKeyMonitor", "volume up detected");
                    this.$context.sendBroadcast(new Intent(FloatingBallService.ACTION_SHOW_ALL).setPackage(this.$context.getPackageName()));
                } else if (StringsKt.contains$default((CharSequence) readLine, (CharSequence) "KEY_VOLUMEDOWN", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) readLine, (CharSequence) "DOWN", false, 2, (Object) null)) {
                    Log.d("VolumeKeyMonitor", "volume down detected");
                    this.$context.sendBroadcast(new Intent(FloatingBallService.ACTION_HIDE_ALL).setPackage(this.$context.getPackageName()));
                }
            }
            VolumeKeyMonitor volumeKeyMonitor3 = VolumeKeyMonitor.INSTANCE;
            VolumeKeyMonitor.isRunning = false;
            VolumeKeyMonitor.INSTANCE.cleanup();
            return Unit.INSTANCE;
        } finally {
            VolumeKeyMonitor volumeKeyMonitor4 = VolumeKeyMonitor.INSTANCE;
            VolumeKeyMonitor.isRunning = false;
            VolumeKeyMonitor.INSTANCE.cleanup();
        }
    }
}
