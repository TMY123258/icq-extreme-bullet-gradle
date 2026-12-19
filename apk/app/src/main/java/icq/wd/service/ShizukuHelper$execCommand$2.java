package com.icq.wd.service;

import android.util.Log;
import androidx.core.os.EnvironmentCompat;
import com.icq.wd.service.ShizukuHelper;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShizukuHelper.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/ShizukuHelper$ShellResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.ShizukuHelper$execCommand$2", f = "ShizukuHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ShizukuHelper$execCommand$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ShizukuHelper.ShellResult>, Object> {
    final /* synthetic */ String $command;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ShizukuHelper$execCommand$2(String str, Continuation<? super ShizukuHelper$execCommand$2> continuation) {
        super(2, continuation);
        this.$command = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShizukuHelper$execCommand$2(this.$command, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ShizukuHelper.ShellResult> continuation) {
        return ((ShizukuHelper$execCommand$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Method newProcessMethod;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                newProcessMethod = ShizukuHelper.INSTANCE.getNewProcessMethod();
                if (newProcessMethod == null) {
                    return new ShizukuHelper.ShellResult(false, "", "Shizuku newProcess not available");
                }
                Object invoke = newProcessMethod.invoke(null, new String[]{"sh", "-c", this.$command}, null, null);
                Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type java.lang.Process");
                return ShizukuHelper.awaitProcessOutput$default(ShizukuHelper.INSTANCE, (Process) invoke, this.$command, 0L, 4, null);
            } catch (Exception e) {
                Log.e("ShizukuHelper", "exec fail: " + this.$command, e);
                String message = e.getMessage();
                if (message == null) {
                    message = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                return new ShizukuHelper.ShellResult(false, "", message);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
