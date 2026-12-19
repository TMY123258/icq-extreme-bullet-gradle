package com.icq.wd.ui.screens;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InvasionAnimationOverlay.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.InvasionAnimationOverlayKt$ProceduralInvasion$2$1", f = "InvasionAnimationOverlay.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class InvasionAnimationOverlayKt$ProceduralInvasion$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onFinished;
    final /* synthetic */ MutableState<Float> $progress$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvasionAnimationOverlayKt$ProceduralInvasion$2$1(Function0<Unit> function0, MutableState<Float> mutableState, Continuation<? super InvasionAnimationOverlayKt$ProceduralInvasion$2$1> continuation) {
        super(2, continuation);
        this.$onFinished = function0;
        this.$progress$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvasionAnimationOverlayKt$ProceduralInvasion$2$1(this.$onFinished, this.$progress$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvasionAnimationOverlayKt$ProceduralInvasion$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TweenSpec tween$default = AnimationSpecKt.tween$default(3000, 0, EasingKt.getLinearEasing(), 2, null);
            final MutableState<Float> mutableState = this.$progress$delegate;
            this.label = 1;
            if (SuspendAnimationKt.animate$default(0.0f, 1.0f, 0.0f, tween$default, new Function2() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$ProceduralInvasion$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return InvasionAnimationOverlayKt$ProceduralInvasion$2$1.invokeSuspend$lambda$0(MutableState.this, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                }
            }, this, 4, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$onFinished.invoke();
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$0(MutableState mutableState, float f, float f2) {
        InvasionAnimationOverlayKt.ProceduralInvasion$lambda$14(mutableState, f);
        return Unit.INSTANCE;
    }
}
