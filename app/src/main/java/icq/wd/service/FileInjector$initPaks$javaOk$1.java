package com.icq.wd.service;

import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FileInjector.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector$initPaks$javaOk$1", f = "FileInjector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class FileInjector$initPaks$javaOk$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    int label;

    FileInjector$initPaks$javaOk$1(Continuation<? super FileInjector$initPaks$javaOk$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileInjector$initPaks$javaOk$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((FileInjector$initPaks$javaOk$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        File file;
        String str2;
        String str3;
        boolean z;
        String str4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z2 = false;
            try {
                str = FileInjector.PAKS_DIR;
                File file2 = new File(str);
                str2 = FileInjector.PAKS_NC_DIR;
                file = new File(str2);
                if (file.isDirectory()) {
                    File[] listFiles = file2.listFiles();
                    if (listFiles != null) {
                        for (File file3 : listFiles) {
                            try {
                                if (file3.isDirectory()) {
                                    Intrinsics.checkNotNull(file3);
                                    FilesKt.deleteRecursively(file3);
                                } else {
                                    file3.delete();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                } else if (file2.isDirectory() && !file2.renameTo(file)) {
                    Logger.INSTANCE.w("Java: Paks → PaksNC renameTo 失败");
                }
                str3 = FileInjector.PAKS_DIR;
            } catch (Exception e) {
                Logger.INSTANCE.e("Java 初始化失败: " + e.getMessage());
            }
            if (!new File(str3).mkdirs()) {
                str4 = FileInjector.PAKS_DIR;
                if (!new File(str4).exists()) {
                    z = false;
                    boolean isDirectory = file.isDirectory();
                    if (z && isDirectory) {
                        z2 = true;
                    }
                    return Boxing.boxBoolean(z2);
                }
            }
            z = true;
            boolean isDirectory2 = file.isDirectory();
            if (z) {
                z2 = true;
            }
            return Boxing.boxBoolean(z2);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
