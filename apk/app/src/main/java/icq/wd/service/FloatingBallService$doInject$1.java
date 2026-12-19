package com.icq.wd.service;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FloatingBallService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FloatingBallService", f = "FloatingBallService.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1631}, m = "doInject", n = {ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "prefs", "fileName", "localPath", "localFile", "authMode", "progressPrefs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes3.dex */
final class FloatingBallService$doInject$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FloatingBallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingBallService$doInject$1(FloatingBallService floatingBallService, Continuation<? super FloatingBallService$doInject$1> continuation) {
        super(continuation);
        this.this$0 = floatingBallService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object doInject;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        doInject = this.this$0.doInject(null, this);
        return doInject;
    }
}
