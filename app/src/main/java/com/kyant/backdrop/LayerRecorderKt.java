package com.kyant.backdrop;

import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LayerRecorder.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aJ\u0010\u0000\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000bH\u0000R\u00020\u0002j\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"recordLayer", "", "Landroidx/compose/ui/node/DelegatableNode;", "node", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "layer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "size", "Landroidx/compose/ui/unit/IntSize;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "recordLayer-TdoYBX4", "(Landroidx/compose/ui/node/DelegatableNode;Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/layer/GraphicsLayer;JLkotlin/jvm/functions/Function1;)V", "backdrop"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LayerRecorderKt {
    /* renamed from: recordLayer-TdoYBX4$default, reason: not valid java name */
    public static /* synthetic */ void m8247recordLayerTdoYBX4$default(DelegatableNode delegatableNode, DrawScope drawScope, GraphicsLayer graphicsLayer, long j, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            j = IntSizeKt.m7704toIntSizeuvyYCjk(drawScope.mo5313getSizeNHjbRc());
        }
        m8246recordLayerTdoYBX4(delegatableNode, drawScope, graphicsLayer, j, function1);
    }

    /* renamed from: recordLayer-TdoYBX4, reason: not valid java name */
    public static final void m8246recordLayerTdoYBX4(DelegatableNode node, DrawScope recordLayer, GraphicsLayer layer, long j, final Function1<? super DrawScope, Unit> block) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(recordLayer, "$this$recordLayer");
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(block, "block");
        final Density requireDensity = DelegatableNodeKt.requireDensity(node);
        recordLayer.mo5314recordJVtK1S4(layer, j, new Function1() { // from class: com.kyant.backdrop.LayerRecorderKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LayerRecorderKt.recordLayer_TdoYBX4$lambda$0(Density.this, block, (DrawScope) obj);
            }
        });
    }

    static final Unit recordLayer_TdoYBX4$lambda$0(Density density, Function1 function1, DrawScope record) {
        Intrinsics.checkNotNullParameter(record, "$this$record");
        Density density2 = record.getDrawContext().getDensity();
        record.getDrawContext().setDensity(density);
        try {
            function1.invoke(record);
            record.getDrawContext().setDensity(density2);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            record.getDrawContext().setDensity(density2);
            throw th;
        }
    }
}
