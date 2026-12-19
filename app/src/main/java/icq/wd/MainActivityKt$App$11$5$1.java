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
@DebugMetadata(c = "com.icq.wd.MainActivityKt$App$11$5$1", f = "MainActivity.kt", i = {}, l = {955}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class MainActivityKt$App$11$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $isForceUpdate$delegate;
    final /* synthetic */ MutableState<Boolean> $pendingUpdate$delegate;
    final /* synthetic */ MutableState<Boolean> $showAd$delegate;
    final /* synthetic */ MutableState<Boolean> $showSplash$delegate;
    final /* synthetic */ MutableState<Boolean> $showUpdateDialog$delegate;
    final /* synthetic */ MutableState<String> $updateContent$delegate;
    final /* synthetic */ MutableState<String> $updateUrl$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$App$11$5$1(Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, Continuation<? super MainActivityKt$App$11$5$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$showSplash$delegate = mutableState;
        this.$showAd$delegate = mutableState2;
        this.$showUpdateDialog$delegate = mutableState3;
        this.$isForceUpdate$delegate = mutableState4;
        this.$updateUrl$delegate = mutableState5;
        this.$updateContent$delegate = mutableState6;
        this.$pendingUpdate$delegate = mutableState7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$App$11$5$1(this.$context, this.$showSplash$delegate, this.$showAd$delegate, this.$showUpdateDialog$delegate, this.$isForceUpdate$delegate, this.$updateUrl$delegate, this.$updateContent$delegate, this.$pendingUpdate$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$App$11$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0030 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:6:0x0028, B:12:0x0030, B:14:0x0038, B:16:0x0042, B:18:0x004a, B:20:0x0052, B:22:0x0060), top: B:5:0x0028 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0025 -> B:5:0x0028). Please report as a decompilation issue!!! */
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
        if (this.$isForceUpdate$delegate.getValue().booleanValue()) {
            this.$showUpdateDialog$delegate.setValue(true);
            this.$updateContent$delegate.setValue(this.$updateContent$delegate.getValue());
            this.$updateUrl$delegate.setValue(this.$updateUrl$delegate.getValue());
            this.$showSplash$delegate.setValue(false);
            return Unit.INSTANCE;
        }
        if (this.$pendingUpdate$delegate.getValue().booleanValue()) {
            this.$showUpdateDialog$delegate.setValue(true);
            this.$showSplash$delegate.setValue(false);
            return Unit.INSTANCE;
        }
        this.$showSplash$delegate.setValue(false);
        return Unit.INSTANCE;
    }
}
