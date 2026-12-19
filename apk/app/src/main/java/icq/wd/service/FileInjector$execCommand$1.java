package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FileInjector.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector", f = "FileInjector.kt", i = {0, 0, 1, 1, 2, 2}, l = {1143, 1153, 1158}, m = "execCommand", n = {"authMode", "command", "authMode", "command", "authMode", "command"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes3.dex */
final class FileInjector$execCommand$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FileInjector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileInjector$execCommand$1(FileInjector fileInjector, Continuation<? super FileInjector$execCommand$1> continuation) {
        super(continuation);
        this.this$0 = fileInjector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execCommand(null, null, this);
    }
}
