package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FileInjector.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector", f = "FileInjector.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {872, 873, 890, 919}, m = "injectFromAssets", n = {"context", "assetPaths", "authMode", "onStep", "shizukuAvail", "shizukuPerm", "context", "assetPaths", "authMode", "onStep", "shizukuAvail", "shizukuPerm", "context", "assetPaths", "authMode", "onStep", "failedFiles", "assetPath", "fileName", "destPath", "inputStream", "shizukuAvail", "shizukuPerm", "context", "assetPaths", "authMode", "onStep", "failedFiles", "assetPath", "fileName", "inputStream", "shizukuAvail", "shizukuPerm"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "L$9", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "Z$0", "Z$1"})
/* loaded from: classes3.dex */
final class FileInjector$injectFromAssets$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FileInjector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileInjector$injectFromAssets$1(FileInjector fileInjector, Continuation<? super FileInjector$injectFromAssets$1> continuation) {
        super(continuation);
        this.this$0 = fileInjector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.injectFromAssets(null, null, null, null, this);
    }
}
