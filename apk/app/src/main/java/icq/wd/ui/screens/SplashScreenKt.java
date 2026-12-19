package com.icq.wd.ui.screens;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Log;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.window.core.layout.WindowSizeClass;
import cd.s4;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.DrawBackdropModifierKt;
import com.kyant.backdrop.effects.BlurKt;
import com.kyant.backdrop.effects.LensKt;
import com.kyant.backdrop.highlight.Highlight;
import com.kyant.shapes.RoundedRectangle;
import com.icq.wd.components.AppTextKt;
import com.icq.wd.components.LiquidButtonKt;
import com.icq.wd.service.PulseFx;
import com.icq.wd.service.PulseSfx;
import com.icq.wd.service.SecureApiClient;
import com.icq.wd.ui.theme.Gold;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SplashScreen.kt */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0000\u001a \u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0002\u001a \u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0003H\u0000\u001a\u0015\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020 H\u0003¢\u0006\u0002\u0010!\u001a\u001a\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020&H\u0000\u001aE\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0003H\u0002¢\u0006\u0002\u00101\u001a\u0018\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0003H\u0002\u001aT\u00107\u001a\u00020\u001f*\u0002082\u0006\u00109\u001a\u00020#2\u0006\u00104\u001a\u0002052\u0006\u0010:\u001a\u00020;2\u0006\u00106\u001a\u00020\u00032\b\u0010<\u001a\u0004\u0018\u00010=2\b\b\u0002\u0010>\u001a\u00020&2\b\b\u0002\u0010?\u001a\u00020\u00032\b\b\u0002\u0010@\u001a\u00020\u0003H\u0000\u001a8\u0010A\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020 2\u0006\u00109\u001a\u00020#2\u0019\u0010B\u001a\u0015\u0012\u0004\u0012\u000208\u0012\u0006\u0012\u0004\u0018\u0001050C¢\u0006\u0002\bDH\u0003¢\u0006\u0002\u0010E\u001aE\u0010F\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\u0003H\u0002¢\u0006\u0002\u00101\u001a8\u0010H\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020 2\u0006\u00109\u001a\u00020#2\u0019\u0010I\u001a\u0015\u0012\u0004\u0012\u000208\u0012\u0006\u0012\u0004\u0018\u0001050C¢\u0006\u0002\bDH\u0003¢\u0006\u0002\u0010E\u001aO\u0010L\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010M\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020 2\b\b\u0002\u0010N\u001a\u00020O2\b\b\u0002\u0010>\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020Q2\b\b\u0002\u0010R\u001a\u00020\u0003H\u0003¢\u0006\u0004\bS\u0010T\u001a0\u0010U\u001a\u00020V2\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00032\u0006\u0010W\u001a\u00020\u00032\u0006\u0010X\u001a\u00020&2\u0006\u0010Y\u001a\u00020\u0003H\u0002\u001a<\u0010Z\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020 2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\2\u0017\u0010^\u001a\u0013\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020(0C¢\u0006\u0002\bDH\u0003¢\u0006\u0002\u0010_\u001a\u0015\u0010c\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020 H\u0003¢\u0006\u0002\u0010!\u001aK\u0010d\u001a\u00020\u001f2\u0006\u0010e\u001a\u00020f2\u000e\b\u0002\u0010g\u001a\b\u0012\u0004\u0012\u00020\u001f0h2\u000e\b\u0002\u0010i\u001a\b\u0012\u0004\u0012\u00020\u001f0h2\u0014\b\u0002\u0010j\u001a\u000e\u0012\u0004\u0012\u00020k\u0012\u0004\u0012\u00020\u001f0CH\u0007¢\u0006\u0002\u0010l\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r\"\u0010\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r\"\u0010\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r\"\u0010\u0010\u0010\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r\"\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010`\u001a\b\u0012\u0004\u0012\u00020b0aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006m²\u0006\n\u0010n\u001a\u00020(X\u008a\u008e\u0002²\u0006\n\u0010o\u001a\u00020(X\u008a\u008e\u0002²\u0006\f\u0010p\u001a\u0004\u0018\u000105X\u008a\u008e\u0002²\u0006\f\u0010q\u001a\u0004\u0018\u000105X\u008a\u008e\u0002²\u0006\f\u0010r\u001a\u0004\u0018\u00010kX\u008a\u008e\u0002²\u0006\f\u0010s\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\n\u0010t\u001a\u00020uX\u008a\u008e\u0002²\u0006\n\u0010v\u001a\u00020uX\u008a\u008e\u0002²\u0006\n\u0010w\u001a\u00020uX\u008a\u008e\u0002²\u0006\n\u0010x\u001a\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u0010y\u001a\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u0010z\u001a\u00020uX\u008a\u008e\u0002²\u0006\n\u0010{\u001a\u00020&X\u008a\u008e\u0002"}, d2 = {"TAG", "", "INTRO_SECONDS", "", "TITLE_IN", "TITLE_GHOST", "TITLE_SHATTER", "TITLE_LOCK", "TG_TAKEOFF", "TG_SOLID", "TG_DUST", "GoldColor", "Landroidx/compose/ui/graphics/Color;", "J", "GoldLight", "GoldDeep", "WarmWhite", "clamp01", "x", "easeOutCubic", "easeInOutCubic", "easeOutBack", "gauss", "t", "mu", "sigma", "lerpF", "a", s4.b, "k", "SplashIntro", "", "Landroidx/compose/runtime/MutableFloatState;", "(Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/Composer;I)V", "buildGlyphRig", "Lcom/icq/wd/ui/screens/GlyphRig;", "text", "targetCount", "", "glyphPos", "Landroidx/compose/ui/geometry/Offset;", TtmlNode.TAG_P, "Lcom/icq/wd/ui/screens/GlyphParticle;", "time", "tx", "ty", "cx", "cy", "minD", "(Lcom/icq/wd/ui/screens/GlyphParticle;FFFFFF)J", "glyphGradient", "Landroid/graphics/LinearGradient;", "rect", "Landroidx/compose/ui/geometry/Rect;", "alpha", "drawGlyphText", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "rig", "paint", "Landroid/graphics/Paint;", "shader", "Landroid/graphics/Shader;", TtmlNode.ATTR_TTS_COLOR, "dx", "clipRight", "GlyphTitleCanvas", "titleProvider", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/runtime/MutableFloatState;Lcom/icq/wd/ui/screens/GlyphRig;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "tgGlyphPos", "tw", "GlyphAssembleCanvas", "provider", "CircleShapeCompat", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "HudLabel", TtmlNode.START, "modifier", "Landroidx/compose/ui/Modifier;", TtmlNode.ATTR_TTS_FONT_SIZE, "Landroidx/compose/ui/unit/TextUnit;", "dur", "HudLabel-6Wf3Z0A", "(Ljava/lang/String;FLandroidx/compose/runtime/MutableFloatState;Landroidx/compose/ui/Modifier;JJFLandroidx/compose/runtime/Composer;II)V", "polyPath", "Landroidx/compose/ui/graphics/Path;", "r", "sides", "rotRad", "CanvasBackground", "particles", "", "Lcom/icq/wd/ui/screens/SplashParticle;", "focusProvider", "(Landroidx/compose/runtime/MutableFloatState;[Lcom/icq/wd/ui/screens/SplashParticle;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "SPLASH_SFX", "", "Lcom/icq/wd/ui/screens/SfxEvent;", "SplashSfx", "SplashScreen", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "onFinished", "Lkotlin/Function0;", "onExit", "onServerResponse", "Lcom/icq/wd/service/SecureApiClient$ServerResponse;", "(Lcom/kyant/backdrop/Backdrop;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "app", "rootPos", "logoCenter", "titleRect", "tgRect", "serverResult", "serverError", "serverDone", "", "showErrorDialog", "showBanDialog", "errorScale", "banScale", "introDone", "retryTrigger"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SplashScreenKt {
    private static final float INTRO_SECONDS = 10.5f;
    private static final String TAG = "Splash";
    private static final float TG_DUST = 9.4f;
    private static final float TG_SOLID = 8.55f;
    private static final float TG_TAKEOFF = 7.9f;
    private static final float TITLE_GHOST = 1.6f;
    private static final float TITLE_IN = 1.4f;
    private static final long GoldColor = ColorKt.Color(4291405900L);
    private static final long GoldLight = ColorKt.Color(4293975710L);
    private static final long GoldDeep = ColorKt.Color(4286209064L);
    private static final long WarmWhite = ColorKt.Color(4294964956L);
    private static final RoundedCornerShape CircleShapeCompat = RoundedCornerShapeKt.getCircleShape();
    private static final float TITLE_SHATTER = 2.2f;
    private static final float TITLE_LOCK = 4.4f;
    private static final List<SfxEvent> SPLASH_SFX = CollectionsKt.listOf((Object[]) new SfxEvent[]{new SfxEvent(2.05f, PulseFx.IMPACT, 0.0f, 0.0f, 12, null), new SfxEvent(TITLE_SHATTER, PulseFx.SHATTER, 0.0f, 0.0f, 12, null), new SfxEvent(3.3f, PulseFx.RISER, 1.05f, 0.0f, 8, null), new SfxEvent(TITLE_LOCK, PulseFx.LOCK, 0.0f, 0.0f, 12, null), new SfxEvent(7.4f, PulseFx.CHIME, 0.0f, 0.0f, 12, null), new SfxEvent(9.95f, PulseFx.FINALE, 0.0f, 0.0f, 12, null)});

    static final Unit CanvasBackground$lambda$114(MutableFloatState mutableFloatState, SplashParticle[] splashParticleArr, Function1 function1, int i, Composer composer, int i2) {
        CanvasBackground(mutableFloatState, splashParticleArr, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit GlyphAssembleCanvas$lambda$76(MutableFloatState mutableFloatState, GlyphRig glyphRig, Function1 function1, int i, Composer composer, int i2) {
        GlyphAssembleCanvas(mutableFloatState, glyphRig, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit GlyphTitleCanvas$lambda$69(MutableFloatState mutableFloatState, GlyphRig glyphRig, Function1 function1, int i, Composer composer, int i2) {
        GlyphTitleCanvas(mutableFloatState, glyphRig, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit HudLabel_6Wf3Z0A$lambda$79(String str, float f, MutableFloatState mutableFloatState, Modifier modifier, long j, long j2, float f2, int i, int i2, Composer composer, int i3) {
        m8410HudLabel6Wf3Z0A(str, f, mutableFloatState, modifier, j, j2, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$59(MutableFloatState mutableFloatState, int i, Composer composer, int i2) {
        SplashIntro(mutableFloatState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SplashScreen$lambda$209(Backdrop backdrop, Function0 function0, Function0 function02, Function1 function1, int i, int i2, Composer composer, int i3) {
        SplashScreen(backdrop, function0, function02, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SplashSfx$lambda$121(MutableFloatState mutableFloatState, int i, Composer composer, int i2) {
        SplashSfx(mutableFloatState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final float easeOutBack(float f) {
        float f2 = f - 1.0f;
        return (2.70158f * f2 * f2 * f2) + 1.0f + (1.70158f * f2 * f2);
    }

    private static final int glyphGradient$argb(int i, long j) {
        return i | (((int) j) & ViewCompat.MEASURED_SIZE_MASK);
    }

    public static final float lerpF(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    public static final float clamp01(float f) {
        return RangesKt.coerceIn(f, 0.0f, 1.0f);
    }

    public static final float easeOutCubic(float f) {
        return 1.0f - ((float) Math.pow(1.0f - f, 3.0d));
    }

    public static final float easeInOutCubic(float f) {
        return f < 0.5f ? 4.0f * f * f * f : 1.0f - (((float) Math.pow((f * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
    }

    private static final float gauss(float f, float f2, float f3) {
        float f4 = (f - f2) / f3;
        return (float) Math.exp((-0.5f) * f4 * f4);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x083e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0895  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x093f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x09c1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0a3b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0a47  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0af3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0b3b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0bff  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0cb5  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d29  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0da5  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0de3  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0df1  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0d2b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0cb7  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0c02  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0b3e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0af6  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0a4b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0654  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void SplashIntro(final androidx.compose.runtime.MutableFloatState r84, androidx.compose.runtime.Composer r85, final int r86) {
        /*
            Method dump skipped, instructions count: 3580
            To view this dump add '--comments-level debug' option
        */
        
    }

    private static final long SplashIntro$lambda$1(MutableState<Offset> mutableState) {
        return mutableState.getValue().m4504unboximpl();
    }

    private static final void SplashIntro$lambda$2(MutableState<Offset> mutableState, long j) {
        mutableState.setValue(Offset.m4483boximpl(j));
    }

    private static final long SplashIntro$lambda$4(MutableState<Offset> mutableState) {
        return mutableState.getValue().m4504unboximpl();
    }

    private static final void SplashIntro$lambda$5(MutableState<Offset> mutableState, long j) {
        mutableState.setValue(Offset.m4483boximpl(j));
    }

    private static final Rect SplashIntro$lambda$8(MutableState<Rect> mutableState) {
        return mutableState.getValue();
    }

    private static final Rect SplashIntro$lambda$12(MutableState<Rect> mutableState) {
        return mutableState.getValue();
    }

    static final Unit SplashIntro$lambda$16$lambda$15(MutableState mutableState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SplashIntro$lambda$2(mutableState, LayoutCoordinatesKt.positionInRoot(it));
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$18$lambda$17(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float gauss = gauss(mutableFloatState.getFloatValue(), 2.12f, 0.24f) + (gauss(mutableFloatState.getFloatValue(), 2.26f, 0.16f) * 0.55f) + (gauss(mutableFloatState.getFloatValue(), 4.44f, 0.2f) * 0.45f);
        if (gauss > 0.02f) {
            float f = graphicsLayer.mo405toPx0680j_4(Dp.m7522constructorimpl(7.0f)) * gauss;
            graphicsLayer.setTranslationX(((float) Math.sin(mutableFloatState.getFloatValue() * 73.0f)) * f);
            graphicsLayer.setTranslationY(((float) Math.cos(mutableFloatState.getFloatValue() * 91.0f)) * f * 0.7f);
        }
        return Unit.INSTANCE;
    }

    static final Offset SplashIntro$lambda$58$lambda$20$lambda$19(MutableState mutableState, MutableState mutableState2, DrawScope CanvasBackground) {
        long m4498minusMKHz9U;
        Intrinsics.checkNotNullParameter(CanvasBackground, "$this$CanvasBackground");
        long SplashIntro$lambda$4 = SplashIntro$lambda$4(mutableState);
        if (!Offset.m4491equalsimpl0(SplashIntro$lambda$4, Offset.INSTANCE.m4510getZeroF1C5BW0())) {
            m4498minusMKHz9U = Offset.m4498minusMKHz9U(SplashIntro$lambda$4, SplashIntro$lambda$1(mutableState2));
        } else {
            float intBitsToFloat = Float.intBitsToFloat((int) (CanvasBackground.mo5313getSizeNHjbRc() >> 32)) / 2.0f;
            float intBitsToFloat2 = Float.intBitsToFloat((int) (CanvasBackground.mo5313getSizeNHjbRc() & 4294967295L)) / 2.0f;
            m4498minusMKHz9U = Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L));
        }
        return Offset.m4483boximpl(m4498minusMKHz9U);
    }

    static final Rect SplashIntro$lambda$58$lambda$22$lambda$21(MutableState mutableState, MutableState mutableState2, DrawScope GlyphTitleCanvas) {
        Intrinsics.checkNotNullParameter(GlyphTitleCanvas, "$this$GlyphTitleCanvas");
        Rect SplashIntro$lambda$8 = SplashIntro$lambda$8(mutableState);
        if (SplashIntro$lambda$8 == null) {
            return null;
        }
        float left = SplashIntro$lambda$8.getLeft() - Float.intBitsToFloat((int) (SplashIntro$lambda$1(mutableState2) >> 32));
        float top = SplashIntro$lambda$8.getTop() - Float.intBitsToFloat((int) (SplashIntro$lambda$1(mutableState2) & 4294967295L));
        return new Rect(left, top, (SplashIntro$lambda$8.getRight() - SplashIntro$lambda$8.getLeft()) + left, (SplashIntro$lambda$8.getBottom() - SplashIntro$lambda$8.getTop()) + top);
    }

    static final Rect SplashIntro$lambda$58$lambda$24$lambda$23(MutableState mutableState, MutableState mutableState2, DrawScope GlyphAssembleCanvas) {
        Intrinsics.checkNotNullParameter(GlyphAssembleCanvas, "$this$GlyphAssembleCanvas");
        Rect SplashIntro$lambda$12 = SplashIntro$lambda$12(mutableState);
        if (SplashIntro$lambda$12 == null) {
            return null;
        }
        float left = SplashIntro$lambda$12.getLeft() - Float.intBitsToFloat((int) (SplashIntro$lambda$1(mutableState2) >> 32));
        float top = SplashIntro$lambda$12.getTop() - Float.intBitsToFloat((int) (SplashIntro$lambda$1(mutableState2) & 4294967295L));
        return new Rect(left, top, (SplashIntro$lambda$12.getRight() - SplashIntro$lambda$12.getLeft()) + left, (SplashIntro$lambda$12.getBottom() - SplashIntro$lambda$12.getTop()) + top);
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$27$lambda$26(MutableState mutableState, LayoutCoordinates c) {
        Intrinsics.checkNotNullParameter(c, "c");
        long positionInRoot = LayoutCoordinatesKt.positionInRoot(c);
        float mo6191getSizeYbymL2g = ((int) (c.mo6191getSizeYbymL2g() >> 32)) / 2.0f;
        float mo6191getSizeYbymL2g2 = ((int) (c.mo6191getSizeYbymL2g() & 4294967295L)) / 2.0f;
        SplashIntro$lambda$5(mutableState, Offset.m4499plusMKHz9U(positionInRoot, Offset.m4486constructorimpl((Float.floatToRawIntBits(mo6191getSizeYbymL2g) << 32) | (Float.floatToRawIntBits(mo6191getSizeYbymL2g2) & 4294967295L))));
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$41$lambda$29$lambda$28(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(clamp01((gauss(mutableFloatState.getFloatValue(), 2.12f, 0.42f) * 0.9f) + (mutableFloatState.getFloatValue() > 3.2f ? (((float) Math.sin((mutableFloatState.getFloatValue() - 3.2f) * 2.4f)) * 0.06f) + 0.12f : 0.0f)));
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$41$lambda$31$lambda$30(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(clamp01((mutableFloatState.getFloatValue() - 2.6f) / 0.9f) * 0.55f);
        graphicsLayer.setRotationZ(mutableFloatState.getFloatValue() * 40.0f);
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$41$lambda$33$lambda$32(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float clamp01 = clamp01((mutableFloatState.getFloatValue() - 2.05f) / 0.6f);
        float easeOutBack = clamp01 > 0.0f ? easeOutBack(clamp01) : 0.0f;
        graphicsLayer.setAlpha(clamp01((mutableFloatState.getFloatValue() - 2.05f) / 0.22f));
        graphicsLayer.setScaleX(lerpF(0.42f, 1.0f, easeOutBack));
        graphicsLayer.setScaleY(lerpF(0.42f, 1.0f, easeOutBack));
        graphicsLayer.setRotationZ(lerpF(-16.0f, 0.0f, easeOutCubic(clamp01)));
        if (mutableFloatState.getFloatValue() > 3.2f) {
            graphicsLayer.setTranslationY(((float) Math.sin((mutableFloatState.getFloatValue() - 3.2f) * 1.7f)) * graphicsLayer.mo405toPx0680j_4(Dp.m7522constructorimpl(4.0f)) * clamp01((mutableFloatState.getFloatValue() - 3.2f) / 0.6f));
        }
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$41$lambda$35$lambda$34(GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.mo4938setCompositingStrategyaDBOjCE(CompositingStrategy.INSTANCE.m4830getOffscreenNrFUSI());
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$41$lambda$37$lambda$36(MutableFloatState mutableFloatState, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        drawWithContent.drawContent();
        float clamp01 = clamp01((mutableFloatState.getFloatValue() - 2.05f) / 0.55f);
        if (clamp01 < 0.999f) {
            float m4562getMinDimensionimpl = (Size.m4562getMinDimensionimpl(drawWithContent.mo5313getSizeNHjbRc()) / 2.0f) * easeOutCubic(clamp01);
            if (m4562getMinDimensionimpl > 1.5f) {
                DrawScope.m5306drawRectAsUm42w$default(drawWithContent, Brush.Companion.m4691radialGradientP_VxKs$default(Brush.INSTANCE, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.m4729boximpl(Color.INSTANCE.m4776getWhite0d7_KjU())), TuplesKt.to(Float.valueOf(0.86f), Color.m4729boximpl(Color.INSTANCE.m4776getWhite0d7_KjU())), TuplesKt.to(Float.valueOf(1.0f), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()))}, drawWithContent.mo5312getCenterF1C5BW0(), m4562getMinDimensionimpl, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, BlendMode.INSTANCE.m4660getDstIn0nO6VwU(), 62, null);
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$41$lambda$40$lambda$39$lambda$38(MutableFloatState mutableFloatState, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float clamp01 = clamp01((mutableFloatState.getFloatValue() - 2.55f) / 0.8f);
        if (0.0f <= clamp01 && clamp01 <= 1.0f) {
            float easeInOutCubic = easeInOutCubic(clamp01);
            float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L));
            float f = 0.45f * intBitsToFloat;
            float lerpF = lerpF((-f) * TITLE_GHOST, (f * 0.6f) + intBitsToFloat, easeInOutCubic);
            float f2 = intBitsToFloat2 * 0.5f;
            float f3 = intBitsToFloat * 0.6f;
            float f4 = intBitsToFloat2 * 0.7f;
            float f5 = lerpF - f3;
            float f6 = f2 - f4;
            float f7 = lerpF + f3;
            float f8 = f2 + f4;
            DrawScope.m5298drawLine1RTmtNc$default(Canvas, Brush.Companion.m4689linearGradientmHitzGk$default(Brush.INSTANCE, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())), TuplesKt.to(Float.valueOf(0.5f), Color.m4729boximpl(Color.m4738copywmQWz5c$default(WarmWhite, 0.75f, 0.0f, 0.0f, 0.0f, 14, null))), TuplesKt.to(Float.valueOf(1.0f), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()))}, Offset.m4486constructorimpl((Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L)), 0, 8, (Object) null), Offset.m4486constructorimpl((Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L)), f, 0, null, 0.0f, null, 0, 496, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$43$lambda$42(MutableState mutableState, LayoutCoordinates c) {
        Intrinsics.checkNotNullParameter(c, "c");
        long positionInRoot = LayoutCoordinatesKt.positionInRoot(c);
        int i = (int) (positionInRoot >> 32);
        int i2 = (int) (positionInRoot & 4294967295L);
        mutableState.setValue(new Rect(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat(i) + ((int) (c.mo6191getSizeYbymL2g() >> 32)), Float.intBitsToFloat(i2) + ((int) (4294967295L & c.mo6191getSizeYbymL2g()))));
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$48$lambda$45$lambda$44(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float clamp01 = clamp01((mutableFloatState.getFloatValue() - 5.4f) / 0.6f);
        graphicsLayer.setAlpha(clamp01);
        graphicsLayer.setScaleX(easeOutCubic(clamp01));
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$48$lambda$47$lambda$46(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float clamp01 = clamp01((mutableFloatState.getFloatValue() - 5.8f) / 1.0f);
        graphicsLayer.setAlpha((0.0f > clamp01 || clamp01 > 1.0f) ? 0.0f : ((float) Math.sin(3.1415927f * clamp01)) * 0.95f);
        graphicsLayer.setTranslationX(lerpF(0.0f, graphicsLayer.mo405toPx0680j_4(Dp.m7522constructorimpl(163.0f)), easeInOutCubic(clamp01)));
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$50$lambda$49(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float clamp01 = clamp01((mutableFloatState.getFloatValue() - 6.3f) / 0.8f);
        graphicsLayer.setAlpha(clamp01);
        graphicsLayer.setTranslationY(lerpF(16.0f, 0.0f, easeOutCubic(clamp01)));
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$52$lambda$51(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(clamp01((mutableFloatState.getFloatValue() - 7.1f) / 0.8f));
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$54$lambda$53(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float clamp01 = clamp01((mutableFloatState.getFloatValue() - 7.4f) / 0.7f);
        graphicsLayer.setAlpha(0.92f * clamp01);
        graphicsLayer.setTranslationY(lerpF(14.0f, 0.0f, easeOutCubic(clamp01)));
        return Unit.INSTANCE;
    }

    static final Unit SplashIntro$lambda$58$lambda$57$lambda$56$lambda$55(MutableState mutableState, LayoutCoordinates c) {
        Intrinsics.checkNotNullParameter(c, "c");
        long positionInRoot = LayoutCoordinatesKt.positionInRoot(c);
        int i = (int) (positionInRoot >> 32);
        int i2 = (int) (positionInRoot & 4294967295L);
        mutableState.setValue(new Rect(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat(i) + ((int) (c.mo6191getSizeYbymL2g() >> 32)), Float.intBitsToFloat(i2) + ((int) (4294967295L & c.mo6191getSizeYbymL2g()))));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ GlyphRig buildGlyphRig$default(String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 950;
        }
        return buildGlyphRig(str, i);
    }

    public static final GlyphRig buildGlyphRig(String text, int i) {
        float f;
        Intrinsics.checkNotNullParameter(text, "text");
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setTextSize(160.0f);
        paint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float measureText = paint.measureText(text);
        int coerceAtLeast = RangesKt.coerceAtLeast((int) (measureText + 32.0f), 8);
        int coerceAtLeast2 = RangesKt.coerceAtLeast((int) ((fontMetrics.descent - fontMetrics.ascent) + 32.0f), 8);
        Bitmap createBitmap = Bitmap.createBitmap(coerceAtLeast, coerceAtLeast2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        float f2 = (coerceAtLeast - measureText) / 2.0f;
        float f3 = (-fontMetrics.ascent) + 16.0f;
        canvas.drawText(text, f2, f3, paint);
        int[] iArr = new int[coerceAtLeast * coerceAtLeast2];
        createBitmap.getPixels(iArr, 0, coerceAtLeast, 0, 0, coerceAtLeast, coerceAtLeast2);
        ArrayList arrayList = new ArrayList(4096);
        int i2 = -1;
        int i3 = -1;
        int i4 = coerceAtLeast2;
        int i5 = coerceAtLeast;
        for (int i6 = 0; i6 < coerceAtLeast2; i6 += 4) {
            int i7 = 0;
            while (i7 < coerceAtLeast) {
                float f4 = f3;
                if ((iArr[(i6 * coerceAtLeast) + i7] >>> 24) > 110) {
                    arrayList.add(new int[]{i7, i6});
                    if (i7 < i5) {
                        i5 = i7;
                    }
                    if (i7 > i2) {
                        i2 = i7;
                    }
                    if (i6 < i4) {
                        i4 = i6;
                    }
                    if (i6 > i3) {
                        i3 = i6;
                    }
                }
                i7 += 4;
                f3 = f4;
            }
        }
        float f5 = f3;
        if (i2 >= 0) {
            int i8 = i4;
            while (i4 <= i3) {
                int i9 = i4 * coerceAtLeast;
                int i10 = i5;
                while (i5 <= i2) {
                    if ((iArr[i9 + i5] >>> 24) > 110) {
                        if (i5 < i10) {
                            i10 = i5;
                        }
                        if (i5 > i2) {
                            i2 = i5;
                        }
                        if (i4 < i8) {
                            i8 = i4;
                        }
                        if (i4 > i3) {
                            i3 = i4;
                        }
                    }
                    i5++;
                }
                i4++;
                i5 = i10;
            }
            i4 = i8;
        }
        createBitmap.recycle();
        if (i2 < 0) {
            return new GlyphRig(new GlyphParticle[]{new GlyphParticle(0.5f, 0.5f, 0.0f, 0.4f, 0.0f, 0.0f, 0.3f, 1.0f, 0.3f, 0.6f, 0.0f, 1.5f, 0.5f, 0.5f)}, 1.0f, 1.0f, 0.0f, 0.0f, 160.0f, f2, f5, text);
        }
        float coerceAtLeast3 = RangesKt.coerceAtLeast((i2 - i5) + 1, 1.0f);
        float coerceAtLeast4 = RangesKt.coerceAtLeast((i3 - i4) + 1, 1.0f);
        Random random = new Random(20261105L);
        if (arrayList.size() > i) {
            for (int i11 = 0; i11 < i; i11++) {
                int nextInt = random.nextInt(arrayList.size() - i11) + i11;
                Object obj = arrayList.get(i11);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                arrayList.set(i11, arrayList.get(nextInt));
                arrayList.set(nextInt, (int[]) obj);
            }
        }
        int coerceAtMost = RangesKt.coerceAtMost(arrayList.size(), i);
        GlyphParticle[] glyphParticleArr = new GlyphParticle[coerceAtMost];
        for (int i12 = 0; i12 < coerceAtMost; i12++) {
            float f6 = (((int[]) arrayList.get(i12))[0] - i5) / coerceAtLeast3;
            float f7 = (((int[]) arrayList.get(i12))[1] - i4) / coerceAtLeast4;
            float nextFloat = random.nextFloat() * 0.18f;
            float nextFloat2 = (random.nextFloat() * 0.16f) + 0.34f;
            float nextFloat3 = (random.nextFloat() - 0.5f) * 1.35f;
            float nextFloat4 = random.nextFloat() * 6.283f;
            float nextFloat5 = (random.nextFloat() * 0.27f) + 0.15f;
            if (random.nextFloat() < 0.72f) {
                f = (random.nextFloat() * 1.05f) + 0.55f;
            } else {
                f = -((random.nextFloat() * 0.7f) + 0.25f);
            }
            glyphParticleArr[i12] = new GlyphParticle(f6, f7, nextFloat, nextFloat2, nextFloat3, nextFloat4, nextFloat5, f, (random.nextFloat() * 0.18f) + 0.24f, (random.nextFloat() * 0.22f) + 0.48f, (random.nextFloat() - 0.5f) * 0.7f, (random.nextFloat() * 1.35f) + 0.85f, random.nextFloat(), random.nextFloat());
        }
        return new GlyphRig(glyphParticleArr, coerceAtLeast3, coerceAtLeast4, i5, i4, 160.0f, f2, f5, text);
    }

    private static final long glyphPos(GlyphParticle glyphParticle, float f, float f2, float f3, float f4, float f5, float f6) {
        float dShatter = glyphParticle.getDShatter() + TITLE_SHATTER;
        if (f > dShatter) {
            float shatterDur = glyphParticle.getShatterDur() + dShatter;
            float f7 = f2 - f4;
            float f8 = f3 - f5;
            float angBias = (((float) Math.sqrt((double) ((f7 * f7) + (f8 * f8)))) < 1.0f ? glyphParticle.getAngBias() : (float) Math.atan2(f8, f7)) + glyphParticle.getAngOff();
            float radJit = glyphParticle.getRadJit() * f6;
            double d = angBias;
            float cos = f4 + (((float) Math.cos(d)) * radJit);
            float sin = f5 + (((float) Math.sin(d)) * radJit);
            if (f < shatterDur) {
                float easeOutCubic = easeOutCubic((f - dShatter) / glyphParticle.getShatterDur());
                float bend = ((f2 + cos) * 0.5f) - ((sin - f3) * glyphParticle.getBend());
                float bend2 = ((f3 + sin) * 0.5f) + ((cos - f2) * glyphParticle.getBend());
                float f9 = 1.0f - easeOutCubic;
                float f10 = f9 * f9;
                float f11 = f9 * 2.0f * easeOutCubic;
                float f12 = easeOutCubic * easeOutCubic;
                return Offset.m4486constructorimpl((Float.floatToRawIntBits(((f10 * f2) + (bend * f11)) + (cos * f12)) << 32) | (Float.floatToRawIntBits((f10 * f3) + (f11 * bend2) + (f12 * sin)) & 4294967295L));
            }
            float chaosDur = glyphParticle.getChaosDur() + shatterDur;
            if (f < chaosDur) {
                float orbitW = angBias + (glyphParticle.getOrbitW() * (f - shatterDur));
                float sin2 = radJit * ((((float) Math.sin(r0 * ((glyphParticle.getPhase() * 2.6f) + 3.2f))) * 0.13f) + 1.0f);
                double d2 = orbitW;
                return Offset.m4486constructorimpl((Float.floatToRawIntBits(f4 + (((float) Math.cos(d2)) * sin2)) << 32) | (Float.floatToRawIntBits(f5 + (((float) Math.sin(d2)) * sin2)) & 4294967295L));
            }
            float flightDur = glyphParticle.getFlightDur() + chaosDur;
            if (f < flightDur) {
                float orbitW2 = angBias + (glyphParticle.getOrbitW() * glyphParticle.getChaosDur());
                float sin3 = radJit * ((((float) Math.sin(glyphParticle.getChaosDur() * ((glyphParticle.getPhase() * 2.6f) + 3.2f))) * 0.13f) + 1.0f);
                double d3 = orbitW2;
                float cos2 = f4 + (((float) Math.cos(d3)) * sin3);
                float sin4 = f5 + (((float) Math.sin(d3)) * sin3);
                float easeInOutCubic = easeInOutCubic((f - chaosDur) / glyphParticle.getFlightDur());
                float bend3 = ((cos2 + f2) * 0.5f) - ((f3 - sin4) * glyphParticle.getBend());
                float bend4 = ((sin4 + f3) * 0.5f) + ((f2 - cos2) * glyphParticle.getBend());
                float f13 = 1.0f - easeInOutCubic;
                float f14 = f13 * f13;
                float f15 = f13 * 2.0f * easeInOutCubic;
                float f16 = easeInOutCubic * easeInOutCubic;
                return Offset.m4486constructorimpl((Float.floatToRawIntBits(((cos2 * f14) + (bend3 * f15)) + (f16 * f2)) << 32) | (Float.floatToRawIntBits((f14 * sin4) + (f15 * bend4) + (f16 * f3)) & 4294967295L));
            }
            float clamp01 = (1.0f - clamp01((f - flightDur) / 0.7f)) * 0.7f;
            return Offset.m4486constructorimpl((Float.floatToRawIntBits(f2 + (((float) Math.sin((23.0f * f) + (glyphParticle.getPhase() * 6.283f))) * clamp01)) << 32) | (Float.floatToRawIntBits(f3 + (((float) Math.cos((19.0f * f) + (glyphParticle.getPhase() * 6.283f))) * clamp01)) & 4294967295L));
        }
        float f17 = f < TITLE_IN ? 0.0f : 1.0f;
        return Offset.m4486constructorimpl((Float.floatToRawIntBits(f2 + ((((float) Math.sin((((glyphParticle.getPhase() * 3.0f) + 2.6f) * f) + (glyphParticle.getPhase() * 6.283f))) * 0.9f) * f17)) << 32) | (Float.floatToRawIntBits(f3 + (((float) Math.cos((f * ((glyphParticle.getPhase() * 3.0f) + 2.1f)) + (glyphParticle.getPhase() * 6.283f))) * 0.9f * f17)) & 4294967295L));
    }

    private static final LinearGradient glyphGradient(Rect rect, float f) {
        int coerceIn = RangesKt.coerceIn((int) (f * 255.0f), 0, 255) << 24;
        return new LinearGradient(rect.getLeft(), rect.getTop(), rect.getLeft(), rect.getBottom(), new int[]{glyphGradient$argb(coerceIn, 4294964956L), glyphGradient$argb(coerceIn, 4293975710L), glyphGradient$argb(coerceIn, 4291405900L), glyphGradient$argb(coerceIn, 4286209064L)}, new float[]{0.0f, 0.3f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
    }

    public static /* synthetic */ void drawGlyphText$default(DrawScope drawScope, GlyphRig glyphRig, Rect rect, Paint paint, float f, Shader shader, int i, float f2, float f3, int i2, Object obj) {
        drawGlyphText(drawScope, glyphRig, rect, paint, f, shader, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? 0.0f : f2, (i2 & 128) != 0 ? Float.MAX_VALUE : f3);
    }

    private static final void GlyphTitleCanvas(final MutableFloatState mutableFloatState, final GlyphRig glyphRig, final Function1<? super DrawScope, Rect> function1, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(192051156);
        ComposerKt.sourceInformation(startRestartGroup, "C(GlyphTitleCanvas)N(t,rig,titleProvider)841@32003L332,851@32411L9879,851@32369L9921:SplashScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(mutableFloatState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(glyphRig) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(192051156, i2, -1, "com.icq.wd.ui.screens.GlyphTitleCanvas (SplashScreen.kt:840)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -122426368, "CC(remember):SplashScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            Object obj = rememberedValue;
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Paint paint = new Paint(1);
                paint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                paint.setTextAlign(Paint.Align.LEFT);
                startRestartGroup.updateRememberedValue(paint);
                obj = paint;
            }
            final Paint paint2 = (Paint) obj;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -122403765, "CC(remember):SplashScreen.kt#9igjgp");
            boolean changedInstance = ((i2 & 14) == 4) | ((i2 & 896) == 256) | startRestartGroup.changedInstance(glyphRig) | startRestartGroup.changedInstance(paint2);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SplashScreenKt.GlyphTitleCanvas$lambda$68$lambda$67(MutableFloatState.this, function1, glyphRig, paint2, (DrawScope) obj2);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SplashScreenKt.GlyphTitleCanvas$lambda$69(MutableFloatState.this, glyphRig, function1, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0823  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit GlyphTitleCanvas$lambda$68$lambda$67(androidx.compose.runtime.MutableFloatState r59, kotlin.jvm.functions.Function1 r60, com.icq.wd.ui.screens.GlyphRig r61, android.graphics.Paint r62, androidx.compose.ui.graphics.drawscope.DrawScope r63) {
        /*
            Method dump skipped, instructions count: 2138
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    private static final long tgGlyphPos(GlyphParticle glyphParticle, float f, float f2, float f3, float f4, float f5, float f6) {
        float phase = (glyphParticle.getPhase() * 0.3f) + TG_TAKEOFF;
        float radJit = ((glyphParticle.getRadJit() * TITLE_IN) + 0.5f) * f6;
        float cos = f4 + (((float) Math.cos(glyphParticle.getAngBias())) * radJit);
        float sin = f5 + (((float) Math.sin(glyphParticle.getAngBias())) * radJit * 0.7f);
        if (f <= phase) {
            float sin2 = cos + (((float) Math.sin((((glyphParticle.getPhase() * 2.0f) + 1.7f) * f) + (glyphParticle.getPhase() * 6.283f))) * 1.2f);
            float cos2 = sin + (((float) Math.cos((((glyphParticle.getPhase() * 2.0f) + 1.3f) * f) + (glyphParticle.getPhase() * 6.283f))) * 1.2f);
            return Offset.m4486constructorimpl((Float.floatToRawIntBits(sin2) << 32) | (Float.floatToRawIntBits(cos2) & 4294967295L));
        }
        float phase2 = (glyphParticle.getPhase() * 0.3f) + 0.5f;
        float easeInOutCubic = easeInOutCubic(clamp01((f - phase) / phase2));
        float bend = ((cos + f2) * 0.5f) - ((f3 - sin) * glyphParticle.getBend());
        float bend2 = ((sin + f3) * 0.5f) + ((f2 - cos) * glyphParticle.getBend());
        float f7 = 1.0f - easeInOutCubic;
        float f8 = f7 * f7;
        float f9 = f7 * 2.0f * easeInOutCubic;
        float f10 = (cos * f8) + (bend * f9);
        float f11 = easeInOutCubic * easeInOutCubic;
        float f12 = f10 + (f11 * f2);
        float f13 = (f8 * sin) + (f9 * bend2) + (f11 * f3);
        if (easeInOutCubic < 1.0f) {
            float sin3 = f12 + (((float) Math.sin((((glyphParticle.getPhase() * 2.0f) + 1.7f) * f) + (glyphParticle.getPhase() * 6.283f))) * 1.2f * f7);
            float cos3 = f13 + (((float) Math.cos((((glyphParticle.getPhase() * 2.0f) + 1.3f) * f) + (glyphParticle.getPhase() * 6.283f))) * 1.2f * f7);
            return Offset.m4486constructorimpl((Float.floatToRawIntBits(sin3) << 32) | (Float.floatToRawIntBits(cos3) & 4294967295L));
        }
        float clamp01 = clamp01((f - (phase + phase2)) / 0.25f) * (1.0f - (clamp01((f - TG_DUST) / 0.7f) * 0.6f)) * 0.8f;
        float sin4 = f2 + (((float) Math.sin((21.0f * f) + (glyphParticle.getPhase() * 6.283f))) * clamp01);
        float cos4 = f3 + (((float) Math.cos((17.0f * f) + (glyphParticle.getPhase() * 6.283f))) * clamp01);
        return Offset.m4486constructorimpl((Float.floatToRawIntBits(sin4) << 32) | (Float.floatToRawIntBits(cos4) & 4294967295L));
    }

    private static final void GlyphAssembleCanvas(final MutableFloatState mutableFloatState, final GlyphRig glyphRig, final Function1<? super DrawScope, Rect> function1, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-773018038);
        ComposerKt.sourceInformation(startRestartGroup, "C(GlyphAssembleCanvas)N(t,rig,provider)1155@44468L332,1165@44876L4439,1165@44834L4481:SplashScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(mutableFloatState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(glyphRig) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-773018038, i2, -1, "com.icq.wd.ui.screens.GlyphAssembleCanvas (SplashScreen.kt:1154)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 159014070, "CC(remember):SplashScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            Object obj = rememberedValue;
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Paint paint = new Paint(1);
                paint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                paint.setTextAlign(Paint.Align.LEFT);
                startRestartGroup.updateRememberedValue(paint);
                obj = paint;
            }
            final Paint paint2 = (Paint) obj;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 159031233, "CC(remember):SplashScreen.kt#9igjgp");
            boolean changedInstance = ((i2 & 14) == 4) | ((i2 & 896) == 256) | startRestartGroup.changedInstance(glyphRig) | startRestartGroup.changedInstance(paint2);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SplashScreenKt.GlyphAssembleCanvas$lambda$75$lambda$74(MutableFloatState.this, function1, glyphRig, paint2, (DrawScope) obj2);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SplashScreenKt.GlyphAssembleCanvas$lambda$76(MutableFloatState.this, glyphRig, function1, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit GlyphAssembleCanvas$lambda$75$lambda$74(MutableFloatState mutableFloatState, Function1 function1, GlyphRig glyphRig, Paint paint, DrawScope Canvas) {
        float f;
        char c;
        DrawScope drawScope;
        Rect rect;
        GlyphParticle[] glyphParticleArr;
        int i;
        int i2;
        long j;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float floatValue = mutableFloatState.getFloatValue();
        if (floatValue < 7.84f) {
            return Unit.INSTANCE;
        }
        Rect rect2 = (Rect) function1.invoke(Canvas);
        if (rect2 == null) {
            return Unit.INSTANCE;
        }
        if (rect2.getRight() - rect2.getLeft() < 8.0f || rect2.getBottom() - rect2.getTop() < 8.0f) {
            return Unit.INSTANCE;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (rect2.m4524getCenterF1C5BW0() >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (rect2.m4524getCenterF1C5BW0() & 4294967295L));
        float right = rect2.getRight() - rect2.getLeft();
        float f2 = floatValue - TG_SOLID;
        float clamp01 = clamp01(f2 / 0.5f) * (floatValue > TG_SOLID ? (((float) Math.sin(2.6f * f2)) * 0.05f) + 0.15f : 0.0f);
        if (clamp01 > 0.01f) {
            f = right;
            c = 2;
            DrawScope.m5306drawRectAsUm42w$default(Canvas, Brush.Companion.m4690radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(GoldColor, clamp01 * 0.85f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), rect2.m4524getCenterF1C5BW0(), Math.max(right, rect2.getBottom() - rect2.getTop()) * 2.4f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        } else {
            f = right;
            c = 2;
        }
        if (floatValue >= TG_SOLID) {
            float clamp012 = clamp01(f2 / 0.45f);
            float clamp013 = clamp01(f2 / 0.3f);
            float left = rect2.getLeft() + (easeOutCubic(clamp012) * f);
            drawGlyphText$default(Canvas, glyphRig, rect2, paint, clamp013, glyphGradient(rect2, clamp013), 0, 0.0f, left, 96, null);
            rect = rect2;
            if (0.0f > clamp012 || clamp012 > 0.999f) {
                drawScope = Canvas;
            } else {
                float sin = (float) Math.sin(clamp012 * 3.1415927f);
                Brush.Companion companion = Brush.INSTANCE;
                Color[] colorArr = new Color[3];
                colorArr[0] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
                colorArr[1] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(WarmWhite, sin * 0.85f, 0.0f, 0.0f, 0.0f, 14, null));
                colorArr[c] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
                drawScope = Canvas;
                DrawScope.m5306drawRectAsUm42w$default(drawScope, Brush.Companion.m4686horizontalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) colorArr), left - 18.0f, left + 18.0f, 0, 8, (Object) null), Offset.m4486constructorimpl((Float.floatToRawIntBits(r3) << 32) | (Float.floatToRawIntBits(rect.getTop() - 4.0f) & 4294967295L)), Size.m4554constructorimpl((Float.floatToRawIntBits(36.0f) << 32) | (Float.floatToRawIntBits((rect.getBottom() - rect.getTop()) + 8.0f) & 4294967295L)), 0.0f, null, null, 0, 120, null);
            }
        } else {
            drawScope = Canvas;
            rect = rect2;
        }
        float clamp014 = clamp01((floatValue - 7.84f) / 0.35f);
        float clamp015 = clamp01((floatValue - TG_DUST) / 0.7f);
        GlyphParticle[] particles = glyphRig.getParticles();
        int length = particles.length;
        int i3 = 0;
        while (i3 < length) {
            GlyphParticle glyphParticle = particles[i3];
            float u = (glyphParticle.getU() * (rect.getRight() - rect.getLeft())) + rect.getLeft();
            float v = (glyphParticle.getV() * (rect.getBottom() - rect.getTop())) + rect.getTop();
            float f3 = floatValue;
            float f4 = intBitsToFloat;
            float f5 = intBitsToFloat2;
            float f6 = f;
            long tgGlyphPos = tgGlyphPos(glyphParticle, f3, u, v, f4, f5, f6);
            long tgGlyphPos2 = tgGlyphPos(glyphParticle, f3 - 0.045f, u, v, f4, f5, f6);
            float intBitsToFloat3 = Float.intBitsToFloat((int) (tgGlyphPos >> 32)) - Float.intBitsToFloat((int) (tgGlyphPos2 >> 32));
            float intBitsToFloat4 = Float.intBitsToFloat((int) (tgGlyphPos & 4294967295L)) - Float.intBitsToFloat((int) (tgGlyphPos2 & 4294967295L));
            float sqrt = (float) Math.sqrt((intBitsToFloat3 * intBitsToFloat3) + (intBitsToFloat4 * intBitsToFloat4));
            float phase = (glyphParticle.getPhase() * 0.3f) + TG_TAKEOFF;
            float phase2 = phase + 0.5f + (glyphParticle.getPhase() * 0.3f);
            float sin2 = (((float) Math.sin((((glyphParticle.getPhase() * 4.5f) + 3.4f) * f3) + (glyphParticle.getPhase() * 6.283f))) * 0.5f) + 0.5f;
            float f7 = (f3 < phase ? (sin2 * 0.3f) + 0.3f : f3 < phase2 ? (sin2 * 0.15f) + 0.85f : ((sin2 * 0.34f) + 0.3f) * (1.0f - (clamp015 * 0.55f))) * clamp014;
            if (f7 > 0.02f) {
                float clamp016 = (clamp01(sqrt / 13.0f) * 0.7f) + (glyphParticle.getHot() * 0.3f);
                long j2 = GoldLight;
                float m4745getRedimpl = Color.m4745getRedimpl(j2);
                long j3 = WarmWhite;
                long Color$default = ColorKt.Color$default(lerpF(m4745getRedimpl, Color.m4745getRedimpl(j3), clamp016), lerpF(Color.m4744getGreenimpl(j2), Color.m4744getGreenimpl(j3), clamp016), lerpF(Color.m4742getBlueimpl(j2), Color.m4742getBlueimpl(j3), clamp016), f7, null, 16, null);
                float f8 = drawScope.mo405toPx0680j_4(Dp.m7522constructorimpl(glyphParticle.getSizeDp())) * 0.7f;
                if (sqrt > TITLE_GHOST) {
                    i2 = i3;
                    i = length;
                    glyphParticleArr = particles;
                    DrawScope.m5299drawLineNGM6Ib0$default(drawScope, Color.m4738copywmQWz5c$default(Color$default, f7 * clamp01(sqrt / 9.0f) * 0.6f, 0.0f, 0.0f, 0.0f, 14, null), tgGlyphPos2, tgGlyphPos, f8 * 0.9f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), null, 0.0f, null, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
                    j = tgGlyphPos;
                } else {
                    glyphParticleArr = particles;
                    i = length;
                    i2 = i3;
                    j = tgGlyphPos;
                }
                DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Color$default, f8 * 0.55f, j, 0.0f, null, null, 0, 120, null);
                float f9 = f3 - phase2;
                if (f9 > -0.28f && f9 < 0.32f) {
                    float f10 = f9 / 0.1f;
                    float exp = (float) Math.exp((-0.5f) * f10 * f10);
                    if (exp > 0.05f) {
                        DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Color.m4738copywmQWz5c$default(j3, exp * 0.7f, 0.0f, 0.0f, 0.0f, 14, null), f8 * ((exp * 5.0f) + 1.0f), j, 0.0f, null, null, 0, 120, null);
                    }
                }
            } else {
                glyphParticleArr = particles;
                i = length;
                i2 = i3;
            }
            i3 = i2 + 1;
            drawScope = Canvas;
            floatValue = f3;
            intBitsToFloat = f4;
            intBitsToFloat2 = f5;
            length = i;
            particles = glyphParticleArr;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0069  */
    /* renamed from: HudLabel-6Wf3Z0A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8410HudLabel6Wf3Z0A(final java.lang.String r56, final float r57, final androidx.compose.runtime.MutableFloatState r58, androidx.compose.ui.Modifier r59, long r60, long r62, float r64, androidx.compose.runtime.Composer r65, final int r66, final int r67) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit HudLabel_6Wf3Z0A$lambda$78$lambda$77(MutableFloatState mutableFloatState, float f, float f2, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float clamp01 = clamp01((mutableFloatState.getFloatValue() - f) / f2);
        graphicsLayer.setAlpha(0.85f * clamp01);
        graphicsLayer.setTranslationY(lerpF(10.0f, 0.0f, easeOutCubic(clamp01)));
        return Unit.INSTANCE;
    }

    private static final Path polyPath(float f, float f2, float f3, int i, float f4) {
        Path Path = AndroidPath_androidKt.Path();
        for (int i2 = 0; i2 < i; i2++) {
            double d = (((i2 * 2.0f) * 3.1415927f) / i) + f4;
            float cos = (((float) Math.cos(d)) * f3) + f;
            float sin = (((float) Math.sin(d)) * f3) + f2;
            if (i2 == 0) {
                Path.moveTo(cos, sin);
            } else {
                Path.lineTo(cos, sin);
            }
        }
        Path.close();
        return Path;
    }

    private static final void CanvasBackground(final MutableFloatState mutableFloatState, final SplashParticle[] splashParticleArr, final Function1<? super DrawScope, Offset> function1, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-34186389);
        ComposerKt.sourceInformation(startRestartGroup, "C(CanvasBackground)N(t,particles,focusProvider)1336@50997L408,1350@51495L38657,1348@51439L38713:SplashScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(mutableFloatState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(splashParticleArr) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-34186389, i2, -1, "com.icq.wd.ui.screens.CanvasBackground (SplashScreen.kt:1334)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1506626851, "CC(remember):SplashScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            Object obj = rememberedValue;
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Paint paint = new Paint(1);
                paint.setColor(-991586);
                paint.setTypeface(Typeface.create(Typeface.MONOSPACE, 1));
                paint.setTextAlign(Paint.Align.RIGHT);
                paint.setLetterSpacing(0.1f);
                startRestartGroup.updateRememberedValue(paint);
                obj = paint;
            }
            final Paint paint2 = (Paint) obj;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1506681036, "CC(remember):SplashScreen.kt#9igjgp");
            boolean changedInstance = ((i2 & 14) == 4) | ((i2 & 896) == 256) | startRestartGroup.changedInstance(splashParticleArr) | startRestartGroup.changedInstance(paint2);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SplashScreenKt.CanvasBackground$lambda$113$lambda$112(MutableFloatState.this, function1, splashParticleArr, paint2, (DrawScope) obj2);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SplashScreenKt.CanvasBackground$lambda$114(MutableFloatState.this, splashParticleArr, function1, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit CanvasBackground$lambda$113$lambda$112(MutableFloatState mutableFloatState, Function1 function1, SplashParticle[] splashParticleArr, Paint paint, DrawScope Canvas) {
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        int i4;
        int i5;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int i6;
        long j;
        float f9;
        float f10;
        DrawScope drawScope;
        float f11;
        float f12;
        float f13;
        DrawScope drawScope2;
        DrawScope drawScope3;
        float f14;
        float f15;
        float f16;
        float f17;
        int i7;
        int i8;
        int i9;
        float f18;
        int i10;
        int i11;
        float f19;
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float floatValue = mutableFloatState.getFloatValue();
        float min = Math.min(Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L)));
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L));
        long m4504unboximpl = ((Offset) function1.invoke(Canvas)).m4504unboximpl();
        int i14 = (int) (m4504unboximpl >> 32);
        float intBitsToFloat3 = Float.intBitsToFloat(i14);
        int i15 = (int) (m4504unboximpl & 4294967295L);
        float intBitsToFloat4 = Float.intBitsToFloat(i15);
        DrawScope.m5307drawRectnJ9OG0$default(Canvas, Gold.INSTANCE.m8430getInk0d7_KjU(), 0L, 0L, 0.0f, null, null, 0, 126, null);
        float gauss = (gauss(floatValue, 1.2f, 1.5f) * 0.085f) + (floatValue > 3.6f ? 0.032f : 0.042f);
        int i16 = 0;
        while (true) {
            i = 2;
            i2 = 3;
            i3 = 1;
            f = 1.0f;
            if (i16 >= 3) {
                break;
            }
            float f20 = i16;
            float f21 = ((0.15f * f20) + 0.28f) * min;
            double d = (((0.028f * f20) + 0.055f) * floatValue) + (2.15f * f20);
            float cos = intBitsToFloat3 + (((float) Math.cos(d)) * f21 * 1.1f);
            float sin = intBitsToFloat4 + (((float) Math.sin(d)) * f21 * 0.72f);
            float f22 = min * ((0.11f * f20) + 0.34f);
            float f23 = gauss * (1.0f - (f20 * 0.25f));
            if (f23 > 0.004f) {
                Brush.Companion companion = Brush.INSTANCE;
                Color[] colorArr = new Color[2];
                colorArr[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(i16 == 1 ? GoldLight : GoldColor, f23, 0.0f, 0.0f, 0.0f, 14, null));
                colorArr[1] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
                i13 = i16;
                DrawScope.m5306drawRectAsUm42w$default(Canvas, Brush.Companion.m4690radialGradientP_VxKs$default(companion, CollectionsKt.listOf((Object[]) colorArr), Offset.m4486constructorimpl((Float.floatToRawIntBits(cos) << 32) | (Float.floatToRawIntBits(sin) & 4294967295L)), f22, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
            } else {
                i13 = i16;
            }
            i16 = i13 + 1;
        }
        DrawScope drawScope4 = Canvas;
        Unit unit = Unit.INSTANCE;
        float clamp01 = clamp01((floatValue - 0.55f) / 0.7f) * (1.0f - clamp01((floatValue - 2.45f) / 0.35f));
        float f24 = 0.0f;
        if (clamp01 > 0.01f) {
            float f25 = intBitsToFloat2 * 0.7f;
            float f26 = intBitsToFloat / 2.0f;
            int i17 = 1;
            while (i17 < 11) {
                float f27 = i17 / 10.0f;
                float f28 = f25 + ((intBitsToFloat2 - f25) * ((f27 * f27 * 0.92f) + (0.08f * f27)));
                DrawScope.m5299drawLineNGM6Ib0$default(drawScope4, Color.m4738copywmQWz5c$default(GoldColor, 0.13f * clamp01 * f27, 0.0f, 0.0f, 0.0f, 14, null), Offset.m4486constructorimpl((Float.floatToRawIntBits(f24) << 32) | (Float.floatToRawIntBits(f28) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(f28) & 4294967295L)), drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl((f27 * 1.1f) + 0.7f)), 0, null, 0.0f, null, 0, 496, null);
                i17++;
                i = 2;
                i2 = 3;
                floatValue = floatValue;
                f = 1.0f;
                f24 = 0.0f;
                i3 = 1;
                intBitsToFloat4 = intBitsToFloat4;
            }
            f2 = intBitsToFloat4;
            i4 = i;
            int i18 = i2;
            i5 = i3;
            f3 = f;
            f4 = f24;
            f5 = floatValue;
            f7 = 0.3f;
            int i19 = -6;
            while (i19 < 7) {
                DrawScope.m5299drawLineNGM6Ib0$default(drawScope4, Color.m4738copywmQWz5c$default(GoldColor, 0.1f * clamp01 * (f3 - (Math.abs(i19) / 7.0f)), 0.0f, 0.0f, 0.0f, 14, null), Offset.m4486constructorimpl((Float.floatToRawIntBits(f26) << 32) | (Float.floatToRawIntBits(f25) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f26 + (i19 * (intBitsToFloat / 6.4f))) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L)), drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl(f3)), 0, null, 0.0f, null, 0, 496, null);
                i19++;
                drawScope4 = Canvas;
            }
            Brush.Companion companion2 = Brush.INSTANCE;
            Color[] colorArr2 = new Color[i18];
            colorArr2[0] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            colorArr2[i5] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(GoldLight, clamp01 * 0.3f, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr2[i4] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            f6 = intBitsToFloat;
            drawScope4 = Canvas;
            DrawScope.m5306drawRectAsUm42w$default(drawScope4, Brush.Companion.m4686horizontalGradient8A3gB4$default(companion2, CollectionsKt.listOf((Object[]) colorArr2), 0.0f, intBitsToFloat, 0, 8, (Object) null), Offset.m4486constructorimpl((Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f25 - f3) & 4294967295L)), Size.m4554constructorimpl((Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(2.0f) & 4294967295L)), 0.0f, null, null, 0, 120, null);
        } else {
            f2 = intBitsToFloat4;
            i4 = 2;
            i5 = 1;
            f3 = 1.0f;
            f4 = 0.0f;
            f5 = floatValue;
            f6 = intBitsToFloat;
            f7 = 0.3f;
        }
        Unit unit2 = Unit.INSTANCE;
        int i20 = 0;
        while (true) {
            if (i20 >= i4) {
                break;
            }
            float f29 = (f5 - (i20 != 0 ? 1.15f : 0.4f)) / 0.85f;
            if (f4 > f29 || f29 > f3) {
                i12 = i20;
            } else {
                float easeInOutCubic = easeInOutCubic(f29);
                float f30 = f6 * (i20 == 0 ? 0.08f : 0.94f);
                float f31 = i20;
                float f32 = ((0.07f * f31) + 0.1f) * intBitsToFloat2;
                float f33 = f6 * (i20 == 0 ? 0.78f : 0.22f);
                float f34 = ((f31 * 0.05f) + f7) * intBitsToFloat2;
                float lerpF = lerpF(f30, f33, easeInOutCubic);
                float lerpF2 = lerpF(f32, f34, easeInOutCubic);
                float f35 = f33 - f30;
                float f36 = f34 - f32;
                float coerceAtLeast = RangesKt.coerceAtLeast((float) Math.sqrt((f35 * f35) + (f36 * f36)), f3);
                float sin2 = ((float) Math.sin(clamp01(f29) * 3.1415927f)) * 0.55f;
                i12 = i20;
                DrawScope.m5299drawLineNGM6Ib0$default(drawScope4, Color.m4738copywmQWz5c$default(WarmWhite, sin2, 0.0f, 0.0f, 0.0f, 14, null), Offset.m4486constructorimpl((Float.floatToRawIntBits(lerpF) << 32) | (Float.floatToRawIntBits(lerpF2) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(lerpF - ((f35 / coerceAtLeast) * 96.0f)) << 32) | (Float.floatToRawIntBits(lerpF2 - ((f36 / coerceAtLeast) * 96.0f)) & 4294967295L)), drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl(1.8f)), StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), null, 0.0f, null, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
                DrawScope.m5294drawCircleVaOC9Bg$default(drawScope4, Color.m4738copywmQWz5c$default(GoldLight, sin2 * 0.85f, 0.0f, 0.0f, 0.0f, 14, null), drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl(2.6f)), Offset.m4486constructorimpl((Float.floatToRawIntBits(lerpF) << 32) | (Float.floatToRawIntBits(lerpF2) & 4294967295L)), 0.0f, null, null, 0, 120, null);
            }
            i20 = i12 + 1;
            i4 = 2;
            f3 = 1.0f;
        }
        Unit unit3 = Unit.INSTANCE;
        float f37 = f5 - 0.1f;
        char c = 0;
        float clamp012 = clamp01(f37 / 0.5f) * (1.0f - clamp01((f5 - 1.9f) / 0.2f));
        if (clamp012 > 0.01f) {
            float sin3 = (((float) Math.sin(9.0f * f5)) * 0.5f) + 0.5f;
            f8 = 0.55f;
            i6 = 4;
            f9 = 0.45f;
            DrawScope.m5294drawCircleVaOC9Bg$default(drawScope4, Color.m4738copywmQWz5c$default(WarmWhite, clamp012 * 0.85f, 0.0f, 0.0f, 0.0f, 14, null), drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl((sin3 * TITLE_GHOST) + 2.0f)), m4504unboximpl, 0.0f, null, null, 0, 120, null);
            DrawScope.m5294drawCircleVaOC9Bg$default(drawScope4, Color.m4738copywmQWz5c$default(GoldLight, clamp012 * 0.55f, 0.0f, 0.0f, 0.0f, 14, null), drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl((sin3 * 4.0f) + 7.0f)), m4504unboximpl, 0.0f, new Stroke(drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl(1.1f)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
            for (int i21 = 0; i21 < 2; i21++) {
                float f38 = ((((f37 / 0.62f) + (i21 * 0.5f)) % 1.0f) + 1.0f) % 1.0f;
                DrawScope.m5294drawCircleVaOC9Bg$default(drawScope4, Color.m4738copywmQWz5c$default(GoldColor, (1.0f - f38) * f7 * clamp012, 0.0f, 0.0f, 0.0f, 14, null), 0.24f * f38 * min, m4504unboximpl, 0.0f, new Stroke(drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl(1.2f)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
            }
            j = m4504unboximpl;
            float f39 = drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl(16.0f));
            long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(GoldLight, clamp012 * 0.45f, 0.0f, 0.0f, 0.0f, 14, null);
            int i22 = 0;
            while (i22 < 4) {
                double d2 = i22 * 1.5707964f;
                float cos2 = (float) Math.cos(d2);
                float sin4 = (float) Math.sin(d2);
                DrawScope.m5299drawLineNGM6Ib0$default(drawScope4, m4738copywmQWz5c$default, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat(i14) + (drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl(8.0f)) * cos2)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i15) + (drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl(8.0f)) * sin4)) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat(i14) + (cos2 * f39)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i15) + (sin4 * f39)) & 4294967295L)), drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl(1.2f)), StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), null, 0.0f, null, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
                i22++;
                c = 0;
            }
        } else {
            f8 = 0.55f;
            i6 = 4;
            j = m4504unboximpl;
            f9 = 0.45f;
        }
        Unit unit4 = Unit.INSTANCE;
        float clamp013 = clamp01((f5 - 1.2f) / f7) * (1.0f - clamp01((f5 - 1.94f) / 0.14f));
        if (clamp013 > 0.02f) {
            int i23 = 0;
            while (i23 < i6) {
                float f40 = i23;
                float sin5 = (((float) Math.sin((f5 * 47.0f) + (2.7f * f40))) * 0.5f) + 0.5f;
                if (sin5 >= f9) {
                    double sin6 = ((((90.0f * f40) + 20.0f) + (((float) Math.sin((f5 * 3.0f) + f40)) * 13.0f)) * 3.1415927f) / 180.0f;
                    float cos3 = (float) Math.cos(sin6);
                    float sin7 = (float) Math.sin(sin6);
                    float f41 = -sin7;
                    float f42 = 0.32f * min;
                    float f43 = 0.05f * min;
                    Path Path = AndroidPath_androidKt.Path();
                    Path.moveTo(Float.intBitsToFloat(i14) + (cos3 * f42), Float.intBitsToFloat(i15) + (sin7 * f42));
                    int i24 = i5;
                    while (i24 < 5) {
                        float lerpF3 = lerpF(f42, f43, i24 / 5.0f);
                        float sin8 = ((float) Math.sin((61.0f * f5) + (5.0f * f40) + (r11 * 3.1f))) * min * 0.035f;
                        Path.lineTo(Float.intBitsToFloat(i14) + (cos3 * lerpF3) + (f41 * sin8), Float.intBitsToFloat(i15) + (lerpF3 * sin7) + (sin8 * cos3));
                        i24++;
                        f5 = f5;
                    }
                    f19 = f5;
                    Path.lineTo(Float.intBitsToFloat(i14) + (cos3 * f43), Float.intBitsToFloat(i15) + (sin7 * f43));
                    DrawScope.m5303drawPathLG529CI$default(drawScope4, Path, Color.m4738copywmQWz5c$default(WarmWhite, clamp013 * 0.7f * sin5, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, new Stroke(drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl(TITLE_GHOST)), 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
                    DrawScope.m5303drawPathLG529CI$default(drawScope4, Path, Color.m4738copywmQWz5c$default(GoldColor, clamp013 * f7 * sin5, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, new Stroke(drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl(4.5f)), 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
                } else {
                    f19 = f5;
                }
                i23++;
                f5 = f19;
                i6 = 4;
            }
        }
        float f44 = f5;
        Unit unit5 = Unit.INSTANCE;
        int i25 = 0;
        while (true) {
            f10 = 0.8f;
            if (i25 >= 90) {
                break;
            }
            float f45 = i25 * 0.618034f;
            double d3 = ((((3600.0f * f45) % 360.0f) + (f44 * (i25 % 3 == 0 ? 1.1f : -0.45f))) * 3.141592653589793d) / 180.0d;
            double d4 = ((((7.31f * f45) % 1.0f) * 0.8f) + 0.2f) * min * 0.62f;
            DrawScope.m5294drawCircleVaOC9Bg$default(drawScope4, Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), (((((float) Math.sin((f44 * ((((13.0f * f45) % 1.0f) * TITLE_SHATTER) + 1.0f)) + (TG_DUST * f45))) * 0.5f) + 0.5f) * 0.15f) + 0.06f, 0.0f, 0.0f, 0.0f, 14, null), drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl((((f45 * 5.0f) % 1.0f) * 0.9f) + 0.7f)) * 0.5f, Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat3 + ((float) (Math.cos(d3) * d4))) << 32) | (Float.floatToRawIntBits(f2 + ((float) (Math.sin(d3) * d4))) & 4294967295L)), 0.0f, null, null, 0, 120, null);
            i25++;
        }
        Unit unit6 = Unit.INSTANCE;
        float clamp014 = clamp01((f44 - 0.25f) / 1.3f);
        if (f44 > 0.25f && clamp014 < 1.0f) {
            float easeInOutCubic2 = f6 * easeInOutCubic(clamp014);
            float sin9 = ((float) Math.sin(clamp014 * 3.1415927f)) * f8;
            float f46 = drawScope4.mo405toPx0680j_4(Dp.m7522constructorimpl(90.0f));
            Brush.Companion companion3 = Brush.INSTANCE;
            Color[] colorArr3 = new Color[3];
            colorArr3[0] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            colorArr3[i5] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(GoldLight, sin9, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr3[2] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            float f47 = f46 / 2.0f;
            DrawScope.m5306drawRectAsUm42w$default(drawScope4, Brush.Companion.m4686horizontalGradient8A3gB4$default(companion3, CollectionsKt.listOf((Object[]) colorArr3), easeInOutCubic2 - f47, easeInOutCubic2 + f47, 0, 8, (Object) null), Offset.m4486constructorimpl((Float.floatToRawIntBits(r8) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L)), Size.m4554constructorimpl((Float.floatToRawIntBits(f46) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L)), 0.0f, null, null, 0, 120, null);
        }
        Unit unit7 = Unit.INSTANCE;
        float f48 = f44;
        float f49 = f8;
        float gauss2 = (gauss(f48, 2.1f, 1.05f) * 0.2f) + (gauss(f48, f49, f49) * 0.05f) + (f48 > 3.2f ? (((float) Math.sin((f48 - 3.2f) * 2.6f)) * 0.03f) + 0.07f : f4);
        if (gauss2 > 0.003f) {
            Brush.Companion companion4 = Brush.INSTANCE;
            Color[] colorArr4 = new Color[2];
            colorArr4[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(GoldColor, gauss2, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr4[i5] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            drawScope = Canvas;
            DrawScope.m5306drawRectAsUm42w$default(drawScope, Brush.Companion.m4690radialGradientP_VxKs$default(companion4, CollectionsKt.listOf((Object[]) colorArr4), j, min * 0.78f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        } else {
            drawScope = Canvas;
        }
        Unit unit8 = Unit.INSTANCE;
        if (0.35f > f48 || f48 > 2.05f) {
            f11 = 0.8f;
            f12 = f48;
            f13 = 0.5f;
            if (f12 > 2.05f) {
                float clamp015 = clamp01((f12 - 2.05f) / 0.9f);
                if (clamp015 < 1.0f) {
                    int i26 = 0;
                    while (i26 < 44) {
                        float f50 = 0.317f * i26;
                        double d5 = ((((r4 * 137.508f) + 21.0f) % 360.0f) * 3.141592653589793d) / 180.0d;
                        float cos4 = (float) Math.cos(d5);
                        float sin10 = (float) Math.sin(d5);
                        float lerpF4 = lerpF(0.12f * min, (((f50 % 1.0f) * 0.35f) + 0.55f) * min, easeOutCubic(clamp015));
                        float f51 = 1.0f - clamp015;
                        long m4738copywmQWz5c$default2 = Color.m4738copywmQWz5c$default(GoldLight, f51 * f9, 0.0f, 0.0f, 0.0f, 14, null);
                        long m4486constructorimpl = Offset.m4486constructorimpl((Float.floatToRawIntBits(f2 + (sin10 * lerpF4)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3 + (cos4 * lerpF4)) << 32));
                        float f52 = lerpF4 + (0.08f * min * f51);
                        DrawScope.m5299drawLineNGM6Ib0$default(drawScope, m4738copywmQWz5c$default2, m4486constructorimpl, Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat3 + (cos4 * f52)) << 32) | (Float.floatToRawIntBits(f2 + (sin10 * f52)) & 4294967295L)), drawScope.mo405toPx0680j_4(Dp.m7522constructorimpl((f51 * TITLE_GHOST) + 0.4f)), StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), null, 0.0f, null, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
                        i26++;
                        drawScope = Canvas;
                    }
                }
            }
        } else {
            float sin11 = (float) Math.sin(clamp01((f48 - 0.35f) / 1.7f) * 3.1415927f);
            int i27 = 0;
            while (i27 < 44) {
                float f53 = 0.317f * i27;
                double d6 = ((((r3 * 137.508f) + 21.0f) % 360.0f) * 3.141592653589793d) / 180.0d;
                float cos5 = (float) Math.cos(d6);
                float sin12 = (float) Math.sin(d6);
                float f54 = (((((((f53 % 1.0f) * 0.5f) + 0.5f) * f48) + f53) % 1.0f) + 1.0f) % 1.0f;
                float lerpF5 = lerpF(0.74f * min, 0.13f * min, f54);
                float f55 = 1.0f - f54;
                long m4738copywmQWz5c$default3 = Color.m4738copywmQWz5c$default(GoldLight, sin11 * ((f55 * 0.55f) + 0.1f), 0.0f, 0.0f, 0.0f, 14, null);
                long m4486constructorimpl2 = Offset.m4486constructorimpl((Float.floatToRawIntBits(f2 + (sin12 * lerpF5)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3 + (cos5 * lerpF5)) << 32));
                float f56 = lerpF5 + (((0.14f * f55) + 0.05f) * min * sin11);
                DrawScope.m5299drawLineNGM6Ib0$default(drawScope, m4738copywmQWz5c$default3, m4486constructorimpl2, Offset.m4486constructorimpl((Float.floatToRawIntBits(f2 + (sin12 * f56)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3 + (cos5 * f56)) << 32)), drawScope.mo405toPx0680j_4(Dp.m7522constructorimpl((f55 * 1.5f) + 0.9f)), StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), null, 0.0f, null, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
                f48 = f48;
                i27++;
                f10 = f10;
                sin11 = sin11;
            }
            f11 = f10;
            f12 = f48;
            f13 = 0.5f;
        }
        Unit unit9 = Unit.INSTANCE;
        SplashParticle[] splashParticleArr2 = splashParticleArr;
        int length = splashParticleArr2.length;
        int i28 = 0;
        while (i28 < length) {
            SplashParticle splashParticle = splashParticleArr2[i28];
            float easeInOutCubic3 = easeInOutCubic(clamp01(((f12 - 0.15f) - splashParticle.getDelay()) / 1.45f));
            float f57 = f4;
            double angle = splashParticle.getAngle() + ((splashParticle.getSpeed() >= f4 ? 1.0f : -1.0f) * (1.0f - easeInOutCubic3) * 4.6f) + (RangesKt.coerceAtLeast(f12 - 1.7f, f57) * splashParticle.getSpeed() * 0.3d);
            double lerpF6 = lerpF(splashParticle.getDist0() * min * 0.64f, (splashParticle.getDriftR() * min * f9) + (((float) Math.sin((f12 * (splashParticle.getPhase() + f11)) + (splashParticle.getPhase() * 6.28f))) * min * 0.012f), easeInOutCubic3);
            float cos6 = intBitsToFloat3 + ((float) (Math.cos(angle) * lerpF6));
            float sin13 = f2 + ((float) (Math.sin(angle) * lerpF6));
            if (easeInOutCubic3 < 0.999f && f12 > 0.15f) {
                float f58 = cos6 - intBitsToFloat3;
                float f59 = sin13 - f2;
                float coerceAtLeast2 = RangesKt.coerceAtLeast((float) Math.sqrt((f58 * f58) + (f59 * f59)), 1.0f);
                double d7 = easeInOutCubic3 * 3.1415927f;
                f18 = f13;
                float sin14 = 0.11f * min * ((float) Math.sin(d7));
                float sin15 = (((float) Math.sin(d7)) * 0.85f) + 0.15f;
                if (sin14 > 1.0f) {
                    i10 = length;
                    f4 = 0.0f;
                    i11 = i28;
                    DrawScope.m5299drawLineNGM6Ib0$default(Canvas, Color.m4738copywmQWz5c$default(GoldLight, sin15 * f11, 0.0f, 0.0f, 0.0f, 14, null), Offset.m4486constructorimpl((Float.floatToRawIntBits(sin13) & 4294967295L) | (Float.floatToRawIntBits(cos6) << 32)), Offset.m4486constructorimpl((Float.floatToRawIntBits(cos6 - ((f58 / coerceAtLeast2) * sin14)) << 32) | (Float.floatToRawIntBits(sin13 - ((f59 / coerceAtLeast2) * sin14)) & 4294967295L)), Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(splashParticle.getSizeDp())) * 0.9f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), null, 0.0f, null, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
                } else {
                    i10 = length;
                    i11 = i28;
                    f4 = 0.0f;
                }
            } else {
                f18 = f13;
                i10 = length;
                i11 = i28;
                f4 = f57;
                DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Color.m4738copywmQWz5c$default(GoldLight, (((((float) Math.sin((((splashParticle.getPhase() * 2.4f) + TITLE_GHOST) * f12) + (splashParticle.getPhase() * 6.28f))) * f18) + f18) * f9) + f7, 0.0f, 0.0f, 0.0f, 14, null), Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(splashParticle.getSizeDp())) * 0.55f, Offset.m4486constructorimpl((Float.floatToRawIntBits(cos6) << 32) | (Float.floatToRawIntBits(sin13) & 4294967295L)), 0.0f, null, null, 0, 120, null);
            }
            i28 = i11 + 1;
            splashParticleArr2 = splashParticleArr;
            length = i10;
            f13 = f18;
        }
        float f60 = f13;
        float clamp016 = clamp01((f12 - 1.05f) / 0.7f) * (1.0f - clamp01((f12 - 3.0f) / 0.6f));
        if (clamp016 > f4) {
            Brush.Companion companion5 = Brush.INSTANCE;
            Color[] colorArr5 = new Color[4];
            colorArr5[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(WarmWhite, clamp016 * 0.22f, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr5[i5] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(GoldColor, clamp016 * 0.1f, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr5[2] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            colorArr5[3] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            long m4486constructorimpl3 = Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat3 - r9) << 32) | (Float.floatToRawIntBits(f2 - r9) & 4294967295L));
            float f61 = min * f7 * 2.0f;
            drawScope2 = Canvas;
            DrawScope.m5291drawArcillE91I$default(drawScope2, Brush.Companion.m4692sweepGradientUv8p0NA$default(companion5, CollectionsKt.listOf((Object[]) colorArr5), 0L, 2, (Object) null), f12 * 140.0f, 72.0f, true, m4486constructorimpl3, Size.m4554constructorimpl((Float.floatToRawIntBits(f61) << 32) | (Float.floatToRawIntBits(f61) & 4294967295L)), 0.0f, null, null, 0, 960, null);
        } else {
            drawScope2 = Canvas;
        }
        Unit unit10 = Unit.INSTANCE;
        if (f12 > 0.9f) {
            float easeOutCubic = easeOutCubic(clamp01((f12 - 0.9f) / 1.05f));
            float f62 = easeOutCubic * min * f7;
            float gauss3 = ((gauss(f12, 2.08f, f9) * 0.75f) + 0.18f) * (f12 < 2.05f ? RangesKt.coerceAtLeast(easeOutCubic, 0.05f) : 1.0f);
            long m4486constructorimpl4 = Offset.m4486constructorimpl((Float.floatToRawIntBits(f2 - f62) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3 - f62) << 32));
            float f63 = f62 * 2.0f;
            long m4554constructorimpl = Size.m4554constructorimpl((Float.floatToRawIntBits(f63) & 4294967295L) | (Float.floatToRawIntBits(f63) << 32));
            float f64 = drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f));
            int m5114getRoundKaPHkGw = StrokeCap.INSTANCE.m5114getRoundKaPHkGw();
            PathEffect.Companion companion6 = PathEffect.INSTANCE;
            float f65 = drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(34.0f));
            float f66 = drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(16.0f));
            float[] fArr = new float[2];
            fArr[0] = f65;
            fArr[i5] = f66;
            DrawScope.m5292drawArcyD3GUKo$default(drawScope2, Color.m4738copywmQWz5c$default(GoldColor, gauss3, 0.0f, 0.0f, 0.0f, 14, null), 95.0f * f12, 275.0f, false, m4486constructorimpl4, m4554constructorimpl, 0.0f, new Stroke(f64, 0.0f, m5114getRoundKaPHkGw, 0, companion6.dashPathEffect(fArr, f12 * 60.0f), 10, null), null, 0, 832, null);
            float f67 = -f12;
            long m4486constructorimpl5 = Offset.m4486constructorimpl((Float.floatToRawIntBits(f2 - r26) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3 - r26) << 32));
            float f68 = f62 * 0.87f * 2.0f;
            long m4554constructorimpl2 = Size.m4554constructorimpl((Float.floatToRawIntBits(f68) << 32) | (Float.floatToRawIntBits(f68) & 4294967295L));
            float f69 = drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f));
            int m5114getRoundKaPHkGw2 = StrokeCap.INSTANCE.m5114getRoundKaPHkGw();
            PathEffect.Companion companion7 = PathEffect.INSTANCE;
            float f70 = drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(9.0f));
            float f71 = drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(13.0f));
            float[] fArr2 = new float[2];
            fArr2[0] = f70;
            fArr2[i5] = f71;
            DrawScope.m5292drawArcyD3GUKo$default(drawScope2, Color.m4738copywmQWz5c$default(GoldLight, gauss3 * f11, 0.0f, 0.0f, 0.0f, 14, null), 145.0f * f67, 205.0f, false, m4486constructorimpl5, m4554constructorimpl2, 0.0f, new Stroke(f69, 0.0f, m5114getRoundKaPHkGw2, 0, companion7.dashPathEffect(fArr2, f67 * 40.0f), 10, null), null, 0, 832, null);
        }
        Unit unit11 = Unit.INSTANCE;
        float clamp017 = clamp01((f12 - 1.1f) / 0.7f);
        if (clamp017 > f4) {
            float f72 = min * 0.345f;
            for (int i29 = 0; i29 < 60; i29++) {
                int i30 = i29 % 5 == 0 ? i5 : 0;
                double d8 = (((i29 * 6.0f) + (f12 * 20.0f)) * 3.141592653589793d) / 180.0d;
                float f73 = f72 + ((i30 != 0 ? 0.03f : 0.014f) * min);
                float cos7 = (float) Math.cos(d8);
                float sin16 = (float) Math.sin(d8);
                DrawScope.m5299drawLineNGM6Ib0$default(drawScope2, Color.m4738copywmQWz5c$default(i30 != 0 ? GoldLight : GoldColor, clamp017 * (i30 != 0 ? 0.75f : 0.4f), 0.0f, 0.0f, 0.0f, 14, null), Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat3 + (cos7 * f72)) << 32) | (Float.floatToRawIntBits(f2 + (sin16 * f72)) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat3 + (cos7 * f73)) << 32) | (Float.floatToRawIntBits(f2 + (sin16 * f73)) & 4294967295L)), drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(i30 != 0 ? 2.0f : 1.0f)), 0, null, 0.0f, null, 0, 496, null);
            }
            float f74 = min * 0.285f;
            for (int i31 = 0; i31 < 36; i31++) {
                double d9 = (((i31 * 10.0f) - (f12 * 34.0f)) * 3.141592653589793d) / 180.0d;
                float cos8 = (float) Math.cos(d9);
                float sin17 = (float) Math.sin(d9);
                float f75 = f74 + (0.012f * min);
                DrawScope.m5299drawLineNGM6Ib0$default(drawScope2, Color.m4738copywmQWz5c$default(GoldColor, clamp017 * f7, 0.0f, 0.0f, 0.0f, 14, null), Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat3 + (cos8 * f74)) << 32) | (Float.floatToRawIntBits(f2 + (sin17 * f74)) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat3 + (cos8 * f75)) << 32) | (Float.floatToRawIntBits(f2 + (sin17 * f75)) & 4294967295L)), drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0, null, 0.0f, null, 0, 496, null);
            }
        }
        Unit unit12 = Unit.INSTANCE;
        float clamp018 = clamp01((f12 - 1.3f) / f11);
        if (clamp018 > f4) {
            float[] fArr3 = {1.0f, 0.55f, 0.28f};
            float[] fArr4 = {TITLE_IN, -1.0f, 0.75f};
            float[] fArr5 = {0.0f, 2.1f, 4.2f};
            int i32 = 0;
            for (int i33 = 3; i32 < i33; i33 = 3) {
                float f76 = min * f7;
                float f77 = f76 * fArr3[i32];
                long j2 = GoldColor;
                float[] fArr6 = fArr4;
                float[] fArr7 = fArr5;
                int i34 = i32;
                DrawScope.m5292drawArcyD3GUKo$default(drawScope2, Color.m4738copywmQWz5c$default(j2, clamp018 * 0.45f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 360.0f, false, Offset.m4486constructorimpl((Float.floatToRawIntBits(f2 - f77) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3 - f76) << 32)), Size.m4554constructorimpl((Float.floatToRawIntBits(f77 * 2.0f) & 4294967295L) | (Float.floatToRawIntBits(f76 * 2.0f) << 32)), 0.0f, new Stroke(drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(1.2f)), 0.0f, 0, 0, null, 30, null), null, 0, 832, null);
                double d10 = fArr7[i34] + (f12 * fArr6[i34]);
                float cos9 = intBitsToFloat3 + (((float) Math.cos(d10)) * f76);
                float sin18 = f2 + (((float) Math.sin(d10)) * f77);
                DrawScope.m5294drawCircleVaOC9Bg$default(drawScope2, Color.m4738copywmQWz5c$default(j2, clamp018 * 0.25f, 0.0f, 0.0f, 0.0f, 14, null), drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(7.0f)), Offset.m4486constructorimpl((Float.floatToRawIntBits(cos9) << 32) | (Float.floatToRawIntBits(sin18) & 4294967295L)), 0.0f, null, null, 0, 120, null);
                DrawScope.m5294drawCircleVaOC9Bg$default(drawScope2, Color.m4738copywmQWz5c$default(WarmWhite, 0.95f * clamp018, 0.0f, 0.0f, 0.0f, 14, null), drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(2.4f)), Offset.m4486constructorimpl((Float.floatToRawIntBits(cos9) << 32) | (Float.floatToRawIntBits(sin18) & 4294967295L)), 0.0f, null, null, 0, 120, null);
                i32 = i34 + 1;
                fArr3 = fArr3;
                fArr4 = fArr6;
                fArr5 = fArr7;
            }
        }
        Unit unit13 = Unit.INSTANCE;
        float clamp019 = clamp01((f12 - TITLE_GHOST) / 0.7f);
        if (clamp019 > f4) {
            float f78 = min * 0.415f;
            for (int i35 = 0; i35 < 4; i35++) {
                float f79 = f78 * 2.0f;
                DrawScope.m5292drawArcyD3GUKo$default(drawScope2, Color.m4738copywmQWz5c$default(GoldColor, clamp019 * 0.55f, 0.0f, 0.0f, 0.0f, 14, null), (f12 * 26.0f) + (i35 * 90.0f), 56.0f, false, Offset.m4486constructorimpl((Float.floatToRawIntBits(f2 - f78) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3 - f78) << 32)), Size.m4554constructorimpl((Float.floatToRawIntBits(f79) & 4294967295L) | (Float.floatToRawIntBits(f79) << 32)), 0.0f, new Stroke(drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(3.5f)), 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
            }
            float f80 = min * 0.375f;
            for (int i36 = 0; i36 < 3; i36++) {
                float f81 = f80 * 2.0f;
                DrawScope.m5292drawArcyD3GUKo$default(drawScope2, Color.m4738copywmQWz5c$default(GoldLight, clamp019 * 0.35f, 0.0f, 0.0f, 0.0f, 14, null), ((-f12) * 40.0f) + (i36 * 120.0f), 44.0f, false, Offset.m4486constructorimpl((Float.floatToRawIntBits(f2 - f80) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3 - f80) << 32)), Size.m4554constructorimpl((Float.floatToRawIntBits(f81) << 32) | (Float.floatToRawIntBits(f81) & 4294967295L)), 0.0f, new Stroke(drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(1.5f)), 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
            }
        }
        Unit unit14 = Unit.INSTANCE;
        float clamp0110 = clamp01((f12 - 1.82f) / 0.23f);
        if (clamp0110 > f4 && f12 < 2.07f) {
            float lerpF7 = lerpF(0.2f * min, 0.035f * min, easeInOutCubic(clamp0110));
            float f82 = (0.65f * clamp0110) + 0.35f;
            DrawScope.m5294drawCircleVaOC9Bg$default(drawScope2, Color.m4738copywmQWz5c$default(WarmWhite, f82 * 0.95f, 0.0f, 0.0f, 0.0f, 14, null), lerpF7, 0L, 0.0f, new Stroke(drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(lerpF(2.5f, 6.0f, clamp0110))), 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
            DrawScope.m5294drawCircleVaOC9Bg$default(drawScope2, Color.m4738copywmQWz5c$default(GoldColor, f82 * 0.45f, 0.0f, 0.0f, 0.0f, 14, null), lerpF7 * TITLE_IN, 0L, 0.0f, new Stroke(drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(TITLE_IN)), 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
            DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Color.m4738copywmQWz5c$default(GoldLight, f82 * f11, 0.0f, 0.0f, 0.0f, 14, null), min * 0.012f, 0L, 0.0f, null, null, 0, 124, null);
        }
        Unit unit15 = Unit.INSTANCE;
        float gauss4 = (gauss(f12, 2.07f, 0.12f) * 0.85f) + (gauss(f12, 2.22f, 0.32f) * 0.16f);
        if (gauss4 > 0.01f) {
            Brush.Companion companion8 = Brush.INSTANCE;
            Color[] colorArr6 = new Color[3];
            colorArr6[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(WarmWhite, gauss4, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr6[i5] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(GoldColor, gauss4 * f60, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr6[2] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            DrawScope.m5306drawRectAsUm42w$default(Canvas, Brush.Companion.m4690radialGradientP_VxKs$default(companion8, CollectionsKt.listOf((Object[]) colorArr6), j, min * 0.9f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
            drawScope3 = Canvas;
            DrawScope.m5307drawRectnJ9OG0$default(drawScope3, Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), gauss4 * 0.2f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        } else {
            drawScope3 = Canvas;
        }
        Unit unit16 = Unit.INSTANCE;
        float f83 = (f12 - 2.05f) / f11;
        if (f4 > f83 || f83 > 1.0f) {
            f14 = f2;
            f15 = intBitsToFloat3;
        } else {
            float lerpF8 = lerpF(0.05f * min, 0.48f * min, easeOutCubic(f83));
            float f84 = 1.0f - f83;
            float f85 = f12 * 26.0f;
            float f86 = f2;
            f15 = intBitsToFloat3;
            Path polyPath = polyPath(f15, f86, lerpF8, 6, (f85 * 3.1415927f) / 180.0f);
            long m4738copywmQWz5c$default4 = Color.m4738copywmQWz5c$default(GoldLight, f84 * 0.55f, 0.0f, 0.0f, 0.0f, 14, null);
            Stroke stroke = new Stroke(drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(lerpF(3.5f, f11, f83))), 0.0f, 0, 0, null, 30, null);
            f14 = f86;
            DrawScope.m5303drawPathLG529CI$default(drawScope3, polyPath, m4738copywmQWz5c$default4, 0.0f, stroke, null, 0, 52, null);
            DrawScope.m5303drawPathLG529CI$default(drawScope3, polyPath(f15, f14, lerpF8 * 0.86f, 6, ((f85 + 30.0f) * 3.1415927f) / 180.0f), Color.m4738copywmQWz5c$default(GoldColor, f84 * 0.4f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, new Stroke(drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(TITLE_GHOST)), 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
        }
        Unit unit17 = Unit.INSTANCE;
        int i37 = 3;
        float[] fArr8 = {2.05f, 2.24f, 2.46f};
        int i38 = 0;
        while (i38 < i37) {
            float f87 = (f12 - fArr8[i38]) / 0.62f;
            if (f4 > f87 || f87 > 1.0f) {
                i9 = i38;
            } else {
                i9 = i38;
                DrawScope.m5294drawCircleVaOC9Bg$default(drawScope3, Color.m4738copywmQWz5c$default(GoldLight, (1.0f - f87) * f60, 0.0f, 0.0f, 0.0f, 14, null), lerpF(0.05f * min, 0.46f * min, easeOutCubic(f87)), j, 0.0f, new Stroke(drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(lerpF(3.0f, f60, f87))), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
            }
            i38 = i9 + 1;
            i37 = 3;
            f60 = 0.5f;
        }
        float f88 = (f12 - 2.08f) / 0.67f;
        if (f4 <= f88 && f88 <= 1.0f) {
            float sin19 = (float) Math.sin(clamp01(f88) * 3.1415927f);
            float easeOutCubic2 = min * 1.0f * easeOutCubic(clamp01(f88));
            float f89 = drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(lerpF(16.0f, 1.5f, clamp01(f88))));
            Brush.Companion companion9 = Brush.INSTANCE;
            Color[] colorArr7 = new Color[3];
            colorArr7[0] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            colorArr7[i5] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(WarmWhite, sin19 * 0.85f, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr7[2] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            List listOf = CollectionsKt.listOf((Object[]) colorArr7);
            float f90 = easeOutCubic2 / 2.0f;
            float f91 = f15 - f90;
            float f92 = f15 + f90;
            DrawScope.m5306drawRectAsUm42w$default(drawScope3, Brush.Companion.m4686horizontalGradient8A3gB4$default(companion9, listOf, f91, f92, 0, 8, (Object) null), Offset.m4486constructorimpl((Float.floatToRawIntBits(f14 - (f89 / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f91) << 32)), Size.m4554constructorimpl((Float.floatToRawIntBits(easeOutCubic2) << 32) | (Float.floatToRawIntBits(f89) & 4294967295L)), 0.0f, null, null, 0, 120, null);
            Brush.Companion companion10 = Brush.INSTANCE;
            Color[] colorArr8 = new Color[3];
            colorArr8[0] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            colorArr8[i5] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(GoldColor, sin19 * 0.35f, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr8[2] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            drawScope3 = Canvas;
            DrawScope.m5306drawRectAsUm42w$default(drawScope3, Brush.Companion.m4686horizontalGradient8A3gB4$default(companion10, CollectionsKt.listOf((Object[]) colorArr8), f91, f92, 0, 8, (Object) null), Offset.m4486constructorimpl((Float.floatToRawIntBits(f91) << 32) | (Float.floatToRawIntBits(f14 - (2.4f * f89)) & 4294967295L)), Size.m4554constructorimpl((Float.floatToRawIntBits(f89 * 4.8f) & 4294967295L) | (Float.floatToRawIntBits(easeOutCubic2) << 32)), 0.0f, null, null, 0, 120, null);
        }
        Unit unit18 = Unit.INSTANCE;
        float f93 = (f12 - 2.1f) / 0.85f;
        if (f4 <= f93 && f93 <= 1.0f) {
            float sin20 = (float) Math.sin(clamp01(f93) * 3.1415927f);
            float f94 = drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(lerpF(3.0f, 32.0f, sin20)));
            float f95 = min * 0.55f;
            Brush.Companion companion11 = Brush.INSTANCE;
            Color[] colorArr9 = new Color[5];
            colorArr9[0] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            long j3 = GoldColor;
            float f96 = sin20 * f7;
            colorArr9[i5] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(j3, f96, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr9[2] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(WarmWhite, sin20 * 0.75f, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr9[3] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(j3, f96, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr9[4] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            DrawScope.m5306drawRectAsUm42w$default(drawScope3, Brush.Companion.m4694verticalGradient8A3gB4$default(companion11, CollectionsKt.listOf((Object[]) colorArr9), f14 - f95, f14 + f95, 0, 8, (Object) null), Offset.m4486constructorimpl((Float.floatToRawIntBits(f15 - (f94 / 2.0f)) << 32) | (Float.floatToRawIntBits(r55) & 4294967295L)), Size.m4554constructorimpl((Float.floatToRawIntBits(f95 * 2.0f) & 4294967295L) | (Float.floatToRawIntBits(f94) << 32)), 0.0f, null, null, 0, 120, null);
        }
        Unit unit19 = Unit.INSTANCE;
        float gauss5 = gauss(f12, 2.32f, f7);
        if (gauss5 > 0.02f) {
            int i39 = 0;
            while (i39 < 16) {
                double d11 = (((i39 * 22.5f) + (8.0f * f12)) * 3.141592653589793d) / 180.0d;
                float cos10 = (float) Math.cos(d11);
                float sin21 = (float) Math.sin(d11);
                long m4738copywmQWz5c$default5 = Color.m4738copywmQWz5c$default(GoldLight, gauss5 * 0.55f, 0.0f, 0.0f, 0.0f, 14, null);
                long m4486constructorimpl6 = Offset.m4486constructorimpl((Float.floatToRawIntBits((sin21 * r5) + f14) & 4294967295L) | (Float.floatToRawIntBits((cos10 * r5) + f15) << 32));
                float f97 = (0.1f * min) + (((((i39 % 4) / 3.0f) * 0.12f) + 0.16f) * min * gauss5);
                DrawScope.m5299drawLineNGM6Ib0$default(drawScope3, m4738copywmQWz5c$default5, m4486constructorimpl6, Offset.m4486constructorimpl((Float.floatToRawIntBits(f15 + (cos10 * f97)) << 32) | (Float.floatToRawIntBits((sin21 * f97) + f14) & 4294967295L)), drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(lerpF(0.8f, 2.6f, gauss5))), StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), null, 0.0f, null, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
                i39++;
                f14 = f14;
                f15 = f15;
                gauss5 = gauss5;
            }
        }
        float f98 = f15;
        float f99 = f14;
        Unit unit20 = Unit.INSTANCE;
        float f100 = (f12 - 2.15f) / 0.9f;
        if (f4 <= f100 && f100 <= 1.0f) {
            float lerpF9 = lerpF(0.1f * min, 0.52f * min, easeOutCubic(f100));
            float f101 = 1.0f - f100;
            DrawScope.m5294drawCircleVaOC9Bg$default(drawScope3, Color.m4738copywmQWz5c$default(GoldLight, f101 * 0.35f, 0.0f, 0.0f, 0.0f, 14, null), lerpF9, j, 0.0f, new Stroke(drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
            DrawScope.m5294drawCircleVaOC9Bg$default(drawScope3, Color.m4738copywmQWz5c$default(GoldDeep, f101 * 0.45f, 0.0f, 0.0f, 0.0f, 14, null), lerpF9 * 0.92f, Offset.m4486constructorimpl((Float.floatToRawIntBits(drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f)) + f99) & 4294967295L) | (Float.floatToRawIntBits(f98 + drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(4.0f))) << 32)), 0.0f, new Stroke(drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(1.5f)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
        }
        Unit unit21 = Unit.INSTANCE;
        float clamp0111 = clamp01((f12 - 2.9f) / 0.85f);
        if (clamp0111 > f4) {
            float lerpF10 = f12 > 9.5f ? lerpF(1.0f, 0.6f, clamp01((f12 - 9.5f) / 0.4f)) : 1.0f;
            float f102 = min * 0.235f;
            for (int i40 = 0; i40 < 48; i40++) {
                float f103 = i40;
                double d12 = (((7.5f * f103) + (f12 * 9.0f)) * 3.141592653589793d) / 180.0d;
                float sin22 = ((((((float) Math.sin((f12 * 7.5f) + (f103 * 0.9f))) * 0.5f) + 0.5f) * ((((float) Math.sin((f12 * 3.1f) + (f103 * 0.37f))) * 0.45f) + 0.55f) * 0.03f) + 0.01f) * min * clamp0111 * lerpF10;
                int i41 = i40 % 4 == 0 ? i5 : 0;
                float cos11 = (float) Math.cos(d12);
                float sin23 = (float) Math.sin(d12);
                float f104 = f102 + sin22;
                DrawScope.m5299drawLineNGM6Ib0$default(drawScope3, Color.m4738copywmQWz5c$default(i41 != 0 ? GoldLight : GoldColor, clamp0111 * (i41 != 0 ? 0.75f : 0.45f), 0.0f, 0.0f, 0.0f, 14, null), Offset.m4486constructorimpl((Float.floatToRawIntBits(f98 + (cos11 * f102)) << 32) | (Float.floatToRawIntBits((sin23 * f102) + f99) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f98 + (cos11 * f104)) << 32) | (Float.floatToRawIntBits((sin23 * f104) + f99) & 4294967295L)), drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(i41 != 0 ? 2.4f : 1.6f)), StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), null, 0.0f, null, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
            }
        }
        Unit unit22 = Unit.INSTANCE;
        float clamp0112 = clamp01((f12 - 3.3f) / 0.9f);
        if (clamp0112 > f4) {
            float f105 = ((10.0f * f12) * 3.1415927f) / 180.0f;
            f16 = f12;
            f17 = f98;
            DrawScope.m5303drawPathLG529CI$default(drawScope3, polyPath(f98, f99, min * 0.315f, 6, f105), Color.m4738copywmQWz5c$default(GoldColor, clamp0112 * 0.4f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, new Stroke(drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(1.3f)), 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
            DrawScope.m5303drawPathLG529CI$default(drawScope3, polyPath(f17, f99, min * 0.255f, 6, ((((-f12) * 14.0f) * 3.1415927f) / 180.0f) + 0.5235988f), Color.m4738copywmQWz5c$default(GoldLight, clamp0112 * 0.28f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, new Stroke(drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
            int i42 = 0;
            while (i42 < 6) {
                double d13 = ((i42 * 3.1415927f) / 3.0f) + f105;
                DrawScope.m5294drawCircleVaOC9Bg$default(drawScope3, Color.m4738copywmQWz5c$default(GoldLight, 0.75f * clamp0112, 0.0f, 0.0f, 0.0f, 14, null), drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(TITLE_SHATTER)), Offset.m4486constructorimpl((Float.floatToRawIntBits((((float) Math.cos(d13)) * r15) + f17) << 32) | (Float.floatToRawIntBits((((float) Math.sin(d13)) * r15) + f99) & 4294967295L)), 0.0f, null, null, 0, 120, null);
                i42++;
                f105 = f105;
            }
        } else {
            f16 = f12;
            f17 = f98;
        }
        Unit unit23 = Unit.INSTANCE;
        float clamp0113 = clamp01((f16 - 2.6f) / 0.6f);
        if (clamp0113 > f4) {
            CometArc[] cometArcArr = new CometArc[4];
            cometArcArr[0] = new CometArc(74.0f, 100.0f, 125.0f, 0.0f, TITLE_SHATTER, 1.0f);
            cometArcArr[i5] = new CometArc(86.0f, 58.0f, -95.0f, 140.0f, TITLE_GHOST, 0.55f);
            cometArcArr[2] = new CometArc(97.0f, 145.0f, 62.0f, 230.0f, 1.8f, 0.3f);
            cometArcArr[3] = new CometArc(108.0f, 80.0f, -48.0f, 300.0f, TITLE_IN, 0.78f);
            for (CometArc cometArc : CollectionsKt.listOf((Object[]) cometArcArr)) {
                float f106 = drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(cometArc.getRadiusDp()));
                float yFac = cometArc.getYFac() * f106;
                float f107 = clamp0113;
                float f108 = f99;
                float f109 = f17;
                DrawScope.m5292drawArcyD3GUKo$default(drawScope3, Color.m4738copywmQWz5c$default(GoldColor, clamp0113 * 0.7f, 0.0f, 0.0f, 0.0f, 14, null), cometArc.getPhase0() + (f16 * cometArc.getSpeed()), cometArc.getSweep(), false, Offset.m4486constructorimpl((Float.floatToRawIntBits(f99 - yFac) & 4294967295L) | (Float.floatToRawIntBits(f17 - f106) << 32)), Size.m4554constructorimpl((Float.floatToRawIntBits(f106 * 2.0f) << 32) | (Float.floatToRawIntBits(yFac * 2.0f) & 4294967295L)), 0.0f, new Stroke(drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(cometArc.getWidthDp())), 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
                double sweep = ((r5 + cometArc.getSweep()) * 3.141592653589793d) / 180.0d;
                float cos12 = f109 + ((float) (Math.cos(sweep) * f106));
                float sin24 = f108 + ((float) (Math.sin(sweep) * yFac));
                DrawScope.m5294drawCircleVaOC9Bg$default(drawScope3, Color.m4738copywmQWz5c$default(GoldLight, 0.26f * f107, 0.0f, 0.0f, 0.0f, 14, null), drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(7.0f)), Offset.m4486constructorimpl((Float.floatToRawIntBits(cos12) << 32) | (Float.floatToRawIntBits(sin24) & 4294967295L)), 0.0f, null, null, 0, 120, null);
                DrawScope.m5294drawCircleVaOC9Bg$default(drawScope3, Color.m4738copywmQWz5c$default(WarmWhite, 0.95f * f107, 0.0f, 0.0f, 0.0f, 14, null), drawScope3.mo405toPx0680j_4(Dp.m7522constructorimpl(2.4f)), Offset.m4486constructorimpl((Float.floatToRawIntBits(sin24) & 4294967295L) | (Float.floatToRawIntBits(cos12) << 32)), 0.0f, null, null, 0, 120, null);
                f99 = f108;
                clamp0113 = f107;
                drawScope3 = Canvas;
                f17 = f109;
            }
        }
        float f110 = f17;
        Unit unit24 = Unit.INSTANCE;
        Brush.Companion companion12 = Brush.INSTANCE;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to(Float.valueOf(f4), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()));
        pairArr[i5] = TuplesKt.to(Float.valueOf(0.55f), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()));
        pairArr[2] = TuplesKt.to(Float.valueOf(1.0f), Color.m4729boximpl(ColorKt.Color(3858759680L)));
        float f111 = f6 / 2.0f;
        float f112 = intBitsToFloat2 / 2.0f;
        Brush m4691radialGradientP_VxKs$default = Brush.Companion.m4691radialGradientP_VxKs$default(companion12, pairArr, Offset.m4486constructorimpl((Float.floatToRawIntBits(f111) << 32) | (Float.floatToRawIntBits(f112) & 4294967295L)), min * 0.85f, 0, 8, (Object) null);
        DrawScope drawScope5 = Canvas;
        DrawScope.m5306drawRectAsUm42w$default(drawScope5, m4691radialGradientP_VxKs$default, 0L, 0L, 0.0f, null, null, 0, 126, null);
        float f113 = drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(3.0f));
        for (float f114 = f4; f114 < intBitsToFloat2; f114 += f113) {
            DrawScope.m5307drawRectnJ9OG0$default(drawScope5, Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), 0.028f, 0.0f, 0.0f, 0.0f, 14, null), Offset.m4486constructorimpl((Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f114) & 4294967295L)), Size.m4554constructorimpl((Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L)), 0.0f, null, null, 0, 120, null);
        }
        Unit unit25 = Unit.INSTANCE;
        float clamp0114 = clamp01((f16 - 8.4f) / 1.1f);
        if (f16 > 8.4f && clamp0114 < 1.0f) {
            float easeInOutCubic4 = easeInOutCubic(clamp0114) * f6;
            float sin25 = ((float) Math.sin(clamp0114 * 3.1415927f)) * 0.4f;
            float f115 = drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(70.0f));
            Brush.Companion companion13 = Brush.INSTANCE;
            Color[] colorArr10 = new Color[3];
            colorArr10[0] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            colorArr10[i5] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(GoldLight, sin25, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr10[2] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
            float f116 = f115 / 2.0f;
            DrawScope.m5306drawRectAsUm42w$default(drawScope5, Brush.Companion.m4686horizontalGradient8A3gB4$default(companion13, CollectionsKt.listOf((Object[]) colorArr10), easeInOutCubic4 - f116, easeInOutCubic4 + f116, 0, 8, (Object) null), Offset.m4486constructorimpl((Float.floatToRawIntBits(r9) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L)), Size.m4554constructorimpl((Float.floatToRawIntBits(f115) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L)), 0.0f, null, null, 0, 120, null);
        }
        Unit unit26 = Unit.INSTANCE;
        float f117 = f16 - 0.3f;
        float clamp0115 = clamp01(f117 / 0.5f);
        if (clamp0115 > f4) {
            float clamp0116 = clamp01(f117 / 9.6f);
            float min2 = Math.min(f6 * 0.55f, drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(260.0f)));
            float f118 = f110 - (min2 / 2.0f);
            float f119 = intBitsToFloat2 - drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(46.0f));
            float f120 = drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(2.6f));
            float f121 = (min2 - (35.0f * f120)) / 36.0f;
            float f122 = clamp0116 * 36.0f;
            for (int i43 = 0; i43 < 36; i43++) {
                float f123 = i43;
                float f124 = f118 + ((f121 + f120) * f123);
                float f125 = f122 - f123;
                float clamp0117 = clamp01(f125);
                DrawScope.m5307drawRectnJ9OG0$default(drawScope5, Color.m4738copywmQWz5c$default((clamp0117 <= f4 || f125 > 1.0f) ? GoldColor : WarmWhite, clamp0117 > f4 ? (clamp0117 * 0.65f) + 0.35f : 0.12f * clamp0115, 0.0f, 0.0f, 0.0f, 14, null), Offset.m4486constructorimpl((Float.floatToRawIntBits(f124) << 32) | (Float.floatToRawIntBits(f119) & 4294967295L)), Size.m4554constructorimpl((Float.floatToRawIntBits(f121) << 32) | (Float.floatToRawIntBits(drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(3.5f))) & 4294967295L)), 0.0f, null, null, 0, 120, null);
            }
            if (clamp0116 < 1.0f) {
                DrawScope.m5294drawCircleVaOC9Bg$default(drawScope5, Color.m4738copywmQWz5c$default(WarmWhite, 0.9f, 0.0f, 0.0f, 0.0f, 14, null), drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(3.0f)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f118 + (min2 * clamp0116)) << 32) | (Float.floatToRawIntBits(f119 + drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(1.75f))) & 4294967295L)), 0.0f, null, null, 0, 120, null);
            }
        }
        Unit unit27 = Unit.INSTANCE;
        float clamp0118 = clamp01(f117 / 9.6f);
        if (clamp0118 > 0.001f) {
            float min3 = Math.min(f6 * 0.55f, drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(260.0f)));
            float f126 = intBitsToFloat2 - drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(46.0f));
            paint.setTextSize(drawScope5.mo404toPxR2X_6o(TextUnitKt.getSp(10)));
            paint.setAlpha(210);
            AndroidCanvas_androidKt.getNativeCanvas(drawScope5.getDrawContext().getCanvas()).drawText(((int) (clamp0118 * 100.0f)) + "%", (f110 - (min3 / 2.0f)) + min3 + drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(7.0f)), f126 + drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(3.0f)), paint);
        }
        Unit unit28 = Unit.INSTANCE;
        float f127 = drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(26.0f));
        float f128 = drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(TITLE_GHOST));
        float f129 = drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(14.0f));
        float[][] fArr9 = {new float[]{1.0f, 1.0f, 7.3f}, new float[]{-1.0f, 1.0f, 7.55f}, new float[]{1.0f, -1.0f, 7.8f}, new float[]{-1.0f, -1.0f, 8.05f}};
        int length2 = fArr9.length;
        int i44 = 0;
        while (i44 < length2) {
            float[] fArr10 = fArr9[i44];
            float f130 = fArr10[0];
            float f131 = fArr10[i5];
            float clamp0119 = clamp01((f16 - fArr10[2]) / 0.4f);
            if (clamp0119 > f4) {
                float f132 = f130 > f4 ? f129 : f6 - f129;
                float f133 = f131 > f4 ? f129 : intBitsToFloat2 - f129;
                float easeOutCubic3 = f130 * f127 * easeOutCubic(clamp0119);
                float easeOutCubic4 = f131 * f127 * easeOutCubic(clamp0119);
                long m4738copywmQWz5c$default6 = Color.m4738copywmQWz5c$default(GoldColor, clamp0119 * 0.75f, 0.0f, 0.0f, 0.0f, 14, null);
                i8 = i44;
                i7 = length2;
                DrawScope.m5299drawLineNGM6Ib0$default(Canvas, m4738copywmQWz5c$default6, Offset.m4486constructorimpl((Float.floatToRawIntBits(f132) << 32) | (Float.floatToRawIntBits(f133) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f132 + easeOutCubic3) << 32) | (Float.floatToRawIntBits(f133) & 4294967295L)), f128, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), null, 0.0f, null, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
                DrawScope.m5299drawLineNGM6Ib0$default(Canvas, m4738copywmQWz5c$default6, Offset.m4486constructorimpl((Float.floatToRawIntBits(f132) << 32) | (Float.floatToRawIntBits(f133) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f132) << 32) | (Float.floatToRawIntBits(f133 + easeOutCubic4) & 4294967295L)), f128, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), null, 0.0f, null, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
                drawScope5 = Canvas;
            } else {
                i7 = length2;
                i8 = i44;
            }
            i44 = i8 + 1;
            length2 = i7;
        }
        float clamp0120 = clamp01((f16 - 8.45f) / 0.4f);
        if (clamp0120 > f4) {
            float f134 = drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(10.0f)) * clamp0120;
            long m4738copywmQWz5c$default7 = Color.m4738copywmQWz5c$default(GoldLight, clamp0120 * 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
            float f135 = drawScope5.mo405toPx0680j_4(Dp.m7522constructorimpl(TITLE_IN));
            float f136 = f134 / 2.0f;
            float f137 = f111 - f136;
            float f138 = f111 + f136;
            DrawScope.m5299drawLineNGM6Ib0$default(drawScope5, m4738copywmQWz5c$default7, Offset.m4486constructorimpl((Float.floatToRawIntBits(f137) << 32) | (Float.floatToRawIntBits(f129) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f138) << 32) | (Float.floatToRawIntBits(f129) & 4294967295L)), f135, 0, null, 0.0f, null, 0, 496, null);
            float f139 = intBitsToFloat2 - f129;
            DrawScope.m5299drawLineNGM6Ib0$default(Canvas, m4738copywmQWz5c$default7, Offset.m4486constructorimpl((Float.floatToRawIntBits(f137) << 32) | (Float.floatToRawIntBits(f139) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f138) << 32) | (Float.floatToRawIntBits(f139) & 4294967295L)), f135, 0, null, 0.0f, null, 0, 496, null);
            float f140 = f112 - f136;
            float f141 = f112 + f136;
            DrawScope.m5299drawLineNGM6Ib0$default(Canvas, m4738copywmQWz5c$default7, Offset.m4486constructorimpl((Float.floatToRawIntBits(f129) << 32) | (Float.floatToRawIntBits(f140) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f129) << 32) | (Float.floatToRawIntBits(f141) & 4294967295L)), f135, 0, null, 0.0f, null, 0, 496, null);
            float f142 = f6 - f129;
            DrawScope.m5299drawLineNGM6Ib0$default(Canvas, m4738copywmQWz5c$default7, Offset.m4486constructorimpl((Float.floatToRawIntBits(f142) << 32) | (Float.floatToRawIntBits(f140) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f142) << 32) | (Float.floatToRawIntBits(f141) & 4294967295L)), f135, 0, null, 0.0f, null, 0, 496, null);
        }
        Unit unit29 = Unit.INSTANCE;
        return Unit.INSTANCE;
    }

    private static final void SplashSfx(final MutableFloatState mutableFloatState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1570673111);
        ComposerKt.sourceInformation(startRestartGroup, "C(SplashSfx)N(t)2314@91206L43,2315@91277L43,2315@91254L66,2318@91346L484,2318@91325L505:SplashScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(mutableFloatState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1570673111, i2, -1, "com.icq.wd.ui.screens.SplashSfx (SplashScreen.kt:2313)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1883336428, "CC(remember):SplashScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            Object obj = rememberedValue;
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                PulseSfx pulseSfx = new PulseSfx();
                pulseSfx.start();
                startRestartGroup.updateRememberedValue(pulseSfx);
                obj = pulseSfx;
            }
            final PulseSfx pulseSfx2 = (PulseSfx) obj;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1883334156, "CC(remember):SplashScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(pulseSfx2);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SplashScreenKt.SplashSfx$lambda$119$lambda$118(PulseSfx.this, (DisposableEffectScope) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue2, startRestartGroup, 6);
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1883331507, "CC(remember):SplashScreen.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(pulseSfx2) | ((i2 & 14) == 4);
            SplashScreenKt$SplashSfx$2$1 rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new SplashScreenKt$SplashSfx$2$1(mutableFloatState, pulseSfx2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SplashScreenKt.SplashSfx$lambda$121(MutableFloatState.this, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit SplashScreen$lambda$127$lambda$126(SecureApiClient.ServerResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SplashScreen(final com.kyant.backdrop.Backdrop r67, kotlin.jvm.functions.Function0<kotlin.Unit> r68, kotlin.jvm.functions.Function0<kotlin.Unit> r69, kotlin.jvm.functions.Function1<? super com.icq.wd.service.SecureApiClient.ServerResponse, kotlin.Unit> r70, androidx.compose.runtime.Composer r71, final int r72, final int r73) {
        /*
            Method dump skipped, instructions count: 1503
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SecureApiClient.ServerResponse SplashScreen$lambda$129(MutableState<SecureApiClient.ServerResponse> mutableState) {
        return mutableState.getValue();
    }

    private static final String SplashScreen$lambda$132(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final void SplashScreen$lambda$136(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SplashScreen$lambda$138(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void SplashScreen$lambda$139(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SplashScreen$lambda$141(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void SplashScreen$lambda$142(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SplashScreen$lambda$147(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SplashScreen$lambda$148(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SplashScreen$lambda$151(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void SplashScreen$lambda$152(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object SplashScreen$requestServer(kotlin.jvm.functions.Function1<? super com.icq.wd.service.SecureApiClient.ServerResponse, kotlin.Unit> r5, androidx.compose.runtime.MutableState<java.lang.Boolean> r6, androidx.compose.runtime.MutableState<java.lang.String> r7, androidx.compose.runtime.MutableState<com.icq.wd.service.SecureApiClient.ServerResponse> r8, androidx.compose.runtime.MutableState<java.lang.Boolean> r9, androidx.compose.runtime.MutableState<java.lang.Boolean> r10, android.content.Context r11, boolean r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    static final Unit SplashScreen$lambda$208$lambda$157$lambda$156(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(clamp01((mutableFloatState.getFloatValue() - 10.05f) / 0.4f));
        return Unit.INSTANCE;
    }

    static final Unit SplashScreen$lambda$208$lambda$183(final State state, Backdrop backdrop, Context context, MutableState mutableState, final MutableState mutableState2, Function0 function0, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C2478@96683L104,2485@96947L2,2475@96570L4992:SplashScreen.kt#5tn54d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2071447316, i, -1, "com.icq.wd.ui.screens.SplashScreen.<anonymous>.<anonymous> (SplashScreen.kt:2473)");
        }
        final long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8437getSurface0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null);
        final long m4738copywmQWz5c$default2 = Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8430getInk0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null);
        Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, -2091005260, "CC(remember):SplashScreen.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SplashScreenKt.SplashScreen$lambda$208$lambda$183$lambda$159$lambda$158(m4738copywmQWz5c$default2, (ContentDrawScope) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier drawWithContent = DrawModifierKt.drawWithContent(fillMaxSize$default, (Function1) rememberedValue);
        ComposerKt.sourceInformationMarkerStart(composer, -2090996914, "CC(remember):SplashScreen.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier m295clickableO2vRcR0$default = ClickableKt.m295clickableO2vRcR0$default(drawWithContent, null, null, false, null, null, (Function0) rememberedValue2, 28, null);
        Alignment center = Alignment.INSTANCE.getCenter();
        ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m295clickableO2vRcR0$default);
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
        Updater.m4017setimpl(m4009constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, -1211641038, "C2492@97184L123,2498@97432L27,2499@97499L166,2503@97707L19,2504@97772L22,2510@98036L2,2489@97057L4491:SplashScreen.kt#5tn54d");
        Modifier m818padding3ABfNKs = PaddingKt.m818padding3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(40.0f));
        ComposerKt.sourceInformationMarkerStart(composer, -177632831, "CC(remember):SplashScreen.kt#9igjgp");
        boolean changed = composer.changed(state);
        Object rememberedValue3 = composer.rememberedValue();
        if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function1() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SplashScreenKt.SplashScreen$lambda$208$lambda$183$lambda$182$lambda$163$lambda$162(State.this, (GraphicsLayerScope) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier graphicsLayer = GraphicsLayerModifierKt.graphicsLayer(m818padding3ABfNKs, (Function1) rememberedValue3);
        ComposerKt.sourceInformationMarkerStart(composer, -177624991, "CC(remember):SplashScreen.kt#9igjgp");
        Object rememberedValue4 = composer.rememberedValue();
        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function0() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SplashScreenKt.SplashScreen$lambda$208$lambda$183$lambda$182$lambda$165$lambda$164();
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        Function0 function02 = (Function0) rememberedValue4;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -177622708, "CC(remember):SplashScreen.kt#9igjgp");
        Object rememberedValue5 = composer.rememberedValue();
        if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = new Function1() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SplashScreenKt.SplashScreen$lambda$208$lambda$183$lambda$182$lambda$167$lambda$166((BackdropEffectScope) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue5);
        }
        Function1 function1 = (Function1) rememberedValue5;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -177616199, "CC(remember):SplashScreen.kt#9igjgp");
        Object rememberedValue6 = composer.rememberedValue();
        if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            rememberedValue6 = new Function0() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Highlight plain;
                    plain = Highlight.INSTANCE.getPlain();
                    return plain;
                }
            };
            composer.updateRememberedValue(rememberedValue6);
        }
        Function0 function03 = (Function0) rememberedValue6;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -177614116, "CC(remember):SplashScreen.kt#9igjgp");
        Object rememberedValue7 = composer.rememberedValue();
        if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
            rememberedValue7 = new Function1() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda54
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SplashScreenKt.SplashScreen$lambda$208$lambda$183$lambda$182$lambda$171$lambda$170(m4738copywmQWz5c$default, (DrawScope) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue7);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(DrawBackdropModifierKt.drawBackdrop$default(graphicsLayer, backdrop, function02, function1, function03, null, null, null, null, null, null, (Function1) rememberedValue7, null, 3056, null), 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, -177605688, "CC(remember):SplashScreen.kt#9igjgp");
        Object rememberedValue8 = composer.rememberedValue();
        if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = new Function0() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda55
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
            composer.updateRememberedValue(rememberedValue8);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier m295clickableO2vRcR0$default2 = ClickableKt.m295clickableO2vRcR0$default(fillMaxWidth$default, null, null, false, null, null, (Function0) rememberedValue8, 28, null);
        ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m295clickableO2vRcR0$default2);
        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor2);
        } else {
            composer.useNode();
        }
        Composer m4009constructorimpl2 = Updater.m4009constructorimpl(composer);
        Updater.m4017setimpl(m4009constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 1193825682, "C2513@98105L233,2526@98861L502,2540@99545L299,2550@100058L261,2539@99497L822,2556@100340L1190:SplashScreen.kt#5tn54d");
        AppTextKt.m8326BasicTextRWo7tUw("⚠️ 连接失败", PaddingKt.m821paddingqDBjuR0(Modifier.INSTANCE, Dp.m7522constructorimpl(28.0f), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(28.0f), Dp.m7522constructorimpl(8.0f)), new TextStyle(Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), TextUnitKt.getSp(22), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 438, 1016);
        final SharedPreferences sharedPreferences = context.getSharedPreferences("quanjianq_autopak", 0);
        final int i2 = sharedPreferences.getInt("api_channel", 1);
        Log.w("SplashScreen", "连接失败弹窗组装: channel=" + i2 + ", err=" + SplashScreen$lambda$132(mutableState));
        Modifier m821paddingqDBjuR0 = PaddingKt.m821paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(8.0f), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(8.0f));
        ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m821paddingqDBjuR0);
        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor3);
        } else {
            composer.useNode();
        }
        Composer m4009constructorimpl3 = Updater.m4009constructorimpl(composer);
        Updater.m4017setimpl(m4009constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 740955205, "C2531@99065L276:SplashScreen.kt#5tn54d");
        String SplashScreen$lambda$132 = SplashScreen$lambda$132(mutableState);
        if (SplashScreen$lambda$132 == null) {
            SplashScreen$lambda$132 = "连接失败：无法连接到服务器";
        }
        AppTextKt.m8326BasicTextRWo7tUw(SplashScreen$lambda$132 + "\n当前通道：" + (i2 == 1 ? "主通道" : "备用通道"), null, new TextStyle(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -792730533, "CC(remember):SplashScreen.kt#9igjgp");
        boolean changed2 = composer.changed(i2) | composer.changedInstance(sharedPreferences);
        Object rememberedValue9 = composer.rememberedValue();
        if (changed2 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
            rememberedValue9 = new Function0() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SplashScreenKt.SplashScreen$lambda$208$lambda$183$lambda$182$lambda$181$lambda$176$lambda$175(i2, sharedPreferences, mutableState2);
                }
            };
            composer.updateRememberedValue(rememberedValue9);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        LiquidButtonKt.m8339LiquidButtoncm3T3N0((Function0) rememberedValue9, backdrop, PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(24.0f), 0.0f, 2, null), false, 0L, 0L, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(434455941, true, new Function3() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SplashScreenKt.SplashScreen$lambda$208$lambda$183$lambda$182$lambda$181$lambda$177(i2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, composer, 54), composer, 100663680, 248);
        Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m821paddingqDBjuR0(Modifier.INSTANCE, Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(24.0f)), 0.0f, 1, null);
        Arrangement.Horizontal m689spacedByD5KLDUw = Arrangement.INSTANCE.m689spacedByD5KLDUw(Dp.m7522constructorimpl(12.0f), Alignment.INSTANCE.getCenterHorizontally());
        ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m689spacedByD5KLDUw, Alignment.INSTANCE.getTop(), composer, 6);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default2);
        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor4);
        } else {
            composer.useNode();
        }
        Composer m4009constructorimpl4 = Updater.m4009constructorimpl(composer);
        Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 243606677, "C2563@100694L18,2562@100642L389,2571@101056L452:SplashScreen.kt#5tn54d");
        ComposerKt.sourceInformationMarkerStart(composer, -1931803554, "CC(remember):SplashScreen.kt#9igjgp");
        Object rememberedValue10 = composer.rememberedValue();
        if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
            rememberedValue10 = new Function0() { // from class: com.icq.wd.ui.screens.SplashScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SplashScreenKt.SplashScreen$lambda$208$lambda$183$lambda$182$lambda$181$lambda$180$lambda$179$lambda$178(MutableState.this);
                }
            };
            composer.updateRememberedValue(rememberedValue10);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        LiquidButtonKt.m8339LiquidButtoncm3T3N0((Function0) rememberedValue10, backdrop, null, false, 0L, 0L, 0.0f, null, ComposableSingletons$SplashScreenKt.INSTANCE.getLambda$672681441$app(), composer, 100663302, 252);
        LiquidButtonKt.m8339LiquidButtoncm3T3N0(function0, backdrop, null, false, 0L, Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8418getDanger0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, ComposableSingletons$SplashScreenKt.INSTANCE.getLambda$687673034$app(), composer, 100859904, 220);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit SplashScreen$lambda$208$lambda$183$lambda$159$lambda$158(long j, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        DrawScope.m5307drawRectnJ9OG0$default(drawWithContent, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit SplashScreen$lambda$208$lambda$183$lambda$182$lambda$163$lambda$162(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(SplashScreen$lambda$143(state));
        graphicsLayer.setScaleY(SplashScreen$lambda$143(state));
        return Unit.INSTANCE;
    }

    static final Shape SplashScreen$lambda$208$lambda$183$lambda$182$lambda$165$lambda$164() {
        return new RoundedRectangle(Dp.m7522constructorimpl(48.0f), null, 2, null);
    }

    static final Unit SplashScreen$lambda$208$lambda$183$lambda$182$lambda$171$lambda$170(long j, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit SplashScreen$lambda$208$lambda$183$lambda$182$lambda$181$lambda$176$lambda$175(int i, SharedPreferences sharedPreferences, MutableState mutableState) {
        int i2 = i == 1 ? 2 : 1;
        sharedPreferences.edit().putInt("api_channel", i2).apply();
        Log.w("SplashScreen", "手动切换通道 -> channel" + i2);
        SplashScreen$lambda$152(mutableState, SplashScreen$lambda$151(mutableState) + 1);
        return Unit.INSTANCE;
    }

    static final Unit SplashScreen$lambda$208$lambda$183$lambda$182$lambda$181$lambda$177(int i, RowScope LiquidButton, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C2551@100084L213:SplashScreen.kt#5tn54d");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(434455941, i2, -1, "com.icq.wd.ui.screens.SplashScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SplashScreen.kt:2551)");
            }
            AppTextKt.m8326BasicTextRWo7tUw(i == 1 ? "切换到备用通道" : "切换到主通道", null, new TextStyle(Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SplashScreen$lambda$208$lambda$183$lambda$182$lambda$181$lambda$180$lambda$179$lambda$178(MutableState mutableState) {
        SplashScreen$lambda$152(mutableState, SplashScreen$lambda$151(mutableState) + 1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x057c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit SplashScreen$lambda$208$lambda$207(final androidx.compose.runtime.State r97, com.kyant.backdrop.Backdrop r98, final androidx.compose.runtime.MutableState r99, final android.content.Context r100, kotlin.jvm.functions.Function0 r101, androidx.compose.animation.AnimatedVisibilityScope r102, androidx.compose.runtime.Composer r103, int r104) {
        /*
            Method dump skipped, instructions count: 1677
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    static final Unit SplashScreen$lambda$208$lambda$207$lambda$185$lambda$184(long j, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        DrawScope.m5307drawRectnJ9OG0$default(drawWithContent, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit SplashScreen$lambda$208$lambda$207$lambda$206$lambda$189$lambda$188(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(SplashScreen$lambda$144(state));
        graphicsLayer.setScaleY(SplashScreen$lambda$144(state));
        return Unit.INSTANCE;
    }

    static final Shape SplashScreen$lambda$208$lambda$207$lambda$206$lambda$191$lambda$190() {
        return new RoundedRectangle(Dp.m7522constructorimpl(48.0f), null, 2, null);
    }

    static final Unit SplashScreen$lambda$208$lambda$207$lambda$206$lambda$197$lambda$196(long j, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (r3 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final Unit SplashScreen$lambda$208$lambda$207$lambda$206$lambda$205$lambda$204$lambda$203$lambda$202(Context context, MutableState mutableState) {
        return kotlin.Unit.INSTANCE;
    }

    public static final void drawGlyphText(DrawScope drawScope, GlyphRig rig, Rect rect, Paint paint, float f, Shader shader, int i, float f2, float f3) {
        Intrinsics.checkNotNullParameter(drawScope, "<this>");
        Intrinsics.checkNotNullParameter(rig, "rig");
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (f <= 0.01f) {
            return;
        }
        float right = (rect.getRight() - rect.getLeft()) / rig.getInkW();
        paint.setShader(shader);
        if (shader == null) {
            paint.setColor(i);
            paint.setAlpha(RangesKt.coerceIn((int) (f * 255.0f), 0, 255));
        } else {
            paint.setAlpha(255);
        }
        paint.setTextSize(rig.getFontPx() * right);
        float left = rect.getLeft() + ((rig.getTextX() - rig.getMinX()) * right) + f2;
        float top = rect.getTop() + ((rig.getBaselineY() - rig.getMinY()) * right);
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas());
        boolean z = f3 < rect.getRight();
        nativeCanvas.save();
        if (z) {
            nativeCanvas.clipRect(rect.getLeft(), rect.getTop(), f3, rect.getBottom());
        }
        nativeCanvas.drawText(rig.getText(), left, top, paint);
        nativeCanvas.restore();
    }

    static final DisposableEffectResult SplashSfx$lambda$119$lambda$118(final PulseSfx pulseSfx, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.icq.wd.ui.screens.SplashScreenKt$SplashSfx$lambda$119$lambda$118$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                PulseSfx.this.release();
            }
        };
    }

    private static final float SplashScreen$lambda$143(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float SplashScreen$lambda$144(State<Float> state) {
        return state.getValue().floatValue();
    }

    static final Unit SplashScreen$lambda$208$lambda$183$lambda$182$lambda$167$lambda$166(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(16.0f)), drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(32.0f)), true, false, 8, null);
        return Unit.INSTANCE;
    }

    static final Unit SplashScreen$lambda$208$lambda$207$lambda$206$lambda$193$lambda$192(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(16.0f)), drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(32.0f)), true, false, 8, null);
        return Unit.INSTANCE;
    }
}
