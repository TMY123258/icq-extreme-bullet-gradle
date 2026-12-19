package com.icq.wd.ui.screens;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.icq.wd.service.PulseFx;
import com.icq.wd.service.PulseSfx;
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
@DebugMetadata(c = "com.icq.wd.ui.screens.InvasionAnimationOverlayKt$ProceduralInvasion$3$1", f = "InvasionAnimationOverlay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class InvasionAnimationOverlayKt$ProceduralInvasion$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Integer> $cues$delegate;
    final /* synthetic */ MutableState<Float> $progress$delegate;
    final /* synthetic */ PulseSfx $sfx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvasionAnimationOverlayKt$ProceduralInvasion$3$1(PulseSfx pulseSfx, MutableState<Float> mutableState, MutableState<Integer> mutableState2, Context context, Continuation<? super InvasionAnimationOverlayKt$ProceduralInvasion$3$1> continuation) {
        super(2, continuation);
        this.$sfx = pulseSfx;
        this.$progress$delegate = mutableState;
        this.$cues$delegate = mutableState2;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvasionAnimationOverlayKt$ProceduralInvasion$3$1(this.$sfx, this.$progress$delegate, this.$cues$delegate, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvasionAnimationOverlayKt$ProceduralInvasion$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutableState<Float> mutableState = this.$progress$delegate;
        MutableState<Integer> mutableState2 = this.$cues$delegate;
        final PulseSfx pulseSfx = this.$sfx;
        invokeSuspend$once(mutableState, mutableState2, 1, 0.04f, new Function0() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$ProceduralInvasion$3$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvasionAnimationOverlayKt$ProceduralInvasion$3$1.invokeSuspend$lambda$0(PulseSfx.this);
            }
        });
        MutableState<Float> mutableState3 = this.$progress$delegate;
        MutableState<Integer> mutableState4 = this.$cues$delegate;
        final PulseSfx pulseSfx2 = this.$sfx;
        invokeSuspend$once(mutableState3, mutableState4, 2, 0.3f, new Function0() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$ProceduralInvasion$3$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvasionAnimationOverlayKt$ProceduralInvasion$3$1.invokeSuspend$lambda$1(PulseSfx.this);
            }
        });
        MutableState<Float> mutableState5 = this.$progress$delegate;
        MutableState<Integer> mutableState6 = this.$cues$delegate;
        final PulseSfx pulseSfx3 = this.$sfx;
        invokeSuspend$once(mutableState5, mutableState6, 4, 0.52f, new Function0() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$ProceduralInvasion$3$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvasionAnimationOverlayKt$ProceduralInvasion$3$1.invokeSuspend$lambda$2(PulseSfx.this);
            }
        });
        MutableState<Float> mutableState7 = this.$progress$delegate;
        MutableState<Integer> mutableState8 = this.$cues$delegate;
        final Context context = this.$context;
        final PulseSfx pulseSfx4 = this.$sfx;
        invokeSuspend$once(mutableState7, mutableState8, 8, 0.7f, new Function0() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$ProceduralInvasion$3$1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvasionAnimationOverlayKt$ProceduralInvasion$3$1.invokeSuspend$lambda$3(context, pulseSfx4);
            }
        });
        MutableState<Float> mutableState9 = this.$progress$delegate;
        MutableState<Integer> mutableState10 = this.$cues$delegate;
        final PulseSfx pulseSfx5 = this.$sfx;
        invokeSuspend$once(mutableState9, mutableState10, 16, 0.86f, new Function0() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$ProceduralInvasion$3$1$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvasionAnimationOverlayKt$ProceduralInvasion$3$1.invokeSuspend$lambda$4(PulseSfx.this);
            }
        });
        return Unit.INSTANCE;
    }

    private static final void invokeSuspend$once(MutableState<Float> mutableState, MutableState<Integer> mutableState2, int i, float f, Function0<Unit> function0) {
        float ProceduralInvasion$lambda$13;
        int ProceduralInvasion$lambda$18;
        int ProceduralInvasion$lambda$182;
        ProceduralInvasion$lambda$13 = InvasionAnimationOverlayKt.ProceduralInvasion$lambda$13(mutableState);
        if (ProceduralInvasion$lambda$13 >= f) {
            ProceduralInvasion$lambda$18 = InvasionAnimationOverlayKt.ProceduralInvasion$lambda$18(mutableState2);
            if ((ProceduralInvasion$lambda$18 & i) == 0) {
                ProceduralInvasion$lambda$182 = InvasionAnimationOverlayKt.ProceduralInvasion$lambda$18(mutableState2);
                InvasionAnimationOverlayKt.ProceduralInvasion$lambda$19(mutableState2, ProceduralInvasion$lambda$182 | i);
                function0.invoke();
            }
        }
    }

    static final Unit invokeSuspend$lambda$0(PulseSfx pulseSfx) {
        PulseSfx.play$default(pulseSfx, PulseFx.PULSE, 0.0f, 0.0f, 6, null);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$1(PulseSfx pulseSfx) {
        pulseSfx.play(PulseFx.CHARGE, 1.4f, 0.9f);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$2(PulseSfx pulseSfx) {
        pulseSfx.play(PulseFx.RISER, 0.5f, 0.9f);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$3(Context context, PulseSfx pulseSfx) {
        InvasionAnimationOverlayKt.playInvasionSound(context);
        pulseSfx.play(PulseFx.IMPACT, 1.0f, 1.0f);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$4(PulseSfx pulseSfx) {
        pulseSfx.play(PulseFx.CHIME, 1.0f, 0.9f);
        return Unit.INSTANCE;
    }
}
