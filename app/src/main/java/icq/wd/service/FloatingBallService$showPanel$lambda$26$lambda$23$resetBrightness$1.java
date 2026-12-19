package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FloatingBallService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FloatingBallService$showPanel$lambda$26$lambda$23$resetBrightness$1", f = "FloatingBallService.kt", i = {}, l = {628}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class FloatingBallService$showPanel$lambda$26$lambda$23$resetBrightness$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FloatingBallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingBallService$showPanel$lambda$26$lambda$23$resetBrightness$1(FloatingBallService floatingBallService, Continuation<? super FloatingBallService$showPanel$lambda$26$lambda$23$resetBrightness$1> continuation) {
        super(2, continuation);
        this.this$0 = floatingBallService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatingBallService$showPanel$lambda$26$lambda$23$resetBrightness$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FloatingBallService$showPanel$lambda$26$lambda$23$resetBrightness$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object removeBrightness = BrightnessFileHelper.INSTANCE.removeBrightness(null, new Function1<String, Unit>() { // from class: com.icq.wd.service.FloatingBallService$showPanel$lambda$26$lambda$23$resetBrightness$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return FloatingBallService$showPanel$lambda$26$lambda$23$resetBrightness$1.lambda$1(FloatingBallService$showPanel$lambda$26$lambda$23$resetBrightness$1.this.this$0, (String) obj2);
                }
            }, this);
            if (removeBrightness == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final /* synthetic */ Unit lambda$1(FloatingBallService this$0, String log) {
        Logger.INSTANCE.i("重置亮度: " + log);
        return Unit.INSTANCE;
    }
}
