package com.icq.wd.service;

import android.util.Log;
import androidx.core.os.EnvironmentCompat;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.icq.wd.service.FileInjector;
import com.icq.wd.service.ShizukuHelper;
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

/* compiled from: FileInjector.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/FileInjector$ShellResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector$execRoot$2", f = "FileInjector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class FileInjector$execRoot$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FileInjector.ShellResult>, Object> {
    final /* synthetic */ String $command;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileInjector$execRoot$2(String str, Continuation<? super FileInjector$execRoot$2> continuation) {
        super(2, continuation);
        this.$command = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileInjector$execRoot$2(this.$command, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FileInjector.ShellResult> continuation) {
        return ((FileInjector$execRoot$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            Process exec = Runtime.getRuntime().exec(new String[]{CmcdConfiguration.KEY_STARTUP, "-c", this.$command});
            ShizukuHelper shizukuHelper = ShizukuHelper.INSTANCE;
            Intrinsics.checkNotNull(exec);
            ShizukuHelper.ShellResult awaitProcessOutput$default = ShizukuHelper.awaitProcessOutput$default(shizukuHelper, exec, this.$command, 0L, 4, null);
            return new FileInjector.ShellResult(awaitProcessOutput$default.getSuccess(), awaitProcessOutput$default.getOutput(), awaitProcessOutput$default.getError());
        } catch (Exception e) {
            Log.e("FileInjector", "execRoot fail: " + this.$command, e);
            String message = e.getMessage();
            if (message == null) {
                message = EnvironmentCompat.MEDIA_UNKNOWN;
            }
            return new FileInjector.ShellResult(false, "", message);
        }
    }
}
