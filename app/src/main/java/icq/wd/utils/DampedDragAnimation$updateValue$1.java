package com.icq.wd.utils;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.SpringSpec;
import com.icq.wd.utils.DampedDragAnimation$updateValue$1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DampedDragAnimation.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.utils.DampedDragAnimation$updateValue$1", f = "DampedDragAnimation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class DampedDragAnimation$updateValue$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $targetValue;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DampedDragAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DampedDragAnimation$updateValue$1(DampedDragAnimation dampedDragAnimation, float f, Continuation<? super DampedDragAnimation$updateValue$1> continuation) {
        super(2, continuation);
        this.this$0 = dampedDragAnimation;
        this.$targetValue = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DampedDragAnimation$updateValue$1 dampedDragAnimation$updateValue$1 = new DampedDragAnimation$updateValue$1(this.this$0, this.$targetValue, continuation);
        dampedDragAnimation$updateValue$1.L$0 = obj;
        return dampedDragAnimation$updateValue$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DampedDragAnimation$updateValue$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: DampedDragAnimation.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.icq.wd.utils.DampedDragAnimation$updateValue$1$1", f = "DampedDragAnimation.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.icq.wd.utils.DampedDragAnimation$updateValue$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ float $targetValue;
        int label;
        final /* synthetic */ DampedDragAnimation this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DampedDragAnimation dampedDragAnimation, float f, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = dampedDragAnimation;
            this.$targetValue = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$targetValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        static final Unit invokeSuspend$lambda$0(DampedDragAnimation dampedDragAnimation, Animatable animatable) {
            dampedDragAnimation.updateVelocity();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Animatable animatable;
            SpringSpec springSpec;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                animatable = this.this$0.valueAnimation;
                Float boxFloat = Boxing.boxFloat(this.$targetValue);
                springSpec = this.this$0.valueAnimationSpec;
                SpringSpec springSpec2 = springSpec;
                final DampedDragAnimation dampedDragAnimation = this.this$0;
                this.label = 1;
                if (Animatable.animateTo$default(animatable, boxFloat, springSpec2, null, new Function1() { // from class: com.icq.wd.utils.DampedDragAnimation$updateValue$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return DampedDragAnimation$updateValue$1.AnonymousClass1.invokeSuspend$lambda$0(DampedDragAnimation.this, (Animatable) obj2);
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
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.this$0, this.$targetValue, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
