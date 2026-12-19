package com.icq.wd.utils;

import android.graphics.RuntimeShader;
import android.os.Build;
import androidx.autofill.HintConstants;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.BrushKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InteractiveHighlight.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00128\b\u0002\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fRA\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001a0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u00020\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'¨\u0006*"}, d2 = {"Lcom/icq/wd/utils/InteractiveHighlight;", "", "animationScope", "Lkotlinx/coroutines/CoroutineScope;", "position", "Lkotlin/Function2;", "Landroidx/compose/ui/geometry/Size;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "size", "Landroidx/compose/ui/geometry/Offset;", "offset", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)V", "getAnimationScope", "()Lkotlinx/coroutines/CoroutineScope;", "getPosition", "()Lkotlin/jvm/functions/Function2;", "pressProgressAnimationSpec", "Landroidx/compose/animation/core/SpringSpec;", "", "positionAnimationSpec", "pressProgressAnimation", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "positionAnimation", "Landroidx/compose/animation/core/AnimationVector2D;", "startPosition", "J", "pressProgress", "getPressProgress", "()F", "getOffset-F1C5BW0", "()J", "shader", "Landroid/graphics/RuntimeShader;", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "gestureModifier", "getGestureModifier", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InteractiveHighlight {
    public static final int $stable = 8;
    private final CoroutineScope animationScope;
    private final Modifier gestureModifier;
    private final Modifier modifier;
    private final Function2<Size, Offset, Offset> position;
    private final Animatable<Offset, AnimationVector2D> positionAnimation;
    private final SpringSpec<Offset> positionAnimationSpec;
    private final Animatable<Float, AnimationVector1D> pressProgressAnimation;
    private final SpringSpec<Float> pressProgressAnimationSpec;
    private final RuntimeShader shader;
    private long startPosition;

    static final Offset _init_$lambda$0(Size size, Offset offset) {
        return offset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InteractiveHighlight(CoroutineScope animationScope, Function2<? super Size, ? super Offset, Offset> position) {
        Intrinsics.checkNotNullParameter(animationScope, "animationScope");
        Intrinsics.checkNotNullParameter(position, "position");
        this.animationScope = animationScope;
        this.position = position;
        this.pressProgressAnimationSpec = AnimationSpecKt.spring(0.5f, 300.0f, Float.valueOf(0.001f));
        this.positionAnimationSpec = AnimationSpecKt.spring(0.5f, 300.0f, Offset.m4483boximpl(VisibilityThresholdsKt.getVisibilityThreshold(Offset.INSTANCE)));
        this.pressProgressAnimation = AnimatableKt.Animatable(0.0f, 0.001f);
        this.positionAnimation = new Animatable<>(Offset.m4483boximpl(Offset.INSTANCE.m4510getZeroF1C5BW0()), VectorConvertersKt.getVectorConverter(Offset.INSTANCE), Offset.m4483boximpl(VisibilityThresholdsKt.getVisibilityThreshold(Offset.INSTANCE)), null, 8, null);
        this.startPosition = Offset.INSTANCE.m4510getZeroF1C5BW0();
        this.shader = Build.VERSION.SDK_INT >= 33 ? new RuntimeShader("\nuniform float2 size;\nlayout(color) uniform half4 color;\nuniform float radius;\nuniform float2 position;\n\nhalf4 main(float2 coord) {\n    float dist = distance(coord, position);\n    float intensity = smoothstep(radius, radius * 0.5, dist);\n    return color * intensity;\n}") : null;
        this.modifier = DrawModifierKt.drawWithContent(Modifier.INSTANCE, new Function1() { // from class: com.icq.wd.utils.InteractiveHighlight$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InteractiveHighlight.modifier$lambda$2(InteractiveHighlight.this, (ContentDrawScope) obj);
            }
        });
        this.gestureModifier = SuspendingPointerInputFilterKt.pointerInput(Modifier.INSTANCE, animationScope, new InteractiveHighlight$gestureModifier$1(this));
    }

    public final CoroutineScope getAnimationScope() {
        return this.animationScope;
    }

    public /* synthetic */ InteractiveHighlight(CoroutineScope coroutineScope, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, (i & 2) != 0 ? new Function2() { // from class: com.icq.wd.utils.InteractiveHighlight$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InteractiveHighlight._init_$lambda$0((Size) obj, (Offset) obj2);
            }
        } : function2);
    }

    public final Function2<Size, Offset, Offset> getPosition() {
        return this.position;
    }

    public final float getPressProgress() {
        return this.pressProgressAnimation.getValue().floatValue();
    }

    /* renamed from: getOffset-F1C5BW0, reason: not valid java name */
    public final long m8450getOffsetF1C5BW0() {
        return Offset.m4498minusMKHz9U(this.positionAnimation.getValue().m4504unboximpl(), this.startPosition);
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    static final Unit modifier$lambda$2(InteractiveHighlight interactiveHighlight, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        float floatValue = interactiveHighlight.pressProgressAnimation.getValue().floatValue();
        if (floatValue > 0.0f) {
            if (Build.VERSION.SDK_INT >= 33 && interactiveHighlight.shader != null) {
                ContentDrawScope contentDrawScope = drawWithContent;
                DrawScope.m5307drawRectnJ9OG0$default(contentDrawScope, Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), floatValue * 0.08f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0.0f, null, null, BlendMode.INSTANCE.m4671getPlus0nO6VwU(), 62, null);
                RuntimeShader runtimeShader = interactiveHighlight.shader;
                long m4504unboximpl = interactiveHighlight.position.invoke(Size.m4551boximpl(drawWithContent.mo5313getSizeNHjbRc()), interactiveHighlight.positionAnimation.getValue()).m4504unboximpl();
                runtimeShader.setFloatUniform("size", Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() & 4294967295L)));
                runtimeShader.setColorUniform(TtmlNode.ATTR_TTS_COLOR, ColorKt.m4793toArgb8_81llA(Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), floatValue * 0.15f, 0.0f, 0.0f, 0.0f, 14, null)));
                runtimeShader.setFloatUniform("radius", Size.m4562getMinDimensionimpl(drawWithContent.mo5313getSizeNHjbRc()) * 1.5f);
                float intBitsToFloat = Float.intBitsToFloat((int) (m4504unboximpl >> 32));
                float intBitsToFloat2 = Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32));
                if (intBitsToFloat < 0.0f) {
                    intBitsToFloat = 0.0f;
                }
                if (intBitsToFloat <= intBitsToFloat2) {
                    intBitsToFloat2 = intBitsToFloat;
                }
                float intBitsToFloat3 = Float.intBitsToFloat((int) (m4504unboximpl & 4294967295L));
                float intBitsToFloat4 = Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() & 4294967295L));
                float f = intBitsToFloat3 >= 0.0f ? intBitsToFloat3 : 0.0f;
                if (f <= intBitsToFloat4) {
                    intBitsToFloat4 = f;
                }
                runtimeShader.setFloatUniform("position", intBitsToFloat2, intBitsToFloat4);
                DrawScope.m5306drawRectAsUm42w$default(contentDrawScope, BrushKt.ShaderBrush(interactiveHighlight.shader), 0L, 0L, 0.0f, null, null, BlendMode.INSTANCE.m4671getPlus0nO6VwU(), 62, null);
            } else {
                DrawScope.m5307drawRectnJ9OG0$default(drawWithContent, Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), floatValue * 0.25f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0.0f, null, null, BlendMode.INSTANCE.m4671getPlus0nO6VwU(), 62, null);
            }
        }
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    public final Modifier getGestureModifier() {
        return this.gestureModifier;
    }
}
