package com.icq.wd.service;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.ComposerKt;
import androidx.media3.extractor.ts.TsExtractor;
import cd.hp;
import cd.s4;
import com.icq.wd.service.FileInjector;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FileInjector.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/FileInjector$InjectResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector$injectZipToGameRoot$2", f = "FileInjector.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8}, l = {109, 151, 161, TsExtractor.TS_STREAM_TYPE_AC4, 174, TsExtractor.TS_PACKET_SIZE, 195, 205, ComposerKt.referenceKey}, m = "invokeSuspend", n = {"gameRoot", "cloneRoot", "gameRoot", "cloneRoot", "rootPaths", "failed", hp.o, s4.d, HintConstants.AUTOFILL_HINT_NAME, "staging", "entries", "gameRoot", "cloneRoot", "rootPaths", "failed", hp.o, s4.d, HintConstants.AUTOFILL_HINT_NAME, "staging", "entries", "cp", "tops", "$this$count$iv", "element$iv", "it", "$i$f$count", "count$iv", "$i$a$-count-FileInjector$injectZipToGameRoot$2$missing$1", "gameRoot", "cloneRoot", "rootPaths", "failed", hp.o, s4.d, HintConstants.AUTOFILL_HINT_NAME, "staging", "entries", "cp", "tops", "missing", "gameRoot", "cloneRoot", "rootPaths", "failed", hp.o, s4.d, HintConstants.AUTOFILL_HINT_NAME, "staging", "entries", "cp", "tops", "missing", "gameRoot", "cloneRoot", "rootPaths", "failed", hp.o, s4.d, HintConstants.AUTOFILL_HINT_NAME, "dest", "gameRoot", "cloneRoot", "rootPaths", "failed", hp.o, s4.d, HintConstants.AUTOFILL_HINT_NAME, "dest", "cp", "gameRoot", "cloneRoot", "rootPaths", "failed", hp.o, s4.d, HintConstants.AUTOFILL_HINT_NAME, "dest", "cp", "wc", "destSize", "gameRoot", "cloneRoot", "rootPaths", "failed", hp.o, s4.d, HintConstants.AUTOFILL_HINT_NAME, "dest", "cp", "wc", "destSize"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$14", "L$15", "I$0", "I$1", "I$4", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11"})
/* loaded from: classes3.dex */
final class FileInjector$injectZipToGameRoot$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FileInjector.InjectResult>, Object> {
    final /* synthetic */ AuthMode $authMode;
    final /* synthetic */ Context $context;
    final /* synthetic */ List<String> $filePaths;
    final /* synthetic */ Function1<String, Unit> $onStep;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FileInjector$injectZipToGameRoot$2(List<String> list, AuthMode authMode, Function1<? super String, Unit> function1, Context context, Continuation<? super FileInjector$injectZipToGameRoot$2> continuation) {
        super(2, continuation);
        this.$filePaths = list;
        this.$authMode = authMode;
        this.$onStep = function1;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileInjector$injectZipToGameRoot$2(this.$filePaths, this.$authMode, this.$onStep, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FileInjector.InjectResult> continuation) {
        return ((FileInjector$injectZipToGameRoot$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x069b, code lost:
    
        r35 = r12;
        r12 = r10 + 1;
        r2 = r35;
        r35 = r1;
        r10 = r8;
        r1 = r29;
        r8 = r3;
        r3 = r11;
        r11 = r13;
        r13 = r28;
        r28 = r30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0aa1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0b0f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0ba4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0c64  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0cac  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0cc7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0d21  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0d56  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c3e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0745  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x08cf  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x090f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0c28  */
    /* JADX WARN: Type inference failed for: r12v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v51, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v104, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v54, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v68, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v92, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x0c1d -> B:7:0x0c20). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x0c64 -> B:10:0x0c66). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) {
        /*
            Method dump skipped, instructions count: 3484
            To view this dump add '--comments-level debug' option
        */
        return null;
    }
}
