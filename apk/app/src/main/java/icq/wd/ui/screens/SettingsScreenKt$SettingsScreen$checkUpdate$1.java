package com.icq.wd.ui.screens;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.icq.wd.service.Logger;
import com.icq.wd.service.SecureApiClient;
import com.icq.wd.service.UpdateGuard;
import com.icq.wd.utils.CustomToast;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SettingsScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.SettingsScreenKt$SettingsScreen$checkUpdate$1", f = "SettingsScreen.kt", i = {1}, l = {530, 531}, m = "invokeSuspend", n = {"resp"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class SettingsScreenKt$SettingsScreen$checkUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $appVersion;
    final /* synthetic */ int $appVersionCode;
    final /* synthetic */ MutableState<Boolean> $checkingUpdate$delegate;
    final /* synthetic */ Context $context;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsScreenKt$SettingsScreen$checkUpdate$1(Context context, int i, String str, MutableState<Boolean> mutableState, Continuation<? super SettingsScreenKt$SettingsScreen$checkUpdate$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$appVersionCode = i;
        this.$appVersion = str;
        this.$checkingUpdate$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsScreenKt$SettingsScreen$checkUpdate$1(this.$context, this.$appVersionCode, this.$appVersion, this.$checkingUpdate$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsScreenKt$SettingsScreen$checkUpdate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005f, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.icq.wd.ui.screens.SettingsScreenKt$SettingsScreen$checkUpdate$1.AnonymousClass1(r4, r10.$context, r10.$appVersionCode, r10.$appVersion, r10.$checkingUpdate$delegate, null), r10) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r11 == r0) goto L15;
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
        SettingsScreenKt.SettingsScreen$lambda$54(this.$checkingUpdate$delegate, true);
        Object r = SecureApiClient.INSTANCE.checkServerSuspend(this.$context, this.$appVersionCode, this);
        if (r == coroutine_suspended) {
            return coroutine_suspended;
        }
        SecureApiClient.ServerResponse resp = (SecureApiClient.ServerResponse) r;
        Object r2 = BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(),
                new SettingsScreenKt$SettingsScreen$checkUpdate$1.AnonymousClass1(resp, this.$context, this.$appVersionCode, this.$appVersion, this.$checkingUpdate$delegate, null), this);
        if (r2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* compiled from: SettingsScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.icq.wd.ui.screens.SettingsScreenKt$SettingsScreen$checkUpdate$1$1", f = "SettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.icq.wd.ui.screens.SettingsScreenKt$SettingsScreen$checkUpdate$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $appVersion;
        final /* synthetic */ int $appVersionCode;
        final /* synthetic */ MutableState<Boolean> $checkingUpdate$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ SecureApiClient.ServerResponse $resp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SecureApiClient.ServerResponse serverResponse, Context context, int i, String str, MutableState<Boolean> mutableState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$resp = serverResponse;
            this.$context = context;
            this.$appVersionCode = i;
            this.$appVersion = str;
            this.$checkingUpdate$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$resp, this.$context, this.$appVersionCode, this.$appVersion, this.$checkingUpdate$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SettingsScreenKt.SettingsScreen$lambda$54(this.$checkingUpdate$delegate, false);
                if (!Intrinsics.areEqual(this.$resp.getStatus(), "ok")) {
                    CustomToast customToast = CustomToast.INSTANCE;
                    Context context = this.$context;
                    String error = this.$resp.getError();
                    if (error == null) {
                        error = "网络异常";
                    }
                    customToast.show(context, "检查失败: " + error);
                } else if (this.$resp.getBanned()) {
                    CustomToast.INSTANCE.show(this.$context, "账号已被限制: " + this.$resp.getBanReason());
                    Logger.INSTANCE.w("设置页 - 设备被限制: " + this.$resp.getBanReason());
                } else if (UpdateGuard.INSTANCE.shouldPrompt(this.$resp, this.$appVersionCode) && !StringsKt.isBlank(this.$resp.getDownloadUrl())) {
                    CustomToast.INSTANCE.show(this.$context, "发现新版本 v" + this.$resp.getLatestVersionName());
                    Logger.INSTANCE.i("设置页 - 发现新版本 v" + this.$resp.getLatestVersionName());
                    SettingsScreenKt.SettingsScreen$openLink(this.$context, this.$resp.getDownloadUrl());
                } else {
                    CustomToast.INSTANCE.show(this.$context, "已是最新版本 v" + this.$appVersion);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
