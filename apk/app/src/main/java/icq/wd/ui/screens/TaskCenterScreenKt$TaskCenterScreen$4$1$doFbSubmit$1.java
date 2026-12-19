package com.icq.wd.ui.screens;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TaskCenterScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.TaskCenterScreenKt$TaskCenterScreen$4$1$doFbSubmit$1", f = "TaskCenterScreen.kt", i = {1, 1}, l = {302, 316}, m = "invokeSuspend", n = {"res", "bonus"}, s = {"L$0", "I$0"})
/* loaded from: classes3.dex */
final class TaskCenterScreenKt$TaskCenterScreen$4$1$doFbSubmit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $armFbWithdraw$delegate;
    final /* synthetic */ String $content;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $fbContact$delegate;
    final /* synthetic */ MutableState<String> $fbContent$delegate;
    final /* synthetic */ MutableState<Boolean> $fbSubmitting$delegate;
    final /* synthetic */ MutableState<String> $fbType$delegate;
    final /* synthetic */ MutableState<Boolean> $showFbForm$delegate;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskCenterScreenKt$TaskCenterScreen$4$1$doFbSubmit$1(Context context, String str, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, Continuation<? super TaskCenterScreenKt$TaskCenterScreen$4$1$doFbSubmit$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$content = str;
        this.$fbType$delegate = mutableState;
        this.$fbContact$delegate = mutableState2;
        this.$fbSubmitting$delegate = mutableState3;
        this.$showFbForm$delegate = mutableState4;
        this.$fbContent$delegate = mutableState5;
        this.$armFbWithdraw$delegate = mutableState6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskCenterScreenKt$TaskCenterScreen$4$1$doFbSubmit$1(this.$context, this.$content, this.$fbType$delegate, this.$fbContact$delegate, this.$fbSubmitting$delegate, this.$showFbForm$delegate, this.$fbContent$delegate, this.$armFbWithdraw$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskCenterScreenKt$TaskCenterScreen$4$1$doFbSubmit$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00d5, code lost:
    
        if (com.icq.wd.service.TaskCenterManager.INSTANCE.ensureSynced(r9.$context, r9) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00d7, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
    
        if (r10 == r0) goto L21;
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
        return Unit.INSTANCE;
    }
}
