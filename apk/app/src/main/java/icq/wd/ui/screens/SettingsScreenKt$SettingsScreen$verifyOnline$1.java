package com.icq.wd.ui.screens;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.icq.wd.service.LicenseManager;
import com.icq.wd.service.Logger;
import com.icq.wd.service.VerifyOutcome;
import com.icq.wd.utils.CustomToast;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SettingsScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.SettingsScreenKt$SettingsScreen$verifyOnline$1", f = "SettingsScreen.kt", i = {}, l = {492}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class SettingsScreenKt$SettingsScreen$verifyOnline$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $isVerifying$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsScreenKt$SettingsScreen$verifyOnline$1(Context context, MutableState<Boolean> mutableState, Continuation<? super SettingsScreenKt$SettingsScreen$verifyOnline$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$isVerifying$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsScreenKt$SettingsScreen$verifyOnline$1(this.$context, this.$isVerifying$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsScreenKt$SettingsScreen$verifyOnline$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VerifyOutcome verifyOutcome;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = LicenseManager.INSTANCE.verifyAndApply(this.$context, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            verifyOutcome = (VerifyOutcome) obj;
        } catch (Exception unused) {
            verifyOutcome = VerifyOutcome.NetworkError.INSTANCE;
        }
        SettingsScreenKt.SettingsScreen$lambda$10(this.$isVerifying$delegate, false);
        if (verifyOutcome instanceof VerifyOutcome.Valid) {
            int remainingDays = ((VerifyOutcome.Valid) verifyOutcome).getRemainingDays();
            CustomToast.INSTANCE.show(this.$context, remainingDays > 0 ? "验证通过 · 剩余 " + remainingDays + " 天" : "验证通过 · 授权有效");
            Logger.INSTANCE.i("设置页 - 在线验证通过, 剩余" + remainingDays + "天");
        } else if (verifyOutcome instanceof VerifyOutcome.NetworkError) {
            CustomToast.INSTANCE.show(this.$context, "网络异常，保留本地授权");
            Logger.INSTANCE.w("设置页 - 在线验证网络异常");
        } else if (verifyOutcome instanceof VerifyOutcome.Expired) {
            CustomToast.INSTANCE.show(this.$context, "授权已过期，重新输入卡密即可恢复");
            Logger.INSTANCE.w("设置页 - 在线验证：授权已过期");
        } else {
            if (!(verifyOutcome instanceof VerifyOutcome.Revoked)) {
                throw new NoWhenBranchMatchedException();
            }
            String reason = ((VerifyOutcome.Revoked) verifyOutcome).getReason();
            if (StringsKt.isBlank(reason)) {
                reason = "卡密无效或已被撤销";
            }
            String str = reason;
            CustomToast.INSTANCE.show(this.$context, str);
            Logger.INSTANCE.w("设置页 - 在线验证失败，本地授权已清除: " + str);
        }
        return Unit.INSTANCE;
    }
}
