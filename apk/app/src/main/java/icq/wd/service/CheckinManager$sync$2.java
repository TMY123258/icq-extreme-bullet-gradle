package com.icq.wd.service;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.icq.wd.data.UserPrefs;
import com.icq.wd.service.SecureApiClient;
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

/* compiled from: CheckinManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/CheckinSnapshot;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.CheckinManager$sync$2", f = "CheckinManager.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class CheckinManager$sync$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CheckinSnapshot>, Object> {
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckinManager$sync$2(Context context, Continuation<? super CheckinManager$sync$2> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckinManager$sync$2(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CheckinSnapshot> continuation) {
        return ((CheckinManager$sync$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SecureApiClient.CheckinResult checkinResult;
        MutableState mutableState;
        MutableState mutableState2;
        MutableState mutableState3;
        MutableState mutableState4;
        MutableState mutableState5;
        MutableState mutableState6;
        MutableState mutableState7;
        MutableState mutableState8;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = SecureApiClient.INSTANCE.checkin(this.$context, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            checkinResult = (SecureApiClient.CheckinResult) obj;
        } catch (Exception e) {
            Logger.INSTANCE.e("CheckinManager sync 异常: " + e.getMessage());
            checkinResult = null;
        }
        if (checkinResult == null) {
            mutableState6 = CheckinManager._state;
            mutableState7 = CheckinManager._state;
            mutableState6.setValue(CheckinSnapshot.copy$default((CheckinSnapshot) mutableState7.getValue(), true, false, false, 0, null, false, 0, null, null, "网络异常，签到未同步", 510, null));
            mutableState8 = CheckinManager._state;
            return mutableState8.getValue();
        }
        if (!Intrinsics.areEqual(checkinResult.getStatus(), "ok")) {
            String message = checkinResult.getMessage();
            if (StringsKt.isBlank(message)) {
                message = "签到失败，请稍后再试";
            }
            String str = message;
            Logger.INSTANCE.w("CheckinManager 签到被拒: " + str);
            mutableState3 = CheckinManager._state;
            mutableState4 = CheckinManager._state;
            mutableState3.setValue(CheckinSnapshot.copy$default((CheckinSnapshot) mutableState4.getValue(), true, false, false, 0, null, false, 0, null, null, str, 510, null));
            mutableState5 = CheckinManager._state;
            return mutableState5.getValue();
        }
        Logger.INSTANCE.i("CheckinManager 累计签到: " + new UserPrefs(this.$context).noteCheckinDay(checkinResult.getLastCheckinDate(), checkinResult.getStreak()) + " 天（连续 " + checkinResult.getStreak() + " 天）");
        if (checkinResult.getGranted() && !StringsKt.isBlank(checkinResult.getExpiredAt())) {
            try {
                new UserPrefs(this.$context).setLicensed(null, null, null, checkinResult.getExpiredAt(), null);
                LicenseManager.INSTANCE.refresh();
            } catch (Exception e2) {
                Logger.INSTANCE.w("CheckinManager 同步赠送时长到本地失败: " + e2.getMessage());
            }
            Logger.INSTANCE.i("CheckinManager 赠送已到账(" + checkinResult.getGrantedHours() + "h) → " + checkinResult.getExpiredAt());
        }
        mutableState = CheckinManager._state;
        mutableState.setValue(new CheckinSnapshot(true, checkinResult.getHasCard(), checkinResult.getCheckedToday(), checkinResult.getStreak(), checkinResult.getLastCheckinDate(), checkinResult.getGranted(), checkinResult.getGrantedHours(), checkinResult.getExpiredAt(), checkinResult.getMessage(), ""));
        Logger.INSTANCE.i("CheckinManager 签到同步: checked=" + checkinResult.getCheckedToday() + " streak=" + checkinResult.getStreak() + " granted=" + checkinResult.getGranted());
        mutableState2 = CheckinManager._state;
        return mutableState2.getValue();
    }
}
