package com.icq.wd.utils;

import android.content.Context;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.icq.wd.data.ModelsKt;
import com.icq.wd.data.SchemeItem;
import com.icq.wd.data.SubScheme;
import com.icq.wd.ui.QuickSettingsTile;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: FileUtils.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005J\u001e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0005J\u0016\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0005J\u001e\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005J\u0016\u0010 \u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0005J\u001e\u0010!\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005J\u0016\u0010\"\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0005J\u001e\u0010#\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005J\u000e\u0010$\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\u0014J \u0010&\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\rH\u0002J\u000e\u0010)\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014J\"\u0010*\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0005J*\u0010-\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0005J*\u0010.\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0005J2\u0010/\u001a\b\u0012\u0004\u0012\u00020\u0005002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u00101\u001a\u00020\nJ\u0016\u00102\u001a\u0002032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00104\u001a\u000205Jn\u00106\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00052:\b\u0002\u00108\u001a4\u0012\u0013\u0012\u00110:¢\u0006\f\b;\u0012\b\b\u000b\u0012\u0004\b\b(<\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b;\u0012\b\b\u000b\u0012\u0004\b\b(=\u0012\u0004\u0012\u000203\u0018\u000109J*\u0010>\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0005Jn\u0010?\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00052:\b\u0002\u00108\u001a4\u0012\u0013\u0012\u00110:¢\u0006\f\b;\u0012\b\b\u000b\u0012\u0004\b\b(<\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b;\u0012\b\b\u000b\u0012\u0004\b\b(=\u0012\u0004\u0012\u000203\u0018\u000109R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/icq/wd/utils/FileUtils;", "", "<init>", "()V", "TAG", "", "MODES_DIR_NAME", "SAFE_NAME_REGEX", "Lkotlin/text/Regex;", "isSafeFileName", "", HintConstants.AUTOFILL_HINT_NAME, "safeFileIn", "Ljava/io/File;", "dir", "shellQuote", "value", "openAssetSmart", "Ljava/io/InputStream;", "context", "Landroid/content/Context;", "assetPath", "copyAssetSmart", "destFile", "getModesDir", "getYuanbanDir", "getGongnengDir", "getGongnengModeDir", "modeId", "isYuanbanFileDownloaded", "fileName", "isGongnengFileDownloaded", "getYuanbanFilePath", "getGongnengFilePath", "deleteYuanbanFile", "deleteGongnengFile", "getDownloadedSize", "", "copyAllFromAssetDir", "assetDir", "destDir", "ensureBundledFiles", "getSchemeDir", "schemeId", "subLabel", "isSchemeFileDownloaded", "getSchemeFilePath", "getSchemeAllFiles", "", "includeZip", "ensureSchemeBundledFiles", "", QuickSettingsTile.SCHEME_EXTRA, "Lcom/icq/wd/data/SchemeItem;", "downloadSchemeFile", "fileUrl", "onProgress", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "pct", NotificationCompat.CATEGORY_MESSAGE, "needsDownload", "downloadAndExtractZip", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FileUtils {
    private static final String MODES_DIR_NAME = "modes";
    private static final String TAG = "FileUtils";
    public static final FileUtils INSTANCE = new FileUtils();
    private static final Regex SAFE_NAME_REGEX = new Regex("^[\\p{L}\\p{N}._-]+$");
    public static final int $stable = 8;

    private FileUtils() {
    }

    public final boolean isSafeFileName(String name) {
        String str = name;
        if (str == null || str.length() == 0 || name.length() > 255 || StringsKt.contains$default((CharSequence) str, (CharSequence) "..", false, 2, (Object) null)) {
            return false;
        }
        return SAFE_NAME_REGEX.matches(str);
    }

    public final File safeFileIn(File dir, String name) {
        File canonicalFile;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!isSafeFileName(name)) {
            return null;
        }
        try {
            canonicalFile = new File(dir, name).getCanonicalFile();
        } catch (Exception unused) {
        }
        if (Intrinsics.areEqual(canonicalFile.getParentFile(), dir.getCanonicalFile())) {
            return canonicalFile;
        }
        return null;
    }

    public final String shellQuote(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return "'" + StringsKt.replace$default(value, "'", "'\\''", false, 4, (Object) null) + "'";
    }

    public final InputStream openAssetSmart(Context context, String assetPath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetPath, "assetPath");
        try {
            Log.i(TAG, "从 assets 读取: " + assetPath);
            return context.getAssets().open(assetPath);
        } catch (Exception e) {
            Log.w(TAG, "assets 中找不到: " + assetPath + " - " + e.getMessage());
            return null;
        }
    }

    public final boolean copyAssetSmart(Context context, String assetPath, File destFile) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetPath, "assetPath");
        Intrinsics.checkNotNullParameter(destFile, "destFile");
        try {
            FileOutputStream open = context.getAssets().open(assetPath);
            try {
                InputStream inputStream = open;
                File parentFile = destFile.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                open = new FileOutputStream(destFile);
                try {
                    Intrinsics.checkNotNull(inputStream);
                    ByteStreamsKt.copyTo$default(inputStream, open, 0, 2, null);
                    CloseableKt.closeFinally(open, null);
                    CloseableKt.closeFinally(open, null);
                    Log.i(TAG, "从 assets 复制: " + assetPath + " (" + destFile.length() + " bytes) -> " + destFile.getName());
                    return true;
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            Log.w(TAG, "复制失败: " + assetPath + " - " + e.getMessage());
            return false;
        }
    }

    public final File getModesDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(context.getExternalFilesDir(null), MODES_DIR_NAME);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final File getYuanbanDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(getModesDir(context), "yuanban");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final File getGongnengDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(getModesDir(context), "gongneng");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final File getGongnengModeDir(Context context, String modeId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        File file = new File(getGongnengDir(context), modeId);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final boolean isYuanbanFileDownloaded(Context context, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (fileName.length() == 0) {
            return false;
        }
        File file = new File(getYuanbanDir(context), fileName);
        if (file.exists() && file.length() > 0) {
            return true;
        }
        File file2 = new File(getModesDir(context), fileName);
        return file2.exists() && file2.length() > 0;
    }

    public final boolean isGongnengFileDownloaded(Context context, String modeId, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (fileName.length() == 0) {
            return false;
        }
        File file = new File(getGongnengModeDir(context, modeId), fileName);
        return file.exists() && file.length() > 0;
    }

    public final String getYuanbanFilePath(Context context, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        File file = new File(getYuanbanDir(context), fileName);
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }
        File file2 = new File(getModesDir(context), fileName);
        if (file2.exists()) {
            String absolutePath2 = file2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            return absolutePath2;
        }
        String absolutePath3 = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
        return absolutePath3;
    }

    public final String getGongnengFilePath(Context context, String modeId, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String absolutePath = new File(getGongnengModeDir(context, modeId), fileName).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final boolean deleteYuanbanFile(Context context, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (fileName.length() == 0) {
            return false;
        }
        File file = new File(getYuanbanDir(context), fileName);
        boolean delete = file.exists() ? file.delete() : false;
        File file2 = new File(getModesDir(context), fileName);
        if (!file2.exists() || !file2.isFile()) {
            return delete;
        }
        file2.delete();
        return true;
    }

    public final boolean deleteGongnengFile(Context context, String modeId, String fileName) {
        File[] listFiles;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (fileName.length() == 0) {
            return false;
        }
        File file = new File(getGongnengModeDir(context, modeId), fileName);
        boolean delete = file.exists() ? file.delete() : false;
        File file2 = new File(getGongnengDir(context), modeId);
        if (file2.exists() && (listFiles = file2.listFiles()) != null && listFiles.length == 0) {
            file2.delete();
        }
        return delete;
    }

    public final long getDownloadedSize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator it = SequencesKt.filter(FilesKt.walkTopDown(getModesDir(context)), new Function1() { // from class: com.icq.wd.utils.FileUtils$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FileUtils.getDownloadedSize$lambda$2((File) obj));
            }
        }).iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((File) it.next()).length();
        }
        return j;
    }

    static final boolean getDownloadedSize$lambda$2(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    private final boolean copyAllFromAssetDir(Context context, String assetDir, File destDir) {
        try {
            String[] list = context.getAssets().list(assetDir);
            boolean z = true;
            if (list != null) {
                if (!(list.length == 0)) {
                    Iterator it = ArrayIteratorKt.iterator(list);
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        File file = new File(destDir, str);
                        if (!file.exists() || file.length() == 0) {
                            if (!copyAssetSmart(context, assetDir + "/" + str, file)) {
                                z = false;
                            }
                        }
                    }
                }
            }
            return z;
        } catch (Exception e) {
            Log.w(TAG, "无法列出 assets 目录 " + assetDir + ": " + e.getMessage());
            return false;
        }
    }

    public final boolean ensureBundledFiles(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = true;
        for (SchemeItem schemeItem : ModelsKt.getSchemeList()) {
            if (schemeItem.isGongneng() || schemeItem.getSubSchemes() == null) {
                FileUtils fileUtils = this;
                Context context2 = context;
                if (!fileUtils.copyAllFromAssetDir(context2, schemeItem.getAssetDir(), getSchemeDir$default(fileUtils, context2, schemeItem.getId(), null, 4, null))) {
                    z = false;
                }
                this = fileUtils;
                context = context2;
            } else {
                for (SubScheme subScheme : schemeItem.getSubSchemes()) {
                    if (!this.copyAllFromAssetDir(context, subScheme.getAssetDir(), this.getSchemeDir(context, schemeItem.getId(), subScheme.getLabel()))) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    public static /* synthetic */ File getSchemeDir$default(FileUtils fileUtils, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return fileUtils.getSchemeDir(context, str, str2);
    }

    public final File getSchemeDir(Context context, String schemeId, String subLabel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemeId, "schemeId");
        File file = new File(getModesDir(context), schemeId);
        return subLabel != null ? new File(file, subLabel) : file;
    }

    public static /* synthetic */ boolean isSchemeFileDownloaded$default(FileUtils fileUtils, Context context, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return fileUtils.isSchemeFileDownloaded(context, str, str2, str3);
    }

    public final boolean isSchemeFileDownloaded(Context context, String schemeId, String fileName, String subLabel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemeId, "schemeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        File file = new File(getSchemeDir(context, schemeId, subLabel), fileName);
        return file.exists() && file.length() > 0;
    }

    public static /* synthetic */ String getSchemeFilePath$default(FileUtils fileUtils, Context context, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return fileUtils.getSchemeFilePath(context, str, str2, str3);
    }

    public final String getSchemeFilePath(Context context, String schemeId, String fileName, String subLabel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemeId, "schemeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String absolutePath = new File(getSchemeDir(context, schemeId, subLabel), fileName).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static /* synthetic */ List getSchemeAllFiles$default(FileUtils fileUtils, Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        return fileUtils.getSchemeAllFiles(context, str, str2, z);
    }

    public final List<String> getSchemeAllFiles(Context context, String schemeId, String subLabel, boolean includeZip) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemeId, "schemeId");
        File schemeDir = getSchemeDir(context, schemeId, subLabel);
        if (!schemeDir.exists()) {
            return CollectionsKt.emptyList();
        }
        File[] listFiles = schemeDir.listFiles();
        if (listFiles == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (File file : listFiles) {
            if (file.isFile() && file.length() > 0 && !Intrinsics.areEqual(file.getName(), "placeholder.txt")) {
                if (!includeZip) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.endsWith$default(name, ".zip", false, 2, (Object) null)) {
                    }
                }
                String name2 = file.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                if (!StringsKt.startsWith$default(name2, "_tmp_", false, 2, (Object) null)) {
                    arrayList.add(file);
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((File) it.next()).getAbsolutePath());
        }
        return arrayList3;
    }

    public final void ensureSchemeBundledFiles(Context context, SchemeItem scheme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        if (scheme.isGongneng() || scheme.getSubSchemes() == null) {
            copyAllFromAssetDir(context, scheme.getAssetDir(), getSchemeDir$default(this, context, scheme.getId(), null, 4, null));
            return;
        }
        for (SubScheme subScheme : scheme.getSubSchemes()) {
            copyAllFromAssetDir(context, subScheme.getAssetDir(), getSchemeDir(context, scheme.getId(), subScheme.getLabel()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean downloadSchemeFile$default(FileUtils fileUtils, Context context, String str, String str2, String str3, String str4, Function2 function2, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            function2 = null;
        }
        return fileUtils.downloadSchemeFile(context, str, str2, str3, str4, function2);
    }

    public final boolean downloadSchemeFile(Context context, String schemeId, String fileName, String fileUrl, String subLabel, Function2<? super Integer, ? super String, Unit> onProgress) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemeId, "schemeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        File schemeDir = getSchemeDir(context, schemeId, subLabel);
        schemeDir.mkdirs();
        File safeFileIn = safeFileIn(schemeDir, fileName);
        if (safeFileIn == null) {
            Log.e(TAG, "非法文件名，拒绝下载: " + fileName);
            if (onProgress != null) {
                onProgress.invoke(0, "文件名非法");
            }
            return false;
        }
        File file = new File(schemeDir, "_tmp_" + fileName + ".part");
        if (file.exists()) {
            file.delete();
        }
        int i = 1;
        while (i < 4) {
            if (i > 1) {
                if (onProgress != null) {
                    onProgress.invoke(0, "重试中(" + i + "/3)");
                }
                Log.w(TAG, "下载重试 " + i + "/3: " + fileName);
                if (file.exists()) {
                    file.delete();
                }
            }
            String str = fileUrl;
            File file2 = safeFileIn;
            Function2<? super Integer, ? super String, Unit> function2 = onProgress;
            if (downloadSchemeFile$tryOnce(function2, fileName, str, file, file2, schemeDir)) {
                return true;
            }
            i++;
            onProgress = function2;
            safeFileIn = file2;
            fileUrl = str;
        }
        Function2<? super Integer, ? super String, Unit> function22 = onProgress;
        if (function22 != null) {
            function22.invoke(0, "下载失败，请重试");
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final boolean downloadSchemeFile$tryOnce(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, kotlin.Unit> r21, java.lang.String r22, java.lang.String r23, java.io.File r24, java.io.File r25, java.io.File r26) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        return false;
    }

    public static /* synthetic */ boolean needsDownload$default(FileUtils fileUtils, Context context, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return fileUtils.needsDownload(context, str, str2, str3);
    }

    public final boolean needsDownload(Context context, String schemeId, String fileName, String subLabel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemeId, "schemeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        File file = new File(getSchemeDir(context, schemeId, subLabel), fileName);
        return !file.exists() || file.length() == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean downloadAndExtractZip$default(FileUtils fileUtils, Context context, String str, String str2, String str3, String str4, Function2 function2, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            function2 = null;
        }
        return fileUtils.downloadAndExtractZip(context, str, str2, str3, str4, function2);
    }

    public final boolean downloadAndExtractZip(Context context, String schemeId, String fileName, String fileUrl, String subLabel, Function2<? super Integer, ? super String, Unit> onProgress) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemeId, "schemeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        File schemeDir = getSchemeDir(context, schemeId, subLabel);
        schemeDir.mkdirs();
        File safeFileIn = safeFileIn(schemeDir, fileName);
        if (safeFileIn == null) {
            Log.e(TAG, "非法文件名，拒绝下载: " + fileName);
            if (onProgress != null) {
                onProgress.invoke(0, "文件名非法");
            }
            return false;
        }
        File file = new File(schemeDir, "_tmp_download.zip");
        File file2 = new File(schemeDir, "_tmp_extract");
        int i = 1;
        while (i < 4) {
            if (i > 1) {
                if (onProgress != null) {
                    onProgress.invoke(0, "重试中(" + i + "/3)");
                }
                Log.w(TAG, "ZIP下载重试 " + i + "/3: " + fileName);
                if (file.exists()) {
                    file.delete();
                }
                FilesKt.deleteRecursively(file2);
            }
            Function2<? super Integer, ? super String, Unit> function2 = onProgress;
            File file3 = safeFileIn;
            if (downloadAndExtractZip$tryZipOnce(function2, fileName, fileUrl, file, file2, schemeDir, file3)) {
                return true;
            }
            i++;
            onProgress = function2;
            safeFileIn = file3;
        }
        Function2<? super Integer, ? super String, Unit> function22 = onProgress;
        if (function22 != null) {
            function22.invoke(0, "下载失败，请重试");
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03ea A[Catch: Exception -> 0x0025, TryCatch #15 {Exception -> 0x0025, blocks: (B:229:0x001a, B:3:0x0028, B:5:0x0048, B:6:0x004b, B:8:0x0081, B:14:0x00a9, B:41:0x0138, B:51:0x0181, B:52:0x01a7, B:81:0x0307, B:84:0x030f, B:86:0x0313, B:88:0x0332, B:90:0x0338, B:91:0x033b, B:93:0x0344, B:95:0x0351, B:97:0x0359, B:99:0x035d, B:101:0x0372, B:103:0x0378, B:105:0x0382, B:109:0x0386, B:111:0x038c, B:107:0x0392, B:116:0x0397, B:118:0x03c5, B:121:0x03ea, B:123:0x03f2, B:124:0x03f5, B:126:0x03fb, B:127:0x040c, B:129:0x0412, B:131:0x0416, B:133:0x041e, B:135:0x042d, B:137:0x0433, B:139:0x0438, B:145:0x043b, B:147:0x046c, B:163:0x0280, B:166:0x02ad, B:168:0x02b5, B:170:0x02e9, B:196:0x0479, B:213:0x04b3, B:214:0x04b6, B:16:0x00b5, B:40:0x0133, B:205:0x04ab, B:206:0x04ae, B:18:0x00be, B:19:0x00cd, B:21:0x00d8, B:23:0x00e4, B:31:0x00f0, B:38:0x0130, B:202:0x04a9, B:210:0x04b1), top: B:228:0x001a, inners: #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0267 A[Catch: Exception -> 0x027d, TryCatch #11 {Exception -> 0x027d, blocks: (B:80:0x0255, B:174:0x0267, B:175:0x027c), top: B:73:0x01ff }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x030f A[Catch: Exception -> 0x0025, TRY_ENTER, TryCatch #15 {Exception -> 0x0025, blocks: (B:229:0x001a, B:3:0x0028, B:5:0x0048, B:6:0x004b, B:8:0x0081, B:14:0x00a9, B:41:0x0138, B:51:0x0181, B:52:0x01a7, B:81:0x0307, B:84:0x030f, B:86:0x0313, B:88:0x0332, B:90:0x0338, B:91:0x033b, B:93:0x0344, B:95:0x0351, B:97:0x0359, B:99:0x035d, B:101:0x0372, B:103:0x0378, B:105:0x0382, B:109:0x0386, B:111:0x038c, B:107:0x0392, B:116:0x0397, B:118:0x03c5, B:121:0x03ea, B:123:0x03f2, B:124:0x03f5, B:126:0x03fb, B:127:0x040c, B:129:0x0412, B:131:0x0416, B:133:0x041e, B:135:0x042d, B:137:0x0433, B:139:0x0438, B:145:0x043b, B:147:0x046c, B:163:0x0280, B:166:0x02ad, B:168:0x02b5, B:170:0x02e9, B:196:0x0479, B:213:0x04b3, B:214:0x04b6, B:16:0x00b5, B:40:0x0133, B:205:0x04ab, B:206:0x04ae, B:18:0x00be, B:19:0x00cd, B:21:0x00d8, B:23:0x00e4, B:31:0x00f0, B:38:0x0130, B:202:0x04a9, B:210:0x04b1), top: B:228:0x001a, inners: #8, #10 }] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [long] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7, types: [long] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v8, types: [kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.File] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final boolean downloadAndExtractZip$tryZipOnce(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, kotlin.Unit> r25, java.lang.String r26, java.lang.String r27, java.io.File r28, java.io.File r29, java.io.File r30, java.io.File r31) {
        /*
            Method dump skipped, instructions count: 1252
            To view this dump add '--comments-level debug' option
        */
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f6 A[Catch: all -> 0x020e, TryCatch #8 {all -> 0x020e, blocks: (B:14:0x005e, B:17:0x006e, B:19:0x0074, B:22:0x00a2, B:25:0x00a6, B:26:0x00b1, B:28:0x00c2, B:31:0x00cc, B:34:0x00f6, B:36:0x00fc, B:37:0x00ff, B:58:0x0169, B:60:0x0172, B:61:0x0179, B:62:0x01d8, B:75:0x01a9, B:76:0x01ac, B:77:0x01ad, B:85:0x01eb, B:39:0x0106, B:40:0x010d, B:42:0x0113, B:44:0x011d, B:46:0x0128, B:48:0x0130, B:56:0x0164, B:71:0x01a7), top: B:13:0x005e, outer: #4, inners: #3, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void downloadAndExtractZip$tryZipOnce$extractPass(kotlin.jvm.internal.Ref.IntRef r23, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, kotlin.Unit> r24, java.io.File r25, kotlin.jvm.internal.Ref.BooleanRef r26, java.io.File r27, java.nio.charset.Charset r28) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        
    }

    private static final void downloadAndExtractZip$tryZipOnce$moveIn(File file, HashSet<String> hashSet, File file2) {
        File file3;
        if (file2.isDirectory()) {
            File[] listFiles = file2.listFiles();
            if (listFiles != null) {
                for (File file4 : listFiles) {
                    Intrinsics.checkNotNull(file4);
                    downloadAndExtractZip$tryZipOnce$moveIn(file, hashSet, file4);
                }
                return;
            }
            return;
        }
        File file5 = new File(file, file2.getName());
        if (file5.exists()) {
            Log.w(TAG, "ZIP摊平重名，后者覆盖前者: " + file2.getName());
        }
        if (file2.renameTo(file5)) {
            file3 = file2;
        } else {
            file3 = file2;
            FilesKt.copyTo$default(file3, file5, true, 0, 4, null);
        }
        hashSet.add(file3.getName());
    }
}
