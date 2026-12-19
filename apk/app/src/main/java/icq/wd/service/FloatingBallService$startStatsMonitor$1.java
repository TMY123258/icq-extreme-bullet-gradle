package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FloatingBallService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FloatingBallService$startStatsMonitor$1", f = "FloatingBallService.kt", i = {}, l = {1201, 1213}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class FloatingBallService$startStatsMonitor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FloatingBallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingBallService$startStatsMonitor$1(FloatingBallService floatingBallService, Continuation<? super FloatingBallService$startStatsMonitor$1> continuation) {
        super(2, continuation);
        this.this$0 = floatingBallService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatingBallService$startStatsMonitor$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FloatingBallService$startStatsMonitor$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ba, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(1000, r7) != r1) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0063 A[Catch: Exception -> 0x00af, TryCatch #0 {Exception -> 0x00af, blocks: (B:9:0x0019, B:10:0x0045, B:12:0x0063, B:13:0x006c, B:15:0x0074, B:16:0x0077, B:19:0x0089, B:21:0x0091, B:22:0x009a, B:24:0x00a2, B:29:0x0028), top: B:8:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0074 A[Catch: Exception -> 0x00af, TryCatch #0 {Exception -> 0x00af, blocks: (B:9:0x0019, B:10:0x0045, B:12:0x0063, B:13:0x006c, B:15:0x0074, B:16:0x0077, B:19:0x0089, B:21:0x0091, B:22:0x009a, B:24:0x00a2, B:29:0x0028), top: B:8:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0091 A[Catch: Exception -> 0x00af, TryCatch #0 {Exception -> 0x00af, blocks: (B:9:0x0019, B:10:0x0045, B:12:0x0063, B:13:0x006c, B:15:0x0074, B:16:0x0077, B:19:0x0089, B:21:0x0091, B:22:0x009a, B:24:0x00a2, B:29:0x0028), top: B:8:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2 A[Catch: Exception -> 0x00af, TRY_LEAVE, TryCatch #0 {Exception -> 0x00af, blocks: (B:9:0x0019, B:10:0x0045, B:12:0x0063, B:13:0x006c, B:15:0x0074, B:16:0x0077, B:19:0x0089, B:21:0x0091, B:22:0x009a, B:24:0x00a2, B:29:0x0028), top: B:8:0x0019 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00ba -> B:27:0x0020). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object invokeSuspend(Object obj) {
        return kotlin.Unit.INSTANCE;
}
}
