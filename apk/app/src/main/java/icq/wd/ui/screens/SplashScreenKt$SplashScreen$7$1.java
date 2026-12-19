package com.icq.wd.ui.screens;

import androidx.compose.runtime.MutableState;
import com.icq.wd.service.SecureApiClient;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SplashScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.SplashScreenKt$SplashScreen$7$1", f = "SplashScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class SplashScreenKt$SplashScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $introDone$delegate;
    final /* synthetic */ Function0<Unit> $onFinished;
    final /* synthetic */ MutableState<SecureApiClient.ServerResponse> $serverResult$delegate;
    final /* synthetic */ MutableState<Boolean> $showBanDialog$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SplashScreenKt$SplashScreen$7$1(Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<SecureApiClient.ServerResponse> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super SplashScreenKt$SplashScreen$7$1> continuation) {
        super(2, continuation);
        this.$onFinished = function0;
        this.$introDone$delegate = mutableState;
        this.$serverResult$delegate = mutableState2;
        this.$showBanDialog$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SplashScreenKt$SplashScreen$7$1(this.$onFinished, this.$introDone$delegate, this.$serverResult$delegate, this.$showBanDialog$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SplashScreenKt$SplashScreen$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean SplashScreen$lambda$147;
        SecureApiClient.ServerResponse SplashScreen$lambda$129;
        boolean SplashScreen$lambda$141;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SplashScreen$lambda$147 = SplashScreenKt.SplashScreen$lambda$147(this.$introDone$delegate);
            if (SplashScreen$lambda$147) {
                SplashScreen$lambda$129 = SplashScreenKt.SplashScreen$lambda$129(this.$serverResult$delegate);
                if (SplashScreen$lambda$129 != null) {
                    SplashScreen$lambda$141 = SplashScreenKt.SplashScreen$lambda$141(this.$showBanDialog$delegate);
                    if (!SplashScreen$lambda$141) {
                        this.$onFinished.invoke();
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
