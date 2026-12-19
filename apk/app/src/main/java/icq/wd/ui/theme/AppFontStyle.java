package com.icq.wd.ui.theme;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AppFont.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/icq/wd/ui/theme/AppFontStyle;", "", TtmlNode.ATTR_ID, "", "label", "desc", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "getDesc", "SYSTEM", "PIXEL", "ROUND", "HAND", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AppFontStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppFontStyle[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String desc;
    private final String id;
    private final String label;
    public static final AppFontStyle SYSTEM = new AppFontStyle("SYSTEM", 0, "system", "默认", "系统默认字体");
    public static final AppFontStyle PIXEL = new AppFontStyle("PIXEL", 1, "pixel", "像素体", "方舟像素");
    public static final AppFontStyle ROUND = new AppFontStyle("ROUND", 2, "round", "圆体", "站酷快乐");
    public static final AppFontStyle HAND = new AppFontStyle("HAND", 3, "hand", "手写体", "马善政毛笔");

    private static final /* synthetic */ AppFontStyle[] $values() {
        return new AppFontStyle[]{SYSTEM, PIXEL, ROUND, HAND};
    }

    public static EnumEntries<AppFontStyle> getEntries() {
        return $ENTRIES;
    }

    public static AppFontStyle valueOf(String str) {
        return (AppFontStyle) Enum.valueOf(AppFontStyle.class, str);
    }

    public static AppFontStyle[] values() {
        return (AppFontStyle[]) $VALUES.clone();
    }

    private AppFontStyle(String str, int i, String str2, String str3, String str4) {
        this.id = str2;
        this.label = str3;
        this.desc = str4;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    static {
        AppFontStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: AppFont.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/icq/wd/ui/theme/AppFontStyle$Companion;", "", "<init>", "()V", "fromId", "Lcom/icq/wd/ui/theme/AppFontStyle;", TtmlNode.ATTR_ID, "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AppFontStyle fromId(String id) {
            Object obj;
            Iterator<E> it = AppFontStyle.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((AppFontStyle) obj).getId(), id)) {
                    break;
                }
            }
            AppFontStyle appFontStyle = (AppFontStyle) obj;
            return appFontStyle == null ? AppFontStyle.SYSTEM : appFontStyle;
        }
    }
}
