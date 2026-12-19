package com.icq.wd;

import android.content.Context;
import android.content.Intent;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.MutableState;
import com.icq.wd.service.FloatingBallService;
import com.icq.wd.service.VerifyOutcome;
import com.icq.wd.utils.CustomToast;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import com.icq.wd.service.LicenseManager;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.MainActivityKt$App$verifyLicenseOnline$1", f = "MainActivity.kt", i = {1, 2, 3, 4}, l = {628, 632, ProgressIndicatorKt.SecondLineHeadDelay, 653, 655}, m = "invokeSuspend", n = {"outcome", "outcome", "outcome", "outcome"}, s = {"L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes3.dex */
final class MainActivityKt$App$verifyLicenseOnline$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $pendingVerify$delegate;
    final /* synthetic */ MutableState<String> $serverAnnouncement$delegate;
    final /* synthetic */ MutableState<Boolean> $showVerifyDialog$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$App$verifyLicenseOnline$1(Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, Continuation<? super MainActivityKt$App$verifyLicenseOnline$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$showVerifyDialog$delegate = mutableState;
        this.$pendingVerify$delegate = mutableState2;
        this.$serverAnnouncement$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$App$verifyLicenseOnline$1(this.$context, this.$showVerifyDialog$delegate, this.$pendingVerify$delegate, this.$serverAnnouncement$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$App$verifyLicenseOnline$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0148, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.icq.wd.MainActivityKt$App$verifyLicenseOnline$1.AnonymousClass4(r0, r14.$serverAnnouncement$delegate, null), r14) == r2) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0117, code lost:
    
        if (com.icq.wd.service.TaskCenterManager.INSTANCE.prefetch(r14.$context, r14) == r2) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.icq.wd.service.VerifyOutcome, java.lang.Object] */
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
        Object o = LicenseManager.INSTANCE.verifyAndApply(this.$context, this);
        if (o == coroutine_suspended) {
            return coroutine_suspended;
        }
        VerifyOutcome outcome = (VerifyOutcome) o;
        if (outcome instanceof VerifyOutcome.Valid) {
            String ann = ((VerifyOutcome.Valid) outcome).getAnnouncement();
            if (ann != null && ann.length() > 0) {
                this.$serverAnnouncement$delegate.setValue(ann);
            }
            MainActivityKt.App$lambda$41(this.$showVerifyDialog$delegate, false);
            MainActivityKt.App$lambda$44(this.$pendingVerify$delegate, false);
        } else if (outcome instanceof VerifyOutcome.Revoked) {
            String reason = ((VerifyOutcome.Revoked) outcome).getReason();
            if (StringsKt.isBlank(reason)) {
                reason = "卡密已被撤销，需要重新激活";
            }
            CustomToast.INSTANCE.show(this.$context, reason);
            this.$context.stopService(new Intent(this.$context, FloatingBallService.class));
            MainActivityKt.App$requestVerify(this.$showVerifyDialog$delegate, this.$pendingVerify$delegate);
        } else if (outcome instanceof VerifyOutcome.Expired) {
            this.$context.stopService(new Intent(this.$context, FloatingBallService.class));
            MainActivityKt.App$requestVerify(this.$showVerifyDialog$delegate, this.$pendingVerify$delegate);
        }
        return Unit.INSTANCE;
    }

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.icq.wd.MainActivityKt$App$verifyLicenseOnline$1$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.icq.wd.MainActivityKt$App$verifyLicenseOnline$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ VerifyOutcome $outcome;
        final /* synthetic */ MutableState<Boolean> $pendingVerify$delegate;
        final /* synthetic */ MutableState<Boolean> $showVerifyDialog$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, VerifyOutcome verifyOutcome, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$outcome = verifyOutcome;
            this.$showVerifyDialog$delegate = mutableState;
            this.$pendingVerify$delegate = mutableState2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$outcome, this.$showVerifyDialog$delegate, this.$pendingVerify$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CustomToast customToast = CustomToast.INSTANCE;
            Context context = this.$context;
            String reason = ((VerifyOutcome.Revoked) this.$outcome).getReason();
            if (StringsKt.isBlank(reason)) {
                reason = "卡密已被撤销，需要重新激活";
            }
            customToast.show(context, reason);
            this.$context.stopService(new Intent(this.$context, (Class<?>) FloatingBallService.class));
            MainActivityKt.App$requestVerify(this.$showVerifyDialog$delegate, this.$pendingVerify$delegate);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.icq.wd.MainActivityKt$App$verifyLicenseOnline$1$4", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.icq.wd.MainActivityKt$App$verifyLicenseOnline$1$4, reason: invalid class name */
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VerifyOutcome $outcome;
        final /* synthetic */ MutableState<String> $serverAnnouncement$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(VerifyOutcome verifyOutcome, MutableState<String> mutableState, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$outcome = verifyOutcome;
            this.$serverAnnouncement$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$outcome, this.$serverAnnouncement$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$serverAnnouncement$delegate.setValue(((VerifyOutcome.Valid) this.$outcome).getAnnouncement());
            return Unit.INSTANCE;
        }
    }
}
