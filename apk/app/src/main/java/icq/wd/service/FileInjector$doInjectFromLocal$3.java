package com.icq.wd.service;

import com.icq.wd.service.ShizukuHelper;
import com.icq.wd.utils.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FileInjector.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector$doInjectFromLocal$3", f = "FileInjector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class FileInjector$doInjectFromLocal$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.BooleanRef $copyOk;
    final /* synthetic */ List<String> $failedFiles;
    final /* synthetic */ String $fileName;
    final /* synthetic */ Function1<String, Unit> $onStep;
    final /* synthetic */ File $sourceFile;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FileInjector$doInjectFromLocal$3(String str, Ref.BooleanRef booleanRef, File file, Function1<? super String, Unit> function1, List<String> list, Continuation<? super FileInjector$doInjectFromLocal$3> continuation) {
        super(2, continuation);
        this.$fileName = str;
        this.$copyOk = booleanRef;
        this.$sourceFile = file;
        this.$onStep = function1;
        this.$failedFiles = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileInjector$doInjectFromLocal$3(this.$fileName, this.$copyOk, this.$sourceFile, this.$onStep, this.$failedFiles, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileInjector$doInjectFromLocal$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            str = FileInjector.TARGET_DIR;
            File file = new File(str, this.$fileName + ".tmpnew");
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                Boxing.boxBoolean(parentFile.mkdirs());
            }
            if (NativeInjector.INSTANCE.isAvailable()) {
                try {
                    Ref.BooleanRef booleanRef = this.$copyOk;
                    NativeInjector nativeInjector = NativeInjector.INSTANCE;
                    String absolutePath = this.$sourceFile.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    String absolutePath2 = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                    booleanRef.element = nativeInjector.copyFile(absolutePath, absolutePath2);
                    if (this.$copyOk.element) {
                        Logger logger = Logger.INSTANCE;
                        String str5 = this.$fileName;
                        str2 = FileInjector.TARGET_DIR;
                        logger.i("复制成功(native): " + str5 + " -> " + str2);
                    } else {
                        Logger.INSTANCE.w("native 复制失败，尝试 Java I/O");
                    }
                } catch (Exception e) {
                    Logger.INSTANCE.w("native 复制异常: " + e.getMessage());
                }
            }
            if (!this.$copyOk.element) {
                try {
                    FileOutputStream fileInputStream = new FileInputStream(this.$sourceFile);
                    try {
                        FileInputStream fileInputStream2 = fileInputStream;
                        fileInputStream = new FileOutputStream(file);
                        try {
                            ByteStreamsKt.copyTo$default(fileInputStream2, fileInputStream, 0, 2, null);
                            CloseableKt.closeFinally(fileInputStream, null);
                            CloseableKt.closeFinally(fileInputStream, null);
                            Logger logger2 = Logger.INSTANCE;
                            String str6 = this.$fileName;
                            str3 = FileInjector.TARGET_DIR;
                            logger2.i("复制成功(Java I/O): " + str6 + " -> " + str3);
                            this.$copyOk.element = true;
                        } finally {
                        }
                    } finally {
                    }
                } catch (Exception e2) {
                    Logger.INSTANCE.e("复制失败: " + this.$fileName + " - " + e2.getMessage());
                    Logger.INSTANCE.w("Java I/O 失败，尝试 shell cp...");
                }
            }
            if (!this.$copyOk.element) {
                FileUtils fileUtils = FileUtils.INSTANCE;
                String absolutePath3 = this.$sourceFile.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                String shellQuote = fileUtils.shellQuote(absolutePath3);
                FileUtils fileUtils2 = FileUtils.INSTANCE;
                String absolutePath4 = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath4, "getAbsolutePath(...)");
                String str7 = "cp -f " + shellQuote + " " + fileUtils2.shellQuote(absolutePath4);
                Logger.INSTANCE.i("尝试 shell cp: " + str7);
                try {
                    Process exec = Runtime.getRuntime().exec(new String[]{"sh", "-c", str7});
                    ShizukuHelper shizukuHelper = ShizukuHelper.INSTANCE;
                    Intrinsics.checkNotNull(exec);
                    ShizukuHelper.ShellResult awaitProcessOutput$default = ShizukuHelper.awaitProcessOutput$default(shizukuHelper, exec, str7, 0L, 4, null);
                    if (awaitProcessOutput$default.getSuccess()) {
                        Logger logger3 = Logger.INSTANCE;
                        String str8 = this.$fileName;
                        str4 = FileInjector.TARGET_DIR;
                        logger3.i("复制成功(shell cp): " + str8 + " -> " + str4);
                        this.$copyOk.element = true;
                        Unit unit = Unit.INSTANCE;
                    } else {
                        Logger.INSTANCE.e("shell cp 失败: " + awaitProcessOutput$default.getError());
                        Function1<String, Unit> function1 = this.$onStep;
                        if (function1 != null) {
                            function1.invoke("❌ " + this.$fileName + " 复制失败");
                        }
                        List<String> list = this.$failedFiles;
                        String str9 = this.$fileName;
                        Intrinsics.checkNotNull(str9);
                        Boxing.boxBoolean(list.add(str9));
                    }
                } catch (Exception e3) {
                    Logger.INSTANCE.e("shell cp 异常: " + e3.getMessage());
                    Function1<String, Unit> function12 = this.$onStep;
                    if (function12 != null) {
                        function12.invoke("❌ " + this.$fileName + " 复制失败");
                    }
                    List<String> list2 = this.$failedFiles;
                    String str10 = this.$fileName;
                    Intrinsics.checkNotNull(str10);
                    Boxing.boxBoolean(list2.add(str10));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
