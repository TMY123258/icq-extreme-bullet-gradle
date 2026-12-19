package com.icq.wd.ui.screens;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.BackupKt;
import androidx.compose.material.icons.filled.ChevronRightKt;
import androidx.compose.material.icons.filled.DarkModeKt;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.HistoryKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.LayersKt;
import androidx.compose.material.icons.filled.LightModeKt;
import androidx.compose.material.icons.filled.MusicNoteKt;
import androidx.compose.material.icons.filled.NotificationsKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material.icons.filled.RestoreKt;
import androidx.compose.material.icons.filled.SettingsBrightnessKt;
import androidx.compose.material.icons.filled.VerifiedUserKt;
import androidx.compose.material.icons.filled.VolumeUpKt;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import cd.vj;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.compose.LottieAnimationKt;
import com.airbnb.lottie.compose.LottieCompositionResult;
import com.airbnb.lottie.compose.LottieCompositionSpec;
import com.airbnb.lottie.compose.RememberLottieCompositionKt;
import com.kyant.backdrop.Backdrop;
import com.kyant.shapes.Capsule;
import com.kyant.shapes.RectangleCornerRadii;
import com.kyant.shapes.RoundedCornerStyle;
import com.kyant.shapes.UnevenRoundedRectangle;
import com.icq.wd.R;
import com.icq.wd.components.AppTextKt;
import com.icq.wd.components.GlassDeckKt;
import com.icq.wd.components.LiquidSwitchKt;
import com.icq.wd.data.InjectionHistory;
import com.icq.wd.data.UserPrefs;
import com.icq.wd.service.AuthMode;
import com.icq.wd.service.BallStyle;
import com.icq.wd.service.BallStyleRenderer;
import com.icq.wd.service.FloatingBallService;
import com.icq.wd.service.IslandStyle;
import com.icq.wd.service.IslandStyleRenderer;
import com.icq.wd.service.LicenseManager;
import com.icq.wd.service.LicenseSnapshot;
import com.icq.wd.service.Logger;
import com.icq.wd.service.MusicManager;
import com.icq.wd.service.ShizukuHelper;
import com.icq.wd.service.ThemeMode;
import com.icq.wd.service.VolumeKeyMonitor;
import com.icq.wd.ui.theme.Gold;
import com.icq.wd.utils.CustomToast;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SettingsScreen.kt */
@Metadata(d1 = {"\u0000ä\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0007¢\u0006\u0002\u0010\u0013\u001a3\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u001c\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000e0\u0018¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001bH\u0003¢\u0006\u0002\u0010\u001c\u001aW\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001f2\u001c\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000e0\u0018¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001bH\u0001¢\u0006\u0002\u0010%\u001a1\u0010&\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0002\u0010'\u001aM\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\n2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0003¢\u0006\u0004\b/\u00100\u001a\u0081\u0001\u00101\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"2\u0006\u00102\u001a\u00020,2\u0006\u00103\u001a\u00020,2\u0006\u00104\u001a\u00020,2\u0006\u00105\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020,2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00122\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0003¢\u0006\u0002\u0010=\u001a%\u0010>\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0003¢\u0006\u0002\u0010A\u001a_\u0010B\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u001f2\u0006\u0010F\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020\u00012\u0006\u0010I\u001a\u00020,2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010J\u001a\u00020,2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0003¢\u0006\u0004\bL\u0010M\u001aW\u0010N\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u00012\u0006\u0010C\u001a\u00020D2\u0006\u0010?\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020,2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010R\u001a\u00020S2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0003¢\u0006\u0004\bT\u0010U\u001a[\u0010V\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"2\u0006\u0010C\u001a\u00020D2\u0006\u0010W\u001a\u00020\u00012\u0006\u0010E\u001a\u00020\u001f2\u0006\u0010F\u001a\u00020\u001f2\u0006\u0010X\u001a\u00020,2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000e0\u0018H\u0003¢\u0006\u0004\bZ\u0010[\u001aw\u0010\\\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u001f2\u0006\u0010]\u001a\u00020\u001f2\u0006\u0010^\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020_2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020_0a2\u0006\u0010W\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\u0012\u0010b\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020\u000e0\u00182\f\u0010c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0001¢\u0006\u0004\bd\u0010e\u001aa\u0010f\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020_2\u0012\u0010b\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020\u000e0\u00182\f\u0010c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00122\f\u0010`\u001a\b\u0012\u0004\u0012\u00020_0a2\u0006\u0010W\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010R\u001a\u00020SH\u0003¢\u0006\u0004\bg\u0010h\u001aW\u0010i\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020\u00012\u0006\u0010W\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010R\u001a\u00020S2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0003¢\u0006\u0004\bj\u0010k\u001a_\u0010l\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u001f2\u0006\u0010F\u001a\u00020\u001f2\u0006\u0010m\u001a\u00020\u001f2\u0006\u0010W\u001a\u00020\u00012\u0006\u0010J\u001a\u00020,2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010R\u001a\u00020S2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0003¢\u0006\u0004\bo\u0010p\u001aN\u0010q\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00122\u0015\b\u0002\u0010r\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0012¢\u0006\u0002\b\u001aH\u0003¢\u0006\u0002\u0010s\u001a5\u0010t\u001a\u00020\u000e2\u0006\u0010u\u001a\u00020\u001f2\u0006\u0010W\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0003¢\u0006\u0004\bv\u0010w\u001a?\u0010x\u001a\u00020\u000e2\u0006\u0010u\u001a\u00020\u001f2\u0006\u0010W\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010R\u001a\u00020S2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0003¢\u0006\u0004\by\u0010z\u001a;\u0010{\u001a\u00020\u000e2\u0006\u0010u\u001a\u00020\u001f2\u0006\u0010|\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010}\u001a\u00020,2\b\b\u0002\u0010R\u001a\u00020SH\u0003¢\u0006\u0004\b~\u0010\u007f\u001a>\u0010\u0080\u0001\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020D2\u0006\u0010W\u001a\u00020\u00012\u0007\u0010\u0081\u0001\u001a\u00020\n2\u0006\u0010!\u001a\u00020\"2\t\b\u0002\u0010\u0082\u0001\u001a\u00020\nH\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a%\u0010\u0085\u0001\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\"2\t\b\u0002\u0010\u0086\u0001\u001a\u00020\nH\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001\u001ab\u0010\u0089\u0001\u001a\u00020\u000e2\b\b\u0002\u0010R\u001a\u00020S2\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\u0006\u0010I\u001a\u00020,2\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0006\u0010!\u001a\u00020\"2\t\b\u0002\u0010\u0090\u0001\u001a\u00020,2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0001¢\u0006\u0003\u0010\u0091\u0001\u001aJ\u0010\u0092\u0001\u001a\u00020\u000e2\b\b\u0002\u0010R\u001a\u00020S2\b\u0010\u008a\u0001\u001a\u00030\u0093\u00012\u0006\u0010I\u001a\u00020,2\u0007\u0010\u0094\u0001\u001a\u00020_2\u0006\u0010!\u001a\u00020\"2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0001¢\u0006\u0003\u0010\u0095\u0001\u001aJ\u0010\u0096\u0001\u001a\u00020\u000e2\b\b\u0002\u0010R\u001a\u00020S2\b\u0010\u008a\u0001\u001a\u00030\u0097\u00012\u0006\u0010I\u001a\u00020,2\u0007\u0010\u0094\u0001\u001a\u00020_2\u0006\u0010!\u001a\u00020\"2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0001¢\u0006\u0003\u0010\u0098\u0001\u001a\u001a\u0010\u0099\u0001\u001a\u00020\u000e2\u0006\u0010|\u001a\u00020\u0001H\u0003¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a-\u0010\u009c\u0001\u001a\u00020\u000e2\u0006\u0010|\u001a\u00020\u00012\u0006\u0010}\u001a\u00020,2\t\b\u0002\u0010\u0081\u0001\u001a\u00020\nH\u0003¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0013\u0010¡\u0001\u001a\u00020\u001f2\b\u0010¢\u0001\u001a\u00030£\u0001H\u0002\u001a\u001b\u0010¤\u0001\u001a\u00020\u000e2\b\u0010¢\u0001\u001a\u00030£\u00012\u0006\u0010u\u001a\u00020\u001fH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0016\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0 \u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006¥\u0001²\u0006\f\u0010¦\u0001\u001a\u00030§\u0001X\u008a\u0084\u0002²\u0006\n\u0010:\u001a\u00020,X\u008a\u008e\u0002²\u0006\f\u0010¨\u0001\u001a\u00030©\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010ª\u0001\u001a\u00020,X\u008a\u008e\u0002²\u0006\u000b\u0010«\u0001\u001a\u00020,X\u008a\u008e\u0002²\u0006\u000e\u0010¬\u0001\u001a\u0005\u0018\u00010\u00ad\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010®\u0001\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\u000b\u0010¯\u0001\u001a\u00020,X\u008a\u008e\u0002²\u0006\u000b\u0010°\u0001\u001a\u00020,X\u008a\u008e\u0002²\u0006\r\u0010±\u0001\u001a\u0004\u0018\u00010,X\u008a\u008e\u0002²\u0006\u000b\u0010²\u0001\u001a\u00020,X\u008a\u008e\u0002²\u0006\u000b\u0010³\u0001\u001a\u00020,X\u008a\u008e\u0002²\u0006\f\u0010´\u0001\u001a\u00030µ\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010¶\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000b\u0010·\u0001\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u000b\u0010¸\u0001\u001a\u00020,X\u008a\u008e\u0002²\u0006\u000b\u0010¹\u0001\u001a\u00020,X\u008a\u008e\u0002²\u0006\u000e\u0010º\u0001\u001a\u0005\u0018\u00010\u00ad\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010\u0094\u0001\u001a\u00020_X\u008a\u0084\u0002²\u0006\u000b\u0010»\u0001\u001a\u00020,X\u008a\u008e\u0002²\u0006\u000b\u0010¼\u0001\u001a\u00020_X\u008a\u008e\u0002²\u0006\u000e\u0010½\u0001\u001a\u0005\u0018\u00010¾\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010¿\u0001\u001a\u00020_X\u008a\u0084\u0002²\u0006\u000b\u0010À\u0001\u001a\u00020_X\u008a\u0084\u0002"}, d2 = {"sSuccess", "Landroidx/compose/ui/graphics/Color;", "J", "sDanger", "sWarning", "sGold", "sViolet", "pebble", "Landroidx/compose/ui/graphics/Shape;", "r", "Landroidx/compose/ui/unit/Dp;", "pebble-0680j_4", "(F)Landroidx/compose/ui/graphics/Shape;", "SettingsScreen", "", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "onActivateClick", "Lkotlin/Function0;", "(Lcom/kyant/backdrop/Backdrop;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "RevealSection", "index", "", "content", "Lkotlin/Function1;", "Landroidx/compose/animation/AnimatedVisibilityScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "PrefGroup", "titleEn", "", "titleCn", "sp", "Lcom/icq/wd/ui/screens/SP;", "trailingText", "Landroidx/compose/foundation/layout/ColumnScope;", "(ILjava/lang/String;Ljava/lang/String;Lcom/icq/wd/ui/screens/SP;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SectionLabel", "(Ljava/lang/String;Ljava/lang/String;Lcom/icq/wd/ui/screens/SP;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "PrefHeader", "chipText", "chipColor", "chipPulsing", "", "topPadding", "onChipClick", "PrefHeader-cbhI11c", "(Lcom/kyant/backdrop/Backdrop;Lcom/icq/wd/ui/screens/SP;Ljava/lang/String;JZFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "LicensePassCard", "isActivated", "isExpired", "isPermanent", "remainingDays", "expiredAt", "cardKey", "boundDeviceId", "licenseSummary", "isVerifying", "onVerify", "onActivate", "(Lcom/kyant/backdrop/Backdrop;Lcom/icq/wd/ui/screens/SP;ZZZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "MetaLine", "label", "value", "(Ljava/lang/String;Ljava/lang/String;Lcom/icq/wd/ui/screens/SP;Landroidx/compose/runtime/Composer;I)V", "ModeRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "title", "subtitle", "statusText", "statusColor", "selected", FloatingBallService.EXTRA_ENABLED, "onClick", "ModeRow-mxsUjTo", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLcom/icq/wd/ui/screens/SP;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ThemeTile", "swatch", "Landroidx/compose/ui/graphics/Brush;", "iconTint", "modifier", "Landroidx/compose/ui/Modifier;", "ThemeTile-Y2L_72g", "(Landroidx/compose/ui/graphics/Brush;JLandroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLcom/icq/wd/ui/screens/SP;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SwitchCard", "tint", "checked", "onToggle", "SwitchCard-hYmLsZ8", "(Lcom/kyant/backdrop/Backdrop;Lcom/icq/wd/ui/screens/SP;Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "SliderBlock", "valueText", "hint", "", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "onValueChange", "onValueChangeFinished", "SliderBlock-mwpFuRA", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLkotlin/ranges/ClosedFloatingPointRange;JLcom/icq/wd/ui/screens/SP;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GlassSlider", "GlassSlider-3f6hBDE", "(FLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;JLcom/icq/wd/ui/screens/SP;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PermTile", "PermTile-X-z6DiA", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;JJLcom/icq/wd/ui/screens/SP;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TileAction", "actionLabel", "onAction", "TileAction-mxsUjTo", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLcom/icq/wd/ui/screens/SP;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "AboutRow", "trailing", "(Ljava/lang/String;Ljava/lang/String;Lcom/icq/wd/ui/screens/SP;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ActionPill", "text", "ActionPill-3IgeMak", "(Ljava/lang/String;JLcom/icq/wd/ui/screens/SP;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DialogButton", "DialogButton-8V94_ZQ", "(Ljava/lang/String;JLcom/icq/wd/ui/screens/SP;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "StatusPill", TtmlNode.ATTR_TTS_COLOR, "pulsing", "StatusPill-8V94_ZQ", "(Ljava/lang/String;JLcom/icq/wd/ui/screens/SP;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "IconBadge", "size", "rounded", "IconBadge-7njIho0", "(Landroidx/compose/ui/graphics/vector/ImageVector;JFLcom/icq/wd/ui/screens/SP;FLandroidx/compose/runtime/Composer;II)V", "HairLine", "startPad", "HairLine-rAjV9yQ", "(Lcom/icq/wd/ui/screens/SP;FLandroidx/compose/runtime/Composer;II)V", "BallStyleTile", TtmlNode.TAG_STYLE, "Lcom/icq/wd/service/BallStyle;", "renderer", "Lcom/icq/wd/service/BallStyleRenderer;", "avatar", "Landroid/graphics/Bitmap;", "locked", "(Landroidx/compose/ui/Modifier;Lcom/icq/wd/service/BallStyle;ZLcom/icq/wd/service/BallStyleRenderer;Landroid/graphics/Bitmap;Lcom/icq/wd/ui/screens/SP;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "IslandStyleTile", "Lcom/icq/wd/service/IslandStyle;", "phase", "(Landroidx/compose/ui/Modifier;Lcom/icq/wd/service/IslandStyle;ZFLcom/icq/wd/ui/screens/SP;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "InvasionStyleTile", "Lcom/icq/wd/ui/screens/InvasionStyle;", "(Landroidx/compose/ui/Modifier;Lcom/icq/wd/ui/screens/InvasionStyle;ZFLcom/icq/wd/ui/screens/SP;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "RingSpinner", "RingSpinner-ek8zF_U", "(JLandroidx/compose/runtime/Composer;I)V", "PulseDot", "PulseDot-DxzAY5Q", "(JZFLandroidx/compose/runtime/Composer;II)V", "configBackupPrefNames", "", "buildConfigJson", "context", "Landroid/content/Context;", "restoreConfigJson", "app", "license", "Lcom/icq/wd/service/LicenseSnapshot;", "currentAuthMode", "Lcom/icq/wd/service/AuthMode;", "shizukuAvailable", "shizukuGranted", "safUri", "Landroid/net/Uri;", "safPath", "overlayGranted", "notifGranted", "rootAvailable", "volumeChecked", "musicAuto", "themeMode", "Lcom/icq/wd/service/ThemeMode;", "historyCount", "logCount", "checkingUpdate", "showImportConfirm", "pendingImportUri", "visible", "trackPx", "composition", "Lcom/airbnb/lottie/LottieComposition;", "angle", "a"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SettingsScreenKt {
    private static final long sSuccess = Gold.INSTANCE.m8436getSuccess0d7_KjU();
    private static final long sDanger = Gold.INSTANCE.m8418getDanger0d7_KjU();
    private static final long sWarning = Gold.INSTANCE.m8443getWarning0d7_KjU();
    private static final long sGold = Gold.INSTANCE.m8422getGold0d7_KjU();
    private static final long sViolet = Gold.INSTANCE.m8417getBronze0d7_KjU();
    private static final List<String> configBackupPrefNames = CollectionsKt.listOf((Object[]) new String[]{"quanjianq_autopak", "float_prefs"});

    /* compiled from: SettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ThemeMode.values().length];
            try {
                iArr[ThemeMode.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThemeMode.DARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit AboutRow$lambda$300(String str, String str2, SP sp, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        AboutRow(str, str2, sp, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ActionPill_3IgeMak$lambda$303(String str, long j, SP sp, Function0 function0, int i, Composer composer, int i2) {
        m8393ActionPill3IgeMak(str, j, sp, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit BallStyleTile$lambda$320(Modifier modifier, BallStyle ballStyle, boolean z, BallStyleRenderer ballStyleRenderer, Bitmap bitmap, SP sp, boolean z2, Function0 function0, int i, int i2, Composer composer, int i3) {
        BallStyleTile(modifier, ballStyle, z, ballStyleRenderer, bitmap, sp, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit DialogButton_8V94_ZQ$lambda$306(String str, long j, SP sp, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8394DialogButton8V94_ZQ(str, j, sp, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit GlassSlider_3f6hBDE$lambda$285(float f, Function1 function1, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, long j, SP sp, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m8395GlassSlider3f6hBDE(f, function1, function0, closedFloatingPointRange, j, sp, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit HairLine_rAjV9yQ$lambda$312(SP sp, float f, int i, int i2, Composer composer, int i3) {
        m8396HairLinerAjV9yQ(sp, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit IconBadge_7njIho0$lambda$311(ImageVector imageVector, long j, float f, SP sp, float f2, int i, int i2, Composer composer, int i3) {
        m8397IconBadge7njIho0(imageVector, j, f, sp, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit InvasionStyleTile$lambda$335(Modifier modifier, InvasionStyle invasionStyle, boolean z, float f, SP sp, Function0 function0, int i, int i2, Composer composer, int i3) {
        InvasionStyleTile(modifier, invasionStyle, z, f, sp, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit IslandStyleTile$lambda$327(Modifier modifier, IslandStyle islandStyle, boolean z, float f, SP sp, Function0 function0, int i, int i2, Composer composer, int i3) {
        IslandStyleTile(modifier, islandStyle, z, f, sp, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit LicensePassCard$lambda$240(Backdrop backdrop, SP sp, boolean z, boolean z2, boolean z3, int i, String str, String str2, String str3, String str4, boolean z4, Function0 function0, Function0 function02, int i2, int i3, Composer composer, int i4) {
        LicensePassCard(backdrop, sp, z, z2, z3, i, str, str2, str3, str4, z4, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }

    static final Unit MetaLine$lambda$242(String str, String str2, SP sp, int i, Composer composer, int i2) {
        MetaLine(str, str2, sp, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ModeRow_mxsUjTo$lambda$248(ImageVector imageVector, String str, String str2, String str3, long j, boolean z, SP sp, boolean z2, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8398ModeRowmxsUjTo(imageVector, str, str2, str3, j, z, sp, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PermTile_X_z6DiA$lambda$290(ImageVector imageVector, String str, String str2, long j, long j2, SP sp, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8399PermTileXz6DiA(imageVector, str, str2, j, j2, sp, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PrefGroup$lambda$206(int i, String str, String str2, SP sp, String str3, Function3 function3, int i2, int i3, Composer composer, int i4) {
        PrefGroup(i, str, str2, sp, str3, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    static final Unit PrefHeader_cbhI11c$lambda$217(Backdrop backdrop, SP sp, String str, long j, boolean z, float f, Function0 function0, int i, Composer composer, int i2) {
        m8400PrefHeadercbhI11c(backdrop, sp, str, j, z, f, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PulseDot_DxzAY5Q$lambda$341(long j, boolean z, float f, int i, int i2, Composer composer, int i3) {
        m8401PulseDotDxzAY5Q(j, z, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit RevealSection$lambda$203(int i, Function3 function3, int i2, Composer composer, int i3) {
        RevealSection(i, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit RingSpinner_ek8zF_U$lambda$339(long j, int i, Composer composer, int i2) {
        m8402RingSpinnerek8zF_U(j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SectionLabel$lambda$209(String str, String str2, SP sp, String str3, int i, int i2, Composer composer, int i3) {
        SectionLabel(str, str2, sp, str3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$196(Backdrop backdrop, Function0 function0, int i, int i2, Composer composer, int i3) {
        SettingsScreen(backdrop, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SliderBlock_mwpFuRA$lambda$270(ImageVector imageVector, String str, String str2, String str3, float f, ClosedFloatingPointRange closedFloatingPointRange, long j, SP sp, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        m8403SliderBlockmwpFuRA(imageVector, str, str2, str3, f, closedFloatingPointRange, j, sp, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit StatusPill_8V94_ZQ$lambda$309(String str, long j, SP sp, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m8404StatusPill8V94_ZQ(str, j, sp, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SwitchCard_hYmLsZ8$lambda$265(Backdrop backdrop, SP sp, ImageVector imageVector, long j, String str, String str2, boolean z, Function1 function1, int i, Composer composer, int i2) {
        m8405SwitchCardhYmLsZ8(backdrop, sp, imageVector, j, str, str2, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ThemeTile_Y2L_72g$lambda$253(Brush brush, long j, ImageVector imageVector, String str, boolean z, SP sp, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8406ThemeTileY2L_72g(brush, j, imageVector, str, z, sp, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TileAction_mxsUjTo$lambda$296(ImageVector imageVector, String str, String str2, String str3, long j, boolean z, SP sp, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8407TileActionmxsUjTo(imageVector, str, str2, str3, j, z, sp, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* renamed from: pebble-0680j_4, reason: not valid java name */
    public static final Shape m8408pebble0680j_4(float f) {
        return new UnevenRoundedRectangle(new RectangleCornerRadii(f, f, f, f, null), RoundedCornerStyle.Continuous);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0bbb  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0bed  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0c99  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0ca8  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0bef  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0bbe  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0c9d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SettingsScreen(final com.kyant.backdrop.Backdrop r85, kotlin.jvm.functions.Function0<kotlin.Unit> r86, androidx.compose.runtime.Composer r87, final int r88, final int r89) {
        /*
            Method dump skipped, instructions count: 3253
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final AuthMode SettingsScreen$lambda$12(MutableState<AuthMode> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean SettingsScreen$lambda$15(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$18(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Uri SettingsScreen$lambda$21(MutableState<Uri> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean SettingsScreen$lambda$27(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$28(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$30(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$31(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Boolean SettingsScreen$lambda$34(MutableState<Boolean> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean SettingsScreen$lambda$38(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$39(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$41(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final ThemeMode SettingsScreen$lambda$44(MutableState<ThemeMode> mutableState) {
        return mutableState.getValue();
    }

    private static final int SettingsScreen$lambda$47(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final int SettingsScreen$lambda$50(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final boolean SettingsScreen$lambda$53(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$54(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit SettingsScreen$lambda$59$lambda$58(MutableState mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$61$lambda$60(MutableState mutableState, boolean z) {
        SettingsScreen$lambda$31(mutableState, z);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$63$lambda$62(Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, Uri uri) {
        String uri2;
        String removePrefix;
        List split$default;
        String str;
        String replace$default;
        if (uri != null) {
            context.getContentResolver().takePersistableUriPermission(uri, 3);
            String path = uri.getPath();
            if (path == null || (removePrefix = StringsKt.removePrefix(path, (CharSequence) "/tree/")) == null || (split$default = StringsKt.split$default((CharSequence) removePrefix, new String[]{":"}, false, 0, 6, (Object) null)) == null || (str = (String) split$default.get(1)) == null || (replace$default = StringsKt.replace$default(str, "%2F", "/", false, 4, (Object) null)) == null || (uri2 = StringsKt.replace$default(replace$default, "%2f", "/", false, 4, (Object) null)) == null) {
                uri2 = uri.toString();
                Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            }
            mutableState.setValue(uri);
            mutableState2.setValue(uri2);
            AuthMode.INSTANCE.saveSafUri(context, uri, uri2);
            AuthMode.INSTANCE.save(context, AuthMode.SAF);
            mutableState3.setValue(AuthMode.SAF);
            CustomToast.INSTANCE.show(context, "目录已选择: " + uri2);
        }
        return Unit.INSTANCE;
    }

    private static final boolean SettingsScreen$lambda$65(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void SettingsScreen$lambda$66(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Uri SettingsScreen$lambda$68(MutableState<Uri> mutableState) {
        return mutableState.getValue();
    }

    static final Unit SettingsScreen$lambda$71$lambda$70(CoroutineScope coroutineScope, Context context, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new SettingsScreenKt$SettingsScreen$exportLauncher$1$1$1(context, uri, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$73$lambda$72(MutableState mutableState, MutableState mutableState2, Uri uri) {
        if (uri != null) {
            mutableState.setValue(uri);
            SettingsScreen$lambda$66(mutableState2, true);
        }
        return Unit.INSTANCE;
    }

    private static final void SettingsScreen$applyPendingImport(CoroutineScope coroutineScope, MutableState<Uri> mutableState, MutableState<Boolean> mutableState2, Context context) {
        Uri SettingsScreen$lambda$68 = SettingsScreen$lambda$68(mutableState);
        if (SettingsScreen$lambda$68 == null) {
            return;
        }
        SettingsScreen$lambda$66(mutableState2, false);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new SettingsScreenKt$SettingsScreen$applyPendingImport$1(context, SettingsScreen$lambda$68, mutableState, null), 2, null);
    }

    static final Unit SettingsScreen$lambda$75$lambda$74(MutableState mutableState) {
        SettingsScreen$lambda$66(mutableState, false);
        return Unit.INSTANCE;
    }

    static final LifecyclePauseOrDisposeEffectResult SettingsScreen$lambda$78$lambda$77(CoroutineScope coroutineScope, Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        final Job launch$default;
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreenKt$SettingsScreen$5$1$pollJob$1(context, mutableState, mutableState2, mutableState3, mutableState4, null), 3, null);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$SettingsScreen$lambda$78$lambda$77$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumePauseEffectScope.this;
                Job.DefaultImpls.cancel$default(launch$default, (CancellationException) null, 1, (Object) null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$openLink(Context context, String str) {
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
            CustomToast.INSTANCE.show(context, "无法打开链接");
        }
    }

    private static final void SettingsScreen$copyToClipboard(Context context, String str, String str2) {
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str2, str));
        CustomToast.INSTANCE.show(context, str2 + " 已复制");
    }

    private static final void SettingsScreen$updateVolumeState(Context context, SharedPreferences sharedPreferences, MutableState<Boolean> mutableState, boolean z) {
        if (z) {
            if (!LicenseManager.INSTANCE.isLicenseValid(context)) {
                CustomToast.INSTANCE.show(context, "请先输入卡密激活 (╥﹏╥)");
                return;
            }
            if (!ShizukuHelper.INSTANCE.isAvailable()) {
                CustomToast.INSTANCE.show(context, "需要安装 Shizuku 才能使用音量键全局控制 (╥﹏╥)");
                return;
            }
            if (!ShizukuHelper.INSTANCE.isPermissionGranted()) {
                CustomToast.INSTANCE.show(context, "请先授权 Shizuku");
                ShizukuHelper.INSTANCE.requestPermission(10002);
                return;
            } else {
                SettingsScreen$lambda$39(mutableState, true);
                sharedPreferences.edit().putBoolean("volume_toggle", true).apply();
                VolumeKeyMonitor.INSTANCE.start(context);
                CustomToast.INSTANCE.show(context, "音量键控制已开启 (｀・ω・´)");
                return;
            }
        }
        SettingsScreen$lambda$39(mutableState, false);
        sharedPreferences.edit().putBoolean("volume_toggle", false).apply();
        VolumeKeyMonitor.INSTANCE.stop();
        CustomToast.INSTANCE.show(context, "音量键控制已关闭 (・ω・)ノ");
    }

    private static final void SettingsScreen$verifyOnline(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, Context context) {
        if (SettingsScreen$lambda$9(mutableState)) {
            return;
        }
        SettingsScreen$lambda$10(mutableState, true);
        Logger.INSTANCE.i("设置页 - 发起在线授权验证");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreenKt$SettingsScreen$verifyOnline$1(context, mutableState, null), 3, null);
    }

    private static final void SettingsScreen$checkUpdate(int i, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, Context context, String str) {
        if (SettingsScreen$lambda$53(mutableState)) {
            return;
        }
        SettingsScreen$lambda$54(mutableState, true);
        Logger.INSTANCE.i("设置页 - 手动检查更新 (vc=" + i + ")");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new SettingsScreenKt$SettingsScreen$checkUpdate$1(context, i, str, mutableState, null), 2, null);
    }

    private static final void SettingsScreen$clearHistory(Context context, MutableIntState mutableIntState) {
        InjectionHistory.INSTANCE.clear(context);
        mutableIntState.setIntValue(0);
        CustomToast.INSTANCE.show(context, "注入历史已清空");
        Logger.INSTANCE.i("设置页 - 清空注入历史");
    }

    private static final void SettingsScreen$clearLogs(Context context, MutableIntState mutableIntState) {
        Logger.INSTANCE.clearLogs();
        mutableIntState.setIntValue(0);
        CustomToast.INSTANCE.show(context, "运行日志已清空");
    }

    private static final void SettingsScreen$clearLicense(UserPrefs userPrefs, Context context) {
        userPrefs.clearLicense();
        CustomToast.INSTANCE.show(context, "本地授权已清除，需要重新激活");
        Logger.INSTANCE.w("设置页 - 手动清除本地授权");
    }

    private static final void SettingsScreen$saveTheme(Context context, MutableState<ThemeMode> mutableState, ThemeMode themeMode) {
        if (SettingsScreen$lambda$44(mutableState) != themeMode) {
            mutableState.setValue(themeMode);
            ThemeMode.INSTANCE.save(context, themeMode);
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                activity.recreate();
            }
        }
    }

    static final Unit SettingsScreen$lambda$81$lambda$80(SP sp, State state, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float sin = (float) Math.sin(SettingsScreen$lambda$79(state) * 3.141592653589793d);
        float cos = (float) Math.cos(SettingsScreen$lambda$79(state) * 3.141592653589793d);
        Brush.Companion companion = Brush.INSTANCE;
        Color[] colorArr = new Color[2];
        colorArr[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(sp.getAccent(), sp.getIsLight() ? 0.1f : 0.15f, 0.0f, 0.0f, 0.0f, 14, null));
        colorArr[1] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
        List listOf = CollectionsKt.listOf((Object[]) colorArr);
        float intBitsToFloat = Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * ((sin * 0.05f) + 0.88f);
        float f = cos * 0.04f;
        DrawScope.m5306drawRectAsUm42w$default(drawBehind, Brush.Companion.m4690radialGradientP_VxKs$default(companion, listOf, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() & 4294967295L)) * (f + 0.04f)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * 0.9f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        Brush.Companion companion2 = Brush.INSTANCE;
        Color[] colorArr2 = new Color[2];
        colorArr2[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(sViolet, sp.getIsLight() ? 0.08f : 0.12f, 0.0f, 0.0f, 0.0f, 14, null));
        colorArr2[1] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
        DrawScope.m5306drawRectAsUm42w$default(drawBehind, Brush.Companion.m4690radialGradientP_VxKs$default(companion2, CollectionsKt.listOf((Object[]) colorArr2), Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * (0.06f - (sin * 0.04f))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() & 4294967295L)) * (0.93f - f)) & 4294967295L)), 1.0f * Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)), 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        Brush.Companion companion3 = Brush.INSTANCE;
        Color[] colorArr3 = new Color[2];
        colorArr3[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(sGold, sp.getIsLight() ? 0.05f : 0.07f, 0.0f, 0.0f, 0.0f, 14, null));
        colorArr3[1] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
        List listOf2 = CollectionsKt.listOf((Object[]) colorArr3);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * ((cos * 0.06f) + 0.5f);
        DrawScope.m5306drawRectAsUm42w$default(drawBehind, Brush.Companion.m4690radialGradientP_VxKs$default(companion3, listOf2, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() & 4294967295L)) * 1.02f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat2) << 32)), Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * 0.8f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$84(Backdrop backdrop, SP sp, boolean z, boolean z2, boolean z3, int i, String str, String str2, String str3, final CoroutineScope coroutineScope, final Context context, Function0 function0, State state, final MutableState mutableState, AnimatedVisibilityScope RevealSection, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(RevealSection, "$this$RevealSection");
        ComposerKt.sourceInformation(composer, "C647@26292L18,635@25745L633:SettingsScreen.kt#5tn54d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1262540076, i2, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:635)");
        }
        String cardKey = SettingsScreen$lambda$6(state).getCardKey();
        boolean SettingsScreen$lambda$9 = SettingsScreen$lambda$9(mutableState);
        ComposerKt.sourceInformationMarkerStart(composer, 2120253662, "CC(remember):SettingsScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(context);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda60
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$84$lambda$83$lambda$82(CoroutineScope.this, mutableState, context);
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        LicensePassCard(backdrop, sp, z, z2, z3, i, str, cardKey, str2, str3, SettingsScreen$lambda$9, (Function0) rememberedValue, function0, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$84$lambda$83$lambda$82(CoroutineScope coroutineScope, MutableState mutableState, Context context) {
        SettingsScreen$verifyOnline(coroutineScope, mutableState, context);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$97(final SP sp, Backdrop backdrop, final Context context, final ManagedActivityResultLauncher managedActivityResultLauncher, final boolean z, final MutableState mutableState, final ManagedActivityResultLauncher managedActivityResultLauncher2, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final int i, final MutableState mutableState6, ColumnScope PrefGroup, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C663@26801L17,668@27016L4964,660@26683L5297:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1019901045, i2, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:660)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -872356388, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Shape m8408pebble0680j_4;
                        m8408pebble0680j_4 = SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(26.0f));
                        return m8408pebble0680j_4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(-1563884323, true, new Function3() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$97$lambda$96(SP.this, context, managedActivityResultLauncher, z, mutableState, managedActivityResultLauncher2, mutableState2, mutableState3, mutableState4, mutableState5, i, mutableState6, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$97$lambda$96$lambda$95$lambda$88$lambda$87(Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        mutableState.setValue(AuthMode.SHIZUKU);
        AuthMode.INSTANCE.save(context, AuthMode.SHIZUKU);
        if (SettingsScreen$lambda$15(mutableState2) && !SettingsScreen$lambda$18(mutableState3)) {
            ShizukuHelper.INSTANCE.requestPermission(10001);
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$97$lambda$96$lambda$95$lambda$90$lambda$89(Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState) {
        mutableState.setValue(AuthMode.SAF);
        AuthMode.INSTANCE.save(context, AuthMode.SAF);
        managedActivityResultLauncher.launch(null);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$97$lambda$96$lambda$95$lambda$92$lambda$91(Context context, int i, MutableState mutableState, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState2) {
        mutableState2.setValue(AuthMode.DATA);
        AuthMode.INSTANCE.save(context, AuthMode.DATA);
        if (i < 33 && !((Boolean) mutableState.getValue()).booleanValue()) {
            managedActivityResultLauncher.launch("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit SettingsScreen$lambda$195$lambda$171$lambda$97$lambda$96(com.icq.wd.ui.screens.SP r34, final android.content.Context r35, final androidx.activity.compose.ManagedActivityResultLauncher r36, boolean r37, final androidx.compose.runtime.MutableState r38, final androidx.activity.compose.ManagedActivityResultLauncher r39, final androidx.compose.runtime.MutableState r40, final androidx.compose.runtime.MutableState r41, final androidx.compose.runtime.MutableState r42, androidx.compose.runtime.MutableState r43, final int r44, final androidx.compose.runtime.MutableState r45, androidx.compose.foundation.layout.BoxScope r46, androidx.compose.runtime.Composer r47, int r48) {
        /*
            Method dump skipped, instructions count: 892
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$97$lambda$96$lambda$95$lambda$94$lambda$93(Context context, MutableState mutableState, MutableState mutableState2) {
        if (!Intrinsics.areEqual((Object) SettingsScreen$lambda$34(mutableState), (Object) true)) {
            CustomToast.INSTANCE.show(context, SettingsScreen$lambda$34(mutableState) == null ? "正在检测 Root…" : "未检测到 Root 权限");
        } else {
            mutableState2.setValue(AuthMode.ROOT);
            AuthMode.INSTANCE.save(context, AuthMode.ROOT);
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$108(final SP sp, Backdrop backdrop, final Context context, final MutableState mutableState, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C783@32519L17,788@32734L2174,780@32401L2507:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-235271244, i, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:780)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1537605573, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda95
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Shape m8408pebble0680j_4;
                        m8408pebble0680j_4 = SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(26.0f));
                        return m8408pebble0680j_4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(982808710, true, new Function3() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda106
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$108$lambda$107(SP.this, context, mutableState, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$108$lambda$107(SP sp, final Context context, final MutableState mutableState, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C789@32756L2134:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(982808710, i, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:789)");
            }
            Modifier m818padding3ABfNKs = PaddingKt.m818padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(9.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2144987654, "C805@33566L31,795@33017L606,817@34191L30,807@33648L599,829@34813L29,819@34272L596:SettingsScreen.kt#5tn54d");
            Brush m4686horizontalGradient8A3gB4$default = Brush.Companion.m4686horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(ColorKt.Color(4294178297L)), Color.m4729boximpl(ColorKt.Color(4279704098L))}), 0.0f, 0.0f, 0, 14, (Object) null);
            long accent = sp.getAccent();
            ImageVector settingsBrightness = SettingsBrightnessKt.getSettingsBrightness(Icons.Filled.INSTANCE);
            boolean z = SettingsScreen$lambda$44(mutableState) == ThemeMode.SYSTEM;
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1039169759, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda97
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$108$lambda$107$lambda$106$lambda$101$lambda$100(context, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean z2 = z;
            boolean z3 = true;
            m8406ThemeTileY2L_72g(m4686horizontalGradient8A3gB4$default, accent, settingsBrightness, "跟随系统", z2, sp, weight$default, (Function0) rememberedValue, composer, 3078, 0);
            Brush m4694verticalGradient8A3gB4$default = Brush.Companion.m4694verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(ColorKt.Color(4294967295L)), Color.m4729boximpl(ColorKt.Color(4293192178L))}), 0.0f, 0.0f, 0, 14, (Object) null);
            long Color = ColorKt.Color(4282731352L);
            ImageVector lightMode = LightModeKt.getLightMode(Icons.Filled.INSTANCE);
            boolean z4 = SettingsScreen$lambda$44(mutableState) == ThemeMode.LIGHT;
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1039149760, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(context);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda98
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$108$lambda$107$lambda$106$lambda$103$lambda$102(context, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8406ThemeTileY2L_72g(m4694verticalGradient8A3gB4$default, Color, lightMode, "浅色", z4, sp, weight$default2, (Function0) rememberedValue2, composer, 3126, 0);
            Brush m4694verticalGradient8A3gB4$default2 = Brush.Companion.m4694verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(ColorKt.Color(4280954426L)), Color.m4729boximpl(ColorKt.Color(4279374875L))}), 0.0f, 0.0f, 0, 14, (Object) null);
            long Color2 = ColorKt.Color(4293981176L);
            ImageVector darkMode = DarkModeKt.getDarkMode(Icons.Filled.INSTANCE);
            if (SettingsScreen$lambda$44(mutableState) != ThemeMode.DARK) {
                z3 = false;
            }
            Modifier weight$default3 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1039129857, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(context);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda99
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$108$lambda$107$lambda$106$lambda$105$lambda$104(context, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8406ThemeTileY2L_72g(m4694verticalGradient8A3gB4$default2, Color2, darkMode, "深色", z3, sp, weight$default3, (Function0) rememberedValue3, composer, 3126, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$108$lambda$107$lambda$106$lambda$101$lambda$100(Context context, MutableState mutableState) {
        SettingsScreen$saveTheme(context, mutableState, ThemeMode.SYSTEM);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$108$lambda$107$lambda$106$lambda$103$lambda$102(Context context, MutableState mutableState) {
        SettingsScreen$saveTheme(context, mutableState, ThemeMode.LIGHT);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$108$lambda$107$lambda$106$lambda$105$lambda$104(Context context, MutableState mutableState) {
        SettingsScreen$saveTheme(context, mutableState, ThemeMode.DARK);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$113(Backdrop backdrop, SP sp, final Context context, final SharedPreferences sharedPreferences, final MutableState mutableState, final MutableState mutableState2, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C850@35473L25,842@35139L377,860@35856L480,852@35533L821:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(914561043, i, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:842)");
            }
            ImageVector volumeUp = VolumeUpKt.getVolumeUp(Icons.Filled.INSTANCE);
            long accent = sp.getAccent();
            boolean SettingsScreen$lambda$38 = SettingsScreen$lambda$38(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -1575122068, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context) | composer.changedInstance(sharedPreferences);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$113$lambda$110$lambda$109(context, sharedPreferences, mutableState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8405SwitchCardhYmLsZ8(backdrop, sp, volumeUp, accent, "音量键控制", "音量+ 显示悬浮球，音量- 隐藏", SettingsScreen$lambda$38, (Function1) rememberedValue, composer, 221184);
            ImageVector musicNote = MusicNoteKt.getMusicNote(Icons.Filled.INSTANCE);
            long j = sGold;
            boolean SettingsScreen$lambda$41 = SettingsScreen$lambda$41(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, -1575109357, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(sharedPreferences) | composer.changedInstance(context);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$113$lambda$112$lambda$111(sharedPreferences, context, mutableState2, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8405SwitchCardhYmLsZ8(backdrop, sp, musicNote, j, "背景音乐", "进入主页时自动播放 BGM", SettingsScreen$lambda$41, (Function1) rememberedValue2, composer, 224256);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$113$lambda$110$lambda$109(Context context, SharedPreferences sharedPreferences, MutableState mutableState, boolean z) {
        SettingsScreen$updateVolumeState(context, sharedPreferences, mutableState, z);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$113$lambda$112$lambda$111(SharedPreferences sharedPreferences, Context context, MutableState mutableState, boolean z) {
        SettingsScreen$lambda$42(mutableState, z);
        sharedPreferences.edit().putBoolean("music_auto", z).apply();
        if (z) {
            MusicManager.INSTANCE.start(context);
            CustomToast.INSTANCE.show(context, "背景音乐已开启 ♪(´▽｀)");
        } else {
            MusicManager.INSTANCE.pause();
            CustomToast.INSTANCE.show(context, "背景音乐已关闭");
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$130(final SP sp, Backdrop backdrop, final int i, final CoroutineScope coroutineScope, final Context context, final String str, final int i2, final ManagedActivityResultLauncher managedActivityResultLauncher, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, ColumnScope PrefGroup, Composer composer, int i3) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C884@36699L17,889@36914L5113,881@36581L5446:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i3 & 17) != 16, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2064393330, i3, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:881)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -392896253, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Shape m8408pebble0680j_4;
                        m8408pebble0680j_4 = SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(26.0f));
                        return m8408pebble0680j_4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(-1012494012, true, new Function3() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$130$lambda$129(SP.this, i, coroutineScope, context, str, i2, managedActivityResultLauncher, mutableState, mutableState2, mutableState3, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$130$lambda$129(SP sp, final int i, final CoroutineScope coroutineScope, final Context context, final String str, final int i2, final ManagedActivityResultLauncher managedActivityResultLauncher, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, BoxScope GlassPanel, Composer composer, int i3) {
        long j;
        Object obj;
        int i4;
        String str2;
        String str3;
        int i5;
        int i6;
        String str4;
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C890@36936L5073:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i3 & 17) != 16, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1012494012, i3, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:890)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            Updater.m4017setimpl(m4009constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1669819284, "C891@36994L3198,949@40217L12,955@40488L39,957@40630L17,951@40287L1700:SettingsScreen.kt#5tn54d");
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(9.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN4);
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
            Updater.m4017setimpl(m4009constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 7569841, "C905@37799L903,897@37310L1422,938@39619L517,922@38761L1405:SettingsScreen.kt#5tn54d");
            ImageVector layers = LayersKt.getLayers(Icons.Filled.INSTANCE);
            String str5 = "已授权";
            String str6 = SettingsScreen$lambda$27(mutableState) ? "已授权" : "去开启";
            long j2 = SettingsScreen$lambda$27(mutableState) ? sSuccess : sWarning;
            long accent = sp.getAccent();
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1801373201, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$130$lambda$129$lambda$128$lambda$120$lambda$117$lambda$116(context, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8399PermTileXz6DiA(layers, "悬浮窗权限", str6, j2, accent, sp, weight$default, (Function0) rememberedValue, composer, 48, 0);
            ImageVector notifications = NotificationsKt.getNotifications(Icons.Filled.INSTANCE);
            if (i2 < 33) {
                str5 = "无需设置";
            } else if (!SettingsScreen$lambda$30(mutableState2)) {
                str5 = "去授权";
            }
            String str7 = str5;
            if (i2 < 33) {
                j = Color.m4738copywmQWz5c$default(sp.getContent(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
            } else {
                j = SettingsScreen$lambda$30(mutableState2) ? sSuccess : sWarning;
            }
            long accent2 = sp.getAccent();
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1801431055, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(context) | composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$130$lambda$129$lambda$128$lambda$120$lambda$119$lambda$118(i2, context, managedActivityResultLauncher, mutableState2);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8399PermTileXz6DiA(notifications, "通知权限", str7, j, accent2, sp, weight$default2, (Function0) rememberedValue2, composer, 48, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1023803317, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(rememberedValue3);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1023807839, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changed = composer.changed(i) | composer.changedInstance(coroutineScope) | composer.changedInstance(context) | composer.changed(str);
            Object rememberedValue4 = composer.rememberedValue();
            if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                i4 = 0;
                str2 = "CC(remember):SettingsScreen.kt#9igjgp";
                str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                i5 = 1456264949;
                i6 = 6;
                str4 = "C101@5233L9:Row.kt#2w3rfo";
                obj = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$130$lambda$129$lambda$128$lambda$123$lambda$122(i, coroutineScope, mutableState3, context, str);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                str4 = "C101@5233L9:Row.kt#2w3rfo";
                i4 = 0;
                str2 = "CC(remember):SettingsScreen.kt#9igjgp";
                obj = rememberedValue4;
                str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                i5 = 1456264949;
                i6 = 6;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(fillMaxWidth$default2, mutableInteractionSource, null, false, null, null, (Function0) obj, 28, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, str3);
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, i4));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN42);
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
            Updater.m4017setimpl(m4009constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, i5, str4);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1308263588, "C962@40893L52,963@40974L29,964@41032L619,976@41680L28:SettingsScreen.kt#5tn54d");
            ImageVector refresh = RefreshKt.getRefresh(Icons.Filled.INSTANCE);
            long j3 = sSuccess;
            m8397IconBadge7njIho0(refresh, j3, Dp.m7522constructorimpl(34.0f), sp, 0.0f, composer, 432, 16);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f)), composer, i6);
            Modifier weight$default3 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, i4);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, i4));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, weight$default3);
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
            Updater.m4017setimpl(m4009constructorimpl4, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 726290839, "C965@41094L193,969@41320L301:SettingsScreen.kt#5tn54d");
            int i7 = i4;
            AppTextKt.m8326BasicTextRWo7tUw("检查更新", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("当前版本 v" + str + " · 点击检测新版本", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 1597440, 938);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer, 6);
            if (SettingsScreen$lambda$53(mutableState3)) {
                composer.startReplaceGroup(1309090233);
                ComposerKt.sourceInformation(composer, "978@41791L22");
                m8402RingSpinnerek8zF_U(sp.getAccent(), composer, i7);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1309182303);
                ComposerKt.sourceInformation(composer, "980@41914L17,980@41883L48");
                ComposerKt.sourceInformationMarkerStart(composer, -96313660, str2);
                boolean changed2 = composer.changed(i) | composer.changedInstance(coroutineScope) | composer.changedInstance(context) | composer.changed(str);
                Object rememberedValue5 = composer.rememberedValue();
                if (changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    Function0 function0 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$130$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125(i, coroutineScope, mutableState3, context, str);
                        }
                    };
                    composer.updateRememberedValue(function0);
                    rememberedValue5 = function0;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                m8393ActionPill3IgeMak("检查", j3, sp, (Function0) rememberedValue5, composer, 54);
                composer.endReplaceGroup();
            }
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
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$130$lambda$129$lambda$128$lambda$120$lambda$117$lambda$116(Context context, MutableState mutableState) {
        if (SettingsScreen$lambda$27(mutableState)) {
            CustomToast.INSTANCE.show(context, "悬浮窗权限已授予");
        } else {
            try {
                context.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName())));
            } catch (Exception unused) {
                CustomToast.INSTANCE.show(context, "请手动开启显示在上层权限");
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$130$lambda$129$lambda$128$lambda$120$lambda$119$lambda$118(int i, Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState) {
        if (i < 33) {
            CustomToast.INSTANCE.show(context, "当前系统无需单独授权");
        } else if (SettingsScreen$lambda$30(mutableState)) {
            CustomToast.INSTANCE.show(context, "通知权限已授予");
        } else {
            managedActivityResultLauncher.launch("android.permission.POST_NOTIFICATIONS");
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$130$lambda$129$lambda$128$lambda$123$lambda$122(int i, CoroutineScope coroutineScope, MutableState mutableState, Context context, String str) {
        SettingsScreen$checkUpdate(i, coroutineScope, mutableState, context, str);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$130$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125(int i, CoroutineScope coroutineScope, MutableState mutableState, Context context, String str) {
        SettingsScreen$checkUpdate(i, coroutineScope, mutableState, context, str);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$153(final SP sp, Backdrop backdrop, final Context context, final MutableIntState mutableIntState, final MutableIntState mutableIntState2, final SharedPreferences sharedPreferences, final boolean z, final UserPrefs userPrefs, final ManagedActivityResultLauncher managedActivityResultLauncher, final ManagedActivityResultLauncher managedActivityResultLauncher2, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C997@42378L17,1002@42593L3183,994@42260L3516,1071@45912L17,1076@46127L1955,1068@45794L2288:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1080741679, i, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:994)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 789336482, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda100
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Shape m8408pebble0680j_4;
                        m8408pebble0680j_4 = SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(26.0f));
                        return m8408pebble0680j_4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(137338275, true, new Function3() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda101
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$144(SP.this, context, mutableIntState, mutableIntState2, sharedPreferences, z, userPrefs, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            long panel2 = sp.getPanel();
            long shadow2 = sp.getShadow();
            Modifier m820paddingVpY3zN4$default2 = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 789449570, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda102
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Shape m8408pebble0680j_4;
                        m8408pebble0680j_4 = SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(26.0f));
                        return m8408pebble0680j_4;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default2, panel2, (Function0) rememberedValue2, shadow2, null, ComposableLambdaKt.rememberComposableLambda(-432872422, true, new Function3() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda103
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$152(SP.this, managedActivityResultLauncher, context, managedActivityResultLauncher2, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$144(SP sp, final Context context, final MutableIntState mutableIntState, final MutableIntState mutableIntState2, final SharedPreferences sharedPreferences, boolean z, final UserPrefs userPrefs, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1003@42615L3143:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(137338275, i, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:1003)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4017setimpl(m4009constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -335730650, "C1004@42648L1452,1033@44125L1611:SettingsScreen.kt#5tn54d");
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(9.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN4);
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
            Updater.m4017setimpl(m4009constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1997975164, "C1019@43462L18,1010@42964L546,1030@44029L15,1021@43539L535:SettingsScreen.kt#5tn54d");
            ImageVector history = HistoryKt.getHistory(Icons.Filled.INSTANCE);
            String str = "共 " + SettingsScreen$lambda$47(mutableIntState) + " 条记录";
            long j = sWarning;
            boolean z2 = SettingsScreen$lambda$47(mutableIntState) > 0;
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1311361957, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda85
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$144$lambda$143$lambda$137$lambda$134$lambda$133(context, mutableIntState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8407TileActionmxsUjTo(history, "清空注入历史", str, "清空", j, z2, sp, weight$default, (Function0) rememberedValue, composer, 27696, 0);
            ImageVector delete = DeleteKt.getDelete(Icons.Filled.INSTANCE);
            String str2 = "共 " + SettingsScreen$lambda$50(mutableIntState2) + " 条缓冲";
            long accent = sp.getAccent();
            boolean z3 = SettingsScreen$lambda$50(mutableIntState2) > 0;
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1311343816, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(context);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda86
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$144$lambda$143$lambda$137$lambda$136$lambda$135(context, mutableIntState2);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8407TileActionmxsUjTo(delete, "清空运行日志", str2, "清空", accent, z3, sp, weight$default2, (Function0) rememberedValue2, composer, 3120, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical m688spacedBy0680j_42 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(9.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m688spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN42);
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
            Updater.m4017setimpl(m4009constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -697221060, "C1048@44914L204,1039@44441L707,1062@45662L18,1053@45177L533:SettingsScreen.kt#5tn54d");
            ImageVector info = InfoKt.getInfo(Icons.Filled.INSTANCE);
            Modifier weight$default3 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1085901726, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(sharedPreferences) | composer.changedInstance(context);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda87
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$144$lambda$143$lambda$142$lambda$139$lambda$138(sharedPreferences, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8407TileActionmxsUjTo(info, "重置新手引导", "下次进主页重新显示", "重置", j, true, sp, weight$default3, (Function0) rememberedValue3, composer, 224688, 0);
            ImageVector verifiedUser = VerifiedUserKt.getVerifiedUser(Icons.Filled.INSTANCE);
            long j2 = sDanger;
            Modifier weight$default4 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1085925476, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(userPrefs) | composer.changedInstance(context);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda88
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$144$lambda$143$lambda$142$lambda$141$lambda$140(UserPrefs.this, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8407TileActionmxsUjTo(verifiedUser, "清除本地授权", "需重新输入卡密", "清除", j2, z, sp, weight$default4, (Function0) rememberedValue4, composer, 28080, 0);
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
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$144$lambda$143$lambda$137$lambda$134$lambda$133(Context context, MutableIntState mutableIntState) {
        SettingsScreen$clearHistory(context, mutableIntState);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$144$lambda$143$lambda$137$lambda$136$lambda$135(Context context, MutableIntState mutableIntState) {
        SettingsScreen$clearLogs(context, mutableIntState);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$144$lambda$143$lambda$142$lambda$139$lambda$138(SharedPreferences sharedPreferences, Context context) {
        sharedPreferences.edit().putBoolean("has_seen_guide", false).apply();
        CustomToast.INSTANCE.show(context, "新手引导已重置");
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$144$lambda$143$lambda$142$lambda$141$lambda$140(UserPrefs userPrefs, Context context) {
        SettingsScreen$clearLicense(userPrefs, context);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$152(SP sp, final ManagedActivityResultLauncher managedActivityResultLauncher, final Context context, final ManagedActivityResultLauncher managedActivityResultLauncher2, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1077@46149L1915:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-432872422, i, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:1077)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(9.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN4);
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2086895276, "C1092@46884L319,1083@46441L788,1109@47693L323,1100@47254L788:SettingsScreen.kt#5tn54d");
            ImageVector backup = BackupKt.getBackup(Icons.Filled.INSTANCE);
            long accent = sp.getAccent();
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 760068757, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(managedActivityResultLauncher) | composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda89
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$152$lambda$151$lambda$148$lambda$147(ManagedActivityResultLauncher.this, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8407TileActionmxsUjTo(backup, "导出配置", "开关 / 授权 → JSON", "导出", accent, true, sp, weight$default, (Function0) rememberedValue, composer, 200112, 0);
            ImageVector restore = RestoreKt.getRestore(Icons.Filled.INSTANCE);
            long j = sSuccess;
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 760094649, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(managedActivityResultLauncher2) | composer.changedInstance(context);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda90
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$152$lambda$151$lambda$150$lambda$149(ManagedActivityResultLauncher.this, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8407TileActionmxsUjTo(restore, "导入配置", "从备份恢复 · 覆盖", "导入", j, true, sp, weight$default2, (Function0) rememberedValue2, composer, 224688, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$152$lambda$151$lambda$148$lambda$147(ManagedActivityResultLauncher managedActivityResultLauncher, Context context) {
        try {
            managedActivityResultLauncher.launch("ICQ.json");
        } catch (Exception e) {
            CustomToast.INSTANCE.show(context, "无法创建文件: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$153$lambda$152$lambda$151$lambda$150$lambda$149(ManagedActivityResultLauncher managedActivityResultLauncher, Context context) {
        try {
            managedActivityResultLauncher.launch(new String[]{vj.h});
        } catch (Exception e) {
            CustomToast.INSTANCE.show(context, "无法打开文件选择器: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$170(final SP sp, Backdrop backdrop, final String str, final String str2, final Context context, final String str3, final int i, final String str4, final String str5, ColumnScope PrefGroup, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C1131@48419L17,1136@48634L4626,1128@48301L4959:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(69090608, i2, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:1128)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1971569217, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda58
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Shape m8408pebble0680j_4;
                        m8408pebble0680j_4 = SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(26.0f));
                        return m8408pebble0680j_4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(1287170562, true, new Function3() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda59
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$170$lambda$169(SP.this, str, str2, context, str3, i, str4, str5, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$170$lambda$169(final SP sp, String str, final String str2, final Context context, String str3, int i, String str4, final String str5, BoxScope GlassPanel, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1137@48656L4586:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1287170562, i2, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:1137)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            Updater.m4017setimpl(m4009constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1953819516, "C1139@48745L2469,1182@51239L12,1184@51277L217,1189@51519L12,1194@51738L43,1195@51822L139,1190@51556L431,1199@52012L12,1204@52224L21,1205@52286L371,1200@52049L634,1216@52739L481:SettingsScreen.kt#5tn54d");
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), Dp.m7522constructorimpl(14.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN4);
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
            Updater.m4017setimpl(m4009constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 291532904, "C1146@49106L39,1145@49057L485,1154@49571L29,1155@49629L1559:SettingsScreen.kt#5tn54d");
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.qiyuan_logo, composer, 0), "ICQ", BorderKt.m275borderxT4_qwU(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(46.0f)), m8408pebble0680j_4(Dp.m7522constructorimpl(15.0f))), Dp.m7522constructorimpl(1.0f), sp.getHairline(), m8408pebble0680j_4(Dp.m7522constructorimpl(15.0f))), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composer, Painter.$stable | 24624, 104);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f)), composer, 6);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, weight$default);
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
            Updater.m4017setimpl(m4009constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1250987018, "C1156@49691L1172,1175@50896L29,1176@50958L200:SettingsScreen.kt#5tn54d");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2077221149, "C1157@49781L201,1161@50019L28,1162@50084L745:SettingsScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("ICQ", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(17), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer, 6);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, new Capsule(null, 1, null)), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(0.8f), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.35f, 0.0f, 0.0f, 0.0f, 14, null), new Capsule(null, 1, null)), Dp.m7522constructorimpl(8.0f), Dp.m7522constructorimpl(2.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN42);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer m4009constructorimpl5 = Updater.m4009constructorimpl(composer);
            Updater.m4017setimpl(m4009constructorimpl5, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 840883004, "C1169@50568L223:SettingsScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("v" + str4, null, new TextStyle(sp.getAccent(), TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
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
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(2.0f)), composer, 6);
            AppTextKt.m8326BasicTextRWo7tUw(context.getPackageName() + " · build " + i, null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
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
            m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            AboutRow("设备信息", Build.MANUFACTURER + " " + Build.MODEL + " · Android " + str, sp, null, null, composer, 6, 24);
            m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            ComposerKt.sourceInformationMarkerStart(composer, -906713545, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$170$lambda$169$lambda$168$lambda$161$lambda$160(str2, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AboutRow("设备 ID", str2, sp, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(-991858345, true, new Function2() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$170$lambda$169$lambda$168$lambda$164(SP.this, context, str2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 24630, 0);
            m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            Intrinsics.checkNotNull(str3);
            ComposerKt.sourceInformationMarkerStart(composer, -906698015, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(context);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$170$lambda$169$lambda$168$lambda$166$lambda$165(str5, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AboutRow("技术支持", str3, sp, (Function0) rememberedValue2, ComposableLambdaKt.rememberComposableLambda(-420629002, true, new Function2() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$170$lambda$169$lambda$168$lambda$167(SP.this, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 24582, 0);
            AppTextKt.m8326BasicTextRWo7tUw("感谢使用 · 问题反馈请联系技术支持", PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(11.0f), 1, null), new TextStyle(Color.m4738copywmQWz5c$default(sp.getContent(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m7400getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 54, 1016);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$170$lambda$169$lambda$168$lambda$161$lambda$160(String str, Context context) {
        SettingsScreen$copyToClipboard(context, str, "设备ID");
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$170$lambda$169$lambda$168$lambda$164(SP sp, final Context context, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1196@51888L43,1196@51856L75:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-991858345, i, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:1196)");
            }
            long accent = sp.getAccent();
            ComposerKt.sourceInformationMarkerStart(composer, 306872322, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$171$lambda$170$lambda$169$lambda$168$lambda$164$lambda$163$lambda$162(str, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8393ActionPill3IgeMak("复制", accent, sp, (Function0) rememberedValue, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$170$lambda$169$lambda$168$lambda$164$lambda$163$lambda$162(String str, Context context) {
        SettingsScreen$copyToClipboard(context, str, "设备ID");
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$170$lambda$169$lambda$168$lambda$166$lambda$165(String str, Context context) {
        SettingsScreen$openLink(context, str);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$171$lambda$170$lambda$169$lambda$168$lambda$167(SP sp, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1206@52320L307:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-420629002, i, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:1206)");
            }
            IconKt.m2162Iconww6aTOc(ChevronRightKt.getChevronRight(Icons.Filled.INSTANCE), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(16.0f)), Color.m4738copywmQWz5c$default(sp.getContent(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$173$lambda$172(boolean z, boolean z2, Function0 function0, Context context, String str) {
        if (!z || z2) {
            function0.invoke();
        } else {
            CustomToast.INSTANCE.show(context, str);
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$194(boolean z, MutableState mutableState, Backdrop backdrop, final SP sp, final CoroutineScope coroutineScope, final Context context, final MutableState mutableState2, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        final long m4738copywmQWz5c$default;
        final MutableState mutableState3;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C1272@54683L106,1277@54866L39,1279@54984L29,1269@54570L3318:SettingsScreen.kt#5tn54d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-924486491, i, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:1266)");
        }
        if (z) {
            m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8431getInkGraphite0d7_KjU(), 0.48f, 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8430getInk0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null);
        }
        Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, 626720879, "CC(remember):SettingsScreen.kt#9igjgp");
        boolean changed = composer.changed(m4738copywmQWz5c$default);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SettingsScreenKt.SettingsScreen$lambda$195$lambda$194$lambda$175$lambda$174(m4738copywmQWz5c$default, (ContentDrawScope) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier drawWithContent = DrawModifierKt.drawWithContent(fillMaxSize$default, (Function1) rememberedValue);
        ComposerKt.sourceInformationMarkerStart(composer, 626726668, "CC(remember):SettingsScreen.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = InteractionSourceKt.MutableInteractionSource();
            composer.updateRememberedValue(rememberedValue2);
        }
        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 626730434, "CC(remember):SettingsScreen.kt#9igjgp");
        Object rememberedValue3 = composer.rememberedValue();
        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            mutableState3 = mutableState;
            rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SettingsScreenKt.SettingsScreen$lambda$195$lambda$194$lambda$178$lambda$177(MutableState.this);
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        } else {
            mutableState3 = mutableState;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier m295clickableO2vRcR0$default = ClickableKt.m295clickableO2vRcR0$default(drawWithContent, mutableInteractionSource, null, false, null, null, (Function0) rememberedValue3, 28, null);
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
        ComposerKt.sourceInformationMarkerStart(composer, 1594411619, "C1286@55311L17,1289@55500L2374,1283@55121L2753:SettingsScreen.kt#5tn54d");
        Gold gold = Gold.INSTANCE;
        long m4738copywmQWz5c$default2 = Color.m4738copywmQWz5c$default(z ? gold.m8438getSurfaceGraphite0d7_KjU() : gold.m8437getSurface0d7_KjU(), 0.74f, 0.0f, 0.0f, 0.0f, 14, null);
        long m4738copywmQWz5c$default3 = Color.m4738copywmQWz5c$default(Color.INSTANCE.m4765getBlack0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
        Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(Modifier.INSTANCE, Dp.m7522constructorimpl(40.0f), Dp.m7522constructorimpl(40.0f));
        ComposerKt.sourceInformationMarkerStart(composer, -779848016, "CC(remember):SettingsScreen.kt#9igjgp");
        Object rememberedValue4 = composer.rememberedValue();
        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Shape m8408pebble0680j_4;
                    m8408pebble0680j_4 = SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(28.0f));
                    return m8408pebble0680j_4;
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        final MutableState mutableState4 = mutableState3;
        GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m819paddingVpY3zN4, m4738copywmQWz5c$default2, (Function0) rememberedValue4, m4738copywmQWz5c$default3, null, ComposableLambdaKt.rememberComposableLambda(-1601867571, true, new Function3() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SettingsScreenKt.SettingsScreen$lambda$195$lambda$194$lambda$193$lambda$192(SP.this, coroutineScope, context, mutableState4, mutableState2, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, composer, 54), composer, 1600560, 32);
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

    static final Unit SettingsScreen$lambda$195$lambda$194$lambda$175$lambda$174(long j, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        DrawScope.m5307drawRectnJ9OG0$default(drawWithContent, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$194$lambda$178$lambda$177(MutableState mutableState) {
        SettingsScreen$lambda$66(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$194$lambda$193$lambda$192(SP sp, final CoroutineScope coroutineScope, final Context context, final MutableState mutableState, final MutableState mutableState2, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1294@55710L39,1296@55844L2,1290@55522L2334:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1601867571, i, -1, "com.icq.wd.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:1290)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1796437004, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(rememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1796432753, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda46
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
            Modifier m818padding3ABfNKs = PaddingKt.m818padding3ABfNKs(ClickableKt.m295clickableO2vRcR0$default(fillMaxWidth$default, mutableInteractionSource, null, false, null, null, (Function0) rememberedValue2, 28, null), Dp.m7522constructorimpl(22.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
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
            Updater.m4017setimpl(m4009constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2058324873, "C1300@55969L707,1314@56701L30,1315@56756L211,1319@56992L30,1320@57047L787:SettingsScreen.kt#5tn54d");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4017setimpl(m4009constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 406602693, "C1301@56051L52,1302@56132L29,1303@56190L460:SettingsScreen.kt#5tn54d");
            m8397IconBadge7njIho0(WarningKt.getWarning(Icons.Filled.INSTANCE), sWarning, Dp.m7522constructorimpl(38.0f), sp, 0.0f, composer, 432, 16);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f)), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion2);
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
            Updater.m4017setimpl(m4009constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -900307679, "C1304@56231L193,1308@56457L163:SettingsScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("导入配置确认", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(17), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("此操作将覆盖当前配置", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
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
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(14.0f)), composer, 6);
            AppTextKt.m8326BasicTextRWo7tUw("将用所选文件覆盖当前的授权、模式与开关配置，导入后需重启应用生效。确定继续吗？", null, new TextStyle(Color.m4738copywmQWz5c$default(sp.getContent(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(20), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(18.0f)), composer, 6);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion3);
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
            Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -139916605, "C1326@57410L29,1321@57134L335,1333@57754L24,1328@57498L310:SettingsScreen.kt#5tn54d");
            long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(sp.getContent(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1112883909, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191$lambda$190$lambda$187$lambda$186(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8394DialogButton8V94_ZQ("取消", m4738copywmQWz5c$default, sp, weight$default, (Function0) rememberedValue3, composer, 24582, 0);
            long j = sDanger;
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1112872906, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(context);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191$lambda$190$lambda$189$lambda$188(CoroutineScope.this, mutableState2, mutableState, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8394DialogButton8V94_ZQ("确认导入", j, sp, weight$default2, (Function0) rememberedValue4, composer, 54, 0);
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
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191$lambda$190$lambda$187$lambda$186(MutableState mutableState) {
        SettingsScreen$lambda$66(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$195$lambda$194$lambda$193$lambda$192$lambda$191$lambda$190$lambda$189$lambda$188(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, Context context) {
        SettingsScreen$applyPendingImport(coroutineScope, mutableState, mutableState2, context);
        return Unit.INSTANCE;
    }

    private static final void RevealSection(final int i, Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i2) {
        int i3;
        final Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> function32;
        Composer startRestartGroup = composer.startRestartGroup(-1761159905);
        ComposerKt.sourceInformation(startRestartGroup, "C(RevealSection)N(index,content)1349@58068L34,1350@58128L18,1350@58107L39,1356@58417L10,1351@58151L345:SettingsScreen.kt#5tn54d");
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            function32 = function3;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1761159905, i3, -1, "com.icq.wd.ui.screens.RevealSection (SettingsScreen.kt:1348)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -257549631, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -257547727, "CC(remember):SettingsScreen.kt#9igjgp");
            SettingsScreenKt$RevealSection$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new SettingsScreenKt$RevealSection$1$1(mutableState, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
            boolean RevealSection$lambda$198 = RevealSection$lambda$198(mutableState);
            int i4 = i * 60;
            EnterTransition fadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(420, i4, null, 4, null), 0.0f, 2, null);
            TweenSpec tween = AnimationSpecKt.tween(560, i4, EasingKt.getFastOutSlowInEasing());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -257538487, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(SettingsScreenKt.RevealSection$lambda$202$lambda$201(((Integer) obj).intValue()));
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            function32 = function3;
            AnimatedVisibilityKt.AnimatedVisibility(RevealSection$lambda$198, (Modifier) null, fadeIn$default.plus(EnterExitTransitionKt.slideInVertically(tween, (Function1) rememberedValue3)), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null), (String) null, function32, startRestartGroup, ((i3 << 12) & 458752) | 3072, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.RevealSection$lambda$203(i, function32, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean RevealSection$lambda$198(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RevealSection$lambda$199(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final int RevealSection$lambda$202$lambda$201(int i) {
        return i / 6;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PrefGroup(final int r12, final java.lang.String r13, final java.lang.String r14, final com.icq.wd.ui.screens.SP r15, java.lang.String r16, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.runtime.Composer r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit PrefGroup$lambda$205(String str, String str2, SP sp, String str3, Function3 function3, AnimatedVisibilityScope RevealSection, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(RevealSection, "$this$RevealSection");
        ComposerKt.sourceInformation(composer, "C1373@58756L262:SettingsScreen.kt#5tn54d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(877597164, i, -1, "com.icq.wd.ui.screens.PrefGroup.<anonymous> (SettingsScreen.kt:1373)");
        }
        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
        Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
        ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
        Updater.m4017setimpl(m4009constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 1853791603, "C1377@58898L88,1378@58999L9:SettingsScreen.kt#5tn54d");
        SectionLabel(str, str2, sp, str3, composer, 0, 0);
        function3.invoke(columnScopeInstance, composer, 6);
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

    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void SectionLabel(final java.lang.String r52, final java.lang.String r53, com.icq.wd.ui.screens.SP r54, java.lang.String r55, androidx.compose.runtime.Composer r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* renamed from: PrefHeader-cbhI11c, reason: not valid java name */
    private static final void m8400PrefHeadercbhI11c(final Backdrop backdrop, final SP sp, final String str, final long j, final boolean z, final float f, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        SP sp2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-1389104717);
        ComposerKt.sourceInformation(startRestartGroup, "C(PrefHeader)N(backdrop,sp,chipText,chipColor:c#ui.graphics.Color,chipPulsing,topPadding:c#ui.unit.Dp,onChipClick)1434@60389L1719:SettingsScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(backdrop) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            sp2 = sp;
            i2 |= startRestartGroup.changed(sp2) ? 32 : 16;
        } else {
            sp2 = sp;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changed(f) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 1048576 : 524288;
        }
        if (!startRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1389104717, i2, -1, "com.icq.wd.ui.screens.PrefHeader (SettingsScreen.kt:1433)");
            }
            Modifier m822paddingqDBjuR0$default = PaddingKt.m822paddingqDBjuR0$default(ZIndexModifierKt.zIndex(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 10.0f), Dp.m7522constructorimpl(20.0f), Dp.m7522constructorimpl(Dp.m7522constructorimpl(8.0f) + f), Dp.m7522constructorimpl(16.0f), 0.0f, 8, null);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, centerVertically, startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m822paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = i2;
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
            Updater.m4017setimpl(m4009constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 37499999, "C1442@60681L568,1464@61483L39,1461@61352L13,1468@61621L481,1458@61258L844:SettingsScreen.kt#5tn54d");
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -614194670, "C1443@60723L308,1452@61044L29,1453@61086L153:SettingsScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("SYSTEM · PREFERENCES", null, new TextStyle(Color.m4738copywmQWz5c$default(sp2.getAccent(), 0.78f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(8.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(1.7d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, 6, 1018);
            composer2 = startRestartGroup;
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(1.0f)), composer2, 6);
            AppTextKt.m8326BasicTextRWo7tUw("设置", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(21), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(0.5d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1384239362, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = composer2.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer2.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier m295clickableO2vRcR0$default = ClickableKt.m295clickableO2vRcR0$default(companion, (MutableInteractionSource) rememberedValue, null, false, null, null, function0, 28, null);
            ComposerKt.sourceInformationMarkerStart(composer2, -1384243580, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue2 = composer2.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.PrefHeader_cbhI11c$lambda$216$lambda$213$lambda$212();
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m295clickableO2vRcR0$default, panel, (Function0) rememberedValue2, shadow, null, ComposableLambdaKt.rememberComposableLambda(-1074423447, true, new Function3() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.PrefHeader_cbhI11c$lambda$216$lambda$215(j, z, str, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, (i3 & 14) | 1575936, 32);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.PrefHeader_cbhI11c$lambda$217(Backdrop.this, sp, str, j, z, f, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Shape PrefHeader_cbhI11c$lambda$216$lambda$213$lambda$212() {
        return new Capsule(null, 1, null);
    }

    static final Unit PrefHeader_cbhI11c$lambda$216$lambda$215(long j, boolean z, String str, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1469@61635L457:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1074423447, i, -1, "com.icq.wd.ui.screens.PrefHeader.<anonymous>.<anonymous> (SettingsScreen.kt:1469)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN4);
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 192208313, "C1473@61817L55,1474@61889L28,1475@61934L144:SettingsScreen.kt#5tn54d");
            m8401PulseDotDxzAY5Q(j, z, Dp.m7522constructorimpl(7.0f), composer, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer, 6);
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(j, TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    /* JADX WARN: Removed duplicated region for block: B:108:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void LicensePassCard(final com.kyant.backdrop.Backdrop r31, final com.icq.wd.ui.screens.SP r32, final boolean r33, final boolean r34, final boolean r35, final int r36, final java.lang.String r37, final java.lang.String r38, final java.lang.String r39, final java.lang.String r40, final boolean r41, final kotlin.jvm.functions.Function0<kotlin.Unit> r42, final kotlin.jvm.functions.Function0<kotlin.Unit> r43, androidx.compose.runtime.Composer r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit LicensePassCard$lambda$239(final SP sp, String str, String str2, long j, final boolean z, boolean z2, String str3, boolean z3, String str4, String str5, String str6, Function0 function0, Backdrop backdrop, Function0 function02, final boolean z4, BoxScope GlassPanel, Composer composer, int i) {
        String str7;
        boolean z5;
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1537@63529L480,1534@63429L7368:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-700576716, i, -1, "com.icq.wd.ui.screens.LicensePassCard.<anonymous> (SettingsScreen.kt:1534)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1055645396, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changed = composer.changed(sp);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreenKt.LicensePassCard$lambda$239$lambda$221$lambda$220(SP.this, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(DrawModifierKt.drawBehind(fillMaxWidth$default, (Function1) rememberedValue), Dp.m7522constructorimpl(18.0f), Dp.m7522constructorimpl(16.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN4);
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
            Updater.m4017setimpl(m4009constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1665712239, "C1552@64123L952,1575@65089L30,1578@65161L2327,1628@67502L29,1629@67544L180,1636@67738L30,1639@67802L2985:SettingsScreen.kt#5tn54d");
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default2);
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
            Updater.m4017setimpl(m4009constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 302941859, "C1556@64275L75,1557@64367L27,1558@64411L650:SettingsScreen.kt#5tn54d");
            if (!z || z2) {
                str7 = "CC(remember):SettingsScreen.kt#9igjgp";
                z5 = false;
            } else {
                str7 = "CC(remember):SettingsScreen.kt#9igjgp";
                z5 = true;
            }
            String str8 = str7;
            m8404StatusPill8V94_ZQ(str2, j, sp, z5, null, composer, 0, 16);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(44.0f)), m8408pebble0680j_4(Dp.m7522constructorimpl(15.0f))), Color.m4738copywmQWz5c$default(j, sp.getIsLight() ? 0.12f : 0.15f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(j, 0.35f, 0.0f, 0.0f, 0.0f, 14, null), m8408pebble0680j_4(Dp.m7522constructorimpl(15.0f)));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m275borderxT4_qwU);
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
            Updater.m4017setimpl(m4009constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 302878923, "C1566@64815L228:SettingsScreen.kt#5tn54d");
            IconKt.m2162Iconww6aTOc(VerifiedUserKt.getVerifiedUser(Icons.Filled.INSTANCE), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(22.0f)), j, composer, 432, 0);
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
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(14.0f)), composer, 6);
            Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), bottom, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default3);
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
            Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1077754493, "C1582@65303L1397,1613@66717L29,1614@66763L711:SettingsScreen.kt#5tn54d");
            Modifier weight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, weight$default);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer m4009constructorimpl5 = Updater.m4009constructorimpl(composer);
            Updater.m4017setimpl(m4009constructorimpl5, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -457136041, "C1583@65353L345,1592@65719L29,1593@65769L913:SettingsScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("REMAINING · 剩余有效", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(8.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(1.4d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(3.0f)), composer, 6);
            Alignment.Vertical bottom2 = Alignment.INSTANCE.getBottom();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), bottom2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor6);
            } else {
                composer.useNode();
            }
            Composer m4009constructorimpl6 = Updater.m4009constructorimpl(composer);
            Updater.m4017setimpl(m4009constructorimpl6, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1948966739, "C1594@65837L408:SettingsScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(str3, null, new TextStyle(sp.getContent(), TextUnitKt.getSp(str3.length() <= 3 ? 46 : 34), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(-1), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
            Composer composer2 = composer;
            String str9 = str3;
            int i2 = 0;
            while (true) {
                if (i2 < str9.length()) {
                    if (!Character.isDigit(str9.charAt(i2))) {
                        composer2.startReplaceGroup(-2014303549);
                        break;
                    }
                    i2++;
                } else {
                    composer2.startReplaceGroup(-1948516992);
                    ComposerKt.sourceInformation(composer2, "1604@66335L28,1605@66392L242");
                    SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(5.0f)), composer2, 6);
                    AppTextKt.m8326BasicTextRWo7tUw("天", PaddingKt.m822paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7522constructorimpl(8.0f), 7, null), new TextStyle(Color.m4738copywmQWz5c$default(sp.getContent(), 0.45f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 54, 1016);
                    composer2 = composer;
                    break;
                }
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f)), composer2, 6);
            Alignment.Horizontal end = Alignment.INSTANCE.getEnd();
            Modifier m822paddingqDBjuR0$default = PaddingKt.m822paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7522constructorimpl(4.0f), 7, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier7 = ComposedModifierKt.materializeModifier(composer2, m822paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor7);
            } else {
                composer2.useNode();
            }
            Composer m4009constructorimpl7 = Updater.m4009constructorimpl(composer2);
            Updater.m4017setimpl(m4009constructorimpl7, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl7, Integer.valueOf(hashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl7, materializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -142019420, "C1618@66931L79,1619@67031L29,1620@67081L90,1621@67192L29,1622@67242L75,1623@67338L29,1624@67388L68:SettingsScreen.kt#5tn54d");
            MetaLine("卡型", z3 ? "永久卡" : z ? "限时卡" : "—", sp, composer2, 6);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(3.0f)), composer2, 6);
            MetaLine("卡密", !StringsKt.isBlank(str4) ? LicenseManager.INSTANCE.maskCardKey(str4) : "—", sp, composer2, 6);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(3.0f)), composer2, 6);
            MetaLine("到期", StringsKt.isBlank(str5) ? "—" : StringsKt.take(str5, 10), sp, composer2, 6);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(3.0f)), composer2, 6);
            MetaLine("设备", !StringsKt.isBlank(str6) ? "已绑定" : "未绑定", sp, composer2, 6);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer2, 6);
            Composer composer3 = composer2;
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(sp.getDim(), TextUnitKt.getSp(10.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer3, 1597440, 938);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(14.0f)), composer3, 6);
            Modifier fillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 6);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier8 = ComposedModifierKt.materializeModifier(composer3, fillMaxWidth$default4);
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
            Updater.m4017setimpl(m4009constructorimpl8, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl8, Integer.valueOf(hashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl8, materializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 1214921407, "C:SettingsScreen.kt#5tn54d");
            if (!z || z2) {
                composer3.startReplaceGroup(1214884826);
                ComposerKt.sourceInformation(composer3, "1649@68258L17,1651@68354L260,1644@68012L602");
                float m7522constructorimpl = Dp.m7522constructorimpl(52.0f);
                List listOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Gold.INSTANCE.m8423getGoldBright0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8422getGold0d7_KjU())});
                Modifier weight$default2 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer3, -1069180873, str8);
                Object rememberedValue2 = composer3.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Shape m8408pebble0680j_4;
                            m8408pebble0680j_4 = SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(18.0f));
                            return m8408pebble0680j_4;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                GlassDeckKt.m8335HeroButtonb7W0Lw(function0, backdrop, weight$default2, m7522constructorimpl, listOf, (Function0) rememberedValue2, ComposableLambdaKt.rememberComposableLambda(553904616, true, new Function3() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SettingsScreenKt.LicensePassCard$lambda$239$lambda$238$lambda$237$lambda$231(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer3, 54), composer3, 1797120, 0);
                composer.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(1215573925);
                ComposerKt.sourceInformation(composer3, "1663@68904L17,1665@69000L819,1658@68660L1159,1692@70263L39,1684@69868L887");
                float m7522constructorimpl2 = Dp.m7522constructorimpl(52.0f);
                List listOf2 = CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Gold.INSTANCE.m8423getGoldBright0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8422getGold0d7_KjU())});
                Modifier weight$default3 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer3, -1069160201, str8);
                Object rememberedValue3 = composer3.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Shape m8408pebble0680j_4;
                            m8408pebble0680j_4 = SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(18.0f));
                            return m8408pebble0680j_4;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                GlassDeckKt.m8335HeroButtonb7W0Lw(function02, backdrop, weight$default3, m7522constructorimpl2, listOf2, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(-332584015, true, new Function3() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SettingsScreenKt.LicensePassCard$lambda$239$lambda$238$lambda$237$lambda$234(z4, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer3, 54), composer3, 1797120, 0);
                Modifier m275borderxT4_qwU2 = BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m850height3ABfNKs(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(96.0f)), Dp.m7522constructorimpl(52.0f)), m8408pebble0680j_4(Dp.m7522constructorimpl(18.0f))), sp.getInset(), null, 2, null), Dp.m7522constructorimpl(1.0f), sp.getHairline(), m8408pebble0680j_4(Dp.m7522constructorimpl(18.0f)));
                ComposerKt.sourceInformationMarkerStart(composer3, -1069116691, str8);
                Object rememberedValue4 = composer3.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                    composer3.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier m295clickableO2vRcR0$default = ClickableKt.m295clickableO2vRcR0$default(m275borderxT4_qwU2, (MutableInteractionSource) rememberedValue4, null, false, null, null, function0, 28, null);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap9 = composer3.getCurrentCompositionLocalMap();
                Modifier materializeModifier9 = ComposedModifierKt.materializeModifier(composer3, m295clickableO2vRcR0$default);
                Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor9);
                } else {
                    composer3.useNode();
                }
                Composer m4009constructorimpl9 = Updater.m4009constructorimpl(composer3);
                Updater.m4017setimpl(m4009constructorimpl9, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl9, Integer.valueOf(hashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl9, materializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -727919847, "C1698@70547L186:SettingsScreen.kt#5tn54d");
                AppTextKt.m8326BasicTextRWo7tUw("换卡", null, new TextStyle(Color.m4738copywmQWz5c$default(sp.getContent(), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer3, 6, 1018);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endReplaceGroup();
            }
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
        }
        return Unit.INSTANCE;
    }

    static final Unit LicensePassCard$lambda$239$lambda$221$lambda$220(SP sp, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        Brush.Companion companion = Brush.INSTANCE;
        Color[] colorArr = new Color[2];
        colorArr[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(sGold, sp.getIsLight() ? 0.12f : 0.16f, 0.0f, 0.0f, 0.0f, 14, null));
        colorArr[1] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
        DrawScope.m5306drawRectAsUm42w$default(drawBehind, Brush.Companion.m4690radialGradientP_VxKs$default(companion, CollectionsKt.listOf((Object[]) colorArr), Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * 0.86f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L)), 0.85f * Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)), 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit LicensePassCard$lambda$239$lambda$238$lambda$237$lambda$231(boolean z, RowScope HeroButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(HeroButton, "$this$HeroButton");
        ComposerKt.sourceInformation(composer, "C1652@68380L212:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(553904616, i, -1, "com.icq.wd.ui.screens.LicensePassCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:1652)");
            }
            AppTextKt.m8326BasicTextRWo7tUw(!z ? "输 入 卡 密 激 活" : "重 新 激 活", null, new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(15), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit LicensePassCard$lambda$239$lambda$238$lambda$237$lambda$234(boolean z, RowScope HeroButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(HeroButton, "$this$HeroButton");
        ComposerKt.sourceInformation(composer, "C1678@69596L201:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-332584015, i, -1, "com.icq.wd.ui.screens.LicensePassCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:1666)");
            }
            if (z) {
                composer.startReplaceGroup(479208036);
                ComposerKt.sourceInformation(composer, "1667@69073L28,1668@69130L28");
                m8402RingSpinnerek8zF_U(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), composer, 6);
                SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer, 6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(479361300);
                ComposerKt.sourceInformation(composer, "1670@69220L268,1676@69517L28");
                IconKt.m2162Iconww6aTOc(RefreshKt.getRefresh(Icons.Filled.INSTANCE), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(16.0f)), Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), composer, 3504, 0);
                SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(2.0f)), composer, 6);
                composer.endReplaceGroup();
            }
            AppTextKt.m8326BasicTextRWo7tUw(z ? "验证中…" : "在线验证", null, new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(15), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void MetaLine(String str, String str2, final SP sp, Composer composer, final int i) {
        int i2;
        final String str3;
        final String str4;
        Composer startRestartGroup = composer.startRestartGroup(946306770);
        ComposerKt.sourceInformation(startRestartGroup, "C(MetaLine)N(label,value,sp)1712@70913L350:SettingsScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changed(sp) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            str3 = str;
            str4 = str2;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(946306770, i2, -1, "com.icq.wd.ui.screens.MetaLine (SettingsScreen.kt:1711)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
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
            Updater.m4017setimpl(m4009constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -455540677, "C1713@70975L131,1718@71115L142:SettingsScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(str, SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(26.0f)), new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, (i2 & 14) | 48, 1016);
            str4 = str2;
            str3 = str;
            AppTextKt.m8326BasicTextRWo7tUw(str4, null, new TextStyle(Color.m4738copywmQWz5c$default(sp.getContent(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(10.5d), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, (i2 >> 3) & 14, 1018);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.MetaLine$lambda$242(str3, str4, sp, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e9  */
    /* renamed from: ModeRow-mxsUjTo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8398ModeRowmxsUjTo(final androidx.compose.ui.graphics.vector.ImageVector r79, final java.lang.String r80, final java.lang.String r81, final java.lang.String r82, final long r83, final boolean r85, com.icq.wd.ui.screens.SP r86, boolean r87, final kotlin.jvm.functions.Function0<kotlin.Unit> r88, androidx.compose.runtime.Composer r89, final int r90, final int r91) {
        /*
            Method dump skipped, instructions count: 1899
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: ThemeTile-Y2L_72g, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8406ThemeTileY2L_72g(final androidx.compose.ui.graphics.Brush r57, final long r58, final androidx.compose.ui.graphics.vector.ImageVector r60, final java.lang.String r61, final boolean r62, com.icq.wd.ui.screens.SP r63, androidx.compose.ui.Modifier r64, final kotlin.jvm.functions.Function0<kotlin.Unit> r65, androidx.compose.runtime.Composer r66, final int r67, final int r68) {
        /*
            Method dump skipped, instructions count: 1278
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* renamed from: SwitchCard-hYmLsZ8, reason: not valid java name */
    private static final void m8405SwitchCardhYmLsZ8(final Backdrop backdrop, final SP sp, final ImageVector imageVector, final long j, final String str, final String str2, final boolean z, final Function1<? super Boolean, Unit> function1, Composer composer, final int i) {
        int i2;
        SP sp2;
        ImageVector imageVector2;
        String str3;
        String str4;
        boolean z2;
        Function1<? super Boolean, Unit> function12;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-243187615);
        ComposerKt.sourceInformation(startRestartGroup, "C(SwitchCard)N(backdrop,sp,icon,tint:c#ui.graphics.Color,title,subtitle,checked,onToggle)1923@77327L17,1928@77482L2757,1920@77245L2994:SettingsScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(backdrop) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            sp2 = sp;
            i2 |= startRestartGroup.changed(sp2) ? 32 : 16;
        } else {
            sp2 = sp;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            imageVector2 = imageVector;
            i2 |= startRestartGroup.changed(imageVector2) ? 256 : 128;
        } else {
            imageVector2 = imageVector;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            str3 = str;
            i2 |= startRestartGroup.changed(str3) ? 16384 : 8192;
        } else {
            str3 = str;
        }
        if ((196608 & i) == 0) {
            str4 = str2;
            i2 |= startRestartGroup.changed(str4) ? 131072 : 65536;
        } else {
            str4 = str2;
        }
        if ((1572864 & i) == 0) {
            z2 = z;
            i2 |= startRestartGroup.changed(z2) ? 1048576 : 524288;
        } else {
            z2 = z;
        }
        if ((12582912 & i) == 0) {
            function12 = function1;
            i2 |= startRestartGroup.changedInstance(function12) ? 8388608 : 4194304;
        } else {
            function12 = function1;
        }
        if (!startRestartGroup.shouldExecute((4793491 & i2) != 4793490, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-243187615, i2, -1, "com.icq.wd.ui.screens.SwitchCard (SettingsScreen.kt:1919)");
            }
            long panel = sp2.getPanel();
            long shadow = sp2.getShadow();
            int i3 = i2;
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1775054510, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Shape m8408pebble0680j_4;
                        m8408pebble0680j_4 = SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(22.0f));
                        return m8408pebble0680j_4;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SP sp3 = sp2;
            final ImageVector imageVector3 = imageVector2;
            final String str5 = str3;
            final String str6 = str4;
            final boolean z3 = z2;
            final Function1<? super Boolean, Unit> function13 = function12;
            composer2 = startRestartGroup;
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(-1916526029, true, new Function3() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda62
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SwitchCard_hYmLsZ8$lambda$264(Function1.this, z3, j, backdrop, imageVector3, sp3, str6, str5, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), composer2, (i3 & 14) | 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda73
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SwitchCard_hYmLsZ8$lambda$265(Backdrop.this, sp, imageVector, j, str, str2, z, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit SwitchCard_hYmLsZ8$lambda$264(final Function1 function1, final boolean z, long j, Backdrop backdrop, ImageVector imageVector, SP sp, String str, String str2, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1933@77629L39,1935@77726L22,1929@77492L2741:SettingsScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1916526029, i, -1, "com.icq.wd.ui.screens.SwitchCard.<anonymous> (SettingsScreen.kt:1929)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 759460858, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(rememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 759463945, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changed(z);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt.SwitchCard_hYmLsZ8$lambda$264$lambda$258$lambda$257(Function1.this, z);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(fillMaxWidth$default, mutableInteractionSource, null, false, null, null, (Function0) rememberedValue2, 28, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(14.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN4);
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1587583581, "C1939@77896L681,1958@78590L29,1959@78632L1307,1989@79952L29,1990@79994L229:SettingsScreen.kt#5tn54d");
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(42.0f)), m8408pebble0680j_4(Dp.m7522constructorimpl(15.0f))), Color.m4738copywmQWz5c$default(j, z ? 0.18f : 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(1.0f), z ? Color.m4738copywmQWz5c$default(j, 0.4f, 0.0f, 0.0f, 0.0f, 14, null) : Color.INSTANCE.m4774getTransparent0d7_KjU(), m8408pebble0680j_4(Dp.m7522constructorimpl(15.0f)));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m275borderxT4_qwU);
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
            Updater.m4017setimpl(m4009constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 772604933, "C1951@78382L181:SettingsScreen.kt#5tn54d");
            IconKt.m2162Iconww6aTOc(imageVector, (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(21.0f)), j, composer, 432, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f)), composer, 6);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, weight$default);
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
            Updater.m4017setimpl(m4009constructorimpl3, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -606930549, "C1960@78678L983,1981@79678L29,1982@79724L201:SettingsScreen.kt#5tn54d");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -547298733, "C1961@78752L154:SettingsScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(str2, null, new TextStyle(sp.getContent(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
            if (z) {
                composer.startReplaceGroup(-547118066);
                ComposerKt.sourceInformation(composer, "1966@78966L28,1967@79019L602");
                SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer, 6);
                Modifier clip = ClipKt.clip(Modifier.INSTANCE, new Capsule(null, 1, null));
                long j2 = sSuccess;
                Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(clip, Color.m4738copywmQWz5c$default(j2, 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(0.8f), Color.m4738copywmQWz5c$default(j2, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), new Capsule(null, 1, null)), Dp.m7522constructorimpl(7.0f), Dp.m7522constructorimpl(1.5f));
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN42);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor5);
                } else {
                    composer.useNode();
                }
                Composer m4009constructorimpl5 = Updater.m4009constructorimpl(composer);
                Updater.m4017setimpl(m4009constructorimpl5, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 243332222, "C1974@79418L177:SettingsScreen.kt#5tn54d");
                AppTextKt.m8326BasicTextRWo7tUw("已开启", null, new TextStyle(j2, TextUnitKt.getSp(8.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            } else {
                composer.startReplaceGroup(-625449331);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(2.0f)), composer, 6);
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(sp.getDim(), TextUnitKt.getSp(10.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 1597440, 938);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f)), composer, 6);
            LiquidSwitchKt.m8340LiquidSwitchwBJOh4Y(z, function1, backdrop, null, j, Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    static final Unit SwitchCard_hYmLsZ8$lambda$264$lambda$258$lambda$257(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    /* renamed from: SliderBlock-mwpFuRA, reason: not valid java name */
    public static final void m8403SliderBlockmwpFuRA(final ImageVector icon, final String title, final String valueText, final String hint, final float f, final ClosedFloatingPointRange<Float> range, final long j, final SP sp, final Function1<? super Float, Unit> onValueChange, final Function0<Unit> onValueChangeFinished, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(valueText, "valueText");
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(sp, "sp");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(onValueChangeFinished, "onValueChangeFinished");
        Composer startRestartGroup = composer.startRestartGroup(345520855);
        ComposerKt.sourceInformation(startRestartGroup, "C(SliderBlock)N(icon,title,valueText,hint,value,range,tint:c#ui.graphics.Color,sp,onValueChange,onValueChangeFinished)2015@80574L1396:SettingsScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(icon) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(title) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changed(valueText) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(hint) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changed(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changed(range) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= startRestartGroup.changed(j) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= startRestartGroup.changed(sp) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(onValueChange) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(onValueChangeFinished) ? C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if (!startRestartGroup.shouldExecute((306783379 & i2) != 306783378, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(345520855, i2, -1, "com.icq.wd.ui.screens.SliderBlock (SettingsScreen.kt:2014)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m819paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -814972589, "C2020@80713L933,2046@81655L29,2047@81693L271:SettingsScreen.kt#5tn54d");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 54409017, "C2021@80779L32,2022@80824L29,2023@80866L325,2033@81204L432:SettingsScreen.kt#5tn54d");
            int i4 = i3 >> 12;
            m8397IconBadge7njIho0(icon, j, Dp.m7522constructorimpl(30.0f), sp, 0.0f, startRestartGroup, (i3 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | ((i3 >> 15) & 112) | (i4 & 7168), 16);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f)), startRestartGroup, 6);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1167172141, "C2024@80912L142,2028@81071L106:SettingsScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(title, null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, (i3 >> 3) & 14, 1018);
            AppTextKt.m8326BasicTextRWo7tUw(hint, null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, (i3 >> 9) & 14, 1018);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, new Capsule(null, 1, null)), sp.getInset(), null, 2, null), Dp.m7522constructorimpl(0.8f), sp.getHairline(), new Capsule(null, 1, null)), Dp.m7522constructorimpl(10.0f), Dp.m7522constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(startRestartGroup, m819paddingVpY3zN42);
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
            Updater.m4017setimpl(m4009constructorimpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1858490656, "C2040@81482L140:SettingsScreen.kt#5tn54d");
            int i5 = i3 >> 6;
            AppTextKt.m8326BasicTextRWo7tUw(valueText, null, new TextStyle(j, TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, i5 & 14, 1018);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(4.0f)), startRestartGroup, 6);
            int i6 = i3 >> 21;
            m8395GlassSlider3f6hBDE(f, onValueChange, onValueChangeFinished, range, j, sp, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), startRestartGroup, (i4 & 14) | 1572864 | (i6 & 112) | (i6 & 896) | (i5 & 7168) | (57344 & i5) | (458752 & i5), 0);
            composer2 = startRestartGroup;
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SliderBlock_mwpFuRA$lambda$270(ImageVector.this, title, valueText, hint, f, range, j, sp, onValueChange, onValueChangeFinished, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00af  */
    /* renamed from: GlassSlider-3f6hBDE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8395GlassSlider3f6hBDE(final float r35, final kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r36, final kotlin.jvm.functions.Function0<kotlin.Unit> r37, final kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r38, final long r39, final com.icq.wd.ui.screens.SP r41, androidx.compose.ui.Modifier r42, androidx.compose.runtime.Composer r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1560
            To view this dump add '--comments-level debug' option
        */
        
    }

    private static final float GlassSlider_3f6hBDE$lambda$274(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GlassSlider_3f6hBDE$setAt(float f, State<? extends ClosedFloatingPointRange<Float>> state, State<? extends Function1<? super Float, Unit>> state2, MutableFloatState mutableFloatState, float f2) {
        float coerceIn = RangesKt.coerceIn((f2 - f) / RangesKt.coerceAtLeast(GlassSlider_3f6hBDE$lambda$274(mutableFloatState) - (2.0f * f), 1.0f), 0.0f, 1.0f);
        ClosedFloatingPointRange<Float> value = state.getValue();
        state2.getValue().invoke(Float.valueOf(value.getStart().floatValue() + (coerceIn * (value.getEndInclusive().floatValue() - value.getStart().floatValue()))));
    }

    static final Unit GlassSlider_3f6hBDE$lambda$277$lambda$276(MutableFloatState mutableFloatState, IntSize intSize) {
        mutableFloatState.setFloatValue((int) (intSize.m7697unboximpl() >> 32));
        return Unit.INSTANCE;
    }

    static final IntOffset GlassSlider_3f6hBDE$lambda$284$lambda$282$lambda$281(float f, float f2, float f3, MutableFloatState mutableFloatState, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m7641boximpl(IntOffset.m7644constructorimpl(MathKt.roundToInt((f + (f2 * RangesKt.coerceAtLeast(GlassSlider_3f6hBDE$lambda$274(mutableFloatState) - (2.0f * f), 1.0f))) - f3) << 32));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00bf  */
    /* renamed from: PermTile-X-z6DiA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8399PermTileXz6DiA(final androidx.compose.ui.graphics.vector.ImageVector r80, final java.lang.String r81, final java.lang.String r82, final long r83, final long r85, final com.icq.wd.ui.screens.SP r87, androidx.compose.ui.Modifier r88, final kotlin.jvm.functions.Function0<kotlin.Unit> r89, androidx.compose.runtime.Composer r90, final int r91, final int r92) {
        /*
            Method dump skipped, instructions count: 1349
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00de  */
    /* renamed from: TileAction-mxsUjTo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8407TileActionmxsUjTo(final androidx.compose.ui.graphics.vector.ImageVector r61, final java.lang.String r62, final java.lang.String r63, final java.lang.String r64, final long r65, final boolean r67, final com.icq.wd.ui.screens.SP r68, androidx.compose.ui.Modifier r69, final kotlin.jvm.functions.Function0<kotlin.Unit> r70, androidx.compose.runtime.Composer r71, final int r72, final int r73) {
        /*
            Method dump skipped, instructions count: 1718
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void AboutRow(final java.lang.String r54, final java.lang.String r55, com.icq.wd.ui.screens.SP r56, kotlin.jvm.functions.Function0<kotlin.Unit> r57, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r58, androidx.compose.runtime.Composer r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 912
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* renamed from: ActionPill-3IgeMak, reason: not valid java name */
    private static final void m8393ActionPill3IgeMak(final String str, final long j, final SP sp, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(1884783854);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionPill)N(text,tint:c#ui.graphics.Color,sp,onClick)2355@91367L39,2349@91130L554:SettingsScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1043) != 1042, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1884783854, i2, -1, "com.icq.wd.ui.screens.ActionPill (SettingsScreen.kt:2348)");
            }
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, new Capsule(null, 1, null)), Color.m4738copywmQWz5c$default(j, 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(0.8f), Color.m4738copywmQWz5c$default(j, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), new Capsule(null, 1, null));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1198903915, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(m275borderxT4_qwU, (MutableInteractionSource) rememberedValue, null, false, null, null, function0, 28, null), Dp.m7522constructorimpl(11.0f), Dp.m7522constructorimpl(5.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m819paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1706933630, "C2361@91565L113:SettingsScreen.kt#5tn54d");
            composer2 = startRestartGroup;
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(j, TextUnitKt.getSp(10.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, i2 & 14, 1018);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.ActionPill_3IgeMak$lambda$303(str, j, sp, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x006c  */
    /* renamed from: DialogButton-8V94_ZQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8394DialogButton8V94_ZQ(final java.lang.String r42, final long r43, final com.icq.wd.ui.screens.SP r45, androidx.compose.ui.Modifier r46, final kotlin.jvm.functions.Function0<kotlin.Unit> r47, androidx.compose.runtime.Composer r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0059  */
    /* renamed from: StatusPill-8V94_ZQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8404StatusPill8V94_ZQ(final java.lang.String r45, final long r46, final com.icq.wd.ui.screens.SP r48, boolean r49, androidx.compose.ui.Modifier r50, androidx.compose.runtime.Composer r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0077  */
    /* renamed from: IconBadge-7njIho0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8397IconBadge7njIho0(final androidx.compose.ui.graphics.vector.ImageVector r26, final long r27, final float r29, final com.icq.wd.ui.screens.SP r30, float r31, androidx.compose.runtime.Composer r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004f  */
    /* renamed from: HairLine-rAjV9yQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final Unit m8396HairLinerAjV9yQ(SP sp, float f, Composer composer, int i, int i2) {
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BallStyleTile(androidx.compose.ui.Modifier r54, final com.icq.wd.service.BallStyle r55, final boolean r56, final com.icq.wd.service.BallStyleRenderer r57, final android.graphics.Bitmap r58, final com.icq.wd.ui.screens.SP r59, boolean r60, final kotlin.jvm.functions.Function0<kotlin.Unit> r61, androidx.compose.runtime.Composer r62, final int r63, final int r64) {
        /*
            Method dump skipped, instructions count: 1398
            To view this dump add '--comments-level debug' option
        */
        
    }

    public static final void IslandStyleTile(Modifier modifier, final IslandStyle style, final boolean z, final float f, final SP sp, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        float m7522constructorimpl;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(sp, "sp");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(333359354);
        ComposerKt.sourceInformation(startRestartGroup, "C(IslandStyleTile)N(modifier,style,selected,phase,sp,onClick)2556@97495L39,2546@97088L1732:SettingsScreen.kt#5tn54d");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(style.ordinal()) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changed(sp) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onClick) ? 131072 : 65536;
        }
        if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(333359354, i3, -1, "com.icq.wd.ui.screens.IslandStyleTile (SettingsScreen.kt:2545)");
            }
            Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(companion, m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f))), z ? Color.m4738copywmQWz5c$default(sp.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null) : sp.getInset(), null, 2, null);
            if (z) {
                m7522constructorimpl = Dp.m7522constructorimpl(1.5f);
            } else {
                m7522constructorimpl = Dp.m7522constructorimpl(1.0f);
            }
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(m264backgroundbw27NRU$default, m7522constructorimpl, z ? sp.getAccent() : sp.getHairline(), m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f)));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1764188991, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i5 = i3;
            Modifier modifier4 = companion;
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(m275borderxT4_qwU, (MutableInteractionSource) rememberedValue, null, false, null, null, onClick, 28, null), Dp.m7522constructorimpl(9.0f), Dp.m7522constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m819paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -487127331, "C2562@97692L580,2581@98281L343,2591@98633L181:SettingsScreen.kt#5tn54d");
            Modifier m850height3ABfNKs = SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(46.0f));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m850height3ABfNKs);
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
            Updater.m4017setimpl(m4009constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1165760872, "C2568@97907L355,2568@97865L397:SettingsScreen.kt#5tn54d");
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 516585441, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean z2 = ((i5 & 112) == 32) | ((i5 & 7168) == 2048);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda82
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreenKt.IslandStyleTile$lambda$326$lambda$325$lambda$324$lambda$323(IslandStyle.this, f, (DrawScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CanvasKt.Canvas(fillMaxSize$default, (Function1) rememberedValue2, startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            String label = style.getLabel();
            long accent = z ? sp.getAccent() : sp.getContent();
            long sp2 = TextUnitKt.getSp(11);
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            composer2 = startRestartGroup;
            AppTextKt.m8326BasicTextRWo7tUw(label, null, new TextStyle(accent, sp2, z ? companion2.getBold() : companion2.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 1597440, 938);
            AppTextKt.m8326BasicTextRWo7tUw(style.getDesc(), null, new TextStyle(sp.getDim(), TextUnitKt.getSp(8.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 1597440, 938);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda83
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.IslandStyleTile$lambda$327(Modifier.this, style, z, f, sp, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void InvasionStyleTile(Modifier modifier, final InvasionStyle style, final boolean z, final float f, final SP sp, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        float m7522constructorimpl;
        Composer composer3;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(sp, "sp");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(1784940986);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvasionStyleTile)N(modifier,style,selected,phase,sp,onClick)2620@99474L39,2610@99067L2244:SettingsScreen.kt#5tn54d");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(style.ordinal()) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changed(sp) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onClick) ? 131072 : 65536;
        }
        if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1784940986, i3, -1, "com.icq.wd.ui.screens.InvasionStyleTile (SettingsScreen.kt:2609)");
            }
            Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(companion, m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f))), z ? Color.m4738copywmQWz5c$default(sp.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null) : sp.getInset(), null, 2, null);
            if (z) {
                m7522constructorimpl = Dp.m7522constructorimpl(1.5f);
            } else {
                m7522constructorimpl = Dp.m7522constructorimpl(1.0f);
            }
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(m264backgroundbw27NRU$default, m7522constructorimpl, z ? sp.getAccent() : sp.getHairline(), m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f)));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1636355585, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i5 = i3;
            Modifier modifier4 = companion;
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(m275borderxT4_qwU, (MutableInteractionSource) rememberedValue, null, false, null, null, onClick, 28, null), Dp.m7522constructorimpl(8.0f), Dp.m7522constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m819paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1965457693, "C2626@99671L1092,2656@100772L345,2666@101126L179:SettingsScreen.kt#5tn54d");
            Modifier m850height3ABfNKs = SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(46.0f));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m850height3ABfNKs);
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
            Updater.m4017setimpl(m4009constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -231477800, "C:SettingsScreen.kt#5tn54d");
            if (style == InvasionStyle.CLASSIC) {
                startRestartGroup.startReplaceGroup(-231459046);
                ComposerKt.sourceInformation(startRestartGroup, "2634@99957L73,2635@100047L181");
                LottieAnimationKt.LottieAnimation(InvasionStyleTile$lambda$334$lambda$333$lambda$329(RememberLottieCompositionKt.rememberLottieComposition(LottieCompositionSpec.Asset.m8147boximpl(LottieCompositionSpec.Asset.m8148constructorimpl("invasion.lottie")), null, null, null, null, null, startRestartGroup, 6, 62)), SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(42.0f)), false, false, null, 0.0f, Integer.MAX_VALUE, false, false, false, false, null, false, false, null, null, null, false, false, null, false, null, startRestartGroup, 1572912, 0, 0, 4194236);
                composer3 = startRestartGroup;
                composer3.endReplaceGroup();
            } else {
                composer3 = startRestartGroup;
                composer3.startReplaceGroup(-231089557);
                ComposerKt.sourceInformation(composer3, "2642@100354L385,2642@100312L427");
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 962380095, "CC(remember):SettingsScreen.kt#9igjgp");
                boolean z2 = ((i5 & 112) == 32) | ((i5 & 7168) == 2048);
                Object rememberedValue2 = composer3.rememberedValue();
                if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda44
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SettingsScreenKt.InvasionStyleTile$lambda$334$lambda$333$lambda$332$lambda$331(InvasionStyle.this, f, (DrawScope) obj);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                CanvasKt.Canvas(fillMaxSize$default, (Function1) rememberedValue2, composer3, 6);
                composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            String label = style.getLabel();
            long accent = z ? sp.getAccent() : sp.getContent();
            long sp2 = TextUnitKt.getSp(10.5d);
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            composer2 = composer3;
            AppTextKt.m8326BasicTextRWo7tUw(label, null, new TextStyle(accent, sp2, z ? companion2.getBold() : companion2.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 1597440, 938);
            AppTextKt.m8326BasicTextRWo7tUw(style.getDesc(), null, new TextStyle(sp.getDim(), TextUnitKt.getSp(8), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 1597440, 938);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.InvasionStyleTile$lambda$335(Modifier.this, style, z, f, sp, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final LottieComposition InvasionStyleTile$lambda$334$lambda$333$lambda$329(LottieCompositionResult lottieCompositionResult) {
        return lottieCompositionResult.getValue();
    }

    /* renamed from: RingSpinner-ek8zF_U, reason: not valid java name */
    private static final void m8402RingSpinnerek8zF_U(final long j, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-468337062);
        ComposerKt.sourceInformation(startRestartGroup, "C(RingSpinner)N(color:c#ui.graphics.Color)2678@101417L46,2679@101490L271,2688@101795L220,2688@101766L249:SettingsScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-468337062, i2, -1, "com.icq.wd.ui.screens.RingSpinner (SettingsScreen.kt:2677)");
            }
            final State<Float> animateFloat = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("sspinner", startRestartGroup, 6, 0), 0.0f, 360.0f, AnimationSpecKt.m172infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(800, 0, EasingKt.getFastOutSlowInEasing(), 2, null), RepeatMode.Restart, 0L, 4, null), "sspinnerAngle", startRestartGroup, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            Modifier m864size3ABfNKs = SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(15.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 899664086, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(animateFloat) | ((i2 & 14) == 4);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda104
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreenKt.RingSpinner_ek8zF_U$lambda$338$lambda$337(j, animateFloat, (DrawScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CanvasKt.Canvas(m864size3ABfNKs, (Function1) rememberedValue, startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda105
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.RingSpinner_ek8zF_U$lambda$339(j, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit RingSpinner_ek8zF_U$lambda$338$lambda$337(long j, State state, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        DrawScope.m5292drawArcyD3GUKo$default(Canvas, j, RingSpinner_ek8zF_U$lambda$336(state), 270.0f, false, 0L, 0L, 0.0f, new Stroke(Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(2.4f)), 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 880, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x005a  */
    /* renamed from: PulseDot-DxzAY5Q, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8401PulseDotDxzAY5Q(final long r23, final boolean r25, float r26, androidx.compose.runtime.Composer r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildConfigJson(Context context) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("app", context.getPackageName());
        jSONObject.put("version", 1);
        jSONObject.put("exported_at", System.currentTimeMillis());
        for (String str : configBackupPrefNames) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            JSONObject jSONObject2 = new JSONObject();
            Map<String, ?> all = sharedPreferences.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    Unit unit = Unit.INSTANCE;
                } else if ((value instanceof Boolean) || (value instanceof Integer) || (value instanceof Float) || (value instanceof String)) {
                    jSONObject2.put(key, value);
                } else if (value instanceof Long) {
                    jSONObject2.put(key, new JSONObject().put("__long", ((Number) value).longValue()));
                } else if (!(value instanceof Set)) {
                    jSONObject2.put(key, value.toString());
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : (Iterable) value) {
                        if (obj instanceof String) {
                            arrayList.add(obj);
                        }
                    }
                    jSONObject2.put(key, new JSONArray((Collection) arrayList));
                }
            }
            jSONObject.put(str, jSONObject2);
        }
        String jSONObject3 = jSONObject.toString(2);
        Intrinsics.checkNotNullExpressionValue(jSONObject3, "toString(...)");
        return jSONObject3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void restoreConfigJson(Context context, String str) {
        JSONObject optJSONObject;
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("app", "");
        Intrinsics.checkNotNull(optString);
        if (optString.length() > 0 && !Intrinsics.areEqual(optString, context.getPackageName())) {
            throw new IllegalArgumentException("备份来自其他应用 (" + optString + ")，无法导入");
        }
        for (String str2 : configBackupPrefNames) {
            if (jSONObject.has(str2) && (optJSONObject = jSONObject.optJSONObject(str2)) != null) {
                SharedPreferences.Editor clear = context.getSharedPreferences(str2, 0).edit().clear();
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object obj = optJSONObject.get(next);
                    if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                        Unit unit = Unit.INSTANCE;
                    } else if (obj instanceof Boolean) {
                        clear.putBoolean(next, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Integer) {
                        clear.putInt(next, ((Number) obj).intValue());
                    } else if (obj instanceof Double) {
                        clear.putFloat(next, (float) ((Number) obj).doubleValue());
                    } else if (obj instanceof Float) {
                        clear.putFloat(next, ((Number) obj).floatValue());
                    } else if (obj instanceof String) {
                        clear.putString(next, (String) obj);
                    } else if (obj instanceof JSONObject) {
                        JSONObject jSONObject2 = (JSONObject) obj;
                        if (jSONObject2.has("__long")) {
                            clear.putLong(next, jSONObject2.getLong("__long"));
                        }
                        Unit unit2 = Unit.INSTANCE;
                    } else if (obj instanceof JSONArray) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String optString2 = jSONArray.optString(i);
                            Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
                            linkedHashSet.add(optString2);
                        }
                        clear.putStringSet(next, linkedHashSet);
                    } else {
                        Unit unit3 = Unit.INSTANCE;
                    }
                }
                clear.apply();
            }
        }
    }

    /* renamed from: pebble-0680j_4$default, reason: not valid java name */
    public static /* synthetic */ Shape m8409pebble0680j_4$default(float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = Dp.m7522constructorimpl(26.0f);
        }
        return m8408pebble0680j_4(f);
    }

    private static final LicenseSnapshot SettingsScreen$lambda$6(State<LicenseSnapshot> state) {
        return state.getValue();
    }

    private static final float SettingsScreen$lambda$79(State<Float> state) {
        return state.getValue().floatValue();
    }

    static final Unit BallStyleTile$lambda$319$lambda$318$lambda$316$lambda$315(BallStyleRenderer ballStyleRenderer, BallStyle ballStyle, Bitmap bitmap, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        ballStyleRenderer.draw(AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()), ballStyle, Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32)) / 2.0f, Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L)) / 2.0f, Size.m4562getMinDimensionimpl(Canvas.mo5313getSizeNHjbRc()) / 2.0f, 0.0f, 0.0f, 0.6f, bitmap);
        return Unit.INSTANCE;
    }

    static final Unit IslandStyleTile$lambda$326$lambda$325$lambda$324$lambda$323(IslandStyle islandStyle, float f, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        IslandStyleRenderer.INSTANCE.drawPreview(AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()), islandStyle, Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L)), f, Canvas.getDensity());
        return Unit.INSTANCE;
    }

    static final Unit InvasionStyleTile$lambda$334$lambda$333$lambda$332$lambda$331(InvasionStyle invasionStyle, float f, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        InvasionStylesKt.drawInvasionStyle(AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()), invasionStyle, Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L)), f, Canvas.getDensity());
        return Unit.INSTANCE;
    }

    private static final float RingSpinner_ek8zF_U$lambda$336(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float PulseDot_DxzAY5Q$lambda$340(State<Float> state) {
        return state.getValue().floatValue();
    }
}
