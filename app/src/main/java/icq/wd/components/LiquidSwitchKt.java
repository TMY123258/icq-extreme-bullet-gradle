package com.icq.wd.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.util.MathHelpersKt;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.effects.BlurKt;
import com.kyant.backdrop.effects.LensKt;
import com.kyant.backdrop.shadow.InnerShadow;
import com.kyant.backdrop.shadow.Shadow;
import com.kyant.shapes.Capsule;
import com.icq.wd.service.AppSfx;
import com.icq.wd.ui.theme.Gold;
import com.icq.wd.utils.DampedDragAnimation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LiquidSwitch.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\u001aQ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002"}, d2 = {"LiquidSwitch", "", "checked", "", "onCheckedChange", "Lkotlin/Function1;", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "modifier", "Landroidx/compose/ui/Modifier;", "accentColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "LiquidSwitch-wBJOh4Y", "(ZLkotlin/jvm/functions/Function1;Lcom/kyant/backdrop/Backdrop;Landroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "app", "didDrag", "fraction", ""}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LiquidSwitchKt {
    static final Unit LiquidSwitch_wBJOh4Y$lambda$37(boolean z, Function1 function1, Backdrop backdrop, Modifier modifier, long j, long j2, int i, int i2, Composer composer, int i3) {
        m8340LiquidSwitchwBJOh4Y(z, function1, backdrop, modifier, j, j2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* renamed from: LiquidSwitch-wBJOh4Y, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8340LiquidSwitchwBJOh4Y(final boolean r50, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r51, final com.kyant.backdrop.Backdrop r52, androidx.compose.ui.Modifier r53, long r54, long r56, androidx.compose.runtime.Composer r58, final int r59, final int r60) {
        /*
            Method dump skipped, instructions count: 1435
            To view this dump add '--comments-level debug' option
        */
        
    }

    private static final boolean LiquidSwitch_wBJOh4Y$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void LiquidSwitch_wBJOh4Y$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float LiquidSwitch_wBJOh4Y$lambda$5(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    static final Unit LiquidSwitch_wBJOh4Y$lambda$10$lambda$7(DampedDragAnimation DampedDragAnimation, Offset offset) {
        Intrinsics.checkNotNullParameter(DampedDragAnimation, "$this$DampedDragAnimation");
        return Unit.INSTANCE;
    }

    static final Unit LiquidSwitch_wBJOh4Y$lambda$10$lambda$8(Function1 function1, boolean z, MutableState mutableState, MutableFloatState mutableFloatState, DampedDragAnimation DampedDragAnimation) {
        Intrinsics.checkNotNullParameter(DampedDragAnimation, "$this$DampedDragAnimation");
        AppSfx.INSTANCE.playKey();
        if (LiquidSwitch_wBJOh4Y$lambda$2(mutableState)) {
            mutableFloatState.setFloatValue(DampedDragAnimation.getTargetValue() >= 0.5f ? 1.0f : 0.0f);
            function1.invoke(Boolean.valueOf(LiquidSwitch_wBJOh4Y$lambda$5(mutableFloatState) == 1.0f));
            LiquidSwitch_wBJOh4Y$lambda$3(mutableState, false);
        } else {
            mutableFloatState.setFloatValue(z ? 0.0f : 1.0f);
            function1.invoke(Boolean.valueOf(LiquidSwitch_wBJOh4Y$lambda$5(mutableFloatState) == 1.0f));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (r0 > 1.0f) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (r0 > 1.0f) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final Unit LiquidSwitch_wBJOh4Y$lambda$10$lambda$9(float f, boolean z, MutableState mutableState, MutableFloatState mutableFloatState, DampedDragAnimation dampedDragAnimation, IntSize intSize, Offset offset) {
        return kotlin.Unit.INSTANCE;
    }

    static final Unit LiquidSwitch_wBJOh4Y$lambda$36$lambda$14$lambda$13(DampedDragAnimation dampedDragAnimation, long j, long j2, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        DrawScope.m5307drawRectnJ9OG0$default(drawBehind, ColorKt.m4790lerpjxsXWHM(j, j2, dampedDragAnimation.getValue()), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit LiquidSwitch_wBJOh4Y$lambda$36$lambda$16$lambda$15(DampedDragAnimation dampedDragAnimation, boolean z, float f, GraphicsLayerScope graphicsLayer) {
        float lerp;
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float value = dampedDragAnimation.getValue();
        float f2 = graphicsLayer.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f));
        if (z) {
            lerp = MathHelpersKt.lerp(f2, f + f2, value);
        } else {
            lerp = MathHelpersKt.lerp(-f2, -(f2 + f), value);
        }
        graphicsLayer.setTranslationX(lerp);
        return Unit.INSTANCE;
    }

    static final Unit LiquidSwitch_wBJOh4Y$lambda$36$lambda$18$lambda$17(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.m6760setRolekuIjeqM(semantics, Role.INSTANCE.m6747getSwitcho7Vup1c());
        return Unit.INSTANCE;
    }

    static final Unit LiquidSwitch_wBJOh4Y$lambda$36$lambda$21$lambda$20(DampedDragAnimation dampedDragAnimation, DrawScope rememberBackdrop, Function1 drawBackdrop) {
        Intrinsics.checkNotNullParameter(rememberBackdrop, "$this$rememberBackdrop");
        Intrinsics.checkNotNullParameter(drawBackdrop, "drawBackdrop");
        float pressProgress = dampedDragAnimation.getPressProgress();
        float lerp = MathHelpersKt.lerp(0.6666667f, 0.75f, pressProgress);
        float lerp2 = MathHelpersKt.lerp(0.0f, 0.75f, pressProgress);
        long mo5312getCenterF1C5BW0 = rememberBackdrop.mo5312getCenterF1C5BW0();
        DrawContext drawContext = rememberBackdrop.getDrawContext();
        long mo5234getSizeNHjbRc = drawContext.mo5234getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo5241scale0AR0LA0(lerp, lerp2, mo5312getCenterF1C5BW0);
            drawBackdrop.invoke(rememberBackdrop);
            drawContext.getCanvas().restore();
            drawContext.mo5235setSizeuvyYCjk(mo5234getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            drawContext.getCanvas().restore();
            drawContext.mo5235setSizeuvyYCjk(mo5234getSizeNHjbRc);
            throw th;
        }
    }

    static final Shape LiquidSwitch_wBJOh4Y$lambda$36$lambda$23$lambda$22() {
        return new Capsule(null, 1, null);
    }

    static final Unit LiquidSwitch_wBJOh4Y$lambda$36$lambda$25$lambda$24(DampedDragAnimation dampedDragAnimation, BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        float pressProgress = dampedDragAnimation.getPressProgress();
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(8.0f)) * (1.0f - pressProgress), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(5.0f)) * pressProgress, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(10.0f)) * pressProgress, false, true, 4, null);
        return Unit.INSTANCE;
    }

    static final Shadow LiquidSwitch_wBJOh4Y$lambda$36$lambda$29$lambda$28() {
        return new Shadow(Dp.m7522constructorimpl(4.0f), 0L, Color.m4738copywmQWz5c$default(Color.INSTANCE.m4765getBlack0d7_KjU(), 0.05f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 0, 26, null);
    }

    static final InnerShadow LiquidSwitch_wBJOh4Y$lambda$36$lambda$31$lambda$30(DampedDragAnimation dampedDragAnimation) {
        float pressProgress = dampedDragAnimation.getPressProgress();
        return new InnerShadow(Dp.m7522constructorimpl(Dp.m7522constructorimpl(4.0f) * pressProgress), 0L, 0L, pressProgress, 0, 22, null);
    }

    static final Unit LiquidSwitch_wBJOh4Y$lambda$36$lambda$33$lambda$32(DampedDragAnimation dampedDragAnimation, GraphicsLayerScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        drawBackdrop.setScaleX(dampedDragAnimation.getScaleX());
        drawBackdrop.setScaleY(dampedDragAnimation.getScaleY());
        float velocity = dampedDragAnimation.getVelocity() / 50.0f;
        float scaleX = drawBackdrop.getScaleX();
        float f = 0.75f * velocity;
        if (f < -0.2f) {
            f = -0.2f;
        }
        if (f > 0.2f) {
            f = 0.2f;
        }
        drawBackdrop.setScaleX(scaleX / (1.0f - f));
        float scaleY = drawBackdrop.getScaleY();
        float f2 = velocity * 0.25f;
        float f3 = f2 >= -0.2f ? f2 : -0.2f;
        drawBackdrop.setScaleY(scaleY * (1.0f - (f3 <= 0.2f ? f3 : 0.2f)));
        return Unit.INSTANCE;
    }

    static final Unit LiquidSwitch_wBJOh4Y$lambda$36$lambda$35$lambda$34(DampedDragAnimation dampedDragAnimation, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), 1.0f - dampedDragAnimation.getPressProgress(), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }
}
