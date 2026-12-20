package com.icq.wd.service;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: IslandStyle.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b/\b\u0086\u0081\u0002\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001<B\u0083\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;¨\u0006="}, d2 = {"Lcom/icq/wd/service/IslandStyle;", "", TtmlNode.ATTR_ID, "", "label", "desc", "accent", "", "titleColor", "labelColor", "valueColor", "dotColor", "dividerColor", "pillHeightDp", "", "insetLeftDp", "insetRightDp", "outPadDp", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIIIFFFF)V", "getId", "()Ljava/lang/String;", "getLabel", "getDesc", "getAccent", "()I", "getTitleColor", "getLabelColor", "getValueColor", "getDotColor", "getDividerColor", "getPillHeightDp", "()F", "getInsetLeftDp", "getInsetRightDp", "getOutPadDp", "CLASSIC", "NEON", "FLAME", "AURORA", "MATRIX", "FROST", "CYBER", "RAINBOW", "GOLD", "GALAXY", "EMBER", "OCEAN", "EQUALIZER", "WAVE", "RADAR", "HALO", "SPLIT", "HEX", "LCD", "MINIMAL", "DASH", "PRISM", "ORBIT", "PULSE", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class IslandStyle {
    private final int $ordinal;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IslandStyle[] $VALUES;
    public static final IslandStyle AURORA;
    public static final IslandStyle CLASSIC;
    public static final IslandStyle CYBER;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final IslandStyle DASH;
    public static final IslandStyle EMBER;
    public static final IslandStyle EQUALIZER;
    public static final IslandStyle FLAME;
    public static final IslandStyle FROST;
    public static final IslandStyle GALAXY;
    public static final IslandStyle GOLD;
    public static final IslandStyle HALO;
    public static final IslandStyle HEX;
    public static final IslandStyle LCD;
    public static final IslandStyle MATRIX;
    public static final IslandStyle MINIMAL;
    public static final IslandStyle NEON;
    public static final IslandStyle OCEAN;
    public static final IslandStyle ORBIT;
    public static final IslandStyle PRISM;
    public static final IslandStyle PULSE;
    public static final IslandStyle RADAR;
    public static final IslandStyle RAINBOW;
    public static final IslandStyle SPLIT;
    public static final IslandStyle WAVE;
    private final int accent;
    private final String desc;
    private final int dividerColor;
    private final int dotColor;
    private final String id;
    private final float insetLeftDp;
    private final float insetRightDp;
    private final String label;
    private final int labelColor;
    private final float outPadDp;
    private final float pillHeightDp;
    private final int titleColor;
    private final int valueColor;

    private static final /* synthetic */ IslandStyle[] $values() {
        return new IslandStyle[]{CLASSIC, NEON, FLAME, AURORA, MATRIX, FROST, CYBER, RAINBOW, GOLD, GALAXY, EMBER, OCEAN, EQUALIZER, WAVE, RADAR, HALO, SPLIT, HEX, LCD, MINIMAL, DASH, PRISM, ORBIT, PULSE};
    }

    public static EnumEntries<IslandStyle> getEntries() {
        return $ENTRIES;
    }

    public static IslandStyle valueOf(String str) {
        return null;
    }

    public static IslandStyle[] values() {
        return (IslandStyle[]) $VALUES.clone();
    }

    private IslandStyle(String str, int i, String str2, String str3, String str4, int i2, int i3, int i4, int i5, int i6, int i7, float f, float f2, float f3, float f4) {

        this.$ordinal = i;
        this.id = str2;
        this.label = str3;
        this.desc = str4;
        this.accent = i2;
        this.titleColor = i3;
        this.labelColor = i4;
        this.valueColor = i5;
        this.dotColor = i6;
        this.dividerColor = i7;
        this.pillHeightDp = f;
        this.insetLeftDp = f2;
        this.insetRightDp = f3;
        this.outPadDp = f4;
    }

    /* synthetic */ IslandStyle(String str, int i, String str2, String str3, String str4, int i2, int i3, int i4, int i5, int i6, int i7, float f, float f2, float f3, float f4, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, str3, str4, i2, (i8 & 16) != 0 ? -1 : i3, (i8 & 32) != 0 ? -6511697 : i4, (i8 & 64) != 0 ? -1 : i5, (i8 & 128) != 0 ? -14498466 : i6, (i8 & 256) != 0 ? -13421773 : i7, (i8 & 512) != 0 ? 36.0f : f, (i8 & 1024) != 0 ? 14.0f : f2, (i8 & 2048) != 0 ? 14.0f : f3, (i8 & 4096) != 0 ? 1.0f : f4);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getAccent() {
        return this.accent;
    }

    public final int getTitleColor() {
        return this.titleColor;
    }

    public final int getLabelColor() {
        return this.labelColor;
    }

    public final int getValueColor() {
        return this.valueColor;
    }

    public final int getDotColor() {
        return this.dotColor;
    }

    public final int getDividerColor() {
        return this.dividerColor;
    }

    public final float getPillHeightDp() {
        return this.pillHeightDp;
    }

    public final float getInsetLeftDp() {
        return this.insetLeftDp;
    }

    public final float getInsetRightDp() {
        return this.insetRightDp;
    }

    public final float getOutPadDp() {
        return this.outPadDp;
    }

    static {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        CLASSIC = new IslandStyle("CLASSIC", 0, "classic", "黑金流光", "默认样式 · 金色流光描边", -2838729, 0, i, i2, i3, i4, 0.0f, f, f2, f3, 8176, null);
        int i5 = 0;
        float f4 = 0.0f;
        NEON = new IslandStyle("NEON", 1, "neon", "霓虹青光", "青色辉光呼吸描边", -14494738, i, i2, i3, i4, i5, f, f2, f3, f4, 8176, null);
        int i6 = 0;
        float f5 = 0.0f;
        FLAME = new IslandStyle("FLAME", 2, "flame", "烈焰熔岩", "橙红流动火光 + 余烬", -38144, i2, i3, i4, i5, i6, f2, f3, f4, f5, 8176, null);
        int i7 = 0;
        float f6 = 0.0f;
        AURORA = new IslandStyle("AURORA", 3, "aurora", "极光全息", "青紫粉扫掠极光", -13315175, i3, i4, i5, i6, i7, f3, f4, f5, f6, 8176, null);
        float f7 = 0.0f;
        MATRIX = new IslandStyle("MATRIX", 4, "matrix", "终端矩阵", "代码雨下落终端绿字", -11870592, -7934036, i5, i6, i7, -15445203, f4, f5, f6, f7, 7904, null);
        int i8 = 0;
        int i9 = 0;
        float f8 = 0.0f;
        FROST = new IslandStyle("FROST", 5, "frost", "冰霜蓝白", "冰蓝渐变 + 雪光闪烁", -8530948, i5, i6, i7, i8, i9, f5, f6, f7, f8, 8176, null);
        int i10 = 0;
        float f9 = 0.0f;
        CYBER = new IslandStyle("CYBER", 6, "cyber", "赛博霓虹", "品红青色故障条纹", -53867, i6, i7, i8, i9, i10, f6, f7, f8, f9, 8176, null);
        int i11 = 0;
        float f10 = 0.0f;
        RAINBOW = new IslandStyle("RAINBOW", 7, "rainbow", "彩虹追光", "七彩环形追光旋转", -23296, i7, i8, i9, i10, i11, f7, f8, f9, f10, 8176, null);
        float f11 = 0.0f;
        GOLD = new IslandStyle("GOLD", 8, "gold", "鎏金浮雕", "双线金边浮雕舱", -667551, -5720, i9, i10, i11, -8758254, f8, f9, f10, f11, 7904, null);
        int i12 = 0;
        int i13 = 0;
        float f12 = 0.0f;
        GALAXY = new IslandStyle("GALAXY", 9, "galaxy", "星河幻夜", "靛蓝星空星点闪烁", -7643914, i9, i10, i11, i12, i13, f9, f10, f11, f12, 8176, null);
        int i14 = 0;
        float f13 = 0.0f;
        EMBER = new IslandStyle("EMBER", 10, "ember", "熔岩裂纹", "暗底发光裂纹呼吸", -42465, i10, i11, i12, i13, i14, f10, f11, f12, f13, 8176, null);
        int i15 = 0;
        float f14 = 0.0f;
        OCEAN = new IslandStyle("OCEAN", 11, "ocean", "深海蔚蓝", "气泡上浮深海渐变", -13773633, i11, i12, i13, i14, i15, f11, f12, f13, f14, 8176, null);
        int i16 = 0;
        float f15 = 0.0f;
        EQUALIZER = new IslandStyle("EQUALIZER", 12, "equalizer", "音律柱", "底部律动频谱柱", -14498466, i12, i13, i14, i15, i16, 40.0f, f13, f14, f15, 7664, null);
        int i17 = 0;
        float f16 = 0.0f;
        WAVE = new IslandStyle("WAVE", 13, "wave", "示波脉冲", "青蓝正弦波扫动", -13058568, i13, i14, i15, i16, i17, f13, f14, f15, f16, 8176, null);
        int i18 = 0;
        float f17 = 0.0f;
        RADAR = new IslandStyle("RADAR", 14, "radar", "雷达标定", "旋转扫描雷达盘", -16718218, i14, i15, i16, i17, i18, f14, f15, f16, f17, 8176, null);
        int i19 = 0;
        HALO = new IslandStyle("HALO", 15, "halo", "呼吸光环", "无边框脉冲光晕", -5796870, i15, i16, i17, i18, i19, 44.0f, f16, f17, 8.0f, 3568, null);
        int i20 = 0;
        SPLIT = new IslandStyle("SPLIT", 16, "split", "双舱分体", "主舱 + 分离脉冲光舱", -757066, i16, i17, i18, i19, i20, f16, f17, 44.0f, 0.0f, 6128, null);
        float f18 = 0.0f;
        HEX = new IslandStyle("HEX", 17, "hex", "六边锋芒", "六边形科技装甲", -16718337, i17, i18, i19, i20, 0, 40.0f, 22.0f, 22.0f, f18, 4592, null);
        LCD = new IslandStyle("LCD", 18, "lcd", "复古点阵", "GBA 液晶点阵绿屏", -6570993, -3678101, -7361190, -3678101, -2627424, -13606352, 0.0f, 0.0f, f18, 0.0f, 7680, null);
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        float f19 = 0.0f;
        float f20 = 0.0f;
        float f21 = 0.0f;
        MINIMAL = new IslandStyle("MINIMAL", 19, "minimal", "极简白描", "细白描边极简主义", -1, 0, i21, i22, i23, i24, 0.0f, f19, f20, f21, 8176, null);
        float f22 = 0.0f;
        DASH = new IslandStyle("DASH", 20, "dash", "虚线跑马", "行进虚线走边动画", -10443270, i21, i22, i23, i24, 0, f19, f20, f21, f22, 8176, null);
        float f23 = 0.0f;
        PRISM = new IslandStyle("PRISM", 21, "prism", "白瓷棱镜", "白瓷底斜光扫掠", -1710101, -15656921, -9735552, -15656921, -14498466, -4604473, f20, f21, f22, f23, 7680, null);
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        float f24 = 0.0f;
        ORBIT = new IslandStyle("ORBIT", 22, "orbit", "星环轨道", "椭圆轨道双子星", -8286984, 0, i25, i26, i27, i28, f21, f22, f23, f24, 8176, null);
        PULSE = new IslandStyle("PULSE", 23, "pulse", "心电脉冲", "ECG 心跳波形奔流", -50325, i25, i26, i27, i28, 0, f22, f23, f24, 0.0f, 8176, null);
        IslandStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: IslandStyle.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/icq/wd/service/IslandStyle$Companion;", "", "<init>", "()V", "fromId", "Lcom/icq/wd/service/IslandStyle;", TtmlNode.ATTR_ID, "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IslandStyle fromId(String id) {
            Object obj;
            Iterator it = IslandStyle.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((IslandStyle) obj).getId(), id)) {
                    break;
                }
            }
            IslandStyle islandStyle = (IslandStyle) obj;
            return islandStyle == null ? IslandStyle.CLASSIC : islandStyle;
        }
    }

    public final int ordinal() {
        return this.$ordinal;
    }

}
