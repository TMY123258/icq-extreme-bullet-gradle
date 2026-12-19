package com.icq.wd.ui.screens;

import android.content.Context;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableState;
import com.icq.wd.service.SecureApiClient;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TaskCenterScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.TaskCenterScreenKt$TaskCenterScreen$4$1$8$2$1$1$5$1$1", f = "TaskCenterScreen.kt", i = {1, 1, 1, 1, 1, 1}, l = {1695, 1703}, m = "invokeSuspend", n = {"res", "prize", "targetBase", "cur", "tgt", "delta"}, s = {"L$0", "L$1", "F$0", "F$1", "F$2", "F$3"})
/* loaded from: classes3.dex */
final class TaskCenterScreenKt$TaskCenterScreen$4$1$8$2$1$1$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<SecureApiClient.PrizeInfo> $prizeResult$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $rot;
    final /* synthetic */ MutableState<Boolean> $spinning$delegate;
    float F$0;
    float F$1;
    float F$2;
    float F$3;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskCenterScreenKt$TaskCenterScreen$4$1$8$2$1$1$5$1$1(Context context, Animatable<Float, AnimationVector1D> animatable, MutableState<SecureApiClient.PrizeInfo> mutableState, MutableState<Boolean> mutableState2, Continuation<? super TaskCenterScreenKt$TaskCenterScreen$4$1$8$2$1$1$5$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$rot = animatable;
        this.$prizeResult$delegate = mutableState;
        this.$spinning$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskCenterScreenKt$TaskCenterScreen$4$1$8$2$1$1$5$1$1(this.$context, this.$rot, this.$prizeResult$delegate, this.$spinning$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskCenterScreenKt$TaskCenterScreen$4$1$8$2$1$1$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x003d, code lost:
    
        if (r2 == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00d2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        return null;
    }
}
