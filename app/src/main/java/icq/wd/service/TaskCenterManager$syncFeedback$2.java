package com.icq.wd.service;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.icq.wd.service.SecureApiClient;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TaskCenterManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/SecureApiClient$FeedbackState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.TaskCenterManager$syncFeedback$2", f = "TaskCenterManager.kt", i = {}, l = {264}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class TaskCenterManager$syncFeedback$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SecureApiClient.FeedbackState>, Object> {
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskCenterManager$syncFeedback$2(Context context, Continuation<? super TaskCenterManager$syncFeedback$2> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskCenterManager$syncFeedback$2(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SecureApiClient.FeedbackState> continuation) {
        return ((TaskCenterManager$syncFeedback$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SecureApiClient.FeedbackState feedbackState;
        MutableState mutableState;
        MutableState mutableState2;
        MutableState mutableState3;
        MutableState mutableState4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = SecureApiClient.INSTANCE.feedbackState(this.$context, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            feedbackState = (SecureApiClient.FeedbackState) obj;
        } catch (Exception e) {
            Logger.INSTANCE.e("TaskCenterManager syncFeedback 异常: " + e.getMessage());
            feedbackState = null;
        }
        if (feedbackState == null) {
            mutableState3 = TaskCenterManager._feedback;
            if (!((SecureApiClient.FeedbackState) mutableState3.getValue()).getLoaded()) {
                mutableState4 = TaskCenterManager._feedback;
                mutableState4.setValue(new SecureApiClient.FeedbackState("error", "网络异常，反馈状态未同步", 0, 0, 0, 0, false, null, null, 0, true, 1020, null));
            }
        } else {
            mutableState = TaskCenterManager._feedback;
            mutableState.setValue(feedbackState);
        }
        mutableState2 = TaskCenterManager._feedback;
        return mutableState2.getValue();
    }
}
