package com.kyant.backdrop;

import androidx.autofill.HintConstants;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import com.kyant.backdrop.backdrops.LayerBackdrop;
import com.kyant.backdrop.highlight.Highlight;
import com.kyant.backdrop.highlight.HighlightElement;
import com.kyant.backdrop.shadow.InnerShadow;
import com.kyant.backdrop.shadow.InnerShadowElement;
import com.kyant.backdrop.shadow.Shadow;
import com.kyant.backdrop.shadow.ShadowElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DrawBackdropModifier.kt */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\u001aú\u0001\u0010\u000b\u001a\u00020\f*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00012\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n2\u001b\b\u0002\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u001b\b\u0002\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2?\b\u0002\u0010\u0018\u001a9\u0012\u0004\u0012\u00020\u0007\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0002\b\n2\u001b\b\u0002\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u001b\b\u0002\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n\u001a¶\u0002\u0010\u001b\u001a\u00020\f*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00012\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n2\u0012\b\u0002\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00012\u0012\b\u0002\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00012\u0012\b\u0002\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\u00012\u001b\b\u0002\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u001b\b\u0002\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2?\b\u0002\u0010\u0018\u001a9\u0012\u0004\u0012\u00020\u0007\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0002\b\n2\u001b\b\u0002\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u001b\b\u0002\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"6\u0010\u0005\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0002\b\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"DefaultHighlight", "Lkotlin/Function0;", "Lcom/kyant/backdrop/highlight/Highlight;", "DefaultShadow", "Lcom/kyant/backdrop/shadow/Shadow;", "DefaultOnDrawBackdrop", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "drawPlainBackdrop", "Landroidx/compose/ui/Modifier;", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "shape", "Landroidx/compose/ui/graphics/Shape;", "effects", "Lcom/kyant/backdrop/BackdropEffectScope;", "layerBlock", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "exportedBackdrop", "Lcom/kyant/backdrop/backdrops/LayerBackdrop;", "onDrawBehind", "onDrawBackdrop", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "drawBackdrop", "onDrawSurface", "onDrawFront", "highlight", "shadow", "innerShadow", "Lcom/kyant/backdrop/shadow/InnerShadow;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DrawBackdropModifierKt {
    private static final Function0<Highlight> DefaultHighlight = new Function0() { // from class: com.kyant.backdrop.DrawBackdropModifierKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Highlight highlight;
            highlight = Highlight.INSTANCE.getDefault();
            return highlight;
        }
    };
    private static final Function0<Shadow> DefaultShadow = null;
    private static final Function2<DrawScope, Function1<? super DrawScope, Unit>, Unit> DefaultOnDrawBackdrop = new Function2() { // from class: com.kyant.backdrop.DrawBackdropModifierKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return DrawBackdropModifierKt.DefaultOnDrawBackdrop$lambda$2((DrawScope) obj, (Function1) obj2);
        }
    };

    static final Unit DefaultOnDrawBackdrop$lambda$2(DrawScope drawScope, Function1 it) {
        Intrinsics.checkNotNullParameter(drawScope, "<this>");
        Intrinsics.checkNotNullParameter(it, "it");
        it.invoke(drawScope);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Modifier drawPlainBackdrop$default(Modifier modifier, Backdrop backdrop, Function0 function0, Function1 function1, Function1 function12, LayerBackdrop layerBackdrop, Function1 function13, Function2 function2, Function1 function14, Function1 function15, int i, Object obj) {
        if ((i & 8) != 0) {
            function12 = null;
        }
        if ((i & 16) != 0) {
            layerBackdrop = null;
        }
        if ((i & 32) != 0) {
            function13 = null;
        }
        if ((i & 64) != 0) {
            function2 = DefaultOnDrawBackdrop;
        }
        if ((i & 128) != 0) {
            function14 = null;
        }
        if ((i & 256) != 0) {
            function15 = null;
        }
        return drawPlainBackdrop(modifier, backdrop, function0, function1, function12, layerBackdrop, function13, function2, function14, function15);
    }

    public static final Modifier drawPlainBackdrop(Modifier modifier, Backdrop backdrop, Function0<? extends Shape> shape, Function1<? super BackdropEffectScope, Unit> effects, Function1<? super GraphicsLayerScope, Unit> function1, LayerBackdrop layerBackdrop, Function1<? super DrawScope, Unit> function12, Function2<? super DrawScope, ? super Function1<? super DrawScope, Unit>, Unit> onDrawBackdrop, Function1<? super DrawScope, Unit> function13, Function1<? super DrawScope, Unit> function14) {
        Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(onDrawBackdrop, "onDrawBackdrop");
        ShapeProvider shapeProvider = new ShapeProvider(shape);
        if (function1 != null) {
            companion = GraphicsLayerModifierKt.graphicsLayer(Modifier.INSTANCE, function1);
        } else {
            companion = Modifier.INSTANCE;
        }
        return modifier.then(companion).then(new DrawBackdropElement(backdrop, shapeProvider, effects, function1, layerBackdrop, function12, onDrawBackdrop, function13, function14));
    }

    public static /* synthetic */ Modifier drawBackdrop$default(Modifier modifier, Backdrop backdrop, Function0 function0, Function1 function1, Function0 function02, Function0 function03, Function0 function04, Function1 function12, LayerBackdrop layerBackdrop, Function1 function13, Function2 function2, Function1 function14, Function1 function15, int i, Object obj) {
        Function1 function16;
        Modifier modifier2;
        Backdrop backdrop2;
        Function0 function05;
        Function1 function17;
        Function0 function06 = (i & 8) != 0 ? DefaultHighlight : function02;
        Function0 function07 = (i & 16) != 0 ? DefaultShadow : function03;
        Function0 function08 = (i & 32) != 0 ? null : function04;
        Function1 function18 = (i & 64) != 0 ? null : function12;
        LayerBackdrop layerBackdrop2 = (i & 128) != 0 ? null : layerBackdrop;
        Function1 function19 = (i & 256) != 0 ? null : function13;
        Function2 function22 = (i & 512) != 0 ? DefaultOnDrawBackdrop : function2;
        Function1 function110 = (i & 1024) != 0 ? null : function14;
        if ((i & 2048) != 0) {
            function16 = null;
            backdrop2 = backdrop;
            function05 = function0;
            function17 = function1;
            modifier2 = modifier;
        } else {
            function16 = function15;
            modifier2 = modifier;
            backdrop2 = backdrop;
            function05 = function0;
            function17 = function1;
        }
        return drawBackdrop(modifier2, backdrop2, function05, function17, function06, function07, function08, function18, layerBackdrop2, function19, function22, function110, function16);
    }

    public static final Modifier drawBackdrop(Modifier modifier, Backdrop backdrop, Function0<? extends Shape> shape, Function1<? super BackdropEffectScope, Unit> effects, Function0<Highlight> function0, Function0<Shadow> function02, Function0<InnerShadow> function03, Function1<? super GraphicsLayerScope, Unit> function1, LayerBackdrop layerBackdrop, Function1<? super DrawScope, Unit> function12, Function2<? super DrawScope, ? super Function1<? super DrawScope, Unit>, Unit> onDrawBackdrop, Function1<? super DrawScope, Unit> function13, Function1<? super DrawScope, Unit> function14) {
        Modifier.Companion companion;
        Modifier.Companion companion2;
        Modifier.Companion companion3;
        Modifier.Companion companion4;
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(onDrawBackdrop, "onDrawBackdrop");
        ShapeProvider shapeProvider = new ShapeProvider(shape);
        if (function1 != null) {
            companion = GraphicsLayerModifierKt.graphicsLayer(Modifier.INSTANCE, function1);
        } else {
            companion = Modifier.INSTANCE;
        }
        Modifier then = modifier.then(companion);
        if (function03 != null) {
            companion2 = new InnerShadowElement(shapeProvider, function03);
        } else {
            companion2 = Modifier.INSTANCE;
        }
        Modifier then2 = then.then(companion2);
        if (function02 != null) {
            companion3 = new ShadowElement(shapeProvider, function02);
        } else {
            companion3 = Modifier.INSTANCE;
        }
        Modifier then3 = then2.then(companion3);
        if (function0 != null) {
            companion4 = new HighlightElement(shapeProvider, function0);
        } else {
            companion4 = Modifier.INSTANCE;
        }
        return then3.then(companion4).then(new DrawBackdropElement(backdrop, shapeProvider, effects, function1, layerBackdrop, function12, onDrawBackdrop, function13, function14));
    }
}
