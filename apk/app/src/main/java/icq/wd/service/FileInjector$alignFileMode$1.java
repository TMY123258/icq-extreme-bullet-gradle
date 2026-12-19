package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FileInjector.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector", f = "FileInjector.kt", i = {0, 0, 0}, l = {1074}, m = "alignFileMode", n = {"authMode", "dir", "fileName"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
final class FileInjector$alignFileMode$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FileInjector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileInjector$alignFileMode$1(FileInjector fileInjector, Continuation<? super FileInjector$alignFileMode$1> continuation) {
        super(continuation);
        this.this$0 = fileInjector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object alignFileMode;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        alignFileMode = this.this$0.alignFileMode(null, null, null, this);
        return alignFileMode;
    }
}
