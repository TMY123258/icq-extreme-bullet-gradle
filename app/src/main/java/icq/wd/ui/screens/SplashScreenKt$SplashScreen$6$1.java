package com.icq.wd.ui.screens;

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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SplashScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.SplashScreenKt$SplashScreen$6$1", f = "SplashScreen.kt", i = {}, l = {2434}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class SplashScreenKt$SplashScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Function1<SecureApiClient.ServerResponse, Unit> $onServerResponse;
    final /* synthetic */ MutableState<Integer> $retryTrigger$delegate;
    final /* synthetic */ MutableState<Boolean> $serverDone$delegate;
    final /* synthetic */ MutableState<String> $serverError$delegate;
    final /* synthetic */ MutableState<SecureApiClient.ServerResponse> $serverResult$delegate;
    final /* synthetic */ MutableState<Boolean> $showBanDialog$delegate;
    final /* synthetic */ MutableState<Boolean> $showErrorDialog$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SplashScreenKt$SplashScreen$6$1(MutableState<Integer> mutableState, Function1<? super SecureApiClient.ServerResponse, Unit> function1, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<SecureApiClient.ServerResponse> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, Context context, Continuation<? super SplashScreenKt$SplashScreen$6$1> continuation) {
        super(2, continuation);
        this.$retryTrigger$delegate = mutableState;
        this.$onServerResponse = function1;
        this.$serverDone$delegate = mutableState2;
        this.$serverError$delegate = mutableState3;
        this.$serverResult$delegate = mutableState4;
        this.$showErrorDialog$delegate = mutableState5;
        this.$showBanDialog$delegate = mutableState6;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SplashScreenKt$SplashScreen$6$1(this.$retryTrigger$delegate, this.$onServerResponse, this.$serverDone$delegate, this.$serverError$delegate, this.$serverResult$delegate, this.$showErrorDialog$delegate, this.$showBanDialog$delegate, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SplashScreenKt$SplashScreen$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int SplashScreen$lambda$151;
        Object SplashScreen$requestServer;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SplashScreen$lambda$151 = SplashScreenKt.SplashScreen$lambda$151(this.$retryTrigger$delegate);
            if (SplashScreen$lambda$151 > 0) {
                this.label = 1;
                SplashScreen$requestServer = SplashScreenKt.SplashScreen$requestServer(this.$onServerResponse, this.$serverDone$delegate, this.$serverError$delegate, this.$serverResult$delegate, this.$showErrorDialog$delegate, this.$showBanDialog$delegate, this.$context, true, this);
                if (SplashScreen$requestServer == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
