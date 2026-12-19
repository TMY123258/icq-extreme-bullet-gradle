package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BrightnessFileHelper.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.BrightnessFileHelper", f = "BrightnessFileHelper.kt", i = {0, 0}, l = {236}, m = "execShizuku", n = {"command", "log"}, s = {"L$0", "L$1"})
/* loaded from: classes3.dex */
final class BrightnessFileHelper$execShizuku$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BrightnessFileHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrightnessFileHelper$execShizuku$1(BrightnessFileHelper brightnessFileHelper, Continuation<? super BrightnessFileHelper$execShizuku$1> continuation) {
        super(continuation);
        this.this$0 = brightnessFileHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object execShizuku;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        execShizuku = this.this$0.execShizuku(null, null, this);
        return execShizuku;
    }
}
