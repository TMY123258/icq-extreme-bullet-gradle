package com.icq.wd.service;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.webkit.MimeTypeMap;
import androidx.autofill.HintConstants;
import cd.hp;
import com.icq.wd.utils.FileUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: FileInjector.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002GHB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0086@¢\u0006\u0002\u0010\u0017JD\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0086@¢\u0006\u0002\u0010\u0017J \u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J(\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0016\u0010 \u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\"JB\u0010#\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0082@¢\u0006\u0002\u0010\u0017JD\u0010$\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0086@¢\u0006\u0002\u0010\u0017J\u0016\u0010&\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010'J4\u0010(\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00052\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050,H\u0086@¢\u0006\u0002\u0010-J&\u0010.\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00100J\u001e\u00101\u001a\u00020!2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u00052\u0006\u00104\u001a\u00020\u0005H\u0002J \u00105\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00102J\u001e\u00106\u001a\u0002072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00102J\u0016\u00109\u001a\u0002072\u0006\u00108\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010:J\u0016\u0010;\u001a\u0002072\u0006\u00108\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010:J\"\u0010<\u001a\u0004\u0018\u00010\u00052\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0005H\u0002J\u0010\u0010B\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u0005H\u0002J\u0010\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020FH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/icq/wd/service/FileInjector;", "", "<init>", "()V", "TAG", "", "GAME_PKG", "TARGET_DIR", "CLONE_DIR", "SAVED_DIR", "PAKS_DIR", "PAKS_NC_DIR", "injectLocalFiles", "Lcom/icq/wd/service/FileInjector$InjectResult;", "context", "Landroid/content/Context;", "filePaths", "", "authMode", "Lcom/icq/wd/service/AuthMode;", "onStep", "Lkotlin/Function1;", "", "(Landroid/content/Context;Ljava/util/List;Lcom/icq/wd/service/AuthMode;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "injectZipToGameRoot", "extractZipSafe", "zipFile", "Ljava/io/File;", "destDir", "tryExtractZip", "cs", "Ljava/nio/charset/Charset;", "initPaks", "", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doInjectFromLocal", "injectFromAssets", "assetPaths", "forceStopGame", "(Lcom/icq/wd/service/AuthMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanConflictFiles", "", "dir", "keepNames", "", "(Landroid/content/Context;Lcom/icq/wd/service/AuthMode;Ljava/lang/String;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "alignFileMode", "fileName", "(Lcom/icq/wd/service/AuthMode;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureDir", "(Lcom/icq/wd/service/AuthMode;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findFileBlockingPath", hp.o, "shellMd5", "execCommand", "Lcom/icq/wd/service/FileInjector$ShellResult;", "command", "execDirect", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execRoot", "findSafDocumentId", "resolver", "Landroid/content/ContentResolver;", "treeUri", "Landroid/net/Uri;", "displayName", "mimeTypeForName", HintConstants.AUTOFILL_HINT_NAME, "formatSize", "bytes", "", "InjectResult", "ShellResult", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FileInjector {
    public static final int $stable = 0;
    private static final String GAME_PKG = "com.tencent.tmgp.pubgmhd";
    private static final String TAG = "FileInjector";
    public static final FileInjector INSTANCE = new FileInjector();
    private static final String TARGET_DIR = "/storage/emulated/0/Android/data/com.tencent.tmgp.pubgmhd/files/UE4Game/ShadowTrackerExtra/ShadowTrackerExtra/Saved/Paks/";
    private static final String CLONE_DIR = "/storage/emulated/999/Android/data/com.tencent.tmgp.pubgmhd/files/UE4Game/ShadowTrackerExtra/ShadowTrackerExtra/Saved/Paks/";
    private static final String SAVED_DIR = "/storage/emulated/0/Android/data/com.tencent.tmgp.pubgmhd/files/UE4Game/ShadowTrackerExtra/ShadowTrackerExtra/Saved";
    private static final String PAKS_DIR = "/storage/emulated/0/Android/data/com.tencent.tmgp.pubgmhd/files/UE4Game/ShadowTrackerExtra/ShadowTrackerExtra/Saved/Paks";
    private static final String PAKS_NC_DIR = "/storage/emulated/0/Android/data/com.tencent.tmgp.pubgmhd/files/UE4Game/ShadowTrackerExtra/ShadowTrackerExtra/Saved/PaksNC";

    /* compiled from: FileInjector.kt */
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
                iArr[AuthMode.SAF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AuthMode.DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AuthMode.ROOT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private FileInjector() {
    }

    /* compiled from: FileInjector.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/icq/wd/service/FileInjector$InjectResult;", "", "<init>", "()V", "Success", "Error", "AuthNotReady", "Lcom/icq/wd/service/FileInjector$InjectResult$AuthNotReady;", "Lcom/icq/wd/service/FileInjector$InjectResult$Error;", "Lcom/icq/wd/service/FileInjector$InjectResult$Success;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class InjectResult {
        public static final int $stable = 0;

        public /* synthetic */ InjectResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: FileInjector.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/icq/wd/service/FileInjector$InjectResult$Success;", "Lcom/icq/wd/service/FileInjector$InjectResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Success extends InjectResult {
            public static final int $stable = 0;
            public static final Success INSTANCE = new Success();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 134732418;
            }

            public String toString() {
                return "Success";
            }

            private Success() {
                super(null);
            }
        }

        private InjectResult() {
        }

        /* compiled from: FileInjector.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/icq/wd/service/FileInjector$InjectResult$Error;", "Lcom/icq/wd/service/FileInjector$InjectResult;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends InjectResult {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.message;
                }
                return error.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Error copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Error(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Error(message=" + this.message + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

        }

        /* compiled from: FileInjector.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/icq/wd/service/FileInjector$InjectResult$AuthNotReady;", "Lcom/icq/wd/service/FileInjector$InjectResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AuthNotReady extends InjectResult {
            public static final int $stable = 0;
            public static final AuthNotReady INSTANCE = new AuthNotReady();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AuthNotReady)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 871579961;
            }

            public String toString() {
                return "AuthNotReady";
            }

            private AuthNotReady() {
                super(null);
            }
        }
    }

    public static /* synthetic */ Object injectLocalFiles$default(FileInjector fileInjector, Context context, List list, AuthMode authMode, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        return fileInjector.injectLocalFiles(context, list, authMode, function1, continuation);
    }

    public final Object injectLocalFiles(Context context, List<String> list, AuthMode authMode, Function1<? super String, Unit> function1, Continuation<? super InjectResult> continuation) {
        Logger.INSTANCE.i("===== 开始注入 (本地文件) =====");
        Logger.INSTANCE.i("文件数: " + list.size());
        Logger.INSTANCE.i("授权方式: " + authMode.getDisplayName());
        if (function1 != null) {
            function1.invoke("准备注入 - " + authMode.getDisplayName());
        }
        if (list.isEmpty()) {
            return new InjectResult.Error("没有需要注入的文件");
        }
        for (String str : list) {
            File file = new File(str);
            if (!file.exists() || !file.isFile()) {
                Logger.INSTANCE.e("文件不存在: " + str);
                return new InjectResult.Error("文件不存在: " + file.getName());
            }
            FileUtils fileUtils = FileUtils.INSTANCE;
            File file2 = new File(TARGET_DIR);
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (fileUtils.safeFileIn(file2, name) == null) {
                Logger.INSTANCE.e("非法文件名，拒绝注入: " + file.getName());
                return new InjectResult.Error("文件名非法: " + file.getName());
            }
            Logger.INSTANCE.i("文件就绪: " + file.getName() + " (" + formatSize(file.length()) + ")");
        }
        if (function1 != null) {
            function1.invoke("找到 " + list.size() + " 个文件");
        }
        return doInjectFromLocal(context, list, authMode, function1, continuation);
    }

    public static /* synthetic */ Object injectZipToGameRoot$default(FileInjector fileInjector, Context context, List list, AuthMode authMode, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        return fileInjector.injectZipToGameRoot(context, list, authMode, function1, continuation);
    }

    public final Object injectZipToGameRoot(Context context, List<String> list, AuthMode authMode, Function1<? super String, Unit> function1, Continuation<? super InjectResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new FileInjector$injectZipToGameRoot$2(list, authMode, function1, context, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> extractZipSafe(File zipFile, File destDir) {
        List<String> tryExtractZip = tryExtractZip(zipFile, destDir, Charsets.UTF_8);
        if (tryExtractZip != null) {
            return tryExtractZip;
        }
        Logger.INSTANCE.w("UTF-8 解出乱码文件名，改按 GBK 重解: " + zipFile.getName());
        FilesKt.deleteRecursively(destDir);
        destDir.mkdirs();
        Charset forName = Charset.forName("GBK");
        Intrinsics.checkNotNullExpressionValue(forName, "forName(...)");
        return tryExtractZip(zipFile, destDir, forName);
    }

    private final List<String> tryExtractZip(File zipFile, File destDir, Charset cs) {
        ArrayList arrayList = new ArrayList();
        String canonicalPath = destDir.getCanonicalPath();
        try {
            InputStream fileInputStream = new FileInputStream(zipFile);
            FileOutputStream zipInputStream = new ZipInputStream(fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192), cs);
            try {
                ZipInputStream zipInputStream2 = zipInputStream;
                while (true) {
                    ZipEntry nextEntry = zipInputStream2.getNextEntry();
                    if (nextEntry != null) {
                        String name = nextEntry.getName();
                        Intrinsics.checkNotNull(name);
                        if (!StringsKt.isBlank(name)) {
                            if (StringsKt.contains$default((CharSequence) name, (char) 65533, false, 2, (Object) null)) {
                                CloseableKt.closeFinally(zipInputStream, null);
                                return arrayList;
                            }
                            File file = new File(destDir, name);
                            String canonicalPath2 = file.getCanonicalPath();
                            Intrinsics.checkNotNullExpressionValue(canonicalPath2, "getCanonicalPath(...)");
                            if (!StringsKt.startsWith$default(canonicalPath2, canonicalPath + File.separator, false, 2, (Object) null)) {
                                throw new IOException("非法路径: " + name);
                            }
                            if (nextEntry.isDirectory()) {
                                file.mkdirs();
                            } else {
                                File parentFile = file.getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                }
                                zipInputStream = new FileOutputStream(file);
                                try {
                                    ByteStreamsKt.copyTo$default(zipInputStream2, zipInputStream, 0, 2, null);
                                    CloseableKt.closeFinally(zipInputStream, null);
                                    arrayList.add(name);
                                } finally {
                                }
                            }
                            zipInputStream2.closeEntry();
                        }
                    } else {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(zipInputStream, null);
                        return arrayList;
                    }
                }
            } finally {
            }
        } catch (Exception e) {
            Logger.INSTANCE.e("解压异常(" + cs.name() + "): " + e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x02fa, code lost:
    
        if (r1 != r3) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0238, code lost:
    
        if (r1 == r3) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x015d, code lost:
    
        if (execCommand(r4, r6, r2) == r3) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00f2, code lost:
    
        if (forceStopGame(r1, r2) == r3) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initPaks(android.content.Context r18, kotlin.coroutines.Continuation<? super java.lang.Boolean> r19) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 35, insn: 0x0866: MOVE (r14 I:??[OBJECT, ARRAY]) = (r35 I:??[OBJECT, ARRAY]), block:B:802:0x0864 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:519:0x216b -> B:289:0x2175). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x2763 -> B:16:0x276a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x282f -> B:19:0x25b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x27bc -> B:17:0x2772). Please report as a decompilation issue!!! */
    public final java.lang.Object doInjectFromLocal(android.content.Context r50, java.util.List<java.lang.String> r51, com.icq.wd.service.AuthMode r52, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r53, kotlin.coroutines.Continuation<? super com.icq.wd.service.FileInjector.InjectResult> r54) {
        /*
            Method dump skipped, instructions count: 10670
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    static final CharSequence doInjectFromLocal$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String name = new File(it).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    static final CharSequence doInjectFromLocal$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FileUtils fileUtils = FileUtils.INSTANCE;
        String name = new File(it).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return fileUtils.shellQuote(name);
    }

    static final CharSequence doInjectFromLocal$lambda$11(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FileUtils fileUtils = FileUtils.INSTANCE;
        String name = new File(it).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return "-e " + fileUtils.shellQuote(name);
    }

    public static /* synthetic */ Object injectFromAssets$default(FileInjector fileInjector, Context context, List list, AuthMode authMode, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        return fileInjector.injectFromAssets(context, list, authMode, function1, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:105|106|107|108|(4:136|137|(7:139|72|73|(0)(0)|90|91|(1:92))|32)(10:110|111|112|113|114|115|116|117|118|119)|123|124|125|(1:127)|128|91|(1:92)) */
    /* JADX WARN: Can't wrap try/catch for region: R(12:12|(3:13|14|15)|16|17|(1:19)(1:58)|20|21|(3:24|(3:41|42|43)(3:26|27|(4:29|30|(7:34|16|17|(0)(0)|20|21|(1:22))|32)(1:35))|36)|44|45|46|(4:48|(1:50)|51|52)(4:53|(1:55)|56|57)) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(10:5|6|(1:(1:(1:(1:(14:12|13|14|15|16|17|(1:19)(1:58)|20|21|(3:24|(3:41|42|43)(3:26|27|(4:29|30|(7:34|16|17|(0)(0)|20|21|(1:22))|32)(1:35))|36)|44|45|46|(4:48|(1:50)|51|52)(4:53|(1:55)|56|57))(2:66|67))(15:68|69|70|71|72|73|(6:163|164|165|166|167|168)(8:75|76|77|78|79|80|(7:82|83|84|85|86|87|88)(1:156)|89)|90|91|(4:94|(1:96)|97|(3:99|(2:101|102)(1:104)|103)(12:105|106|107|108|(4:136|137|(7:139|72|73|(0)(0)|90|91|(1:92))|32)(10:110|111|112|113|114|115|116|117|118|119)|123|124|125|(1:127)|128|91|(1:92)))|146|147|(5:149|21|(1:22)|44|45)|46|(0)(0)))(12:183|184|185|186|187|91|(1:92)|146|147|(0)|46|(0)(0)))(1:190))(4:203|(1:205)|206|(2:208|209)(2:210|(2:218|219)(4:(1:214)|215|(1:217)|32)))|191|192|193|194|195|(10:197|186|187|91|(1:92)|146|147|(0)|46|(0)(0))|32))|220|6|(0)(0)|191|192|193|194|195|(0)|32|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:163|164|165|166|167|168) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:82|83|84|85|86|87|88) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:75|76|77|78|79|80|(7:82|83|84|85|86|87|88)(1:156)|89) */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0231, code lost:
    
        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r10.add(r7));
        r1 = r14;
        r14 = r13;
        r13 = r1;
        r2 = r24;
        r1 = r25;
        r4 = r26;
        r7 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x041f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0420, code lost:
    
        r8 = r19;
        r12 = r20;
        r14 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x03c4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x03a8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x03a9, code lost:
    
        r2 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x03c6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x03c7, code lost:
    
        r2 = r19;
        r1 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0348, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x034d, code lost:
    
        r1 = r24;
        r24 = r0;
        r2 = r4;
        r4 = r6;
        r6 = r7;
        r7 = r13;
        r14 = r21;
        r13 = r12;
        r12 = r20;
        r20 = r8;
        r8 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0218, code lost:
    
        r7 = r24;
        r6 = r0;
        r0 = r9;
        r9 = r11;
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0216, code lost:
    
        r24 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0596, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x031b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x054c A[Catch: Exception -> 0x0596, CancellationException -> 0x05c5, TryCatch #8 {Exception -> 0x0596, blocks: (B:17:0x0544, B:19:0x054c, B:58:0x0570), top: B:16:0x0544 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0570 A[Catch: Exception -> 0x0596, CancellationException -> 0x05c5, TRY_LEAVE, TryCatch #8 {Exception -> 0x0596, blocks: (B:17:0x0544, B:19:0x054c, B:58:0x0570), top: B:16:0x0544 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0237  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x030a -> B:64:0x0313). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x053f -> B:16:0x0544). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x059e -> B:20:0x05bf). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object injectFromAssets(android.content.Context r24, java.util.List<java.lang.String> r25, com.icq.wd.service.AuthMode r26, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r27, kotlin.coroutines.Continuation<? super com.icq.wd.service.FileInjector.InjectResult> r28) {
        /*
            Method dump skipped, instructions count: 1577
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|1|(2:3|(4:5|6|7|(1:(1:(7:11|12|13|(1:15)(1:20)|16|17|18)(2:21|22))(4:23|24|25|26))(4:27|28|(4:30|(1:32)|25|26)(1:34)|33)))|38|6|7|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0078, code lost:
    
        if (r8 == r2) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b9, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ba, code lost:
    
        com.icq.wd.service.Logger.INSTANCE.w("force-stop 异常: " + r6.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object forceStopGame(com.icq.wd.service.AuthMode authMode, Continuation<? super kotlin.Unit> continuation) {
        return kotlin.Unit.INSTANCE;
        }


    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(2:9|(2:11|(2:13|(2:15|(14:17|18|19|20|(2:23|21)|24|25|(4:28|(2:30|31)(1:33)|32|26)|34|35|(1:37)|38|39|40)(2:42|43))(9:44|45|46|47|(1:49)(1:61)|50|51|(2:53|(1:55)(6:57|47|(0)(0)|50|51|(2:58|(12:60|20|(1:21)|24|25|(1:26)|34|35|(0)|38|39|40))(0)))(0)|56))(5:62|63|64|65|(2:67|68)(2:69|70)))(3:71|72|73))(3:121|122|(2:124|(2:126|127)(4:128|(14:130|131|132|(4:135|(2:142|143)|141|133)|145|146|(4:149|(3:151|152|153)(1:155)|154|147)|156|157|(6:160|161|162|164|165|158)|169|170|171|172)(1:184)|173|174))(2:185|(2:187|56)(1:188)))|74|(2:76|(2:78|56)(3:79|65|(0)(0)))(8:80|(2:83|81)|84|85|(4:88|(3:90|91|92)(1:94)|93|86)|95|96|(2:98|99)(5:100|(6:103|(2:105|(1:107)(2:111|110))(1:112)|108|109|110|101)|113|114|(4:116|117|118|119)(4:120|51|(0)(0)|56)))))|193|6|7|(0)(0)|74|(0)(0)|(2:(0)|(1:180))) */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x061f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0620, code lost:
    
        com.icq.wd.service.Logger.INSTANCE.w("清理冲突pak异常: " + r0.getMessage());
        r14 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x061b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x061c, code lost:
    
        r19 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0589 A[Catch: Exception -> 0x061f, LOOP:0: B:21:0x0583->B:23:0x0589, LOOP_END, TryCatch #0 {Exception -> 0x061f, blocks: (B:18:0x006d, B:20:0x0564, B:21:0x0583, B:23:0x0589, B:25:0x059d, B:26:0x05ac, B:28:0x05b2, B:30:0x05c1, B:35:0x05c7, B:37:0x05d2, B:45:0x00b0, B:47:0x047b, B:49:0x0483, B:51:0x03ed, B:53:0x03f3, B:58:0x04c3, B:61:0x0497, B:63:0x00dd, B:72:0x00f4, B:118:0x03ce, B:120:0x03d3, B:122:0x0101, B:126:0x010f), top: B:7:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x05b2 A[Catch: Exception -> 0x061f, TryCatch #0 {Exception -> 0x061f, blocks: (B:18:0x006d, B:20:0x0564, B:21:0x0583, B:23:0x0589, B:25:0x059d, B:26:0x05ac, B:28:0x05b2, B:30:0x05c1, B:35:0x05c7, B:37:0x05d2, B:45:0x00b0, B:47:0x047b, B:49:0x0483, B:51:0x03ed, B:53:0x03f3, B:58:0x04c3, B:61:0x0497, B:63:0x00dd, B:72:0x00f4, B:118:0x03ce, B:120:0x03d3, B:122:0x0101, B:126:0x010f), top: B:7:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x05d2 A[Catch: Exception -> 0x061f, TRY_LEAVE, TryCatch #0 {Exception -> 0x061f, blocks: (B:18:0x006d, B:20:0x0564, B:21:0x0583, B:23:0x0589, B:25:0x059d, B:26:0x05ac, B:28:0x05b2, B:30:0x05c1, B:35:0x05c7, B:37:0x05d2, B:45:0x00b0, B:47:0x047b, B:49:0x0483, B:51:0x03ed, B:53:0x03f3, B:58:0x04c3, B:61:0x0497, B:63:0x00dd, B:72:0x00f4, B:118:0x03ce, B:120:0x03d3, B:122:0x0101, B:126:0x010f), top: B:7:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0483 A[Catch: Exception -> 0x061f, TryCatch #0 {Exception -> 0x061f, blocks: (B:18:0x006d, B:20:0x0564, B:21:0x0583, B:23:0x0589, B:25:0x059d, B:26:0x05ac, B:28:0x05b2, B:30:0x05c1, B:35:0x05c7, B:37:0x05d2, B:45:0x00b0, B:47:0x047b, B:49:0x0483, B:51:0x03ed, B:53:0x03f3, B:58:0x04c3, B:61:0x0497, B:63:0x00dd, B:72:0x00f4, B:118:0x03ce, B:120:0x03d3, B:122:0x0101, B:126:0x010f), top: B:7:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x03f3 A[Catch: Exception -> 0x061f, TryCatch #0 {Exception -> 0x061f, blocks: (B:18:0x006d, B:20:0x0564, B:21:0x0583, B:23:0x0589, B:25:0x059d, B:26:0x05ac, B:28:0x05b2, B:30:0x05c1, B:35:0x05c7, B:37:0x05d2, B:45:0x00b0, B:47:0x047b, B:49:0x0483, B:51:0x03ed, B:53:0x03f3, B:58:0x04c3, B:61:0x0497, B:63:0x00dd, B:72:0x00f4, B:118:0x03ce, B:120:0x03d3, B:122:0x0101, B:126:0x010f), top: B:7:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x04c3 A[Catch: Exception -> 0x061f, TryCatch #0 {Exception -> 0x061f, blocks: (B:18:0x006d, B:20:0x0564, B:21:0x0583, B:23:0x0589, B:25:0x059d, B:26:0x05ac, B:28:0x05b2, B:30:0x05c1, B:35:0x05c7, B:37:0x05d2, B:45:0x00b0, B:47:0x047b, B:49:0x0483, B:51:0x03ed, B:53:0x03f3, B:58:0x04c3, B:61:0x0497, B:63:0x00dd, B:72:0x00f4, B:118:0x03ce, B:120:0x03d3, B:122:0x0101, B:126:0x010f), top: B:7:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0497 A[Catch: Exception -> 0x061f, TryCatch #0 {Exception -> 0x061f, blocks: (B:18:0x006d, B:20:0x0564, B:21:0x0583, B:23:0x0589, B:25:0x059d, B:26:0x05ac, B:28:0x05b2, B:30:0x05c1, B:35:0x05c7, B:37:0x05d2, B:45:0x00b0, B:47:0x047b, B:49:0x0483, B:51:0x03ed, B:53:0x03f3, B:58:0x04c3, B:61:0x0497, B:63:0x00dd, B:72:0x00f4, B:118:0x03ce, B:120:0x03d3, B:122:0x0101, B:126:0x010f), top: B:7:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0299 A[Catch: Exception -> 0x061b, TryCatch #3 {Exception -> 0x061b, blocks: (B:65:0x0291, B:67:0x0299, B:69:0x02b2, B:74:0x024a, B:76:0x0252, B:80:0x02cb, B:81:0x02ea, B:83:0x02f0, B:85:0x0304, B:86:0x0313, B:88:0x0319, B:91:0x0328, B:96:0x032c, B:98:0x0334, B:100:0x0354, B:101:0x0362, B:103:0x0368, B:105:0x0377, B:108:0x039f, B:114:0x03a3, B:116:0x03b3, B:124:0x0105, B:128:0x0114, B:130:0x0142, B:172:0x01fe, B:173:0x020b, B:182:0x0206, B:183:0x0209, B:185:0x0210, B:132:0x0145, B:133:0x014f, B:135:0x0155, B:137:0x0160, B:142:0x0168, B:146:0x016c, B:147:0x017d, B:149:0x0183, B:152:0x0190, B:157:0x0194, B:158:0x019b, B:160:0x01a1, B:162:0x01a8, B:167:0x01d4, B:170:0x01fb, B:179:0x0204), top: B:7:0x0041, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02b2 A[Catch: Exception -> 0x061b, TryCatch #3 {Exception -> 0x061b, blocks: (B:65:0x0291, B:67:0x0299, B:69:0x02b2, B:74:0x024a, B:76:0x0252, B:80:0x02cb, B:81:0x02ea, B:83:0x02f0, B:85:0x0304, B:86:0x0313, B:88:0x0319, B:91:0x0328, B:96:0x032c, B:98:0x0334, B:100:0x0354, B:101:0x0362, B:103:0x0368, B:105:0x0377, B:108:0x039f, B:114:0x03a3, B:116:0x03b3, B:124:0x0105, B:128:0x0114, B:130:0x0142, B:172:0x01fe, B:173:0x020b, B:182:0x0206, B:183:0x0209, B:185:0x0210, B:132:0x0145, B:133:0x014f, B:135:0x0155, B:137:0x0160, B:142:0x0168, B:146:0x016c, B:147:0x017d, B:149:0x0183, B:152:0x0190, B:157:0x0194, B:158:0x019b, B:160:0x01a1, B:162:0x01a8, B:167:0x01d4, B:170:0x01fb, B:179:0x0204), top: B:7:0x0041, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0252 A[Catch: Exception -> 0x061b, TryCatch #3 {Exception -> 0x061b, blocks: (B:65:0x0291, B:67:0x0299, B:69:0x02b2, B:74:0x024a, B:76:0x0252, B:80:0x02cb, B:81:0x02ea, B:83:0x02f0, B:85:0x0304, B:86:0x0313, B:88:0x0319, B:91:0x0328, B:96:0x032c, B:98:0x0334, B:100:0x0354, B:101:0x0362, B:103:0x0368, B:105:0x0377, B:108:0x039f, B:114:0x03a3, B:116:0x03b3, B:124:0x0105, B:128:0x0114, B:130:0x0142, B:172:0x01fe, B:173:0x020b, B:182:0x0206, B:183:0x0209, B:185:0x0210, B:132:0x0145, B:133:0x014f, B:135:0x0155, B:137:0x0160, B:142:0x0168, B:146:0x016c, B:147:0x017d, B:149:0x0183, B:152:0x0190, B:157:0x0194, B:158:0x019b, B:160:0x01a1, B:162:0x01a8, B:167:0x01d4, B:170:0x01fb, B:179:0x0204), top: B:7:0x0041, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02cb A[Catch: Exception -> 0x061b, TryCatch #3 {Exception -> 0x061b, blocks: (B:65:0x0291, B:67:0x0299, B:69:0x02b2, B:74:0x024a, B:76:0x0252, B:80:0x02cb, B:81:0x02ea, B:83:0x02f0, B:85:0x0304, B:86:0x0313, B:88:0x0319, B:91:0x0328, B:96:0x032c, B:98:0x0334, B:100:0x0354, B:101:0x0362, B:103:0x0368, B:105:0x0377, B:108:0x039f, B:114:0x03a3, B:116:0x03b3, B:124:0x0105, B:128:0x0114, B:130:0x0142, B:172:0x01fe, B:173:0x020b, B:182:0x0206, B:183:0x0209, B:185:0x0210, B:132:0x0145, B:133:0x014f, B:135:0x0155, B:137:0x0160, B:142:0x0168, B:146:0x016c, B:147:0x017d, B:149:0x0183, B:152:0x0190, B:157:0x0194, B:158:0x019b, B:160:0x01a1, B:162:0x01a8, B:167:0x01d4, B:170:0x01fb, B:179:0x0204), top: B:7:0x0041, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0043  */
    /* JADX WARN: Type inference failed for: r32v0, types: [com.icq.wd.service.FileInjector] */
    /* JADX WARN: Type inference failed for: r4v52, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x046c -> B:43:0x047b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cleanConflictFiles(android.content.Context r33, com.icq.wd.service.AuthMode r34, java.lang.String r35, java.util.Set<java.lang.String> r36, kotlin.coroutines.Continuation<? super java.lang.Integer> r37) {
        /*
            Method dump skipped, instructions count: 1600
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    static final CharSequence cleanConflictFiles$lambda$20(String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FileUtils.INSTANCE.shellQuote(str + it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(2:10|11)(2:19|20))(3:21|22|(1:24))|12|(1:14)(1:18)|15|16))|27|6|7|(0)(0)|12|(0)(0)|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00bc, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00bd, code lost:
    
        com.icq.wd.service.Logger.INSTANCE.w("chmod异常: " + r7.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008c A[Catch: Exception -> 0x00bc, TryCatch #0 {Exception -> 0x00bc, blocks: (B:11:0x003a, B:12:0x0084, B:14:0x008c, B:18:0x009f, B:22:0x0049), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009f A[Catch: Exception -> 0x00bc, TRY_LEAVE, TryCatch #0 {Exception -> 0x00bc, blocks: (B:11:0x003a, B:12:0x0084, B:14:0x008c, B:18:0x009f, B:22:0x0049), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object alignFileMode(com.icq.wd.service.AuthMode authMode, String str, String str2, Continuation<? super kotlin.Unit> continuation) {
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(9:23|24|(4:27|(3:29|30|31)(1:33)|32|25)|34|35|(2:38|36)|39|40|(1:42)))|12|13|14))|45|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0056, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01cf, code lost:
    
        com.icq.wd.service.Logger.INSTANCE.w("ensureDir 异常: " + r0.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object ensureDir(com.icq.wd.service.AuthMode r23, java.lang.String r24, kotlin.coroutines.Continuation<? super java.lang.Boolean> r25) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    private final String findFileBlockingPath(String path) {
        try {
            List split$default = StringsKt.split$default((CharSequence) StringsKt.trimStart(StringsKt.trimEnd(path, '/'), '/'), new String[]{"/"}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : split$default) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append('/').append((String) it.next());
                File file = new File(sb.toString());
                if (file.exists() && !file.isDirectory()) {
                    return file.getPath();
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object shellMd5(com.icq.wd.service.AuthMode authMode, String str, Continuation<? super String> continuation) {
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a8, code lost:
    
        if (r14 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ff, code lost:
    
        if (r14 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0160, code lost:
    
        if (r14 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object execCommand(com.icq.wd.service.AuthMode r12, java.lang.String r13, kotlin.coroutines.Continuation<? super com.icq.wd.service.FileInjector.ShellResult> r14) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object execDirect(String str, Continuation<? super ShellResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new FileInjector$execDirect$2(str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object execRoot(String str, Continuation<? super ShellResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new FileInjector$execRoot$2(str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        r10 = r10.getString(0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final String findSafDocumentId(android.content.ContentResolver contentResolver, android.net.Uri uri, String str) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String mimeTypeForName(String name) {
        String lowerCase = StringsKt.substringAfterLast(name, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
        return mimeTypeFromExtension == null ? "application/octet-stream" : mimeTypeFromExtension;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatSize(long bytes) {
        if (bytes >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            return (bytes / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) + "MB";
        }
        if (bytes >= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            return (bytes / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) + "KB";
        }
        return bytes + "B";
    }

    /* compiled from: FileInjector.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/icq/wd/service/FileInjector$ShellResult;", "", "success", "", "output", "", "error", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getSuccess", "()Z", "getOutput", "()Ljava/lang/String;", "getError", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ShellResult {
        public static final int $stable = 0;
        private final String error;
        private final String output;
        private final boolean success;

        public static /* synthetic */ ShellResult copy$default(ShellResult shellResult, boolean z, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = shellResult.success;
            }
            if ((i & 2) != 0) {
                str = shellResult.output;
            }
            if ((i & 4) != 0) {
                str2 = shellResult.error;
            }
            return shellResult.copy(z, str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* renamed from: component2, reason: from getter */
        public final String getOutput() {
            return this.output;
        }

        /* renamed from: component3, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final ShellResult copy(boolean success, String output, String error) {
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(error, "error");
            return new ShellResult(success, output, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShellResult)) {
                return false;
            }
            ShellResult shellResult = (ShellResult) other;
            return this.success == shellResult.success && Intrinsics.areEqual(this.output, shellResult.output) && Intrinsics.areEqual(this.error, shellResult.error);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.success) * 31) + this.output.hashCode()) * 31) + this.error.hashCode();
        }

        public String toString() {
            return "ShellResult(success=" + this.success + ", output=" + this.output + ", error=" + this.error + ")";
        }

        public ShellResult(boolean z, String output, String error) {
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(error, "error");
            this.success = z;
            this.output = output;
            this.error = error;
        }

    }
}
