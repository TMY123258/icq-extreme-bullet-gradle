package com.icq.wd.service;

import com.icq.wd.service.FileInjector;
import com.icq.wd.utils.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FileInjector.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FileInjector$doInjectFromLocal$6", f = "FileInjector.kt", i = {0, 0, 0}, l = {692}, m = "invokeSuspend", n = {"destFile", "tmpPath", "cpCmd"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
final class FileInjector$doInjectFromLocal$6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AuthMode $authMode;
    final /* synthetic */ Ref.BooleanRef $copyOk;
    final /* synthetic */ String $fileName;
    final /* synthetic */ File $sourceFile;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileInjector$doInjectFromLocal$6(String str, File file, AuthMode authMode, Ref.BooleanRef booleanRef, Continuation<? super FileInjector$doInjectFromLocal$6> continuation) {
        super(2, continuation);
        this.$fileName = str;
        this.$sourceFile = file;
        this.$authMode = authMode;
        this.$copyOk = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileInjector$doInjectFromLocal$6(this.$fileName, this.$sourceFile, this.$authMode, this.$copyOk, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileInjector$doInjectFromLocal$6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        File file;
        String str4;
        String str5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            str = FileInjector.TARGET_DIR;
            File file2 = new File(str, this.$fileName);
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                Boxing.boxBoolean(parentFile.mkdirs());
            }
            str2 = FileInjector.TARGET_DIR;
            String str6 = str2 + this.$fileName + ".tmpnew";
            FileUtils fileUtils = FileUtils.INSTANCE;
            String absolutePath = this.$sourceFile.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String shellQuote = fileUtils.shellQuote(absolutePath);
            String shellQuote2 = FileUtils.INSTANCE.shellQuote(str6);
            String shellQuote3 = FileUtils.INSTANCE.shellQuote(str6);
            FileUtils fileUtils2 = FileUtils.INSTANCE;
            str3 = FileInjector.TARGET_DIR;
            String str7 = "cp -f " + shellQuote + " " + shellQuote2 + " && mv -f " + shellQuote3 + " " + fileUtils2.shellQuote(str3 + this.$fileName);
            Logger.INSTANCE.i(this.$authMode.getDisplayName() + "复制: " + str7);
            Logger.INSTANCE.i("源文件大小: " + this.$sourceFile.length() + " bytes");
            this.L$0 = file2;
            this.L$1 = SpillingKt.nullOutSpilledVariable(str6);
            this.L$2 = SpillingKt.nullOutSpilledVariable(str7);
            this.label = 1;
            Object execCommand = FileInjector.INSTANCE.execCommand(this.$authMode, str7, this);
            if (execCommand == coroutine_suspended) {
                return coroutine_suspended;
            }
            file = file2;
            obj = execCommand;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file = (File) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        FileInjector.ShellResult shellResult = (FileInjector.ShellResult) obj;
        if (shellResult.getSuccess()) {
            Logger logger = Logger.INSTANCE;
            String str8 = this.$fileName;
            str5 = FileInjector.TARGET_DIR;
            logger.i("复制成功(Shell): " + str8 + " -> " + str5);
            this.$copyOk.element = true;
        } else {
            Logger.INSTANCE.e("Shell cp 失败: " + shellResult.getError() + "，回退 Java I/O");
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
                        String str9 = this.$fileName;
                        str4 = FileInjector.TARGET_DIR;
                        logger2.i("复制成功(Java I/O 兜底): " + str9 + " -> " + str4);
                        this.$copyOk.element = true;
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e) {
                Logger.INSTANCE.e("Java I/O 也失败: " + e.getMessage());
            }
        }
        return Unit.INSTANCE;
    }
}
