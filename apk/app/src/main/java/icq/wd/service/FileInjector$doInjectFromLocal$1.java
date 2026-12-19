package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FileInjector.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector", f = "FileInjector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22}, l = {429, 439, 470, 472, 491, 560, 575, 576, 583, 585, 586, 600, 679, 722, 741, 745, 749, 750, 761, 768, 788, 805, 809}, m = "doInjectFromLocal", n = {"context", "filePaths", "authMode", "onStep", "cloneReady", "context", "filePaths", "authMode", "onStep", "cloneReady", "dirReady", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "cloneReady", "hasPak", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "cloneReady", "hasPak", "removedMain", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "cloneReady", "hasPak", "removedMain", "removedClone", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "tmpF", "cloneReady", "hasPak", "removedMain", "removedClone", "srcSize", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "tmpF", "vr", "destSize", "cloneReady", "hasPak", "removedMain", "removedClone", "srcSize", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "tmpF", "vr", "destSize", "srcMd5", "cloneReady", "hasPak", "removedMain", "removedClone", "srcSize", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "tmpF", "vr", "destSize", "srcMd5", "dstMd5", "cloneReady", "hasPak", "removedMain", "removedClone", "srcSize", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "tmpF", "vr", "destSize", "srcMd5", "dstMd5", "attrR", "cloneReady", "hasPak", "removedMain", "removedClone", "srcSize", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "tmpF", "vr", "destSize", "srcMd5", "dstMd5", "attrR", "cloneReady", "hasPak", "removedMain", "removedClone", "srcSize", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "cloneReady", "hasPak", "removedMain", "removedClone", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "cloneReady", "hasPak", "removedMain", "removedClone", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "cloneReady", "hasPak", "removedMain", "removedClone", "srcSize", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "verifyResult", "cloneReady", "hasPak", "removedMain", "removedClone", "srcSize", "destSize", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "verifyResult", "tr", "cloneReady", "hasPak", "removedMain", "removedClone", "srcSize", "destSize", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "verifyResult", "tr", "cloneReady", "hasPak", "removedMain", "removedClone", "srcSize", "destSize", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "verifyResult", "tr", "srcMd5", "cloneReady", "hasPak", "removedMain", "removedClone", "srcSize", "destSize", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "copyOk", "verifyResult", "tr", "srcMd5", "dstMd5", "cloneReady", "hasPak", "removedMain", "removedClone", "srcSize", "destSize", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "cloneReady", "hasPak", "removedMain", "removedClone", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "ourNames", "ourGrep", "cmd", "cloneReady", "hasPak", "removedMain", "removedClone", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "cpCmd", "cloneReady", "hasPak", "removedMain", "removedClone", "cloneFailed", "context", "filePaths", "authMode", "onStep", "prefs", "savedNames", "keepNames", "failedFiles", "filePath", "sourceFile", "fileName", "cpCmd", "cpResult", "cloneReady", "hasPak", "removedMain", "removedClone", "cloneFailed"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "I$0", "I$1", "I$2", "I$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "I$0", "I$1", "I$2", "I$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "I$0", "I$1", "I$2", "I$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "I$0", "I$1", "I$2", "I$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "I$0", "I$1", "I$2", "I$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "I$2", "I$3", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "I$2", "I$3", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "I$0", "I$1", "I$2", "I$3", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "I$0", "I$1", "I$2", "I$3", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "I$4"})
/* loaded from: classes3.dex */
final class FileInjector$doInjectFromLocal$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$17;
    Object L$18;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FileInjector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileInjector$doInjectFromLocal$1(FileInjector fileInjector, Continuation<? super FileInjector$doInjectFromLocal$1> continuation) {
        super(continuation);
        this.this$0 = fileInjector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object doInjectFromLocal;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        doInjectFromLocal = this.this$0.doInjectFromLocal(null, null, null, null, this);
        return doInjectFromLocal;
    }
}
