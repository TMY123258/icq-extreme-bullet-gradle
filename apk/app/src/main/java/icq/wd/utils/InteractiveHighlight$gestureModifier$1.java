package com.icq.wd.utils;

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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: InteractiveHighlight.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class InteractiveHighlight$gestureModifier$1 implements PointerInputEventHandler {
    final /* synthetic */ InteractiveHighlight this$0;

    InteractiveHighlight$gestureModifier$1(InteractiveHighlight interactiveHighlight) {
        this.this$0 = interactiveHighlight;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final InteractiveHighlight interactiveHighlight = this.this$0;
        Function1 function1 = new Function1() { // from class: com.icq.wd.utils.InteractiveHighlight$gestureModifier$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InteractiveHighlight$gestureModifier$1.invoke$lambda$0(InteractiveHighlight.this, (PointerInputChange) obj);
            }
        };
        final InteractiveHighlight interactiveHighlight2 = this.this$0;
        Function1 function12 = new Function1() { // from class: com.icq.wd.utils.InteractiveHighlight$gestureModifier$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InteractiveHighlight$gestureModifier$1.invoke$lambda$1(InteractiveHighlight.this, (PointerInputChange) obj);
            }
        };
        final InteractiveHighlight interactiveHighlight3 = this.this$0;
        Function0 function0 = new Function0() { // from class: com.icq.wd.utils.InteractiveHighlight$gestureModifier$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InteractiveHighlight$gestureModifier$1.invoke$lambda$2(InteractiveHighlight.this);
            }
        };
        final InteractiveHighlight interactiveHighlight4 = this.this$0;
        Object inspectDragGestures = DragGestureInspectorKt.inspectDragGestures(pointerInputScope, function1, function12, function0, new Function2() { // from class: com.icq.wd.utils.InteractiveHighlight$gestureModifier$1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InteractiveHighlight$gestureModifier$1.invoke$lambda$3(InteractiveHighlight.this, (PointerInputChange) obj, (Offset) obj2);
            }
        }, continuation);
        return inspectDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? inspectDragGestures : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(InteractiveHighlight interactiveHighlight, PointerInputChange down) {
        Intrinsics.checkNotNullParameter(down, "down");
        interactiveHighlight.startPosition = down.getPosition();
        BuildersKt__Builders_commonKt.launch$default(interactiveHighlight.getAnimationScope(), null, null, new InteractiveHighlight$gestureModifier$1$1$1(interactiveHighlight, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$1(InteractiveHighlight interactiveHighlight, PointerInputChange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(interactiveHighlight.getAnimationScope(), null, null, new InteractiveHighlight$gestureModifier$1$2$1(interactiveHighlight, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$2(InteractiveHighlight interactiveHighlight) {
        BuildersKt__Builders_commonKt.launch$default(interactiveHighlight.getAnimationScope(), null, null, new InteractiveHighlight$gestureModifier$1$3$1(interactiveHighlight, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$3(InteractiveHighlight interactiveHighlight, PointerInputChange change, Offset offset) {
        Intrinsics.checkNotNullParameter(change, "change");
        BuildersKt__Builders_commonKt.launch$default(interactiveHighlight.getAnimationScope(), null, null, new InteractiveHighlight$gestureModifier$1$4$1(interactiveHighlight, change, null), 3, null);
        return Unit.INSTANCE;
    }
}
