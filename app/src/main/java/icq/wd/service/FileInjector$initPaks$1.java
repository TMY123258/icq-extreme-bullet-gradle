package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FileInjector.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector", f = "FileInjector.kt", i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7}, l = {293, 301, 304, 305, 316, 319, 329, 343}, m = "initPaks", n = {"context", "authMode", "context", "authMode", "context", "authMode", "ncExists", "context", "authMode", "ncExists", "context", "authMode", "ncExists", "context", "authMode", "ncExists", "hadPaks", "renameOk", "context", "authMode", "ncExists", "hadPaks", "renameOk", "context", "authMode"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "Z$1", "I$0", "L$0", "L$1", "Z$0", "Z$1", "I$0", "L$0", "L$1"})
/* loaded from: classes3.dex */
final class FileInjector$initPaks$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FileInjector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileInjector$initPaks$1(FileInjector fileInjector, Continuation<? super FileInjector$initPaks$1> continuation) {
        super(continuation);
        this.this$0 = fileInjector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.initPaks(null, this);
    }
}
