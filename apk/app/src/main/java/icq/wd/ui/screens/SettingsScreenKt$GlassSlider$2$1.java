package com.icq.wd.ui.screens;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: SettingsScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class SettingsScreenKt$GlassSlider$2$1 implements PointerInputEventHandler {
    final /* synthetic */ State<Function1<Float, Unit>> $changeState;
    final /* synthetic */ State<Function0<Unit>> $finishedState;
    final /* synthetic */ float $padPx;
    final /* synthetic */ State<ClosedFloatingPointRange<Float>> $rangeState;
    final /* synthetic */ MutableFloatState $trackPx$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    SettingsScreenKt$GlassSlider$2$1(State<? extends Function0<Unit>> state, float f, State<? extends ClosedFloatingPointRange<Float>> state2, State<? extends Function1<? super Float, Unit>> state3, MutableFloatState mutableFloatState) {
        this.$finishedState = state;
        this.$padPx = f;
        this.$rangeState = state2;
        this.$changeState = state3;
        this.$trackPx$delegate = mutableFloatState;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final State<Function0<Unit>> state = this.$finishedState;
        final float f = this.$padPx;
        final State<ClosedFloatingPointRange<Float>> state2 = this.$rangeState;
        final State<Function1<Float, Unit>> state3 = this.$changeState;
        final MutableFloatState mutableFloatState = this.$trackPx$delegate;
        Object detectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$GlassSlider$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingsScreenKt$GlassSlider$2$1.invoke$lambda$0(State.this, f, state2, state3, mutableFloatState, (Offset) obj);
            }
        }, continuation, 7, null);
        return detectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectTapGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(State state, float f, State state2, State state3, MutableFloatState mutableFloatState, Offset offset) {
        SettingsScreenKt.GlassSlider_3f6hBDE$setAt(f, state2, state3, mutableFloatState, Float.intBitsToFloat((int) (offset.m4504unboximpl() >> 32)));
        ((Function0) state.getValue()).invoke();
        return Unit.INSTANCE;
    }
}
