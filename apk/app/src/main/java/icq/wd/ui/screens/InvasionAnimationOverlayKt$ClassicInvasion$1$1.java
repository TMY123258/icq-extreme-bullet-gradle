package com.icq.wd.ui.screens;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.airbnb.lottie.compose.LottieAnimationState;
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
@DebugMetadata(c = "com.icq.wd.ui.screens.InvasionAnimationOverlayKt$ClassicInvasion$1$1", f = "InvasionAnimationOverlay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class InvasionAnimationOverlayKt$ClassicInvasion$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Function0<Unit> $onFinished;
    final /* synthetic */ LottieAnimationState $progress$delegate;
    final /* synthetic */ MutableState<Boolean> $soundPlayed$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvasionAnimationOverlayKt$ClassicInvasion$1$1(Context context, Function0<Unit> function0, LottieAnimationState lottieAnimationState, MutableState<Boolean> mutableState, Continuation<? super InvasionAnimationOverlayKt$ClassicInvasion$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$onFinished = function0;
        this.$progress$delegate = lottieAnimationState;
        this.$soundPlayed$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvasionAnimationOverlayKt$ClassicInvasion$1$1(this.$context, this.$onFinished, this.$progress$delegate, this.$soundPlayed$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvasionAnimationOverlayKt$ClassicInvasion$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float ClassicInvasion$lambda$3;
        float ClassicInvasion$lambda$32;
        boolean ClassicInvasion$lambda$5;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ClassicInvasion$lambda$3 = InvasionAnimationOverlayKt.ClassicInvasion$lambda$3(this.$progress$delegate);
            if (ClassicInvasion$lambda$3 >= 0.7f) {
                ClassicInvasion$lambda$5 = InvasionAnimationOverlayKt.ClassicInvasion$lambda$5(this.$soundPlayed$delegate);
                if (!ClassicInvasion$lambda$5) {
                    InvasionAnimationOverlayKt.ClassicInvasion$lambda$6(this.$soundPlayed$delegate, true);
                    InvasionAnimationOverlayKt.playInvasionSound(this.$context);
                }
            }
            ClassicInvasion$lambda$32 = InvasionAnimationOverlayKt.ClassicInvasion$lambda$3(this.$progress$delegate);
            if (ClassicInvasion$lambda$32 >= 1.0f) {
                this.$onFinished.invoke();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
