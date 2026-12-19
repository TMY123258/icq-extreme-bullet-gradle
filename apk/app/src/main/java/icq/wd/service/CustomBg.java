package com.icq.wd.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.media3.common.MimeTypes;
import cd.s4;
import com.icq.wd.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CustomBg.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0005J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J \u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ \u0010 \u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u000e\u0010!\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J*\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002J\u0018\u0010%\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J \u0010&\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u0005H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0018H\u0002J\u0018\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020/J\u0010\u00100\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\u0018J\u0010\u00101\u001a\u0004\u0018\u00010,2\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u00062"}, d2 = {"Lcom/icq/wd/service/CustomBg;", "", "<init>", "()V", "KEY_TYPE", "", "KEY_FILE", "DIR", "MAX_VIDEO_BYTES", "", "typeState", "Landroidx/compose/runtime/MutableState;", "getTypeState", "()Landroidx/compose/runtime/MutableState;", "fileState", "getFileState", "attach", "", "context", "Landroid/content/Context;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "dir", "Ljava/io/File;", "fileOf", HintConstants.AUTOFILL_HINT_NAME, "publish", "applyImage", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyVideo", "clear", "save", "kind", "ext", "querySize", "extOf", "fallback", "looksLikeVideo", "", s4.d, "decodeSampled", "Landroid/graphics/Bitmap;", "file", "maxAreaPixels", "", "videoFirstFrame", "defaultFrame", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomBg {
    public static final int $stable = 0;
    private static final String DIR = "custom_bg";
    public static final String KEY_FILE = "custom_bg_file";
    public static final String KEY_TYPE = "custom_bg_type";
    private static final long MAX_VIDEO_BYTES = 419430400;
    public static final CustomBg INSTANCE = new CustomBg();
    private static final MutableState<String> typeState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    private static final MutableState<String> fileState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    private CustomBg() {
    }

    public final MutableState<String> getTypeState() {
        return typeState;
    }

    public final MutableState<String> getFileState() {
        return fileState;
    }

    public final void attach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = prefs(context);
        MutableState<String> mutableState = typeState;
        String string = prefs.getString(KEY_TYPE, "");
        if (string == null) {
            string = "";
        }
        mutableState.setValue(string);
        MutableState<String> mutableState2 = fileState;
        String string2 = prefs.getString(KEY_FILE, "");
        mutableState2.setValue(string2 != null ? string2 : "");
    }

    public final SharedPreferences prefs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences("quanjianq_autopak", 0);
    }

    public final File dir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getFilesDir(), DIR);
    }

    public final File fileOf(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        return new File(dir(context), name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publish(Context context) {
        SharedPreferences prefs = prefs(context);
        MutableState<String> mutableState = typeState;
        String string = prefs.getString(KEY_TYPE, "");
        if (string == null) {
            string = "";
        }
        mutableState.setValue(string);
        MutableState<String> mutableState2 = fileState;
        String string2 = prefs.getString(KEY_FILE, "");
        mutableState2.setValue(string2 != null ? string2 : "");
    }

    public final Object applyImage(Context context, Uri uri, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new CustomBg$applyImage$2(context, uri, null), continuation);
    }

    public final Object applyVideo(Context context, Uri uri, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new CustomBg$applyVideo$2(context, uri, null), continuation);
    }

    public final void clear(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            File[] listFiles = dir(context).listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    file.delete();
                }
            }
        } catch (Exception unused) {
        }
        prefs(context).edit().remove(KEY_TYPE).remove(KEY_FILE).apply();
        publish(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String save(Context context, Uri uri, String kind, String ext) {
        int i;
        boolean z;
        String str = "bg_" + System.currentTimeMillis() + "." + ext;
        File file = new File(dir(context), str);
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                return "无法读取所选文件";
            }
            FileOutputStream fileOutputStream = openInputStream;
            try {
                InputStream inputStream = fileOutputStream;
                fileOutputStream = new FileOutputStream(file);
                try {
                    FileOutputStream fileOutputStream2 = fileOutputStream;
                    byte[] bArr = new byte[65536];
                    long j = 0;
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read <= 0) {
                            z = false;
                            break;
                        }
                        j += read;
                        if (j > MAX_VIDEO_BYTES) {
                            z = true;
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, read);
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    if (z) {
                        file.delete();
                        return "视频太大（超过 400MB），请换一个更小的";
                    }
                    if (file.length() <= 0) {
                        file.delete();
                        return "文件内容为空";
                    }
                    if (Intrinsics.areEqual(kind, MimeTypes.BASE_TYPE_VIDEO) && !looksLikeVideo(file)) {
                        file.delete();
                        return "这不是有效的视频文件";
                    }
                    File[] listFiles = dir(context).listFiles();
                    if (listFiles != null) {
                        for (File file2 : listFiles) {
                            if (!Intrinsics.areEqual(file2.getName(), str)) {
                                file2.delete();
                            }
                        }
                    }
                    prefs(context).edit().putString(KEY_TYPE, kind).putString(KEY_FILE, str).apply();
                    return null;
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            String message = e.getMessage();
            if (message == null) {
                message = "未知错误";
            }
            return "设置失败：" + message;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long querySize(Context context, Uri uri) {
        try {
            Cursor query = context.getContentResolver().query(uri, null, null, null, null);
            if (query != null) {
                Cursor cursor = query;
                try {
                    Cursor cursor2 = cursor;
                    int columnIndex = cursor2.getColumnIndex("_size");
                    long j = (columnIndex < 0 || !cursor2.moveToFirst() || cursor2.isNull(columnIndex)) ? -1L : cursor2.getLong(columnIndex);
                    CloseableKt.closeFinally(cursor, null);
                    return j;
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extOf(Context context, Uri uri, String fallback) {
        try {
            String type = context.getContentResolver().getType(uri);
            String extensionFromMimeType = type != null ? MimeTypeMap.getSingleton().getExtensionFromMimeType(type) : null;
            if (extensionFromMimeType == null) {
                extensionFromMimeType = fallback;
            }
            String lowerCase = extensionFromMimeType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        } catch (Exception unused) {
            return fallback;
        }
    }

    private final boolean looksLikeVideo(File f) {
        try {
            byte[] bArr = new byte[16];
            FileInputStream fileInputStream = new FileInputStream(f);
            try {
                int read = fileInputStream.read(bArr);
                CloseableKt.closeFinally(fileInputStream, null);
                if (read < 12) {
                    return false;
                }
                return Intrinsics.areEqual(looksLikeVideo$a(bArr, 4, 4), "ftyp") || (bArr[0] == 26 && bArr[1] == 69 && bArr[2] == -33 && bArr[3] == -93) || ((Intrinsics.areEqual(looksLikeVideo$a(bArr, 0, 4), "RIFF") && Intrinsics.areEqual(looksLikeVideo$a(bArr, 8, 4), "AVI ")) || Intrinsics.areEqual(looksLikeVideo$a(bArr, 0, 4), "OggS") || Intrinsics.areEqual(looksLikeVideo$a(bArr, 0, 3), "FLV"));
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
    }

    private static final String looksLikeVideo$a(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, Charsets.US_ASCII);
    }

    public final Bitmap decodeSampled(File file, int maxAreaPixels) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            if (!file.exists()) {
                return null;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i = 1;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            if (options.outWidth > 0 && options.outHeight > 0) {
                while ((options.outWidth / i) * (options.outHeight / i) > maxAreaPixels) {
                    i *= 2;
                }
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i;
                return BitmapFactory.decodeFile(file.getAbsolutePath(), options2);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
    
        if (r0 == null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap videoFirstFrame(java.io.File file) {
        return null;
    }

    public final Bitmap defaultFrame(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = 2;
            return BitmapFactory.decodeResource(context.getResources(), R.drawable.default_wallpaper, options);
        } catch (Exception unused) {
            return null;
        }
    }
}
