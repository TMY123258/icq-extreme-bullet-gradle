package com.icq.wd.ui.screens;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.VpnService;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResult;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AdjustKt;
import androidx.compose.material.icons.filled.ChevronRightKt;
import androidx.compose.material.icons.filled.ContentCopyKt;
import androidx.compose.material.icons.filled.DeleteSweepKt;
import androidx.compose.material.icons.filled.MemoryKt;
import androidx.compose.material.icons.filled.MusicNoteKt;
import androidx.compose.material.icons.filled.PublicKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material.icons.filled.SecurityKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.material.icons.filled.SkipNextKt;
import androidx.compose.material.icons.filled.SpeedKt;
import androidx.compose.material.icons.filled.VerifiedUserKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Path;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.DrawBackdropModifierKt;
import com.kyant.backdrop.effects.BlurKt;
import com.kyant.backdrop.effects.ColorFilterKt;
import com.kyant.backdrop.effects.LensKt;
import com.kyant.backdrop.highlight.Highlight;
import com.kyant.shapes.Capsule;
import com.icq.wd.R;
import com.icq.wd.components.AppTextKt;
import com.icq.wd.components.AvatarFrameKt;
import com.icq.wd.components.AvatarFrameStyle;
import com.icq.wd.components.GlassDeckKt;
import com.icq.wd.components.LiquidButtonKt;
import com.icq.wd.components.LiquidSwitchKt;
import com.icq.wd.data.InjectionHistory;
import com.icq.wd.data.ModelsKt;
import com.icq.wd.data.SchemeItem;
import com.icq.wd.service.AuthMode;
import com.icq.wd.service.FirewallService;
import com.icq.wd.service.FloatingBallService;
import com.icq.wd.service.LicenseSnapshot;
import com.icq.wd.service.Logger;
import com.icq.wd.service.MusicManager;
import com.icq.wd.ui.QuickSettingsTile;
import com.icq.wd.ui.theme.Gold;
import com.icq.wd.utils.CustomToast;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000°\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001au\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0007¢\u0006\u0002\u0010\u0017\u001a3\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00142\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\b0\u001b¢\u0006\u0002\b\u001d¢\u0006\u0002\b\u001eH\u0003¢\u0006\u0002\u0010\u001f\u001a>\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%2\u0015\b\u0002\u0010&\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010\f¢\u0006\u0002\b\u001dH\u0003¢\u0006\u0002\u0010'\u001a)\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u000e2\b\b\u0002\u0010+\u001a\u00020,H\u0003¢\u0006\u0004\b-\u0010.\u001a/\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#H\u0003¢\u0006\u0004\b2\u00103\u001aS\u00104\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\u0006\u00105\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u00142\u0006\u00108\u001a\u00020\u00142\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010;\u001a\u00020,H\u0003¢\u0006\u0004\b<\u0010=\u001a+\u0010>\u001a\u00020\b*\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020,2\u0006\u0010)\u001a\u00020\u0001H\u0003¢\u0006\u0004\bC\u0010D\u001am\u0010E\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\u0006\u0010F\u001a\u00020G2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010H\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u00012\u0006\u0010J\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u000e2\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u001b2\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0004\bM\u0010N\u001a=\u0010O\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003¢\u0006\u0004\bQ\u0010R\u001aA\u0010S\u001a\u00020\b2\u0006\u0010F\u001a\u00020G2\u0006\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00122\u0006\u0010T\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0004\bU\u0010V\u001a;\u0010W\u001a\u00020\b2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00140Y2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00140Y2\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u0010[\u001a9\u0010\\\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00122\u0006\u0010T\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0004\b]\u0010^\u001a\u000e\u0010_\u001a\b\u0012\u0004\u0012\u00020`0YH\u0002\u001a+\u0010a\u001a\u00020\b2\u0006\u0010b\u001a\u00020`2\u0006\u0010\"\u001a\u00020#2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003¢\u0006\u0002\u0010c\u001aG\u0010d\u001a\u00020\b2\u0006\u0010F\u001a\u00020G2\u0006\u0010e\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010f\u001a\u00020\u000e2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003¢\u0006\u0004\bg\u0010h\u001a\u0083\u0001\u0010i\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00120Y2\b\u0010k\u001a\u0004\u0018\u00010\u00122\u0014\u0010l\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\b0\u001b2\f\u0010m\u001a\b\u0012\u0004\u0012\u00020n0Y2\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003¢\u0006\u0002\u0010r\u001a3\u0010s\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00122\u0006\u0010t\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0003¢\u0006\u0002\u0010u\u001a\u001d\u0010v\u001a\u00020\b2\u0006\u0010w\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#H\u0003¢\u0006\u0002\u0010x\u001a\f\u0010y\u001a\u00020\u0012*\u00020\u0014H\u0002\u001a\b\u0010z\u001a\u00020{H\u0002\u001a\b\u0010|\u001a\u00020{H\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010}\u001a\u00020~X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u007f²\u0006\u000b\u0010\u0080\u0001\u001a\u00020AX\u008a\u0084\u0002²\u0006\u000b\u0010\u0081\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\r\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\u000b\u0010\u0083\u0001\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u0011\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120YX\u008a\u008e\u0002²\u0006\f\u0010k\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\u0011\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020n0YX\u008a\u008e\u0002²\u0006\u000b\u0010\u0086\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010\u0087\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010\u0088\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u0011\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140YX\u008a\u008e\u0002²\u0006\u0011\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140YX\u008a\u008e\u0002²\u0006\u000b\u0010\u008b\u0001\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u000b\u0010\u008c\u0001\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u000b\u0010\u008d\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010\u008e\u0001\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u000b\u0010\u008f\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010\u0090\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010\u0091\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010\u0092\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010\u0093\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010\u0094\u0001\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u000b\u0010\u0095\u0001\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u000b\u0010\u0096\u0001\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u000b\u0010\u0097\u0001\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u000b\u0010\u0098\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010\u0099\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\r\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\u000e\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009c\u0001X\u008a\u008e\u0002²\u0006\f\u0010\u009d\u0001\u001a\u00030\u009e\u0001X\u008a\u0084\u0002²\u0006\u000b\u0010\u009f\u0001\u001a\u00020AX\u008a\u0084\u0002²\u0006\u000b\u0010 \u0001\u001a\u00020AX\u008a\u0084\u0002²\u0006\u000b\u0010¡\u0001\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u000b\u0010¢\u0001\u001a\u00020AX\u008a\u0084\u0002²\u0006\u000b\u0010£\u0001\u001a\u00020AX\u008a\u0084\u0002²\u0006\u000b\u0010¤\u0001\u001a\u00020AX\u008a\u0084\u0002²\u0006\u000b\u0010¥\u0001\u001a\u00020\u0014X\u008a\u008e\u0002"}, d2 = {"successColor", "Landroidx/compose/ui/graphics/Color;", "J", "dangerColor", "warningColor", "goldColor", "violetColor", "HomeScreen", "", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "onStartClicked", "Lkotlin/Function0;", "showNotSelectedDialog", "", "onDismissNotSelectedDialog", "onGoToSettings", "selectedModeName", "", "totalCount", "", "todayCount", "onActivateClick", "(Lcom/kyant/backdrop/Backdrop;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;IILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SectionAnim", "index", "content", "Lkotlin/Function1;", "Landroidx/compose/animation/AnimatedVisibilityScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "TileLabel", "title", "palette", "Lcom/icq/wd/ui/screens/DeckPalette;", "modifier", "Landroidx/compose/ui/Modifier;", "trailing", "(Ljava/lang/String;Lcom/icq/wd/ui/screens/DeckPalette;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "StatusDot", TtmlNode.ATTR_TTS_COLOR, "pulsing", "size", "Landroidx/compose/ui/unit/Dp;", "StatusDot-DxzAY5Q", "(JZFLandroidx/compose/runtime/Composer;II)V", "MetaChip", "label", "value", "MetaChip-FNF3uiM", "(Ljava/lang/String;Ljava/lang/String;JLcom/icq/wd/ui/screens/DeckPalette;Landroidx/compose/runtime/Composer;I)V", "HeroOrb", "running", "progressActive", "progressCurrent", "progressTotal", "frame", "Lcom/icq/wd/components/AvatarFrameStyle;", "orbSize", "HeroOrb-egy_3UM", "(Lcom/kyant/backdrop/Backdrop;Lcom/icq/wd/ui/screens/DeckPalette;ZZIILcom/icq/wd/components/AvatarFrameStyle;FLandroidx/compose/runtime/Composer;II)V", "PulseRing", "Landroidx/compose/foundation/layout/BoxScope;", NotificationCompat.CATEGORY_PROGRESS, "", "baseSize", "PulseRing-N3hlwXA", "(Landroidx/compose/foundation/layout/BoxScope;FFJLandroidx/compose/runtime/Composer;I)V", "QuickToggle", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "sub", "tint", "active", "checked", "onCheckedChange", "QuickToggle-Yod850M", "(Lcom/kyant/backdrop/Backdrop;Lcom/icq/wd/ui/screens/DeckPalette;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;JZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PerfChip", "onClick", "PerfChip-cf5BqRc", "(Ljava/lang/String;ZJLcom/icq/wd/ui/screens/DeckPalette;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PerfMetric", "valueColor", "PerfMetric-fWhpE4E", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;JLcom/icq/wd/ui/screens/DeckPalette;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "TelemetryGraph", "fps", "", "gpu", "(Ljava/util/List;Ljava/util/List;Lcom/icq/wd/ui/screens/DeckPalette;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "StatCell", "StatCell-T042LqI", "(Ljava/lang/String;Ljava/lang/String;JLcom/icq/wd/ui/screens/DeckPalette;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "buildQuickSchemes", "Lcom/icq/wd/ui/screens/QuickSchemeTile;", "SchemeChip", "tile", "(Lcom/icq/wd/ui/screens/QuickSchemeTile;Lcom/icq/wd/ui/screens/DeckPalette;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "IconAction", "contentDescription", FloatingBallService.EXTRA_ENABLED, "IconAction-FU0evQE", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;JLcom/icq/wd/ui/screens/DeckPalette;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ConsolePanel", "lines", "logFilterLevel", "onFilterChange", "records", "Lcom/icq/wd/data/InjectionHistory$Record;", "onClearHistory", "onCopyLogs", "onClearLogs", "(Lcom/kyant/backdrop/Backdrop;Lcom/icq/wd/ui/screens/DeckPalette;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "LogFilterChip", "selected", "(Ljava/lang/String;ZLcom/icq/wd/ui/screens/DeckPalette;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "EmptyHint", "text", "(Ljava/lang/String;Lcom/icq/wd/ui/screens/DeckPalette;Landroidx/compose/runtime/Composer;I)V", "toLocaleString", "startOfToday", "", "startOfWeek", "historyTimeFormat", "Ljava/text/SimpleDateFormat;", "app", "dialogScale", "injectCount", "lastInjectedScheme", "isServiceRunning", "logLines", "historyRecords", "statsToday", "statsWeek", "successRate", "fpsHistory", "gpuHistory", "ballHidden", "firewallRunning", "firewallBlocked", "isMusicPlaying", "ballSwitchKey", "firewallSwitchKey", "musicSwitchKey", "perfFps", "perfGpu", "islandOn", "fpsDisplayOn", "gpuDisplayOn", "injectProgressActive", "injectProgressCurrent", "injectProgressTotal", "initPhase", "initJob", "Lkotlinx/coroutines/Job;", "license", "Lcom/icq/wd/service/LicenseSnapshot;", "glowPhase", "fraction", "visible", "a", "pulse1", "pulse2", "tab"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HomeScreenKt {
    private static final long successColor = Gold.INSTANCE.m8436getSuccess0d7_KjU();
    private static final long dangerColor = Gold.INSTANCE.m8418getDanger0d7_KjU();
    private static final long warningColor = Gold.INSTANCE.m8443getWarning0d7_KjU();
    private static final long goldColor = Gold.INSTANCE.m8422getGold0d7_KjU();
    private static final long violetColor = Gold.INSTANCE.m8417getBronze0d7_KjU();
    private static final SimpleDateFormat historyTimeFormat = new SimpleDateFormat("MM/dd HH:mm", Locale.getDefault());

    static final Unit ConsolePanel$lambda$332(Backdrop backdrop, DeckPalette deckPalette, List list, String str, Function1 function1, List list2, Function0 function0, Function0 function02, Function0 function03, int i, Composer composer, int i2) {
        ConsolePanel(backdrop, deckPalette, list, str, function1, list2, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit EmptyHint$lambda$336(String str, DeckPalette deckPalette, int i, Composer composer, int i2) {
        EmptyHint(str, deckPalette, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit HeroOrb_egy_3UM$lambda$263(Backdrop backdrop, DeckPalette deckPalette, boolean z, boolean z2, int i, int i2, AvatarFrameStyle avatarFrameStyle, float f, int i3, int i4, Composer composer, int i5) {
        m8375HeroOrbegy_3UM(backdrop, deckPalette, z, z2, i, i2, avatarFrameStyle, f, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$231(Backdrop backdrop, Function0 function0, boolean z, Function0 function02, Function0 function03, String str, int i, int i2, Function0 function04, int i3, int i4, Composer composer, int i5) {
        HomeScreen(backdrop, function0, z, function02, function03, str, i, i2, function04, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    static final Unit IconAction_FU0evQE$lambda$295(ImageVector imageVector, String str, long j, DeckPalette deckPalette, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8376IconActionFU0evQE(imageVector, str, j, deckPalette, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit LogFilterChip$lambda$334(String str, boolean z, DeckPalette deckPalette, Function0 function0, int i, Composer composer, int i2) {
        LogFilterChip(str, z, deckPalette, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MetaChip_FNF3uiM$lambda$244(String str, String str2, long j, DeckPalette deckPalette, int i, Composer composer, int i2) {
        m8377MetaChipFNF3uiM(str, str2, j, deckPalette, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PerfChip_cf5BqRc$lambda$272(String str, boolean z, long j, DeckPalette deckPalette, Function0 function0, int i, Composer composer, int i2) {
        m8378PerfChipcf5BqRc(str, z, j, deckPalette, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PerfMetric_fWhpE4E$lambda$275(ImageVector imageVector, String str, String str2, long j, DeckPalette deckPalette, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m8379PerfMetricfWhpE4E(imageVector, str, str2, j, deckPalette, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PulseRing_N3hlwXA$lambda$266(BoxScope boxScope, float f, float f2, long j, int i, Composer composer, int i2) {
        m8380PulseRingN3hlwXA(boxScope, f, f2, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit QuickToggle_Yod850M$lambda$269(Backdrop backdrop, DeckPalette deckPalette, ImageVector imageVector, String str, String str2, long j, boolean z, boolean z2, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m8381QuickToggleYod850M(backdrop, deckPalette, imageVector, str, str2, j, z, z2, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SchemeChip$lambda$293(QuickSchemeTile quickSchemeTile, DeckPalette deckPalette, Function0 function0, int i, Composer composer, int i2) {
        SchemeChip(quickSchemeTile, deckPalette, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SectionAnim$lambda$238(int i, Function3 function3, int i2, Composer composer, int i3) {
        SectionAnim(i, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit StatCell_T042LqI$lambda$287(String str, String str2, long j, DeckPalette deckPalette, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m8382StatCellT042LqI(str, str2, j, deckPalette, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit StatusDot_DxzAY5Q$lambda$242(long j, boolean z, float f, int i, int i2, Composer composer, int i3) {
        m8383StatusDotDxzAY5Q(j, z, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final float TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt(float f, float f2, int i, int i2) {
        return f - (((i2 - 1) - i) * f2);
    }

    private static final float TelemetryGraph$lambda$284$lambda$283$lambda$282$yAt(float f, float f2, float f3) {
        return (f - ((f3 / f2) * (f - 8.0f))) - 4.0f;
    }

    static final Unit TelemetryGraph$lambda$285(List list, List list2, DeckPalette deckPalette, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TelemetryGraph(list, list2, deckPalette, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TileLabel$lambda$240(String str, DeckPalette deckPalette, Modifier modifier, Function2 function2, int i, int i2, Composer composer, int i3) {
        TileLabel(str, deckPalette, modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:231:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x09af  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0a7a  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0a86  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0cb7  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0cc3  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0d43  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0d98  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0ddf  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0dfe  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0e3a  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0e5a  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0eaf  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0efd  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0f28  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0fcf  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0fe8  */
    /* JADX WARN: Removed duplicated region for block: B:288:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0e5c  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0e18  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0de2  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0da1  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0cc7  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0a8a  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0fda  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void HomeScreen(final com.kyant.backdrop.Backdrop r104, final kotlin.jvm.functions.Function0<kotlin.Unit> r105, final boolean r106, final kotlin.jvm.functions.Function0<kotlin.Unit> r107, final kotlin.jvm.functions.Function0<kotlin.Unit> r108, final java.lang.String r109, int r110, int r111, kotlin.jvm.functions.Function0<kotlin.Unit> r112, androidx.compose.runtime.Composer r113, final int r114, final int r115) {
        /*
            Method dump skipped, instructions count: 4097
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit HomeScreen$lambda$4$lambda$3(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final int HomeScreen$lambda$7(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$8(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final String HomeScreen$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean HomeScreen$lambda$13(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final List<String> HomeScreen$lambda$16(MutableState<List<String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String HomeScreen$lambda$19(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<InjectionHistory.Record> HomeScreen$lambda$22(MutableState<List<InjectionHistory.Record>> mutableState) {
        return mutableState.getValue();
    }

    private static final int HomeScreen$lambda$25(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final int HomeScreen$lambda$28(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final int HomeScreen$lambda$31(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> HomeScreen$lambda$34(MutableState<List<Integer>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> HomeScreen$lambda$37(MutableState<List<Integer>> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean HomeScreen$lambda$40(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$41(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean HomeScreen$lambda$43(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$44(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int HomeScreen$lambda$46(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final boolean HomeScreen$lambda$49(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$50(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int HomeScreen$lambda$52(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final int HomeScreen$lambda$55(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final int HomeScreen$lambda$58(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int HomeScreen$lambda$61(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int HomeScreen$lambda$64(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final boolean HomeScreen$lambda$67(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$68(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean HomeScreen$lambda$70(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$71(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean HomeScreen$lambda$73(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$74(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean HomeScreen$lambda$77(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$78(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int HomeScreen$lambda$80(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final int HomeScreen$lambda$83(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    static final Unit HomeScreen$lambda$86$lambda$85(Context context, MutableIntState mutableIntState, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() == -1) {
            FirewallService.INSTANCE.start(context);
            CustomToast.INSTANCE.show(context, "防封防火墙启动中");
            Logger.INSTANCE.i("主页 - VPN授权成功，防火墙启动");
        } else {
            mutableIntState.setIntValue(HomeScreen$lambda$55(mutableIntState) + 1);
            CustomToast.INSTANCE.show(context, "已取消防火墙授权");
            Logger.INSTANCE.w("主页 - VPN授权被拒绝");
        }
        return Unit.INSTANCE;
    }

    private static final void HomeScreen$toggleFirewall(Context context, ManagedActivityResultLauncher<Intent, ActivityResult> managedActivityResultLauncher, MutableState<Boolean> mutableState) {
        if (HomeScreen$lambda$43(mutableState)) {
            FirewallService.INSTANCE.stop(context);
            CustomToast.INSTANCE.show(context, "防封防火墙已停止");
            Logger.INSTANCE.i("主页 - 防火墙手动停止");
            return;
        }
        Intent prepare = VpnService.prepare(context);
        if (prepare != null) {
            managedActivityResultLauncher.launch(prepare);
            Logger.INSTANCE.i("主页 - 请求VPN授权");
        } else {
            FirewallService.INSTANCE.start(context);
            CustomToast.INSTANCE.show(context, "防封防火墙启动中");
            Logger.INSTANCE.i("主页 - 防火墙启动（已有授权）");
        }
    }

    private static final void HomeScreen$toggleBall(Context context, Function0<Unit> function0, SharedPreferences sharedPreferences, MutableState<Boolean> mutableState, MutableIntState mutableIntState, MutableState<Boolean> mutableState2) {
        if (HomeScreen$lambda$13(mutableState)) {
            boolean HomeScreen$lambda$40 = HomeScreen$lambda$40(mutableState2);
            boolean z = !HomeScreen$lambda$40;
            context.sendBroadcast(new Intent(!HomeScreen$lambda$40 ? FloatingBallService.ACTION_HIDE_ALL : FloatingBallService.ACTION_SHOW_ALL));
            HomeScreen$lambda$41(mutableState2, z);
            sharedPreferences.edit().putBoolean("ball_visible", HomeScreen$lambda$40).apply();
            QuickSettingsTile.INSTANCE.requestTileUpdate(context);
            CustomToast.INSTANCE.show(context, !HomeScreen$lambda$40 ? "悬浮球已隐藏" : "悬浮球已显示");
            Logger.INSTANCE.i(!HomeScreen$lambda$40 ? "主页 - 隐藏悬浮球" : "主页 - 显示悬浮球");
            return;
        }
        mutableIntState.setIntValue(HomeScreen$lambda$52(mutableIntState) + 1);
        Logger.INSTANCE.i("主页 - 悬浮球开关触发服务启动");
        CustomToast.INSTANCE.show(context, "悬浮服务未启动，正在启动…");
        function0.invoke();
    }

    private static final void HomeScreen$sendQuickInject(Context context, String str) {
        try {
            Intent intent = new Intent("com.icq.wd.action.QUICK_INJECT");
            intent.setPackage(context.getPackageName());
            intent.putExtra(QuickSettingsTile.SCHEME_EXTRA, str);
            context.sendBroadcast(intent);
            Logger logger = Logger.INSTANCE;
            String str2 = str;
            if (str2.length() == 0) {
                str2 = "<上次成功方案>";
            }
            logger.i("主页 - 发送快捷注入广播 scheme=" + ((Object) str2));
            if (FloatingBallService.INSTANCE.isRunning()) {
                CustomToast.INSTANCE.show(context, str.length() == 0 ? "已发送：重复上次注入" : "已发送「" + str + "」注入指令");
            } else {
                CustomToast.INSTANCE.show(context, "悬浮服务未运行");
            }
        } catch (Exception e) {
            Logger.INSTANCE.w("主页 - 快捷注入广播发送失败: " + e.getMessage());
            CustomToast.INSTANCE.show(context, "发送失败，悬浮服务未运行");
        }
    }

    private static final String HomeScreen$lambda$90(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final Job HomeScreen$lambda$93(MutableState<Job> mutableState) {
        return mutableState.getValue();
    }

    private static final void HomeScreen$initPaks(CoroutineScope coroutineScope, MutableState<String> mutableState, MutableState<Job> mutableState2, Context context) {
        Job launch$default;
        if (Intrinsics.areEqual(HomeScreen$lambda$90(mutableState), "running")) {
            return;
        }
        Job HomeScreen$lambda$93 = HomeScreen$lambda$93(mutableState2);
        if (HomeScreen$lambda$93 != null) {
            Job.DefaultImpls.cancel$default(HomeScreen$lambda$93, (CancellationException) null, 1, (Object) null);
        }
        mutableState.setValue("running");
        launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new HomeScreenKt$HomeScreen$initPaks$1(context, mutableState, null), 3, null);
        mutableState2.setValue(launch$default);
    }

    private static final boolean HomeScreen$sendPerfToggle(Context context, MutableState<Boolean> mutableState, String str, boolean z, String str2) {
        if (!HomeScreen$lambda$13(mutableState)) {
            CustomToast.INSTANCE.show(context, "请先启动悬浮服务");
            return false;
        }
        context.sendBroadcast(new Intent(str).putExtra(FloatingBallService.EXTRA_ENABLED, z));
        Logger.INSTANCE.i("主页 - " + str2 + " " + (z ? "开启" : "关闭"));
        return true;
    }

    static final LifecyclePauseOrDisposeEffectResult HomeScreen$lambda$98$lambda$97(CoroutineScope coroutineScope, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableIntState mutableIntState, MutableState mutableState6, MutableIntState mutableIntState2, MutableIntState mutableIntState3, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9, MutableIntState mutableIntState4, MutableIntState mutableIntState5, MutableState mutableState10, MutableState mutableState11, MutableState mutableState12, MutableState mutableState13, MutableState mutableState14, MutableState mutableState15, MutableIntState mutableIntState6, MutableIntState mutableIntState7, MutableIntState mutableIntState8, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        final Job launch$default;
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new HomeScreenKt$HomeScreen$4$1$pollJob$1(sharedPreferences, sharedPreferences2, context, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableIntState, mutableState6, mutableIntState2, mutableIntState3, mutableState7, mutableState8, mutableState9, mutableIntState4, mutableIntState5, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15, mutableIntState6, mutableIntState7, mutableIntState8, null), 3, null);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.icq.wd.ui.screens.HomeScreenKt$HomeScreen$lambda$98$lambda$97$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumePauseEffectScope.this;
                Job.DefaultImpls.cancel$default(launch$default, (CancellationException) null, 1, (Object) null);
            }
        };
    }

    static final Unit HomeScreen$lambda$106$lambda$105(long j, float f, State state, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float sin = (float) Math.sin(HomeScreen$lambda$104(state) * 3.141592653589793d);
        float cos = ((float) Math.cos(HomeScreen$lambda$104(state) * 3.141592653589793d)) * 0.05f;
        DrawScope.m5306drawRectAsUm42w$default(drawBehind, Brush.Companion.m4690radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(j, f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * ((sin * 0.05f) + 0.86f)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() & 4294967295L)) * (cos + 0.05f)) & 4294967295L)), Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * 0.9f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        DrawScope.m5306drawRectAsUm42w$default(drawBehind, Brush.Companion.m4690radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(violetColor, f * 0.9f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * (0.07f - (sin * 0.04f))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() & 4294967295L)) * (0.92f - cos)) & 4294967295L)), 1.0f * Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)), 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$131(final DeckPalette deckPalette, final Backdrop backdrop, final boolean z, final long j, final CoroutineScope coroutineScope, final Context context, final long j2, final int i, final MutableState mutableState, final AvatarFrameStyle avatarFrameStyle, final String str, final MutableState mutableState2, final MutableState mutableState3, final MutableIntState mutableIntState, final MutableState mutableState4, final MutableIntState mutableIntState2, final MutableIntState mutableIntState3, final Function0 function0, final MutableState mutableState5, final MutableState mutableState6, AnimatedVisibilityScope SectionAnim, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(SectionAnim, "$this$SectionAnim");
        ComposerKt.sourceInformation(composer, "C548@22373L32,553@22608L15895,545@22250L16253:HomeScreen.kt#5tn54d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1213613919, i2, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:545)");
        }
        long panel = deckPalette.getPanel();
        long shadow = deckPalette.getShadow();
        Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
        ComposerKt.sourceInformationMarkerStart(composer, -1948123809, "CC(remember):HomeScreen.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda72
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Shape m8337leafGlassShapeYgX7TsA;
                    m8337leafGlassShapeYgX7TsA = GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(36.0f), Dp.m7522constructorimpl(13.0f));
                    return m8337leafGlassShapeYgX7TsA;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(-1992666419, true, new Function3() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda73
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$131$lambda$130(z, j, deckPalette, coroutineScope, context, j2, i, mutableState, backdrop, avatarFrameStyle, str, mutableState2, mutableState3, mutableIntState, mutableState4, mutableIntState2, mutableIntState3, function0, mutableState5, mutableState6, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, composer, 54), composer, 1575984, 32);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0d1e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0dad  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0db9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0e11  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0f40  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0f84  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x102e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x1189  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0f89  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0f72  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0dbd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit HomeScreen$lambda$230$lambda$188$lambda$131$lambda$130(final boolean r82, final long r83, com.icq.wd.ui.screens.DeckPalette r85, final kotlinx.coroutines.CoroutineScope r86, final android.content.Context r87, long r88, int r90, androidx.compose.runtime.MutableState r91, com.kyant.backdrop.Backdrop r92, com.icq.wd.components.AvatarFrameStyle r93, java.lang.String r94, androidx.compose.runtime.MutableState r95, androidx.compose.runtime.MutableState r96, androidx.compose.runtime.MutableIntState r97, androidx.compose.runtime.MutableState r98, final androidx.compose.runtime.MutableIntState r99, final androidx.compose.runtime.MutableIntState r100, kotlin.jvm.functions.Function0 r101, androidx.compose.runtime.MutableState r102, final androidx.compose.runtime.MutableState r103, androidx.compose.foundation.layout.BoxScope r104, androidx.compose.runtime.Composer r105, int r106) {
        /*
            Method dump skipped, instructions count: 4499
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$131$lambda$130$lambda$110$lambda$109(long j, boolean z, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        Brush.Companion companion = Brush.INSTANCE;
        Color[] colorArr = new Color[2];
        colorArr[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(j, z ? 0.1f : 0.16f, 0.0f, 0.0f, 0.0f, 14, null));
        colorArr[1] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
        DrawScope.m5306drawRectAsUm42w$default(drawBehind, Brush.Companion.m4694verticalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) colorArr), 0.0f, drawBehind.mo405toPx0680j_4(Dp.m7522constructorimpl(150.0f)), 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$131$lambda$130$lambda$129$lambda$120$lambda$117$lambda$116(Context context) {
        HomeScreen$sendQuickInject(context, "");
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$131$lambda$130$lambda$129$lambda$122$lambda$121(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, Context context) {
        HomeScreen$initPaks(coroutineScope, mutableState, mutableState2, context);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$131$lambda$130$lambda$129$lambda$128(MutableIntState mutableIntState, MutableIntState mutableIntState2, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C802@36133L246,807@36408L2029:HomeScreen.kt#5tn54d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(593781019, i, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:799)");
        }
        State<Float> animateFloatAsState = AnimateAsStateKt.animateFloatAsState(RangesKt.coerceIn(HomeScreen$lambda$83(mutableIntState) > 0 ? HomeScreen$lambda$80(mutableIntState2) / HomeScreen$lambda$83(mutableIntState) : 0.0f, 0.0f, 1.0f), AnimationSpecKt.tween$default(300, 0, null, 6, null), 0.0f, "injectFraction", null, composer, 3120, 20);
        Modifier m822paddingqDBjuR0$default = PaddingKt.m822paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(14.0f), 0.0f, 0.0f, 13, null);
        ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m822paddingqDBjuR0$default);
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
        ComposerKt.sourceInformationMarkerStart(composer, 1499620685, "C812@36642L854,826@37529L40,827@37602L805:HomeScreen.kt#5tn54d");
        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
        ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
        ComposerKt.sourceInformationMarkerStart(composer, 259278178, "C816@36874L206,820@37117L38,821@37192L270:HomeScreen.kt#5tn54d");
        long j = warningColor;
        AppTextKt.m8326BasicTextRWo7tUw("正在注入…", null, new TextStyle(j, TextUnitKt.getSp(12), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
        SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
        AppTextKt.m8326BasicTextRWo7tUw(HomeScreen$lambda$80(mutableIntState2) + " / " + HomeScreen$lambda$83(mutableIntState), null, new TextStyle(Color.m4738copywmQWz5c$default(j, 0.85f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer, 6);
        Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(6.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.m4738copywmQWz5c$default(j, 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
        ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m264backgroundbw27NRU$default);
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
        ComposerKt.sourceInformationMarkerStart(composer, 2098990168, "C834@38001L372:HomeScreen.kt#5tn54d");
        BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, HomeScreen$lambda$230$lambda$188$lambda$131$lambda$130$lambda$129$lambda$128$lambda$124(animateFloatAsState)), Dp.m7522constructorimpl(6.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), j, null, 2, null), composer, 0);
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

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$150(final DeckPalette deckPalette, final Backdrop backdrop, final Context context, final long j, final Function0 function0, final SharedPreferences sharedPreferences, final ManagedActivityResultLauncher managedActivityResultLauncher, final MutableIntState mutableIntState, final MutableState mutableState, final MutableState mutableState2, final MutableIntState mutableIntState2, final MutableState mutableState3, final MutableIntState mutableIntState3, final MutableIntState mutableIntState4, final MutableState mutableState4, final long j2, AnimatedVisibilityScope SectionAnim, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionAnim, "$this$SectionAnim");
        ComposerKt.sourceInformation(composer, "C855@38774L32,860@39009L6612,852@38651L6970:HomeScreen.kt#5tn54d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1320499862, i, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:852)");
        }
        long panel = deckPalette.getPanel();
        long shadow = deckPalette.getShadow();
        Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
        ComposerKt.sourceInformationMarkerStart(composer, 1985019606, "CC(remember):HomeScreen.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Shape m8337leafGlassShapeYgX7TsA;
                    m8337leafGlassShapeYgX7TsA = GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(28.0f), Dp.m7522constructorimpl(11.0f));
                    return m8337leafGlassShapeYgX7TsA;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(-423353724, true, new Function3() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$150$lambda$149(DeckPalette.this, context, backdrop, j, function0, sharedPreferences, managedActivityResultLauncher, mutableIntState, mutableState, mutableState2, mutableIntState2, mutableState3, mutableIntState3, mutableIntState4, mutableState4, j2, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, composer, 54), composer, 1575984, 32);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$150$lambda$149(DeckPalette deckPalette, final Context context, Backdrop backdrop, long j, final Function0 function0, final SharedPreferences sharedPreferences, final ManagedActivityResultLauncher managedActivityResultLauncher, final MutableIntState mutableIntState, final MutableState mutableState, final MutableState mutableState2, MutableIntState mutableIntState2, final MutableState mutableState3, MutableIntState mutableIntState3, final MutableIntState mutableIntState4, MutableState mutableState4, long j2, BoxScope GlassPanel, Composer composer, int i) {
        String str;
        String str2;
        ImageVector imageVector;
        boolean z;
        Object obj;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        final MutableState mutableState5;
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C861@39031L6572:HomeScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-423353724, i, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:861)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1928793555, "C862@39089L3846,932@42960L236,942@43397L156,939@43253L2328:HomeScreen.kt#5tn54d");
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(8.0f), Dp.m7522constructorimpl(13.0f));
            Alignment.Vertical top = Alignment.INSTANCE.getTop();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), top, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, 865886755, "C883@40272L311,905@41483L311:HomeScreen.kt#5tn54d");
            composer.startMovableGroup(1413402486, Integer.valueOf(HomeScreen$lambda$52(mutableIntState)));
            ComposerKt.sourceInformation(composer, "879@40095L16,869@39440L773");
            ImageVector adjust = AdjustKt.getAdjust(Icons.Filled.INSTANCE);
            if (HomeScreen$lambda$13(mutableState)) {
                str = HomeScreen$lambda$40(mutableState2) ? "已隐藏" : "显示中";
            } else {
                str = "服务未启动";
            }
            String str8 = str;
            if (!HomeScreen$lambda$13(mutableState) || HomeScreen$lambda$40(mutableState2)) {
                str2 = "C101@5233L9:Row.kt#2w3rfo";
                imageVector = adjust;
                z = false;
            } else {
                str2 = "C101@5233L9:Row.kt#2w3rfo";
                imageVector = adjust;
                z = true;
            }
            boolean z2 = HomeScreen$lambda$13(mutableState) && !HomeScreen$lambda$40(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, 1413424302, "CC(remember):HomeScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context) | composer.changed(function0) | composer.changedInstance(sharedPreferences);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                str3 = "CC(remember):HomeScreen.kt#9igjgp";
                str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str6 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                obj = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda90
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$150$lambda$149$lambda$148$lambda$141$lambda$135$lambda$134(context, function0, sharedPreferences, mutableState, mutableIntState, mutableState2, ((Boolean) obj2).booleanValue());
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str6 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                obj = rememberedValue;
                str3 = "CC(remember):HomeScreen.kt#9igjgp";
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            String str9 = str3;
            String str10 = str6;
            String str11 = str2;
            m8381QuickToggleYod850M(backdrop, deckPalette, imageVector, "悬浮球", str8, j, z, z2, (Function1) obj, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 199680, 0);
            composer.endMovableGroup();
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(SizeKt.m850height3ABfNKs(SizeKt.m869width3ABfNKs(PaddingKt.m822paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7522constructorimpl(4.0f), 0.0f, 0.0f, 13, null), Dp.m7522constructorimpl(0.7f)), Dp.m7522constructorimpl(96.0f)), deckPalette.getHairline(), null, 2, null), composer, 0);
            composer.startMovableGroup(1413441672, Integer.valueOf(HomeScreen$lambda$55(mutableIntState2)));
            ComposerKt.sourceInformation(composer, "901@41302L20,891@40669L755");
            ImageVector security = SecurityKt.getSecurity(Icons.Filled.INSTANCE);
            String str12 = HomeScreen$lambda$43(mutableState3) ? "已拦截 " + toLocaleString(HomeScreen$lambda$46(mutableIntState3)) : "未开启";
            long j3 = successColor;
            boolean HomeScreen$lambda$43 = HomeScreen$lambda$43(mutableState3);
            boolean HomeScreen$lambda$432 = HomeScreen$lambda$43(mutableState3);
            ComposerKt.sourceInformationMarkerStart(composer, 1413462930, str9);
            boolean changedInstance2 = composer.changedInstance(context) | composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda91
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$150$lambda$149$lambda$148$lambda$141$lambda$137$lambda$136(context, managedActivityResultLauncher, mutableState3, ((Boolean) obj2).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8381QuickToggleYod850M(backdrop, deckPalette, security, "防封防火墙", str12, j3, HomeScreen$lambda$43, HomeScreen$lambda$432, (Function1) rememberedValue2, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 199680, 0);
            composer.endMovableGroup();
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(SizeKt.m850height3ABfNKs(SizeKt.m869width3ABfNKs(PaddingKt.m822paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7522constructorimpl(4.0f), 0.0f, 0.0f, 13, null), Dp.m7522constructorimpl(0.7f)), Dp.m7522constructorimpl(96.0f)), deckPalette.getHairline(), null, 2, null), composer, 0);
            composer.startMovableGroup(1413480668, Integer.valueOf(HomeScreen$lambda$58(mutableIntState4)));
            ComposerKt.sourceInformation(composer, "923@42512L265,913@41877L1002");
            ImageVector musicNote = MusicNoteKt.getMusicNote(Icons.Filled.INSTANCE);
            if (HomeScreen$lambda$49(mutableState4)) {
                String currentTrackName = MusicManager.INSTANCE.currentTrackName();
                if (StringsKt.isBlank(currentTrackName)) {
                    currentTrackName = "播放中";
                }
                str7 = currentTrackName;
            } else {
                str7 = "已暂停";
            }
            String str13 = str7;
            long j4 = goldColor;
            boolean HomeScreen$lambda$49 = HomeScreen$lambda$49(mutableState4);
            boolean HomeScreen$lambda$492 = HomeScreen$lambda$49(mutableState4);
            ComposerKt.sourceInformationMarkerStart(composer, 1413501895, str9);
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                mutableState5 = mutableState4;
                rememberedValue3 = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda92
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$150$lambda$149$lambda$148$lambda$141$lambda$140$lambda$139(MutableState.this, mutableIntState4, ((Boolean) obj2).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            } else {
                mutableState5 = mutableState4;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8381QuickToggleYod850M(backdrop, deckPalette, musicNote, "背景音乐", str13, j4, HomeScreen$lambda$49, HomeScreen$lambda$492, (Function1) rememberedValue3, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 100862976, 0);
            composer.endMovableGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(0.7f)), deckPalette.getHairline(), null, 2, null), composer, 0);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1046291030, str9);
            boolean changedInstance3 = composer.changedInstance(context);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda93
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$150$lambda$149$lambda$148$lambda$143$lambda$142(context, mutableState5);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m299clickableoSLSa3U$default(fillMaxWidth$default2, false, null, null, null, (Function0) rememberedValue4, 15, null), Dp.m7522constructorimpl(14.0f), Dp.m7522constructorimpl(9.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, str10);
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            String str14 = str5;
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str14);
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN42);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            String str15 = str4;
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, str15);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, str11);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 275930799, "C949@43764L686,963@44479L40,964@44548L688,976@45265L290:HomeScreen.kt#5tn54d");
            Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(30.0f)), RoundedCornerShapeKt.getCircleShape()), Color.m4738copywmQWz5c$default(j4, 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str14);
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, m264backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, str15);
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
            Updater.m4017setimpl(m4009constructorimpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -726248115, "C956@44137L283:HomeScreen.kt#5tn54d");
            IconKt.m2162Iconww6aTOc(SkipNextKt.getSkipNext(Icons.Filled.INSTANCE), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(15.0f)), j4, composer, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f)), composer, 6);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str14);
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, weight$default);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, str15);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1630571716, "C965@44610L214,969@44857L349:HomeScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("快捷切歌", null, new TextStyle(Color.m4738copywmQWz5c$default(j2, 0.9f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
            String currentTrackName2 = MusicManager.INSTANCE.currentTrackName();
            if (StringsKt.isBlank(currentTrackName2)) {
                currentTrackName2 = "播放下一首";
            }
            AppTextKt.m8326BasicTextRWo7tUw(currentTrackName2, null, new TextStyle(Color.m4738copywmQWz5c$default(j2, 0.42f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 1597824, 938);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconKt.m2162Iconww6aTOc(ChevronRightKt.getChevronRight(Icons.Filled.INSTANCE), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(15.0f)), Color.m4738copywmQWz5c$default(j2, 0.35f, 0.0f, 0.0f, 0.0f, 14, null), composer, 3504, 0);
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

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$150$lambda$149$lambda$148$lambda$141$lambda$135$lambda$134(Context context, Function0 function0, SharedPreferences sharedPreferences, MutableState mutableState, MutableIntState mutableIntState, MutableState mutableState2, boolean z) {
        HomeScreen$toggleBall(context, function0, sharedPreferences, mutableState, mutableIntState, mutableState2);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$150$lambda$149$lambda$148$lambda$141$lambda$137$lambda$136(Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, boolean z) {
        HomeScreen$toggleFirewall(context, managedActivityResultLauncher, mutableState);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$150$lambda$149$lambda$148$lambda$141$lambda$140$lambda$139(MutableState mutableState, MutableIntState mutableIntState, boolean z) {
        boolean z2 = MusicManager.INSTANCE.toggle();
        if (z2 == HomeScreen$lambda$49(mutableState)) {
            mutableIntState.setIntValue(HomeScreen$lambda$58(mutableIntState) + 1);
        }
        HomeScreen$lambda$50(mutableState, z2);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$150$lambda$149$lambda$148$lambda$143$lambda$142(Context context, MutableState mutableState) {
        MusicManager.INSTANCE.next(context);
        HomeScreen$lambda$50(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$171(final DeckPalette deckPalette, Backdrop backdrop, final MutableState mutableState, final MutableIntState mutableIntState, final MutableIntState mutableIntState2, final MutableState mutableState2, final MutableState mutableState3, final long j, final Context context, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final int i, final int i2, final MutableIntState mutableIntState3, final MutableIntState mutableIntState4, final long j2, final MutableIntState mutableIntState5, final MutableState mutableState7, AnimatedVisibilityScope SectionAnim, Composer composer, int i3) {
        Intrinsics.checkNotNullParameter(SectionAnim, "$this$SectionAnim");
        ComposerKt.sourceInformation(composer, "C991@45781L9446:HomeScreen.kt#5tn54d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1026737001, i3, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:991)");
        }
        Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
        Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
        ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m820paddingVpY3zN4$default);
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
        ComposerKt.sourceInformationMarkerStart(composer, 1732461343, "C1001@46207L32,1006@46448L5011,998@46072L5387,1102@51656L32,1107@51894L3315,1099@51521L3688:HomeScreen.kt#5tn54d");
        long panel = deckPalette.getPanel();
        long shadow = deckPalette.getShadow();
        Modifier m850height3ABfNKs = SizeKt.m850height3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.35f, false, 2, null), Dp.m7522constructorimpl(172.0f));
        ComposerKt.sourceInformationMarkerStart(composer, -1745234253, "CC(remember):HomeScreen.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Shape m8337leafGlassShapeYgX7TsA;
                    m8337leafGlassShapeYgX7TsA = GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(26.0f), Dp.m7522constructorimpl(10.0f));
                    return m8337leafGlassShapeYgX7TsA;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m850height3ABfNKs, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(-423045599, true, new Function3() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda54
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$171$lambda$170$lambda$162(DeckPalette.this, mutableState, mutableIntState, mutableIntState2, mutableState2, mutableState3, j, context, mutableState4, mutableState5, mutableState6, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, composer, 54), composer, 1575936, 32);
        long panel2 = deckPalette.getPanel();
        long shadow2 = deckPalette.getShadow();
        Modifier m850height3ABfNKs2 = SizeKt.m850height3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7522constructorimpl(172.0f));
        ComposerKt.sourceInformationMarkerStart(composer, -1745059885, "CC(remember):HomeScreen.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Shape m8337leafGlassShapeYgX7TsA;
                    m8337leafGlassShapeYgX7TsA = GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(26.0f), Dp.m7522constructorimpl(10.0f));
                    return m8337leafGlassShapeYgX7TsA;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m850height3ABfNKs2, panel2, (Function0) rememberedValue2, shadow2, null, ComposableLambdaKt.rememberComposableLambda(-1721222774, true, new Function3() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda57
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$171$lambda$170$lambda$169(DeckPalette.this, i, i2, j, mutableIntState3, mutableIntState4, j2, mutableIntState5, mutableState7, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, composer, 54), composer, 1575936, 32);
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

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$171$lambda$170$lambda$162(DeckPalette deckPalette, final MutableState mutableState, MutableIntState mutableIntState, MutableIntState mutableIntState2, MutableState mutableState2, MutableState mutableState3, long j, final Context context, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1007@46474L4963:HomeScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-423045599, i, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:1007)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(11.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -732429743, "C1012@46712L80,1013@46821L40,1014@46890L1486,1041@48405L40,1042@48474L351,1050@48854L40,1051@48923L2488:HomeScreen.kt#5tn54d");
            TileLabel("性能遥测", deckPalette, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, composer, 390, 8);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer, 6);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1596548624, "C1018@47106L451,1026@47590L272,1032@47895L451:HomeScreen.kt#5tn54d");
            ImageVector speed = SpeedKt.getSpeed(Icons.Filled.INSTANCE);
            String str = "—";
            String valueOf = (!HomeScreen$lambda$13(mutableState) || HomeScreen$lambda$61(mutableIntState) <= 0) ? "—" : String.valueOf(HomeScreen$lambda$61(mutableIntState));
            long j2 = successColor;
            m8379PerfMetricfWhpE4E(speed, "帧率 FPS", valueOf, j2, deckPalette, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 3120, 0);
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(SizeKt.m850height3ABfNKs(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(1.0f)), Dp.m7522constructorimpl(30.0f)), deckPalette.getHairline(), null, 2, null), composer, 0);
            ImageVector memory = MemoryKt.getMemory(Icons.Filled.INSTANCE);
            if (HomeScreen$lambda$13(mutableState) && HomeScreen$lambda$64(mutableIntState2) >= 0) {
                str = HomeScreen$lambda$64(mutableIntState2) + "%";
            }
            long j3 = violetColor;
            m8379PerfMetricfWhpE4E(memory, "GPU 占用", str, j3, deckPalette, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 3120, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer, 6);
            TelemetryGraph(HomeScreen$lambda$34(mutableState2), HomeScreen$lambda$37(mutableState3), deckPalette, SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(44.0f)), composer, 3072, 0);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer, 6);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(5.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1356356881, "C1057@49273L252,1052@49013L512,1067@49823L630,1062@49558L895,1083@50750L631,1078@50486L895:HomeScreen.kt#5tn54d");
            boolean HomeScreen$lambda$67 = HomeScreen$lambda$67(mutableState4);
            ComposerKt.sourceInformationMarkerStart(composer, -1757355666, "CC(remember):HomeScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$171$lambda$170$lambda$162$lambda$161$lambda$160$lambda$155$lambda$154(MutableState.this, context, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8378PerfChipcf5BqRc("灵动岛", HomeScreen$lambda$67, j, deckPalette, (Function0) rememberedValue, composer, 390);
            boolean HomeScreen$lambda$70 = HomeScreen$lambda$70(mutableState5);
            ComposerKt.sourceInformationMarkerStart(composer, -1757337688, "CC(remember):HomeScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(context);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$171$lambda$170$lambda$162$lambda$161$lambda$160$lambda$157$lambda$156(MutableState.this, context, mutableState, mutableState4);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8378PerfChipcf5BqRc("FPS", HomeScreen$lambda$70, j2, deckPalette, (Function0) rememberedValue2, composer, 390);
            boolean HomeScreen$lambda$73 = HomeScreen$lambda$73(mutableState6);
            ComposerKt.sourceInformationMarkerStart(composer, -1757308023, "CC(remember):HomeScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(context);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$171$lambda$170$lambda$162$lambda$161$lambda$160$lambda$159$lambda$158(MutableState.this, context, mutableState, mutableState4);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8378PerfChipcf5BqRc("GPU", HomeScreen$lambda$73, j3, deckPalette, (Function0) rememberedValue3, composer, 390);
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

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$171$lambda$170$lambda$162$lambda$161$lambda$160$lambda$155$lambda$154(MutableState mutableState, Context context, MutableState mutableState2) {
        if (HomeScreen$sendPerfToggle(context, mutableState2, FloatingBallService.ACTION_ISLAND_TOGGLE, !HomeScreen$lambda$67(mutableState), "灵动岛")) {
            HomeScreen$lambda$68(mutableState, !HomeScreen$lambda$67(mutableState));
        }
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$171$lambda$170$lambda$162$lambda$161$lambda$160$lambda$157$lambda$156(MutableState mutableState, Context context, MutableState mutableState2, MutableState mutableState3) {
        boolean HomeScreen$lambda$70 = HomeScreen$lambda$70(mutableState);
        boolean z = !HomeScreen$lambda$70;
        if (HomeScreen$sendPerfToggle(context, mutableState2, FloatingBallService.ACTION_FPS_TOGGLE, z, "帧率显示")) {
            HomeScreen$lambda$71(mutableState, z);
            if (!HomeScreen$lambda$70 && !HomeScreen$lambda$67(mutableState3) && HomeScreen$sendPerfToggle(context, mutableState2, FloatingBallService.ACTION_ISLAND_TOGGLE, true, "灵动岛")) {
                HomeScreen$lambda$68(mutableState3, true);
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$171$lambda$170$lambda$162$lambda$161$lambda$160$lambda$159$lambda$158(MutableState mutableState, Context context, MutableState mutableState2, MutableState mutableState3) {
        boolean HomeScreen$lambda$73 = HomeScreen$lambda$73(mutableState);
        boolean z = !HomeScreen$lambda$73;
        if (HomeScreen$sendPerfToggle(context, mutableState2, FloatingBallService.ACTION_GPU_TOGGLE, z, "GPU监控")) {
            HomeScreen$lambda$74(mutableState, z);
            if (!HomeScreen$lambda$73 && !HomeScreen$lambda$67(mutableState3) && HomeScreen$sendPerfToggle(context, mutableState2, FloatingBallService.ACTION_ISLAND_TOGGLE, true, "灵动岛")) {
                HomeScreen$lambda$68(mutableState3, true);
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$171$lambda$170$lambda$169(DeckPalette deckPalette, int i, int i2, long j, MutableIntState mutableIntState, MutableIntState mutableIntState2, long j2, MutableIntState mutableIntState3, MutableState mutableState, BoxScope GlassPanel, Composer composer, int i3) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1108@51920L3267:HomeScreen.kt#5tn54d");
        if (!composer.shouldExecute((i3 & 17) != 16, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1721222774, i3, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:1108)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(11.0f), Dp.m7522constructorimpl(11.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -1065803160, "C1113@52158L80,1114@52267L40,1115@52336L427,1122@52792L40,1123@52861L464:HomeScreen.kt#5tn54d");
            TileLabel("数据统计", deckPalette, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, composer, 390, 8);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer, 6);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -496403506, "C1119@52556L72,1120@52661L72:HomeScreen.kt#5tn54d");
            m8382StatCellT042LqI("今日", String.valueOf(HomeScreen$lambda$25(mutableIntState)), j, deckPalette, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 390, 0);
            String valueOf = String.valueOf(HomeScreen$lambda$28(mutableIntState2));
            long j3 = successColor;
            m8382StatCellT042LqI("本周", valueOf, j3, deckPalette, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 390, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer, 6);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_42 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m688spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default2);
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
            ComposerKt.sourceInformationMarkerStart(composer, 573962354, "C1127@53081L76,1128@53190L105:HomeScreen.kt#5tn54d");
            m8382StatCellT042LqI("成功率", HomeScreen$lambda$31(mutableIntState3) + "%", warningColor, deckPalette, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 390, 0);
            m8382StatCellT042LqI("总记录", String.valueOf(HomeScreen$lambda$22(mutableState).size()), Color.m4738copywmQWz5c$default(j2, 0.85f, 0.0f, 0.0f, 0.0f, 14, null), deckPalette, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 390, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (i <= 0 && i2 <= 0) {
                composer.startReplaceGroup(-1117637982);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1064617287);
                ComposerKt.sourceInformation(composer, "1131@53426L40,1132@53499L1632");
                SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer, 6);
                Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
                Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 843366862, "C1136@53731L322,1142@54090L39,1143@54166L257,1147@54460L39,1148@54536L192,1152@54765L39,1153@54841L256:HomeScreen.kt#5tn54d");
                IconKt.m2162Iconww6aTOc(PublicKt.getPublic(Icons.Filled.INSTANCE), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(9.0f)), Color.m4738copywmQWz5c$default(j3, 0.8f, 0.0f, 0.0f, 0.0f, 14, null), composer, 3504, 0);
                SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(3.0f)), composer, 6);
                AppTextKt.m8326BasicTextRWo7tUw("在线 " + toLocaleString(i), null, new TextStyle(Color.m4738copywmQWz5c$default(j3, 0.85f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(8.5d), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
                SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(5.0f)), composer, 6);
                AppTextKt.m8326BasicTextRWo7tUw("·", null, new TextStyle(Color.m4738copywmQWz5c$default(j2, 0.3f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(8.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
                SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(5.0f)), composer, 6);
                AppTextKt.m8326BasicTextRWo7tUw("活跃 " + toLocaleString(i2), null, new TextStyle(Color.m4738copywmQWz5c$default(j, 0.85f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(8.5d), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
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

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$178(final DeckPalette deckPalette, final Context context, AnimatedVisibilityScope SectionAnim, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionAnim, "$this$SectionAnim");
        ComposerKt.sourceInformation(composer, "C1174@55619L168,1168@55382L405,1180@55804L40,1185@56036L21,1181@55861L799:HomeScreen.kt#5tn54d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(920993432, i, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:1168)");
        }
        TileLabel("快捷方案", deckPalette, PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(20.0f), 0.0f, 2, null), ComposableLambdaKt.rememberComposableLambda(1208907072, true, new Function2() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$178$lambda$172(DeckPalette.this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }, composer, 54), composer, 3462, 0);
        SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(9.0f)), composer, 6);
        Modifier horizontalScroll$default = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(PaddingKt.m822paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7522constructorimpl(16.0f), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
        Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(8.0f));
        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
        ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, centerVertically, composer, 54);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, horizontalScroll$default);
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
        ComposerKt.sourceInformationMarkerStart(composer, 1561311452, "C1189@56251L44,1197@56603L39:HomeScreen.kt#5tn54d");
        Object schemeList = ModelsKt.getSchemeList();
        ComposerKt.sourceInformationMarkerStart(composer, 1712932896, "CC(remember):HomeScreen.kt#9igjgp");
        boolean changed = composer.changed(schemeList);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = buildQuickSchemes();
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.startReplaceGroup(1712935384);
        ComposerKt.sourceInformation(composer, "*1194@56502L32,1191@56364L196");
        for (final QuickSchemeTile quickSchemeTile : (List) rememberedValue) {
            ComposerKt.sourceInformationMarkerStart(composer, 598237899, "CC(remember):HomeScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context) | composer.changed(quickSchemeTile);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$178$lambda$177$lambda$176$lambda$175$lambda$174(QuickSchemeTile.this, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SchemeChip(quickSchemeTile, deckPalette, (Function0) rememberedValue2, composer, 0);
        }
        composer.endReplaceGroup();
        SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer, 6);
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

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$178$lambda$172(DeckPalette deckPalette, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1175@55641L128:HomeScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1208907072, i, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:1175)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("点击即注入", null, new TextStyle(deckPalette.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$178$lambda$177$lambda$176$lambda$175$lambda$174(QuickSchemeTile quickSchemeTile, Context context) {
        HomeScreen$sendQuickInject(context, quickSchemeTile.getScheme());
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$187(Backdrop backdrop, DeckPalette deckPalette, final Context context, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, AnimatedVisibilityScope SectionAnim, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SectionAnim, "$this$SectionAnim");
        ComposerKt.sourceInformation(composer, "C1210@57029L23,1212@57137L132,1216@57304L341,1222@57681L199,1205@56807L1091:HomeScreen.kt#5tn54d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1426243431, i, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:1205)");
        }
        List<String> HomeScreen$lambda$16 = HomeScreen$lambda$16(mutableState);
        String HomeScreen$lambda$19 = HomeScreen$lambda$19(mutableState2);
        ComposerKt.sourceInformationMarkerStart(composer, -525362064, "CC(remember):HomeScreen.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$187$lambda$180$lambda$179(MutableState.this, (String) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        List<InjectionHistory.Record> HomeScreen$lambda$22 = HomeScreen$lambda$22(mutableState3);
        ComposerKt.sourceInformationMarkerStart(composer, -525358499, "CC(remember):HomeScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(context);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$187$lambda$182$lambda$181(context, mutableState3);
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function0 function0 = (Function0) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -525352946, "CC(remember):HomeScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(context);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$187$lambda$184$lambda$183(context);
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        Function0 function02 = (Function0) rememberedValue3;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -525341024, "CC(remember):HomeScreen.kt#9igjgp");
        boolean changedInstance3 = composer.changedInstance(context);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeScreenKt.HomeScreen$lambda$230$lambda$188$lambda$187$lambda$186$lambda$185(context, mutableState2, mutableState);
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ConsolePanel(backdrop, deckPalette, HomeScreen$lambda$16, HomeScreen$lambda$19, function1, HomeScreen$lambda$22, function0, function02, (Function0) rememberedValue4, composer, 24576);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$187$lambda$180$lambda$179(MutableState mutableState, String str) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$187$lambda$182$lambda$181(Context context, MutableState mutableState) {
        InjectionHistory.INSTANCE.clear(context);
        mutableState.setValue(CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$187$lambda$184$lambda$183(Context context) {
        CustomToast.INSTANCE.show(context, "日志已复制到剪贴板");
        String joinToString$default = CollectionsKt.joinToString$default(Logger.INSTANCE.getLogs(), "\n", null, null, 0, null, null, 62, null);
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("ICQ日志", joinToString$default));
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$188$lambda$187$lambda$186$lambda$185(Context context, MutableState mutableState, MutableState mutableState2) {
        Logger.INSTANCE.clearLogs();
        mutableState2.setValue(Logger.INSTANCE.getFilteredLogs(HomeScreen$lambda$19(mutableState)));
        CustomToast.INSTANCE.show(context, "日志已清空");
        return Unit.INSTANCE;
    }

    static final Shape HomeScreen$lambda$230$lambda$207$lambda$190$lambda$189() {
        return new Capsule(null, 1, null);
    }

    static final Unit HomeScreen$lambda$230$lambda$207$lambda$194(DeckPalette deckPalette, String str, Context context, long j, AvatarFrameStyle avatarFrameStyle, MutableState mutableState, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1251@58665L1976:HomeScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1711009370, i, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:1251)");
            }
            Modifier m821paddingqDBjuR0 = PaddingKt.m821paddingqDBjuR0(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f), Dp.m7522constructorimpl(5.0f), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(5.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m821paddingqDBjuR0);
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
            ComposerKt.sourceInformationMarkerStart(composer, 51442002, "C1256@58921L39,1255@58880L422,1264@59323L39,1265@59383L1240:HomeScreen.kt#5tn54d");
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.qiyuan_logo, composer, 0), "ICQ", BorderKt.m275borderxT4_qwU(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(30.0f)), RoundedCornerShapeKt.getCircleShape()), Dp.m7522constructorimpl(1.0f), deckPalette.getHairline(), RoundedCornerShapeKt.getCircleShape()), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composer, Painter.$stable | 24624, 104);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(9.0f)), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            Updater.m4017setimpl(m4009constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 257212982, "C1266@59416L949,1283@60390L211:HomeScreen.kt#5tn54d");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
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
            Updater.m4017setimpl(m4009constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 687829874, "C1267@59498L181,1271@59708L39,1272@59776L257:HomeScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("ICQ", null, new TextStyle(j, TextUnitKt.getSp(14.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer, 6);
            m8383StatusDotDxzAY5Q(HomeScreen$lambda$13(mutableState) ? successColor : Color.m4738copywmQWz5c$default(j, 0.3f, 0.0f, 0.0f, 0.0f, 14, null), HomeScreen$lambda$13(mutableState), Dp.m7522constructorimpl(6.0f), composer, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
            if (avatarFrameStyle == AvatarFrameStyle.NONE) {
                composer.startReplaceGroup(628780794);
            } else {
                composer.startReplaceGroup(688465094);
                ComposerKt.sourceInformation(composer, "1279@60193L39,1280@60265L44");
                SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer, 6);
                AvatarFrameKt.AvatarNameplate(avatarFrameStyle, null, true, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 2);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            AppTextKt.m8326BasicTextRWo7tUw("v" + str + " · " + AuthMode.INSTANCE.getSaved(context).getDisplayName(), null, new TextStyle(Color.m4738copywmQWz5c$default(j, 0.5f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(8.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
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

    static final Shape HomeScreen$lambda$230$lambda$207$lambda$199$lambda$198() {
        return new Capsule(null, 1, null);
    }

    static final Unit HomeScreen$lambda$230$lambda$207$lambda$197$lambda$196(boolean z, Function0 function0, Context context, String str) {
        if (!z) {
            function0.invoke();
        } else {
            CustomToast.INSTANCE.show(context, str);
        }
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$207$lambda$201(long j, String str, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1319@61878L682:HomeScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1978542115, i, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:1319)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(Modifier.INSTANCE, Dp.m7522constructorimpl(11.0f), Dp.m7522constructorimpl(9.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -1433516008, "C1323@62076L229,1329@62326L39,1330@62386L156:HomeScreen.kt#5tn54d");
            IconKt.m2162Iconww6aTOc(VerifiedUserKt.getVerifiedUser(Icons.Filled.INSTANCE), "授权状态", SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(13.0f)), j, composer, 432, 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(5.0f)), composer, 6);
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

    static final Shape HomeScreen$lambda$230$lambda$207$lambda$204$lambda$203() {
        return new Capsule(null, 1, null);
    }

    static final Unit HomeScreen$lambda$230$lambda$207$lambda$206(long j, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1349@63042L451:HomeScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1758441118, i, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:1349)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f), Dp.m7522constructorimpl(9.0f));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
            Updater.m4017setimpl(m4009constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -886655691, "C1353@63229L246:HomeScreen.kt#5tn54d");
            IconKt.m2162Iconww6aTOc(SettingsKt.getSettings(Icons.Filled.INSTANCE), "设置", SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(15.0f)), Color.m4738copywmQWz5c$default(j, 0.72f, 0.0f, 0.0f, 0.0f, 14, null), composer, 3504, 0);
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

    static final Unit HomeScreen$lambda$230$lambda$229(final long j, Function0 function0, final State state, Backdrop backdrop, final DeckPalette deckPalette, long j2, final long j3, Function0 function02, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C1372@63875L104,1369@63762L4605:HomeScreen.kt#5tn54d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(60214216, i, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous> (HomeScreen.kt:1369)");
        }
        Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, 2031290896, "CC(remember):HomeScreen.kt#9igjgp");
        boolean changed = composer.changed(j);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda62
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HomeScreenKt.HomeScreen$lambda$230$lambda$229$lambda$209$lambda$208(j, (ContentDrawScope) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier m295clickableO2vRcR0$default = ClickableKt.m295clickableO2vRcR0$default(DrawModifierKt.drawWithContent(fillMaxSize$default, (Function1) rememberedValue), null, null, false, null, null, function0, 28, null);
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
        ComposerKt.sourceInformationMarkerStart(composer, -1206789435, "C1386@64400L125,1392@64650L32,1393@64722L166,1397@64930L19,1398@64988L66,1399@65100L27,1405@65369L2,1383@64273L4080:HomeScreen.kt#5tn54d");
        Modifier m818padding3ABfNKs = PaddingKt.m818padding3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(36.0f));
        ComposerKt.sourceInformationMarkerStart(composer, 1623639403, "CC(remember):HomeScreen.kt#9igjgp");
        boolean changed2 = composer.changed(state);
        Object rememberedValue2 = composer.rememberedValue();
        if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda63
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HomeScreenKt.HomeScreen$lambda$230$lambda$229$lambda$228$lambda$211$lambda$210(State.this, (GraphicsLayerScope) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier graphicsLayer = GraphicsLayerModifierKt.graphicsLayer(m818padding3ABfNKs, (Function1) rememberedValue2);
        ComposerKt.sourceInformationMarkerStart(composer, 1623647310, "CC(remember):HomeScreen.kt#9igjgp");
        Object rememberedValue3 = composer.rememberedValue();
        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda64
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Shape m8337leafGlassShapeYgX7TsA;
                    m8337leafGlassShapeYgX7TsA = GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(44.0f), Dp.m7522constructorimpl(14.0f));
                    return m8337leafGlassShapeYgX7TsA;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        Function0 function03 = (Function0) rememberedValue3;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1623649748, "CC(remember):HomeScreen.kt#9igjgp");
        Object rememberedValue4 = composer.rememberedValue();
        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda65
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HomeScreenKt.HomeScreen$lambda$230$lambda$229$lambda$228$lambda$215$lambda$214((BackdropEffectScope) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        Function1 function1 = (Function1) rememberedValue4;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1623656257, "CC(remember):HomeScreen.kt#9igjgp");
        Object rememberedValue5 = composer.rememberedValue();
        if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda67
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Highlight plain;
                    plain = Highlight.INSTANCE.getPlain();
                    return plain;
                }
            };
            composer.updateRememberedValue(rememberedValue5);
        }
        Function0 function04 = (Function0) rememberedValue5;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1623658160, "CC(remember):HomeScreen.kt#9igjgp");
        Object rememberedValue6 = composer.rememberedValue();
        if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            rememberedValue6 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda68
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeScreenKt.HomeScreen$lambda$230$lambda$229$lambda$228$lambda$219$lambda$218();
                }
            };
            composer.updateRememberedValue(rememberedValue6);
        }
        Function0 function05 = (Function0) rememberedValue6;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1623661705, "CC(remember):HomeScreen.kt#9igjgp");
        boolean changed3 = composer.changed(deckPalette);
        Object rememberedValue7 = composer.rememberedValue();
        if (changed3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
            rememberedValue7 = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda69
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HomeScreenKt.HomeScreen$lambda$230$lambda$229$lambda$228$lambda$221$lambda$220(DeckPalette.this, (DrawScope) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue7);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(DrawBackdropModifierKt.drawBackdrop$default(graphicsLayer, backdrop, function03, function1, function04, function05, null, null, null, null, null, (Function1) rememberedValue7, null, 3040, null), 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, 1623670288, "CC(remember):HomeScreen.kt#9igjgp");
        Object rememberedValue8 = composer.rememberedValue();
        if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda70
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
        Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
        ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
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
        ComposerKt.sourceInformationMarkerStart(composer, 1904618006, "C1409@65510L30,1410@65561L602,1424@66184L30,1425@66235L159,1429@66415L29,1430@66465L177,1434@66663L190,1439@66875L1460:HomeScreen.kt#5tn54d");
        SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(26.0f)), composer, 6);
        Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(52.0f)), GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(22.0f), Dp.m7522constructorimpl(8.0f))), Color.m4738copywmQWz5c$default(j2, 0.15f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
        Alignment center2 = Alignment.INSTANCE.getCenter();
        ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m264backgroundbw27NRU$default);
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
        ComposerKt.sourceInformationMarkerStart(composer, -1220335004, "C1417@65896L245:HomeScreen.kt#5tn54d");
        IconKt.m2162Iconww6aTOc(SecurityKt.getSecurity(Icons.Filled.INSTANCE), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(24.0f)), j2, composer, 3504, 0);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(14.0f)), composer, 6);
        AppTextKt.m8326BasicTextRWo7tUw("选择权限模式", null, new TextStyle(j3, TextUnitKt.getSp(20), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
        SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer, 6);
        AppTextKt.m8326BasicTextRWo7tUw("请先选择要使用的权限模式", null, new TextStyle(Color.m4738copywmQWz5c$default(j3, 0.68f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m7400getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
        AppTextKt.m8326BasicTextRWo7tUw("设置页可选 Shizuku / Root / SAF", null, new TextStyle(Color.m4738copywmQWz5c$default(j3, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m7400getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
        Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m821paddingqDBjuR0(Modifier.INSTANCE, Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(20.0f), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(26.0f)), 0.0f, 1, null);
        Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(12.0f));
        ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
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
        ComposerKt.sourceInformationMarkerStart(composer, -419781171, "C1450@67430L283,1445@67147L566,1457@67738L575:HomeScreen.kt#5tn54d");
        LiquidButtonKt.m8339LiquidButtoncm3T3N0(function0, backdrop, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), false, 0L, Color.m4738copywmQWz5c$default(j3, 0.18f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-324045069, true, new Function3() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda71
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$230$lambda$229$lambda$228$lambda$227$lambda$226$lambda$225(j3, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, composer, 54), composer, 100859904, 216);
        LiquidButtonKt.m8339LiquidButtoncm3T3N0(function02, backdrop, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), false, 0L, j2, 0.0f, null, ComposableSingletons$HomeScreenKt.INSTANCE.m8363getLambda$466949462$app(), composer, 100859904, 216);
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

    static final Unit HomeScreen$lambda$230$lambda$229$lambda$209$lambda$208(long j, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        DrawScope.m5307drawRectnJ9OG0$default(drawWithContent, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$229$lambda$228$lambda$211$lambda$210(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(HomeScreen$lambda$2(state));
        graphicsLayer.setScaleY(HomeScreen$lambda$2(state));
        return Unit.INSTANCE;
    }

    static final com.kyant.backdrop.shadow.Shadow HomeScreen$lambda$230$lambda$229$lambda$228$lambda$219$lambda$218() {
        return new com.kyant.backdrop.shadow.Shadow(Dp.m7522constructorimpl(40.0f), 0L, Color.m4738copywmQWz5c$default(Color.INSTANCE.m4765getBlack0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 0, 26, null);
    }

    static final Unit HomeScreen$lambda$230$lambda$229$lambda$228$lambda$221$lambda$220(DeckPalette deckPalette, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, deckPalette.getPanel(), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$230$lambda$229$lambda$228$lambda$227$lambda$226$lambda$225(long j, RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C1451@67460L227:HomeScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-324045069, i, -1, "com.icq.wd.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:1451)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("取消", PaddingKt.m820paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7522constructorimpl(2.0f), 1, null), new TextStyle(j, TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 438, 1016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void SectionAnim(final int i, Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i2) {
        int i3;
        final Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> function32;
        Composer startRestartGroup = composer.startRestartGroup(-725322011);
        ComposerKt.sourceInformation(startRestartGroup, "C(SectionAnim)N(index,content)1482@68553L34,1483@68613L18,1483@68592L39,1489@68902L10,1484@68636L345:HomeScreen.kt#5tn54d");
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
                ComposerKt.traceEventStart(-725322011, i3, -1, "com.icq.wd.ui.screens.SectionAnim (HomeScreen.kt:1481)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1249746233, "CC(remember):HomeScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1249744329, "CC(remember):HomeScreen.kt#9igjgp");
            HomeScreenKt$SectionAnim$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new HomeScreenKt$SectionAnim$1$1(mutableState, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
            boolean SectionAnim$lambda$233 = SectionAnim$lambda$233(mutableState);
            int i4 = i * 70;
            EnterTransition fadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(420, i4, null, 4, null), 0.0f, 2, null);
            TweenSpec tween = AnimationSpecKt.tween(560, i4, EasingKt.getFastOutSlowInEasing());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1249735089, "CC(remember):HomeScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(HomeScreenKt.SectionAnim$lambda$237$lambda$236(((Integer) obj).intValue()));
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            function32 = function3;
            AnimatedVisibilityKt.AnimatedVisibility(SectionAnim$lambda$233, (Modifier) null, fadeIn$default.plus(EnterExitTransitionKt.slideInVertically(tween, (Function1) rememberedValue3)), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null), (String) null, function32, startRestartGroup, ((i3 << 12) & 458752) | 3072, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.SectionAnim$lambda$238(i, function32, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean SectionAnim$lambda$233(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SectionAnim$lambda$234(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final int SectionAnim$lambda$237$lambda$236(int i) {
        return i / 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void TileLabel(final java.lang.String r47, final com.icq.wd.ui.screens.DeckPalette r48, androidx.compose.ui.Modifier r49, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r50, androidx.compose.runtime.Composer r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x005a  */
    /* renamed from: StatusDot-DxzAY5Q, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8383StatusDotDxzAY5Q(final long r23, final boolean r25, float r26, androidx.compose.runtime.Composer r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* renamed from: MetaChip-FNF3uiM, reason: not valid java name */
    private static final void m8377MetaChipFNF3uiM(final String str, final String str2, final long j, final DeckPalette deckPalette, Composer composer, final int i) {
        int i2;
        String str3;
        long j2;
        DeckPalette deckPalette2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(1834254516);
        ComposerKt.sourceInformation(startRestartGroup, "C(MetaChip)N(label,value,color:c#ui.graphics.Color,palette)1559@70824L441:HomeScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str3 = str2;
            i2 |= startRestartGroup.changed(str3) ? 32 : 16;
        } else {
            str3 = str2;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            j2 = j;
            i2 |= startRestartGroup.changed(j2) ? 256 : 128;
        } else {
            j2 = j;
        }
        if ((i & 3072) == 0) {
            deckPalette2 = deckPalette;
            i2 |= startRestartGroup.changed(deckPalette2) ? 2048 : 1024;
        } else {
            deckPalette2 = deckPalette;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1834254516, i2, -1, "com.icq.wd.ui.screens.MetaChip (HomeScreen.kt:1558)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), deckPalette2.getInset(), null, 2, null), Dp.m7522constructorimpl(8.0f), Dp.m7522constructorimpl(4.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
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
            Updater.m4017setimpl(m4009constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -930919701, "C1566@71067L56,1567@71132L39,1568@71180L79:HomeScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(deckPalette2.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, i2 & 14, 1018);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(3.0f)), startRestartGroup, 6);
            composer2 = startRestartGroup;
            AppTextKt.m8326BasicTextRWo7tUw(str3, null, new TextStyle(j2, TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, (i2 >> 3) & 14, 1018);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.MetaChip_FNF3uiM$lambda$244(str, str2, j, deckPalette, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x019f, code lost:
    
        if (r0 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L96;
     */
    /* renamed from: HeroOrb-egy_3UM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8375HeroOrbegy_3UM(final com.kyant.backdrop.Backdrop r41, com.icq.wd.ui.screens.DeckPalette r42, final boolean r43, final boolean r44, final int r45, final int r46, com.icq.wd.components.AvatarFrameStyle r47, float r48, androidx.compose.runtime.Composer r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1451
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit HeroOrb_egy_3UM$lambda$248$lambda$247(DeckPalette deckPalette, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        Brush.Companion companion = Brush.INSTANCE;
        List listOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(deckPalette.getAccent(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())});
        float intBitsToFloat = Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) / 2.0f;
        DrawScope.m5306drawRectAsUm42w$default(drawBehind, Brush.Companion.m4690radialGradientP_VxKs$default(companion, listOf, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) / 2.0f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit HeroOrb_egy_3UM$lambda$262$lambda$250$lambda$249(float f, DeckPalette deckPalette, boolean z, int i, int i2, boolean z2, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f2 = Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(Math.max(2.0f, 3.0f * f)));
        float f3 = Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(134.0f * f));
        float intBitsToFloat = (Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32)) - f3) / 2.0f;
        float intBitsToFloat2 = (Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L)) - f3) / 2.0f;
        long m4486constructorimpl = Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32));
        long m4554constructorimpl = Size.m4554constructorimpl((Float.floatToRawIntBits(f3) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
        DrawScope.m5292drawArcyD3GUKo$default(Canvas, Color.m4738copywmQWz5c$default(deckPalette.getContent(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), -90.0f, 360.0f, false, m4486constructorimpl, m4554constructorimpl, 0.0f, new Stroke(f2, 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        if (z && i > 0) {
            DrawScope.m5292drawArcyD3GUKo$default(Canvas, warningColor, -90.0f, (i2 * 360.0f) / i, false, m4486constructorimpl, m4554constructorimpl, 0.0f, new Stroke(f2, 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        } else if (z2) {
            DrawScope.m5292drawArcyD3GUKo$default(Canvas, successColor, -90.0f, 360.0f, false, m4486constructorimpl, m4554constructorimpl, 0.0f, new Stroke(f2, 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        }
        return Unit.INSTANCE;
    }

    static final Shape HeroOrb_egy_3UM$lambda$262$lambda$252$lambda$251() {
        return new Capsule(null, 1, null);
    }

    static final Unit HeroOrb_egy_3UM$lambda$262$lambda$254$lambda$253(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        ColorFilterKt.vibrancy(drawBackdrop);
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(3.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(14.0f)), drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(28.0f)), true, false, 8, null);
        return Unit.INSTANCE;
    }

    static final com.kyant.backdrop.shadow.Shadow HeroOrb_egy_3UM$lambda$262$lambda$258$lambda$257(float f, DeckPalette deckPalette) {
        return new com.kyant.backdrop.shadow.Shadow(Dp.m7522constructorimpl(f * 22.0f), 0L, deckPalette.getShadow(), 0.0f, 0, 26, null);
    }

    static final Unit HeroOrb_egy_3UM$lambda$262$lambda$260$lambda$259(DeckPalette deckPalette, boolean z, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, deckPalette.getIsLight() ? Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null) : Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        if (z) {
            DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, Color.m4738copywmQWz5c$default(successColor, 0.07f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: PulseRing-N3hlwXA, reason: not valid java name */
    private static final void m8380PulseRingN3hlwXA(final BoxScope boxScope, final float f, final float f2, final long j, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1839089813);
        ComposerKt.sourceInformation(startRestartGroup, "C(PulseRing)N(progress,baseSize:c#ui.unit.Dp,color:c#ui.graphics.Color)1727@76777L162,1723@76652L365:HomeScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(boxScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changed(f2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(j) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1839089813, i2, -1, "com.icq.wd.ui.screens.PulseRing (HomeScreen.kt:1722)");
            }
            Modifier m864size3ABfNKs = SizeKt.m864size3ABfNKs(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), f2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2133744467, "CC(remember):HomeScreen.kt#9igjgp");
            boolean z = (i2 & 112) == 32;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeScreenKt.PulseRing_N3hlwXA$lambda$265$lambda$264(f, (GraphicsLayerScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BoxKt.Box(BorderKt.m275borderxT4_qwU(GraphicsLayerModifierKt.graphicsLayer(m864size3ABfNKs, (Function1) rememberedValue), Dp.m7522constructorimpl(1.5f), j, RoundedCornerShapeKt.getCircleShape()), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.PulseRing_N3hlwXA$lambda$266(BoxScope.this, f, f2, j, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PulseRing_N3hlwXA$lambda$265$lambda$264(float f, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float f2 = (0.55f * f) + 1.0f;
        graphicsLayer.setScaleX(f2);
        graphicsLayer.setScaleY(f2);
        graphicsLayer.setAlpha((1.0f - f) * 0.5f);
        return Unit.INSTANCE;
    }

    /* renamed from: QuickToggle-Yod850M, reason: not valid java name */
    private static final void m8381QuickToggleYod850M(final Backdrop backdrop, final DeckPalette deckPalette, final ImageVector imageVector, final String str, final String str2, final long j, final boolean z, final boolean z2, final Function1<? super Boolean, Unit> function1, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        boolean z3;
        Composer composer2;
        final Modifier modifier2;
        Composer startRestartGroup = composer.startRestartGroup(1987165712);
        ComposerKt.sourceInformation(startRestartGroup, "C(QuickToggle)N(backdrop,palette,icon,title,sub,tint:c#ui.graphics.Color,active,checked,onCheckedChange,modifier)1751@77338L1815:HomeScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(backdrop) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(deckPalette) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= startRestartGroup.changed(imageVector) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changed(str2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changed(j) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= startRestartGroup.changed(z) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            z3 = z2;
            i3 |= startRestartGroup.changed(z3) ? 8388608 : 4194304;
        } else {
            z3 = z2;
        }
        if ((100663296 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(function1) ? 67108864 : 33554432;
        }
        int i4 = i2 & 512;
        if (i4 != 0) {
            i3 |= 805306368;
        } else if ((i & 805306368) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if (!startRestartGroup.shouldExecute((i3 & 306783379) != 306783378, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1987165712, i3, -1, "com.icq.wd.ui.screens.QuickToggle (HomeScreen.kt:1750)");
            }
            int i5 = i3;
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(companion, Dp.m7522constructorimpl(4.0f), 0.0f, 2, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            Modifier modifier3 = companion;
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m820paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1101087645, "C1755@77477L926,1781@78412L40,1782@78461L171,1787@78641L40,1788@78690L190,1794@78889L40,1795@78938L209:HomeScreen.kt#5tn54d");
            Modifier clip = ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(40.0f)), RoundedCornerShapeKt.getCircleShape());
            Brush.Companion companion2 = Brush.INSTANCE;
            Color[] colorArr = new Color[2];
            colorArr[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(j, z ? 0.32f : 0.13f, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr[1] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(j, 0.05f, 0.0f, 0.0f, 0.0f, 14, null));
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(BackgroundKt.background$default(clip, Brush.Companion.m4690radialGradientP_VxKs$default(companion2, CollectionsKt.listOf((Object[]) colorArr), 0L, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m7522constructorimpl(1.0f), z ? Color.m4738copywmQWz5c$default(j, 0.45f, 0.0f, 0.0f, 0.0f, 14, null) : deckPalette.getHairline(), RoundedCornerShapeKt.getCircleShape());
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m275borderxT4_qwU);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -900092566, "C1774@78164L229:HomeScreen.kt#5tn54d");
            int i6 = i5 >> 6;
            IconKt.m2162Iconww6aTOc(imageVector, str, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(19.0f)), z ? j : Color.m4738copywmQWz5c$default(deckPalette.getContent(), 0.62f, 0.0f, 0.0f, 0.0f, 14, null), startRestartGroup, (i6 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | (i6 & 112), 0);
            composer2 = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer2, 6);
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(Color.m4738copywmQWz5c$default(deckPalette.getContent(), 0.92f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 1, 0, null, null, composer2, ((i5 >> 9) & 14) | 1572864, 954);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(1.0f)), composer2, 6);
            AppTextKt.m8326BasicTextRWo7tUw(str2, null, new TextStyle(deckPalette.getDim(), TextUnitKt.getSp(8.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m7400getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, ((i5 >> 12) & 14) | 1597440, 938);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer2, 6);
            LiquidSwitchKt.m8340LiquidSwitchwBJOh4Y(z3, function1, backdrop, null, j, deckPalette.getContent(), composer2, ((i5 >> 21) & 126) | ((i5 << 6) & 896) | ((i5 >> 3) & 57344), 8);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.QuickToggle_Yod850M$lambda$269(Backdrop.this, deckPalette, imageVector, str, str2, j, z, z2, function1, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: PerfChip-cf5BqRc, reason: not valid java name */
    private static final void m8378PerfChipcf5BqRc(final String str, final boolean z, final long j, DeckPalette deckPalette, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        final DeckPalette deckPalette2;
        Function0<Unit> function02;
        Composer composer2;
        Modifier modifier;
        Modifier.Companion companion;
        Composer startRestartGroup = composer.startRestartGroup(-461846087);
        ComposerKt.sourceInformation(startRestartGroup, "C(PerfChip)N(label,active,tint:c#ui.graphics.Color,palette,onClick)1814@79328L1118:HomeScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            deckPalette2 = deckPalette;
            i2 |= startRestartGroup.changed(deckPalette2) ? 2048 : 1024;
        } else {
            deckPalette2 = deckPalette;
        }
        if ((i & 24576) == 0) {
            function02 = function0;
            i2 |= startRestartGroup.changedInstance(function02) ? 16384 : 8192;
        } else {
            function02 = function0;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-461846087, i2, -1, "com.icq.wd.ui.screens.PerfChip (HomeScreen.kt:1813)");
            }
            Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(26.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), z ? Color.m4738copywmQWz5c$default(j, 0.16f, 0.0f, 0.0f, 0.0f, 14, null) : deckPalette2.getInset(), null, 2, null);
            if (z) {
                modifier = m264backgroundbw27NRU$default;
                companion = BorderKt.m275borderxT4_qwU(Modifier.INSTANCE, Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(j, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.RoundedCornerShape(50));
            } else {
                modifier = m264backgroundbw27NRU$default;
                companion = Modifier.INSTANCE;
            }
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(ClickableKt.m299clickableoSLSa3U$default(modifier.then(companion), false, null, null, null, function02, 15, null), Dp.m7522constructorimpl(8.0f), 0.0f, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m820paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1263824097, "C1827@79817L623:HomeScreen.kt#5tn54d");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, companion2);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1445298031, "C1828@79883L216,1834@80112L39,1835@80164L266:HomeScreen.kt#5tn54d");
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(4.0f)), RoundedCornerShapeKt.getCircleShape()), z ? j : Color.m4738copywmQWz5c$default(deckPalette2.getContent(), 0.25f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), startRestartGroup, 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(4.0f)), startRestartGroup, 6);
            long dim = z ? j : deckPalette2.getDim();
            long sp = TextUnitKt.getSp(10);
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            composer2 = startRestartGroup;
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(dim, sp, z ? companion3.getBold() : companion3.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, i2 & 14, 1018);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.PerfChip_cf5BqRc$lambda$272(str, z, j, deckPalette2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x009e  */
    /* renamed from: PerfMetric-fWhpE4E, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8379PerfMetricfWhpE4E(final androidx.compose.ui.graphics.vector.ImageVector r48, final java.lang.String r49, final java.lang.String r50, final long r51, com.icq.wd.ui.screens.DeckPalette r53, androidx.compose.ui.Modifier r54, androidx.compose.runtime.Composer r55, final int r56, final int r57) {
        /*
            Method dump skipped, instructions count: 807
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x006b  */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void TelemetryGraph(final java.util.List<java.lang.Integer> r54, final java.util.List<java.lang.Integer> r55, com.icq.wd.ui.screens.DeckPalette r56, androidx.compose.ui.Modifier r57, androidx.compose.runtime.Composer r58, final int r59, final int r60) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit TelemetryGraph$lambda$284$lambda$283$lambda$282(DeckPalette deckPalette, boolean z, List list, List list2, DrawScope drawScope) {
        DrawScope drawScope2;
        float f;
        int i;
        List list3;
        float f2;
        float f3;
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L));
        if (intBitsToFloat <= 0.0f || intBitsToFloat2 <= 0.0f) {
            return Unit.INSTANCE;
        }
        boolean z2 = false;
        int i2 = 0;
        while (i2 < 3) {
            float f4 = (i2 * intBitsToFloat2) / 2.0f;
            DrawScope.m5299drawLineNGM6Ib0$default(Canvas, Color.m4738copywmQWz5c$default(deckPalette.getContent(), 0.05f, 0.0f, 0.0f, 0.0f, 14, null), Offset.m4486constructorimpl((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), 1.0f, 0, null, 0.0f, null, 0, 496, null);
            i2++;
            Canvas = drawScope;
            intBitsToFloat = intBitsToFloat;
            intBitsToFloat2 = intBitsToFloat2;
            z2 = false;
        }
        float f5 = intBitsToFloat;
        float f6 = intBitsToFloat2;
        if (z) {
            return Unit.INSTANCE;
        }
        float f7 = f5 / 71.0f;
        List list4 = list;
        Integer num = (Integer) CollectionsKt.maxOrNull((Iterable) list4);
        List list5 = list2;
        float max = Math.max(90.0f, Math.max(num != null ? num.intValue() : 0, ((Integer) CollectionsKt.maxOrNull((Iterable) list5)) != null ? r4.intValue() : 0));
        if (list.size() >= 2) {
            Path Path = AndroidPath_androidKt.Path();
            Path.moveTo(TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt(f5, f7, 0, list.size()), TelemetryGraph$lambda$284$lambda$283$lambda$282$yAt(f6, max, ((Number) list.get(0)).intValue()));
            int i3 = 0;
            for (Object obj : list4) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Path.lineTo(TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt(f5, f7, i3, list.size()), TelemetryGraph$lambda$284$lambda$283$lambda$282$yAt(f6, max, ((Number) obj).intValue()));
                i3 = i4;
            }
            Path Path2 = AndroidPath_androidKt.Path();
            Path.m5023addPathUv8p0NA$default(Path2, Path, 0L, 2, null);
            Path2.lineTo(TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt(f5, f7, list.size() - 1, list.size()), f6);
            Path2.lineTo(TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt(f5, f7, 0, list.size()), f6);
            Path2.close();
            Brush.Companion companion = Brush.INSTANCE;
            long j = successColor;
            drawScope2 = drawScope;
            DrawScope.m5302drawPathGBMwjPU$default(drawScope2, Path2, Brush.Companion.m4694verticalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(j, 0.22f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(j, 0.0f, 0.0f, 0.0f, 0.0f, 14, null))}), 0.0f, f6, 0, 8, (Object) null), 0.0f, null, null, 0, 60, null);
            DrawScope.m5303drawPathLG529CI$default(drawScope2, Path, j, 0.0f, new Stroke(drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f)), 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
            float TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt = TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt(f5, f7, list.size() - 1, list.size());
            float TelemetryGraph$lambda$284$lambda$283$lambda$282$yAt = TelemetryGraph$lambda$284$lambda$283$lambda$282$yAt(f6, max, ((Number) CollectionsKt.last(list)).intValue());
            long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(j, 0.25f, 0.0f, 0.0f, 0.0f, 14, null);
            float f8 = drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(6.0f));
            long m4486constructorimpl = Offset.m4486constructorimpl((Float.floatToRawIntBits(TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt) << 32) | (Float.floatToRawIntBits(TelemetryGraph$lambda$284$lambda$283$lambda$282$yAt) & 4294967295L));
            i = 1;
            list3 = list5;
            f3 = max;
            f = f5;
            f2 = f6;
            DrawScope.m5294drawCircleVaOC9Bg$default(drawScope2, m4738copywmQWz5c$default, f8, m4486constructorimpl, 0.0f, null, null, 0, 120, null);
            DrawScope.m5294drawCircleVaOC9Bg$default(drawScope2, j, drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(3.0f)), Offset.m4486constructorimpl((Float.floatToRawIntBits(TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt) << 32) | (Float.floatToRawIntBits(TelemetryGraph$lambda$284$lambda$283$lambda$282$yAt) & 4294967295L)), 0.0f, null, null, 0, 120, null);
        } else {
            drawScope2 = drawScope;
            f = f5;
            i = 1;
            list3 = list5;
            f2 = f6;
            f3 = max;
            if (list.size() == 1) {
                DrawScope.m5294drawCircleVaOC9Bg$default(drawScope2, successColor, drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(3.0f)), Offset.m4486constructorimpl((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(TelemetryGraph$lambda$284$lambda$283$lambda$282$yAt(f2, f3, ((Number) CollectionsKt.last(list)).intValue())) & 4294967295L)), 0.0f, null, null, 0, 120, null);
            }
        }
        if (list2.size() >= 2) {
            Path Path3 = AndroidPath_androidKt.Path();
            float f9 = f;
            int i5 = 0;
            Path3.moveTo(TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt(f9, f7, 0, list2.size()), TelemetryGraph$lambda$284$lambda$283$lambda$282$yAt(f2, f3, ((Number) list2.get(0)).intValue()));
            for (Object obj2 : list3) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Path3.lineTo(TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt(f9, f7, i5, list2.size()), TelemetryGraph$lambda$284$lambda$283$lambda$282$yAt(f2, f3, ((Number) obj2).intValue()));
                i5 = i6;
            }
            long j2 = violetColor;
            DrawScope.m5303drawPathLG529CI$default(drawScope2, Path3, Color.m4738copywmQWz5c$default(j2, 0.75f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, new Stroke(drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(1.6f)), 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
            float TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt2 = TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt(f9, f7, list2.size() - i, list2.size());
            DrawScope.m5294drawCircleVaOC9Bg$default(drawScope2, j2, drawScope2.mo405toPx0680j_4(Dp.m7522constructorimpl(2.5f)), Offset.m4486constructorimpl((Float.floatToRawIntBits(TelemetryGraph$lambda$284$lambda$283$lambda$282$yAt(f2, f3, ((Number) CollectionsKt.last(list2)).intValue())) & 4294967295L) | (Float.floatToRawIntBits(TelemetryGraph$lambda$284$lambda$283$lambda$282$xAt2) << 32)), 0.0f, null, null, 0, 120, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0086  */
    /* renamed from: StatCell-T042LqI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8382StatCellT042LqI(final java.lang.String r41, final java.lang.String r42, final long r43, com.icq.wd.ui.screens.DeckPalette r45, androidx.compose.ui.Modifier r46, androidx.compose.runtime.Composer r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        
    }

    private static final List<QuickSchemeTile> buildQuickSchemes() {
        QuickSchemeTile quickSchemeTile = new QuickSchemeTile("", "重复上次", "按上次成功方案注入", successColor, true, null);
        List<SchemeItem> schemeList = ModelsKt.getSchemeList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : schemeList) {
            if (!((SchemeItem) obj).isGongneng()) {
                arrayList.add(obj);
            }
        }
        List<SchemeItem> take = CollectionsKt.take(arrayList, 5);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(take, 10));
        for (SchemeItem schemeItem : take) {
            String obj2 = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(schemeItem.getName(), " ", (String) null, 2, (Object) null)).toString();
            String name = schemeItem.getName();
            String description = schemeItem.getDescription();
            arrayList2.add(new QuickSchemeTile(name, obj2, (StringsKt.isBlank(description) || Intrinsics.areEqual(description, obj2)) ? null : description, schemeItem.isDanger() ? dangerColor : goldColor, false, 16, null));
        }
        return CollectionsKt.plus((Collection) CollectionsKt.listOf(quickSchemeTile), (Iterable) arrayList2);
    }

    private static final void SchemeChip(final QuickSchemeTile quickSchemeTile, final DeckPalette deckPalette, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        int i3;
        int i4;
        Composer startRestartGroup = composer.startRestartGroup(-846405077);
        ComposerKt.sourceInformation(startRestartGroup, "C(SchemeChip)N(tile,palette,onClick)2053@87190L1776:HomeScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(quickSchemeTile) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(deckPalette) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-846405077, i2, -1, "com.icq.wd.ui.screens.SchemeChip (HomeScreen.kt:2052)");
            }
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(ClickableKt.m299clickableoSLSa3U$default(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(46.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), deckPalette.getInset(), null, 2, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(quickSchemeTile.getTint(), quickSchemeTile.getIsRepeat() ? 0.35f : 0.2f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.RoundedCornerShape(50)), false, null, null, null, function0, 15, null), Dp.m7522constructorimpl(13.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m820paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1421609335, "C2086@88285L39,2087@88333L627:HomeScreen.kt#5tn54d");
            if (quickSchemeTile.getIsRepeat()) {
                startRestartGroup.startReplaceGroup(1421594981);
                ComposerKt.sourceInformation(startRestartGroup, "2068@87716L182");
                i3 = 0;
                i4 = -553112988;
                IconKt.m2162Iconww6aTOc(RefreshKt.getRefresh(Icons.Filled.INSTANCE), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(14.0f)), quickSchemeTile.getTint(), startRestartGroup, 432, 0);
                composer2 = startRestartGroup;
                composer2.endReplaceGroup();
            } else {
                composer2 = startRestartGroup;
                i3 = 0;
                i4 = -553112988;
                composer2.startReplaceGroup(1421810121);
                ComposerKt.sourceInformation(composer2, "2075@87928L338");
                BoxKt.Box(BackgroundKt.background$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), RoundedCornerShapeKt.getCircleShape()), Brush.Companion.m4690radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(quickSchemeTile.getTint()), Color.m4729boximpl(Color.m4738copywmQWz5c$default(quickSchemeTile.getTint(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composer2, 0);
                composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, i3);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i3));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, i4, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer m4009constructorimpl2 = Updater.m4009constructorimpl(composer2);
            Updater.m4017setimpl(m4009constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -378539702, "C2088@88354L324:HomeScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(quickSchemeTile.getTitle(), null, new TextStyle(Color.m4738copywmQWz5c$default(deckPalette.getContent(), 0.92f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 1597440, 938);
            if (quickSchemeTile.getDesc() == null) {
                composer2.startReplaceGroup(-466206339);
            } else {
                composer2.startReplaceGroup(-378193743);
                ComposerKt.sourceInformation(composer2, "2099@88732L204");
                AppTextKt.m8326BasicTextRWo7tUw(quickSchemeTile.getDesc(), null, new TextStyle(deckPalette.getDim(), TextUnitKt.getSp(8), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 1597440, 938);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda61
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.SchemeChip$lambda$293(QuickSchemeTile.this, deckPalette, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0088  */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* renamed from: IconAction-FU0evQE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8376IconActionFU0evQE(final androidx.compose.ui.graphics.vector.ImageVector r23, final java.lang.String r24, final long r25, final com.icq.wd.ui.screens.DeckPalette r27, boolean r28, final kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.runtime.Composer r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        
    }

    private static final void ConsolePanel(final Backdrop backdrop, final DeckPalette deckPalette, final List<String> list, final String str, final Function1<? super String, Unit> function1, final List<InjectionHistory.Record> list2, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, Composer composer, final int i) {
        int i2;
        String str2;
        Function1<? super String, Unit> function12;
        List<InjectionHistory.Record> list3;
        Function0<Unit> function04;
        Function0<Unit> function05;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(204708591);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConsolePanel)N(backdrop,palette,lines,logFilterLevel,onFilterChange,records,onClearHistory,onCopyLogs,onClearLogs)2150@90092L33,2155@90236L32,2160@90411L8758,2152@90149L9020:HomeScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(backdrop) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(deckPalette) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changedInstance(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            str2 = str;
            i2 |= startRestartGroup.changed(str2) ? 2048 : 1024;
        } else {
            str2 = str;
        }
        if ((i & 24576) == 0) {
            function12 = function1;
            i2 |= startRestartGroup.changedInstance(function12) ? 16384 : 8192;
        } else {
            function12 = function1;
        }
        if ((196608 & i) == 0) {
            list3 = list2;
            i2 |= startRestartGroup.changedInstance(list3) ? 131072 : 65536;
        } else {
            list3 = list2;
        }
        if ((1572864 & i) == 0) {
            function04 = function0;
            i2 |= startRestartGroup.changedInstance(function04) ? 1048576 : 524288;
        } else {
            function04 = function0;
        }
        if ((12582912 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(function02) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            function05 = function03;
            i2 |= startRestartGroup.changedInstance(function05) ? 67108864 : 33554432;
        } else {
            function05 = function03;
        }
        if (!startRestartGroup.shouldExecute((38347923 & i2) != 38347922, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(204708591, i2, -1, "com.icq.wd.ui.screens.ConsolePanel (HomeScreen.kt:2149)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -843529008, "CC(remember):HomeScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableIntState mutableIntState = (MutableIntState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            long panel = deckPalette.getPanel();
            long shadow = deckPalette.getShadow();
            int i3 = i2;
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -843524401, "CC(remember):HomeScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Shape m8337leafGlassShapeYgX7TsA;
                        m8337leafGlassShapeYgX7TsA = GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(30.0f), Dp.m7522constructorimpl(12.0f));
                        return m8337leafGlassShapeYgX7TsA;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final String str3 = str2;
            final Function1<? super String, Unit> function13 = function12;
            final List<InjectionHistory.Record> list4 = list3;
            final Function0<Unit> function06 = function04;
            final Function0<Unit> function07 = function05;
            composer2 = startRestartGroup;
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue2, shadow, null, ComposableLambdaKt.rememberComposableLambda(-1688869567, true, new Function3() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.ConsolePanel$lambda$331(DeckPalette.this, function07, function02, list4, function06, mutableIntState, list, str3, function13, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), composer2, (i3 & 14) | 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.ConsolePanel$lambda$332(Backdrop.this, deckPalette, list, str, function1, list2, function0, function02, function03, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int ConsolePanel$lambda$297(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    static final Unit ConsolePanel$lambda$331(final DeckPalette deckPalette, Function0 function0, Function0 function02, final List list, Function0 function03, final MutableIntState mutableIntState, final List list2, final String str, final Function1 function1, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C2161@90421L8742:HomeScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1688869567, i, -1, "com.icq.wd.ui.screens.ConsolePanel.<anonymous> (HomeScreen.kt:2161)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -810548310, "C2162@90467L1745,2205@92226L176,2217@92609L6544,2212@92416L6737:HomeScreen.kt#5tn54d");
            Modifier m821paddingqDBjuR0 = PaddingKt.m821paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(10.0f), Dp.m7522constructorimpl(10.0f), Dp.m7522constructorimpl(10.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m821paddingqDBjuR0);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1380269564, "C2171@90868L12,2168@90726L329,2176@91072L38:HomeScreen.kt#5tn54d");
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"运行日志", "注入历史"});
            int ConsolePanel$lambda$297 = ConsolePanel$lambda$297(mutableIntState);
            long accent = deckPalette.getAccent();
            long content = deckPalette.getContent();
            Modifier m869width3ABfNKs = SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(176.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -1618040077, "CC(remember):HomeScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$303$lambda$302$lambda$301(MutableIntState.this, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            GlassDeckKt.m8336SegmentedControlwBJOh4Y(listOf, ConsolePanel$lambda$297, (Function1) rememberedValue, m869width3ABfNKs, accent, content, composer, 3462, 0);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            if (ConsolePanel$lambda$297(mutableIntState) == 0) {
                composer.startReplaceGroup(1380656567);
                ComposerKt.sourceInformation(composer, "2178@91163L277,2185@91461L39,2186@91521L278");
                m8376IconActionFU0evQE(DeleteSweepKt.getDeleteSweep(Icons.Filled.INSTANCE), "清空日志", warningColor, deckPalette, false, function0, composer, 432, 16);
                SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer, 6);
                m8376IconActionFU0evQE(ContentCopyKt.getContentCopy(Icons.Filled.INSTANCE), "复制日志", deckPalette.getAccent(), deckPalette, false, function02, composer, 48, 16);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1381323780);
                ComposerKt.sourceInformation(composer, "2194@91845L335");
                m8376IconActionFU0evQE(DeleteSweepKt.getDeleteSweep(Icons.Filled.INSTANCE), "清空历史", dangerColor, deckPalette, !list.isEmpty(), function03, composer, 432, 0);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(0.5f)), deckPalette.getHairline(), null, 2, null), composer, 0);
            CrossfadeKt.Crossfade(Integer.valueOf(ConsolePanel$lambda$297(mutableIntState)), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), AnimationSpecKt.tween$default(250, 0, null, 6, null), "consoleTab", ComposableLambdaKt.rememberComposableLambda(-2050839483, true, new Function3() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$329(list, deckPalette, list2, str, function1, ((Integer) obj).intValue(), (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 28080, 0);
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

    static final Unit ConsolePanel$lambda$331$lambda$330$lambda$303$lambda$302$lambda$301(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    static final Unit ConsolePanel$lambda$331$lambda$330$lambda$329(List list, final DeckPalette deckPalette, final List list2, String str, final Function1 function1, int i, Composer composer, int i2) {
        int i3;
        ComposerKt.sourceInformation(composer, "CN(current):HomeScreen.kt#5tn54d");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (composer.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2050839483, i3, -1, "com.icq.wd.ui.screens.ConsolePanel.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:2218)");
            }
            if (i == 0) {
                composer.startReplaceGroup(-649126095);
                ComposerKt.sourceInformation(composer, "2220@92718L2492");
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
                ComposerKt.sourceInformationMarkerStart(composer, -1121676157, "C2221@92776L757,2232@93577L49,2239@93959L1229,2233@93651L1537:HomeScreen.kt#5tn54d");
                Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(8.0f));
                Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(6.0f));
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
                ComposerKt.sourceInformationMarkerStart(composer, -162193229, "C2227@93144L24,2227@93091L77,2228@93254L26,2228@93197L83,2229@93366L26,2229@93309L83,2230@93480L27,2230@93421L86:HomeScreen.kt#5tn54d");
                boolean z = str == null;
                ComposerKt.sourceInformationMarkerStart(composer, -282325400, "CC(remember):HomeScreen.kt#9igjgp");
                boolean changed = composer.changed(function1);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda83
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$312$lambda$305$lambda$304(Function1.this);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LogFilterChip("全部", z, deckPalette, (Function0) rememberedValue, composer, 6);
                boolean areEqual = Intrinsics.areEqual(str, "INFO");
                ComposerKt.sourceInformationMarkerStart(composer, -282321878, "CC(remember):HomeScreen.kt#9igjgp");
                boolean changed2 = composer.changed(function1);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda84
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$312$lambda$307$lambda$306(Function1.this);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LogFilterChip("INFO", areEqual, deckPalette, (Function0) rememberedValue2, composer, 6);
                boolean areEqual2 = Intrinsics.areEqual(str, "WARN");
                ComposerKt.sourceInformationMarkerStart(composer, -282318294, "CC(remember):HomeScreen.kt#9igjgp");
                boolean changed3 = composer.changed(function1);
                Object rememberedValue3 = composer.rememberedValue();
                if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda85
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$312$lambda$309$lambda$308(Function1.this);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LogFilterChip("WARN", areEqual2, deckPalette, (Function0) rememberedValue3, composer, 6);
                boolean areEqual3 = Intrinsics.areEqual(str, "ERROR");
                ComposerKt.sourceInformationMarkerStart(composer, -282314645, "CC(remember):HomeScreen.kt#9igjgp");
                boolean changed4 = composer.changed(function1);
                Object rememberedValue4 = composer.rememberedValue();
                if (changed4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda86
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$312$lambda$311$lambda$310(Function1.this);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LogFilterChip("ERROR", areEqual3, deckPalette, (Function0) rememberedValue4, composer, 6);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 2042050149, "CC(remember):HomeScreen.kt#9igjgp");
                boolean changed5 = composer.changed(list2);
                Object rememberedValue5 = composer.rememberedValue();
                if (changed5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = CollectionsKt.reversed(CollectionsKt.takeLast(list2, 60));
                    composer.updateRememberedValue(rememberedValue5);
                }
                final List list3 = (List) rememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier m822paddingqDBjuR0$default = PaddingKt.m822paddingqDBjuR0$default(PaddingKt.m820paddingVpY3zN4$default(SizeKt.m852heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(200.0f), 1, null), Dp.m7522constructorimpl(14.0f), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m7522constructorimpl(12.0f), 7, null);
                ComposerKt.sourceInformationMarkerStart(composer, 2042063553, "CC(remember):HomeScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(list3) | composer.changed(deckPalette) | composer.changedInstance(list2);
                Object rememberedValue6 = composer.rememberedValue();
                if (changedInstance || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda87
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$318$lambda$317(list3, deckPalette, list2, (LazyListScope) obj);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(m822paddingqDBjuR0$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue6, composer, 6, 510);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-646527396);
                ComposerKt.sourceInformation(composer, "2264@95317L38,2271@95660L3461,2265@95376L3745");
                ComposerKt.sourceInformationMarkerStart(composer, 533332395, "CC(remember):HomeScreen.kt#9igjgp");
                boolean changed6 = composer.changed(list);
                Object rememberedValue7 = composer.rememberedValue();
                if (changed6 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = CollectionsKt.take(list, 40);
                    composer.updateRememberedValue(rememberedValue7);
                }
                final List list4 = (List) rememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier m822paddingqDBjuR0$default2 = PaddingKt.m822paddingqDBjuR0$default(PaddingKt.m820paddingVpY3zN4$default(SizeKt.m852heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(232.0f), 1, null), Dp.m7522constructorimpl(14.0f), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m7522constructorimpl(12.0f), 7, null);
                ComposerKt.sourceInformationMarkerStart(composer, 533346794, "CC(remember):HomeScreen.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(list4) | composer.changed(deckPalette);
                Object rememberedValue8 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda89
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$328$lambda$327(list4, deckPalette, (LazyListScope) obj);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(m822paddingqDBjuR0$default2, null, null, false, null, null, null, false, null, (Function1) rememberedValue8, composer, 6, 510);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$312$lambda$305$lambda$304(Function1 function1) {
        function1.invoke(null);
        return Unit.INSTANCE;
    }

    static final Unit ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$312$lambda$307$lambda$306(Function1 function1) {
        function1.invoke("INFO");
        return Unit.INSTANCE;
    }

    static final Unit ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$312$lambda$309$lambda$308(Function1 function1) {
        function1.invoke("WARN");
        return Unit.INSTANCE;
    }

    static final Unit ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$312$lambda$311$lambda$310(Function1 function1) {
        function1.invoke("ERROR");
        return Unit.INSTANCE;
    }

    static final Unit ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$318$lambda$317(final List list, final DeckPalette deckPalette, final List list2, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (list.isEmpty()) {
            LazyListScope.item$default(LazyColumn, "log-empty", null, ComposableLambdaKt.composableLambdaInstance(-2044219228, true, new Function3() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$318$lambda$317$lambda$314(DeckPalette.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 2, null);
        } else {
            LazyListScope.items$default(LazyColumn, list.size(), new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Object valueOf;
                    List list3 = list2;
                    valueOf = Integer.valueOf((list3.size() - 1) - ((Integer) obj).intValue());
                    return valueOf;
                }
            }, null, ComposableLambdaKt.composableLambdaInstance(4765522, true, new Function4() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$318$lambda$317$lambda$316(list, deckPalette, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 4, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$318$lambda$317$lambda$314(DeckPalette deckPalette, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C2241@94077L28:HomeScreen.kt#5tn54d");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2044219228, i, -1, "com.icq.wd.ui.screens.ConsolePanel.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:2241)");
            }
            EmptyHint("暂无日志输出", deckPalette, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$319$lambda$318$lambda$317$lambda$316(List list, DeckPalette deckPalette, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        long m4738copywmQWz5c$default;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation(composer, "CN(index)2254@94890L208:HomeScreen.kt#5tn54d");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.changed(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 145) != 144, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(4765522, i3, -1, "com.icq.wd.ui.screens.ConsolePanel.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:2247)");
            }
            String str = (String) list.get(i);
            String str2 = str;
            if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "[ERROR]", false, 2, (Object) null)) {
                m4738copywmQWz5c$default = dangerColor;
            } else if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "[WARN]", false, 2, (Object) null)) {
                m4738copywmQWz5c$default = warningColor;
            } else {
                m4738copywmQWz5c$default = StringsKt.contains$default((CharSequence) str2, (CharSequence) "成功", false, 2, (Object) null) ? successColor : Color.m4738copywmQWz5c$default(deckPalette.getContent(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null);
            }
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(m4738copywmQWz5c$default, TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(14), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$328$lambda$327(final List list, final DeckPalette deckPalette, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (list.isEmpty()) {
            LazyListScope.item$default(LazyColumn, "history-empty", null, ComposableLambdaKt.composableLambdaInstance(1024428017, true, new Function3() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$328$lambda$327$lambda$321(DeckPalette.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 2, null);
        } else {
            LazyListScope.items$default(LazyColumn, list.size(), new Function1() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$328$lambda$327$lambda$322(list, ((Integer) obj).intValue());
                }
            }, null, ComposableLambdaKt.composableLambdaInstance(-279773921, true, new Function4() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return HomeScreenKt.ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$328$lambda$327$lambda$326(list, deckPalette, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 4, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$328$lambda$327$lambda$321(DeckPalette deckPalette, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C2273@95776L29:HomeScreen.kt#5tn54d");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1024428017, i, -1, "com.icq.wd.ui.screens.ConsolePanel.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:2273)");
            }
            EmptyHint("还没有注入记录", deckPalette, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Object ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$328$lambda$327$lambda$322(List list, int i) {
        return ((InjectionHistory.Record) list.get(i)).getTimestamp() + "-" + i;
    }

    static final Unit ConsolePanel$lambda$331$lambda$330$lambda$329$lambda$328$lambda$327$lambda$326(List list, DeckPalette deckPalette, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation(composer, "CN(index)2280@96172L2871:HomeScreen.kt#5tn54d");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.changed(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 145) != 144, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-279773921, i3, -1, "com.icq.wd.ui.screens.ConsolePanel.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:2279)");
            }
            InjectionHistory.Record record = (InjectionHistory.Record) list.get(i);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1248561326, "C2281@96217L2322:HomeScreen.kt#5tn54d");
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(5.0f), 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m820paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1068623063, "C2288@96670L1448,2310@98159L39,2311@98239L262:HomeScreen.kt#5tn54d");
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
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
            Updater.m4017setimpl(m4009constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1238965048, "C2292@96930L368,2298@97343L39,2299@97427L649:HomeScreen.kt#5tn54d");
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), RoundedCornerShapeKt.getCircleShape()), record.getSuccess() ? successColor : dangerColor, null, 2, null), composer, 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer, 6);
            AppTextKt.m8326BasicTextRWo7tUw(record.getDisplayName(), null, new TextStyle(Color.m4738copywmQWz5c$default(deckPalette.getContent(), record.getSuccess() ? 0.72f : 0.45f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 1597440, 938);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer, 6);
            String format = historyTimeFormat.format(new Date(record.getTimestamp()));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            AppTextKt.m8326BasicTextRWo7tUw(format, null, new TextStyle(Color.m4738copywmQWz5c$default(deckPalette.getContent(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (i >= list.size() - 1) {
                composer.startReplaceGroup(-1344096135);
            } else {
                composer.startReplaceGroup(-1246258771);
                ComposerKt.sourceInformation(composer, "2317@98655L316");
                BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(0.5f)), deckPalette.getHairline(), null, 2, null), composer, 0);
            }
            composer.endReplaceGroup();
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

    private static final void LogFilterChip(final String str, final boolean z, final DeckPalette deckPalette, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        DeckPalette deckPalette2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(352327623);
        ComposerKt.sourceInformation(startRestartGroup, "C(LogFilterChip)N(label,selected,palette,onClick)2342@99335L598:HomeScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            deckPalette2 = deckPalette;
            i2 |= startRestartGroup.changed(deckPalette2) ? 256 : 128;
        } else {
            deckPalette2 = deckPalette;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(352327623, i2, -1, "com.icq.wd.ui.screens.LogFilterChip (HomeScreen.kt:2341)");
            }
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(ClickableKt.m299clickableoSLSa3U$default(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(30.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), z ? Color.m4738copywmQWz5c$default(deckPalette2.getAccent(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null) : deckPalette2.getInset(), null, 2, null), false, null, null, null, function0, 15, null), Dp.m7522constructorimpl(10.0f), 0.0f, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m820paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -461537159, "C2351@99674L253:HomeScreen.kt#5tn54d");
            long accent = z ? deckPalette2.getAccent() : deckPalette2.getDim();
            long sp = TextUnitKt.getSp(9.5d);
            FontWeight.Companion companion = FontWeight.INSTANCE;
            composer2 = startRestartGroup;
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(accent, sp, z ? companion.getBold() : companion.getNormal(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, i2 & 14, 1018);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.LogFilterChip$lambda$334(str, z, deckPalette, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void EmptyHint(final String str, final DeckPalette deckPalette, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1566716571);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyHint)N(text,palette)2364@100013L245:HomeScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(deckPalette) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1566716571, i2, -1, "com.icq.wd.ui.screens.EmptyHint (HomeScreen.kt:2363)");
            }
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(26.0f), 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m820paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1613736076, "C2370@100174L78:HomeScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(Color.m4738copywmQWz5c$default(deckPalette.getContent(), 0.35f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, i2 & 14, 1018);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.HomeScreenKt$$ExternalSyntheticLambda48
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.EmptyHint$lambda$336(str, deckPalette, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String toLocaleString(int i) {
        return new Regex("^(-?)\\d{1,3}(?=(\\d{3})+(?!\\d))").replaceFirst(String.valueOf(i), "$1,");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long startOfToday() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long startOfWeek() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(7, calendar.getFirstDayOfWeek());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    private static final float HomeScreen$lambda$2(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final LicenseSnapshot HomeScreen$lambda$99(State<LicenseSnapshot> state) {
        return state.getValue();
    }

    private static final float HomeScreen$lambda$104(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float HomeScreen$lambda$230$lambda$188$lambda$131$lambda$130$lambda$129$lambda$128$lambda$124(State<Float> state) {
        return state.getValue().floatValue();
    }

    static final Unit HomeScreen$lambda$230$lambda$229$lambda$228$lambda$215$lambda$214(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(16.0f)), drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(32.0f)), true, false, 8, null);
        return Unit.INSTANCE;
    }

    private static final float StatusDot_DxzAY5Q$lambda$241(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float HeroOrb_egy_3UM$lambda$245(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float HeroOrb_egy_3UM$lambda$246(State<Float> state) {
        return state.getValue().floatValue();
    }
}
