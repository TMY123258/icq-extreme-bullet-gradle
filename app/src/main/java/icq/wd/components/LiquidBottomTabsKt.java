package com.icq.wd.components;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.EasingFunctionsKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.DrawBackdropModifierKt;
import com.kyant.backdrop.backdrops.CombinedBackdropKt;
import com.kyant.backdrop.backdrops.LayerBackdrop;
import com.kyant.backdrop.backdrops.LayerBackdropModifierKt;
import com.kyant.backdrop.effects.BlurKt;
import com.kyant.backdrop.effects.ColorFilterKt;
import com.kyant.backdrop.effects.LensKt;
import com.kyant.backdrop.highlight.Highlight;
import com.kyant.backdrop.shadow.InnerShadow;
import com.kyant.backdrop.shadow.Shadow;
import com.kyant.shapes.Capsule;
import com.icq.wd.utils.DampedDragAnimation;
import com.icq.wd.utils.InteractiveHighlight;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LiquidBottomTabs.kt */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001av\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032!\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u000e2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0004X\u008a\u008e\u0002"}, d2 = {"LiquidBottomTabs", "", "selectedTabIndex", "Lkotlin/Function0;", "", "onTabSelected", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "index", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "tabsCount", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/kyant/backdrop/Backdrop;ILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "app", "panelOffset", "", "currentIndex"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LiquidBottomTabsKt {
    static final Unit LiquidBottomTabs$lambda$59(Function0 function0, Function1 function1, Backdrop backdrop, int i, Modifier modifier, Function3 function3, int i2, int i3, Composer composer, int i4) {
        LiquidBottomTabs(function0, function1, backdrop, i, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LiquidBottomTabs(final kotlin.jvm.functions.Function0<java.lang.Integer> r25, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r26, final com.kyant.backdrop.Backdrop r27, final int r28, androidx.compose.ui.Modifier r29, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.Composer r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit LiquidBottomTabs$lambda$58(Function0 function0, Function1 function1, final Backdrop backdrop, final long j, final Function3 function3, final LayerBackdrop layerBackdrop, final boolean z, final int i, final long j2, final BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i2) {
        int i3;
        float f;
        final boolean z2;
        float f2;
        int i4;
        Object dampedDragAnimation;
        CoroutineScope coroutineScope;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C79@3131L7,84@3291L27,85@3346L306,94@3695L7,95@3755L24,96@3808L88,99@3931L1324,130@5297L160,130@5264L193,136@5502L251,136@5466L287,145@5790L480,160@6337L66,165@6504L13,166@6549L160,171@6744L262,177@7044L28,158@6280L1060,188@7423L81,191@7515L1493,187@7350L1658,231@9120L240,239@9535L48,240@9613L13,241@9658L315,249@10007L161,253@10199L145,257@10380L259,264@10674L385,271@11097L409,228@9018L2594:LiquidBottomTabs.kt#h1kcak");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1958885959, i3, -1, "com.icq.wd.components.LiquidBottomTabs.<anonymous> (LiquidBottomTabs.kt:79)");
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Density density = (Density) consume;
            float f3 = i;
            final float m7475getMaxWidthimpl = (Constraints.m7475getMaxWidthimpl(BoxWithConstraints.mo712getConstraintsmsEJaDk()) - density.mo405toPx0680j_4(Dp.m7522constructorimpl(8.0f))) / f3;
            ComposerKt.sourceInformationMarkerStart(composer, -1293724620, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            final Animatable animatable = (Animatable) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293722581, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changed = composer.changed(density);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$4$lambda$3(Animatable.this, BoxWithConstraints, density));
                    }
                });
                composer.updateRememberedValue(rememberedValue2);
            }
            final State state = (State) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = composer.consume(localLayoutDirection);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (consume2 == LayoutDirection.Ltr) {
                f = f3;
                z2 = true;
            } else {
                f = f3;
                z2 = false;
            }
            ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composer, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
                composer.updateRememberedValue(rememberedValue3);
            }
            final CoroutineScope coroutineScope2 = (CoroutineScope) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293708015, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changed2 = composer.changed(function0);
            Object rememberedValue4 = composer.rememberedValue();
            if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotIntStateKt.mutableIntStateOf(((Number) function0.invoke()).intValue());
                composer.updateRememberedValue(rememberedValue4);
            }
            final MutableIntState mutableIntState = (MutableIntState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293702843, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changed3 = composer.changed(coroutineScope2);
            Object rememberedValue5 = composer.rememberedValue();
            if (changed3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                float intValue = ((Number) function0.invoke()).intValue();
                float f4 = f;
                ClosedFloatingPointRange<Float> rangeTo = RangesKt.rangeTo(0.0f, i - 1);
                Function2 function2 = new Function2() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$12$lambda$9((DampedDragAnimation) obj, (Offset) obj2);
                    }
                };
                Function1 function12 = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$12$lambda$10(i, coroutineScope2, mutableIntState, animatable, (DampedDragAnimation) obj);
                    }
                };
                f2 = f4;
                i4 = 0;
                dampedDragAnimation = new DampedDragAnimation(coroutineScope2, intValue, rangeTo, 0.001f, 1.0f, 1.3928572f, function2, function12, new Function3() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$12$lambda$11(m7475getMaxWidthimpl, z2, i, coroutineScope2, animatable, (DampedDragAnimation) obj, (IntSize) obj2, (Offset) obj3);
                    }
                });
                coroutineScope = coroutineScope2;
                composer.updateRememberedValue(dampedDragAnimation);
            } else {
                f2 = f;
                dampedDragAnimation = rememberedValue5;
                coroutineScope = coroutineScope2;
                i4 = 0;
            }
            final DampedDragAnimation dampedDragAnimation2 = (DampedDragAnimation) dampedDragAnimation;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293660295, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changed4 = composer.changed(function0) | composer.changed(mutableIntState);
            Object rememberedValue6 = composer.rememberedValue();
            if (changed4 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = (Function2) new LiquidBottomTabsKt$LiquidBottomTabs$1$1$1(function0, mutableIntState, null);
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(function0, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, composer, i4);
            ComposerKt.sourceInformationMarkerStart(composer, -1293653644, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changed5 = composer.changed(mutableIntState) | composer.changedInstance(dampedDragAnimation2) | composer.changed(function1);
            Object rememberedValue7 = composer.rememberedValue();
            if (changed5 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = (Function2) new LiquidBottomTabsKt$LiquidBottomTabs$1$2$1(mutableIntState, dampedDragAnimation2, function1, null);
                composer.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(dampedDragAnimation2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, composer, i4);
            ComposerKt.sourceInformationMarkerStart(composer, -1293644199, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changed6 = composer.changed(coroutineScope);
            Object rememberedValue8 = composer.rememberedValue();
            if (changed6 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new InteractiveHighlight(coroutineScope, new Function2() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$16$lambda$15(z2, dampedDragAnimation2, m7475getMaxWidthimpl, state, (Size) obj, (Offset) obj2);
                    }
                });
                composer.updateRememberedValue(rememberedValue8);
            }
            final InteractiveHighlight interactiveHighlight = (InteractiveHighlight) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1293627109, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changed7 = composer.changed(state);
            Object rememberedValue9 = composer.rememberedValue();
            if (changed7 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$18$lambda$17(State.this, (GraphicsLayerScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier graphicsLayer = GraphicsLayerModifierKt.graphicsLayer(companion, (Function1) rememberedValue9);
            ComposerKt.sourceInformationMarkerStart(composer, -1293621818, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            Object rememberedValue10 = composer.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function0() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$20$lambda$19();
                    }
                };
                composer.updateRememberedValue(rememberedValue10);
            }
            Function0 function02 = (Function0) rememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293620231, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            Object rememberedValue11 = composer.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$22$lambda$21((BackdropEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue11);
            }
            Function1 function13 = (Function1) rememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293613889, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(dampedDragAnimation2);
            Object rememberedValue12 = composer.rememberedValue();
            if (changedInstance || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$24$lambda$23(DampedDragAnimation.this, (GraphicsLayerScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            Function1 function14 = (Function1) rememberedValue12;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293604523, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changed8 = composer.changed(j);
            Object rememberedValue13 = composer.rememberedValue();
            if (changed8 || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$26$lambda$25(j, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m818padding3ABfNKs = PaddingKt.m818padding3ABfNKs(SizeKt.fillMaxWidth$default(SizeKt.m850height3ABfNKs(DrawBackdropModifierKt.drawBackdrop$default(graphicsLayer, backdrop, function02, function13, null, null, null, function14, null, null, null, (Function1) rememberedValue13, null, 3000, null).then(interactiveHighlight.getModifier()), Dp.m7522constructorimpl(64.0f)), 0.0f, 1, null), Dp.m7522constructorimpl(4.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, i4));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m818padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m4009constructorimpl = Updater.m4009constructorimpl(composer);
            Updater.m4017setimpl(m4009constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            function3.invoke(RowScopeInstance.INSTANCE, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ProvidableCompositionLocal<Function0<Float>> localLiquidBottomTabScale = LiquidBottomTabKt.getLocalLiquidBottomTabScale();
            ComposerKt.sourceInformationMarkerStart(composer, -1293592342, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(dampedDragAnimation2);
            Object rememberedValue14 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                rememberedValue14 = new Function0() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float lerp;
                        lerp = MathHelpersKt.lerp(1.0f, 1.2f, DampedDragAnimation.this.getPressProgress());
                        return Float.valueOf(lerp);
                    }
                };
                composer.updateRememberedValue(rememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            float f5 = f2;
            CompositionLocalKt.CompositionLocalProvider(localLiquidBottomTabScale.provides((Function0) rememberedValue14), ComposableLambdaKt.rememberComposableLambda(1698400889, true, new Function2() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$41(LayerBackdrop.this, state, backdrop, dampedDragAnimation2, j, interactiveHighlight, j2, function3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7522constructorimpl(4.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1293537879, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changed9 = composer.changed(z2) | composer.changedInstance(dampedDragAnimation2) | composer.changed(m7475getMaxWidthimpl) | composer.changed(state);
            Object rememberedValue15 = composer.rememberedValue();
            if (changed9 || rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                rememberedValue15 = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$43$lambda$42(z2, dampedDragAnimation2, m7475getMaxWidthimpl, state, (GraphicsLayerScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue15);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier then = GraphicsLayerModifierKt.graphicsLayer(m820paddingVpY3zN4$default, (Function1) rememberedValue15).then(interactiveHighlight.getGestureModifier()).then(dampedDragAnimation2.getModifier());
            Backdrop rememberCombinedBackdrop = CombinedBackdropKt.rememberCombinedBackdrop(backdrop, layerBackdrop, composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1293522330, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            Object rememberedValue16 = composer.rememberedValue();
            if (rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                rememberedValue16 = new Function0() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$45$lambda$44();
                    }
                };
                composer.updateRememberedValue(rememberedValue16);
            }
            Function0 function03 = (Function0) rememberedValue16;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293520588, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(dampedDragAnimation2);
            Object rememberedValue17 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                rememberedValue17 = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$47$lambda$46(DampedDragAnimation.this, (BackdropEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue17);
            }
            Function1 function15 = (Function1) rememberedValue17;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293509574, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(dampedDragAnimation2);
            Object rememberedValue18 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                rememberedValue18 = new Function0() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Highlight m8250copyi1RSzL4$default;
                        m8250copyi1RSzL4$default = Highlight.m8250copyi1RSzL4$default(Highlight.INSTANCE.getDefault(), 0.0f, 0.0f, DampedDragAnimation.this.getPressProgress(), null, 11, null);
                        return m8250copyi1RSzL4$default;
                    }
                };
                composer.updateRememberedValue(rememberedValue18);
            }
            Function0 function04 = (Function0) rememberedValue18;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293503446, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changedInstance5 = composer.changedInstance(dampedDragAnimation2);
            Object rememberedValue19 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue19 == Composer.INSTANCE.getEmpty()) {
                rememberedValue19 = new Function0() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$51$lambda$50(DampedDragAnimation.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue19);
            }
            Function0 function05 = (Function0) rememberedValue19;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293497540, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changedInstance6 = composer.changedInstance(dampedDragAnimation2);
            Object rememberedValue20 = composer.rememberedValue();
            if (changedInstance6 || rememberedValue20 == Composer.INSTANCE.getEmpty()) {
                rememberedValue20 = new Function0() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$53$lambda$52(DampedDragAnimation.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue20);
            }
            Function0 function06 = (Function0) rememberedValue20;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293488006, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changedInstance7 = composer.changedInstance(dampedDragAnimation2);
            Object rememberedValue21 = composer.rememberedValue();
            if (changedInstance7 || rememberedValue21 == Composer.INSTANCE.getEmpty()) {
                rememberedValue21 = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$55$lambda$54(DampedDragAnimation.this, (GraphicsLayerScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue21);
            }
            Function1 function16 = (Function1) rememberedValue21;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1293474446, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changedInstance8 = composer.changedInstance(dampedDragAnimation2) | composer.changed(z);
            Object rememberedValue22 = composer.rememberedValue();
            if (changedInstance8 || rememberedValue22 == Composer.INSTANCE.getEmpty()) {
                rememberedValue22 = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$57$lambda$56(DampedDragAnimation.this, z, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue22);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BoxKt.Box(SizeKt.fillMaxWidth(SizeKt.m850height3ABfNKs(DrawBackdropModifierKt.drawBackdrop$default(then, rememberCombinedBackdrop, function03, function15, function04, function05, function06, function16, null, null, null, (Function1) rememberedValue22, null, 2944, null), Dp.m7522constructorimpl(56.0f)), 1.0f / f5), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final float LiquidBottomTabs$lambda$58$lambda$4$lambda$3(Animatable animatable, BoxWithConstraintsScope boxWithConstraintsScope, Density density) {
        float floatValue = ((Number) animatable.getValue()).floatValue() / Constraints.m7475getMaxWidthimpl(boxWithConstraintsScope.mo712getConstraintsmsEJaDk());
        if (floatValue < -1.0f) {
            floatValue = -1.0f;
        }
        if (floatValue > 1.0f) {
            floatValue = 1.0f;
        }
        return density.mo405toPx0680j_4(Dp.m7522constructorimpl(4.0f)) * Math.signum(floatValue) * EasingFunctionsKt.getEaseOut().transform(Math.abs(floatValue));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int LiquidBottomTabs$lambda$58$lambda$7(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$12$lambda$9(DampedDragAnimation DampedDragAnimation, Offset offset) {
        Intrinsics.checkNotNullParameter(DampedDragAnimation, "$this$DampedDragAnimation");
        return Unit.INSTANCE;
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$12$lambda$10(int i, CoroutineScope coroutineScope, MutableIntState mutableIntState, Animatable animatable, DampedDragAnimation DampedDragAnimation) {
        Intrinsics.checkNotNullParameter(DampedDragAnimation, "$this$DampedDragAnimation");
        int round = Math.round(DampedDragAnimation.getTargetValue());
        int i2 = i - 1;
        if (round < 0) {
            round = 0;
        }
        if (round <= i2) {
            i2 = round;
        }
        mutableIntState.setIntValue(i2);
        DampedDragAnimation.animateToValue(i2);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LiquidBottomTabsKt$LiquidBottomTabs$1$dampedDragAnimation$1$2$1(animatable, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$12$lambda$11(float f, boolean z, int i, CoroutineScope coroutineScope, Animatable animatable, DampedDragAnimation DampedDragAnimation, IntSize intSize, Offset offset) {
        Intrinsics.checkNotNullParameter(DampedDragAnimation, "$this$DampedDragAnimation");
        float targetValue = DampedDragAnimation.getTargetValue() + ((Float.intBitsToFloat((int) (offset.m4504unboximpl() >> 32)) / f) * (z ? 1.0f : -1.0f));
        float f2 = i - 1;
        if (targetValue < 0.0f) {
            targetValue = 0.0f;
        }
        if (targetValue <= f2) {
            f2 = targetValue;
        }
        DampedDragAnimation.updateValue(f2);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LiquidBottomTabsKt$LiquidBottomTabs$1$dampedDragAnimation$1$3$1(animatable, offset, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Offset LiquidBottomTabs$lambda$58$lambda$16$lambda$15(boolean z, DampedDragAnimation dampedDragAnimation, float f, State state, Size size, Offset offset) {
        float intBitsToFloat;
        float LiquidBottomTabs$lambda$58$lambda$5;
        if (z) {
            intBitsToFloat = (dampedDragAnimation.getValue() + 0.5f) * f;
            LiquidBottomTabs$lambda$58$lambda$5 = LiquidBottomTabs$lambda$58$lambda$5(state);
        } else {
            intBitsToFloat = Float.intBitsToFloat((int) (size.m4568unboximpl() >> 32)) - ((dampedDragAnimation.getValue() + 0.5f) * f);
            LiquidBottomTabs$lambda$58$lambda$5 = LiquidBottomTabs$lambda$58$lambda$5(state);
        }
        float f2 = intBitsToFloat + LiquidBottomTabs$lambda$58$lambda$5;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (size.m4568unboximpl() & 4294967295L)) / 2.0f;
        return Offset.m4483boximpl(Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32)));
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$18$lambda$17(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setTranslationX(LiquidBottomTabs$lambda$58$lambda$5(state));
        return Unit.INSTANCE;
    }

    static final Shape LiquidBottomTabs$lambda$58$lambda$20$lambda$19() {
        return new Capsule(null, 1, null);
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$22$lambda$21(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        ColorFilterKt.vibrancy(drawBackdrop);
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(8.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(24.0f)), drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(24.0f)), false, false, 12, null);
        return Unit.INSTANCE;
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$24$lambda$23(DampedDragAnimation dampedDragAnimation, GraphicsLayerScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        float lerp = MathHelpersKt.lerp(1.0f, (drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(16.0f)) / Float.intBitsToFloat((int) (drawBackdrop.getSize() >> 32))) + 1.0f, dampedDragAnimation.getPressProgress());
        drawBackdrop.setScaleX(lerp);
        drawBackdrop.setScaleY(lerp);
        return Unit.INSTANCE;
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$26$lambda$25(long j, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$41(LayerBackdrop layerBackdrop, final State state, Backdrop backdrop, final DampedDragAnimation dampedDragAnimation, final long j, InteractiveHighlight interactiveHighlight, long j2, Function3 function3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C194@7601L2,197@7719L74,202@7906L13,203@7955L369,212@8362L173,216@8577L28,192@7529L1469:LiquidBottomTabs.kt#h1kcak");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1698400889, i, -1, "com.icq.wd.components.LiquidBottomTabs.<anonymous>.<anonymous> (LiquidBottomTabs.kt:192)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 75684603, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$41$lambda$30$lambda$29((SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier layerBackdrop2 = LayerBackdropModifierKt.layerBackdrop(AlphaKt.alpha(SemanticsModifierKt.clearAndSetSemantics(companion, (Function1) rememberedValue), 0.0f), layerBackdrop);
            ComposerKt.sourceInformationMarkerStart(composer, 75688451, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changed = composer.changed(state);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$41$lambda$32$lambda$31(State.this, (GraphicsLayerScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier graphicsLayer = GraphicsLayerModifierKt.graphicsLayer(layerBackdrop2, (Function1) rememberedValue2);
            ComposerKt.sourceInformationMarkerStart(composer, 75694374, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$41$lambda$34$lambda$33();
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function0 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 75696298, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(dampedDragAnimation);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$41$lambda$36$lambda$35(DampedDragAnimation.this, (BackdropEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function1 function1 = (Function1) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 75709126, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(dampedDragAnimation);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Highlight m8250copyi1RSzL4$default;
                        m8250copyi1RSzL4$default = Highlight.m8250copyi1RSzL4$default(Highlight.INSTANCE.getDefault(), 0.0f, 0.0f, DampedDragAnimation.this.getPressProgress(), null, 11, null);
                        return m8250copyi1RSzL4$default;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function0 function02 = (Function0) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 75715861, "CC(remember):LiquidBottomTabs.kt#9igjgp");
            boolean changed2 = composer.changed(j);
            Object rememberedValue6 = composer.rememberedValue();
            if (changed2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.icq.wd.components.LiquidBottomTabsKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiquidBottomTabsKt.LiquidBottomTabs$lambda$58$lambda$41$lambda$40$lambda$39(j, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m4904graphicsLayer_6ThJ44$default = GraphicsLayerModifierKt.m4904graphicsLayer_6ThJ44$default(PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m850height3ABfNKs(DrawBackdropModifierKt.drawBackdrop$default(graphicsLayer, backdrop, function0, function1, function02, null, null, null, null, null, null, (Function1) rememberedValue6, null, 3056, null).then(interactiveHighlight.getModifier()), Dp.m7522constructorimpl(56.0f)), 0.0f, 1, null), Dp.m7522constructorimpl(4.0f), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, ColorFilter.Companion.m4780tintxETnrds$default(ColorFilter.INSTANCE, j2, 0, 2, null), 262143, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m4904graphicsLayer_6ThJ44$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m4009constructorimpl = Updater.m4009constructorimpl(composer);
            Updater.m4017setimpl(m4009constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            function3.invoke(RowScopeInstance.INSTANCE, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$41$lambda$30$lambda$29(SemanticsPropertyReceiver clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$41$lambda$32$lambda$31(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setTranslationX(LiquidBottomTabs$lambda$58$lambda$5(state));
        return Unit.INSTANCE;
    }

    static final Shape LiquidBottomTabs$lambda$58$lambda$41$lambda$34$lambda$33() {
        return new Capsule(null, 1, null);
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$41$lambda$36$lambda$35(DampedDragAnimation dampedDragAnimation, BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        float pressProgress = dampedDragAnimation.getPressProgress();
        ColorFilterKt.vibrancy(drawBackdrop);
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(8.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(24.0f)) * pressProgress, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(24.0f)) * pressProgress, false, false, 12, null);
        return Unit.INSTANCE;
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$41$lambda$40$lambda$39(long j, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$43$lambda$42(boolean z, DampedDragAnimation dampedDragAnimation, float f, State state, GraphicsLayerScope graphicsLayer) {
        float intBitsToFloat;
        float LiquidBottomTabs$lambda$58$lambda$5;
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        if (z) {
            intBitsToFloat = dampedDragAnimation.getValue() * f;
            LiquidBottomTabs$lambda$58$lambda$5 = LiquidBottomTabs$lambda$58$lambda$5(state);
        } else {
            intBitsToFloat = Float.intBitsToFloat((int) (graphicsLayer.getSize() >> 32)) - ((dampedDragAnimation.getValue() + 1.0f) * f);
            LiquidBottomTabs$lambda$58$lambda$5 = LiquidBottomTabs$lambda$58$lambda$5(state);
        }
        graphicsLayer.setTranslationX(intBitsToFloat + LiquidBottomTabs$lambda$58$lambda$5);
        return Unit.INSTANCE;
    }

    static final Shape LiquidBottomTabs$lambda$58$lambda$45$lambda$44() {
        return new Capsule(null, 1, null);
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$47$lambda$46(DampedDragAnimation dampedDragAnimation, BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        float pressProgress = dampedDragAnimation.getPressProgress();
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(10.0f)) * pressProgress, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(14.0f)) * pressProgress, false, true, 4, null);
        return Unit.INSTANCE;
    }

    static final Shadow LiquidBottomTabs$lambda$58$lambda$51$lambda$50(DampedDragAnimation dampedDragAnimation) {
        return new Shadow(0.0f, 0L, 0L, dampedDragAnimation.getPressProgress(), 0, 23, null);
    }

    static final InnerShadow LiquidBottomTabs$lambda$58$lambda$53$lambda$52(DampedDragAnimation dampedDragAnimation) {
        float pressProgress = dampedDragAnimation.getPressProgress();
        return new InnerShadow(Dp.m7522constructorimpl(Dp.m7522constructorimpl(8.0f) * pressProgress), 0L, 0L, pressProgress, 0, 22, null);
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$55$lambda$54(DampedDragAnimation dampedDragAnimation, GraphicsLayerScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        drawBackdrop.setScaleX(dampedDragAnimation.getScaleX());
        drawBackdrop.setScaleY(dampedDragAnimation.getScaleY());
        float velocity = dampedDragAnimation.getVelocity() / 10.0f;
        float scaleX = drawBackdrop.getScaleX();
        float f = 0.75f * velocity;
        if (f < -0.2f) {
            f = -0.2f;
        }
        if (f > 0.2f) {
            f = 0.2f;
        }
        drawBackdrop.setScaleX(scaleX / (1.0f - f));
        float scaleY = drawBackdrop.getScaleY();
        float f2 = velocity * 0.25f;
        float f3 = f2 >= -0.2f ? f2 : -0.2f;
        drawBackdrop.setScaleY(scaleY * (1.0f - (f3 <= 0.2f ? f3 : 0.2f)));
        return Unit.INSTANCE;
    }

    static final Unit LiquidBottomTabs$lambda$58$lambda$57$lambda$56(DampedDragAnimation dampedDragAnimation, boolean z, DrawScope drawBackdrop) {
        long m4738copywmQWz5c$default;
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        float pressProgress = dampedDragAnimation.getPressProgress();
        if (z) {
            m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(Color.INSTANCE.m4765getBlack0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null);
        }
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, m4738copywmQWz5c$default, 0L, 0L, 1.0f - pressProgress, null, null, 0, 118, null);
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, Color.m4738copywmQWz5c$default(Color.INSTANCE.m4765getBlack0d7_KjU(), pressProgress * 0.03f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    private static final float LiquidBottomTabs$lambda$58$lambda$5(State<Float> state) {
        return state.getValue().floatValue();
    }
}
