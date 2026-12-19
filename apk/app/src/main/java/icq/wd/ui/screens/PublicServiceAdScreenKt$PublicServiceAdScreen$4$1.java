package com.icq.wd.ui.screens;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PublicServiceAdScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.PublicServiceAdScreenKt$PublicServiceAdScreen$4$1", f = "PublicServiceAdScreen.kt", i = {0}, l = {490}, m = "invokeSuspend", n = {"startNs"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class PublicServiceAdScreenKt$PublicServiceAdScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $finish;
    final /* synthetic */ MutableIntState $remain$delegate;
    final /* synthetic */ MutableFloatState $t;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PublicServiceAdScreenKt$PublicServiceAdScreen$4$1(MutableFloatState mutableFloatState, Function0<Unit> function0, MutableIntState mutableIntState, Continuation<? super PublicServiceAdScreenKt$PublicServiceAdScreen$4$1> continuation) {
        super(2, continuation);
        this.$t = mutableFloatState;
        this.$finish = function0;
        this.$remain$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublicServiceAdScreenKt$PublicServiceAdScreen$4$1(this.$t, this.$finish, this.$remain$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PublicServiceAdScreenKt$PublicServiceAdScreen$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x003c -> B:5:0x003f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$0(Ref.LongRef longRef, MutableFloatState mutableFloatState, MutableIntState mutableIntState, long j) {
        int PublicServiceAdScreen$lambda$22;
        if (longRef.element < 0) {
            longRef.element = j;
        }
        float f = (j - longRef.element) / 1.0E9f;
        mutableFloatState.setFloatValue(f >= 5.0f ? 5.0f : f);
        int coerceIn = RangesKt.coerceIn((int) (5.0f - f), 1, 5);
        PublicServiceAdScreen$lambda$22 = PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$22(mutableIntState);
        if (coerceIn != PublicServiceAdScreen$lambda$22) {
            mutableIntState.setIntValue(coerceIn);
        }
        return Unit.INSTANCE;
    }
}
