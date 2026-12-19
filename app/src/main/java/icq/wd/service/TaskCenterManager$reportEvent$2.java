package com.icq.wd.service;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.icq.wd.service.SecureApiClient;
import com.icq.wd.service.TaskCenterManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TaskCenterManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/TaskCenterManager$TaskSnapshot;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.TaskCenterManager$reportEvent$2", f = "TaskCenterManager.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class TaskCenterManager$reportEvent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TaskCenterManager.TaskSnapshot>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $event;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskCenterManager$reportEvent$2(Context context, String str, Continuation<? super TaskCenterManager$reportEvent$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$event = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskCenterManager$reportEvent$2(this.$context, this.$event, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TaskCenterManager.TaskSnapshot> continuation) {
        return ((TaskCenterManager$reportEvent$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SecureApiClient.TaskState taskState;
        MutableState mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = SecureApiClient.INSTANCE.taskEvent(this.$context, this.$event, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            taskState = (SecureApiClient.TaskState) obj;
        } catch (Exception e) {
            Logger.INSTANCE.w("TaskCenterManager reportEvent(" + this.$event + ") 异常: " + e.getMessage());
            taskState = null;
        }
        if (taskState == null) {
            TaskCenterManager.INSTANCE.enqueuePending(this.$context, this.$event);
            Logger.INSTANCE.i("TaskCenterManager " + this.$event + " 上报失败已入队（离线兜底）");
        } else if (Intrinsics.areEqual(taskState.getStatus(), "ok")) {
            TaskCenterManager.INSTANCE.applyState(this.$context, taskState);
            if (!taskState.getNewMedals().isEmpty()) {
                Logger.INSTANCE.i("TaskCenterManager " + this.$event + " 解锁勋章: " + CollectionsKt.joinToString$default(taskState.getNewMedals(), null, null, null, 0, null, null, 63, null));
            }
        } else {
            Logger.INSTANCE.w("TaskCenterManager " + this.$event + " 被拒: " + taskState.getMessage());
        }
        mutableState = TaskCenterManager._state;
        return mutableState.getValue();
    }
}
