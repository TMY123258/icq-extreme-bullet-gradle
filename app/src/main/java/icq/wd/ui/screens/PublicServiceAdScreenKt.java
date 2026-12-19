package com.icq.wd.ui.screens;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.ui.DefaultTimeBar;
import androidx.profileinstaller.ProfileVerifier;
import com.icq.wd.R;
import com.icq.wd.components.AppTextKt;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PublicServiceAdScreen.kt */
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a&\u0010\u0018\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0015\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0003¢\u0006\u0002\u0010 \u001aU\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010-\u001a\u0082\u0001\u0010.\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010/\u001a\u0002002\u0006\u0010+\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u00012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u00152\u0006\u00108\u001a\u00020\u00012\u0019\u00109\u001a\u0015\u0012\u0004\u0012\u00020;\u0012\u0006\u0012\u0004\u0018\u00010<0:¢\u0006\u0002\b=H\u0003¢\u0006\u0004\b>\u0010?\u001aI\u0010@\u001a\u00020\u001f2\u0006\u0010A\u001a\u0002002\u0006\u0010B\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u001f0:H\u0003¢\u0006\u0002\u0010E\u001a\u001d\u0010F\u001a\u00020\u001f2\u000e\b\u0002\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001f0HH\u0007¢\u0006\u0002\u0010I\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016\"\u0010\u0010\u0017\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016¨\u0006J²\u0006\n\u0010K\u001a\u000203X\u008a\u008e\u0002²\u0006\f\u0010L\u001a\u0004\u0018\u00010<X\u008a\u008e\u0002²\u0006\f\u0010M\u001a\u0004\u0018\u00010<X\u008a\u008e\u0002²\u0006\f\u0010N\u001a\u0004\u0018\u00010<X\u008a\u008e\u0002²\u0006\n\u0010O\u001a\u00020\"X\u008a\u008e\u0002"}, d2 = {"AD_SECONDS", "", "AD_TAKEOFF", "AD_SOLID", "AD_DUST", "STAT_TAKEOFF", "STAT_SOLID", "STAT_DUST", "StatNumH", "Landroidx/compose/ui/unit/Dp;", "F", "AD_BADGE", "AD_SUBTITLE", "AD_STATS", "AD_BUTTON", "AD_FOOTER", "AD_TAGLINE", "AD_SKIP", "AD_TITLE", "", "AdOrange", "Landroidx/compose/ui/graphics/Color;", "J", "AdOrangeSoft", "adStage", "Landroidx/compose/ui/Modifier;", TtmlNode.START, "t", "Landroidx/compose/runtime/MutableFloatState;", "rise", "AdMoteCanvas", "", "(Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/Composer;I)V", "adGlyphPos", "Landroidx/compose/ui/geometry/Offset;", TtmlNode.TAG_P, "Lcom/icq/wd/ui/screens/GlyphParticle;", "time", "tx", "ty", "cx", "cy", "tw", "takeoff", "dust", "(Lcom/icq/wd/ui/screens/GlyphParticle;FFFFFFFF)J", "GlyphAssembleCanvas", "rig", "Lcom/icq/wd/ui/screens/GlyphRig;", "solid", "solidColor", "", "shadowColor", "glow", "warm", "hot", "pScale", "provider", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/geometry/Rect;", "Lkotlin/ExtensionFunctionType;", "GlyphAssembleCanvas-VRgvWs0", "(Landroidx/compose/runtime/MutableFloatState;Lcom/icq/wd/ui/screens/GlyphRig;FFFIIJJJFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "StatColumn", "numberRig", "unit", "label", "onNumberRect", "(Lcom/icq/wd/ui/screens/GlyphRig;Ljava/lang/String;Ljava/lang/String;FLandroidx/compose/runtime/MutableFloatState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PublicServiceAdScreen", "onFinished", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app", "remain", "titleRect", "stat1Rect", "stat2Rect", "rootPos"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PublicServiceAdScreenKt {
    private static final float AD_BADGE = 0.55f;
    private static final float AD_BUTTON = 2.1f;
    private static final float AD_DUST = 1.85f;
    private static final float AD_FOOTER = 2.4f;
    private static final float AD_SECONDS = 5.0f;
    private static final float AD_SKIP = 0.3f;
    private static final float AD_SOLID = 1.05f;
    private static final float AD_STATS = 1.7f;
    private static final float AD_SUBTITLE = 1.4f;
    private static final float AD_TAGLINE = 2.6f;
    private static final float AD_TAKEOFF = 0.3f;
    private static final String AD_TITLE = "关爱儿童，我们共同的责任";
    private static final float STAT_DUST = 2.8f;
    private static final float STAT_SOLID = 2.0f;
    private static final float STAT_TAKEOFF = 1.4f;
    private static final float StatNumH = Dp.m7522constructorimpl(21.0f);
    private static final long AdOrange = ColorKt.Color(4294288931L);
    private static final long AdOrangeSoft = ColorKt.Color(4294424654L);

    static final Unit AdMoteCanvas$lambda$4(MutableFloatState mutableFloatState, int i, Composer composer, int i2) {
        AdMoteCanvas(mutableFloatState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit GlyphAssembleCanvas_VRgvWs0$lambda$11(MutableFloatState mutableFloatState, GlyphRig glyphRig, float f, float f2, float f3, int i, int i2, long j, long j2, long j3, float f4, Function1 function1, int i3, int i4, Composer composer, int i5) {
        m8384GlyphAssembleCanvasVRgvWs0(mutableFloatState, glyphRig, f, f2, f3, i, i2, j, j2, j3, f4, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4));
        return Unit.INSTANCE;
    }

    static final Unit PublicServiceAdScreen$lambda$73(Function0 function0, int i, int i2, Composer composer, int i3) {
        PublicServiceAdScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit StatColumn$lambda$17(GlyphRig glyphRig, String str, String str2, float f, MutableFloatState mutableFloatState, Function1 function1, int i, Composer composer, int i2) {
        StatColumn(glyphRig, str, str2, f, mutableFloatState, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static /* synthetic */ Modifier adStage$default(Modifier modifier, float f, MutableFloatState mutableFloatState, float f2, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = 14.0f;
        }
        return adStage(modifier, f, mutableFloatState, f2);
    }

    private static final Modifier adStage(Modifier modifier, final float f, final MutableFloatState mutableFloatState, final float f2) {
        return GraphicsLayerModifierKt.graphicsLayer(modifier, new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PublicServiceAdScreenKt.adStage$lambda$0(MutableFloatState.this, f, f2, (GraphicsLayerScope) obj);
            }
        });
    }

    static final Unit adStage$lambda$0(MutableFloatState mutableFloatState, float f, float f2, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float clamp01 = SplashScreenKt.clamp01((mutableFloatState.getFloatValue() - f) / 0.45f);
        graphicsLayer.setAlpha(clamp01);
        graphicsLayer.setTranslationY(SplashScreenKt.lerpF(f2, 0.0f, SplashScreenKt.easeOutCubic(clamp01)));
        return Unit.INSTANCE;
    }

    private static final void AdMoteCanvas(final MutableFloatState mutableFloatState, Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1068114461);
        ComposerKt.sourceInformation(startRestartGroup, "C(AdMoteCanvas)N(t)124@4446L409,138@4931L929,138@4889L971:PublicServiceAdScreen.kt#5tn54d");
        int i2 = (i & 6) == 0 ? (startRestartGroup.changed(mutableFloatState) ? 4 : 2) | i : i;
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1068114461, i2, -1, "com.icq.wd.ui.screens.AdMoteCanvas (PublicServiceAdScreen.kt:123)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 39189596, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Random random = new Random(20261105L);
                Mote[] moteArr = new Mote[44];
                for (int i3 = 0; i3 < 44; i3++) {
                    moteArr[i3] = new Mote(random.nextFloat(), random.nextFloat(), (random.nextFloat() * 0.04f) + 0.016f, (random.nextFloat() * 1.3f) + 0.5f, random.nextFloat(), (random.nextFloat() * AD_TAGLINE) + 1.0f);
                }
                startRestartGroup.updateRememberedValue(moteArr);
                rememberedValue = moteArr;
            }
            final Mote[] moteArr2 = (Mote[]) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 39205636, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(moteArr2) | ((i2 & 14) == 4);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PublicServiceAdScreenKt.AdMoteCanvas$lambda$3$lambda$2(MutableFloatState.this, moteArr2, (DrawScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CanvasKt.Canvas(fillMaxSize$default, (Function1) rememberedValue2, startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PublicServiceAdScreenKt.AdMoteCanvas$lambda$4(MutableFloatState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit AdMoteCanvas$lambda$3$lambda$2(MutableFloatState mutableFloatState, Mote[] moteArr, DrawScope drawScope) {
        int i;
        int i2;
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float floatValue = mutableFloatState.getFloatValue();
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L));
        float clamp01 = SplashScreenKt.clamp01(floatValue / 0.5f);
        int length = moteArr.length;
        int i3 = 0;
        while (i3 < length) {
            Mote mote = moteArr[i3];
            float y0 = ((mote.getY0() * intBitsToFloat2) - ((mote.getSpeed() * floatValue) * intBitsToFloat2)) % intBitsToFloat2;
            if (y0 < 0.0f) {
                y0 += intBitsToFloat2;
            }
            float f = y0;
            float x0 = (mote.getX0() * intBitsToFloat) + (((float) Math.sin((mote.getSway() * floatValue) + (mote.getPhase() * 6.283f))) * 0.035f * intBitsToFloat);
            float sin = ((((((float) Math.sin((((mote.getPhase() * 2.2f) + 1.1f) * floatValue) + (mote.getPhase() * 9.4f))) * 0.5f) + 0.5f) * 0.38f) + 0.22f) * clamp01;
            if (sin > 0.02f) {
                i = length;
                i2 = i3;
                DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, ColorKt.Color$default(1.0f, 0.88f, 0.66f, sin * 0.9f, null, 16, null), Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(mote.getSizeDp())) * 0.5f, Offset.m4486constructorimpl((Float.floatToRawIntBits(x0) << 32) | (Float.floatToRawIntBits(f) & 4294967295L)), 0.0f, null, null, 0, 120, null);
                DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, ColorKt.Color$default(1.0f, 0.8f, 0.52f, sin * 0.22f, null, 16, null), Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(mote.getSizeDp())) * 1.9f, Offset.m4486constructorimpl((Float.floatToRawIntBits(x0) << 32) | (Float.floatToRawIntBits(f) & 4294967295L)), 0.0f, null, null, 0, 120, null);
            } else {
                i = length;
                i2 = i3;
            }
            i3 = i2 + 1;
            Canvas = drawScope;
            length = i;
        }
        return Unit.INSTANCE;
    }

    private static final long adGlyphPos(GlyphParticle glyphParticle, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float phase = f7 + (glyphParticle.getPhase() * 0.45f);
        float radJit = ((glyphParticle.getRadJit() * 1.5f) + AD_BADGE) * f6;
        float cos = f4 + (((float) Math.cos(glyphParticle.getAngBias())) * radJit);
        float sin = f5 + (((float) Math.sin(glyphParticle.getAngBias())) * radJit * 0.72f);
        if (f <= phase) {
            float sin2 = cos + (((float) Math.sin((((glyphParticle.getPhase() * 2.0f) + 1.6f) * f) + (glyphParticle.getPhase() * 6.283f))) * 1.3f);
            float cos2 = sin + (((float) Math.cos((((glyphParticle.getPhase() * 2.0f) + 1.2f) * f) + (glyphParticle.getPhase() * 6.283f))) * 1.3f);
            return Offset.m4486constructorimpl((Float.floatToRawIntBits(cos2) & 4294967295L) | (Float.floatToRawIntBits(sin2) << 32));
        }
        float phase2 = (glyphParticle.getPhase() * 0.35f) + AD_BADGE;
        float easeInOutCubic = SplashScreenKt.easeInOutCubic(SplashScreenKt.clamp01((f - phase) / phase2));
        float bend = ((cos + f2) * 0.5f) - ((f3 - sin) * glyphParticle.getBend());
        float bend2 = ((sin + f3) * 0.5f) + ((f2 - cos) * glyphParticle.getBend());
        float f9 = 1.0f - easeInOutCubic;
        float f10 = f9 * f9;
        float f11 = f9 * 2.0f * easeInOutCubic;
        float f12 = (cos * f10) + (bend * f11);
        float f13 = easeInOutCubic * easeInOutCubic;
        float f14 = f12 + (f13 * f2);
        float f15 = (f10 * sin) + (f11 * bend2) + (f13 * f3);
        if (easeInOutCubic < 1.0f) {
            float sin3 = f14 + (((float) Math.sin((((glyphParticle.getPhase() * 2.0f) + 1.6f) * f) + (glyphParticle.getPhase() * 6.283f))) * 1.3f * f9);
            float cos3 = f15 + (((float) Math.cos((((glyphParticle.getPhase() * 2.0f) + 1.2f) * f) + (glyphParticle.getPhase() * 6.283f))) * 1.3f * f9);
            return Offset.m4486constructorimpl((Float.floatToRawIntBits(sin3) << 32) | (Float.floatToRawIntBits(cos3) & 4294967295L));
        }
        float clamp01 = SplashScreenKt.clamp01((f - (phase + phase2)) / 0.25f) * (1.0f - (SplashScreenKt.clamp01((f - f8) / 0.7f) * 0.6f)) * 0.8f;
        float sin4 = f2 + (((float) Math.sin((21.0f * f) + (glyphParticle.getPhase() * 6.283f))) * clamp01);
        float cos4 = f3 + (((float) Math.cos((17.0f * f) + (glyphParticle.getPhase() * 6.283f))) * clamp01);
        return Offset.m4486constructorimpl((Float.floatToRawIntBits(sin4) << 32) | (Float.floatToRawIntBits(cos4) & 4294967295L));
    }

    /* renamed from: GlyphAssembleCanvas-VRgvWs0, reason: not valid java name */
    private static final void m8384GlyphAssembleCanvasVRgvWs0(final MutableFloatState mutableFloatState, final GlyphRig glyphRig, final float f, final float f2, final float f3, final int i, final int i2, final long j, final long j2, final long j3, final float f4, final Function1<? super DrawScope, Rect> function1, Composer composer, final int i3, final int i4) {
        int i5;
        float f5;
        float f6;
        int i6;
        Composer composer2;
        int i7;
        Object obj;
        Modifier modifier;
        Composer startRestartGroup = composer.startRestartGroup(-813613791);
        ComposerKt.sourceInformation(startRestartGroup, "C(GlyphAssembleCanvas)N(t,rig,takeoff,solid,dust,solidColor,shadowColor,glow:c#ui.graphics.Color,warm:c#ui.graphics.Color,hot:c#ui.graphics.Color,pScale,provider)241@8344L332,251@8752L5093,251@8710L5135:PublicServiceAdScreen.kt#5tn54d");
        if ((i3 & 6) == 0) {
            i5 = (startRestartGroup.changed(mutableFloatState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= startRestartGroup.changedInstance(glyphRig) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            f5 = f;
            i5 |= startRestartGroup.changed(f5) ? 256 : 128;
        } else {
            f5 = f;
        }
        if ((i3 & 3072) == 0) {
            f6 = f2;
            i5 |= startRestartGroup.changed(f6) ? 2048 : 1024;
        } else {
            f6 = f2;
        }
        if ((i3 & 24576) == 0) {
            i5 |= startRestartGroup.changed(f3) ? 16384 : 8192;
        }
        if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i5 |= startRestartGroup.changed(i) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= startRestartGroup.changed(i2) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= startRestartGroup.changed(j) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= startRestartGroup.changed(j2) ? 67108864 : 33554432;
        }
        int i8 = i5;
        if ((i3 & 805306368) == 0) {
            i8 |= startRestartGroup.changed(j3) ? C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        int i9 = i8;
        if ((i4 & 6) == 0) {
            i6 = i4 | (startRestartGroup.changed(f4) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= startRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i10 = i6;
        if (!startRestartGroup.shouldExecute(((i9 & 306783379) == 306783378 && (i10 & 19) == 18) ? false : true, i9 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-813613791, i9, i10, "com.icq.wd.ui.screens.GlyphAssembleCanvas (PublicServiceAdScreen.kt:240)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -198789619, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Paint paint = new Paint(1);
                i7 = i10;
                paint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                paint.setTextAlign(Paint.Align.LEFT);
                startRestartGroup.updateRememberedValue(paint);
                obj = paint;
            } else {
                i7 = i10;
                obj = rememberedValue;
            }
            final Paint paint2 = (Paint) obj;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -198771802, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            boolean changedInstance = ((i9 & 896) == 256) | ((i9 & 14) == 4) | ((i7 & 112) == 32) | ((57344 & i9) == 16384) | ((i9 & 7168) == 2048) | ((29360128 & i9) == 8388608) | startRestartGroup.changedInstance(glyphRig) | startRestartGroup.changedInstance(paint2) | ((3670016 & i9) == 1048576) | ((458752 & i9) == 131072) | ((1879048192 & i9) == 536870912) | ((234881024 & i9) == 67108864) | ((i7 & 14) == 4);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                modifier = fillMaxSize$default;
                final float f7 = f5;
                final float f8 = f6;
                Function1 function12 = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicServiceAdScreenKt.GlyphAssembleCanvas_VRgvWs0$lambda$10$lambda$9(MutableFloatState.this, f7, function1, f8, glyphRig, paint2, i2, i, j3, f3, j, j2, f4, (DrawScope) obj2);
                    }
                };
                composer2 = startRestartGroup;
                composer2.updateRememberedValue(function12);
                rememberedValue2 = function12;
            } else {
                modifier = fillMaxSize$default;
                composer2 = startRestartGroup;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            CanvasKt.Canvas(modifier, (Function1) rememberedValue2, composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PublicServiceAdScreenKt.GlyphAssembleCanvas_VRgvWs0$lambda$11(MutableFloatState.this, glyphRig, f, f2, f3, i, i2, j, j2, j3, f4, function1, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0438  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit GlyphAssembleCanvas_VRgvWs0$lambda$10$lambda$9(androidx.compose.runtime.MutableFloatState r53, float r54, kotlin.jvm.functions.Function1 r55, float r56, com.icq.wd.ui.screens.GlyphRig r57, android.graphics.Paint r58, int r59, int r60, long r61, float r63, long r64, long r66, float r68, androidx.compose.ui.graphics.drawscope.DrawScope r69) {
        /*
            Method dump skipped, instructions count: 1112
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    private static final void StatColumn(final GlyphRig glyphRig, final String str, final String str2, final float f, final MutableFloatState mutableFloatState, final Function1<? super Rect, Unit> function1, Composer composer, final int i) {
        int i2;
        String str3;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(876872820);
        ComposerKt.sourceInformation(startRestartGroup, "C(StatColumn)N(numberRig,unit,label,start,t,onNumberRect)397@14168L1537:PublicServiceAdScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(glyphRig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str3 = str;
            i2 |= startRestartGroup.changed(str3) ? 32 : 16;
        } else {
            str3 = str;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changed(mutableFloatState) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        if (!startRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(876872820, i2, -1, "com.icq.wd.ui.screens.StatColumn (PublicServiceAdScreen.kt:396)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
            Updater.m4017setimpl(m4009constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 665456035, "C398@14237L1066,426@15312L40,427@15361L338:PublicServiceAdScreen.kt#5tn54d");
            Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), bottom, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, companion2);
            int i3 = i2;
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4009constructorimpl2 = Updater.m4009constructorimpl(startRestartGroup);
            Updater.m4017setimpl(m4009constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1354623923, "C399@14293L604,414@14910L383:PublicServiceAdScreen.kt#5tn54d");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, companion3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor3);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4009constructorimpl3 = Updater.m4009constructorimpl(startRestartGroup);
            Updater.m4017setimpl(m4009constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -664131812, "C405@14561L247,401@14368L458,412@14843L40:PublicServiceAdScreen.kt#5tn54d");
            Modifier.Companion companion4 = Modifier.INSTANCE;
            float f2 = StatNumH;
            Modifier m869width3ABfNKs = SizeKt.m869width3ABfNKs(SizeKt.m850height3ABfNKs(companion4, f2), Dp.m7522constructorimpl(f2 * glyphRig.getAspect()));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2056792283, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            boolean z = (i3 & 458752) == 131072;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PublicServiceAdScreenKt.StatColumn$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12(Function1.this, (LayoutCoordinates) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BoxKt.Box(OnGloballyPositionedModifierKt.onGloballyPositioned(m869width3ABfNKs, (Function1) rememberedValue), startRestartGroup, 0);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            AppTextKt.m8326BasicTextRWo7tUw(str3, adStage(PaddingKt.m822paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7522constructorimpl(3.0f), 0.0f, 0.0f, Dp.m7522constructorimpl(4.0f), 6, null), f, mutableFloatState, 10.0f), new TextStyle(AdOrangeSoft, TextUnitKt.getSp(13), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, ((i3 >> 3) & 14) | RendererCapabilities.DECODER_SUPPORT_MASK, 1016);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(3.0f)), composer2, 6);
            AppTextKt.m8326BasicTextRWo7tUw(str2, adStage(Modifier.INSTANCE, 0.06f + f, mutableFloatState, 10.0f), new TextStyle(Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), 0.88f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(1), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, ((i3 >> 6) & 14) | RendererCapabilities.DECODER_SUPPORT_MASK, 1016);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PublicServiceAdScreenKt.StatColumn$lambda$17(GlyphRig.this, str, str2, f, mutableFloatState, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit StatColumn$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12(Function1 function1, LayoutCoordinates c) {
        Intrinsics.checkNotNullParameter(c, "c");
        long positionInRoot = LayoutCoordinatesKt.positionInRoot(c);
        int i = (int) (positionInRoot >> 32);
        int i2 = (int) (positionInRoot & 4294967295L);
        function1.invoke(new Rect(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat(i) + ((int) (c.mo6191getSizeYbymL2g() >> 32)), Float.intBitsToFloat(i2) + ((int) (4294967295L & c.mo6191getSizeYbymL2g()))));
        return Unit.INSTANCE;
    }

    public static final void PublicServiceAdScreen(Function0<Unit> function0, Composer composer, final int i, final int i2) {
        final Function0<Unit> function02;
        int i3;
        Composer composer2;
        final Function0<Unit> function03;
        final MutableState mutableState;
        final MutableState mutableState2;
        final MutableState mutableState3;
        Composer startRestartGroup = composer.startRestartGroup(-600254255);
        ComposerKt.sourceInformation(startRestartGroup, "C(PublicServiceAdScreen)N(onFinished)442@15807L2,443@15825L36,444@15880L33,445@15929L34,446@15993L99,454@16189L7,455@16217L125,460@16368L67,460@16347L88,463@16463L103,463@16440L126,470@16625L56,472@16723L153,480@16944L40,481@17006L40,482@17068L40,483@17128L40,486@17256L473,486@17235L494,511@18022L33,513@18126L178,508@17928L9584:PublicServiceAdScreen.kt#5tn54d");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            function02 = function0;
        } else if ((i & 6) == 0) {
            function02 = function0;
            i3 = i | (startRestartGroup.changedInstance(function02) ? 4 : 2);
        } else {
            function02 = function0;
            i3 = i;
        }
        if (startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318719373, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                function03 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            } else {
                function03 = function02;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-600254255, i3, -1, "com.icq.wd.ui.screens.PublicServiceAdScreen (PublicServiceAdScreen.kt:442)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318718763, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableFloatState mutableFloatState = (MutableFloatState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318717006, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotIntStateKt.mutableIntStateOf(5);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            MutableIntState mutableIntState = (MutableIntState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318715437, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318713324, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            boolean z = (i3 & 14) == 4;
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (z || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$26$lambda$25(MutableState.this, function03);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            Function0 function04 = (Function0) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318706130, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(context);
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                try {
                    rememberedValue6 = MediaPlayer.create(context, R.raw.yp);
                } catch (Exception unused) {
                    rememberedValue6 = null;
                }
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            final MediaPlayer mediaPlayer = (MediaPlayer) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318701356, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(mediaPlayer);
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = (Function2) new PublicServiceAdScreenKt$PublicServiceAdScreen$2$1(mediaPlayer, null);
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, startRestartGroup, 6);
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318698280, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(mediaPlayer);
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$31$lambda$30(mediaPlayer, (DisposableEffectScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.DisposableEffect(unit2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue8, startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318693143, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue9 = startRestartGroup.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = SplashScreenKt.buildGlyphRig(AD_TITLE, 1400);
                startRestartGroup.updateRememberedValue(rememberedValue9);
            }
            GlyphRig glyphRig = (GlyphRig) rememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318689910, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue10 = startRestartGroup.rememberedValue();
            Object obj = rememberedValue10;
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                GlyphRig[] glyphRigArr = {SplashScreenKt.buildGlyphRig("17835", 700), SplashScreenKt.buildGlyphRig("415489", 760)};
                startRestartGroup.updateRememberedValue(glyphRigArr);
                obj = glyphRigArr;
            }
            GlyphRig[] glyphRigArr2 = (GlyphRig[]) obj;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318682951, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue11 = startRestartGroup.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue11);
            }
            final MutableState mutableState5 = (MutableState) rememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318680967, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue12 = startRestartGroup.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue12);
            }
            MutableState mutableState6 = (MutableState) rememberedValue12;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318678983, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue13 = startRestartGroup.rememberedValue();
            if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue13);
            }
            MutableState mutableState7 = (MutableState) rememberedValue13;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318677063, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue14 = startRestartGroup.rememberedValue();
            if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                rememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m4483boximpl(Offset.INSTANCE.m4510getZeroF1C5BW0()), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue14);
            }
            final MutableState mutableState8 = (MutableState) rememberedValue14;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Unit unit3 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318672534, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(function04);
            Object rememberedValue15 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                rememberedValue15 = (Function2) new PublicServiceAdScreenKt$PublicServiceAdScreen$4$1(mutableFloatState, function04, mutableIntState, null);
                startRestartGroup.updateRememberedValue(rememberedValue15);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue15, startRestartGroup, 6);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318648462, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue16 = startRestartGroup.rememberedValue();
            if (rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                rememberedValue16 = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$48$lambda$47(MutableState.this, (LayoutCoordinates) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue16);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier onGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(fillMaxSize$default, (Function1) rememberedValue16);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318644989, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue17 = startRestartGroup.rememberedValue();
            if (rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                rememberedValue17 = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$50$lambda$49(MutableFloatState.this, (GraphicsLayerScope) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue17);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier graphicsLayer = GraphicsLayerModifierKt.graphicsLayer(onGloballyPositioned, (Function1) rememberedValue17);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, graphicsLayer);
            Function0<Unit> function05 = function03;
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1677695109, "C521@18408L39,520@18379L212,528@18630L397,541@19062L293,553@19395L15,556@19463L4638,696@24565L100,684@24151L514,714@25168L100,702@24734L534,730@25735L100,718@25277L558,736@25885L1621:PublicServiceAdScreen.kt#5tn54d");
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.psa_bg, startRestartGroup, 0), "公益广告", SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, startRestartGroup, Painter.$stable | 25008, 104);
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Brush.Companion.m4695verticalGradient8A3gB4$default(Brush.INSTANCE, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())), TuplesKt.to(Float.valueOf(0.42f), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())), TuplesKt.to(Float.valueOf(0.66f), Color.m4729boximpl(ColorKt.Color(855638016))), TuplesKt.to(Float.valueOf(1.0f), Color.m4729boximpl(ColorKt.Color(3422552064L)))}, 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), startRestartGroup, 6);
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Brush.Companion.m4695verticalGradient8A3gB4$default(Brush.INSTANCE, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.m4729boximpl(ColorKt.Color(1493172224))), TuplesKt.to(Float.valueOf(0.16f), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), startRestartGroup, 6);
            AdMoteCanvas(mutableFloatState, startRestartGroup, 6);
            Modifier m822paddingqDBjuR0$default = PaddingKt.m822paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null)), Dp.m7522constructorimpl(20.0f), 0.0f, Dp.m7522constructorimpl(20.0f), Dp.m7522constructorimpl(30.0f), 2, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m822paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4009constructorimpl2 = Updater.m4009constructorimpl(startRestartGroup);
            Updater.m4017setimpl(m4009constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -223128205, "C565@19800L703,584@20517L41,592@20845L253,588@20676L436,601@21126L41,604@21200L491,618@21705L41,621@21802L253,626@22069L41,631@22224L306,629@22148L988,654@23150L41,657@23228L399,668@23641L41,671@23716L375:PublicServiceAdScreen.kt#5tn54d");
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(adStage$default(Modifier.INSTANCE, AD_BADGE, mutableFloatState, 0.0f, 4, null), RoundedCornerShapeKt.RoundedCornerShape(50)), ColorKt.Color(1291845632), null, 2, null), Dp.m7522constructorimpl(1.0f), ColorKt.Color(1509949439), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m7522constructorimpl(14.0f), Dp.m7522constructorimpl(AD_SECONDS));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, m819paddingVpY3zN4);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor3);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4009constructorimpl3 = Updater.m4009constructorimpl(startRestartGroup);
            Updater.m4017setimpl(m4009constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1368354694, "C573@20159L330:PublicServiceAdScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("宝贝回家志愿者协会 · 公益宣传", null, new TextStyle(ColorKt.Color(4294961092L), TextUnitKt.getSp(11), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(1), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, 390, 1018);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(14.0f)), startRestartGroup, 6);
            Modifier aspectRatio$default = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), glyphRig.getAspect(), false, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 131379050, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue18 = startRestartGroup.rememberedValue();
            if (rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                rememberedValue18 = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$72$lambda$62$lambda$53$lambda$52(MutableState.this, (LayoutCoordinates) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue18);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BoxKt.Box(OnGloballyPositionedModifierKt.onGloballyPositioned(aspectRatio$default, (Function1) rememberedValue18), startRestartGroup, 0);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f)), startRestartGroup, 6);
            AppTextKt.m8326BasicTextRWo7tUw("寻亲帮助全部免费，宝贝回家不会以任何理由收取费用。", adStage$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.4f, mutableFloatState, 0.0f, 4, null), new TextStyle(Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), 0.93f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(13), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(0.5d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m7400getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744312, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, 6, 1016);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(18.0f)), startRestartGroup, 6);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(46.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor4);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4009constructorimpl4 = Updater.m4009constructorimpl(startRestartGroup);
            Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 572399566, "C622@21928L18,622@21877L69,623@22023L18,623@21963L78:PublicServiceAdScreen.kt#5tn54d");
            GlyphRig glyphRig2 = glyphRigArr2[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1089912669, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue19 = startRestartGroup.rememberedValue();
            if (rememberedValue19 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState6;
                rememberedValue19 = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$72$lambda$62$lambda$58$lambda$55$lambda$54(MutableState.this, (Rect) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue19);
            } else {
                mutableState = mutableState6;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState9 = mutableState;
            StatColumn(glyphRig2, "个", "家庭已团圆", AD_STATS, mutableFloatState, (Function1) rememberedValue19, startRestartGroup, 224688);
            GlyphRig glyphRig3 = glyphRigArr2[1];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1089909629, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue20 = startRestartGroup.rememberedValue();
            if (rememberedValue20 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState7;
                rememberedValue20 = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$72$lambda$62$lambda$58$lambda$57$lambda$56(MutableState.this, (Rect) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue20);
            } else {
                mutableState2 = mutableState7;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState10 = mutableState2;
            StatColumn(glyphRig3, "名", "志愿者在行动", 1.82f, mutableFloatState, (Function1) rememberedValue20, startRestartGroup, 224688);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(20.0f)), startRestartGroup, 6);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 131423231, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue21 = startRestartGroup.rememberedValue();
            if (rememberedValue21 == Composer.INSTANCE.getEmpty()) {
                rememberedValue21 = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$72$lambda$62$lambda$60$lambda$59(MutableFloatState.this, (GraphicsLayerScope) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue21);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(companion2, (Function1) rememberedValue21), RoundedCornerShapeKt.RoundedCornerShape(50)), ColorKt.Color(1711276032), null, 2, null), Dp.m7522constructorimpl(1.0f), ColorKt.Color(2583012899L), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m7522constructorimpl(26.0f), Dp.m7522constructorimpl(11.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap5 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(startRestartGroup, m819paddingVpY3zN42);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor5);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4009constructorimpl5 = Updater.m4009constructorimpl(startRestartGroup);
            Updater.m4017setimpl(m4009constructorimpl5, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 392170654, "C643@22808L314:PublicServiceAdScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("家寻宝贝 · 宝贝寻家", null, new TextStyle(AdOrange, TextUnitKt.getSp(15), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(2), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, 390, 1018);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(16.0f)), startRestartGroup, 6);
            AppTextKt.m8326BasicTextRWo7tUw("www.baobeihuijia.com   |   热线 0435-3338090", adStage$default(Modifier.INSTANCE, AD_FOOTER, mutableFloatState, 0.0f, 4, null), new TextStyle(Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(11), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(0.5d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, 390, 1016);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f)), startRestartGroup, 6);
            AppTextKt.m8326BasicTextRWo7tUw("—— 公益广告 · 传递温暖 ——", adStage$default(Modifier.INSTANCE, AD_TAGLINE, mutableFloatState, 0.0f, 4, null), new TextStyle(Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), 0.52f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(11), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(1.5d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, 390, 1016);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            long Color$default = ColorKt.Color$default(1.0f, 0.78f, 0.42f, 0.0f, null, 24, null);
            long Color$default2 = ColorKt.Color$default(1.0f, 0.8f, 0.48f, 0.0f, null, 24, null);
            long Color$default3 = ColorKt.Color$default(1.0f, 0.97f, 0.88f, 0.0f, null, 24, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1162686779, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue22 = startRestartGroup.rememberedValue();
            if (rememberedValue22 == Composer.INSTANCE.getEmpty()) {
                mutableState3 = mutableState8;
                rememberedValue22 = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$72$lambda$64$lambda$63(MutableState.this, mutableState3, (DrawScope) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue22);
            } else {
                mutableState3 = mutableState8;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState11 = mutableState3;
            m8384GlyphAssembleCanvasVRgvWs0(mutableFloatState, glyphRig, 0.3f, AD_SOLID, AD_DUST, -1, -15070208, Color$default, Color$default2, Color$default3, 0.72f, (Function1) rememberedValue22, startRestartGroup, 918580614, 54);
            GlyphRig glyphRig4 = glyphRigArr2[0];
            long Color$default4 = ColorKt.Color$default(0.96f, 0.65f, 0.14f, 0.0f, null, 24, null);
            long Color$default5 = ColorKt.Color$default(0.96f, 0.65f, 0.14f, 0.0f, null, 24, null);
            long Color$default6 = ColorKt.Color$default(1.0f, 0.93f, 0.72f, 0.0f, null, 24, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1162706075, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue23 = startRestartGroup.rememberedValue();
            if (rememberedValue23 == Composer.INSTANCE.getEmpty()) {
                rememberedValue23 = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$72$lambda$66$lambda$65(MutableState.this, mutableState11, (DrawScope) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue23);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            m8384GlyphAssembleCanvasVRgvWs0(mutableFloatState, glyphRig4, 1.4f, 2.0f, STAT_DUST, -678365, -1340864000, Color$default4, Color$default5, Color$default6, 0.58f, (Function1) rememberedValue23, startRestartGroup, 918580614, 54);
            GlyphRig glyphRig5 = glyphRigArr2[1];
            long Color$default7 = ColorKt.Color$default(0.96f, 0.65f, 0.14f, 0.0f, null, 24, null);
            long Color$default8 = ColorKt.Color$default(0.96f, 0.65f, 0.14f, 0.0f, null, 24, null);
            long Color$default9 = ColorKt.Color$default(1.0f, 0.93f, 0.72f, 0.0f, null, 24, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1162724219, "CC(remember):PublicServiceAdScreen.kt#9igjgp");
            Object rememberedValue24 = startRestartGroup.rememberedValue();
            if (rememberedValue24 == Composer.INSTANCE.getEmpty()) {
                rememberedValue24 = new Function1() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$72$lambda$68$lambda$67(MutableState.this, mutableState11, (DrawScope) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue24);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            m8384GlyphAssembleCanvasVRgvWs0(mutableFloatState, glyphRig5, 1.52f, 2.12f, 2.9199998f, -678365, -1340864000, Color$default7, Color$default8, Color$default9, 0.58f, (Function1) rememberedValue24, startRestartGroup, 918580614, 54);
            Composer composer3 = startRestartGroup;
            Modifier m819paddingVpY3zN43 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m299clickableoSLSa3U$default(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(adStage(PaddingKt.m822paddingqDBjuR0$default(WindowInsetsPadding_androidKt.statusBarsPadding(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd())), 0.0f, Dp.m7522constructorimpl(10.0f), Dp.m7522constructorimpl(14.0f), 0.0f, 9, null), 0.3f, mutableFloatState, -8.0f), RoundedCornerShapeKt.RoundedCornerShape(50)), ColorKt.Color(1711276032), null, 2, null), Dp.m7522constructorimpl(1.0f), ColorKt.Color(1509949439), RoundedCornerShapeKt.RoundedCornerShape(50)), false, null, null, null, function04, 15, null), Dp.m7522constructorimpl(13.0f), Dp.m7522constructorimpl(7.0f));
            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer3, m819paddingVpY3zN43);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor6);
            } else {
                composer3.useNode();
            }
            Composer m4009constructorimpl6 = Updater.m4009constructorimpl(composer3);
            Updater.m4017setimpl(m4009constructorimpl6, maybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 929222371, "C748@26397L1099:PublicServiceAdScreen.kt#5tn54d");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer3, 48);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier7 = ComposedModifierKt.materializeModifier(composer3, companion3);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor7);
            } else {
                composer3.useNode();
            }
            Composer m4009constructorimpl7 = Updater.m4009constructorimpl(composer3);
            Updater.m4017setimpl(m4009constructorimpl7, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl7, Integer.valueOf(hashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl7, materializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -1156956589, "C749@26467L310,758@26794L38,760@26881L601:PublicServiceAdScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("跳过", null, new TextStyle(Color.INSTANCE.m4776getWhite0d7_KjU(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(1), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer3, 390, 1018);
            SpacerKt.Spacer(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer3, 6);
            Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(18.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), ColorKt.Color(DefaultTimeBar.DEFAULT_UNPLAYED_COLOR), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier8 = ComposedModifierKt.materializeModifier(composer3, m264backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor8);
            } else {
                composer3.useNode();
            }
            Composer m4009constructorimpl8 = Updater.m4009constructorimpl(composer3);
            Updater.m4017setimpl(m4009constructorimpl8, maybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl8, Integer.valueOf(hashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl8, materializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 1153295837, "C767@27169L295:PublicServiceAdScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(String.valueOf(PublicServiceAdScreen$lambda$22(mutableIntState)), null, new TextStyle(Color.INSTANCE.m4776getWhite0d7_KjU(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer3, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function02 = function05;
            composer2 = composer3;
        } else {
            startRestartGroup.skipToGroupEnd();
            composer2 = startRestartGroup;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PublicServiceAdScreenKt.PublicServiceAdScreen$lambda$73(Function0.this, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PublicServiceAdScreen$lambda$22(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    static final Unit PublicServiceAdScreen$lambda$26$lambda$25(MutableState mutableState, Function0 function0) {
        if (!((Boolean) mutableState.getValue()).booleanValue()) {
            mutableState.setValue(true);
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    private static final Rect PublicServiceAdScreen$lambda$35(MutableState<Rect> mutableState) {
        return mutableState.getValue();
    }

    private static final Rect PublicServiceAdScreen$lambda$38(MutableState<Rect> mutableState) {
        return mutableState.getValue();
    }

    private static final Rect PublicServiceAdScreen$lambda$41(MutableState<Rect> mutableState) {
        return mutableState.getValue();
    }

    private static final long PublicServiceAdScreen$lambda$44(MutableState<Offset> mutableState) {
        return mutableState.getValue().m4504unboximpl();
    }

    private static final void PublicServiceAdScreen$lambda$45(MutableState<Offset> mutableState, long j) {
        mutableState.setValue(Offset.m4483boximpl(j));
    }

    private static final Rect PublicServiceAdScreen$toCanvas(MutableState<Offset> mutableState, Rect rect) {
        float left = rect.getLeft() - Float.intBitsToFloat((int) (PublicServiceAdScreen$lambda$44(mutableState) >> 32));
        float top = rect.getTop() - Float.intBitsToFloat((int) (PublicServiceAdScreen$lambda$44(mutableState) & 4294967295L));
        return new Rect(left, top, (rect.getRight() - rect.getLeft()) + left, (rect.getBottom() - rect.getTop()) + top);
    }

    static final Unit PublicServiceAdScreen$lambda$48$lambda$47(MutableState mutableState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PublicServiceAdScreen$lambda$45(mutableState, LayoutCoordinatesKt.positionInRoot(it));
        return Unit.INSTANCE;
    }

    static final Unit PublicServiceAdScreen$lambda$50$lambda$49(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(SplashScreenKt.clamp01(mutableFloatState.getFloatValue() / 0.35f) * (1.0f - SplashScreenKt.clamp01((mutableFloatState.getFloatValue() - 4.7f) / 0.3f)));
        return Unit.INSTANCE;
    }

    static final Unit PublicServiceAdScreen$lambda$72$lambda$62$lambda$53$lambda$52(MutableState mutableState, LayoutCoordinates c) {
        Intrinsics.checkNotNullParameter(c, "c");
        long positionInRoot = LayoutCoordinatesKt.positionInRoot(c);
        int i = (int) (positionInRoot >> 32);
        int i2 = (int) (positionInRoot & 4294967295L);
        mutableState.setValue(new Rect(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat(i) + ((int) (c.mo6191getSizeYbymL2g() >> 32)), Float.intBitsToFloat(i2) + ((int) (4294967295L & c.mo6191getSizeYbymL2g()))));
        return Unit.INSTANCE;
    }

    static final Unit PublicServiceAdScreen$lambda$72$lambda$62$lambda$58$lambda$55$lambda$54(MutableState mutableState, Rect it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit PublicServiceAdScreen$lambda$72$lambda$62$lambda$58$lambda$57$lambda$56(MutableState mutableState, Rect it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit PublicServiceAdScreen$lambda$72$lambda$62$lambda$60$lambda$59(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float clamp01 = SplashScreenKt.clamp01((mutableFloatState.getFloatValue() - AD_BUTTON) / AD_BADGE);
        graphicsLayer.setAlpha(clamp01);
        float easeOutBack = clamp01 > 0.0f ? SplashScreenKt.easeOutBack(clamp01) : 0.0f;
        graphicsLayer.setScaleX(SplashScreenKt.lerpF(0.72f, 1.0f, easeOutBack));
        graphicsLayer.setScaleY(SplashScreenKt.lerpF(0.72f, 1.0f, easeOutBack));
        return Unit.INSTANCE;
    }

    static final Rect PublicServiceAdScreen$lambda$72$lambda$64$lambda$63(MutableState mutableState, MutableState mutableState2, DrawScope GlyphAssembleCanvas) {
        Intrinsics.checkNotNullParameter(GlyphAssembleCanvas, "$this$GlyphAssembleCanvas");
        Rect PublicServiceAdScreen$lambda$35 = PublicServiceAdScreen$lambda$35(mutableState);
        if (PublicServiceAdScreen$lambda$35 == null) {
            return null;
        }
        return PublicServiceAdScreen$toCanvas(mutableState2, PublicServiceAdScreen$lambda$35);
    }

    static final Rect PublicServiceAdScreen$lambda$72$lambda$66$lambda$65(MutableState mutableState, MutableState mutableState2, DrawScope GlyphAssembleCanvas) {
        Intrinsics.checkNotNullParameter(GlyphAssembleCanvas, "$this$GlyphAssembleCanvas");
        Rect PublicServiceAdScreen$lambda$38 = PublicServiceAdScreen$lambda$38(mutableState);
        if (PublicServiceAdScreen$lambda$38 == null) {
            return null;
        }
        return PublicServiceAdScreen$toCanvas(mutableState2, PublicServiceAdScreen$lambda$38);
    }

    static final Rect PublicServiceAdScreen$lambda$72$lambda$68$lambda$67(MutableState mutableState, MutableState mutableState2, DrawScope GlyphAssembleCanvas) {
        Intrinsics.checkNotNullParameter(GlyphAssembleCanvas, "$this$GlyphAssembleCanvas");
        Rect PublicServiceAdScreen$lambda$41 = PublicServiceAdScreen$lambda$41(mutableState);
        if (PublicServiceAdScreen$lambda$41 == null) {
            return null;
        }
        return PublicServiceAdScreen$toCanvas(mutableState2, PublicServiceAdScreen$lambda$41);
    }

    static final DisposableEffectResult PublicServiceAdScreen$lambda$31$lambda$30(final MediaPlayer mediaPlayer, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.icq.wd.ui.screens.PublicServiceAdScreenKt$PublicServiceAdScreen$lambda$31$lambda$30$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                try {
                    MediaPlayer mediaPlayer2 = mediaPlayer;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.release();
                    }
                } catch (Exception unused) {
                }
            }
        };
    }
}
