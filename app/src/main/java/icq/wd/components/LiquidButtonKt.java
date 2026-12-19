package com.icq.wd.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.util.MathHelpersKt;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.effects.BlurKt;
import com.kyant.backdrop.effects.ColorFilterKt;
import com.kyant.backdrop.effects.LensKt;
import com.kyant.shapes.Capsule;
import com.icq.wd.service.AppSfx;
import com.icq.wd.utils.InteractiveHighlight;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LiquidButton.kt */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0085\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"LiquidButton", "", "onClick", "Lkotlin/Function0;", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "modifier", "Landroidx/compose/ui/Modifier;", "isInteractive", "", "tint", "Landroidx/compose/ui/graphics/Color;", "surfaceColor", "height", "Landroidx/compose/ui/unit/Dp;", "shape", "Landroidx/compose/ui/graphics/Shape;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "LiquidButton-cm3T3N0", "(Lkotlin/jvm/functions/Function0;Lcom/kyant/backdrop/Backdrop;Landroidx/compose/ui/Modifier;ZJJFLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "app"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LiquidButtonKt {
    static final Unit LiquidButton_cm3T3N0$lambda$11(Function0 function0, Backdrop backdrop, Modifier modifier, boolean z, long j, long j2, float f, Function0 function02, Function3 function3, int i, int i2, Composer composer, int i3) {
        m8339LiquidButtoncm3T3N0(function0, backdrop, modifier, z, j, j2, f, function02, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Capsule LiquidButton_cm3T3N0$lambda$1$lambda$0() {
        return new Capsule(null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011f  */
    /* renamed from: LiquidButton-cm3T3N0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8339LiquidButtoncm3T3N0(kotlin.jvm.functions.Function0<kotlin.Unit> r38, final com.kyant.backdrop.Backdrop r39, androidx.compose.ui.Modifier r40, boolean r41, long r42, long r44, float r46, kotlin.jvm.functions.Function0<? extends androidx.compose.ui.graphics.Shape> r47, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r48, androidx.compose.runtime.Composer r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1117
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit LiquidButton_cm3T3N0$lambda$4$lambda$3(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        ColorFilterKt.vibrancy(drawBackdrop);
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(12.0f)), drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(24.0f)), false, false, 12, null);
        return Unit.INSTANCE;
    }

    static final Unit LiquidButton_cm3T3N0$lambda$6$lambda$5(InteractiveHighlight interactiveHighlight, GraphicsLayerScope drawBackdrop) {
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

    static final Unit LiquidButton_cm3T3N0$lambda$8$lambda$7(long j, long j2, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        if (j != 16) {
            DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, j, 0L, 0L, 0.0f, null, null, BlendMode.INSTANCE.m4665getHue0nO6VwU(), 62, null);
            DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, Color.m4738copywmQWz5c$default(j, 0.75f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        if (j2 != 16) {
            DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, j2, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit LiquidButton_cm3T3N0$lambda$10$lambda$9(Function0 function0) {
        AppSfx.INSTANCE.playKey();
        function0.invoke();
        return Unit.INSTANCE;
    }
}
