package com.icq.wd.service;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.icq.wd.data.SchemeItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: FloatingPanelPages.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class FloatingPanelPagesKt$SchemeCard$1$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ FloatingPanelView $host;
    final /* synthetic */ SchemeItem $scheme;

    FloatingPanelPagesKt$SchemeCard$1$1$1$1(FloatingPanelView floatingPanelView, SchemeItem schemeItem) {
        this.$host = floatingPanelView;
        this.$scheme = schemeItem;
    }

    static final Unit invoke$lambda$0(FloatingPanelView floatingPanelView, SchemeItem schemeItem, Offset offset) {
        floatingPanelView.setDefaultScheme(schemeItem.getId());
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final FloatingPanelView floatingPanelView = this.$host;
        final SchemeItem schemeItem = this.$scheme;
        Object detectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, new Function1() { // from class: com.icq.wd.service.FloatingPanelPagesKt$SchemeCard$1$1$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingPanelPagesKt$SchemeCard$1$1$1$1.invoke$lambda$0(FloatingPanelView.this, schemeItem, (Offset) obj);
            }
        }, null, null, continuation, 13, null);
        return detectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectTapGestures$default : Unit.INSTANCE;
    }
}
