package com.icq.wd.ui.screens;

import android.content.Context;
import android.media.MediaPlayer;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt;
import com.airbnb.lottie.compose.LottieAnimationKt;
import com.airbnb.lottie.compose.LottieAnimationState;
import com.airbnb.lottie.compose.LottieCompositionResult;
import com.airbnb.lottie.compose.LottieCompositionSpec;
import com.airbnb.lottie.compose.RememberLottieCompositionKt;
import com.icq.wd.R;
import com.icq.wd.service.PulseSfx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InvasionAnimationOverlay.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u0004\u001a#\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\t\u001a\u0010\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\r²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"InvasionAnimationOverlay", "", "onFinished", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ClassicInvasion", "ProceduralInvasion", TtmlNode.TAG_STYLE, "Lcom/icq/wd/ui/screens/InvasionStyle;", "(Lcom/icq/wd/ui/screens/InvasionStyle;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "playInvasionSound", "context", "Landroid/content/Context;", "app", "composition", "Lcom/airbnb/lottie/LottieComposition;", NotificationCompat.CATEGORY_PROGRESS, "", "soundPlayed", "", "cues", ""}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InvasionAnimationOverlayKt {
    static final Unit ClassicInvasion$lambda$11(Function0 function0, int i, Composer composer, int i2) {
        ClassicInvasion(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit InvasionAnimationOverlay$lambda$1(Function0 function0, int i, Composer composer, int i2) {
        InvasionAnimationOverlay(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ProceduralInvasion$lambda$28(InvasionStyle invasionStyle, Function0 function0, int i, Composer composer, int i2) {
        ProceduralInvasion(invasionStyle, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InvasionAnimationOverlay(final Function0<Unit> onFinished, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        Composer startRestartGroup = composer.startRestartGroup(-636417089);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvasionAnimationOverlay)N(onFinished)45@1697L7,46@1721L190:InvasionAnimationOverlay.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(onFinished) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-636417089, i2, -1, "com.icq.wd.ui.screens.InvasionAnimationOverlay (InvasionAnimationOverlay.kt:44)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1711462211, "CC(remember):InvasionAnimationOverlay.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InvasionStyle.INSTANCE.fromId(context.getSharedPreferences("float_prefs", 0).getString("invasion_style", "classic"));
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            InvasionStyle invasionStyle = (InvasionStyle) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (invasionStyle == InvasionStyle.CLASSIC) {
                startRestartGroup.startReplaceGroup(-1515495400);
                ComposerKt.sourceInformation(startRestartGroup, "54@1963L27");
                ClassicInvasion(onFinished, startRestartGroup, i2 & 14);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-1515446482);
                ComposerKt.sourceInformation(startRestartGroup, "56@2012L37");
                ProceduralInvasion(invasionStyle, onFinished, startRestartGroup, ((i2 << 3) & 112) | 6);
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvasionAnimationOverlayKt.InvasionAnimationOverlay$lambda$1(Function0.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [boolean, int] */
    private static final void ClassicInvasion(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        int i3;
        Object r8;
        final LottieAnimationState lottieAnimationState;
        InvasionAnimationOverlayKt$ClassicInvasion$1$1 invasionAnimationOverlayKt$ClassicInvasion$1$1;
        Composer startRestartGroup = composer.startRestartGroup(629139253);
        ComposerKt.sourceInformation(startRestartGroup, "C(ClassicInvasion)N(onFinished)63@2181L73,64@2275L96,69@2404L7,70@2435L34,73@2523L200,73@2498L225,83@2729L320:InvasionAnimationOverlay.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(629139253, i2, -1, "com.icq.wd.ui.screens.ClassicInvasion (InvasionAnimationOverlay.kt:62)");
            }
            LottieCompositionResult rememberLottieComposition = RememberLottieCompositionKt.rememberLottieComposition(LottieCompositionSpec.Asset.m8147boximpl(LottieCompositionSpec.Asset.m8148constructorimpl("invasion.lottie")), null, null, null, null, null, startRestartGroup, 6, 62);
            LottieAnimationState animateLottieCompositionAsState = AnimateLottieCompositionAsStateKt.animateLottieCompositionAsState(ClassicInvasion$lambda$2(rememberLottieComposition), false, false, false, null, 0.0f, 1, null, false, false, startRestartGroup, 1572864, 958);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -987555593, "CC(remember):InvasionAnimationOverlay.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Float valueOf = Float.valueOf(ClassicInvasion$lambda$3(animateLottieCompositionAsState));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -987552611, "CC(remember):InvasionAnimationOverlay.kt#9igjgp");
            boolean changed = ((i2 & 14) == 4) | startRestartGroup.changed(animateLottieCompositionAsState) | startRestartGroup.changedInstance(context);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                i3 = 1;
                r8 = 0;
                lottieAnimationState = animateLottieCompositionAsState;
                invasionAnimationOverlayKt$ClassicInvasion$1$1 = new InvasionAnimationOverlayKt$ClassicInvasion$1$1(context, function0, lottieAnimationState, mutableState, null);
                startRestartGroup.updateRememberedValue(invasionAnimationOverlayKt$ClassicInvasion$1$1);
            } else {
                i3 = 1;
                invasionAnimationOverlayKt$ClassicInvasion$1$1 = rememberedValue2;
                lottieAnimationState = animateLottieCompositionAsState;
                r8 = 0;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) invasionAnimationOverlayKt$ClassicInvasion$1$1, startRestartGroup, (int) r8);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i3, null);
            Alignment topCenter = Alignment.INSTANCE.getTopCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(topCenter, r8);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, r8));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4009constructorimpl = Updater.m4009constructorimpl(startRestartGroup);
            Updater.m4017setimpl(m4009constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1512557559, "C89@2919L12,87@2840L203:InvasionAnimationOverlay.kt#5tn54d");
            LottieComposition ClassicInvasion$lambda$2 = ClassicInvasion$lambda$2(rememberLottieComposition);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1475230811, "CC(remember):InvasionAnimationOverlay.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(lottieAnimationState);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float ClassicInvasion$lambda$3;
                        ClassicInvasion$lambda$3 = InvasionAnimationOverlayKt.ClassicInvasion$lambda$3(LottieAnimationState.this);
                        return Float.valueOf(ClassicInvasion$lambda$3);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LottieAnimationKt.LottieAnimation(ClassicInvasion$lambda$2, (Function0) rememberedValue3, PaddingKt.m822paddingqDBjuR0$default(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(200.0f)), 0.0f, Dp.m7522constructorimpl(100.0f), 0.0f, 0.0f, 13, null), false, false, false, false, null, false, null, null, null, false, false, null, null, false, startRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 0, 131064);
            startRestartGroup = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvasionAnimationOverlayKt.ClassicInvasion$lambda$11(Function0.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final LottieComposition ClassicInvasion$lambda$2(LottieCompositionResult lottieCompositionResult) {
        return lottieCompositionResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ClassicInvasion$lambda$3(LottieAnimationState lottieAnimationState) {
        return lottieAnimationState.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ClassicInvasion$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ClassicInvasion$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void ProceduralInvasion(final InvasionStyle invasionStyle, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        final MutableState mutableState;
        Object obj;
        float f;
        Composer startRestartGroup = composer.startRestartGroup(-1473568466);
        ComposerKt.sourceInformation(startRestartGroup, "C(ProceduralInvasion)N(style,onFinished)100@3235L7,101@3263L31,103@3362L43,105@3473L30,107@3532L43,107@3509L66,111@3603L232,111@3581L254,122@3866L606,122@3841L631,139@4520L256,139@4478L298:InvasionAnimationOverlay.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(invasionStyle.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1473568466, i2, -1, "com.icq.wd.ui.screens.ProceduralInvasion (InvasionAnimationOverlay.kt:99)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1239916685, "CC(remember):InvasionAnimationOverlay.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState2 = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1239919865, "CC(remember):InvasionAnimationOverlay.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            Object obj2 = rememberedValue2;
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                PulseSfx pulseSfx = new PulseSfx();
                pulseSfx.start();
                startRestartGroup.updateRememberedValue(pulseSfx);
                obj2 = pulseSfx;
            }
            final PulseSfx pulseSfx2 = (PulseSfx) obj2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1239923404, "CC(remember):InvasionAnimationOverlay.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            MutableState mutableState3 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1239925305, "CC(remember):InvasionAnimationOverlay.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(pulseSfx2);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InvasionAnimationOverlayKt.ProceduralInvasion$lambda$22$lambda$21(PulseSfx.this, (DisposableEffectScope) obj3);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue4, startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1239927766, "CC(remember):InvasionAnimationOverlay.kt#9igjgp");
            boolean z = (i2 & 112) == 32;
            InvasionAnimationOverlayKt$ProceduralInvasion$2$1 rememberedValue5 = startRestartGroup.rememberedValue();
            if (z || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new InvasionAnimationOverlayKt$ProceduralInvasion$2$1(function0, mutableState2, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i3 = i2 & 14;
            EffectsKt.LaunchedEffect(invasionStyle, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, startRestartGroup, i3);
            Float valueOf = Float.valueOf(ProceduralInvasion$lambda$13(mutableState2));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1239936556, "CC(remember):InvasionAnimationOverlay.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(pulseSfx2) | startRestartGroup.changedInstance(context);
            InvasionAnimationOverlayKt$ProceduralInvasion$3$1 rememberedValue6 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState2;
                obj = null;
                f = 0.0f;
                rememberedValue6 = new InvasionAnimationOverlayKt$ProceduralInvasion$3$1(pulseSfx2, mutableState, mutableState3, context, null);
                startRestartGroup.updateRememberedValue(rememberedValue6);
            } else {
                mutableState = mutableState2;
                obj = null;
                f = 0.0f;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, startRestartGroup, 0);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, f, 1, obj);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1239957134, "CC(remember):InvasionAnimationOverlay.kt#9igjgp");
            boolean z2 = i3 == 4;
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function1() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InvasionAnimationOverlayKt.ProceduralInvasion$lambda$27$lambda$26(InvasionStyle.this, mutableState, (DrawScope) obj3);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CanvasKt.Canvas(fillMaxSize$default, (Function1) rememberedValue7, startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return InvasionAnimationOverlayKt.ProceduralInvasion$lambda$28(InvasionStyle.this, function0, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ProceduralInvasion$lambda$13(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProceduralInvasion$lambda$14(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ProceduralInvasion$lambda$18(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProceduralInvasion$lambda$19(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playInvasionSound(Context context) {
        try {
            MediaPlayer create = MediaPlayer.create(context, R.raw.yx);
            if (create != null) {
                create.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$$ExternalSyntheticLambda0
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer) {
                        mediaPlayer.release();
                    }
                });
            }
            if (create != null) {
                create.start();
            }
        } catch (Exception unused) {
        }
    }

    static final DisposableEffectResult ProceduralInvasion$lambda$22$lambda$21(final PulseSfx pulseSfx, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.icq.wd.ui.screens.InvasionAnimationOverlayKt$ProceduralInvasion$lambda$22$lambda$21$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                PulseSfx.this.release();
            }
        };
    }

    static final Unit ProceduralInvasion$lambda$27$lambda$26(InvasionStyle invasionStyle, MutableState mutableState, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        InvasionStylesKt.drawInvasionStyle(AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()), invasionStyle, Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L)), ProceduralInvasion$lambda$13(mutableState), Canvas.getDensity());
        return Unit.INSTANCE;
    }
}
