package com.icq.wd.service;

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

/* compiled from: TaskCenterManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/TaskCenterManager$TaskSnapshot;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.TaskCenterManager$claim$2", f = "TaskCenterManager.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class TaskCenterManager$claim$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TaskCenterManager.TaskSnapshot>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $task;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskCenterManager$claim$2(Context context, String str, Continuation<? super TaskCenterManager$claim$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$task = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskCenterManager$claim$2(this.$context, this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TaskCenterManager.TaskSnapshot> continuation) {
        return ((TaskCenterManager$claim$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SecureApiClient.TaskState taskState;
        TaskCenterManager.TaskSnapshot mutate;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = SecureApiClient.INSTANCE.taskClaim(this.$context, this.$task, this);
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
            Logger.INSTANCE.e("TaskCenterManager claim 异常: " + e.getMessage());
            taskState = null;
        }
        mutate = TaskCenterManager.INSTANCE.mutate(this.$context, taskState, "网络异常，领取失败");
        return mutate;
    }
}
