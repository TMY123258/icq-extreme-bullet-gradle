package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BrightnessFileHelper.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.BrightnessFileHelper", f = "BrightnessFileHelper.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {121, 132}, m = "removeBrightness", n = {"authMode", "log", "targetFile", "authMode", "log", "targetFile", "file"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes3.dex */
final class BrightnessFileHelper$removeBrightness$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BrightnessFileHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrightnessFileHelper$removeBrightness$1(BrightnessFileHelper brightnessFileHelper, Continuation<? super BrightnessFileHelper$removeBrightness$1> continuation) {
        super(continuation);
        this.this$0 = brightnessFileHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.removeBrightness(null, null, this);
    }
}
