package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FloatingBallService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FloatingBallService$onCreate$1", f = "FloatingBallService.kt", i = {0}, l = {234}, m = "invokeSuspend", n = {"authMode"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class FloatingBallService$onCreate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $lastBrightness;
    Object L$0;
    int label;
    final /* synthetic */ FloatingBallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingBallService$onCreate$1(FloatingBallService floatingBallService, int i, Continuation<? super FloatingBallService$onCreate$1> continuation) {
        super(2, continuation);
        this.this$0 = floatingBallService;
        this.$lastBrightness = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatingBallService$onCreate$1(this.this$0, this.$lastBrightness, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FloatingBallService$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StringBuilder sb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AuthMode saved = AuthMode.INSTANCE.getSaved(this.this$0);
            this.L$0 = SpillingKt.nullOutSpilledVariable(saved);
            this.label = 1;
            obj = BrightnessFileHelper.INSTANCE.applyBrightness(this.this$0, this.$lastBrightness, saved, new Function1() { // from class: com.icq.wd.service.FloatingBallService$onCreate$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return FloatingBallService$onCreate$1.invokeSuspend$lambda$0((String) obj2);
                }
            }, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Pair pair = (Pair) obj;
        boolean booleanValue = ((Boolean) pair.component1()).booleanValue();
        String str = (String) pair.component2();
        Logger logger = Logger.INSTANCE;
        if (booleanValue) {
            sb = new StringBuilder("自动恢复亮度 ").append(this.$lastBrightness);
            str = " 成功";
        } else {
            sb = new StringBuilder("自动恢复亮度失败: ");
        }
        logger.i(sb.append(str).toString());
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$0(String str) {
        Logger.INSTANCE.i(str);
        return Unit.INSTANCE;
    }
}
