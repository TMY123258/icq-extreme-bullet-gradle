package com.icq.wd.service;

import android.content.Context;
import com.icq.wd.data.UserPrefs;
import com.icq.wd.service.SecureApiClient;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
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

/* compiled from: LicenseManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/CardActivationResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.LicenseManager$activateCard$2", f = "LicenseManager.kt", i = {0}, l = {280}, m = "invokeSuspend", n = {"normalized"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class LicenseManager$activateCard$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CardActivationResult>, Object> {
    final /* synthetic */ String $cardKey;
    final /* synthetic */ Context $context;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LicenseManager$activateCard$2(Context context, String str, Continuation<? super LicenseManager$activateCard$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$cardKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LicenseManager$activateCard$2(this.$context, this.$cardKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CardActivationResult> continuation) {
        return ((LicenseManager$activateCard$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.icq.wd.data.UserPrefs] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v17, types: [com.icq.wd.service.SecureApiClient] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SecureApiClient.ActivateResult activateResult;
        Object r1;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LicenseManager.INSTANCE.attach(this.$context);
                String normalizeCardKey = LicenseManager.INSTANCE.normalizeCardKey(this.$cardKey);
                if (((CharSequence) normalizeCardKey).length() == 0) {
                    return CardActivationResult.INSTANCE.Failed("卡密不能为空");
                }
                this.L$0 = normalizeCardKey;
                this.label = 1;
                obj = SecureApiClient.INSTANCE.activateCard(this.$context, normalizeCardKey, this);
                i = normalizeCardKey;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String r12 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                i = r12;
            }
            activateResult = (SecureApiClient.ActivateResult) obj;
            r1 = i;
        } catch (Exception e) {
            Logger.INSTANCE.e("激活请求异常: " + e.getMessage());
            activateResult = null;
            r1 = i;
        }
        if (activateResult == null) {
            return CardActivationResult.INSTANCE.Failed("网络异常，请检查网络后重试");
        }
        if (!Intrinsics.areEqual(activateResult.getStatus(), "ok")) {
            String message = activateResult.getMessage();
            if (StringsKt.isBlank(message)) {
                message = "卡密验证失败，请稍后再试";
            }
            String str2 = message;
            Logger.INSTANCE.w("激活失败: " + str2);
            return CardActivationResult.INSTANCE.Failed(str2);
        }
        try {
            str = SecureApiClient.INSTANCE.getDeviceId(this.$context);
        } catch (Exception unused) {
            str = "";
        }
        new UserPrefs(this.$context).setLicensed(r1, activateResult.getCardType(), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()), activateResult.getExpiredAt(), str);
        LicenseManager.INSTANCE.refresh();
        Logger logger = Logger.INSTANCE;
        String cardType = activateResult.getCardType();
        String expiredAt = activateResult.getExpiredAt();
        if (StringsKt.isBlank(expiredAt)) {
            expiredAt = "永久";
        }
        logger.i("联网激活成功 key=" + r1 + " type=" + cardType + " expired=" + ((Object) expiredAt));
        String cardType2 = activateResult.getCardType();
        String expiredAt2 = activateResult.getExpiredAt();
        int remainingDays = activateResult.getRemainingDays();
        String message2 = activateResult.getMessage();
        if (StringsKt.isBlank(message2)) {
            message2 = "激活成功";
        }
        return new CardActivationResult("ok", cardType2, expiredAt2, remainingDays, message2);
    }
}
