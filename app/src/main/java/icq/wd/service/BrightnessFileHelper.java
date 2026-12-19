package com.icq.wd.service;

import android.content.Context;
import android.os.Build;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.icq.wd.data.AssetMapping;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.coroutines.Continuation;

/* compiled from: BrightnessFileHelper.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0002J.\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011H\u0002JF\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011H\u0086@¢\u0006\u0002\u0010\u0017J6\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011H\u0086@¢\u0006\u0002\u0010\u0019J6\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u001b\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011H\u0082@¢\u0006\u0002\u0010\u001cJ6\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u001e\u001a\u00020\u00052\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011H\u0082@¢\u0006\u0002\u0010\u001fJ6\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u001b\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011H\u0082@¢\u0006\u0002\u0010\u001cJ0\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u001b\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J0\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u001b\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J0\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u001e\u001a\u00020\u00052\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J8\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u0010\u0010'\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/icq/wd/service/BrightnessFileHelper;", "", "<init>", "()V", "TAG", "", "GAME_PACKAGE", "GAME_PATH", "isAndroidDataWriteBlocked", "", "prepareCacheDir", "Ljava/io/File;", "context", "Landroid/content/Context;", "brightness", "", "log", "Lkotlin/Function1;", "", "applyBrightness", "Lkotlin/Pair;", "authMode", "Lcom/icq/wd/service/AuthMode;", "(Landroid/content/Context;ILcom/icq/wd/service/AuthMode;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeBrightness", "(Lcom/icq/wd/service/AuthMode;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyWithShizuku", "cacheDir", "(Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execShizuku", "command", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryShizukuFallback", "copyWithData", "copyWithRoot", "execRootCommand", "copyDirNative", "src", "dest", "cleanCache", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BrightnessFileHelper {
    public static final int $stable = 0;
    private static final String GAME_PACKAGE = "com.tencent.tmgp.pubgmhd";
    private static final String GAME_PATH = "/storage/emulated/0/Android/data/com.tencent.tmgp.pubgmhd/files/UE4Game/ShadowTrackerExtra/ShadowTrackerExtra/Saved/SaveGames";
    public static final BrightnessFileHelper INSTANCE = new BrightnessFileHelper();
    private static final String TAG = "BrightnessFileHelper";

    /* compiled from: BrightnessFileHelper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthMode.values().length];
            try {
                iArr[AuthMode.SHIZUKU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthMode.DATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AuthMode.SAF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AuthMode.ROOT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private BrightnessFileHelper() {
    }

    private final boolean isAndroidDataWriteBlocked() {
        return Build.VERSION.SDK_INT >= 34;
    }

    private final File prepareCacheDir(Context context, int brightness, Function1<? super String, Unit> log) {
        FileOutputStream open;
        log.invoke("步骤1: 读取 " + brightness + " 亮度文件");
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getCacheDir();
        }
        File file = new File(externalFilesDir, "brightness_" + brightness);
        log.invoke("缓存目录: " + file.getAbsolutePath());
        file.mkdirs();
        String str = brightness + "/Active.sav";
        File file2 = new File(file, "Active.sav");
        String soName = AssetMapping.INSTANCE.getSoName(str);
        if (soName != null) {
            String str2 = context.getApplicationInfo().nativeLibraryDir;
            log.invoke("nativeLibraryDir = " + str2);
            File file3 = new File(str2, soName);
            if (file3.exists() && file3.length() > 0) {
                log.invoke("从 lib/ 读取: " + soName + " (" + file3.length() + " bytes)");
                open = new FileInputStream(file3);
                try {
                    FileInputStream fileInputStream = open;
                    open = new FileOutputStream(file2);
                    try {
                        ByteStreamsKt.copyTo$default(fileInputStream, open, 0, 2, null);
                        CloseableKt.closeFinally(open, null);
                        CloseableKt.closeFinally(open, null);
                        log.invoke("已缓存: Active.sav (" + file2.length() + " bytes)");
                        return file;
                    } finally {
                    }
                } finally {
                }
            } else {
                log.invoke("lib/ 中未找到: " + soName + " (exists=" + file3.exists() + ")");
                File[] listFiles = new File(str2).listFiles();
                if (listFiles != null) {
                    log.invoke("lib/ 目录内容: " + ArraysKt.joinToString$default(listFiles, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.icq.wd.service.BrightnessFileHelper$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrightnessFileHelper.prepareCacheDir$lambda$2((File) obj);
                        }
                    }, 31, (Object) null));
                }
            }
        }
        try {
            open = context.getAssets().open(str);
            try {
                InputStream inputStream = open;
                open = new FileOutputStream(file2);
                try {
                    Intrinsics.checkNotNull(inputStream);
                    ByteStreamsKt.copyTo$default(inputStream, open, 0, 2, null);
                    CloseableKt.closeFinally(open, null);
                    CloseableKt.closeFinally(open, null);
                    log.invoke("已缓存(assets): Active.sav (" + file2.length() + " bytes)");
                    return file;
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } catch (Exception e) {
            log.invoke("读取失败: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            return null;
        }
    }

    static final CharSequence prepareCacheDir$lambda$2(File file) {
        return file.getName() + "(" + file.length() + ")";
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object applyBrightness(android.content.Context r9, int r10, com.icq.wd.service.AuthMode r11, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r12, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Boolean, java.lang.String>> r13) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x01aa, code lost:
    
        if (r15 == r2) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0225, code lost:
    
        if (r15 == r2) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object removeBrightness(com.icq.wd.service.AuthMode r13, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r14, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Boolean, java.lang.String>> r15) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x01c9, code lost:
    
        if (execShizuku("chmod -R 660 \"/storage/emulated/0/Android/data/com.tencent.tmgp.pubgmhd/files/UE4Game/ShadowTrackerExtra/ShadowTrackerExtra/Saved/SaveGames/\"", r14, r0) == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0122, code lost:
    
        if (execShizuku("chmod -R 660 \"/storage/emulated/0/Android/data/com.tencent.tmgp.pubgmhd/files/UE4Game/ShadowTrackerExtra/ShadowTrackerExtra/Saved/SaveGames/\"", r14, r0) == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f7, code lost:
    
        if (r6 == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0199, code lost:
    
        if (r7 == r1) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object copyWithShizuku(java.io.File r13, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r14, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Boolean, java.lang.String>> r15) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object execShizuku(String str, kotlin.jvm.functions.Function1 function1, Continuation<? super Object> continuation) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object tryShizukuFallback(java.io.File r18, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r19, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Boolean, java.lang.String>> r20) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    static final boolean tryShizukuFallback$lambda$7(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    private final Pair<Boolean, String> copyWithData(File cacheDir, Function1<? super String, Unit> log) {
        log.invoke("===== DATA 模式 =====");
        return copyDirNative(cacheDir, new File(GAME_PATH), log);
    }

    private final Pair<Boolean, String> copyWithRoot(File cacheDir, Function1<? super String, Unit> log) {
        log.invoke("===== Root 模式 =====");
        Pair<Boolean, String> execRootCommand = execRootCommand("echo OK", log);
        int i = 0;
        if (!execRootCommand.getFirst().booleanValue()) {
            log.invoke("Root 不可用: " + ((Object) execRootCommand.getSecond()));
            return TuplesKt.to(false, "Root 权限不可用: " + ((Object) execRootCommand.getSecond()));
        }
        List<File> list = SequencesKt.toList(SequencesKt.filter(FilesKt.walkTopDown(cacheDir), new Function1() { // from class: com.icq.wd.service.BrightnessFileHelper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BrightnessFileHelper.copyWithRoot$lambda$11((File) obj));
            }
        }));
        if (list.isEmpty()) {
            return TuplesKt.to(false, "无文件需要复制");
        }
        log.invoke("共 " + list.size() + " 个文件");
        execRootCommand("mkdir -p \"/storage/emulated/0/Android/data/com.tencent.tmgp.pubgmhd/files/UE4Game/ShadowTrackerExtra/ShadowTrackerExtra/Saved/SaveGames\"", log);
        int i2 = 0;
        for (File file : list) {
            String str = "/storage/emulated/0/Android/data/com.tencent.tmgp.pubgmhd/files/UE4Game/ShadowTrackerExtra/ShadowTrackerExtra/Saved/SaveGames/" + FilesKt.relativeTo(file, cacheDir).getPath();
            if (execRootCommand("cp \"" + file.getAbsolutePath() + "\" \"" + str + "\" && chmod 660 \"" + str + "\"", log).getFirst().booleanValue()) {
                i++;
            } else {
                i2++;
            }
        }
        log.invoke("Root 结果: 成功=" + i + ", 失败=" + i2);
        if (i2 == 0 && i > 0) {
            return TuplesKt.to(true, "亮度覆盖成功 (Root) - " + i + " 个文件");
        }
        if (i > 0) {
            return TuplesKt.to(true, "部分成功 - " + i + "/" + (i2 + i));
        }
        return TuplesKt.to(false, "Root 全部失败");
    }

    static final boolean copyWithRoot$lambda$11(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    private final Pair<Boolean, String> execRootCommand(String command, Function1<? super String, Unit> log) {
        try {
            Process exec = Runtime.getRuntime().exec(new String[]{CmcdConfiguration.KEY_STARTUP, "-c", command});
            InputStream inputStream = exec.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            String readText = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
            InputStream errorStream = exec.getErrorStream();
            Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
            Reader inputStreamReader2 = new InputStreamReader(errorStream, Charsets.UTF_8);
            String readText2 = TextStreamsKt.readText(inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192));
            int waitFor = exec.waitFor();
            log.invoke("Root cmd: su -c \"" + command + "\" (exit=" + waitFor + ")");
            if (!StringsKt.isBlank(readText)) {
                log.invoke("  stdout: " + StringsKt.take(readText, 200));
            }
            if (!StringsKt.isBlank(readText2)) {
                log.invoke("  stderr: " + StringsKt.take(readText2, 200));
            }
            if (waitFor == 0) {
                return TuplesKt.to(true, StringsKt.trim((CharSequence) readText).toString());
            }
            return TuplesKt.to(false, "Root 失败(exit=" + waitFor + "): " + StringsKt.take(readText2, 200));
        } catch (Exception e) {
            log.invoke("Root 异常: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            return TuplesKt.to(false, "Root 异常: " + e.getMessage());
        }
    }

    private final Pair<Boolean, String> copyDirNative(File src, File dest, Function1<? super String, Unit> log) {
        String str = "";
        int i = 0;
        int i2 = 0;
        for (File file : SequencesKt.filter(FilesKt.walkTopDown(src), new Function1() { // from class: com.icq.wd.service.BrightnessFileHelper$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BrightnessFileHelper.copyDirNative$lambda$12((File) obj));
            }
        })) {
            String path = FilesKt.relativeTo(file, src).getPath();
            File file2 = new File(dest, path);
            try {
                File parentFile = file2.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FilesKt.copyTo$default(file, file2, true, 0, 4, null);
                i++;
                if (i <= 5) {
                    log.invoke("Native OK: " + path + " (" + file.length() + " bytes)");
                }
            } catch (Exception e) {
                i2++;
                String str2 = e.getClass().getSimpleName() + ": " + e.getMessage();
                if (str.length() == 0) {
                    str = str2;
                }
                if (i2 <= 3) {
                    log.invoke("Native 失败: " + path + " - " + str2);
                }
            }
        }
        log.invoke("Native 结果: 成功=" + i + ", 失败=" + i2);
        if (i2 == 0 && i > 0) {
            return TuplesKt.to(true, "亮度覆盖成功 (Native) - " + i + " 个文件");
        }
        if (i > 0) {
            return TuplesKt.to(true, "部分成功 - " + i + "/" + (i2 + i));
        }
        return TuplesKt.to(false, "Native 全部失败: " + ((Object) str));
    }

    static final boolean copyDirNative$lambda$12(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    private final void cleanCache(File cacheDir) {
        FilesKt.deleteRecursively(cacheDir);
    }
}
