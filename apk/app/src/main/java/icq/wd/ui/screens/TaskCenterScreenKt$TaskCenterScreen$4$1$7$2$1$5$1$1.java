package com.icq.wd.ui.screens;

import android.content.Context;
import com.icq.wd.service.SecureApiClient;
import com.icq.wd.service.TaskCenterManager;
import com.icq.wd.utils.CustomToast;
import java.util.Map;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.TaskCenterScreenKt$TaskCenterScreen$4$1$7$2$1$5$1$1", f = "TaskCenterScreen.kt", i = {}, l = {1530}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class TaskCenterScreenKt$TaskCenterScreen$4$1$7$2$1$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $alreadyDone;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskCenterScreenKt$TaskCenterScreen$4$1$7$2$1$5$1$1(Context context, boolean z, Continuation<? super TaskCenterScreenKt$TaskCenterScreen$4$1$7$2$1$5$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$alreadyDone = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskCenterScreenKt$TaskCenterScreen$4$1$7$2$1$5$1$1(this.$context, this.$alreadyDone, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskCenterScreenKt$TaskCenterScreen$4$1$7$2$1$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SecureApiClient.TaskState s;
        Map<String, SecureApiClient.TaskInfo> tasks;
        SecureApiClient.TaskInfo taskInfo;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = TaskCenterManager.INSTANCE.reportEvent(this.$context, "share", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        TaskCenterManager.TaskSnapshot taskSnapshot = (TaskCenterManager.TaskSnapshot) obj;
        if (!this.$alreadyDone && (s = taskSnapshot.getS()) != null && (tasks = s.getTasks()) != null && (taskInfo = tasks.get("share")) != null && taskInfo.getDone()) {
            CustomToast.INSTANCE.show(this.$context, "分享任务已记录 · 去领金币吧");
        }
        return Unit.INSTANCE;
    }
}
