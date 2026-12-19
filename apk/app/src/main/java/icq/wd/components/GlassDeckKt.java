package com.icq.wd.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.core.app.NotificationCompat;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.effects.BlurKt;
import com.kyant.backdrop.effects.ColorFilterKt;
import com.kyant.backdrop.effects.LensKt;
import com.kyant.backdrop.shadow.Shadow;
import com.kyant.shapes.RectangleCornerRadii;
import com.kyant.shapes.RoundedCornerStyle;
import com.kyant.shapes.UnevenRoundedRectangle;
import com.icq.wd.service.AppSfx;
import com.icq.wd.utils.InteractiveHighlight;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: GlassDeck.kt */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\u001a!\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a~\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\u0019\b\u0002\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0002\b\u00152\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aw\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b!\u0010\"\u001aW\u0010#\u001a\u00020\b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001f2\u0006\u0010&\u001a\u00020'2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\b0\u00132\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010)\u001a\u00020\u000e2\b\b\u0002\u0010*\u001a\u00020\u000eH\u0007¢\u0006\u0004\b+\u0010,¨\u0006-²\u0006\n\u0010.\u001a\u00020/X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020/X\u008a\u0084\u0002"}, d2 = {"leafGlassShape", "Landroidx/compose/ui/graphics/Shape;", "big", "Landroidx/compose/ui/unit/Dp;", "small", "leafGlassShape-YgX7TsA", "(FF)Landroidx/compose/ui/graphics/Shape;", "GlassPanel", "", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "modifier", "Landroidx/compose/ui/Modifier;", "tint", "Landroidx/compose/ui/graphics/Color;", "shape", "Lkotlin/Function0;", "shadowColor", "effects", "Lkotlin/Function1;", "Lcom/kyant/backdrop/BackdropEffectScope;", "Lkotlin/ExtensionFunctionType;", "content", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "GlassPanel-FAJjwEA", "(Lcom/kyant/backdrop/Backdrop;Landroidx/compose/ui/Modifier;JLkotlin/jvm/functions/Function0;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "HeroButton", "onClick", "height", "gradient", "", "Landroidx/compose/foundation/layout/RowScope;", "HeroButton--b7W0Lw", "(Lkotlin/jvm/functions/Function0;Lcom/kyant/backdrop/Backdrop;Landroidx/compose/ui/Modifier;FLjava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SegmentedControl", "items", "", "selectedIndex", "", "onSelect", "accentColor", "contentColor", "SegmentedControl-wBJOh4Y", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "app", "trackPx", "", NotificationCompat.CATEGORY_PROGRESS}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GlassDeckKt {
    static final Unit GlassPanel_FAJjwEA$lambda$10(Backdrop backdrop, Modifier modifier, long j, Function0 function0, long j2, Function1 function1, Function3 function3, int i, int i2, Composer composer, int i3) {
        m8334GlassPanelFAJjwEA(backdrop, modifier, j, function0, j2, function1, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit HeroButton__b7W0Lw$lambda$26(Function0 function0, Backdrop backdrop, Modifier modifier, float f, List list, Function0 function02, Function3 function3, int i, int i2, Composer composer, int i3) {
        m8335HeroButtonb7W0Lw(function0, backdrop, modifier, f, list, function02, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SegmentedControl_wBJOh4Y$lambda$43(List list, int i, Function1 function1, Modifier modifier, long j, long j2, int i2, int i3, Composer composer, int i4) {
        m8336SegmentedControlwBJOh4Y(list, i, function1, modifier, j, j2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* renamed from: leafGlassShape-YgX7TsA, reason: not valid java name */
    public static final Shape m8337leafGlassShapeYgX7TsA(float f, float f2) {
        return new UnevenRoundedRectangle(new RectangleCornerRadii(f, f2, f, f2, null), RoundedCornerStyle.Continuous);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00e1  */
    /* renamed from: GlassPanel-FAJjwEA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8334GlassPanelFAJjwEA(final com.kyant.backdrop.Backdrop r30, androidx.compose.ui.Modifier r31, long r32, kotlin.jvm.functions.Function0<? extends androidx.compose.ui.graphics.Shape> r34, long r35, kotlin.jvm.functions.Function1<? super com.kyant.backdrop.BackdropEffectScope, kotlin.Unit> r37, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.BoxScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r38, androidx.compose.runtime.Composer r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Shadow GlassPanel_FAJjwEA$lambda$7$lambda$6(long j) {
        return new Shadow(Dp.m7522constructorimpl(26.0f), 0L, j, 0.0f, 0, 26, null);
    }

    static final Unit GlassPanel_FAJjwEA$lambda$9$lambda$8(long j, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3  */
    /* renamed from: HeroButton--b7W0Lw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8335HeroButtonb7W0Lw(kotlin.jvm.functions.Function0<kotlin.Unit> r35, final com.kyant.backdrop.Backdrop r36, androidx.compose.ui.Modifier r37, float r38, java.util.List<androidx.compose.ui.graphics.Color> r39, kotlin.jvm.functions.Function0<? extends androidx.compose.ui.graphics.Shape> r40, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.runtime.Composer r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 996
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit HeroButton__b7W0Lw$lambda$15$lambda$14(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        ColorFilterKt.vibrancy(drawBackdrop);
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(12.0f)), drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(24.0f)), false, false, 12, null);
        return Unit.INSTANCE;
    }

    static final Unit HeroButton__b7W0Lw$lambda$19$lambda$18(InteractiveHighlight interactiveHighlight, GraphicsLayerScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        float intBitsToFloat = Float.intBitsToFloat((int) (drawBackdrop.getSize() >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (drawBackdrop.getSize() & 4294967295L));
        float lerp = MathHelpersKt.lerp(1.0f, (drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(4.0f)) / Float.intBitsToFloat((int) (drawBackdrop.getSize() & 4294967295L))) + 1.0f, interactiveHighlight.getPressProgress());
        float m4562getMinDimensionimpl = Size.m4562getMinDimensionimpl(drawBackdrop.getSize());
        long m8450getOffsetF1C5BW0 = interactiveHighlight.m8450getOffsetF1C5BW0();
        drawBackdrop.setTranslationX(((float) Math.tanh((Float.intBitsToFloat(r14) * 0.05f) / m4562getMinDimensionimpl)) * m4562getMinDimensionimpl);
        int i = (int) (m8450getOffsetF1C5BW0 & 4294967295L);
        drawBackdrop.setTranslationY(m4562getMinDimensionimpl * ((float) Math.tanh((Float.intBitsToFloat(i) * 0.05f) / m4562getMinDimensionimpl)));
        float f = drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(4.0f)) / Float.intBitsToFloat((int) (4294967295L & drawBackdrop.getSize()));
        double atan2 = (float) Math.atan2(Float.intBitsToFloat(i), Float.intBitsToFloat(r14));
        float abs = Math.abs((((float) Math.cos(atan2)) * Float.intBitsToFloat((int) (m8450getOffsetF1C5BW0 >> 32))) / Size.m4561getMaxDimensionimpl(drawBackdrop.getSize())) * f;
        float f2 = intBitsToFloat / intBitsToFloat2;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        drawBackdrop.setScaleX((abs * f2) + lerp);
        float f3 = intBitsToFloat2 / intBitsToFloat;
        drawBackdrop.setScaleY(lerp + (f * Math.abs((((float) Math.sin(atan2)) * Float.intBitsToFloat(i)) / Size.m4561getMaxDimensionimpl(drawBackdrop.getSize())) * (f3 <= 1.0f ? f3 : 1.0f)));
        return Unit.INSTANCE;
    }

    static final Shadow HeroButton__b7W0Lw$lambda$17$lambda$16(List list) {
        return new Shadow(Dp.m7522constructorimpl(20.0f), 0L, Color.m4738copywmQWz5c$default(((Color) CollectionsKt.last(list)).m4749unboximpl(), 0.45f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 0, 26, null);
    }

    static final Unit HeroButton__b7W0Lw$lambda$22$lambda$21(List list, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Color.m4729boximpl(Color.m4738copywmQWz5c$default(((Color) it.next()).m4749unboximpl(), 0.88f, 0.0f, 0.0f, 0.0f, 14, null)));
        }
        DrawScope.m5306drawRectAsUm42w$default(drawBackdrop, Brush.Companion.m4686horizontalGradient8A3gB4$default(Brush.INSTANCE, arrayList, 0.0f, 0.0f, 0, 14, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        DrawScope.m5306drawRectAsUm42w$default(drawBackdrop, Brush.Companion.m4694verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), 0.0f, 0.55f * Float.intBitsToFloat((int) (drawBackdrop.mo5313getSizeNHjbRc() & 4294967295L)), 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        DrawScope.m5306drawRectAsUm42w$default(drawBackdrop, Brush.Companion.m4694verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Color.INSTANCE.m4765getBlack0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null))}), Float.intBitsToFloat((int) (drawBackdrop.mo5313getSizeNHjbRc() & 4294967295L)) * 0.45f, Float.intBitsToFloat((int) (drawBackdrop.mo5313getSizeNHjbRc() & 4294967295L)), 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit HeroButton__b7W0Lw$lambda$25$lambda$24(Function0 function0) {
        AppSfx.INSTANCE.playKey();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /* renamed from: SegmentedControl-wBJOh4Y, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8336SegmentedControlwBJOh4Y(final java.util.List<java.lang.String> r66, final int r67, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r68, androidx.compose.ui.Modifier r69, long r70, long r72, androidx.compose.runtime.Composer r74, final int r75, final int r76) {
        /*
            Method dump skipped, instructions count: 1519
            To view this dump add '--comments-level debug' option
        */
        
    }

    private static final float SegmentedControl_wBJOh4Y$lambda$29(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    static final Unit SegmentedControl_wBJOh4Y$lambda$33$lambda$32(MutableFloatState mutableFloatState, IntSize intSize) {
        mutableFloatState.setFloatValue((int) (intSize.m7697unboximpl() >> 32));
        return Unit.INSTANCE;
    }

    static final IntOffset SegmentedControl_wBJOh4Y$lambda$42$lambda$35$lambda$34(float f, State state, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m7641boximpl(IntOffset.m7644constructorimpl(MathKt.roundToInt(f * SegmentedControl_wBJOh4Y$lambda$31(state)) << 32));
    }

    static final Unit SegmentedControl_wBJOh4Y$lambda$42$lambda$41$lambda$40$lambda$38$lambda$37(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* renamed from: leafGlassShape-YgX7TsA$default, reason: not valid java name */
    public static /* synthetic */ Shape m8338leafGlassShapeYgX7TsA$default(float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = Dp.m7522constructorimpl(32.0f);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m7522constructorimpl(12.0f);
        }
        return m8337leafGlassShapeYgX7TsA(f, f2);
    }

    static final Unit GlassPanel_FAJjwEA$lambda$3$lambda$2(BackdropEffectScope backdropEffectScope) {
        Intrinsics.checkNotNullParameter(backdropEffectScope, "<this>");
        BlurKt.m8249blur3YTHUZs$default(backdropEffectScope, backdropEffectScope.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f)), 0, 2, null);
        LensKt.lens$default(backdropEffectScope, backdropEffectScope.mo405toPx0680j_4(Dp.m7522constructorimpl(12.0f)), backdropEffectScope.mo405toPx0680j_4(Dp.m7522constructorimpl(24.0f)), true, false, 8, null);
        return Unit.INSTANCE;
    }

    private static final float SegmentedControl_wBJOh4Y$lambda$31(State<Float> state) {
        return state.getValue().floatValue();
    }
}
