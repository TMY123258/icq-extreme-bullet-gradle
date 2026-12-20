package com.kyant.backdrop.backdrops;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LayerBackdrop.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0019\b\u0002\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0002\u0010\n\"\u001f\u0010\u0000\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"DefaultOnDraw", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "", "Lkotlin/ExtensionFunctionType;", "rememberLayerBackdrop", "Lcom/kyant/backdrop/backdrops/LayerBackdrop;", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "onDraw", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Lcom/kyant/backdrop/backdrops/LayerBackdrop;", "backdrop"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LayerBackdropKt {
    private static final Function1<ContentDrawScope, Unit> DefaultOnDraw = new Function1() { // from class: com.kyant.backdrop.backdrops.LayerBackdropKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return LayerBackdropKt.DefaultOnDraw$lambda$0((ContentDrawScope) obj);
        }
    };

    static final Unit DefaultOnDraw$lambda$0(ContentDrawScope contentDrawScope) {
        Intrinsics.checkNotNullParameter(contentDrawScope, "<this>");
        contentDrawScope.drawContent();
        return Unit.INSTANCE;
    }

    public static final LayerBackdrop rememberLayerBackdrop(GraphicsLayer graphicsLayer, Function1<? super ContentDrawScope, Unit> function1, Composer composer, int i, int i2) {
        ComposerKt.sourceInformationMarkerStart(composer, -1372206860, "C(rememberLayerBackdrop)N(graphicsLayer,onDraw)25@1063L23,28@1174L84:LayerBackdrop.kt#3v2h7d");
        if ((i2 & 1) != 0) {
            graphicsLayer = GraphicsLayerScopeKt.rememberGraphicsLayer(composer, 0);
        }
        if ((i2 & 2) != 0) {
            function1 = DefaultOnDraw;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1372206860, i, -1, "com.kyant.backdrop.backdrops.rememberLayerBackdrop (LayerBackdrop.kt:27)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -135826584, "CC(remember):LayerBackdrop.kt#9igjgp");
        boolean z = ((((i & 14) ^ 6) > 4 && composer.changed(graphicsLayer)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && composer.changed(function1)) || (i & 48) == 32);
        Object rememberedValue = composer.rememberedValue();
        if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new LayerBackdrop(graphicsLayer, function1);
            composer.updateRememberedValue(rememberedValue);
        }
        LayerBackdrop layerBackdrop = (LayerBackdrop) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return layerBackdrop;
    }
}
