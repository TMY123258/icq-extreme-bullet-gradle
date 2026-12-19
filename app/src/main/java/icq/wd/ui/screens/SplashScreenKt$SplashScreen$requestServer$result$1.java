package com.icq.wd.ui.screens;

import android.content.Context;
import android.util.Log;
import com.icq.wd.service.SecureApiClient;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: SplashScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/SecureApiClient$ServerResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.SplashScreenKt$SplashScreen$requestServer$result$1", f = "SplashScreen.kt", i = {}, l = {2399}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class SplashScreenKt$SplashScreen$requestServer$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SecureApiClient.ServerResponse>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $fromRetry;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SplashScreenKt$SplashScreen$requestServer$result$1(Context context, boolean z, Continuation<? super SplashScreenKt$SplashScreen$requestServer$result$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$fromRetry = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SplashScreenKt$SplashScreen$requestServer$result$1(this.$context, this.$fromRetry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SecureApiClient.ServerResponse> continuation) {
        return ((SplashScreenKt$SplashScreen$requestServer$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        Object withTimeoutOrNull = TimeoutKt.withTimeoutOrNull(SecureApiClient.TOTAL_TIMEOUT_MS, new AnonymousClass1(this.$context, this.$fromRetry, null), this);
        return withTimeoutOrNull == coroutine_suspended ? coroutine_suspended : withTimeoutOrNull;
    }

    /* compiled from: SplashScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/SecureApiClient$ServerResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.icq.wd.ui.screens.SplashScreenKt$SplashScreen$requestServer$result$1$1", f = "SplashScreen.kt", i = {0}, l = {2405}, m = "invokeSuspend", n = {"versionCode"}, s = {"I$0"})
    /* renamed from: com.icq.wd.ui.screens.SplashScreenKt$SplashScreen$requestServer$result$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SecureApiClient.ServerResponse>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $fromRetry;
        int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$fromRetry = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$fromRetry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SecureApiClient.ServerResponse> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        i = (int) this.$context.getPackageManager().getPackageInfo(this.$context.getPackageName(), 0).getLongVersionCode();
                    } catch (Exception unused) {
                        i = 1;
                    }
                    this.I$0 = i;
                    this.label = 1;
                    obj = SecureApiClient.INSTANCE.checkServerSuspend(this.$context, i, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (SecureApiClient.ServerResponse) obj;
            } catch (Exception e) {
                Log.e("Splash", this.$fromRetry ? "checkServer exception on retry" : "checkServer exception", e);
                return null;
            }
        }
    }
}
