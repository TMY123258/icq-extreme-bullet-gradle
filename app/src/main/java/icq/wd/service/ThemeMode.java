package com.icq.wd.service;

import android.content.Context;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AuthMode.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/icq/wd/service/ThemeMode;", "", "key", "", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getDisplayName", "SYSTEM", "LIGHT", "DARK", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ThemeMode {
    private final int $ordinal;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ThemeMode[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String KEY_THEME_MODE = "theme_mode";
    private static final String PREFS_NAME = "quanjianq_autopak";
    private final String displayName;
    private final String key;
    public static final ThemeMode SYSTEM = new ThemeMode("SYSTEM", 0, "system", "跟随系统");
    public static final ThemeMode LIGHT = new ThemeMode("LIGHT", 1, "light", "浅色模式");
    public static final ThemeMode DARK = new ThemeMode("DARK", 2, "dark", "暗色模式");

    private static final /* synthetic */ ThemeMode[] $values() {
        return new ThemeMode[]{SYSTEM, LIGHT, DARK};
    }

    public static EnumEntries<ThemeMode> getEntries() {
        return $ENTRIES;
    }

    public static ThemeMode valueOf(String str) {
        return null;
    }

    public static ThemeMode[] values() {
        return (ThemeMode[]) $VALUES.clone();
    }

    private ThemeMode(String str, int i, String str2, String str3) {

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
        ThemeMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: AuthMode.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/icq/wd/service/ThemeMode$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_THEME_MODE", "getSaved", "Lcom/icq/wd/service/ThemeMode;", "context", "Landroid/content/Context;", "save", "", "mode", "toNightMode", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* compiled from: AuthMode.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ThemeMode.values().length];
                try {
                    iArr[ThemeMode.SYSTEM.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ThemeMode.LIGHT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ThemeMode.DARK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ThemeMode getSaved(Context context) {
            Object obj;
            Intrinsics.checkNotNullParameter(context, "context");
            Iterator it = ThemeMode.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((ThemeMode) obj).getKey(), context.getSharedPreferences(ThemeMode.PREFS_NAME, 0).getString(ThemeMode.KEY_THEME_MODE, ThemeMode.DARK.getKey()))) {
                    break;
                }
            }
            ThemeMode themeMode = (ThemeMode) obj;
            return themeMode == null ? ThemeMode.DARK : themeMode;
        }

        public final void save(Context context, ThemeMode mode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mode, "mode");
            context.getSharedPreferences(ThemeMode.PREFS_NAME, 0).edit().putString(ThemeMode.KEY_THEME_MODE, mode.getKey()).apply();
        }

        public final int toNightMode(ThemeMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 16;
            }
            if (i == 3) {
                return 32;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public final int ordinal() {
        return this.$ordinal;
    }

}
