package com.icq.wd.ui.screens;

import android.content.Context;
import com.icq.wd.service.SecureApiClient;
import com.icq.wd.service.TaskCenterManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TaskCenterScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/SecureApiClient$FeedbackState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.TaskCenterScreenKt$TaskCenterScreen$3$1$feedbackJob$1", f = "TaskCenterScreen.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class TaskCenterScreenKt$TaskCenterScreen$3$1$feedbackJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SecureApiClient.FeedbackState>, Object> {
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskCenterScreenKt$TaskCenterScreen$3$1$feedbackJob$1(Context context, Continuation<? super TaskCenterScreenKt$TaskCenterScreen$3$1$feedbackJob$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskCenterScreenKt$TaskCenterScreen$3$1$feedbackJob$1(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SecureApiClient.FeedbackState> continuation) {
        return ((TaskCenterScreenKt$TaskCenterScreen$3$1$feedbackJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        Object syncFeedback = TaskCenterManager.INSTANCE.syncFeedback(this.$context, this);
        return syncFeedback == coroutine_suspended ? coroutine_suspended : syncFeedback;
    }
}
