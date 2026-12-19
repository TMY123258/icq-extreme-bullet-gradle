package com.icq.wd.ui.screens;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InvasionStyles.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, d2 = {"Lcom/icq/wd/ui/screens/InvasionStyle;", "", TtmlNode.ATTR_ID, "", "label", "desc", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "getDesc", "CLASSIC", "LIGHTNING", "LASER", "PIXEL", "FLAME", "THUNDER", "ANIME", "MEME", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InvasionStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InvasionStyle[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String desc;
    private final String id;
    private final String label;
    public static final InvasionStyle CLASSIC = new InvasionStyle("CLASSIC", 0, "classic", "经典", "原版徽记入场");
    public static final InvasionStyle LIGHTNING = new InvasionStyle("LIGHTNING", 1, "lightning", "闪电风暴", "六雷连劈 · 电汇聚爆");
    public static final InvasionStyle LASER = new InvasionStyle("LASER", 2, "laser", "激光扫描", "扫描锁定 · 光束放电");
    public static final InvasionStyle PIXEL = new InvasionStyle("PIXEL", 3, "pixel", "像素破碎", "故障像素墙 · 径向爆裂");
    public static final InvasionStyle FLAME = new InvasionStyle("FLAME", 4, "flame", "烈焰升腾", "火墙升腾 · 后燃喷发");
    public static final InvasionStyle THUNDER = new InvasionStyle("THUNDER", 5, "thunder", "雷电", "九霄雷柱 · 雷池电环");
    public static final InvasionStyle ANIME = new InvasionStyle("ANIME", 6, "anime", "二次元", "集中线汇聚 · 星光爆弹");
    public static final InvasionStyle MEME = new InvasionStyle("MEME", 7, "meme", "梗图", "表情包轰炸 · 梗词环绕");

    private static final /* synthetic */ InvasionStyle[] $values() {
        return new InvasionStyle[]{CLASSIC, LIGHTNING, LASER, PIXEL, FLAME, THUNDER, ANIME, MEME};
    }

    public static EnumEntries<InvasionStyle> getEntries() {
        return $ENTRIES;
    }

    public static InvasionStyle valueOf(String str) {
        return (InvasionStyle) Enum.valueOf(InvasionStyle.class, str);
    }

    public static InvasionStyle[] values() {
        return (InvasionStyle[]) $VALUES.clone();
    }

    private InvasionStyle(String str, int i, String str2, String str3, String str4) {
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
        InvasionStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: InvasionStyles.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/icq/wd/ui/screens/InvasionStyle$Companion;", "", "<init>", "()V", "fromId", "Lcom/icq/wd/ui/screens/InvasionStyle;", TtmlNode.ATTR_ID, "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InvasionStyle fromId(String id) {
            Object obj;
            Iterator<E> it = InvasionStyle.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((InvasionStyle) obj).getId(), id)) {
                    break;
                }
            }
            InvasionStyle invasionStyle = (InvasionStyle) obj;
            return invasionStyle == null ? InvasionStyle.CLASSIC : invasionStyle;
        }
    }
}
