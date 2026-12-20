package com.icq.wd.service;

import android.app.WallpaperManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.widget.Toast;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AdjustKt;
import androidx.compose.material.icons.filled.BoltKt;
import androidx.compose.material.icons.filled.BuildKt;
import androidx.compose.material.icons.filled.ChevronRightKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.CropSquareKt;
import androidx.compose.material.icons.filled.HomeKt;
import androidx.compose.material.icons.filled.MinimizeKt;
import androidx.compose.material.icons.filled.MusicNoteKt;
import androidx.compose.material.icons.filled.SecurityKt;
import androidx.compose.material.icons.filled.VolumeUpKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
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
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.profileinstaller.ProfileVerifier;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.backdrops.LayerBackdrop;
import com.kyant.backdrop.backdrops.LayerBackdropKt;
import com.kyant.backdrop.backdrops.LayerBackdropModifierKt;
import com.kyant.backdrop.effects.BlurKt;
import com.kyant.backdrop.effects.LensKt;
import com.kyant.shapes.RoundedRectangle;
import com.icq.wd.R;
import com.icq.wd.components.AppTextKt;
import com.icq.wd.components.AvatarFrameKt;
import com.icq.wd.components.AvatarFrameStyle;
import com.icq.wd.components.LiquidSwitchKt;
import com.icq.wd.data.InjectionHistory;
import com.icq.wd.ui.theme.Gold;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FloatingPanelUi.kt */
@Metadata(d1 = {"\u0000¬\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\u000f\u0010\f\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0002\u0010\r\u001a\u001e\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\u001a\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0001¢\u0006\u0002\u0010\u0017\u001a\u001d\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010\u001b\u001a\r\u0010\u001c\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u001d\u001a\u0015\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010\u001f\u001a1\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020&H\u0003¢\u0006\u0004\b'\u0010(\u001a\r\u0010)\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u001d\u001a\r\u0010*\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u001d\u001a+\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\"2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f00H\u0003¢\u0006\u0002\u00101\u001a)\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u0002072\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u000f09H\u0003¢\u0006\u0002\u0010:\u001a%\u0010;\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010<\u001a\u00020=2\u0006\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010>\u001a7\u0010?\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020CH\u0003¢\u0006\u0004\bE\u0010F\u001ae\u0010G\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020=2\u0006\u0010@\u001a\u00020\"2\u0006\u0010H\u001a\u00020\"2\u0006\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020C2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\b\b\u0002\u0010%\u001a\u00020&2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000f09H\u0003¢\u0006\u0004\bL\u0010M\u001a\u0018\u0010N\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\"H\u0002\u001a \u0010P\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010Q\u001a\u00020CH\u0002\u001aS\u0010R\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020=2\b\b\u0002\u0010S\u001a\u00020T2\b\b\u0002\u0010$\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020&2\u001c\u0010U\u001a\u0018\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020\u000f09¢\u0006\u0002\bW¢\u0006\u0002\bXH\u0001¢\u0006\u0004\bY\u0010Z\u001a'\u0010[\u001a\u00020\u000f2\u0006\u0010\\\u001a\u00020\"2\u0006\u0010@\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\u0010]\u001aE\u0010^\u001a\u00020\u000f2\u0006\u0010_\u001a\u00020\"2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010`\u001a\u00020T2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f00H\u0001¢\u0006\u0004\ba\u0010b\u001a9\u0010c\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020=2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020&H\u0001¢\u0006\u0004\bd\u0010e\u001a3\u0010f\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-2\u0006\u0010$\u001a\u00020\u00012\b\b\u0002\u0010g\u001a\u00020T2\b\b\u0002\u0010h\u001a\u00020iH\u0001¢\u0006\u0004\bj\u0010k\u001a=\u0010l\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\"2\u0006\u0010H\u001a\u00020\"2\u0006\u0010,\u001a\u00020-2\u0006\u0010$\u001a\u00020\u00012\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f00H\u0001¢\u0006\u0004\bm\u0010n\u001a\u001f\u0010o\u001a\u00020\u000f2\u0006\u0010p\u001a\u00020\u00012\u0006\u0010q\u001a\u00020CH\u0001¢\u0006\u0004\br\u0010s\u001a\u0015\u0010t\u001a\u00020\u000f2\u0006\u0010_\u001a\u00020\"H\u0001¢\u0006\u0002\u0010u\u001a;\u0010v\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020C2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010<\u001a\u00020=2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000f09H\u0001¢\u0006\u0004\bw\u0010x\u001a\u0010\u0010{\u001a\u00020\"2\u0006\u0010#\u001a\u000207H\u0000\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020403X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010y\u001a\u00020zX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006|²\u0006\n\u0010}\u001a\u000207X\u008a\u008e\u0002²\u0006\n\u0010~\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u007f\u001a\u00020CX\u008a\u0084\u0002²\u0006\u000b\u0010\u0080\u0001\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u007f\u001a\u00020CX\u008a\u0084\u0002²\u0006\u000b\u0010\u0081\u0001\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"accent", "Landroidx/compose/ui/graphics/Color;", "J", "successC", "dangerC", "warningC", "goldC", "bronzeC", "loadWallpaperBitmap", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "rememberWallpaperBitmap", "(Landroidx/compose/runtime/Composer;I)Landroid/graphics/Bitmap;", "drawPanelGlass", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "wallpaper", "cornerRadiusDp", "", "PanelRoot", "host", "Lcom/icq/wd/service/FloatingPanelView;", "(Lcom/icq/wd/service/FloatingPanelView;Landroidx/compose/runtime/Composer;I)V", "PanelTopBar", "live", "Lcom/icq/wd/service/PanelLive;", "(Lcom/icq/wd/service/FloatingPanelView;Lcom/icq/wd/service/PanelLive;Landroidx/compose/runtime/Composer;I)V", "BrandTile", "(Landroidx/compose/runtime/Composer;I)V", "VitalsStrip", "(Lcom/icq/wd/service/PanelLive;Landroidx/compose/runtime/Composer;I)V", "VitalCell", "label", "", "value", "tint", "modifier", "Landroidx/compose/ui/Modifier;", "VitalCell-cf5BqRc", "(Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "VitalDivider", "DragDots", "HeaderIconBtn", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "contentDesc", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "dockItems", "", "Lcom/icq/wd/service/DockItem;", "DockBar", "current", "", "onSelect", "Lkotlin/Function1;", "(ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "DashboardPage", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "(Lcom/icq/wd/service/FloatingPanelView;Lcom/kyant/backdrop/Backdrop;Lcom/icq/wd/service/PanelLive;Landroidx/compose/runtime/Composer;I)V", "TimelineItem", "title", "time", "showLine", "", TtmlNode.BOLD, "TimelineItem-cf5BqRc", "(Ljava/lang/String;Ljava/lang/String;JZZLandroidx/compose/runtime/Composer;I)V", "QuickToggleTile", "sub", "stateText", "checked", "onToggle", "QuickToggleTile-Ccamzx0", "(Lcom/kyant/backdrop/Backdrop;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJLandroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "panelToast", NotificationCompat.CATEGORY_MESSAGE, "toggleVolumeKey", FloatingBallService.EXTRA_ENABLED, "GlassPanel", "radius", "Landroidx/compose/ui/unit/Dp;", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "GlassPanel-Ou1YvPQ", "(Lcom/kyant/backdrop/Backdrop;FJLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SectionHeader", "index", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "GoldCtaButton", "text", "height", "GoldCtaButton-hGBTI10", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "MetricTile", "MetricTile-uDo3WH8", "(Lcom/kyant/backdrop/Backdrop;Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "IconTile", "size", "shape", "Landroidx/compose/ui/graphics/Shape;", "IconTile-BazWgJc", "(Landroidx/compose/ui/graphics/vector/ImageVector;JFLandroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;II)V", "ActionLineRow", "ActionLineRow-ww6aTOc", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "StatusDot", TtmlNode.ATTR_TTS_COLOR, "pulsing", "StatusDot-Iv8Zu3U", "(JZLandroidx/compose/runtime/Composer;I)V", "EmptyHint", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "LiquidSwitchLocal", "LiquidSwitchLocal-3IgeMak", "(ZJLcom/kyant/backdrop/Backdrop;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "displayTimeFmt", "Ljava/text/SimpleDateFormat;", "formatCount", "app", "tab", TtmlNode.TAG_P, "pressed", "scale", "a"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FloatingPanelUiKt {
    public static final long accent = Gold.INSTANCE.m8422getGold0d7_KjU();
    public static final long successC = Gold.INSTANCE.m8436getSuccess0d7_KjU();
    public static final long dangerC = Gold.INSTANCE.m8418getDanger0d7_KjU();
    public static final long warningC = Gold.INSTANCE.m8443getWarning0d7_KjU();
    private static final long goldC = Gold.INSTANCE.m8423getGoldBright0d7_KjU();
    private static final long bronzeC = Gold.INSTANCE.m8417getBronze0d7_KjU();
    private static final List<DockItem> dockItems = CollectionsKt.listOf((Object[]) new DockItem[]{new DockItem(HomeKt.getHome(Icons.Filled.INSTANCE), "总览"), new DockItem(BoltKt.getBolt(Icons.Filled.INSTANCE), "注入"), new DockItem(AdjustKt.getAdjust(Icons.Filled.INSTANCE), "自瞄"), new DockItem(BuildKt.getBuild(Icons.Filled.INSTANCE), "工具"), new DockItem(MusicNoteKt.getMusicNote(Icons.Filled.INSTANCE), "音乐")});
    private static final SimpleDateFormat displayTimeFmt = new SimpleDateFormat("MM/dd HH:mm", Locale.getDefault());

    static final Unit ActionLineRow_ww6aTOc$lambda$125(String str, String str2, ImageVector imageVector, long j, Function0 function0, int i, Composer composer, int i2) {
        m8348ActionLineRowww6aTOc(str, str2, imageVector, j, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit BrandTile$lambda$34(int i, Composer composer, int i2) {
        BrandTile(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DashboardPage$lambda$86(FloatingPanelView floatingPanelView, Backdrop backdrop, PanelLive panelLive, int i, Composer composer, int i2) {
        DashboardPage(floatingPanelView, backdrop, panelLive, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DockBar$lambda$56(int i, Function1 function1, int i2, Composer composer, int i3) {
        DockBar(i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit DragDots$lambda$42(int i, Composer composer, int i2) {
        DragDots(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit EmptyHint$lambda$129(String str, int i, Composer composer, int i2) {
        EmptyHint(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit GlassPanel_Ou1YvPQ$lambda$107(Backdrop backdrop, float f, long j, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        m8349GlassPanelOu1YvPQ(backdrop, f, j, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit GoldCtaButton_hGBTI10$lambda$115(String str, String str2, Modifier modifier, float f, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8350GoldCtaButtonhGBTI10(str, str2, modifier, f, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit HeaderIconBtn$lambda$45(ImageVector imageVector, String str, Function0 function0, int i, Composer composer, int i2) {
        HeaderIconBtn(imageVector, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit IconTile_BazWgJc$lambda$120(ImageVector imageVector, long j, float f, Shape shape, int i, int i2, Composer composer, int i3) {
        m8351IconTileBazWgJc(imageVector, j, f, shape, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit LiquidSwitchLocal_3IgeMak$lambda$130(boolean z, long j, Backdrop backdrop, Function1 function1, int i, Composer composer, int i2) {
        m8352LiquidSwitchLocal3IgeMak(z, j, backdrop, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MetricTile_uDo3WH8$lambda$118(Backdrop backdrop, String str, String str2, long j, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m8353MetricTileuDo3WH8(backdrop, str, str2, j, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PanelRoot$lambda$21(FloatingPanelView floatingPanelView, int i, Composer composer, int i2) {
        PanelRoot(floatingPanelView, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PanelTopBar$lambda$32(FloatingPanelView floatingPanelView, PanelLive panelLive, int i, Composer composer, int i2) {
        PanelTopBar(floatingPanelView, panelLive, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit QuickToggleTile_Ccamzx0$lambda$95(Backdrop backdrop, String str, String str2, String str3, boolean z, long j, ImageVector imageVector, Modifier modifier, Function1 function1, int i, int i2, Composer composer, int i3) {
        m8354QuickToggleTileCcamzx0(backdrop, str, str2, str3, z, j, imageVector, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SectionHeader$lambda$109(String str, String str2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        SectionHeader(str, str2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit StatusDot_Iv8Zu3U$lambda$127(long j, boolean z, int i, Composer composer, int i2) {
        m8355StatusDotIv8Zu3U(j, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimelineItem_cf5BqRc$lambda$90(String str, String str2, long j, boolean z, boolean z2, int i, Composer composer, int i2) {
        m8356TimelineItemcf5BqRc(str, str2, j, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit VitalCell_cf5BqRc$lambda$38(String str, String str2, long j, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m8357VitalCellcf5BqRc(str, str2, j, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit VitalDivider$lambda$39(int i, Composer composer, int i2) {
        VitalDivider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit VitalsStrip$lambda$36(PanelLive panelLive, int i, Composer composer, int i2) {
        VitalsStrip(panelLive, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final Bitmap loadWallpaperBitmap(Context context) {
        Drawable peekDrawable;
        try {
            peekDrawable = WallpaperManager.getInstance(context).peekDrawable();
        } catch (Exception unused) {
        }
        if (peekDrawable == null) {
            return null;
        }
        int intrinsicWidth = peekDrawable.getIntrinsicWidth();
        int intrinsicHeight = peekDrawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = peekDrawable.getBounds().width();
            intrinsicHeight = peekDrawable.getBounds().height();
        }
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            float min = Math.min(1.0f, 2048.0f / Math.max(intrinsicWidth, intrinsicHeight));
            int coerceAtLeast = RangesKt.coerceAtLeast((int) (intrinsicWidth * min), 1);
            int coerceAtLeast2 = RangesKt.coerceAtLeast((int) (intrinsicHeight * min), 1);
            Bitmap createBitmap = Bitmap.createBitmap(coerceAtLeast, coerceAtLeast2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(createBitmap);
            peekDrawable.setBounds(0, 0, coerceAtLeast, coerceAtLeast2);
            peekDrawable.draw(canvas);
            return createBitmap;
        }
        return null;
    }

    private static final Bitmap rememberWallpaperBitmap(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 1213640844, "C(rememberWallpaperBitmap)248@10841L7,249@10860L50:FloatingPanelUi.kt#fkiab5");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1213640844, i, -1, "com.icq.wd.service.rememberWallpaperBitmap (FloatingPanelUi.kt:247)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) consume;
        ComposerKt.sourceInformationMarkerStart(composer, -1922249282, "CC(remember):FloatingPanelUi.kt#9igjgp");
        boolean changed = composer.changed(context);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = loadWallpaperBitmap(context);
            composer.updateRememberedValue(rememberedValue);
        }
        Bitmap bitmap = (Bitmap) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return bitmap;
    }

    private static final void drawPanelGlass(DrawScope drawScope, Bitmap bitmap, float f) {
        if (bitmap != null) {
            float max = Math.max(Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() >> 32)) / bitmap.getWidth(), Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() & 4294967295L)) / bitmap.getHeight());
            float width = bitmap.getWidth() * max;
            float height = bitmap.getHeight() * max;
            DrawScope.m5296drawImageAZ2fEMs$default(drawScope, AndroidImageBitmap_androidKt.asImageBitmap(bitmap), 0L, 0L, IntOffset.m7644constructorimpl((((int) ((Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() & 4294967295L)) - height) / 2.0f)) & 4294967295L) | (((int) ((Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() >> 32)) - width) / 2.0f)) << 32)), IntSize.m7688constructorimpl((((int) height) & 4294967295L) | (((int) width) << 32)), 0.0f, null, null, 0, 0, 998, null);
        }
        DrawScope.m5307drawRectnJ9OG0$default(drawScope, ColorKt.Color(bitmap != null ? 3289254661L : 4061006597L), 0L, 0L, 0.0f, null, null, 0, 126, null);
        DrawScope.m5306drawRectAsUm42w$default(drawScope, Brush.Companion.m4690radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(accent, 0.2f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() >> 32)) * 0.92f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L)), Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() >> 32)) * 0.95f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        DrawScope.m5306drawRectAsUm42w$default(drawScope, Brush.Companion.m4690radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(bronzeC, 0.16f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() >> 32)) * 0.05f) << 32)), Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() >> 32)) * 1.05f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        float min = Math.min(drawScope.mo405toPx0680j_4(Dp.m7522constructorimpl(f)), Math.min(Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() & 4294967295L))) / 2.0f);
        float f2 = drawScope.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f));
        long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(goldC, 0.2f, 0.0f, 0.0f, 0.0f, 14, null);
        long m4486constructorimpl = Offset.m4486constructorimpl((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L));
        float f3 = f2 * 2.0f;
        DrawScope.m5309drawRoundRectuAw5IA$default(drawScope, m4738copywmQWz5c$default, m4486constructorimpl, Size.m4554constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() & 4294967295L)) - f3) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() >> 32)) - f3) << 32)), CornerRadius.m4448constructorimpl((Float.floatToRawIntBits(min) << 32) | (Float.floatToRawIntBits(min) & 4294967295L)), new Stroke(drawScope.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0.0f, 0, 0, null, 30, null), 0.0f, null, 0, 224, null);
    }

    public static final void PanelRoot(final FloatingPanelView host, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(host, "host");
        Composer startRestartGroup = composer.startRestartGroup(-250512192);
        ComposerKt.sourceInformation(startRestartGroup, "C(PanelRoot)N(host)297@12618L7,298@12645L23,299@12684L24,300@12724L33,301@12775L21,302@12817L25,305@12913L110,309@13050L28,309@13029L49,310@13103L22,310@13083L42,312@13131L1609:FloatingPanelUi.kt#fkiab5");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(host) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-250512192, i2, -1, "com.icq.wd.service.PanelRoot (FloatingPanelUi.kt:296)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            final LayerBackdrop rememberLayerBackdrop = LayerBackdropKt.rememberLayerBackdrop(null, null, startRestartGroup, 0, 3);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -224042824, "CC(remember):FloatingPanelUi.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new PanelLive();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final PanelLive panelLive = (PanelLive) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -224041535, "CC(remember):FloatingPanelUi.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotIntStateKt.mutableIntStateOf(0);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableIntState mutableIntState = (MutableIntState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ScrollState rememberScrollState = ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1);
            final Bitmap rememberWallpaperBitmap = rememberWallpaperBitmap(startRestartGroup, 0);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int i3 = displayMetrics.heightPixels;
            int i4 = displayMetrics.widthPixels;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -224035410, "CC(remember):FloatingPanelUi.kt#9igjgp");
            boolean changed = startRestartGroup.changed(i4) | startRestartGroup.changed(i3);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = Dp.m7520boximpl(Dp.m7522constructorimpl(Math.min((displayMetrics.heightPixels / displayMetrics.density) * 0.55f, 520.0f)));
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            float m7536unboximpl = ((Dp) rememberedValue3).m7536unboximpl();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -224031108, "CC(remember):FloatingPanelUi.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(context) | startRestartGroup.changedInstance(host);
            FloatingPanelUiKt$PanelRoot$1$1 rememberedValue4 = (FloatingPanelUiKt$PanelRoot$1$1) startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new FloatingPanelUiKt$PanelRoot$1$1(panelLive, context, host, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation, ? extends Object>) rememberedValue4, startRestartGroup, 6);
            Integer valueOf = Integer.valueOf(PanelRoot$lambda$4(mutableIntState));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -224029418, "CC(remember):FloatingPanelUi.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(rememberScrollState);
            FloatingPanelUiKt$PanelRoot$2$1 rememberedValue5 = (FloatingPanelUiKt$PanelRoot$2$1) startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new FloatingPanelUiKt$PanelRoot$2$1(rememberScrollState, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation, ? extends Object>) rememberedValue5, startRestartGroup, 0);
            Modifier clip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1126RoundedCornerShape0680j_4(Dp.m7522constructorimpl(28.0f)));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            int i5 = i2;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, clip);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 381192381, "C321@13392L34,317@13246L194,323@13453L1277:FloatingPanelUi.kt#fkiab5");
            Modifier layerBackdrop = LayerBackdropModifierKt.layerBackdrop(boxScopeInstance.matchParentSize(Modifier.INSTANCE), rememberLayerBackdrop);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1813415068, "CC(remember):FloatingPanelUi.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(rememberWallpaperBitmap);
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FloatingPanelUiKt.PanelRoot$lambda$20$lambda$10$lambda$9(rememberWallpaperBitmap, (DrawScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BoxKt.Box(DrawModifierKt.drawBehind(layerBackdrop, (Function1) rememberedValue6), startRestartGroup, 0);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1551695074, "C324@13503L23,325@13543L1131,349@14704L12,349@14691L25:FloatingPanelUi.kt#fkiab5");
            PanelTopBar(host, panelLive, startRestartGroup, (i5 & 14) | 48);
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.m852heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, m7536unboximpl, 1, null), rememberScrollState, false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, verticalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2114148316, "C333@13860L293,339@14236L420,331@13759L897:FloatingPanelUi.kt#fkiab5");
            int PanelRoot$lambda$4 = PanelRoot$lambda$4(mutableIntState);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Integer valueOf2 = Integer.valueOf(PanelRoot$lambda$4);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -206743037, "CC(remember):FloatingPanelUi.kt#9igjgp");
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function1() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FloatingPanelUiKt.PanelRoot$lambda$20$lambda$19$lambda$16$lambda$14$lambda$13((AnimatedContentTransitionScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            AnimatedContentKt.AnimatedContent(valueOf2, fillMaxWidth$default2, (Function1) rememberedValue7, null, null, null, ComposableLambdaKt.rememberComposableLambda(-385633036, true, new Function4() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return FloatingPanelUiKt.PanelRoot$lambda$20$lambda$19$lambda$16$lambda$15(host, rememberLayerBackdrop, panelLive, (AnimatedContentScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 1573296, 56);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int PanelRoot$lambda$42 = PanelRoot$lambda$4(mutableIntState);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1435565232, "CC(remember):FloatingPanelUi.kt#9igjgp");
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function1() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FloatingPanelUiKt.PanelRoot$lambda$20$lambda$19$lambda$18$lambda$17(mutableIntState, ((Integer) obj).intValue());
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            DockBar(PanelRoot$lambda$42, (Function1) rememberedValue8, startRestartGroup, 48);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingPanelUiKt.PanelRoot$lambda$21(host, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int PanelRoot$lambda$4(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    static final Unit PanelRoot$lambda$20$lambda$10$lambda$9(Bitmap bitmap, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        drawPanelGlass(drawBehind, bitmap, 27.0f);
        return Unit.INSTANCE;
    }

    static final ContentTransform PanelRoot$lambda$20$lambda$19$lambda$16$lambda$14$lambda$13(AnimatedContentTransitionScope AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInVertically(AnimationSpecKt.tween$default(280, 0, EasingKt.getFastOutSlowInEasing(), 2, null), new Function1() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(FloatingPanelUiKt.PanelRoot$lambda$20$lambda$19$lambda$16$lambda$14$lambda$13$lambda$11(((Integer) obj).intValue()));
            }
        }).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(PsExtractor.VIDEO_STREAM_MASK, 0, null, 6, null), 0.0f, 2, null)), EnterExitTransitionKt.slideOutVertically(AnimationSpecKt.tween$default(150, 0, null, 6, null), new Function1() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(FloatingPanelUiKt.PanelRoot$lambda$20$lambda$19$lambda$16$lambda$14$lambda$13$lambda$12(((Integer) obj).intValue()));
            }
        }).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 0, null, 6, null), 0.0f, 2, null)));
    }

    static final int PanelRoot$lambda$20$lambda$19$lambda$16$lambda$14$lambda$13$lambda$11(int i) {
        return i / 5;
    }

    static final int PanelRoot$lambda$20$lambda$19$lambda$16$lambda$14$lambda$13$lambda$12(int i) {
        return (-i) / 8;
    }

    static final Unit PanelRoot$lambda$20$lambda$19$lambda$16$lambda$15(FloatingPanelView floatingPanelView, LayerBackdrop layerBackdrop, PanelLive panelLive, AnimatedContentScope AnimatedContent, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        ComposerKt.sourceInformation(composer, "CN(current):FloatingPanelUi.kt#fkiab5");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-385633036, i2, -1, "com.icq.wd.service.PanelRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FloatingPanelUi.kt:340)");
        }
        if (i == 0) {
            composer.startReplaceGroup(-1226157321);
            ComposerKt.sourceInformation(composer, "341@14323L35");
            DashboardPage(floatingPanelView, layerBackdrop, panelLive, composer, RendererCapabilities.DECODER_SUPPORT_MASK);
            composer.endReplaceGroup();
        } else if (i == 1) {
            composer.startReplaceGroup(-1226155122);
            ComposerKt.sourceInformation(composer, "342@14392L26");
            FloatingPanelPagesKt.InjectPage(floatingPanelView, layerBackdrop, composer, 0);
            composer.endReplaceGroup();
        } else if (i == 2) {
            composer.startReplaceGroup(-1226153205);
            ComposerKt.sourceInformation(composer, "343@14452L23");
            FloatingPanelPagesKt.AimPage(floatingPanelView, layerBackdrop, composer, 0);
            composer.endReplaceGroup();
        } else if (i == 3) {
            composer.startReplaceGroup(-1226151373);
            ComposerKt.sourceInformation(composer, "344@14509L31");
            FloatingPanelPagesKt.ToolsPage(floatingPanelView, layerBackdrop, panelLive, composer, RendererCapabilities.DECODER_SUPPORT_MASK);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1226149197);
            ComposerKt.sourceInformation(composer, "345@14577L31");
            FloatingPanelMusicKt.MusicPage(floatingPanelView, layerBackdrop, panelLive, composer, RendererCapabilities.DECODER_SUPPORT_MASK);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit PanelRoot$lambda$20$lambda$19$lambda$18$lambda$17(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    private static final void PanelTopBar(final FloatingPanelView floatingPanelView, PanelLive panelLive, Composer composer, final int i) {
        int i2;
        final PanelLive panelLive2;
        String str = "11.0";
        Composer startRestartGroup = composer.startRestartGroup(1610180640);
        ComposerKt.sourceInformation(startRestartGroup, "C(PanelTopBar)N(host,live)358@14938L7,359@14964L215,367@15185L1932:FloatingPanelUi.kt#fkiab5");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(floatingPanelView) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(panelLive) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            panelLive2 = panelLive;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1610180640, i2, -1, "com.icq.wd.service.PanelTopBar (FloatingPanelUi.kt:357)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1195373079, "CC(remember):FloatingPanelUi.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                try {
                    String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                    if (str2 != null) {
                        str = str2;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                startRestartGroup.updateRememberedValue(str);
                rememberedValue = str;
            }
            String str3 = (String) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1679167043, "C371@15332L416,368@15227L1858,411@17094L17:FloatingPanelUi.kt#fkiab5");
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 915666538, "CC(remember):FloatingPanelUi.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(floatingPanelView);
            FloatingPanelUiKt$PanelTopBar$1$1$1 rememberedValue2 = (FloatingPanelUiKt$PanelTopBar$1$1$1) startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new FloatingPanelUiKt$PanelTopBar$1$1$1(floatingPanelView);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier m821paddingqDBjuR0 = PaddingKt.m821paddingqDBjuR0(SuspendingPointerInputFilterKt.pointerInput(fillMaxWidth$default2, floatingPanelView, (PointerInputEventHandler) rememberedValue2), Dp.m7522constructorimpl(14.0f), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(10.0f), Dp.m7522constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m821paddingqDBjuR0);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = i2;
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1070200556, "C384@15914L11,385@15938L29,386@15980L826,405@16819L10,406@16842L28,407@16929L26,407@16883L72,408@16968L28,409@17049L26,409@17009L66:FloatingPanelUi.kt#fkiab5");
            BrandTile(startRestartGroup, 0);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 898874933, "C387@16026L577,399@16620L29,400@16666L126:FloatingPanelUi.kt#fkiab5");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, startRestartGroup, 48);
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
            Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 38670866, "C388@16100L161,393@16350L21:FloatingPanelUi.kt#fkiab5");
            AppTextKt.m8327TextNvy7gAk("ICQ 控制台", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), TextUnitKt.getSp(15), FontWeight.INSTANCE.getBlack(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), startRestartGroup, 6, 12582912, 131070);
            AvatarFrameStyle rememberAvatarFrame = AvatarFrameKt.rememberAvatarFrame(startRestartGroup, 0);
            if (rememberAvatarFrame == AvatarFrameStyle.NONE) {
                startRestartGroup.startReplaceGroup(22683638);
            } else {
                startRestartGroup.startReplaceGroup(38994722);
                ComposerKt.sourceInformation(startRestartGroup, "395@16463L28,396@16516L47");
                SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), startRestartGroup, 6);
                AvatarFrameKt.AvatarNameplate(rememberAvatarFrame, null, true, startRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 2);
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(2.0f)), startRestartGroup, 6);
            AppTextKt.m8327TextNvy7gAk("v" + str3 + " · 液态玻璃悬浮层", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), startRestartGroup, 0, 12582912, 131070);
            startRestartGroup = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            DragDots(startRestartGroup, 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), startRestartGroup, 6);
            ImageVector minimize = MinimizeKt.getMinimize(Icons.Filled.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1766624064, "CC(remember):FloatingPanelUi.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(floatingPanelView);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FloatingPanelUiKt.PanelTopBar$lambda$31$lambda$30$lambda$27$lambda$26(floatingPanelView);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            HeaderIconBtn(minimize, "隐藏悬浮窗", (Function0) rememberedValue3, startRestartGroup, 48);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(4.0f)), startRestartGroup, 6);
            ImageVector close = CloseKt.getClose(Icons.Filled.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1766627904, "CC(remember):FloatingPanelUi.kt#9igjgp");
            boolean changedInstance3 = startRestartGroup.changedInstance(floatingPanelView);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FloatingPanelUiKt.PanelTopBar$lambda$31$lambda$30$lambda$29$lambda$28(floatingPanelView);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            HeaderIconBtn(close, "关闭", (Function0) rememberedValue4, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            panelLive2 = panelLive;
            VitalsStrip(panelLive2, startRestartGroup, (i3 >> 3) & 14);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingPanelUiKt.PanelTopBar$lambda$32(floatingPanelView, panelLive2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PanelTopBar$lambda$31$lambda$30$lambda$27$lambda$26(FloatingPanelView floatingPanelView) {
        Function0<Unit> onClose = floatingPanelView.getOnClose();
        if (onClose != null) {
            onClose.invoke();
        }
        return Unit.INSTANCE;
    }

    static final Unit PanelTopBar$lambda$31$lambda$30$lambda$29$lambda$28(FloatingPanelView floatingPanelView) {
        Function0<Unit> onClose = floatingPanelView.getOnClose();
        if (onClose != null) {
            onClose.invoke();
        }
        return Unit.INSTANCE;
    }

    private static final void BrandTile(Composer composer, final int i) {
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(560275858);
        ComposerKt.sourceInformation(startRestartGroup, "C(BrandTile)418@17207L21,419@17233L1410:FloatingPanelUi.kt#fkiab5");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(560275858, i, -1, "com.icq.wd.service.BrandTile (FloatingPanelUi.kt:416)");
            }
            AvatarFrameStyle rememberAvatarFrame = AvatarFrameKt.rememberAvatarFrame(startRestartGroup, 0);
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(BackgroundKt.background$default(BackgroundKt.background$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(38.0f)), RoundedCornerShapeKt.m1126RoundedCornerShape0680j_4(Dp.m7522constructorimpl(13.0f))), Gold.INSTANCE.ctaBrush(), null, 0.0f, 6, null), Brush.Companion.m4694verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1126RoundedCornerShape0680j_4(Dp.m7522constructorimpl(13.0f)));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m275borderxT4_qwU);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -229503555, "C:FloatingPanelUi.kt#fkiab5");
            if (rememberAvatarFrame == AvatarFrameStyle.NONE) {
                startRestartGroup.startReplaceGroup(-229486754);
                ComposerKt.sourceInformation(startRestartGroup, "434@17778L39,433@17745L308");
                composer2 = startRestartGroup;
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ball_avatar, startRestartGroup, 0), (String) null, ClipKt.clip(boxScopeInstance.matchParentSize(Modifier.INSTANCE), RoundedCornerShapeKt.m1126RoundedCornerShape0680j_4(Dp.m7522constructorimpl(12.0f))), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composer2, Painter.$stable | 24624, 104);
                composer2.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-229144142);
                ComposerKt.sourceInformation(startRestartGroup, "443@18145L482");
                AvatarFrameKt.m8328AvatarFrameBoxAON4F6Q(rememberAvatarFrame, Dp.m7522constructorimpl(30.0f), null, Dp.m7522constructorimpl(4.0f), false, ComposableSingletons$FloatingPanelUiKt.INSTANCE.m8341getLambda$98842564$app(), startRestartGroup, 199728, 20);
                composer2 = startRestartGroup;
                composer2.endReplaceGroup();
            }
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingPanelUiKt.BrandTile$lambda$34(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void VitalsStrip(final PanelLive panelLive, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-272260632);
        ComposerKt.sourceInformation(startRestartGroup, "C(VitalsStrip)N(live)464@18745L804:FloatingPanelUi.kt#fkiab5");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(panelLive) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-272260632, i2, -1, "com.icq.wd.service.VitalsStrip (FloatingPanelUi.kt:463)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(14.0f), 0.0f, 2, null), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8437getSurface0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(1.0f), Gold.INSTANCE.m8426getHairline0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m7522constructorimpl(4.0f), Dp.m7522constructorimpl(5.0f));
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 873097282, "C474@19130L89,475@19228L14,476@19251L90,477@19350L14,478@19373L71,479@19453L14,480@19476L67:FloatingPanelUi.kt#fkiab5");
            m8357VitalCellcf5BqRc("FPS", panelLive.getFps() > 0 ? String.valueOf(panelLive.getFps()) : "—", successC, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 390, 0);
            VitalDivider(startRestartGroup, 0);
            m8357VitalCellcf5BqRc("GPU", panelLive.getGpu() >= 0 ? panelLive.getGpu() + "%" : "—", bronzeC, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 390, 0);
            VitalDivider(startRestartGroup, 0);
            m8357VitalCellcf5BqRc("拦截", formatCount(panelLive.getBlocked()), accent, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 390, 0);
            VitalDivider(startRestartGroup, 0);
            m8357VitalCellcf5BqRc("授权", panelLive.getAuthText(), panelLive.m8358getAuthColor0d7_KjU(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 6, 0);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingPanelUiKt.VitalsStrip$lambda$36(panelLive, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006d  */
    /* renamed from: VitalCell-cf5BqRc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8357VitalCellcf5BqRc(final java.lang.String r62, final java.lang.String r63, final long r64, androidx.compose.ui.Modifier r66, androidx.compose.runtime.Composer r67, final int r68, final int r69) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        
    }

    private static final void VitalDivider(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-4486202);
        ComposerKt.sourceInformation(startRestartGroup, "C(VitalDivider)499@20045L118:FloatingPanelUi.kt#fkiab5");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-4486202, i, -1, "com.icq.wd.service.VitalDivider (FloatingPanelUi.kt:498)");
            }
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(SizeKt.m850height3ABfNKs(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(1.0f)), Dp.m7522constructorimpl(18.0f)), Gold.INSTANCE.m8426getHairline0d7_KjU(), null, 2, null), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingPanelUiKt.VitalDivider$lambda$39(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void DragDots(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1291262391);
        ComposerKt.sourceInformation(startRestartGroup, "C(DragDots)509@20261L501,509@20208L554:FloatingPanelUi.kt#fkiab5");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1291262391, i, -1, "com.icq.wd.service.DragDots (FloatingPanelUi.kt:508)");
            }
            Modifier m866sizeVpY3zN4 = SizeKt.m866sizeVpY3zN4(Modifier.INSTANCE, Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -342387284, "CC(remember):FloatingPanelUi.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FloatingPanelUiKt.DragDots$lambda$41$lambda$40((DrawScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CanvasKt.Canvas(m866sizeVpY3zN4, (Function1) rememberedValue, startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingPanelUiKt.DragDots$lambda$42(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void HeaderIconBtn(final ImageVector imageVector, final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-281086040);
        ComposerKt.sourceInformation(startRestartGroup, "C(HeaderIconBtn)N(icon,contentDesc,onClick)536@21125L39,529@20871L625:FloatingPanelUi.kt#fkiab5");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(imageVector) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-281086040, i3, -1, "com.icq.wd.service.HeaderIconBtn (FloatingPanelUi.kt:528)");
            }
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(30.0f)), RoundedCornerShapeKt.getCircleShape()), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), 0.06f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(1.0f), Gold.INSTANCE.m8426getHairline0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 459266735, "CC(remember):FloatingPanelUi.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier m295clickableO2vRcR0$default = ClickableKt.m295clickableO2vRcR0$default(m275borderxT4_qwU, (MutableInteractionSource) rememberedValue, null, false, null, null, function0, 28, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m295clickableO2vRcR0$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1664306271, "C542@21310L180:FloatingPanelUi.kt#fkiab5");
            composer2 = startRestartGroup;
            IconKt.m2162Iconww6aTOc(imageVector, str, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(15.0f)), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), 0.68f, 0.0f, 0.0f, 0.0f, 14, null), composer2, (i3 & 112) | (i3 & 14) | 3456, 0);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Object minimize = null;
                    return FloatingPanelUiKt.HeaderIconBtn$lambda$45(minimize, str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v3 */
    private static final void DockBar(final int i, final Function1<? super Integer, Unit> function1, Composer composer, final int i2) {
        Composer startRestartGroup = composer.startRestartGroup(358852845);
        ComposerKt.sourceInformation(startRestartGroup, "C(DockBar)N(current,onSelect)565@21959L3315:FloatingPanelUi.kt#fkiab5");
        int i3 = 4;
        int i4 = (i2 & 6) == 0 ? (startRestartGroup.changed(i) ? 4 : 2) | i2 : i2;
        int i5 = 32;
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i6 = i4;
        if (!startRestartGroup.shouldExecute((i6 & 19) != 18, i6 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(358852845, i6, -1, "com.icq.wd.service.DockBar (FloatingPanelUi.kt:564)");
            }
            Object obj = null;
            Modifier m818padding3ABfNKs = PaddingKt.m818padding3ABfNKs(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m821paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(14.0f), Dp.m7522constructorimpl(4.0f), Dp.m7522constructorimpl(14.0f), Dp.m7522constructorimpl(12.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8437getSurface0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(1.0f), Gold.INSTANCE.m8426getHairline0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m7522constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            String str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m818padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = i6;
            boolean z = true;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -992051908, "C:FloatingPanelUi.kt#fkiab5");
            startRestartGroup.startReplaceGroup(1630566621);
            ComposerKt.sourceInformation(startRestartGroup, "*576@22401L306,590@22943L39,592@23048L19,584@22720L2538");
            int i8 = 0;
            for (Object obj2 : dockItems) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DockItem dockItem = (DockItem) obj2;
                boolean z2 = i8 == i ? z : false;
                final int i10 = i8;
                Object obj3 = obj;
                String str3 = str;
                final State<Float> animateFloatAsState = AnimateAsStateKt.animateFloatAsState(z2 ? 1.0f : 0.0f, AnimationSpecKt.spring$default(0.5f, 1500.0f, obj, i3, obj), 0.0f, "dockSel", null, startRestartGroup, 3120, 20);
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                Modifier clip = ClipKt.clip(SizeKt.m850height3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7522constructorimpl(46.0f)), RoundedCornerShapeKt.RoundedCornerShape(50));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1658030369, "CC(remember):FloatingPanelUi.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = InteractionSourceKt.MutableInteractionSource();
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1658027029, "CC(remember):FloatingPanelUi.kt#9igjgp");
                boolean changed = ((i7 & 112) == i5 ? z : false) | startRestartGroup.changed(i10);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda40
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FloatingPanelUiKt.DockBar$lambda$55$lambda$54$lambda$49$lambda$48(function1, i10);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier m295clickableO2vRcR0$default = ClickableKt.m295clickableO2vRcR0$default(clip, mutableInteractionSource, null, false, null, null, (Function0) rememberedValue2, 28, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, str3);
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m295clickableO2vRcR0$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, str2);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -856585786, "C598@23269L175,595@23153L1007,619@24177L1067:FloatingPanelUi.kt#fkiab5");
                Modifier matchParentSize = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 665106657, "CC(remember):FloatingPanelUi.kt#9igjgp");
                boolean changed2 = startRestartGroup.changed(animateFloatAsState);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda41
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            Object state = null;
                            return FloatingPanelUiKt.DockBar$lambda$55$lambda$54$lambda$53$lambda$51$lambda$50(state, (GraphicsLayerScope) obj4);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier clip2 = ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(matchParentSize, (Function1) rememberedValue3), RoundedCornerShapeKt.RoundedCornerShape(50));
                Brush.Companion companion = Brush.INSTANCE;
                Color[] colorArr = new Color[3];
                colorArr[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8423getGoldBright0d7_KjU(), 0.92f, 0.0f, 0.0f, 0.0f, 14, null));
                colorArr[z] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, null));
                colorArr[2] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8417getBronze0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null));
                BoxKt.Box(BorderKt.m275borderxT4_qwU(BackgroundKt.background$default(clip2, Brush.Companion.m4686horizontalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) colorArr), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), DockBar$lambda$55$lambda$54$lambda$46(animateFloatAsState) * 0.5f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.RoundedCornerShape(50)), startRestartGroup, 0);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, str3);
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, companion2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, str2);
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
                Updater.m4017setimpl(m4009constructorimpl3, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1243866047, "C620@24258L391,630@24670L29,631@24720L506:FloatingPanelUi.kt#fkiab5");
                IconKt.m2162Iconww6aTOc(dockItem.getIcon(), dockItem.getLabel(), SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(16.0f)), ColorKt.m4790lerpjxsXWHM(Gold.INSTANCE.m8442getTextSecondary0d7_KjU(), Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), DockBar$lambda$55$lambda$54$lambda$46(animateFloatAsState)), startRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(2.0f)), startRestartGroup, 6);
                String label = dockItem.getLabel();
                long m4790lerpjxsXWHM = ColorKt.m4790lerpjxsXWHM(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), DockBar$lambda$55$lambda$54$lambda$46(animateFloatAsState));
                long sp = TextUnitKt.getSp(8.5d);
                FontWeight.Companion companion3 = FontWeight.INSTANCE;
                Composer composer2 = startRestartGroup;
                AppTextKt.m8327TextNvy7gAk(label, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(m4790lerpjxsXWHM, sp, z2 ? companion3.getBold() : companion3.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composer2, 0, 0, 131070);
                startRestartGroup = composer2;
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
                i8 = i9;
                i3 = 4;
                obj = obj3;
                rowScopeInstance = rowScopeInstance2;
                str = str3;
                i5 = 32;
                str2 = str2;
                i7 = i7;
                z = z;
            }
            startRestartGroup.endReplaceGroup();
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda42
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return FloatingPanelUiKt.DockBar$lambda$56(i, function1, i2, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    static final Unit DockBar$lambda$55$lambda$54$lambda$49$lambda$48(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    static final Unit DockBar$lambda$55$lambda$54$lambda$53$lambda$51$lambda$50(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(DockBar$lambda$55$lambda$54$lambda$46(state));
        graphicsLayer.setScaleX((DockBar$lambda$55$lambda$54$lambda$46(state) * 0.18f) + 0.82f);
        graphicsLayer.setScaleY((DockBar$lambda$55$lambda$54$lambda$46(state) * 0.12f) + 0.88f);
        return Unit.INSTANCE;
    }

    private static final void DashboardPage(FloatingPanelView floatingPanelView, Backdrop backdrop, PanelLive panelLive, Composer composer, final int i) {
        int i2;
        final FloatingPanelView floatingPanelView2;
        Backdrop backdrop2 = backdrop;
        PanelLive panelLive2 = panelLive;
        Composer startRestartGroup = composer.startRestartGroup(1903655965);
        ComposerKt.sourceInformation(startRestartGroup, "C(DashboardPage)N(host,backdrop,live)653@25498L7,654@25510L10319:FloatingPanelUi.kt#fkiab5");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(floatingPanelView) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(backdrop2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changed(panelLive2) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            floatingPanelView2 = floatingPanelView;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1903655965, i3, -1, "com.icq.wd.service.DashboardPage (FloatingPanelUi.kt:652)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume;
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(14.0f), Dp.m7522constructorimpl(2.0f));
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -722203871, "C660@25696L27,661@25732L6508,787@32250L27,788@32286L1029,813@33345L679,813@33324L700,835@34034L27,836@34091L1732,836@34070L1753:FloatingPanelUi.kt#fkiab5");
            SectionHeader("01", "运行状态", null, startRestartGroup, 54, 4);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_42 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_42, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 921270432, "C666@25938L3559,666@25882L3615,737@29535L2695:FloatingPanelUi.kt#fkiab5");
            int i4 = (i3 >> 3) & 14;
            int i5 = i4 | 24576;
            m8349GlassPanelOu1YvPQ(backdrop2, 0.0f, 0L, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.12f, false, 2, null), ComposableLambdaKt.rememberComposableLambda(-1983653824, true, new Function3() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FloatingPanelUiKt.DashboardPage$lambda$85$lambda$71$lambda$63(panelLive2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, i5, 6);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_43 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m688spacedBy0680j_43, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 266646028, "C741@29678L277,745@29972L319,750@30444L1772,750@30371L1845:FloatingPanelUi.kt#fkiab5");
            Arrangement.HorizontalOrVertical m688spacedBy0680j_44 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m688spacedBy0680j_44, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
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
            Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1271785698, "C742@29757L74,743@29852L85:FloatingPanelUi.kt#fkiab5");
            String valueOf = String.valueOf(panelLive.getToday());
            long j = accent;
            int i6 = i4 | 3120;
            m8353MetricTileuDo3WH8(backdrop, "今日注入", valueOf, j, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, i6, 0);
            m8353MetricTileuDo3WH8(backdrop, "累计", formatCount(panelLive.getInjectCount()), goldC, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, i6, 0);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_45 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(m688spacedBy0680j_45, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap5 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(startRestartGroup, companion2);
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
            Updater.m4017setimpl(m4009constructorimpl5, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -743089251, "C746@30051L100,747@30172L101:FloatingPanelUi.kt#fkiab5");
            String valueOf2 = panelLive.getFps() > 0 ? String.valueOf(panelLive.getFps()) : "—";
            long j2 = successC;
            m8353MetricTileuDo3WH8(backdrop, "FPS", valueOf2, j2, RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, i6, 0);
            m8353MetricTileuDo3WH8(backdrop, "GPU", panelLive.getGpu() >= 0 ? panelLive.getGpu() + "%" : "—", bronzeC, RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, i6, 0);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            m8349GlassPanelOu1YvPQ(backdrop, Dp.m7522constructorimpl(18.0f), 0L, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-679889610, true, new Function3() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FloatingPanelUiKt.DashboardPage$lambda$85$lambda$71$lambda$70$lambda$69(context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, i4 | 27696, 4);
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
            SectionHeader("02", "快捷控制", null, startRestartGroup, 54, 4);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_46 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(m688spacedBy0680j_46, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap6 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default2);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor6);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4009constructorimpl6 = Updater.m4009constructorimpl(startRestartGroup);
            Updater.m4017setimpl(m4009constructorimpl6, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1896921156, "C801@32843L37,792@32416L464,811@33270L35,802@32893L412:FloatingPanelUi.kt#fkiab5");
            String str = panelLive.getFirewall() ? "运行中 · 已拦截 " + formatCount(panelLive.getBlocked()) : "未启动";
            String str2 = panelLive.getFirewall() ? "运行中" : "已关闭";
            boolean firewall = panelLive.getFirewall();
            ImageVector security = SecurityKt.getSecurity(Icons.Filled.INSTANCE);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 77369139, "CC(remember):FloatingPanelUi.kt#9igjgp");
            floatingPanelView2 = floatingPanelView;
            boolean changedInstance = startRestartGroup.changedInstance(floatingPanelView2);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FloatingPanelUiKt.DashboardPage$lambda$85$lambda$76$lambda$73$lambda$72(floatingPanelView2, ((Boolean) obj).booleanValue());
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            m8354QuickToggleTileCcamzx0(backdrop, "防封防火墙", str, str2, firewall, j2, security, weight$default2, (Function1) rememberedValue, startRestartGroup, i4 | 196656, 0);
            String str3 = panelLive.getVolumeKey() ? "已开启" : "已关闭";
            boolean volumeKey = panelLive.getVolumeKey();
            ImageVector volumeUp = VolumeUpKt.getVolumeUp(Icons.Filled.INSTANCE);
            Modifier weight$default3 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 77382801, "CC(remember):FloatingPanelUi.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(floatingPanelView2) | ((i3 & 896) == 256);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                panelLive2 = panelLive;
                rememberedValue2 = new Function1() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FloatingPanelUiKt.DashboardPage$lambda$85$lambda$76$lambda$75$lambda$74(floatingPanelView2, panelLive2, ((Boolean) obj).booleanValue());
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            } else {
                panelLive2 = panelLive;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            m8354QuickToggleTileCcamzx0(backdrop, "音量键控制", "音量+ 显示 · 音量− 隐藏悬浮球", str3, volumeKey, j, volumeUp, weight$default3, (Function1) rememberedValue2, startRestartGroup, i4 | 197040, 0);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            m8349GlassPanelOu1YvPQ(backdrop, 0.0f, 0L, null, ComposableLambdaKt.rememberComposableLambda(-232004452, true, new Function3() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FloatingPanelUiKt.DashboardPage$lambda$85$lambda$81(floatingPanelView2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, i5, 14);
            SectionHeader("03", "最近活动", null, startRestartGroup, 54, 4);
            startRestartGroup = startRestartGroup;
            backdrop2 = backdrop;
            m8349GlassPanelOu1YvPQ(backdrop2, 0.0f, 0L, null, ComposableLambdaKt.rememberComposableLambda(-487831981, true, new Function3() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FloatingPanelUiKt.DashboardPage$lambda$85$lambda$84(panelLive, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, i5, 14);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingPanelUiKt.DashboardPage$lambda$86(floatingPanelView2, backdrop2, panelLive2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit DashboardPage$lambda$85$lambda$71$lambda$63(final PanelLive panelLive, ColumnScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C667@25956L3527:FloatingPanelUi.kt#fkiab5");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1983653824, i, -1, "com.icq.wd.service.DashboardPage.<anonymous>.<anonymous>.<anonymous> (FloatingPanelUi.kt:667)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(10.0f), Dp.m7522constructorimpl(12.0f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1797489348, "C673@26216L2016,710@28253L30,711@28304L67,712@28392L29,713@28442L645,726@29108L29,727@29158L307:FloatingPanelUi.kt#fkiab5");
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
            Updater.m4017setimpl(m4009constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 150078688, "C674@26313L1475,674@26283L1505,702@27813L397:FloatingPanelUi.kt#fkiab5");
            Modifier m864size3ABfNKs = SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(104.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -964989569, "CC(remember):FloatingPanelUi.kt#9igjgp");
            boolean changed = composer.changed(panelLive);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FloatingPanelUiKt.DashboardPage$lambda$85$lambda$71$lambda$63$lambda$62$lambda$60$lambda$58$lambda$57(panelLive, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(m864size3ABfNKs, (Function1) rememberedValue, composer, 6);
            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, 327821687, "C703@27902L199,707@28130L54:FloatingPanelUi.kt#fkiab5");
            AppTextKt.m8327TextNvy7gAk(panelLive.getSuccessRate() + "%", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), TextUnitKt.getSp(21), FontWeight.INSTANCE.getBlack(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composer, 0, 12582912, 131070);
            AppTextKt.m8327TextNvy7gAk("成功率", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(8.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer, 6, 12582912, 131070);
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
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f)), composer, 6);
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(1.0f)), Gold.INSTANCE.m8426getHairline0d7_KjU(), null, 2, null), composer, 6);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer, 6);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1822051224, "C714@28520L35,715@28580L28,716@28633L181,720@28839L27,721@28891L174:FloatingPanelUi.kt#fkiab5");
            long j = successC;
            m8355StatusDotIv8Zu3U(j, true, composer, 54);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer, 6);
            AppTextKt.m8327TextNvy7gAk("服务运行中", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(Color.m4738copywmQWz5c$default(j, 0.9f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composer, 6, 12582912, 131070);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            AppTextKt.m8327TextNvy7gAk(panelLive.getAuthText(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(panelLive.m8358getAuthColor0d7_KjU(), TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composer, 0, 0, 131070);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(4.0f)), composer, 6);
            String lastScheme = panelLive.getLastScheme();
            if (lastScheme == null) {
                lastScheme = "尚未注入过方案";
            }
            AppTextKt.m8327TextNvy7gAk(lastScheme, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, new TextStyle(Gold.INSTANCE.m8442getTextSecondary0d7_KjU(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer, 48, 12607872, 110588);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit DashboardPage$lambda$85$lambda$71$lambda$70$lambda$69(final Context context, ColumnScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C754@30590L889,751@30466L1732:FloatingPanelUi.kt#fkiab5");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-679889610, i, -1, "com.icq.wd.service.DashboardPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FloatingPanelUi.kt:751)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -538880657, "CC(remember):FloatingPanelUi.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FloatingPanelUiKt.DashboardPage$lambda$85$lambda$71$lambda$70$lambda$69$lambda$67$lambda$66(context);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m299clickableoSLSa3U$default(fillMaxWidth$default, false, null, null, null, (Function0) rememberedValue, 15, null), Dp.m7522constructorimpl(10.0f), Dp.m7522constructorimpl(12.0f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1728789050, "C771@31679L277,777@31981L29,778@32035L141:FloatingPanelUi.kt#fkiab5");
            AppTextKt.m8327TextNvy7gAk("有问题联系客服", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, new TextStyle(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composer, 6, 12607872, 110590);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(2.0f)), composer, 6);
            AppTextKt.m8327TextNvy7gAk("点击跳转客服页面", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(8.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer, 6, 12582912, 131070);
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

    static final Unit DashboardPage$lambda$85$lambda$71$lambda$70$lambda$69$lambda$67$lambda$66(Context context) {
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://page1.visitor-chat.com/direct/650515b1d5b14ffa94669bb291f51e72_vem1mk5tr6tv")).addFlags(268435456));
        } catch (Exception e) {
            Logger.INSTANCE.i("联系客服跳转失败: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    static final Unit DashboardPage$lambda$85$lambda$76$lambda$73$lambda$72(FloatingPanelView floatingPanelView, boolean z) {
        Function1<Boolean, Unit> onFirewallToggle = floatingPanelView.getOnFirewallToggle();
        if (onFirewallToggle != null) {
            onFirewallToggle.invoke(Boolean.valueOf(z));
        }
        return Unit.INSTANCE;
    }

    static final Unit DashboardPage$lambda$85$lambda$76$lambda$75$lambda$74(FloatingPanelView floatingPanelView, PanelLive panelLive, boolean z) {
        toggleVolumeKey(floatingPanelView, panelLive, z);
        return Unit.INSTANCE;
    }

    static final Unit DashboardPage$lambda$85$lambda$81(final FloatingPanelView floatingPanelView, ColumnScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C819@33540L30,814@33359L211,820@33583L209,832@33984L30,827@33805L209:FloatingPanelUi.kt#fkiab5");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-232004452, i, -1, "com.icq.wd.service.DashboardPage.<anonymous>.<anonymous> (FloatingPanelUi.kt:814)");
            }
            ImageVector cropSquare = CropSquareKt.getCropSquare(Icons.Filled.INSTANCE);
            long j = bronzeC;
            ComposerKt.sourceInformationMarkerStart(composer, 382027290, "CC(remember):FloatingPanelUi.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(floatingPanelView);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FloatingPanelUiKt.DashboardPage$lambda$85$lambda$81$lambda$78$lambda$77(floatingPanelView);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8348ActionLineRowww6aTOc("射程范围圈", "点击显示 / 隐藏范围指示圈", cropSquare, j, (Function0) rememberedValue, composer, 3126);
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(SizeKt.m850height3ABfNKs(PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(12.0f), 0.0f, 2, null), Dp.m7522constructorimpl(1.0f)), Gold.INSTANCE.m8426getHairline0d7_KjU(), null, 2, null), composer, 6);
            ImageVector security = SecurityKt.getSecurity(Icons.Filled.INSTANCE);
            long j2 = goldC;
            ComposerKt.sourceInformationMarkerStart(composer, 382041498, "CC(remember):FloatingPanelUi.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(floatingPanelView);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FloatingPanelUiKt.DashboardPage$lambda$85$lambda$81$lambda$80$lambda$79(floatingPanelView);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8348ActionLineRowww6aTOc("一键过检", "删除刚注入的方案文件，还原游戏环境", security, j2, (Function0) rememberedValue2, composer, 3126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit DashboardPage$lambda$85$lambda$81$lambda$78$lambda$77(FloatingPanelView floatingPanelView) {
        Function0<Unit> onShowRange = floatingPanelView.getOnShowRange();
        if (onShowRange != null) {
            onShowRange.invoke();
        }
        return Unit.INSTANCE;
    }

    static final Unit DashboardPage$lambda$85$lambda$81$lambda$80$lambda$79(FloatingPanelView floatingPanelView) {
        Function0<Unit> onHookCheck = floatingPanelView.getOnHookCheck();
        if (onHookCheck != null) {
            onHookCheck.invoke();
        }
        return Unit.INSTANCE;
    }

    static final Unit DashboardPage$lambda$85$lambda$84(PanelLive panelLive, ColumnScope GlassPanel, Composer composer, int i) {
        String str;
        String str2;
        long j;
        boolean z;
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C838@34144L1669:FloatingPanelUi.kt#fkiab5");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-487831981, i, -1, "com.icq.wd.service.DashboardPage.<anonymous>.<anonymous> (FloatingPanelUi.kt:837)");
            }
            String failMsg = panelLive.getFailMsg();
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(14.0f), Dp.m7522constructorimpl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -1943595925, "C:FloatingPanelUi.kt#fkiab5");
            String str3 = failMsg;
            if ((str3 == null || StringsKt.isBlank(str3)) && panelLive.getRecords().isEmpty()) {
                composer.startReplaceGroup(-1943585634);
                ComposerKt.sourceInformation(composer, "844@34389L19");
                EmptyHint("暂无注入记录", composer, 6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1943480606);
                ComposerKt.sourceInformation(composer, "864@35387L29,865@35437L67,866@35525L29,867@35575L206");
                if (str3 == null || StringsKt.isBlank(str3)) {
                    composer.startReplaceGroup(-1977680519);
                } else {
                    composer.startReplaceGroup(-1943459712);
                    ComposerKt.sourceInformation(composer, "847@34510L329");
                    String format = panelLive.getFailAt() > 0 ? displayTimeFmt.format(new Date(panelLive.getFailAt())) : "";
                    Intrinsics.checkNotNull(format);
                    m8356TimelineItemcf5BqRc(failMsg, format, dangerC, true, true, composer, 28032);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1309604744);
                ComposerKt.sourceInformation(composer, "*856@34961L383");
                int i2 = 0;
                for (Object obj : CollectionsKt.take(panelLive.getRecords(), 3)) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    InjectionHistory.Record record = (InjectionHistory.Record) obj;
                    String displayName = record.getDisplayName();
                    String format2 = displayTimeFmt.format(new Date(record.getTimestamp()));
                    Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                    long j2 = record.getSuccess() ? successC : dangerC;
                    if (i2 < 2 || str3 == null || StringsKt.isBlank(str3)) {
                        str = displayName;
                        str2 = format2;
                        j = j2;
                        z = true;
                    } else {
                        str = displayName;
                        str2 = format2;
                        j = j2;
                        z = false;
                    }
                    m8356TimelineItemcf5BqRc(str, str2, j, z, false, composer, 24576);
                    i2 = i3;
                }
                composer.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer, 6);
                BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(1.0f)), Gold.INSTANCE.m8426getHairline0d7_KjU(), null, 2, null), composer, 6);
                SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer, 6);
                AppTextKt.m8327TextNvy7gAk("累计 " + formatCount(panelLive.getInjectCount()) + " 次 · 成功率 " + panelLive.getSuccessRate() + "% · 今日 " + panelLive.getToday() + " 次", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer, 0, 12582912, 131070);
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

    /* renamed from: TimelineItem-cf5BqRc, reason: not valid java name */
    private static final void m8356TimelineItemcf5BqRc(final String str, final String str2, final long j, final boolean z, final boolean z2, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(831594590);
        ComposerKt.sourceInformation(startRestartGroup, "C(TimelineItem)N(title,time,tint:c#ui.graphics.Color,showLine,bold)885@35974L1407:FloatingPanelUi.kt#fkiab5");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changed(z2) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(831594590, i2, -1, "com.icq.wd.service.TimelineItem (FloatingPanelUi.kt:884)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2147429807, "C886@36013L602,906@36624L29,907@36662L713:FloatingPanelUi.kt#fkiab5");
            Modifier m869width3ABfNKs = SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m869width3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = i2;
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1202491267, "C890@36143L225:FloatingPanelUi.kt#fkiab5");
            BoxKt.Box(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), RoundedCornerShapeKt.getCircleShape()), j, null, 2, null), Dp.m7522constructorimpl(2.0f), Color.m4738copywmQWz5c$default(j, 0.25f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), startRestartGroup, 0);
            if (z) {
                startRestartGroup.startReplaceGroup(-1202249096);
                ComposerKt.sourceInformation(startRestartGroup, "898@36413L178");
                BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(SizeKt.m850height3ABfNKs(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(1.0f)), Dp.m7522constructorimpl(26.0f)), Gold.INSTANCE.m8426getHairline0d7_KjU(), null, 2, null), startRestartGroup, 6);
            } else {
                startRestartGroup.startReplaceGroup(-1238360438);
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f)), startRestartGroup, 6);
            Modifier m822paddingqDBjuR0$default = PaddingKt.m822paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 0.0f, 0.0f, z ? Dp.m7522constructorimpl(0.0f) : Dp.m7522constructorimpl(2.0f), 7, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, m822paddingqDBjuR0$default);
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
            Updater.m4017setimpl(m4009constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1819308250, "C911@36830L430,922@37273L28,923@37314L51:FloatingPanelUi.kt#fkiab5");
            long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), z2 ? 0.92f : 0.72f, 0.0f, 0.0f, 0.0f, 14, null);
            long sp = TextUnitKt.getSp(11.5d);
            FontWeight.Companion companion = FontWeight.INSTANCE;
            TextStyle textStyle = new TextStyle(m4738copywmQWz5c$default, sp, z2 ? companion.getBold() : companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null);
            composer2 = startRestartGroup;
            AppTextKt.m8327TextNvy7gAk(str, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, z2 ? 2 : 1, 0, null, textStyle, composer2, i3 & 14, RendererCapabilities.DECODER_SUPPORT_MASK, 110588);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer2, 6);
            AppTextKt.m8327TextNvy7gAk(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer2, (i3 >> 3) & 14, 12582912, 131070);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingPanelUiKt.TimelineItem_cf5BqRc$lambda$90(str, str2, j, z, z2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ce  */
    /* renamed from: QuickToggleTile-Ccamzx0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8354QuickToggleTileCcamzx0(final com.kyant.backdrop.Backdrop r22, final java.lang.String r23, final java.lang.String r24, final java.lang.String r25, final boolean r26, final long r27, final androidx.compose.ui.graphics.vector.ImageVector r29, androidx.compose.ui.Modifier r30, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r31, androidx.compose.runtime.Composer r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit QuickToggleTile_Ccamzx0$lambda$94(String str, String str2, ImageVector imageVector, long j, boolean z, Backdrop backdrop, Function1 function1, String str3, ColumnScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C941@37698L1512:FloatingPanelUi.kt#fkiab5");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-223587535, i, -1, "com.icq.wd.service.QuickToggleTile.<anonymous> (FloatingPanelUi.kt:941)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(11.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 467786930, "C946@37846L251,951@38110L29,952@38152L87,953@38252L29,954@38294L237,961@38544L29,962@38586L614:FloatingPanelUi.kt#fkiab5");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1339431279, "C947@37916L54,948@37987L27,949@38031L52:FloatingPanelUi.kt#fkiab5");
            m8351IconTileBazWgJc(imageVector, j, Dp.m7522constructorimpl(32.0f), RoundedCornerShapeKt.m1126RoundedCornerShape0680j_4(Dp.m7522constructorimpl(11.0f)), composer, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            m8352LiquidSwitchLocal3IgeMak(z, j, backdrop, function1, composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(9.0f)), composer, 6);
            AppTextKt.m8327TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composer, 0, 12582912, 131070);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(3.0f)), composer, 6);
            AppTextKt.m8327TextNvy7gAk(str2, SizeKt.m852heightInVpY3zN4$default(Modifier.INSTANCE, Dp.m7522constructorimpl(24.0f), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 2, 0, null, new TextStyle(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer, 48, 12607872, 110588);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(4.0f)), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, -753395665, "C963@38656L205,969@38878L28,970@38923L263:FloatingPanelUi.kt#fkiab5");
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), RoundedCornerShapeKt.getCircleShape()), z ? j : Gold.INSTANCE.m8439getTextMuted0d7_KjU(), null, 2, null), composer, 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(5.0f)), composer, 6);
            AppTextKt.m8327TextNvy7gAk(str3, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(z ? j : Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composer, 0, 0, 131070);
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

    private static final void panelToast(Context context, String str) {
        try {
            Toast.makeText(context.getApplicationContext(), str, 0).show();
        } catch (Exception unused) {
        }
    }

    private static final void toggleVolumeKey(FloatingPanelView floatingPanelView, PanelLive panelLive, boolean z) {
        String str;
        Context context = floatingPanelView.getContext();
        context.getSharedPreferences("quanjianq_autopak", 0).edit().putBoolean("volume_toggle", z).apply();
        VolumeKeyMonitor volumeKeyMonitor = VolumeKeyMonitor.INSTANCE;
        if (z) {
            Intrinsics.checkNotNull(context);
            volumeKeyMonitor.start(context);
        } else {
            volumeKeyMonitor.stop();
        }
        floatingPanelView.setVolumeKeyRunning(z);
        Function1<Boolean, Unit> onVolumeKeyToggle = floatingPanelView.getOnVolumeKeyToggle();
        if (onVolumeKeyToggle != null) {
            onVolumeKeyToggle.invoke(Boolean.valueOf(z));
        }
        panelLive.setVolumeKey(z);
        Intrinsics.checkNotNull(context);
        if (z && !VolumeKeyMonitor.INSTANCE.isRunning()) {
            str = "需要 Shizuku 授权才能使用";
        } else if (z) {
            str = "音量键控制已开启";
        } else {
            str = "音量键控制已关闭";
        }
        panelToast(context, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: GlassPanel-Ou1YvPQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8349GlassPanelOu1YvPQ(final com.kyant.backdrop.Backdrop r30, float r31, long r32, androidx.compose.ui.Modifier r34, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.Composer r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 890
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Shape GlassPanel_Ou1YvPQ$lambda$97$lambda$96(float f) {
        return new RoundedRectangle(f, null, 2, null);
    }

    static final Unit GlassPanel_Ou1YvPQ$lambda$103$lambda$102(long j, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SectionHeader(final java.lang.String r92, final java.lang.String r93, androidx.compose.ui.Modifier r94, androidx.compose.runtime.Composer r95, final int r96, final int r97) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0052  */
    /* renamed from: GoldCtaButton-hGBTI10, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8350GoldCtaButtonhGBTI10(final java.lang.String r62, java.lang.String r63, androidx.compose.ui.Modifier r64, float r65, final kotlin.jvm.functions.Function0<kotlin.Unit> r66, androidx.compose.runtime.Composer r67, final int r68, final int r69) {
        /*
            Method dump skipped, instructions count: 1142
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* renamed from: MetricTile-uDo3WH8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8353MetricTileuDo3WH8(final com.kyant.backdrop.Backdrop r15, final java.lang.String r16, final java.lang.String r17, final long r18, androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit MetricTile_uDo3WH8$lambda$117(long j, String str, String str2, ColumnScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1143@44626L593:FloatingPanelUi.kt#fkiab5");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-453723326, i, -1, "com.icq.wd.service.MetricTile.<anonymous> (FloatingPanelUi.kt:1143)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(10.0f), Dp.m7522constructorimpl(10.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -1261167560, "C1148@44774L200,1154@44987L29,1155@45029L180:FloatingPanelUi.kt#fkiab5");
            AppTextKt.m8327TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, new TextStyle(j, TextUnitKt.getSp(15), FontWeight.INSTANCE.getBlack(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composer, 0, 24960, 110590);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(2.0f)), composer, 6);
            AppTextKt.m8327TextNvy7gAk(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, new TextStyle(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(8.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer, 0, 12607872, 110590);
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x006e  */
    /* renamed from: IconTile-BazWgJc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8351IconTileBazWgJc(final androidx.compose.ui.graphics.vector.ImageVector r20, final long r21, float r23, androidx.compose.ui.graphics.Shape r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* renamed from: ActionLineRow-ww6aTOc, reason: not valid java name */
    public static final void m8348ActionLineRowww6aTOc(final String title, final String sub, final ImageVector icon, final long j, final Function0<Unit> onClick, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(737735224);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionLineRow)N(title,sub,icon,tint:c#ui.graphics.Color,onClick)1194@45972L39,1195@46043L25,1196@46073L1070:FloatingPanelUi.kt#fkiab5");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(sub) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changed(icon) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(onClick) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(737735224, i2, -1, "com.icq.wd.service.ActionLineRow (FloatingPanelUi.kt:1193)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 293951775, "CC(remember):FloatingPanelUi.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i3 = i2;
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(BackgroundKt.m264backgroundbw27NRU$default(ClickableKt.m295clickableO2vRcR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), mutableInteractionSource, null, false, null, null, onClick, 28, null), ActionLineRow_ww6aTOc$lambda$122(PressInteractionKt.collectIsPressedAsState(mutableInteractionSource, startRestartGroup, 6)) ? Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), 0.03f, 0.0f, 0.0f, 0.0f, 14, null) : Color.INSTANCE.m4774getTransparent0d7_KjU(), null, 2, null), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(10.0f));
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 908983964, "C1204@46446L54,1205@46509L29,1206@46547L372,1216@46928L28,1217@46965L172:FloatingPanelUi.kt#fkiab5");
            int i4 = i3 >> 6;
            m8351IconTileBazWgJc(icon, j, Dp.m7522constructorimpl(34.0f), RoundedCornerShapeKt.m1126RoundedCornerShape0680j_4(Dp.m7522constructorimpl(12.0f)), startRestartGroup, (i4 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | (i4 & 112), 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(11.0f)), startRestartGroup, 6);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2054961573, "C1207@46589L87,1208@46689L29,1209@46731L178:FloatingPanelUi.kt#fkiab5");
            AppTextKt.m8327TextNvy7gAk(title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), startRestartGroup, i3 & 14, 12582912, 131070);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(2.0f)), startRestartGroup, 6);
            AppTextKt.m8327TextNvy7gAk(sub, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, new TextStyle(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), startRestartGroup, (i3 >> 3) & 14, 12607872, 110590);
            composer2 = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(8.0f)), composer2, 6);
            IconKt.m2162Iconww6aTOc(ChevronRightKt.getChevronRight(Icons.Filled.INSTANCE), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(16.0f)), Gold.INSTANCE.m8439getTextMuted0d7_KjU(), composer2, 3504, 0);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingPanelUiKt.ActionLineRow_ww6aTOc$lambda$125(title, sub, icon, j, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: StatusDot-Iv8Zu3U, reason: not valid java name */
    public static final void m8355StatusDotIv8Zu3U(final long j, final boolean z, Composer composer, final int i) {
        int i2;
        float f;
        Composer startRestartGroup = composer.startRestartGroup(1012631251);
        ComposerKt.sourceInformation(startRestartGroup, "C(StatusDot)N(color:c#ui.graphics.Color,pulsing)1244@47695L133:FloatingPanelUi.kt#fkiab5");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1012631251, i2, -1, "com.icq.wd.service.StatusDot (FloatingPanelUi.kt:1228)");
            }
            if (z) {
                startRestartGroup.startReplaceGroup(-552578697);
                ComposerKt.sourceInformation(startRestartGroup, "1230@47283L41,1231@47351L299");
                f = StatusDot_Iv8Zu3U$lambda$126(InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition(TtmlNode.TEXT_EMPHASIS_MARK_DOT, startRestartGroup, 6, 0), 0.45f, 1.0f, AnimationSpecKt.m172infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(900, 0, EasingKt.getFastOutSlowInEasing(), 2, null), RepeatMode.Reverse, 0L, 4, null), "dotAlpha", startRestartGroup, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0));
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-552180099);
                startRestartGroup.endReplaceGroup();
                f = 1.0f;
            }
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), RoundedCornerShapeKt.getCircleShape()), Color.m4738copywmQWz5c$default(j, f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingPanelUiKt.StatusDot_Iv8Zu3U$lambda$127(j, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void EmptyHint(final String text, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer startRestartGroup = composer.startRestartGroup(1282277856);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyHint)N(text)1255@47899L210:FloatingPanelUi.kt#fkiab5");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changed(text) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1282277856, i2, -1, "com.icq.wd.service.EmptyHint (FloatingPanelUi.kt:1254)");
            }
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(16.0f), 1, null);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1091175335, "C1261@48049L54:FloatingPanelUi.kt#fkiab5");
            composer2 = startRestartGroup;
            AppTextKt.m8327TextNvy7gAk(text, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(10.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer2, i2 & 14, 12582912, 131070);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingPanelUiKt.EmptyHint$lambda$129(text, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: LiquidSwitchLocal-3IgeMak, reason: not valid java name */
    public static final void m8352LiquidSwitchLocal3IgeMak(final boolean z, final long j, final Backdrop backdrop, final Function1<? super Boolean, Unit> onToggle, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(onToggle, "onToggle");
        Composer startRestartGroup = composer.startRestartGroup(-1944242872);
        ComposerKt.sourceInformation(startRestartGroup, "C(LiquidSwitchLocal)N(checked,tint:c#ui.graphics.Color,backdrop,onToggle)1273@48319L178:FloatingPanelUi.kt#fkiab5");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changedInstance(backdrop) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(onToggle) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1944242872, i2, -1, "com.icq.wd.service.LiquidSwitchLocal (FloatingPanelUi.kt:1272)");
            }
            LiquidSwitchKt.m8340LiquidSwitchwBJOh4Y(z, onToggle, backdrop, null, j, Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), startRestartGroup, (i2 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i2 >> 6) & 112) | (i2 & 896) | ((i2 << 9) & 57344), 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.service.FloatingPanelUiKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingPanelUiKt.LiquidSwitchLocal_3IgeMak$lambda$130(z, j, backdrop, onToggle, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String formatCount(int i) {
        return new Regex("^(-?)\\d{1,3}(?=(\\d{3})+(?!\\d))").replaceFirst(String.valueOf(i), "$1,");
    }

    static final Unit DragDots$lambda$41$lambda$40(DrawScope drawScope) {
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f = Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.5f));
        float f2 = Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(6.5f));
        float f3 = Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(5.0f));
        float intBitsToFloat = (Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32)) / 2.0f) - f2;
        float intBitsToFloat2 = (Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L)) / 2.0f) - (f3 / 2.0f);
        int i = 0;
        while (i < 2) {
            int i2 = 0;
            while (i2 < 3) {
                DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), 0.26f, 0.0f, 0.0f, 0.0f, 14, null), f, Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat2 + (i * f3)) & 4294967295L) | (Float.floatToRawIntBits((i2 * f2) + intBitsToFloat) << 32)), 0.0f, null, null, 0, 120, null);
                i2++;
                Canvas = drawScope;
                i = i;
            }
            i++;
            Canvas = drawScope;
        }
        return Unit.INSTANCE;
    }

    private static final float DockBar$lambda$55$lambda$54$lambda$46(State<Float> state) {
        return state.getValue().floatValue();
    }

    static final Unit DashboardPage$lambda$85$lambda$71$lambda$63$lambda$62$lambda$60$lambda$58$lambda$57(PanelLive panelLive, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f = Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(7.0f));
        float f2 = 2.0f * ((f / 2.0f) + Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)));
        long m4554constructorimpl = Size.m4554constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32)) - f2) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L)) - f2) & 4294967295L));
        int r16 = 0;
        DrawScope.m5292drawArcyD3GUKo$default(Canvas, Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 360.0f, false, Offset.m4486constructorimpl((Float.floatToRawIntBits(r16) << 32) | (Float.floatToRawIntBits(r16) & 4294967295L)), m4554constructorimpl, 0.0f, new Stroke(f, 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        DrawScope.m5291drawArcillE91I$default(Canvas, Brush.Companion.m4692sweepGradientUv8p0NA$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Gold.INSTANCE.m8424getGoldDeep0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8423getGoldBright0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8422getGold0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8417getBronze0d7_KjU())}), 0L, 2, (Object) null), -90.0f, (panelLive.getSuccessRate() / 100.0f) * 360.0f, false, Offset.m4486constructorimpl((Float.floatToRawIntBits(r16) << 32) | (Float.floatToRawIntBits(r16) & 4294967295L)), m4554constructorimpl, 0.0f, new Stroke(f, 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        return Unit.INSTANCE;
    }

    static final Unit GlassPanel_Ou1YvPQ$lambda$99$lambda$98(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(12.0f)), drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(24.0f)), true, false, 8, null);
        return Unit.INSTANCE;
    }

    static final Unit GlassPanel_Ou1YvPQ$lambda$105$lambda$104(float f, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float f2 = drawBehind.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f));
        float f3 = drawBehind.mo405toPx0680j_4(f);
        DrawScope.m5308drawRoundRectZuiqVtQ$default(drawBehind, Brush.Companion.m4694verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Gold.INSTANCE.m8427getHairlineSoft0d7_KjU()), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), Offset.m4486constructorimpl((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L)), Size.m4554constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) - (f2 * 2.0f)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() & 4294967295L)) * 0.45f) & 4294967295L)), CornerRadius.m4448constructorimpl((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L)), 0.0f, null, null, 0, PsExtractor.VIDEO_STREAM_MASK, null);
        DrawScope.m5309drawRoundRectuAw5IA$default(drawBehind, Gold.INSTANCE.m8426getHairline0d7_KjU(), Offset.m4486constructorimpl((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.5f) & 4294967295L)), Size.m4554constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) - 1.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() & 4294967295L)) - 1.0f) & 4294967295L)), CornerRadius.m4448constructorimpl((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L)), new Stroke(1.0f, 0.0f, 0, 0, null, 30, null), 0.0f, null, 0, 224, null);
        return Unit.INSTANCE;
    }

    private static final boolean GoldCtaButton_hGBTI10$lambda$111(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final float GoldCtaButton_hGBTI10$lambda$112(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final boolean ActionLineRow_ww6aTOc$lambda$122(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final float StatusDot_Iv8Zu3U$lambda$126(State<Float> state) {
        return state.getValue().floatValue();
    }
}
