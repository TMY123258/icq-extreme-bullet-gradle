package com.icq.wd.service;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NativeInjector.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0019\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0082 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/icq/wd/service/NativeInjector;", "", "<init>", "()V", "TAG", "", "loaded", "", "init", "", "isAvailable", "copyFile", "srcPath", "dstPath", "nativeCopyFile", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NativeInjector {
    private static final String TAG = "NativeInjector";
    private static boolean loaded;
    public static final NativeInjector INSTANCE = new NativeInjector();
    public static final int $stable = 8;

    private final native boolean nativeCopyFile(String srcPath, String dstPath);

    private NativeInjector() {
    }

    public final void init() {
        if (loaded) {
            return;
        }
        try {
            System.loadLibrary("nativeinjector");
            loaded = true;
            Log.i(TAG, "native 库加载成功");
        } catch (UnsatisfiedLinkError e) {
            Log.w(TAG, "native 库加载失败: " + e.getMessage());
            loaded = false;
        }
    }

    public final boolean isAvailable() {
        return loaded;
    }

    public final boolean copyFile(String srcPath, String dstPath) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(dstPath, "dstPath");
        if (!loaded) {
            Log.w(TAG, "native 库未加载，无法复制");
            return false;
        }
        return nativeCopyFile(srcPath, dstPath);
    }
}
