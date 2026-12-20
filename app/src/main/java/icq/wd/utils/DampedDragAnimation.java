package com.icq.wd.utils;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.Velocity;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DampedDragAnimation.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001BÇ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012,\u0010\u000b\u001a(\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f¢\u0006\u0002\b\u0012\u0012\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u0012\u0012A\u0010\u0015\u001a=\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00110\u0016¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010L\u001a\u00020\u0011J\u0006\u0010M\u001a\u00020\u0011J\u000e\u0010N\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u0005J\u000e\u0010O\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u0005J\b\u0010P\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR7\u0010\u000b\u001a(\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f¢\u0006\u0002\b\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\"\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&RL\u0010\u0015\u001a=\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00110\u0016¢\u0006\u0002\b\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00050*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020100X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020100X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020100X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020100X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020100X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010:\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b;\u0010\u001dR\u0011\u0010<\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b=\u0010\u001dR\u0011\u0010>\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b?\u0010\u001dR\u0011\u0010@\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bA\u0010\u001dR\u0011\u0010B\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bC\u0010\u001dR\u0011\u0010D\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bE\u0010\u001dR\u0011\u0010F\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bG\u0010\u001dR\u0011\u0010H\u001a\u00020I¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010K¨\u0006Q"}, d2 = {"Lcom/icq/wd/utils/DampedDragAnimation;", "", "animationScope", "Lkotlinx/coroutines/CoroutineScope;", "initialValue", "", "valueRange", "Lkotlin/ranges/ClosedRange;", "visibilityThreshold", "initialScale", "pressedScale", "onDragStarted", "Lkotlin/Function2;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "position", "", "Lkotlin/ExtensionFunctionType;", "onDragStopped", "Lkotlin/Function1;", "onDrag", "Lkotlin/Function3;", "Landroidx/compose/ui/unit/IntSize;", "size", "dragAmount", "<init>", "(Lkotlinx/coroutines/CoroutineScope;FLkotlin/ranges/ClosedRange;FFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "getInitialValue", "()F", "getValueRange", "()Lkotlin/ranges/ClosedRange;", "getVisibilityThreshold", "getInitialScale", "getPressedScale", "getOnDragStarted", "()Lkotlin/jvm/functions/Function2;", "getOnDragStopped", "()Lkotlin/jvm/functions/Function1;", "getOnDrag", "()Lkotlin/jvm/functions/Function3;", "valueAnimationSpec", "Landroidx/compose/animation/core/SpringSpec;", "velocityAnimationSpec", "pressProgressAnimationSpec", "scaleXAnimationSpec", "scaleYAnimationSpec", "valueAnimation", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "velocityAnimation", "pressProgressAnimation", "scaleXAnimation", "scaleYAnimation", "mutatorMutex", "Landroidx/compose/foundation/MutatorMutex;", "velocityTracker", "Landroidx/compose/ui/input/pointer/util/VelocityTracker;", "value", "getValue", NotificationCompat.CATEGORY_PROGRESS, "getProgress", "targetValue", "getTargetValue", "pressProgress", "getPressProgress", "scaleX", "getScaleX", "scaleY", "getScaleY", "velocity", "getVelocity", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "press", "release", "updateValue", "animateToValue", "updateVelocity", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DampedDragAnimation {
    public static final int $stable = 8;
    private final CoroutineScope animationScope;
    private final float initialScale;
    private final float initialValue;
    private final Modifier modifier;
    private final MutatorMutex mutatorMutex;
    private final Function3<DampedDragAnimation, IntSize, Offset, Unit> onDrag;
    private final Function2<DampedDragAnimation, Offset, Unit> onDragStarted;
    private final Function1<DampedDragAnimation, Unit> onDragStopped;
    private final Animatable<Float, AnimationVector1D> pressProgressAnimation;
    private final SpringSpec<Float> pressProgressAnimationSpec;
    private final float pressedScale;
    private final Animatable<Float, AnimationVector1D> scaleXAnimation;
    private final SpringSpec<Float> scaleXAnimationSpec;
    private final Animatable<Float, AnimationVector1D> scaleYAnimation;
    private final SpringSpec<Float> scaleYAnimationSpec;
    private final Animatable<Float, AnimationVector1D> valueAnimation;
    private final SpringSpec<Float> valueAnimationSpec;
    private final ClosedRange<Float> valueRange;
    private final Animatable<Float, AnimationVector1D> velocityAnimation;
    private final SpringSpec<Float> velocityAnimationSpec;
    private final VelocityTracker velocityTracker;
    private final float visibilityThreshold;

    /* JADX WARN: Multi-variable type inference failed */
    public DampedDragAnimation(CoroutineScope animationScope, float f, ClosedRange<Float> valueRange, float f2, float f3, float f4, Function2<? super DampedDragAnimation, ? super Offset, Unit> onDragStarted, Function1<? super DampedDragAnimation, Unit> onDragStopped, Function3<? super DampedDragAnimation, ? super IntSize, ? super Offset, Unit> onDrag) {
        Intrinsics.checkNotNullParameter(animationScope, "animationScope");
        Intrinsics.checkNotNullParameter(valueRange, "valueRange");
        Intrinsics.checkNotNullParameter(onDragStarted, "onDragStarted");
        Intrinsics.checkNotNullParameter(onDragStopped, "onDragStopped");
        Intrinsics.checkNotNullParameter(onDrag, "onDrag");
        this.animationScope = animationScope;
        this.initialValue = f;
        this.valueRange = valueRange;
        this.visibilityThreshold = f2;
        this.initialScale = f3;
        this.pressedScale = f4;
        this.onDragStarted = onDragStarted;
        this.onDragStopped = onDragStopped;
        this.onDrag = onDrag;
        this.valueAnimationSpec = AnimationSpecKt.spring(1.0f, 1000.0f, Float.valueOf(f2));
        this.velocityAnimationSpec = AnimationSpecKt.spring(0.5f, 300.0f, Float.valueOf(10.0f * f2));
        Float valueOf = Float.valueOf(0.001f);
        this.pressProgressAnimationSpec = AnimationSpecKt.spring(1.0f, 1000.0f, valueOf);
        this.scaleXAnimationSpec = AnimationSpecKt.spring(0.6f, 250.0f, valueOf);
        this.scaleYAnimationSpec = AnimationSpecKt.spring(0.7f, 250.0f, valueOf);
        this.valueAnimation = AnimatableKt.Animatable(f, f2);
        this.velocityAnimation = AnimatableKt.Animatable(0.0f, 5.0f);
        this.pressProgressAnimation = AnimatableKt.Animatable(0.0f, 0.001f);
        this.scaleXAnimation = AnimatableKt.Animatable(f3, 0.001f);
        this.scaleYAnimation = AnimatableKt.Animatable(f3, 0.001f);
        this.mutatorMutex = new MutatorMutex();
        this.velocityTracker = new VelocityTracker();
        this.modifier = SuspendingPointerInputFilterKt.pointerInput(Modifier.INSTANCE, Unit.INSTANCE, new DampedDragAnimation$modifier$1(this));
    }

    public final float getInitialValue() {
        return this.initialValue;
    }

    public final ClosedRange<Float> getValueRange() {
        return this.valueRange;
    }

    public final float getVisibilityThreshold() {
        return this.visibilityThreshold;
    }

    public final float getInitialScale() {
        return this.initialScale;
    }

    public final float getPressedScale() {
        return this.pressedScale;
    }

    public final Function2<DampedDragAnimation, Offset, Unit> getOnDragStarted() {
        return this.onDragStarted;
    }

    public final Function1<DampedDragAnimation, Unit> getOnDragStopped() {
        return this.onDragStopped;
    }

    public final Function3<DampedDragAnimation, IntSize, Offset, Unit> getOnDrag() {
        return this.onDrag;
    }

    public final float getValue() {
        return this.valueAnimation.getValue().floatValue();
    }

    public final float getProgress() {
        return (getValue() - this.valueRange.getStart().floatValue()) / (this.valueRange.getEndInclusive().floatValue() - this.valueRange.getStart().floatValue());
    }

    public final float getTargetValue() {
        return this.valueAnimation.getTargetValue().floatValue();
    }

    public final float getPressProgress() {
        return this.pressProgressAnimation.getValue().floatValue();
    }

    public final float getScaleX() {
        return this.scaleXAnimation.getValue().floatValue();
    }

    public final float getScaleY() {
        return this.scaleYAnimation.getValue().floatValue();
    }

    public final float getVelocity() {
        return this.velocityAnimation.getValue().floatValue();
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final void press() {
        this.velocityTracker.resetTracking();
        BuildersKt__Builders_commonKt.launch$default(this.animationScope, null, null, new DampedDragAnimation$press$1(this, null), 3, null);
    }

    public final void release() {
        BuildersKt__Builders_commonKt.launch$default(this.animationScope, null, null, new DampedDragAnimation$release$1(this, null), 3, null);
    }

    public final void updateValue(float value) {
        BuildersKt__Builders_commonKt.launch$default(this.animationScope, null, null, new DampedDragAnimation$updateValue$1(this, ((Number) RangesKt.coerceIn(Float.valueOf(value), this.valueRange)).floatValue(), null), 3, null);
    }

    public final void animateToValue(float value) {
        BuildersKt__Builders_commonKt.launch$default(this.animationScope, null, null, new DampedDragAnimation$animateToValue$1(this, value, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateVelocity() {
        this.velocityTracker.m6156addPositionUv8p0NA(System.currentTimeMillis(), Offset.m4486constructorimpl((Float.floatToRawIntBits(getValue()) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L)));
        BuildersKt__Builders_commonKt.launch$default(this.animationScope, null, null, new DampedDragAnimation$updateVelocity$1(this, Velocity.m7760getXimpl(this.velocityTracker.m6157calculateVelocity9UxMQ8M()) / (this.valueRange.getEndInclusive().floatValue() - this.valueRange.getStart().floatValue()), null), 3, null);
    }
}
