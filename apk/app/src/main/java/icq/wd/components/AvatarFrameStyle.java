package com.icq.wd.components;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AvatarFrame.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/icq/wd/components/AvatarFrameStyle;", "", TtmlNode.ATTR_ID, "", "label", "desc", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "getDesc", "NONE", "VIP", "CHECKIN30", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AvatarFrameStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AvatarFrameStyle[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String desc;
    private final String id;
    private final String label;
    public static final AvatarFrameStyle NONE = new AvatarFrameStyle("NONE", 0, "none", "无边框", "保持原样");
    public static final AvatarFrameStyle VIP = new AvatarFrameStyle("VIP", 1, "vip", "VIP 金框", "流光金环 · 皇冠徽记");
    public static final AvatarFrameStyle CHECKIN30 = new AvatarFrameStyle("CHECKIN30", 2, "checkin30", "签到30天框", "翡翠星环 · 30徽记");

    private static final /* synthetic */ AvatarFrameStyle[] $values() {
        return new AvatarFrameStyle[]{NONE, VIP, CHECKIN30};
    }

    public static EnumEntries<AvatarFrameStyle> getEntries() {
        return $ENTRIES;
    }

    public static AvatarFrameStyle valueOf(String str) {
        return (AvatarFrameStyle) Enum.valueOf(AvatarFrameStyle.class, str);
    }

    public static AvatarFrameStyle[] values() {
        return (AvatarFrameStyle[]) $VALUES.clone();
    }

    private AvatarFrameStyle(String str, int i, String str2, String str3, String str4) {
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
        AvatarFrameStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: AvatarFrame.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/icq/wd/components/AvatarFrameStyle$Companion;", "", "<init>", "()V", "fromId", "Lcom/icq/wd/components/AvatarFrameStyle;", TtmlNode.ATTR_ID, "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AvatarFrameStyle fromId(String id) {
            Object obj;
            Iterator<E> it = AvatarFrameStyle.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((AvatarFrameStyle) obj).getId(), id)) {
                    break;
                }
            }
            AvatarFrameStyle avatarFrameStyle = (AvatarFrameStyle) obj;
            return avatarFrameStyle == null ? AvatarFrameStyle.NONE : avatarFrameStyle;
        }
    }
}
