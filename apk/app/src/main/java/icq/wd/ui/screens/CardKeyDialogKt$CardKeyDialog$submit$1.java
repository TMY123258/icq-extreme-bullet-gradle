package com.icq.wd.ui.screens;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import com.icq.wd.service.LicenseManager;

/* compiled from: CardKeyDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.CardKeyDialogKt$CardKeyDialog$submit$1", f = "CardKeyDialog.kt", i = {1}, l = {220, 233}, m = "invokeSuspend", n = {"result"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class CardKeyDialogKt$CardKeyDialog$submit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $cardKey$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $isVerifying$delegate;
    final /* synthetic */ Function0<Unit> $onActivated;
    final /* synthetic */ Function0<Unit> $onDismiss;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ MutableState<Color> $statusColor$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CardKeyDialogKt$CardKeyDialog$submit$1(Context context, Function0<Unit> function0, Function0<Unit> function02, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<Color> mutableState4, Continuation<? super CardKeyDialogKt$CardKeyDialog$submit$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$onDismiss = function0;
        this.$onActivated = function02;
        this.$cardKey$delegate = mutableState;
        this.$isVerifying$delegate = mutableState2;
        this.$status$delegate = mutableState3;
        this.$statusColor$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardKeyDialogKt$CardKeyDialog$submit$1(this.$context, this.$onDismiss, this.$onActivated, this.$cardKey$delegate, this.$isVerifying$delegate, this.$status$delegate, this.$statusColor$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CardKeyDialogKt$CardKeyDialog$submit$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00b6, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(800, r7) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00b8, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r8 == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$isVerifying$delegate.setValue(true);
        String km = this.$cardKey$delegate.getValue();
        Object r = LicenseManager.INSTANCE.activateCard(this.$context, km, this);
        if (r == coroutine_suspended) {
            return coroutine_suspended;
        }
        com.icq.wd.service.CardActivationResult result = (com.icq.wd.service.CardActivationResult) r;
        this.$isVerifying$delegate.setValue(false);
        if (Intrinsics.areEqual(result.getStatus(), "ok")) {
            this.$status$delegate.setValue("(*´▽`*) 验证通过！进入...");
            this.$statusColor$delegate.setValue(com.icq.wd.ui.theme.Gold.INSTANCE.m8436getSuccess0d7_KjU());
            com.icq.wd.service.Logger.INSTANCE.i("卡密弹窗 - 激活成功 type=" + result.getCardType());
            com.icq.wd.service.AppSfx.INSTANCE.playSuccess();
            com.icq.wd.utils.CustomToast.INSTANCE.show(this.$context, result.getMessage());
            this.$onActivated.invoke();
            this.label = 1;
            Object d = kotlinx.coroutines.DelayKt.delay(800L, this);
            if (d == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            this.$status$delegate.setValue(result.getMessage());
            this.$statusColor$delegate.setValue(com.icq.wd.ui.theme.Gold.INSTANCE.m8440getDanger0d7_KjU());
            this.$onDismiss.invoke();
            return Unit.INSTANCE;
        }
        this.$onDismiss.invoke();
        return Unit.INSTANCE;
    }
}
