package com.icq.wd.ui.screens;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: SettingsScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class SettingsScreenKt$GlassSlider$3$1 implements PointerInputEventHandler {
    final /* synthetic */ State<Function1<Float, Unit>> $changeState;
    final /* synthetic */ State<Function0<Unit>> $finishedState;
    final /* synthetic */ float $padPx;
    final /* synthetic */ State<ClosedFloatingPointRange<Float>> $rangeState;
    final /* synthetic */ MutableFloatState $trackPx$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    SettingsScreenKt$GlassSlider$3$1(float f, State<? extends ClosedFloatingPointRange<Float>> state, State<? extends Function1<? super Float, Unit>> state2, MutableFloatState mutableFloatState, State<? extends Function0<Unit>> state3) {
        this.$padPx = f;
        this.$rangeState = state;
        this.$changeState = state2;
        this.$trackPx$delegate = mutableFloatState;
        this.$finishedState = state3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final float f = this.$padPx;
        final State<ClosedFloatingPointRange<Float>> state = this.$rangeState;
        final State<Function1<Float, Unit>> state2 = this.$changeState;
        final MutableFloatState mutableFloatState = this.$trackPx$delegate;
        Function1 function1 = new Function1() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$GlassSlider$3$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingsScreenKt$GlassSlider$3$1.invoke$lambda$0(f, state, state2, mutableFloatState, (Offset) obj);
            }
        };
        final State<Function0<Unit>> state3 = this.$finishedState;
        Function0 function0 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$GlassSlider$3$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SettingsScreenKt$GlassSlider$3$1.invoke$lambda$1(State.this);
            }
        };
        final State<Function0<Unit>> state4 = this.$finishedState;
        Function0 function02 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$GlassSlider$3$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SettingsScreenKt$GlassSlider$3$1.invoke$lambda$2(State.this);
            }
        };
        final float f2 = this.$padPx;
        final State<ClosedFloatingPointRange<Float>> state5 = this.$rangeState;
        final State<Function1<Float, Unit>> state6 = this.$changeState;
        final MutableFloatState mutableFloatState2 = this.$trackPx$delegate;
        Object detectDragGestures = DragGestureDetectorKt.detectDragGestures(pointerInputScope, function1, function0, function02, new Function2() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$GlassSlider$3$1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SettingsScreenKt$GlassSlider$3$1.invoke$lambda$3(f2, state5, state6, mutableFloatState2, (PointerInputChange) obj, (Offset) obj2);
            }
        }, continuation);
        return detectDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectDragGestures : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(float f, State state, State state2, MutableFloatState mutableFloatState, Offset offset) {
        SettingsScreenKt.GlassSlider_3f6hBDE$setAt(f, state, state2, mutableFloatState, Float.intBitsToFloat((int) (offset.m4504unboximpl() >> 32)));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$3(float f, State state, State state2, MutableFloatState mutableFloatState, PointerInputChange change, Offset offset) {
        Intrinsics.checkNotNullParameter(change, "change");
        change.consume();
        SettingsScreenKt.GlassSlider_3f6hBDE$setAt(f, state, state2, mutableFloatState, Float.intBitsToFloat((int) (change.getPosition() >> 32)));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$1(State state) {
        ((Function0) state.getValue()).invoke();
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$2(State state) {
        ((Function0) state.getValue()).invoke();
        return Unit.INSTANCE;
    }
}
