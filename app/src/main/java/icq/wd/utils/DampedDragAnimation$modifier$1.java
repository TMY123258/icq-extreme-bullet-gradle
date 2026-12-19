package com.icq.wd.utils;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DampedDragAnimation.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class DampedDragAnimation$modifier$1 implements PointerInputEventHandler {
    final /* synthetic */ DampedDragAnimation this$0;

    DampedDragAnimation$modifier$1(DampedDragAnimation dampedDragAnimation) {
        this.this$0 = dampedDragAnimation;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final DampedDragAnimation dampedDragAnimation = this.this$0;
        Function1 function1 = new Function1() { // from class: com.icq.wd.utils.DampedDragAnimation$modifier$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DampedDragAnimation$modifier$1.invoke$lambda$0(DampedDragAnimation.this, (PointerInputChange) obj);
            }
        };
        final DampedDragAnimation dampedDragAnimation2 = this.this$0;
        Function1 function12 = new Function1() { // from class: com.icq.wd.utils.DampedDragAnimation$modifier$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DampedDragAnimation$modifier$1.invoke$lambda$1(DampedDragAnimation.this, (PointerInputChange) obj);
            }
        };
        final DampedDragAnimation dampedDragAnimation3 = this.this$0;
        Function0 function0 = new Function0() { // from class: com.icq.wd.utils.DampedDragAnimation$modifier$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DampedDragAnimation$modifier$1.invoke$lambda$2(DampedDragAnimation.this);
            }
        };
        final DampedDragAnimation dampedDragAnimation4 = this.this$0;
        Object inspectDragGestures = DragGestureInspectorKt.inspectDragGestures(pointerInputScope, function1, function12, function0, new Function2() { // from class: com.icq.wd.utils.DampedDragAnimation$modifier$1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DampedDragAnimation$modifier$1.invoke$lambda$3(DampedDragAnimation.this, pointerInputScope, (PointerInputChange) obj, (Offset) obj2);
            }
        }, continuation);
        return inspectDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? inspectDragGestures : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(DampedDragAnimation dampedDragAnimation, PointerInputChange down) {
        Intrinsics.checkNotNullParameter(down, "down");
        dampedDragAnimation.getOnDragStarted().invoke(dampedDragAnimation, Offset.m4483boximpl(down.getPosition()));
        dampedDragAnimation.press();
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$1(DampedDragAnimation dampedDragAnimation, PointerInputChange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        dampedDragAnimation.getOnDragStopped().invoke(dampedDragAnimation);
        dampedDragAnimation.release();
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$2(DampedDragAnimation dampedDragAnimation) {
        dampedDragAnimation.getOnDragStopped().invoke(dampedDragAnimation);
        dampedDragAnimation.release();
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$3(DampedDragAnimation dampedDragAnimation, PointerInputScope pointerInputScope, PointerInputChange change, Offset offset) {
        Intrinsics.checkNotNullParameter(change, "change");
        dampedDragAnimation.getOnDrag().invoke(dampedDragAnimation, IntSize.m7685boximpl(pointerInputScope.getBoundsSize()), offset);
        return Unit.INSTANCE;
    }
}
