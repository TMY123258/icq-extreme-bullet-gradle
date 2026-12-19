package com.icq.wd.service;

import android.content.Context;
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

/* compiled from: SecureApiClient.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/SecureApiClient$ServerResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.SecureApiClient$checkServer$1", f = "SecureApiClient.kt", i = {}, l = {729}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class SecureApiClient$checkServer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SecureApiClient.ServerResponse>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $versionCode;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SecureApiClient$checkServer$1(Context context, int i, Continuation<? super SecureApiClient$checkServer$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$versionCode = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SecureApiClient$checkServer$1(this.$context, this.$versionCode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SecureApiClient.ServerResponse> continuation) {
        return ((SecureApiClient$checkServer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Object checkServerSuspend = SecureApiClient.INSTANCE.checkServerSuspend(this.$context, this.$versionCode, this);
        return checkServerSuspend == coroutine_suspended ? coroutine_suspended : checkServerSuspend;
    }
}
