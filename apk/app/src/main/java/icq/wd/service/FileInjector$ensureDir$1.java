package com.icq.wd.service;

import cd.m1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FileInjector.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector", f = "FileInjector.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {1107}, m = "ensureDir", n = {"authMode", "dir", "clean", "parts", "sb", "checks", m1.k, "probe", "cmd"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
/* loaded from: classes3.dex */
final class FileInjector$ensureDir$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FileInjector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileInjector$ensureDir$1(FileInjector fileInjector, Continuation<? super FileInjector$ensureDir$1> continuation) {
        super(continuation);
        this.this$0 = fileInjector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.ensureDir(null, null, this);
    }
}
