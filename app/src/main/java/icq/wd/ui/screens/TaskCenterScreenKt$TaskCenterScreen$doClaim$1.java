package com.icq.wd.ui.screens;

import android.content.Context;
import com.icq.wd.service.SecureApiClient;
import com.icq.wd.service.TaskCenterManager;
import com.icq.wd.utils.CustomToast;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TaskCenterScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.TaskCenterScreenKt$TaskCenterScreen$doClaim$1", f = "TaskCenterScreen.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class TaskCenterScreenKt$TaskCenterScreen$doClaim$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $task;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskCenterScreenKt$TaskCenterScreen$doClaim$1(Context context, String str, Continuation<? super TaskCenterScreenKt$TaskCenterScreen$doClaim$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$task = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskCenterScreenKt$TaskCenterScreen$doClaim$1(this.$context, this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskCenterScreenKt$TaskCenterScreen$doClaim$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean TaskCenterScreen$toastErr;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = TaskCenterManager.INSTANCE.claim(this.$context, this.$task, this);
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
        TaskCenterScreen$toastErr = TaskCenterScreenKt.TaskCenterScreen$toastErr(this.$context, taskSnapshot);
        if (TaskCenterScreen$toastErr) {
            return Unit.INSTANCE;
        }
        SecureApiClient.TaskState s = taskSnapshot.getS();
        int gain = s != null ? s.getGain() : 0;
        if (gain > 0) {
            CustomToast.INSTANCE.show(this.$context, "金币 +" + gain + " 已到账");
        }
        SecureApiClient.TaskState s2 = taskSnapshot.getS();
        List<String> newMedals = s2 != null ? s2.getNewMedals() : null;
        if (newMedals == null) {
            newMedals = CollectionsKt.emptyList();
        }
        if (!newMedals.isEmpty()) {
            CustomToast.INSTANCE.show(this.$context, "解锁新勋章 " + newMedals.size() + " 枚！");
        }
        return Unit.INSTANCE;
    }
}
