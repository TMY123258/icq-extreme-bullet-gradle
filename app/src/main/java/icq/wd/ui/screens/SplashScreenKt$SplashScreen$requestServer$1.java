package com.icq.wd.ui.screens;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: SplashScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.SplashScreenKt", f = "SplashScreen.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {2395}, m = "SplashScreen$requestServer", n = {"$onServerResponse", "serverDone$delegate", "serverError$delegate", "serverResult$delegate", "showErrorDialog$delegate", "showBanDialog$delegate", "context", "fromRetry"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0"})
/* loaded from: classes3.dex */
final class SplashScreenKt$SplashScreen$requestServer$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    SplashScreenKt$SplashScreen$requestServer$1(Continuation<? super SplashScreenKt$SplashScreen$requestServer$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object SplashScreen$requestServer;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        SplashScreen$requestServer = SplashScreenKt.SplashScreen$requestServer(null, null, null, null, null, null, null, false, this);
        return SplashScreen$requestServer;
    }
}
