package com.kyant.backdrop;

import androidx.autofill.HintConstants;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import com.kyant.backdrop.backdrops.LayerBackdrop;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DrawBackdropModifier.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bå\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b\u0012\u0019\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0019\u0010\u0010\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000b\u0012=\u0010\u0012\u001a9\u0012\u0004\u0012\u00020\u0011\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0002\b\u000b\u0012\u0019\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000b\u0012\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010)\u001a\u00020\u0002H\u0016J\u0010\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u0002H\u0016J\f\u0010,\u001a\u00020\n*\u00020-H\u0016J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101H\u0096\u0002J\b\u00102\u001a\u000203H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R$\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R$\u0010\u0010\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 RH\u0010\u0012\u001a9\u0012\u0004\u0012\u00020\u0011\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R$\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R$\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 ¨\u0006\u0003"}, d2 = {"Lcom/kyant/backdrop/DrawBackdropElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Lcom/kyant/backdrop/DrawBackdropNode;", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "shapeProvider", "Lcom/kyant/backdrop/ShapeProvider;", "effects", "Lkotlin/Function1;", "Lcom/kyant/backdrop/BackdropEffectScope;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "exportedBackdrop", "Lcom/kyant/backdrop/backdrops/LayerBackdrop;", "onDrawBehind", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "onDrawBackdrop", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "drawBackdrop", "onDrawSurface", "onDrawFront", "<init>", "(Lcom/kyant/backdrop/Backdrop;Lcom/kyant/backdrop/ShapeProvider;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/kyant/backdrop/backdrops/LayerBackdrop;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getBackdrop", "()Lcom/kyant/backdrop/Backdrop;", "getShapeProvider", "()Lcom/kyant/backdrop/ShapeProvider;", "getEffects", "()Lkotlin/jvm/functions/Function1;", "getLayerBlock", "getExportedBackdrop", "()Lcom/kyant/backdrop/backdrops/LayerBackdrop;", "getOnDrawBehind", "getOnDrawBackdrop", "()Lkotlin/jvm/functions/Function2;", "getOnDrawSurface", "getOnDrawFront", "create", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "equals", "", "other", "", "hashCode", ""}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class DrawBackdropElement extends ModifierNodeElement<DrawBackdropNode> {
    private final Backdrop backdrop;
    private final Function1<BackdropEffectScope, Unit> effects;
    private final LayerBackdrop exportedBackdrop;
    private final Function1<GraphicsLayerScope, Unit> layerBlock;
    private final Function2<DrawScope, Function1<? super DrawScope, Unit>, Unit> onDrawBackdrop;
    private final Function1<DrawScope, Unit> onDrawBehind;
    private final Function1<DrawScope, Unit> onDrawFront;
    private final Function1<DrawScope, Unit> onDrawSurface;
    private final ShapeProvider shapeProvider;

    public final Backdrop getBackdrop() {
        return this.backdrop;
    }

    public final ShapeProvider getShapeProvider() {
        return this.shapeProvider;
    }

    public final Function1<BackdropEffectScope, Unit> getEffects() {
        return this.effects;
    }

    public final Function1<GraphicsLayerScope, Unit> getLayerBlock() {
        return this.layerBlock;
    }

    public final LayerBackdrop getExportedBackdrop() {
        return this.exportedBackdrop;
    }

    public final Function1<DrawScope, Unit> getOnDrawBehind() {
        return this.onDrawBehind;
    }

    public final Function2<DrawScope, Function1<? super DrawScope, Unit>, Unit> getOnDrawBackdrop() {
        return this.onDrawBackdrop;
    }

    public final Function1<DrawScope, Unit> getOnDrawSurface() {
        return this.onDrawSurface;
    }

    public final Function1<DrawScope, Unit> getOnDrawFront() {
        return this.onDrawFront;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DrawBackdropElement(Backdrop backdrop, ShapeProvider shapeProvider, Function1<? super BackdropEffectScope, Unit> effects, Function1<? super GraphicsLayerScope, Unit> function1, LayerBackdrop layerBackdrop, Function1<? super DrawScope, Unit> function12, Function2<? super DrawScope, ? super Function1<? super DrawScope, Unit>, Unit> onDrawBackdrop, Function1<? super DrawScope, Unit> function13, Function1<? super DrawScope, Unit> function14) {
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(shapeProvider, "shapeProvider");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(onDrawBackdrop, "onDrawBackdrop");
        this.backdrop = backdrop;
        this.shapeProvider = shapeProvider;
        this.effects = effects;
        this.layerBlock = function1;
        this.exportedBackdrop = layerBackdrop;
        this.onDrawBehind = function12;
        this.onDrawBackdrop = onDrawBackdrop;
        this.onDrawSurface = function13;
        this.onDrawFront = function14;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create, reason: avoid collision after fix types in other method */
    public DrawBackdropNode getNode() {
        return new DrawBackdropNode(this.backdrop, this.shapeProvider, this.effects, this.layerBlock, this.exportedBackdrop, this.onDrawBehind, this.onDrawBackdrop, this.onDrawSurface, this.onDrawFront);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(DrawBackdropNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        node.setBackdrop(this.backdrop);
        node.setShapeProvider(this.shapeProvider);
        node.setEffects(this.effects);
        node.setLayerBlock(this.layerBlock);
        node.setExportedBackdrop(this.exportedBackdrop);
        node.setOnDrawBehind(this.onDrawBehind);
        node.setOnDrawBackdrop(this.onDrawBackdrop);
        node.setOnDrawSurface(this.onDrawSurface);
        node.setOnDrawFront(this.onDrawFront);
        node.invalidateDrawCache();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        Intrinsics.checkNotNullParameter(inspectorInfo, "<this>");
        inspectorInfo.setName("drawBackdrop");
        inspectorInfo.getProperties().set("backdrop", this.backdrop);
        inspectorInfo.getProperties().set("shapeProvider", this.shapeProvider);
        inspectorInfo.getProperties().set("effects", this.effects);
        inspectorInfo.getProperties().set("layerBlock", this.layerBlock);
        inspectorInfo.getProperties().set("exportedBackdrop", this.exportedBackdrop);
        inspectorInfo.getProperties().set("onDrawBehind", this.onDrawBehind);
        inspectorInfo.getProperties().set("onDrawBackdrop", this.onDrawBackdrop);
        inspectorInfo.getProperties().set("onDrawSurface", this.onDrawSurface);
        inspectorInfo.getProperties().set("onDrawFront", this.onDrawFront);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawBackdropElement)) {
            return false;
        }
        DrawBackdropElement drawBackdropElement = (DrawBackdropElement) other;
        return Intrinsics.areEqual(this.backdrop, drawBackdropElement.backdrop) && Intrinsics.areEqual(this.shapeProvider, drawBackdropElement.shapeProvider) && Intrinsics.areEqual(this.effects, drawBackdropElement.effects) && Intrinsics.areEqual(this.layerBlock, drawBackdropElement.layerBlock) && Intrinsics.areEqual(this.exportedBackdrop, drawBackdropElement.exportedBackdrop) && Intrinsics.areEqual(this.onDrawBehind, drawBackdropElement.onDrawBehind) && Intrinsics.areEqual(this.onDrawBackdrop, drawBackdropElement.onDrawBackdrop) && Intrinsics.areEqual(this.onDrawSurface, drawBackdropElement.onDrawSurface) && Intrinsics.areEqual(this.onDrawFront, drawBackdropElement.onDrawFront);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
        int hashCode = ((((this.backdrop.hashCode() * 31) + this.shapeProvider.hashCode()) * 31) + this.effects.hashCode()) * 31;
        Function1<GraphicsLayerScope, Unit> function1 = this.layerBlock;
        int hashCode2 = (hashCode + (function1 != null ? function1.hashCode() : 0)) * 31;
        LayerBackdrop layerBackdrop = this.exportedBackdrop;
        int hashCode3 = (hashCode2 + (layerBackdrop != null ? layerBackdrop.hashCode() : 0)) * 31;
        Function1<DrawScope, Unit> function12 = this.onDrawBehind;
        int hashCode4 = (((hashCode3 + (function12 != null ? function12.hashCode() : 0)) * 31) + this.onDrawBackdrop.hashCode()) * 31;
        Function1<DrawScope, Unit> function13 = this.onDrawSurface;
        int hashCode5 = (hashCode4 + (function13 != null ? function13.hashCode() : 0)) * 31;
        Function1<DrawScope, Unit> function14 = this.onDrawFront;
        return hashCode5 + (function14 != null ? function14.hashCode() : 0);
    }
}
