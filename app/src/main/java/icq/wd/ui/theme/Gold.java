package com.icq.wd.ui.theme;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* compiled from: Gold.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010=\u001a\u00020>J\u0006\u0010?\u001a\u00020>J\u0006\u0010@\u001a\u00020>R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001c\u0010\u0007R\u0013\u0010\u001d\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001e\u0010\u0007R\u0013\u0010\u001f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b \u0010\u0007R\u0013\u0010!\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\"\u0010\u0007R\u0013\u0010#\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b$\u0010\u0007R\u0013\u0010%\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b&\u0010\u0007R\u0013\u0010'\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b(\u0010\u0007R\u0013\u0010)\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b*\u0010\u0007R\u0013\u0010+\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b,\u0010\u0007R\u0013\u0010-\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b.\u0010\u0007R\u0013\u0010/\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b0\u0010\u0007R\u0013\u00101\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b2\u0010\u0007R\u0013\u00103\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b4\u0010\u0007R\u0013\u00105\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b6\u0010\u0007R\u0013\u00107\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b8\u0010\u0007R\u0013\u00109\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b:\u0010\u0007R\u0013\u0010;\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b<\u0010\u0007¨\u0006A"}, d2 = {"Lcom/icq/wd/ui/theme/Gold;", "", "<init>", "()V", "Ink", "Landroidx/compose/ui/graphics/Color;", "getInk-0d7_KjU", "()J", "J", "InkGraphite", "getInkGraphite-0d7_KjU", "Surface", "getSurface-0d7_KjU", "SurfaceGraphite", "getSurfaceGraphite-0d7_KjU", "Inset", "getInset-0d7_KjU", "InsetGraphite", "getInsetGraphite-0d7_KjU", "PanelGlass", "getPanelGlass-0d7_KjU", "PanelGlassGraphite", "getPanelGlassGraphite-0d7_KjU", "Hairline", "getHairline-0d7_KjU", "HairlineStrong", "getHairlineStrong-0d7_KjU", "HairlineSoft", "getHairlineSoft-0d7_KjU", "Gold", "getGold-0d7_KjU", "GoldBright", "getGoldBright-0d7_KjU", "GoldHighlight", "getGoldHighlight-0d7_KjU", "GoldDeep", "getGoldDeep-0d7_KjU", "Bronze", "getBronze-0d7_KjU", "TextPrimary", "getTextPrimary-0d7_KjU", "TextSecondary", "getTextSecondary-0d7_KjU", "TextMuted", "getTextMuted-0d7_KjU", "TextOnGold", "getTextOnGold-0d7_KjU", "Success", "getSuccess-0d7_KjU", "Danger", "getDanger-0d7_KjU", HttpHeaders.WARNING, "getWarning-0d7_KjU", "Info", "getInfo-0d7_KjU", "GlowGold", "getGlowGold-0d7_KjU", "GlowGoldSoft", "getGlowGoldSoft-0d7_KjU", "GlowBronze", "getGlowBronze-0d7_KjU", "textBrush", "Landroidx/compose/ui/graphics/Brush;", "ctaBrush", "lineBrush", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Gold {
    public static final int $stable = 0;
    private static final long Bronze;
    private static final long Danger;
    private static final long GlowBronze;
    private static final long GlowGold;
    private static final long GlowGoldSoft;
    private static final long Gold;
    private static final long GoldBright;
    private static final long GoldDeep;
    private static final long GoldHighlight;
    private static final long Info;
    private static final long Success;
    private static final long TextMuted;
    private static final long TextOnGold;
    private static final long TextPrimary;
    private static final long TextSecondary;
    private static final long Warning;
    public static final Gold INSTANCE = new Gold();
    private static final long Ink = ColorKt.Color(4278847752L);
    private static final long InkGraphite = ColorKt.Color(4279439888L);
    private static final long Surface = ColorKt.Color(4279505422L);
    private static final long SurfaceGraphite = ColorKt.Color(4280097558L);
    private static final long Inset = ColorKt.Color(4280031507L);
    private static final long InsetGraphite = ColorKt.Color(4280689433L);
    private static final long PanelGlass = ColorKt.Color(2568229390L);
    private static final long PanelGlassGraphite = ColorKt.Color(2786925334L);
    private static final long Hairline = ColorKt.Color(650750028);
    private static final long HairlineStrong = ColorKt.Color(1086957644);
    private static final long HairlineSoft = ColorKt.Color(352321535);

    private Gold() {
    }

    static {
        long Color = ColorKt.Color(4291405900L);
        Gold = Color;
        GoldBright = ColorKt.Color(4293975710L);
        GoldHighlight = ColorKt.Color(4294437828L);
        GoldDeep = ColorKt.Color(4286209064L);
        Bronze = ColorKt.Color(4290806871L);
        TextPrimary = ColorKt.Color(4294109912L);
        TextSecondary = ColorKt.Color(4290292883L);
        TextMuted = ColorKt.Color(4286938219L);
        TextOnGold = ColorKt.Color(4279505162L);
        Success = ColorKt.Color(4284458867L);
        Danger = ColorKt.Color(4292895823L);
        Warning = ColorKt.Color(4292453441L);
        Info = Color;
        GlowGold = ColorKt.Color(449423436);
        GlowGoldSoft = ColorKt.Color(264874060);
        GlowBronze = ColorKt.Color(348161111);
    }

    /* renamed from: getInk-0d7_KjU, reason: not valid java name */
    public final long m8430getInk0d7_KjU() {
        return Ink;
    }

    /* renamed from: getInkGraphite-0d7_KjU, reason: not valid java name */
    public final long m8431getInkGraphite0d7_KjU() {
        return InkGraphite;
    }

    /* renamed from: getSurface-0d7_KjU, reason: not valid java name */
    public final long m8437getSurface0d7_KjU() {
        return Surface;
    }

    /* renamed from: getSurfaceGraphite-0d7_KjU, reason: not valid java name */
    public final long m8438getSurfaceGraphite0d7_KjU() {
        return SurfaceGraphite;
    }

    /* renamed from: getInset-0d7_KjU, reason: not valid java name */
    public final long m8432getInset0d7_KjU() {
        return Inset;
    }

    /* renamed from: getInsetGraphite-0d7_KjU, reason: not valid java name */
    public final long m8433getInsetGraphite0d7_KjU() {
        return InsetGraphite;
    }

    /* renamed from: getPanelGlass-0d7_KjU, reason: not valid java name */
    public final long m8434getPanelGlass0d7_KjU() {
        return PanelGlass;
    }

    /* renamed from: getPanelGlassGraphite-0d7_KjU, reason: not valid java name */
    public final long m8435getPanelGlassGraphite0d7_KjU() {
        return PanelGlassGraphite;
    }

    /* renamed from: getHairline-0d7_KjU, reason: not valid java name */
    public final long m8426getHairline0d7_KjU() {
        return Hairline;
    }

    /* renamed from: getHairlineStrong-0d7_KjU, reason: not valid java name */
    public final long m8428getHairlineStrong0d7_KjU() {
        return HairlineStrong;
    }

    /* renamed from: getHairlineSoft-0d7_KjU, reason: not valid java name */
    public final long m8427getHairlineSoft0d7_KjU() {
        return HairlineSoft;
    }

    /* renamed from: getGold-0d7_KjU, reason: not valid java name */
    public final long m8422getGold0d7_KjU() {
        return Gold;
    }

    /* renamed from: getGoldBright-0d7_KjU, reason: not valid java name */
    public final long m8423getGoldBright0d7_KjU() {
        return GoldBright;
    }

    /* renamed from: getGoldHighlight-0d7_KjU, reason: not valid java name */
    public final long m8425getGoldHighlight0d7_KjU() {
        return GoldHighlight;
    }

    /* renamed from: getGoldDeep-0d7_KjU, reason: not valid java name */
    public final long m8424getGoldDeep0d7_KjU() {
        return GoldDeep;
    }

    /* renamed from: getBronze-0d7_KjU, reason: not valid java name */
    public final long m8417getBronze0d7_KjU() {
        return Bronze;
    }

    /* renamed from: getTextPrimary-0d7_KjU, reason: not valid java name */
    public final long m8441getTextPrimary0d7_KjU() {
        return TextPrimary;
    }

    /* renamed from: getTextSecondary-0d7_KjU, reason: not valid java name */
    public final long m8442getTextSecondary0d7_KjU() {
        return TextSecondary;
    }

    /* renamed from: getTextMuted-0d7_KjU, reason: not valid java name */
    public final long m8439getTextMuted0d7_KjU() {
        return TextMuted;
    }

    /* renamed from: getTextOnGold-0d7_KjU, reason: not valid java name */
    public final long m8440getTextOnGold0d7_KjU() {
        return TextOnGold;
    }

    /* renamed from: getSuccess-0d7_KjU, reason: not valid java name */
    public final long m8436getSuccess0d7_KjU() {
        return Success;
    }

    /* renamed from: getDanger-0d7_KjU, reason: not valid java name */
    public final long m8418getDanger0d7_KjU() {
        return Danger;
    }

    /* renamed from: getWarning-0d7_KjU, reason: not valid java name */
    public final long m8443getWarning0d7_KjU() {
        return Warning;
    }

    /* renamed from: getInfo-0d7_KjU, reason: not valid java name */
    public final long m8429getInfo0d7_KjU() {
        return Info;
    }

    /* renamed from: getGlowGold-0d7_KjU, reason: not valid java name */
    public final long m8420getGlowGold0d7_KjU() {
        return GlowGold;
    }

    /* renamed from: getGlowGoldSoft-0d7_KjU, reason: not valid java name */
    public final long m8421getGlowGoldSoft0d7_KjU() {
        return GlowGoldSoft;
    }

    /* renamed from: getGlowBronze-0d7_KjU, reason: not valid java name */
    public final long m8419getGlowBronze0d7_KjU() {
        return GlowBronze;
    }

    public final Brush textBrush() {
        return Brush.Companion.m4694verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(GoldHighlight), Color.m4729boximpl(Gold), Color.m4729boximpl(GoldDeep)}), 0.0f, 0.0f, 0, 14, (Object) null);
    }

    public final Brush ctaBrush() {
        return Brush.Companion.m4688linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(GoldBright), Color.m4729boximpl(Gold), Color.m4729boximpl(Bronze)}), 0L, 0L, 0, 14, (Object) null);
    }

    public final Brush lineBrush() {
        Brush.Companion companion = Brush.INSTANCE;
        long j = GoldDeep;
        return Brush.Companion.m4686horizontalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(j), Color.m4729boximpl(GoldBright), Color.m4729boximpl(j)}), 0.0f, 0.0f, 0, 14, (Object) null);
    }
}
