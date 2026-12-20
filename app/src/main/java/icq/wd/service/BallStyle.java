package com.icq.wd.service;

import androidx.core.text.util.LocalePreferences;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cd.m1;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BallStyleRenderer.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b \b\u0086\u0081\u0002\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\"B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006#"}, d2 = {"Lcom/icq/wd/service/BallStyle;", "", TtmlNode.ATTR_ID, "", "label", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "GOLD_GLASS", "GOLD_METAL", "NEON_PURPLE", "CYBER", "FROST", "PIXEL", "HEXAGON", "DIAMOND", "TRIANGLE", "PAW", "PLANET", "FLAME", "HEART", "STAR", "BOLT", "DONUT", "SUN", "MOON", "TARGET", "CARBON", "HOLO", "MAGMA", "AURORA", "DRAGON", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BallStyle {
    private final int $ordinal;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BallStyle[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String id;
    private final String label;
    public static final BallStyle GOLD_GLASS = new BallStyle("GOLD_GLASS", 0, "gold_glass", "黑金玻璃");
    public static final BallStyle GOLD_METAL = new BallStyle("GOLD_METAL", 1, "gold_metal", "黄金金属");
    public static final BallStyle NEON_PURPLE = new BallStyle("NEON_PURPLE", 2, "neon_purple", "霓虹紫光");
    public static final BallStyle CYBER = new BallStyle("CYBER", 3, "cyber", "赛博青光");
    public static final BallStyle FROST = new BallStyle("FROST", 4, "frost", "白雾玻璃");
    public static final BallStyle PIXEL = new BallStyle("PIXEL", 5, "pixel", "像素方块");
    public static final BallStyle HEXAGON = new BallStyle("HEXAGON", 6, "hexagon", "金色六边");
    public static final BallStyle DIAMOND = new BallStyle("DIAMOND", 7, "diamond", "菱形宝石");
    public static final BallStyle TRIANGLE = new BallStyle("TRIANGLE", 8, "triangle", "三角锋芒");
    public static final BallStyle PAW = new BallStyle("PAW", 9, "paw", "猫爪肉垫");
    public static final BallStyle PLANET = new BallStyle("PLANET", 10, "planet", "环绕星球");
    public static final BallStyle FLAME = new BallStyle("FLAME", 11, "flame", "烈焰火环");
    public static final BallStyle HEART = new BallStyle("HEART", 12, "heart", "心动爱心");
    public static final BallStyle STAR = new BallStyle("STAR", 13, "star", "五角金星");
    public static final BallStyle BOLT = new BallStyle("BOLT", 14, "bolt", "疾速闪电");
    public static final BallStyle DONUT = new BallStyle("DONUT", 15, "donut", "甜蜜甜甜圈");
    public static final BallStyle SUN = new BallStyle("SUN", 16, LocalePreferences.FirstDayOfWeek.SUNDAY, "暖阳光芒");
    public static final BallStyle MOON = new BallStyle("MOON", 17, "moon", "弯弯月牙");
    public static final BallStyle TARGET = new BallStyle("TARGET", 18, m1.k, "狙击靶心");
    public static final BallStyle CARBON = new BallStyle("CARBON", 19, "carbon", "碳纤维");
    public static final BallStyle HOLO = new BallStyle("HOLO", 20, "holo", "虹彩全息");
    public static final BallStyle MAGMA = new BallStyle("MAGMA", 21, "magma", "岩浆熔火");
    public static final BallStyle AURORA = new BallStyle("AURORA", 22, "aurora", "极光幻彩");
    public static final BallStyle DRAGON = new BallStyle("DRAGON", 23, "dragon", "龙纹鎏金");

    private static final /* synthetic */ BallStyle[] $values() {
        return new BallStyle[]{GOLD_GLASS, GOLD_METAL, NEON_PURPLE, CYBER, FROST, PIXEL, HEXAGON, DIAMOND, TRIANGLE, PAW, PLANET, FLAME, HEART, STAR, BOLT, DONUT, SUN, MOON, TARGET, CARBON, HOLO, MAGMA, AURORA, DRAGON};
    }

    public static EnumEntries<BallStyle> getEntries() {
        return $ENTRIES;
    }

    public static BallStyle valueOf(String str) {
        return null;
    }

    public static BallStyle[] values() {
        return (BallStyle[]) $VALUES.clone();
    }

    private BallStyle(String str, int i, String str2, String str3) {

        this.$ordinal = i;
        this.id = str2;
        this.label = str3;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    static {
        BallStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: BallStyleRenderer.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/icq/wd/service/BallStyle$Companion;", "", "<init>", "()V", "fromId", "Lcom/icq/wd/service/BallStyle;", TtmlNode.ATTR_ID, "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BallStyle fromId(String id) {
            Object obj;
            Iterator it = BallStyle.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((BallStyle) obj).getId(), id)) {
                    break;
                }
            }
            BallStyle ballStyle = (BallStyle) obj;
            return ballStyle == null ? BallStyle.GOLD_GLASS : ballStyle;
        }
    }

    public final int ordinal() {
        return this.$ordinal;
    }

}
