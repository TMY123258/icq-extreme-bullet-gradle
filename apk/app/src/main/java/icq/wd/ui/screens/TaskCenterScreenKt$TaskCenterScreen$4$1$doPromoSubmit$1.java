package com.icq.wd.ui.screens;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.icq.wd.service.SecureApiClient;
import com.icq.wd.service.TaskCenterManager;
import com.icq.wd.utils.CustomToast;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TaskCenterScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.TaskCenterScreenKt$TaskCenterScreen$4$1$doPromoSubmit$1", f = "TaskCenterScreen.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class TaskCenterScreenKt$TaskCenterScreen$4$1$doPromoSubmit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $armWithdraw$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $promoNick$delegate;
    final /* synthetic */ MutableState<String> $promoNote$delegate;
    final /* synthetic */ MutableState<String> $promoPlatform$delegate;
    final /* synthetic */ MutableState<Boolean> $promoSubmitting$delegate;
    final /* synthetic */ MutableState<String> $promoUrl$delegate;
    final /* synthetic */ MutableState<Boolean> $showPromoForm$delegate;
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskCenterScreenKt$TaskCenterScreen$4$1$doPromoSubmit$1(Context context, String str, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, Continuation<? super TaskCenterScreenKt$TaskCenterScreen$4$1$doPromoSubmit$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$url = str;
        this.$promoPlatform$delegate = mutableState;
        this.$promoNick$delegate = mutableState2;
        this.$promoNote$delegate = mutableState3;
        this.$promoSubmitting$delegate = mutableState4;
        this.$showPromoForm$delegate = mutableState5;
        this.$promoUrl$delegate = mutableState6;
        this.$armWithdraw$delegate = mutableState7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskCenterScreenKt$TaskCenterScreen$4$1$doPromoSubmit$1(this.$context, this.$url, this.$promoPlatform$delegate, this.$promoNick$delegate, this.$promoNote$delegate, this.$promoSubmitting$delegate, this.$showPromoForm$delegate, this.$promoUrl$delegate, this.$armWithdraw$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskCenterScreenKt$TaskCenterScreen$4$1$doPromoSubmit$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String TaskCenterScreen$lambda$290$lambda$269$lambda$27;
        String TaskCenterScreen$lambda$290$lambda$269$lambda$33;
        String TaskCenterScreen$lambda$290$lambda$269$lambda$36;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TaskCenterManager taskCenterManager = TaskCenterManager.INSTANCE;
            Context context = this.$context;
            TaskCenterScreen$lambda$290$lambda$269$lambda$27 = TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$27(this.$promoPlatform$delegate);
            String str = this.$url;
            TaskCenterScreen$lambda$290$lambda$269$lambda$33 = TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$33(this.$promoNick$delegate);
            String obj2 = StringsKt.trim((CharSequence) TaskCenterScreen$lambda$290$lambda$269$lambda$33).toString();
            TaskCenterScreen$lambda$290$lambda$269$lambda$36 = TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$36(this.$promoNote$delegate);
            this.label = 1;
            obj = taskCenterManager.submitPromo(context, TaskCenterScreen$lambda$290$lambda$269$lambda$27, str, obj2, StringsKt.trim((CharSequence) TaskCenterScreen$lambda$290$lambda$269$lambda$36).toString(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SecureApiClient.PromoState promoState = (SecureApiClient.PromoState) obj;
        TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$40(this.$promoSubmitting$delegate, false);
        if (Intrinsics.areEqual(promoState.getStatus(), "ok")) {
            CustomToast.INSTANCE.show(this.$context, "提交成功 · 工单已生成，等待审核");
            TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$25(this.$showPromoForm$delegate, false);
            this.$promoUrl$delegate.setValue("");
            this.$promoNick$delegate.setValue("");
            this.$promoNote$delegate.setValue("");
            TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$43(this.$armWithdraw$delegate, false);
        } else {
            CustomToast customToast = CustomToast.INSTANCE;
            Context context2 = this.$context;
            String message = promoState.getMessage();
            if (StringsKt.isBlank(message)) {
                message = "提交失败，请稍后再试";
            }
            customToast.show(context2, message);
        }
        return Unit.INSTANCE;
    }
}
