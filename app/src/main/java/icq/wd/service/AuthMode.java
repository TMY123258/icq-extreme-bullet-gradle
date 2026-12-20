package com.icq.wd.service;

import android.content.Context;
import android.net.Uri;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AuthMode.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/icq/wd/service/AuthMode;", "", "key", "", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getDisplayName", "SHIZUKU", "DATA", "SAF", "ROOT", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AuthMode {
    private final int $ordinal;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AuthMode[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String KEY_AUTH_MODE = "auth_mode";
    private static final String KEY_SAF_PATH = "saf_path";
    private static final String KEY_SAF_URI = "saf_uri";
    private static final String KEY_THEME_MODE = "theme_mode";
    private static final String PREFS_NAME = "quanjianq_autopak";
    private final String displayName;
    private final String key;
    public static final AuthMode SHIZUKU = new AuthMode("SHIZUKU", 0, "shizuku", "Shizuku");
    public static final AuthMode DATA = new AuthMode("DATA", 1, "data", "Data权限");
    public static final AuthMode SAF = new AuthMode("SAF", 2, "saf", "SAF授权");
    public static final AuthMode ROOT = new AuthMode("ROOT", 3, "root", "Root权限");

    private static final /* synthetic */ AuthMode[] $values() {
        return new AuthMode[]{SHIZUKU, DATA, SAF, ROOT};
    }

    public static EnumEntries<AuthMode> getEntries() {
        return $ENTRIES;
    }

    public static AuthMode valueOf(String str) {
        return null;
    }

    public static AuthMode[] values() {
        return (AuthMode[]) $VALUES.clone();
    }

    private AuthMode(String str, int i, String str2, String str3) {

        this.$ordinal = i;
        this.key = str2;
        this.displayName = str3;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getKey() {
        return this.key;
    }

    static {
        AuthMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: AuthMode.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bJ\u001e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/icq/wd/service/AuthMode$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_AUTH_MODE", "KEY_SAF_URI", "KEY_SAF_PATH", "KEY_THEME_MODE", "getSaved", "Lcom/icq/wd/service/AuthMode;", "context", "Landroid/content/Context;", "save", "", "mode", "saveSafUri", "uri", "Landroid/net/Uri;", "displayPath", "getSafUri", "getSafPath", "clearSafUri", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AuthMode getSaved(Context context) {
            Object obj;
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getSharedPreferences(AuthMode.PREFS_NAME, 0).getString(AuthMode.KEY_AUTH_MODE, AuthMode.SHIZUKU.getKey());
            if (string == null) {
                string = AuthMode.SHIZUKU.getKey();
            }
            Iterator it = AuthMode.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((AuthMode) obj).getKey(), string)) {
                    break;
                }
            }
            AuthMode authMode = (AuthMode) obj;
            return authMode == null ? AuthMode.SHIZUKU : authMode;
        }

        public final void save(Context context, AuthMode mode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mode, "mode");
            context.getSharedPreferences(AuthMode.PREFS_NAME, 0).edit().putString(AuthMode.KEY_AUTH_MODE, mode.getKey()).apply();
        }

        public final void saveSafUri(Context context, Uri uri, String displayPath) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(displayPath, "displayPath");
            context.getSharedPreferences(AuthMode.PREFS_NAME, 0).edit().putString(AuthMode.KEY_SAF_URI, uri.toString()).putString(AuthMode.KEY_SAF_PATH, displayPath).apply();
        }

        public final Uri getSafUri(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getSharedPreferences(AuthMode.PREFS_NAME, 0).getString(AuthMode.KEY_SAF_URI, null);
            if (string == null) {
                return null;
            }
            try {
                return Uri.parse(string);
            } catch (Exception unused) {
                return null;
            }
        }

        public final String getSafPath(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getSharedPreferences(AuthMode.PREFS_NAME, 0).getString(AuthMode.KEY_SAF_PATH, "未选择目录");
            return string == null ? "未选择目录" : string;
        }

        public final void clearSafUri(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.getSharedPreferences(AuthMode.PREFS_NAME, 0).edit().remove(AuthMode.KEY_SAF_URI).remove(AuthMode.KEY_SAF_PATH).apply();
        }
    }

    public final int ordinal() {
        return this.$ordinal;
    }

}
