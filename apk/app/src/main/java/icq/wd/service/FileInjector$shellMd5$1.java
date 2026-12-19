package com.icq.wd.service;

import cd.hp;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FileInjector.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector", f = "FileInjector.kt", i = {0, 0}, l = {1133}, m = "shellMd5", n = {"authMode", hp.o}, s = {"L$0", "L$1"})
/* loaded from: classes3.dex */
final class FileInjector$shellMd5$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FileInjector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileInjector$shellMd5$1(FileInjector fileInjector, Continuation<? super FileInjector$shellMd5$1> continuation) {
        super(continuation);
        this.this$0 = fileInjector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object shellMd5;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        shellMd5 = this.this$0.shellMd5(null, null, this);
        return shellMd5;
    }
}
