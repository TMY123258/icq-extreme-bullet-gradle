package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FloatingBallService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FloatingBallService$tryInjectScheme$2", f = "FloatingBallService.kt", i = {}, l = {1752}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class FloatingBallService$tryInjectScheme$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $schemeId;
    final /* synthetic */ String $subLabel;
    int label;
    final /* synthetic */ FloatingBallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingBallService$tryInjectScheme$2(FloatingBallService floatingBallService, String str, String str2, Continuation<? super FloatingBallService$tryInjectScheme$2> continuation) {
        super(2, continuation);
        this.this$0 = floatingBallService;
        this.$schemeId = str;
        this.$subLabel = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatingBallService$tryInjectScheme$2(this.this$0, this.$schemeId, this.$subLabel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FloatingBallService$tryInjectScheme$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object doInjectScheme;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                doInjectScheme = this.this$0.doInjectScheme(this.$schemeId, this.$subLabel, this);
                this = doInjectScheme;
                if (doInjectScheme == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
        } catch (Exception e) {
            Logger.INSTANCE.e("doInjectScheme异常: " + e.getMessage());
            this.this$0.showToast("注入异常: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }
}
