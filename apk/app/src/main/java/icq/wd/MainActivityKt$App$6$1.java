package com.icq.wd;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.MainActivityKt$App$6$1", f = "MainActivity.kt", i = {0, 1}, l = {767, 771}, m = "invokeSuspend", n = {"activated", "activated"}, s = {"Z$0", "Z$0"})
/* loaded from: classes3.dex */
final class MainActivityKt$App$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $pendingVerify$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<String> $serverAnnouncement$delegate;
    final /* synthetic */ MutableState<Boolean> $showAd$delegate;
    final /* synthetic */ MutableState<Boolean> $showSplash$delegate;
    final /* synthetic */ MutableState<Boolean> $showVerifyDialog$delegate;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$App$6$1(Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, CoroutineScope coroutineScope, MutableState<String> mutableState5, Continuation<? super MainActivityKt$App$6$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$showSplash$delegate = mutableState;
        this.$showAd$delegate = mutableState2;
        this.$showVerifyDialog$delegate = mutableState3;
        this.$pendingVerify$delegate = mutableState4;
        this.$scope = coroutineScope;
        this.$serverAnnouncement$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$App$6$1(this.$context, this.$showSplash$delegate, this.$showAd$delegate, this.$showVerifyDialog$delegate, this.$pendingVerify$delegate, this.$scope, this.$serverAnnouncement$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$App$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(500, r4) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(1500, r4) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$showSplash$delegate.setValue(false);
        this.$pendingVerify$delegate.setValue(false);
        return Unit.INSTANCE;
    }
}
