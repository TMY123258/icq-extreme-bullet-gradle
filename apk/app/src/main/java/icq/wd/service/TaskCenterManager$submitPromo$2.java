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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/SecureApiClient$PromoState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.TaskCenterManager$submitPromo$2", f = "TaskCenterManager.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class TaskCenterManager$submitPromo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SecureApiClient.PromoState>, Object> {
    final /* synthetic */ String $contentUrl;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $nickname;
    final /* synthetic */ String $note;
    final /* synthetic */ String $platform;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskCenterManager$submitPromo$2(Context context, String str, String str2, String str3, String str4, Continuation<? super TaskCenterManager$submitPromo$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$platform = str;
        this.$contentUrl = str2;
        this.$nickname = str3;
        this.$note = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskCenterManager$submitPromo$2(this.$context, this.$platform, this.$contentUrl, this.$nickname, this.$note, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SecureApiClient.PromoState> continuation) {
        return ((TaskCenterManager$submitPromo$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SecureApiClient.PromoState promoState;
        MutableState mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = SecureApiClient.INSTANCE.promoSubmit(this.$context, this.$platform, this.$contentUrl, this.$nickname, this.$note, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            promoState = (SecureApiClient.PromoState) obj;
        } catch (Exception e) {
            Logger.INSTANCE.e("TaskCenterManager submitPromo 异常: " + e.getMessage());
            promoState = null;
        }
        if (promoState != null) {
            mutableState = TaskCenterManager._promo;
            mutableState.setValue(promoState);
            return promoState;
        }
        return new SecureApiClient.PromoState("error", "网络异常，提交失败", 0, false, null, null, null, true, 124, null);
    }
}
