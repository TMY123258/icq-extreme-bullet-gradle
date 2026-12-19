package com.icq.wd.service;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FloatingPanelUi.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class FloatingPanelUiKt$PanelTopBar$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ FloatingPanelView $host;

    FloatingPanelUiKt$PanelTopBar$1$1$1(FloatingPanelView floatingPanelView) {
        this.$host = floatingPanelView;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final FloatingPanelView floatingPanelView = this.$host;
        Function0 function0 = new Function0() { // from class: com.icq.wd.service.FloatingPanelUiKt$PanelTopBar$1$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FloatingPanelUiKt$PanelTopBar$1$1$1.invoke$lambda$0(FloatingPanelView.this);
            }
        };
        final FloatingPanelView floatingPanelView2 = this.$host;
        Function0 function02 = new Function0() { // from class: com.icq.wd.service.FloatingPanelUiKt$PanelTopBar$1$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FloatingPanelUiKt$PanelTopBar$1$1$1.invoke$lambda$1(FloatingPanelView.this);
            }
        };
        final FloatingPanelView floatingPanelView3 = this.$host;
        Object detectDragGestures$default = DragGestureDetectorKt.detectDragGestures$default(pointerInputScope, null, function0, function02, new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$PanelTopBar$1$1$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FloatingPanelUiKt$PanelTopBar$1$1$1.invoke$lambda$2(FloatingPanelView.this, (PointerInputChange) obj, (Offset) obj2);
            }
        }, continuation, 1, null);
        return detectDragGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectDragGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$2(FloatingPanelView floatingPanelView, PointerInputChange change, Offset offset) {
        Intrinsics.checkNotNullParameter(change, "change");
        change.consume();
        floatingPanelView.offsetWindow$app(Float.intBitsToFloat((int) (offset.m4504unboximpl() >> 32)), Float.intBitsToFloat((int) (offset.m4504unboximpl() & 4294967295L)));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(FloatingPanelView floatingPanelView) {
        floatingPanelView.persistWindowPos$app();
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$1(FloatingPanelView floatingPanelView) {
        floatingPanelView.persistWindowPos$app();
        return Unit.INSTANCE;
    }
}
