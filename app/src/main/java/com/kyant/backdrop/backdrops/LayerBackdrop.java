package com.kyant.backdrop.backdrops;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.unit.Density;
import com.kyant.backdrop.InverseLayerScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LayerBackdrop.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B*\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0004\b\t\u0010\nJ9\u0010\u001d\u001a\u00020\u0007*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u00132\u0019\u0010\"\u001a\u0015\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\bH\u0016J\b\u0010$\u001a\u00020\u001cH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR%\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0011R/\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u00138@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/kyant/backdrop/backdrops/LayerBackdrop;", "Lcom/kyant/backdrop/Backdrop;", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "onDraw", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "", "Lkotlin/ExtensionFunctionType;", "<init>", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/jvm/functions/Function1;)V", "getGraphicsLayer", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "getOnDraw$backdrop", "()Lkotlin/jvm/functions/Function1;", "isCoordinatesDependent", "", "()Z", "<set-?>", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layerCoordinates", "getLayerCoordinates$backdrop", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setLayerCoordinates$backdrop", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "layerCoordinates$delegate", "Landroidx/compose/runtime/MutableState;", "inverseLayerScope", "Lcom/kyant/backdrop/InverseLayerScope;", "drawBackdrop", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "density", "Landroidx/compose/ui/unit/Density;", "coordinates", "layerBlock", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "obtainInverseLayerScope", "backdrop"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LayerBackdrop implements com.kyant.backdrop.Backdrop {
    public static final int $stable = 0;
    private final GraphicsLayer graphicsLayer;
    private InverseLayerScope inverseLayerScope;
    private final boolean isCoordinatesDependent;

    /* renamed from: layerCoordinates$delegate, reason: from kotlin metadata */
    private final MutableState layerCoordinates;
    private final Function1<? super ContentDrawScope, Unit> onDraw;

    /* JADX WARN: Multi-variable type inference failed */
    public LayerBackdrop(GraphicsLayer graphicsLayer, Function1<? super ContentDrawScope, Unit> onDraw) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "graphicsLayer");
        Intrinsics.checkNotNullParameter(onDraw, "onDraw");
        this.graphicsLayer = graphicsLayer;
        this.onDraw = onDraw;
        this.isCoordinatesDependent = true;
        this.layerCoordinates = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    public final GraphicsLayer getGraphicsLayer() {
        return this.graphicsLayer;
    }

    public final Function1<? super ContentDrawScope, Unit> getOnDraw$backdrop() {
        return this.onDraw;
    }

// removed @Override
    /* renamed from: isCoordinatesDependent, reason: from getter */
    public boolean getIsCoordinatesDependent() {
        return this.isCoordinatesDependent;
    }

    public final LayoutCoordinates getLayerCoordinates$backdrop() {
        return (LayoutCoordinates) this.layerCoordinates.getValue();
    }

    public final void setLayerCoordinates$backdrop(LayoutCoordinates layoutCoordinates) {
        this.layerCoordinates.setValue(layoutCoordinates);
    }

    @Override // com.kyant.backdrop.Backdrop
    public void drawBackdrop(DrawScope drawScope, Density density, LayoutCoordinates layoutCoordinates, Function1<? super GraphicsLayerScope, Unit> function1) {
        LayoutCoordinates layerCoordinates$backdrop;
        long m4498minusMKHz9U;
        Intrinsics.checkNotNullParameter(drawScope, "<this>");
        Intrinsics.checkNotNullParameter(density, "density");
        if (layoutCoordinates == null || (layerCoordinates$backdrop = getLayerCoordinates$backdrop()) == null) {
            return;
        }
        DrawContext drawContext = drawScope.getDrawContext();
        long mo5234getSizeNHjbRc = drawContext.mo5234getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            DrawTransform transform = drawContext.getTransform();
            if (function1 != null) {
                obtainInverseLayerScope().inverseTransform(transform, density, function1);
            }
            try {
                m4498minusMKHz9U = LayoutCoordinates.m6190localPositionOfS_NoaFU$default(layerCoordinates$backdrop, layoutCoordinates, 0L, false, 6, null);
            } catch (Exception unused) {
                m4498minusMKHz9U = Offset.m4498minusMKHz9U(LayoutCoordinatesKt.positionInWindow(layoutCoordinates), LayoutCoordinatesKt.positionInWindow(layerCoordinates$backdrop));
            }
            transform.translate(-Float.intBitsToFloat((int) (m4498minusMKHz9U >> 32)), -Float.intBitsToFloat((int) (m4498minusMKHz9U & 4294967295L)));
            GraphicsLayerKt.drawLayer(drawScope, this.graphicsLayer);
        } finally {
            drawContext.getCanvas().restore();
            drawContext.mo5235setSizeuvyYCjk(mo5234getSizeNHjbRc);
        }
    }

    private final InverseLayerScope obtainInverseLayerScope() {
        InverseLayerScope inverseLayerScope = this.inverseLayerScope;
        if (inverseLayerScope != null) {
            inverseLayerScope.reset();
            return inverseLayerScope;
        }
        InverseLayerScope inverseLayerScope2 = new InverseLayerScope();
        this.inverseLayerScope = inverseLayerScope2;
        return inverseLayerScope2;
    }
}
