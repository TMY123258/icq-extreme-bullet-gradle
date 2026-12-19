package com.icq.wd;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.MainActivityKt$App$8$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class MainActivityKt$App$8$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $anyDialogShown;
    final /* synthetic */ MutableState<Boolean> $isForceUpdate$delegate;
    final /* synthetic */ MutableState<Boolean> $pendingAnnounce$delegate;
    final /* synthetic */ MutableState<Boolean> $pendingUpdate$delegate;
    final /* synthetic */ MutableState<Boolean> $pendingVerify$delegate;
    final /* synthetic */ MutableState<Boolean> $showAnnounceDialog$delegate;
    final /* synthetic */ MutableState<Boolean> $showUpdateDialog$delegate;
    final /* synthetic */ MutableState<Boolean> $showVerifyDialog$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$App$8$1(boolean z, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, Continuation<? super MainActivityKt$App$8$1> continuation) {
        super(2, continuation);
        this.$anyDialogShown = z;
        this.$pendingUpdate$delegate = mutableState;
        this.$isForceUpdate$delegate = mutableState2;
        this.$showUpdateDialog$delegate = mutableState3;
        this.$pendingVerify$delegate = mutableState4;
        this.$showVerifyDialog$delegate = mutableState5;
        this.$pendingAnnounce$delegate = mutableState6;
        this.$showAnnounceDialog$delegate = mutableState7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$App$8$1(this.$anyDialogShown, this.$pendingUpdate$delegate, this.$isForceUpdate$delegate, this.$showUpdateDialog$delegate, this.$pendingVerify$delegate, this.$showVerifyDialog$delegate, this.$pendingAnnounce$delegate, this.$showAnnounceDialog$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$App$8$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean App$lambda$85;
        boolean App$lambda$88;
        boolean App$lambda$82;
        boolean App$lambda$852;
        boolean App$lambda$49;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$anyDialogShown) {
            return Unit.INSTANCE;
        }
        App$lambda$85 = MainActivityKt.App$lambda$85(this.$pendingUpdate$delegate);
        if (App$lambda$85) {
            App$lambda$49 = MainActivityKt.App$lambda$49(this.$isForceUpdate$delegate);
            if (App$lambda$49) {
                MainActivityKt.App$lambda$86(this.$pendingUpdate$delegate, false);
                MainActivityKt.App$lambda$47(this.$showUpdateDialog$delegate, true);
                return Unit.INSTANCE;
            }
        }
        App$lambda$88 = MainActivityKt.App$lambda$88(this.$pendingVerify$delegate);
        if (App$lambda$88) {
            MainActivityKt.App$lambda$89(this.$pendingVerify$delegate, false);
            MainActivityKt.App$lambda$79(this.$showVerifyDialog$delegate, true);
        } else {
            App$lambda$82 = MainActivityKt.App$lambda$82(this.$pendingAnnounce$delegate);
            if (App$lambda$82) {
                MainActivityKt.App$lambda$83(this.$pendingAnnounce$delegate, false);
                MainActivityKt.App$lambda$41(this.$showAnnounceDialog$delegate, true);
            } else {
                App$lambda$852 = MainActivityKt.App$lambda$85(this.$pendingUpdate$delegate);
                if (App$lambda$852) {
                    MainActivityKt.App$lambda$86(this.$pendingUpdate$delegate, false);
                    MainActivityKt.App$lambda$47(this.$showUpdateDialog$delegate, true);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
