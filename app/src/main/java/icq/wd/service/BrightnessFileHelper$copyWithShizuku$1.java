package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BrightnessFileHelper.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.BrightnessFileHelper", f = "BrightnessFileHelper.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5}, l = {205, 210, 213, 223, 228, 231}, m = "copyWithShizuku", n = {"cacheDir", "log", "shizukuAvail", "shizukuPerm", "cacheDir", "log", "shizukuAvail", "shizukuPerm", "cpOk", "cacheDir", "log", "shizukuAvail", "shizukuPerm", "cpOk", "cacheDir", "log", "result", "shizukuAvail", "shizukuPerm", "cacheDir", "log", "result", "shizukuAvail", "shizukuPerm", "cpOk", "cacheDir", "log", "result", "shizukuAvail", "shizukuPerm", "cpOk"}, s = {"L$0", "L$1", "Z$0", "Z$1", "L$0", "L$1", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "Z$0", "Z$1", "L$0", "L$1", "L$2", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "Z$0", "Z$1", "Z$2"})
/* loaded from: classes3.dex */
final class BrightnessFileHelper$copyWithShizuku$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BrightnessFileHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrightnessFileHelper$copyWithShizuku$1(BrightnessFileHelper brightnessFileHelper, Continuation<? super BrightnessFileHelper$copyWithShizuku$1> continuation) {
        super(continuation);
        this.this$0 = brightnessFileHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object copyWithShizuku;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        copyWithShizuku = this.this$0.copyWithShizuku(null, null, this);
        return copyWithShizuku;
    }
}
