package com.icq.wd.ui.screens;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.net.Uri;
import androidx.autofill.HintConstants;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ChevronRightKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.painter.Painter;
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
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.PsExtractor;
import cd.vj;
import com.kyant.backdrop.Backdrop;
import com.icq.wd.R;
import com.icq.wd.components.AppTextKt;
import com.icq.wd.components.GlassDeckKt;
import com.icq.wd.components.LiquidButtonKt;
import com.icq.wd.service.AppSfx;
import com.icq.wd.service.SecureApiClient;
import com.icq.wd.service.TaskCenterManager;
import com.icq.wd.ui.theme.Gold;
import com.icq.wd.utils.CustomToast;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TaskCenterScreen.kt */
@Metadata(d1 = {"\u0000´\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002\u001a\u0015\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010\u0017\u001a\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0016H\u0002\u001av\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u001d\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001e2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010)\u001a)\u0010*\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020-H\u0003¢\u0006\u0004\b.\u0010/\u001a\u001f\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u0002022\u0006\u0010,\u001a\u00020-H\u0003¢\u0006\u0004\b3\u00104\u001a7\u00105\u001a\u00020\u00012\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u0002092\u0006\u0010<\u001a\u00020\u0014H\u0002¢\u0006\u0004\b=\u0010>\u001a'\u0010?\u001a\u00020\u00012\u0006\u0010@\u001a\u00020\u000b2\u0006\u0010A\u001a\u0002022\u0006\u0010,\u001a\u00020-H\u0003¢\u0006\u0004\bB\u0010C\u001a7\u0010D\u001a\u00020\u00012\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u0002092\u0006\u0010<\u001a\u00020\u0014H\u0002¢\u0006\u0004\bE\u0010>\u001as\u0010F\u001a\u00020\u00012\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u000b2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010J2\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010K\u001a\u00020L2\b\b\u0002\u0010M\u001a\u00020N2\b\b\u0002\u0010O\u001a\u00020P2\u000e\b\u0002\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010R\u001a\u000202H\u0003¢\u0006\u0004\bS\u0010T\u001a5\u0010U\u001a\u00020\u00012\u0006\u0010V\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u00162\u0006\u0010W\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020L2\u0006\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u0010X\"\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Y²\u0006\n\u0010Z\u001a\u00020[X\u008a\u0084\u0002²\u0006\n\u0010\\\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010]\u001a\u000202X\u008a\u008e\u0002²\u0006\f\u0010^\u001a\u0004\u0018\u00010_X\u008a\u008e\u0002²\u0006\f\u0010`\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\n\u0010a\u001a\u00020bX\u008a\u0084\u0002²\u0006\n\u0010c\u001a\u000202X\u008a\u008e\u0002²\u0006\n\u0010d\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010e\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010f\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010g\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010h\u001a\u000202X\u008a\u008e\u0002²\u0006\n\u0010i\u001a\u000202X\u008a\u008e\u0002²\u0006\n\u0010j\u001a\u00020kX\u008a\u0084\u0002²\u0006\n\u0010l\u001a\u000202X\u008a\u008e\u0002²\u0006\n\u0010m\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010n\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010o\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010p\u001a\u000202X\u008a\u008e\u0002²\u0006\n\u0010q\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010r\u001a\u000209X\u008a\u0084\u0002²\u0006\n\u0010r\u001a\u000209X\u008a\u0084\u0002²\u0006\n\u0010s\u001a\u000209X\u008a\u0084\u0002²\u0006\n\u0010r\u001a\u000209X\u008a\u0084\u0002²\u0006\n\u0010t\u001a\u000209X\u008a\u0084\u0002"}, d2 = {"TaskCenterScreen", "", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "onGoHome", "Lkotlin/Function0;", "(Lcom/kyant/backdrop/Backdrop;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "CapsuleShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "WHEEL_LABELS", "", "", "RANK_NAMES", "PROMO_PLATFORMS", "FEEDBACK_TYPES", "SHARE_URL_REGEX", "Lkotlin/text/Regex;", "extractUrl", "raw", "tierColor", "Landroidx/compose/ui/graphics/Color;", "tier", "", "(I)J", "MEDAL_CATALOG", "Lcom/icq/wd/ui/screens/MedalInfo;", "fmtClock", "total", "DailyTaskRow", "icon", "Landroidx/compose/runtime/Composable;", "title", "desc", "reward", "task", "Lcom/icq/wd/service/SecureApiClient$TaskInfo;", "sp", "Lcom/icq/wd/ui/screens/SP;", "actionLabel", "onAction", "onClaim", "(Lcom/kyant/backdrop/Backdrop;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;ILcom/icq/wd/service/SecureApiClient$TaskInfo;Lcom/icq/wd/ui/screens/SP;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TierBadge", HintConstants.AUTOFILL_HINT_NAME, "size", "Landroidx/compose/ui/unit/Dp;", "TierBadge-6a0pyJM", "(ILjava/lang/String;FLandroidx/compose/runtime/Composer;II)V", "ChestArt", "opened", "", "ChestArt-ziNgDLE", "(ZFLandroidx/compose/runtime/Composer;I)V", "fillStar", "drawScope", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "cx", "", "cy", "r", TtmlNode.ATTR_TTS_COLOR, "fillStar-xwkQ0AY", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFFJ)V", "MedalArt", TtmlNode.ATTR_ID, "unlocked", "MedalArt-TDGSqEk", "(Ljava/lang/String;ZFLandroidx/compose/runtime/Composer;I)V", "drawStar", "drawStar-xwkQ0AY", "PromoInput", "hint", "value", "onChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "keyboardType", "Landroidx/compose/ui/text/input/KeyboardType;", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "onDone", "multiline", "PromoInput-T-CDXwo", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/icq/wd/ui/screens/SP;Landroidx/compose/ui/Modifier;IILkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "StatCell", "label", "unit", "(Ljava/lang/String;ILjava/lang/String;Landroidx/compose/ui/Modifier;Lcom/icq/wd/ui/screens/SP;Landroidx/compose/runtime/Composer;I)V", "app", "snap", "Lcom/icq/wd/service/TaskCenterManager$TaskSnapshot;", "pendingOnline", "spinning", "prizeResult", "Lcom/icq/wd/service/SecureApiClient$PrizeInfo;", "medalInfo", NotificationCompat.CATEGORY_PROMO, "Lcom/icq/wd/service/SecureApiClient$PromoState;", "showPromoForm", "promoPlatform", "promoUrl", "promoNick", "promoNote", "promoSubmitting", "armWithdraw", "fb", "Lcom/icq/wd/service/SecureApiClient$FeedbackState;", "showFbForm", "fbType", "fbContent", "fbContact", "fbSubmitting", "armFbWithdraw", "shine", "pulseT", "twinkle"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TaskCenterScreenKt {
    private static final RoundedCornerShape CapsuleShape = RoundedCornerShapeKt.RoundedCornerShape(50);
    private static final List<String> WHEEL_LABELS = CollectionsKt.listOf((Object[]) new String[]{"金币×10", "金币×20", "金币×50", "金币×100", "卡密+1天", "卡密+3天", "限定皮肤", "幸运勋章", "金币×5"});
    private static final List<String> RANK_NAMES = CollectionsKt.listOf((Object[]) new String[]{"青铜", "白银", "黄金", "铂金", "钻石", "星耀", "王者"});
    private static final List<String> PROMO_PLATFORMS = CollectionsKt.listOf((Object[]) new String[]{"抖音", "快手", "B站", "小红书", "YouTube", "其它"});
    private static final List<String> FEEDBACK_TYPES = CollectionsKt.listOf((Object[]) new String[]{"功能建议", "BUG反馈", "体验优化", "其它"});
    private static final Regex SHARE_URL_REGEX = new Regex("https?://[A-Za-z0-9\\-._~:/?#\\[\\]@!$&'()*+,;=%]+", RegexOption.IGNORE_CASE);
    private static final List<MedalInfo> MEDAL_CATALOG = CollectionsKt.listOf((Object[]) new MedalInfo[]{new MedalInfo("launch_first", "初次启程", "启动应用即解锁"), new MedalInfo("launch_7", "七日征程", "累计启动 7 天"), new MedalInfo("inject_first", "首次注入", "完成第一次注入"), new MedalInfo("inject_10", "注入达人", "累计注入 10 次"), new MedalInfo("inject_50", "注入宗师", "累计注入 50 次"), new MedalInfo("share_first", "分享先锋", "完成第一次分享"), new MedalInfo("share_10", "传火者", "累计分享 10 次"), new MedalInfo("chest_first", "开箱新手", "开出第一个宝箱"), new MedalInfo("chest_10", "宝箱猎人", "累计开出 10 个宝箱"), new MedalInfo("wheel_10", "转盘常客", "累计抽奖 10 次"), new MedalInfo("lucky_star", "幸运之星", "转盘抽中限定勋章"), new MedalInfo("rank_gold", "黄金战将", "段位达到黄金"), new MedalInfo("rank_king", "王者无敌", "段位达到王者")});

    static final Unit ChestArt_ziNgDLE$lambda$318(boolean z, float f, int i, Composer composer, int i2) {
        m8411ChestArtziNgDLE(z, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DailyTaskRow$lambda$303(Backdrop backdrop, Function2 function2, String str, String str2, int i, SecureApiClient.TaskInfo taskInfo, SP sp, String str3, Function0 function0, Function0 function02, int i2, Composer composer, int i3) {
        DailyTaskRow(backdrop, function2, str, str2, i, taskInfo, sp, str3, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit MedalArt_TDGSqEk$lambda$333(String str, boolean z, float f, int i, Composer composer, int i2) {
        m8412MedalArtTDGSqEk(str, z, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PromoInput_T_CDXwo$lambda$341(String str, String str2, Function1 function1, SP sp, Modifier modifier, int i, int i2, Function0 function0, boolean z, int i3, int i4, Composer composer, int i5) {
        m8413PromoInputTCDXwo(str, str2, function1, sp, modifier, i, i2, function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    static final Unit StatCell$lambda$344(String str, int i, String str2, Modifier modifier, SP sp, int i2, Composer composer, int i3) {
        StatCell(str, i, str2, modifier, sp, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$291(Backdrop backdrop, Function0 function0, int i, int i2, Composer composer, int i3) {
        TaskCenterScreen(backdrop, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TierBadge_6a0pyJM$lambda$310(int i, String str, float f, int i2, int i3, Composer composer, int i4) {
        m8414TierBadge6a0pyJM(i, str, f, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x11df  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x11ff  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x125d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x1269  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x12ff  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x1379  */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x126d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x120a  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x1370  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TaskCenterScreen(final com.kyant.backdrop.Backdrop r87, kotlin.jvm.functions.Function0<kotlin.Unit> r88, androidx.compose.runtime.Composer r89, final int r90, final int r91) {
        /*
            Method dump skipped, instructions count: 4998
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskCenterScreen$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TaskCenterScreen$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final SecureApiClient.PrizeInfo TaskCenterScreen$lambda$12(MutableState<SecureApiClient.PrizeInfo> mutableState) {
        return mutableState.getValue();
    }

    private static final MedalInfo TaskCenterScreen$lambda$15(MutableState<MedalInfo> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TaskCenterScreen$toastErr(Context context, TaskCenterManager.TaskSnapshot taskSnapshot) {
        if (StringsKt.isBlank(taskSnapshot.getError())) {
            return false;
        }
        CustomToast.INSTANCE.show(context, taskSnapshot.getError());
        return true;
    }

    private static final void TaskCenterScreen$doClaim(CoroutineScope coroutineScope, Context context, String str) {
        AppSfx.INSTANCE.playKey();
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TaskCenterScreenKt$TaskCenterScreen$doClaim$1(context, str, null), 3, null);
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$21$lambda$20$lambda$19$lambda$18(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Gold.INSTANCE.m8422getGold0d7_KjU(), Size.m4562getMinDimensionimpl(Canvas.mo5313getSizeNHjbRc()) / 2.0f, 0L, 0.0f, null, null, 0, 124, null);
        DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null), (Size.m4562getMinDimensionimpl(Canvas.mo5313getSizeNHjbRc()) / 2.0f) - Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(2.2f)), 0L, 0.0f, new Stroke(Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.4f)), 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
        return Unit.INSTANCE;
    }

    private static final boolean TaskCenterScreen$lambda$290$lambda$269$lambda$24(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskCenterScreen$lambda$290$lambda$269$lambda$25(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TaskCenterScreen$lambda$290$lambda$269$lambda$27(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String TaskCenterScreen$lambda$290$lambda$269$lambda$30(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TaskCenterScreen$lambda$290$lambda$269$lambda$33(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TaskCenterScreen$lambda$290$lambda$269$lambda$36(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean TaskCenterScreen$lambda$290$lambda$269$lambda$39(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskCenterScreen$lambda$290$lambda$269$lambda$40(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TaskCenterScreen$lambda$290$lambda$269$lambda$42(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskCenterScreen$lambda$290$lambda$269$lambda$43(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TaskCenterScreen$lambda$290$lambda$269$lambda$46(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskCenterScreen$lambda$290$lambda$269$lambda$47(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TaskCenterScreen$lambda$290$lambda$269$lambda$49(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String TaskCenterScreen$lambda$290$lambda$269$lambda$52(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TaskCenterScreen$lambda$290$lambda$269$lambda$55(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean TaskCenterScreen$lambda$290$lambda$269$lambda$58(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskCenterScreen$lambda$290$lambda$269$lambda$59(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String TaskCenterScreen$lambda$290$lambda$269$lambda$61(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final void TaskCenterScreen$lambda$290$lambda$269$copyToClip(Context context, String str, String str2) {
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str2, str));
        CustomToast.INSTANCE.show(context, str2 + " 已复制");
    }

    private static final void TaskCenterScreen$lambda$290$lambda$269$doPromoSubmit(Context context, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7) {
        if (TaskCenterScreen$lambda$290$lambda$269$lambda$39(mutableState)) {
            return;
        }
        String extractUrl = extractUrl(StringsKt.trim((CharSequence) TaskCenterScreen$lambda$290$lambda$269$lambda$30(mutableState2)).toString());
        if (extractUrl.length() == 0) {
            CustomToast.INSTANCE.show(context, "请先粘贴作品链接");
        } else if (!StringsKt.startsWith$default(extractUrl, "http", false, 2, (Object) null)) {
            CustomToast.INSTANCE.show(context, "链接格式不正确，需要 http:// 或 https:// 开头");
        } else {
            TaskCenterScreen$lambda$290$lambda$269$lambda$40(mutableState, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TaskCenterScreenKt$TaskCenterScreen$4$1$doPromoSubmit$1(context, extractUrl, mutableState3, mutableState4, mutableState5, mutableState, mutableState6, mutableState2, mutableState7, null), 3, null);
        }
    }

    private static final void TaskCenterScreen$lambda$290$lambda$269$doFbSubmit(Context context, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, MutableState<String> mutableState6) {
        if (TaskCenterScreen$lambda$290$lambda$269$lambda$58(mutableState)) {
            return;
        }
        String obj = StringsKt.trim((CharSequence) TaskCenterScreen$lambda$290$lambda$269$lambda$52(mutableState2)).toString();
        if (obj.length() < 10) {
            CustomToast.INSTANCE.show(context, "反馈内容至少 10 个字，写具体一点更容易被采纳");
        } else {
            TaskCenterScreen$lambda$290$lambda$269$lambda$59(mutableState, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TaskCenterScreenKt$TaskCenterScreen$4$1$doFbSubmit$1(context, obj, mutableState3, mutableState4, mutableState, mutableState5, mutableState2, mutableState6, null), 3, null);
        }
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140(final SP sp, final Backdrop backdrop, final State state, final Context context, final CoroutineScope coroutineScope, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C332@13874L17,337@14089L35033,329@13756L35366:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-907413525, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:329)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -146032068, "CC(remember):TaskCenterScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda88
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(1436317757, true, new Function3() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda90
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139(SP.this, backdrop, state, context, coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    static final kotlin.Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139(com.icq.wd.ui.screens.SP r119, com.kyant.backdrop.Backdrop r120, androidx.compose.runtime.State r121, android.content.Context r122, kotlinx.coroutines.CoroutineScope r123, androidx.compose.runtime.MutableState r124, androidx.compose.runtime.MutableState r125, androidx.compose.runtime.MutableState r126, androidx.compose.runtime.MutableState r127, androidx.compose.runtime.MutableState r128, androidx.compose.runtime.MutableState r129, androidx.compose.runtime.MutableState r130, androidx.compose.foundation.layout.BoxScope r131, androidx.compose.runtime.Composer r132, int r133) {
        /*
            Method dump skipped, instructions count: 12835
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$86$lambda$75$lambda$73$lambda$72(SecureApiClient.PromoTicket promoTicket, Context context) {
        AppSfx.INSTANCE.playKey();
        TaskCenterScreen$lambda$290$lambda$269$copyToClip(context, promoTicket.getTicketNo(), "工单号");
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$86$lambda$78$lambda$77(Context context, SecureApiClient.PromoTicket promoTicket) {
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(promoTicket.getContentUrl())));
        } catch (Exception unused) {
            CustomToast.INSTANCE.show(context, "无法打开链接");
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$86$lambda$85$lambda$83$lambda$82(Context context, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2) {
        AppSfx.INSTANCE.playKey();
        if (!TaskCenterScreen$lambda$290$lambda$269$lambda$42(mutableState)) {
            TaskCenterScreen$lambda$290$lambda$269$lambda$43(mutableState, true);
            CustomToast.INSTANCE.show(context, "再点一次确认撤回（可改好链接重新提交）");
        } else {
            TaskCenterScreen$lambda$290$lambda$269$lambda$43(mutableState, false);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TaskCenterScreenKt$TaskCenterScreen$4$1$2$2$1$3$5$3$1$1(context, mutableState2, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$93$lambda$92$lambda$90$lambda$89(SecureApiClient.PromoTicket promoTicket, Context context) {
        AppSfx.INSTANCE.playKey();
        TaskCenterScreen$lambda$290$lambda$269$copyToClip(context, promoTicket.getRewardCard(), "卡密");
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$100$lambda$97$lambda$96(MutableState mutableState) {
        AppSfx.INSTANCE.playKey();
        TaskCenterScreen$lambda$290$lambda$269$lambda$25(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$100$lambda$98(SP sp, RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C671@34309L477:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1224402005, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:671)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("重新提交作品", PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(9.0f), 1, null), new TextStyle(sp.getAccent(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 1, 0, null, null, composer, 1572918, 952);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$106$lambda$104$lambda$103(CoroutineScope coroutineScope, Context context) {
        AppSfx.INSTANCE.playKey();
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TaskCenterScreenKt$TaskCenterScreen$4$1$2$2$1$6$3$1$1(context, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$108$lambda$107(MutableState mutableState) {
        AppSfx.INSTANCE.playKey();
        TaskCenterScreen$lambda$290$lambda$269$lambda$25(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$129$lambda$116$lambda$115$lambda$113$lambda$111$lambda$110(String str, MutableState mutableState) {
        AppSfx.INSTANCE.playKey();
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$129$lambda$118$lambda$117(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(extractUrl(it));
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$129$lambda$120$lambda$119(Context context, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7) {
        TaskCenterScreen$lambda$290$lambda$269$doPromoSubmit(context, coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$129$lambda$125$lambda$122$lambda$121(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$129$lambda$125$lambda$124$lambda$123(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$129$lambda$127$lambda$126(Context context, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7) {
        TaskCenterScreen$lambda$290$lambda$269$doPromoSubmit(context, coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$129$lambda$128(MutableState mutableState, RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C848@44415L487:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1505068052, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:848)");
            }
            AppTextKt.m8326BasicTextRWo7tUw(TaskCenterScreen$lambda$290$lambda$269$lambda$39(mutableState) ? "提交中…" : "提交审核", PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(10.0f), 1, null), new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 1, 0, null, null, composer, 1573296, 952);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$140$lambda$139$lambda$138$lambda$137$lambda$136$lambda$134$lambda$133(SecureApiClient.PromoReward promoReward, Context context) {
        AppSfx.INSTANCE.playKey();
        TaskCenterScreen$lambda$290$lambda$269$copyToClip(context, promoReward.getCardKey(), "卡密");
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$186(final SP sp, final Backdrop backdrop, final State state, final CoroutineScope coroutineScope, final Context context, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C946@49590L17,951@49805L22415,943@49472L22748:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(78658452, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:943)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1718634587, "CC(remember):TaskCenterScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda9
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(1841557350, true, new Function3() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185(SP.this, backdrop, state, coroutineScope, context, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185(SP sp, Backdrop backdrop, State state, final CoroutineScope coroutineScope, final Context context, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, BoxScope GlassPanel, Composer composer, int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Object obj;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        float f;
        long m4738copywmQWz5c$default;
        long m4738copywmQWz5c$default2;
        String str14;
        String str15;
        String str16;
        int i2;
        final MutableState mutableState7;
        Object obj2;
        String str17;
        Modifier modifier;
        String str18;
        String str19;
        float f2;
        String str20;
        String str21;
        Object obj3;
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C952@49827L22375:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1841557350, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:952)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), Dp.m7522constructorimpl(14.0f));
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, -867734229, "C959@50156L1527,988@51754L200:TaskCenterScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1359024820, "C960@50238L799,974@51066L29,975@51124L533:TaskCenterScreen.kt#5tn54d");
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(BackgroundKt.background$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(36.0f)), RoundedCornerShapeKt.m1126RoundedCornerShape0680j_4(Dp.m7522constructorimpl(12.0f))), Brush.Companion.m4688linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1126RoundedCornerShape0680j_4(Dp.m7522constructorimpl(12.0f)));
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
            ComposerKt.sourceInformationMarkerStart(composer, -792402871, "C972@50955L52:TaskCenterScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("💡", null, new TextStyle(0L, TextUnitKt.getSp(17), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(11.0f)), composer, 6);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, weight$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 2018156500, "C976@51186L199,980@51418L209:TaskCenterScreen.kt#5tn54d");
            String str22 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            String str23 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            String str24 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            AppTextKt.m8326BasicTextRWo7tUw("你的建议 · 我们认真听", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("采纳一条 +" + TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getAdoptCoins() + " 金币 · 每日首次提交 +" + TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getDailyBonus() + " 金币", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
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
            AppTextKt.m8326BasicTextRWo7tUw("🎉 已有 " + TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getAdoptedCount() + " 条建议被采纳并发放了奖励", null, new TextStyle(sp.getAccent(), TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
            Composer composer2 = composer;
            if (!TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getLoaded()) {
                composer2.startReplaceGroup(-1274877306);
                ComposerKt.sourceInformation(composer2, "995@52093L150");
                AppTextKt.m8326BasicTextRWo7tUw("正在同步反馈状态…", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
                composer2 = composer;
                composer2.endReplaceGroup();
                str = "C72@3469L9:Box.kt#2w3rfo";
                str2 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                str3 = "C101@5233L9:Row.kt#2w3rfo";
                str4 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str5 = "CC(remember):TaskCenterScreen.kt#9igjgp";
            } else if (!Intrinsics.areEqual(TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getStatus(), "ok")) {
                composer2.startReplaceGroup(-1274867907);
                ComposerKt.sourceInformation(composer2, "1001@52341L1613");
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, 48);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str23);
                int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer2, companion2);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str24);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor5);
                } else {
                    composer2.useNode();
                }
                Composer m4009constructorimpl5 = Updater.m4009constructorimpl(composer2);
                Updater.m4017setimpl(m4009constructorimpl5, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1303275357, "C1004@52489L276,1015@53180L39,1017@53325L205,1009@52798L1126:TaskCenterScreen.kt#5tn54d");
                String message = TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getMessage();
                if (StringsKt.isBlank(message)) {
                    message = "反馈状态未同步";
                }
                str3 = "C101@5233L9:Row.kt#2w3rfo";
                str4 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                AppTextKt.m8326BasicTextRWo7tUw(message, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), new TextStyle(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8418getDanger0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1016);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                RoundedCornerShape roundedCornerShape = CapsuleShape;
                Modifier m275borderxT4_qwU2 = BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(companion3, roundedCornerShape), sp.getInset(), null, 2, null), Dp.m7522constructorimpl(0.8f), sp.getHairline(), roundedCornerShape);
                ComposerKt.sourceInformationMarkerStart(composer, 1704629842, "CC(remember):TaskCenterScreen.kt#9igjgp");
                Object rememberedValue = composer.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composer.updateRememberedValue(rememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 1704634648, "CC(remember):TaskCenterScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(context);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$151$lambda$149$lambda$148(CoroutineScope.this, context);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(m275borderxT4_qwU2, mutableInteractionSource, null, false, null, null, (Function0) rememberedValue2, 28, null), Dp.m7522constructorimpl(10.0f), Dp.m7522constructorimpl(4.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str23);
                int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN42);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str24);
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
                Updater.m4017setimpl(m4009constructorimpl6, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -778163211, "C1023@53689L201:TaskCenterScreen.kt#5tn54d");
                str = "C72@3469L9:Box.kt#2w3rfo";
                str5 = "CC(remember):TaskCenterScreen.kt#9igjgp";
                str2 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                AppTextKt.m8326BasicTextRWo7tUw("重试", null, new TextStyle(sp.getAccent(), TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
                composer2 = composer;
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
                composer2.endReplaceGroup();
            } else {
                str = "C72@3469L9:Box.kt#2w3rfo";
                str2 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                str3 = "C101@5233L9:Row.kt#2w3rfo";
                str4 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str5 = "CC(remember):TaskCenterScreen.kt#9igjgp";
                if (StringsKt.isBlank(TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getBlockReason())) {
                    composer2.startReplaceGroup(-918172718);
                } else {
                    composer2.startReplaceGroup(-1274814358);
                    ComposerKt.sourceInformation(composer2, "1031@54060L154");
                    AppTextKt.m8326BasicTextRWo7tUw(TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getBlockReason(), null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
                    composer2 = composer;
                }
                composer2.endReplaceGroup();
            }
            if (!Intrinsics.areEqual(TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getStatus(), "ok") || !StringsKt.isBlank(TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getBlockReason()) || TaskCenterScreen$lambda$290$lambda$269$lambda$46(mutableState)) {
                str6 = str5;
                obj = null;
                composer2.startReplaceGroup(-918172718);
            } else {
                composer2.startReplaceGroup(-864169447);
                ComposerKt.sourceInformation(composer2, "1040@54487L142,1039@54431L902,1057@55362L190");
                long m8422getGold0d7_KjU = Gold.INSTANCE.m8422getGold0d7_KjU();
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer2, -1274800706, str5);
                Object rememberedValue3 = composer2.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$153$lambda$152(MutableState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str6 = str5;
                obj = null;
                LiquidButtonKt.m8339LiquidButtoncm3T3N0((Function0) rememberedValue3, backdrop, fillMaxWidth$default, false, 0L, m8422getGold0d7_KjU, 0.0f, null, ComposableSingletons$TaskCenterScreenKt.INSTANCE.m8366getLambda$20919990$app(), composer2, 100860294, 216);
                AppTextKt.m8326BasicTextRWo7tUw("今日还可提交 " + TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getDailyLeft() + " 条 · 采纳后金币自动到账 · 写得越具体越容易被采纳", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            if (!TaskCenterScreen$lambda$290$lambda$269$lambda$46(mutableState) || !Intrinsics.areEqual(TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getStatus(), "ok")) {
                str7 = str23;
                str8 = str24;
                str9 = str6;
                str10 = str3;
                str11 = str4;
                str12 = str;
                str13 = str2;
                f = 0.0f;
                composer2.startReplaceGroup(-918172718);
            } else {
                composer2.startReplaceGroup(-862732380);
                ComposerKt.sourceInformation(composer2, "1065@55715L6390");
                Arrangement.HorizontalOrVertical m688spacedBy0680j_42 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(8.0f));
                String str25 = str22;
                char c = 17775;
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, str25);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(m688spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str23);
                int hashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier7 = ComposedModifierKt.materializeModifier(composer2, companion4);
                Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str24);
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
                ComposerKt.sourceInformationMarkerStart(composer2, -860097427, "C1112@58804L28,1115@58988L16,1109@58622L542,1120@59274L1119,1142@60608L18,1139@60426L415,1149@60935L16,1154@61290L556,1148@60875L971,1164@61879L196:TaskCenterScreen.kt#5tn54d");
                composer2.startReplaceGroup(387894237);
                ComposerKt.sourceInformation(composer2, "*1068@55937L2617");
                for (List<String> list : CollectionsKt.chunked(FEEDBACK_TYPES, 2)) {
                    float f3 = 0.0f;
                    int i3 = 1;
                    Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj);
                    Arrangement.HorizontalOrVertical m688spacedBy0680j_43 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(6.0f));
                    String str26 = str4;
                    ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str26);
                    char c2 = 6;
                    MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(m688spacedBy0680j_43, Alignment.INSTANCE.getTop(), composer2, 6);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str23);
                    int hashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap8 = composer2.getCurrentCompositionLocalMap();
                    Modifier materializeModifier8 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default2);
                    Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str24);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor8);
                    } else {
                        composer2.useNode();
                    }
                    Composer m4009constructorimpl8 = Updater.m4009constructorimpl(composer2);
                    Updater.m4017setimpl(m4009constructorimpl8, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4017setimpl(m4009constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4013initimpl(m4009constructorimpl8, Integer.valueOf(hashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4015reconcileimpl(m4009constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4017setimpl(m4009constructorimpl8, materializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    String str27 = str3;
                    char c3 = 55029;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str27);
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042029021, "C:TaskCenterScreen.kt#5tn54d");
                    composer2.startReplaceGroup(-1351859301);
                    ComposerKt.sourceInformation(composer2, "*1085@57120L39,1087@57289L195,1074@56323L2053");
                    for (final String str28 : list) {
                        boolean areEqual = Intrinsics.areEqual(str28, TaskCenterScreen$lambda$290$lambda$269$lambda$49(mutableState2));
                        Modifier weight$default2 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
                        RoundedCornerShape roundedCornerShape2 = CapsuleShape;
                        Modifier m275borderxT4_qwU3 = BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(weight$default2, roundedCornerShape2), areEqual ? Gold.INSTANCE.m8422getGold0d7_KjU() : sp.getInset(), null, 2, null), Dp.m7522constructorimpl(0.8f), areEqual ? Gold.INSTANCE.m8425getGoldHighlight0d7_KjU() : sp.getHairline(), roundedCornerShape2);
                        String str29 = str6;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1522102086, str29);
                        Object rememberedValue4 = composer2.rememberedValue();
                        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                            composer2.updateRememberedValue(rememberedValue4);
                        }
                        MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) rememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1522107650, str29);
                        boolean changed = composer2.changed(str28);
                        Object rememberedValue5 = composer2.rememberedValue();
                        if (changed || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue5 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda39
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$172$lambda$161$lambda$160$lambda$158$lambda$156$lambda$155(str28, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue5);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(ClickableKt.m295clickableO2vRcR0$default(m275borderxT4_qwU3, mutableInteractionSource2, null, false, null, null, (Function0) rememberedValue5, 28, null), f3, Dp.m7522constructorimpl(6.0f), i3, obj);
                        Alignment center2 = Alignment.INSTANCE.getCenter();
                        String str30 = str2;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, str30);
                        MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                        String str31 = str25;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str23);
                        int hashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap9 = composer2.getCurrentCompositionLocalMap();
                        Modifier materializeModifier9 = ComposedModifierKt.materializeModifier(composer2, m820paddingVpY3zN4$default);
                        Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str24);
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor9);
                        } else {
                            composer2.useNode();
                        }
                        Composer m4009constructorimpl9 = Updater.m4009constructorimpl(composer2);
                        Updater.m4017setimpl(m4009constructorimpl9, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4017setimpl(m4009constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4013initimpl(m4009constructorimpl9, Integer.valueOf(hashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4015reconcileimpl(m4009constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4017setimpl(m4009constructorimpl9, materializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                        String str32 = str;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, str32);
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 971091904, "C1094@57744L586:TaskCenterScreen.kt#5tn54d");
                        long m8440getTextOnGold0d7_KjU = areEqual ? Gold.INSTANCE.m8440getTextOnGold0d7_KjU() : sp.getContent();
                        long sp2 = TextUnitKt.getSp(10.5d);
                        FontWeight.Companion companion5 = FontWeight.INSTANCE;
                        str2 = str30;
                        str6 = str29;
                        AppTextKt.m8326BasicTextRWo7tUw(str28, null, new TextStyle(m8440getTextOnGold0d7_KjU, sp2, areEqual ? companion5.getBold() : companion5.getNormal(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 1, 0, null, null, composer, 1572864, 954);
                        composer2 = composer;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        f3 = 0.0f;
                        i3 = 1;
                        str = str32;
                        str25 = str31;
                        c3 = 55029;
                        str24 = str24;
                        str23 = str23;
                        c2 = c2;
                        str27 = str27;
                        str26 = str26;
                        obj = null;
                    }
                    String str33 = str23;
                    String str34 = str24;
                    String str35 = str27;
                    String str36 = str25;
                    String str37 = str26;
                    String str38 = str6;
                    String str39 = str;
                    String str40 = str2;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1351789112);
                    ComposerKt.sourceInformation(composer2, "*1105@58487L27");
                    int size = 2 - list.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    str = str39;
                    str25 = str36;
                    c = 17775;
                    str24 = str34;
                    str23 = str33;
                    str2 = str40;
                    str3 = str35;
                    str4 = str37;
                    str6 = str38;
                    obj = null;
                }
                String str41 = str23;
                String str42 = str24;
                String str43 = str25;
                String str44 = str6;
                String str45 = str3;
                String str46 = str4;
                String str47 = str;
                str13 = str2;
                composer2.endReplaceGroup();
                String TaskCenterScreen$lambda$290$lambda$269$lambda$52 = TaskCenterScreen$lambda$290$lambda$269$lambda$52(mutableState3);
                int m7152getDoneeUduSuo = ImeAction.INSTANCE.m7152getDoneeUduSuo();
                Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 387985156, str44);
                Object rememberedValue6 = composer2.rememberedValue();
                if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    mutableState7 = mutableState3;
                    rememberedValue6 = new Function1() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda40
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$172$lambda$163$lambda$162(MutableState.this, (String) obj4);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue6);
                } else {
                    mutableState7 = mutableState3;
                }
                Function1 function1 = (Function1) rememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 387991032, str44);
                boolean changedInstance2 = composer2.changedInstance(context) | composer2.changedInstance(coroutineScope);
                Object rememberedValue7 = composer2.rememberedValue();
                if (changedInstance2 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    str17 = str47;
                    modifier = fillMaxWidth$default3;
                    str18 = str44;
                    str19 = str43;
                    f2 = 0.0f;
                    str20 = str42;
                    str21 = str41;
                    obj3 = null;
                    obj2 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda41
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$172$lambda$165$lambda$164(context, coroutineScope, mutableState4, mutableState7, mutableState2, mutableState5, mutableState, mutableState6);
                        }
                    };
                    composer2.updateRememberedValue(obj2);
                } else {
                    str17 = str47;
                    modifier = fillMaxWidth$default3;
                    str18 = str44;
                    str20 = str42;
                    str21 = str41;
                    f2 = 0.0f;
                    obj3 = null;
                    obj2 = rememberedValue7;
                    str19 = str43;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                m8413PromoInputTCDXwo("说说你的建议或遇到的问题（至少 10 字）", TaskCenterScreen$lambda$290$lambda$269$lambda$52, function1, sp, modifier, 0, m7152getDoneeUduSuo, (Function0) obj2, true, composer, 102261126, 32);
                Modifier fillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f2, 1, obj3);
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, str46);
                MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
                String str48 = str21;
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str48);
                int hashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap10 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier10 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default4);
                Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                String str49 = str20;
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str49);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor10);
                } else {
                    composer.useNode();
                }
                Composer m4009constructorimpl10 = Updater.m4009constructorimpl(composer);
                Updater.m4017setimpl(m4009constructorimpl10, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl10, Integer.valueOf(hashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl10, materializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, str45);
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1695378864, "C1121@59352L528,1130@59917L442:TaskCenterScreen.kt#5tn54d");
                Object obj4 = obj3;
                str11 = str46;
                str22 = str19;
                str10 = str45;
                str7 = str48;
                AppTextKt.m8326BasicTextRWo7tUw(TaskCenterScreen$lambda$290$lambda$269$lambda$52(mutableState3).length() < 10 ? "内容至少 10 个字，写具体点更容易被采纳" : "字数够了 ✓ 提交后每日首条还有参与奖", RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), new TextStyle(TaskCenterScreen$lambda$290$lambda$269$lambda$52(mutableState3).length() < 10 ? sp.getDim() : Gold.INSTANCE.m8436getSuccess0d7_KjU(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1016);
                AppTextKt.m8326BasicTextRWo7tUw(TaskCenterScreen$lambda$290$lambda$269$lambda$52(mutableState3).length() + "/10", null, new TextStyle(TaskCenterScreen$lambda$290$lambda$269$lambda$52(mutableState3).length() < 10 ? Gold.INSTANCE.m8418getDanger0d7_KjU() : Gold.INSTANCE.m8436getSuccess0d7_KjU(), TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                String TaskCenterScreen$lambda$290$lambda$269$lambda$55 = TaskCenterScreen$lambda$290$lambda$269$lambda$55(mutableState5);
                int m7154getNexteUduSuo = ImeAction.INSTANCE.m7154getNexteUduSuo();
                Modifier fillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj4);
                String str50 = str18;
                ComposerKt.sourceInformationMarkerStart(composer, 388042874, str50);
                Object rememberedValue8 = composer.rememberedValue();
                if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = new Function1() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$172$lambda$168$lambda$167(MutableState.this, (String) obj5);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                m8413PromoInputTCDXwo("联系方式（选填 · QQ/微信，方便回访）", TaskCenterScreen$lambda$290$lambda$269$lambda$55, (Function1) rememberedValue8, sp, fillMaxWidth$default5, 0, m7154getNexteUduSuo, null, false, composer, 1597830, 416);
                boolean z = !TaskCenterScreen$lambda$290$lambda$269$lambda$58(mutableState4);
                long m4738copywmQWz5c$default3 = Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), TaskCenterScreen$lambda$290$lambda$269$lambda$58(mutableState4) ? 0.55f : 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                Modifier fillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj4);
                ComposerKt.sourceInformationMarkerStart(composer, 388053336, str50);
                boolean changedInstance3 = composer.changedInstance(context) | composer.changedInstance(coroutineScope);
                Object rememberedValue9 = composer.rememberedValue();
                if (changedInstance3 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    Function0 function0 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$172$lambda$170$lambda$169(context, coroutineScope, mutableState4, mutableState3, mutableState2, mutableState5, mutableState, mutableState6);
                        }
                    };
                    composer.updateRememberedValue(function0);
                    rememberedValue9 = function0;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                f = 0.0f;
                str8 = str49;
                str12 = str17;
                str9 = str50;
                LiquidButtonKt.m8339LiquidButtoncm3T3N0((Function0) rememberedValue9, backdrop, fillMaxWidth$default6, z, 0L, m4738copywmQWz5c$default3, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-808885891, true, new Function3() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj5, Object obj6, Object obj7) {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$172$lambda$171(MutableState.this, (RowScope) obj5, (Composer) obj6, ((Integer) obj7).intValue());
                    }
                }, composer, 54), composer, 100663680, 208);
                composer2 = composer;
                AppTextKt.m8326BasicTextRWo7tUw("今日还可提交 " + TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getDailyLeft() + " 条 · 撤回「处理中」的反馈可释放今日额度", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 0, 1018);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
            if (TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getList().isEmpty()) {
                composer2.startReplaceGroup(-918172718);
            } else {
                composer2.startReplaceGroup(-856127272);
                ComposerKt.sourceInformation(composer2, "1173@62264L12,1174@62305L589,1317@71988L166");
                SettingsScreenKt.m8396HairLinerAjV9yQ(sp, f, composer2, 0, 2);
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                String str51 = str11;
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str51);
                Modifier.Companion companion6 = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composer2, 48);
                String str52 = str7;
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str52);
                int hashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap11 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier11 = ComposedModifierKt.materializeModifier(composer2, companion6);
                Function0<ComposeUiNode> constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                String str53 = str8;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str53);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor11);
                } else {
                    composer2.useNode();
                }
                Composer m4009constructorimpl11 = Updater.m4009constructorimpl(composer2);
                Updater.m4017setimpl(m4009constructorimpl11, rowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl11, Integer.valueOf(hashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl11, materializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                String str54 = str10;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str54);
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1563364113, "C1175@62391L279,1180@62703L161:TaskCenterScreen.kt#5tn54d");
                String str55 = str51;
                int i5 = -1159599143;
                String str56 = str54;
                String str57 = str53;
                AppTextKt.m8326BasicTextRWo7tUw("📮 我的反馈（" + TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getList().size() + "）", RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), new TextStyle(sp.getContent(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 0, 1016);
                composer2 = composer;
                AppTextKt.m8326BasicTextRWo7tUw("采纳后金币自动到账", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 6, 1018);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.startReplaceGroup(-1274521612);
                ComposerKt.sourceInformation(composer2, "*1187@63052L8877");
                for (final SecureApiClient.FeedbackItem feedbackItem : TaskCenterScreen$lambda$290$lambda$269$lambda$44(state).getList()) {
                    boolean areEqual2 = Intrinsics.areEqual(feedbackItem.getStatus(), "pending");
                    Modifier clip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f)));
                    String status = feedbackItem.getStatus();
                    if (Intrinsics.areEqual(status, "adopted")) {
                        m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8436getSuccess0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        m4738copywmQWz5c$default = Intrinsics.areEqual(status, "rejected") ? Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8418getDanger0d7_KjU(), 0.06f, 0.0f, 0.0f, 0.0f, 14, null) : sp.getInset();
                    }
                    Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(clip, m4738copywmQWz5c$default, null, 2, null);
                    float m7522constructorimpl = Dp.m7522constructorimpl(0.8f);
                    String status2 = feedbackItem.getStatus();
                    if (Intrinsics.areEqual(status2, "adopted")) {
                        m4738copywmQWz5c$default2 = Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8436getSuccess0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        m4738copywmQWz5c$default2 = Intrinsics.areEqual(status2, "rejected") ? Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8418getDanger0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, null) : sp.getHairline();
                    }
                    Modifier m819paddingVpY3zN43 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(m264backgroundbw27NRU$default, m7522constructorimpl, m4738copywmQWz5c$default2, SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f))), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(10.0f));
                    Arrangement.HorizontalOrVertical m688spacedBy0680j_44 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(5.0f));
                    String str58 = str22;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, str58);
                    MeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(m688spacedBy0680j_44, Alignment.INSTANCE.getStart(), composer2, 6);
                    ComposerKt.sourceInformationMarkerStart(composer2, i5, str52);
                    int hashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap12 = composer2.getCurrentCompositionLocalMap();
                    Modifier materializeModifier12 = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN43);
                    Function0<ComposeUiNode> constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str57);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor12);
                    } else {
                        composer2.useNode();
                    }
                    Composer m4009constructorimpl12 = Updater.m4009constructorimpl(composer2);
                    Updater.m4017setimpl(m4009constructorimpl12, columnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4017setimpl(m4009constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4013initimpl(m4009constructorimpl12, Integer.valueOf(hashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4015reconcileimpl(m4009constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4017setimpl(m4009constructorimpl12, materializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1265127557, "C1211@64555L1976,1241@66615L326,1261@67879L4016:TaskCenterScreen.kt#5tn54d");
                    Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                    String str59 = str55;
                    ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str59);
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    MeasurePolicy rowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composer2, 48);
                    ComposerKt.sourceInformationMarkerStart(composer2, i5, str52);
                    int hashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap13 = composer2.getCurrentCompositionLocalMap();
                    Modifier materializeModifier13 = ComposedModifierKt.materializeModifier(composer2, companion7);
                    Function0<ComposeUiNode> constructor13 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str57);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor13);
                    } else {
                        composer2.useNode();
                    }
                    Composer m4009constructorimpl13 = Updater.m4009constructorimpl(composer2);
                    Updater.m4017setimpl(m4009constructorimpl13, rowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4017setimpl(m4009constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4013initimpl(m4009constructorimpl13, Integer.valueOf(hashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4015reconcileimpl(m4009constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4017setimpl(m4009constructorimpl13, materializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                    String str60 = str56;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str60);
                    RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 321757903, "C1212@64649L787,1224@65477L27:TaskCenterScreen.kt#5tn54d");
                    Modifier.Companion companion8 = Modifier.INSTANCE;
                    RoundedCornerShape roundedCornerShape3 = CapsuleShape;
                    String str61 = str57;
                    Modifier m819paddingVpY3zN44 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(companion8, roundedCornerShape3), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(0.8f), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), roundedCornerShape3), Dp.m7522constructorimpl(8.0f), Dp.m7522constructorimpl(3.0f));
                    String str62 = str13;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, str62);
                    MeasurePolicy maybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer2, i5, str52);
                    int hashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap14 = composer2.getCurrentCompositionLocalMap();
                    Modifier materializeModifier14 = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN44);
                    Function0<ComposeUiNode> constructor14 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str61);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor14);
                    } else {
                        composer2.useNode();
                    }
                    Composer m4009constructorimpl14 = Updater.m4009constructorimpl(composer2);
                    Updater.m4017setimpl(m4009constructorimpl14, maybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4017setimpl(m4009constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4013initimpl(m4009constructorimpl14, Integer.valueOf(hashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4015reconcileimpl(m4009constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4017setimpl(m4009constructorimpl14, materializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                    String str63 = str12;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, str63);
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 374778201, "C1219@65166L228:TaskCenterScreen.kt#5tn54d");
                    String str64 = str62;
                    AppTextKt.m8326BasicTextRWo7tUw(feedbackItem.getType(), null, new TextStyle(sp.getAccent(), TextUnitKt.getSp(9), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 0, 1018);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                    String status3 = feedbackItem.getStatus();
                    if (Intrinsics.areEqual(status3, "pending")) {
                        composer2.startReplaceGroup(980240172);
                        ComposerKt.sourceInformation(composer2, "1226@65623L236");
                        AppTextKt.m8326BasicTextRWo7tUw("● 处理中…", null, new TextStyle(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), TextUnitKt.getSp(9), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 390, 1018);
                        composer2.endReplaceGroup();
                    } else if (Intrinsics.areEqual(status3, "adopted")) {
                        composer2.startReplaceGroup(980249597);
                        ComposerKt.sourceInformation(composer2, "1230@65917L253");
                        AppTextKt.m8326BasicTextRWo7tUw("✓ 已采纳 +" + feedbackItem.getRewardCoins() + " 金币", null, new TextStyle(Gold.INSTANCE.m8436getSuccess0d7_KjU(), TextUnitKt.getSp(9), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(980259364);
                        ComposerKt.sourceInformation(composer2, "1234@66223L228");
                        AppTextKt.m8326BasicTextRWo7tUw("✕ 未采纳", null, new TextStyle(Gold.INSTANCE.m8418getDanger0d7_KjU(), TextUnitKt.getSp(9), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 390, 1018);
                        composer.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer2 = composer;
                    AppTextKt.m8326BasicTextRWo7tUw(feedbackItem.getContent(), null, new TextStyle(Color.m4738copywmQWz5c$default(sp.getContent(), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 6, 0, null, null, composer2, 1597440, 938);
                    if (!Intrinsics.areEqual(feedbackItem.getStatus(), "adopted") || StringsKt.isBlank(feedbackItem.getAdminNote())) {
                        composer2.startReplaceGroup(-1329394650);
                    } else {
                        composer2.startReplaceGroup(-1262827358);
                        ComposerKt.sourceInformation(composer2, "1249@67136L212");
                        AppTextKt.m8326BasicTextRWo7tUw("官方回复：" + feedbackItem.getAdminNote(), null, new TextStyle(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
                    }
                    composer2.endReplaceGroup();
                    if (!Intrinsics.areEqual(feedbackItem.getStatus(), "rejected")) {
                        composer2.startReplaceGroup(-1329394650);
                    } else {
                        composer2.startReplaceGroup(-1262469091);
                        ComposerKt.sourceInformation(composer2, "1255@67496L249");
                        String rejectReason = feedbackItem.getRejectReason();
                        if (StringsKt.isBlank(rejectReason)) {
                            rejectReason = "内容暂不符合要求";
                        }
                        AppTextKt.m8326BasicTextRWo7tUw("原因：" + ((Object) rejectReason), null, new TextStyle(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8418getDanger0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
                    }
                    composer2.endReplaceGroup();
                    Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str59);
                    Modifier.Companion companion9 = Modifier.INSTANCE;
                    MeasurePolicy rowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically5, composer2, 48);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str52);
                    int hashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap15 = composer2.getCurrentCompositionLocalMap();
                    Modifier materializeModifier15 = ComposedModifierKt.materializeModifier(composer2, companion9);
                    Function0<ComposeUiNode> constructor15 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str61);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor15);
                    } else {
                        composer2.useNode();
                    }
                    Composer m4009constructorimpl15 = Updater.m4009constructorimpl(composer2);
                    Updater.m4017setimpl(m4009constructorimpl15, rowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4017setimpl(m4009constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4013initimpl(m4009constructorimpl15, Integer.valueOf(hashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4015reconcileimpl(m4009constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4017setimpl(m4009constructorimpl15, materializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str60);
                    RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -68348352, "C1262@67973L286:TaskCenterScreen.kt#5tn54d");
                    AppTextKt.m8326BasicTextRWo7tUw(feedbackItem.getFbNo() + " · " + feedbackItem.getCreatedAt(), RowScope.weight$default(rowScopeInstance7, Modifier.INSTANCE, 1.0f, false, 2, null), new TextStyle(sp.getDim(), TextUnitKt.getSp(8.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 0, 1016);
                    if (areEqual2) {
                        composer2.startReplaceGroup(-68021613);
                        ComposerKt.sourceInformation(composer2, "1279@69213L39,1281@69382L1684,1269@68442L3373");
                        final boolean areEqual3 = Intrinsics.areEqual(TaskCenterScreen$lambda$290$lambda$269$lambda$61(mutableState6), feedbackItem.getFbNo());
                        Modifier m275borderxT4_qwU4 = BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, roundedCornerShape3), areEqual3 ? Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8418getDanger0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, null) : sp.getInset(), null, 2, null), Dp.m7522constructorimpl(0.8f), areEqual3 ? Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8418getDanger0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null) : sp.getHairline(), roundedCornerShape3);
                        String str65 = str9;
                        ComposerKt.sourceInformationMarkerStart(composer2, 690567710, str65);
                        Object rememberedValue10 = composer2.rememberedValue();
                        if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue10 = InteractionSourceKt.MutableInteractionSource();
                            composer2.updateRememberedValue(rememberedValue10);
                        }
                        MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) rememberedValue10;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, 690574763, str65);
                        boolean changed2 = composer2.changed(areEqual3) | composer2.changed(feedbackItem) | composer2.changedInstance(context) | composer2.changedInstance(coroutineScope);
                        Object rememberedValue11 = composer2.rememberedValue();
                        if (changed2 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            Function0 function02 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda46
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$183$lambda$182$lambda$181$lambda$179$lambda$178(areEqual3, feedbackItem, context, coroutineScope, mutableState6, mutableState2, mutableState3, mutableState);
                                }
                            };
                            composer2.updateRememberedValue(function02);
                            rememberedValue11 = function02;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier m819paddingVpY3zN45 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(m275borderxT4_qwU4, mutableInteractionSource3, null, false, null, null, (Function0) rememberedValue11, 28, null), Dp.m7522constructorimpl(9.0f), Dp.m7522constructorimpl(3.5f));
                        ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, str64);
                        MeasurePolicy maybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str52);
                        int hashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap16 = composer2.getCurrentCompositionLocalMap();
                        Modifier materializeModifier16 = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN45);
                        Function0<ComposeUiNode> constructor16 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str61);
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor16);
                        } else {
                            composer2.useNode();
                        }
                        Composer m4009constructorimpl16 = Updater.m4009constructorimpl(composer2);
                        Updater.m4017setimpl(m4009constructorimpl16, maybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4017setimpl(m4009constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4013initimpl(m4009constructorimpl16, Integer.valueOf(hashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4015reconcileimpl(m4009constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4017setimpl(m4009constructorimpl16, materializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, str63);
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1189470512, "C1304@71262L507:TaskCenterScreen.kt#5tn54d");
                        str15 = str63;
                        i2 = -1159599143;
                        str14 = str65;
                        str64 = str64;
                        str16 = str61;
                        AppTextKt.m8326BasicTextRWo7tUw(areEqual3 ? "再点一次撤回" : "撤回", null, new TextStyle(areEqual3 ? Gold.INSTANCE.m8418getDanger0d7_KjU() : sp.getDim(), TextUnitKt.getSp(9), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 0, 1018);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                    } else {
                        str14 = str9;
                        str15 = str63;
                        str16 = str61;
                        i2 = -1159599143;
                        composer2.startReplaceGroup(-135898965);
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
                    str55 = str59;
                    str22 = str58;
                    i5 = i2;
                    str13 = str64;
                    str12 = str15;
                    str56 = str60;
                    str57 = str16;
                    str9 = str14;
                }
                composer2.endReplaceGroup();
                AppTextKt.m8326BasicTextRWo7tUw("反馈仅用于产品改进 · 采纳奖励自动打入任务中心金币", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 6, 1018);
            }
            composer2.endReplaceGroup();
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
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$151$lambda$149$lambda$148(CoroutineScope coroutineScope, Context context) {
        AppSfx.INSTANCE.playKey();
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TaskCenterScreenKt$TaskCenterScreen$4$1$3$2$1$2$3$1$1(context, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$153$lambda$152(MutableState mutableState) {
        AppSfx.INSTANCE.playKey();
        TaskCenterScreen$lambda$290$lambda$269$lambda$47(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$172$lambda$161$lambda$160$lambda$158$lambda$156$lambda$155(String str, MutableState mutableState) {
        AppSfx.INSTANCE.playKey();
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$172$lambda$163$lambda$162(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(StringsKt.take(it, 500));
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$172$lambda$165$lambda$164(Context context, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6) {
        TaskCenterScreen$lambda$290$lambda$269$doFbSubmit(context, coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$172$lambda$168$lambda$167(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$172$lambda$170$lambda$169(Context context, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6) {
        TaskCenterScreen$lambda$290$lambda$269$doFbSubmit(context, coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$172$lambda$171(MutableState mutableState, RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C1155@61328L484:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-808885891, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1155)");
            }
            AppTextKt.m8326BasicTextRWo7tUw(TaskCenterScreen$lambda$290$lambda$269$lambda$58(mutableState) ? "提交中…" : "提交反馈", PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(10.0f), 1, null), new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 1, 0, null, null, composer, 1573296, 952);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$186$lambda$185$lambda$184$lambda$183$lambda$182$lambda$181$lambda$179$lambda$178(boolean z, SecureApiClient.FeedbackItem feedbackItem, Context context, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        AppSfx.INSTANCE.playKey();
        if (!z) {
            mutableState.setValue(feedbackItem.getFbNo());
            CustomToast.INSTANCE.show(context, "再点一次确认撤回（内容会填回输入框）");
        } else {
            mutableState.setValue("");
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TaskCenterScreenKt$TaskCenterScreen$4$1$3$2$1$6$1$3$2$1$1(context, feedbackItem, mutableState2, mutableState3, mutableState4, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$197(final SP sp, Backdrop backdrop, final SecureApiClient.TaskState taskState, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C1371@73815L17,1376@74030L3599,1368@73697L3932:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1962016653, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1368)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -7356220, "CC(remember):TaskCenterScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda80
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(-199117755, true, new Function3() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda81
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$197$lambda$196(SecureApiClient.TaskState.this, sp, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$197$lambda$196(SecureApiClient.TaskState taskState, SP sp, BoxScope GlassPanel, Composer composer, int i) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1377@74052L3559:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-199117755, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1377)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), Dp.m7522constructorimpl(14.0f));
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, 641670665, "C1383@74346L1543,1416@76145L876,1436@77047L209:TaskCenterScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(composer, 150997501, "C1384@74428L59,1385@74516L29,1386@74574L558,1396@75161L702:TaskCenterScreen.kt#5tn54d");
            m8414TierBadge6a0pyJM(taskState.getRankTier(), taskState.getRankTierName(), 0.0f, composer, 0, 4);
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
            ComposerKt.sourceInformationMarkerStart(composer, -766788196, "C1387@74636L210,1391@74879L223:TaskCenterScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(taskState.getRankTierName() + "段位", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("本周活跃 " + taskState.getWeekPoints() + " / " + taskState.getNextThreshold() + " · 距" + taskState.getNextName(), null, new TextStyle(sp.getDim(), TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Alignment.Horizontal end = Alignment.INSTANCE.getEnd();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion2);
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
            Updater.m4017setimpl(m4009constructorimpl4, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 403292243, "C1397@75239L158,1401@75430L403:TaskCenterScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("历史最高", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(8.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            List<String> list = RANK_NAMES;
            int bestTier = taskState.getBestTier();
            AppTextKt.m8326BasicTextRWo7tUw((bestTier < 0 || bestTier >= list.size()) ? "青铜" : list.get(bestTier), null, new TextStyle(tierColor(taskState.getBestTier()), TextUnitKt.getSp(12), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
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
            if (taskState.getNextThreshold() > 0) {
                f = 0.0f;
                f2 = RangesKt.coerceIn(taskState.getWeekPoints() / taskState.getNextThreshold(), 0.0f, 1.0f);
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            Modifier m850height3ABfNKs = SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, null), Dp.m7522constructorimpl(7.0f));
            RoundedCornerShape roundedCornerShape = CapsuleShape;
            Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(m850height3ABfNKs, roundedCornerShape), sp.getInset(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, m264backgroundbw27NRU$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1814516259, "C1423@76454L541:TaskCenterScreen.kt#5tn54d");
            BoxKt.Box(BackgroundKt.background$default(ClipKt.clip(SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, f2), Dp.m7522constructorimpl(7.0f)), roundedCornerShape), Brush.Companion.m4686horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(tierColor(taskState.getRankTier())), Color.m4729boximpl(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            AppTextKt.m8326BasicTextRWo7tUw("每周结算 · 本周达到下一段门槛升一段 · 低于本段门槛降一段（青铜不降）", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 2, 0, null, null, composer, 1572870, 954);
            if (taskState.getLastWeekPoints() <= 0) {
                composer.startReplaceGroup(567817907);
            } else {
                composer.startReplaceGroup(644520029);
                ComposerKt.sourceInformation(composer, "1442@77341L222");
                AppTextKt.m8326BasicTextRWo7tUw("上周活跃 " + taskState.getLastWeekPoints() + " 分 · 累计 " + taskState.getTotalPoints() + " 分", null, new TextStyle(Color.m4738copywmQWz5c$default(sp.getAccent(), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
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

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$216(final SP sp, final Backdrop backdrop, final SecureApiClient.TaskState taskState, final CoroutineScope coroutineScope, final Context context, final Function0 function0, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C1464@78132L17,1469@78347L3865,1461@78014L4198:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(292275538, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1461)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1703922147, "CC(remember):TaskCenterScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda3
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(2055174436, true, new Function3() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215(Backdrop.this, taskState, sp, coroutineScope, context, function0, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215(Backdrop backdrop, final SecureApiClient.TaskState taskState, SP sp, final CoroutineScope coroutineScope, final Context context, final Function0 function0, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1470@78369L3825:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2055174436, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1470)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -2143259244, "C1480@79001L169,1484@79210L21,1471@78427L830,1486@79282L12,1496@79886L123,1500@80049L21,1487@79319L777,1502@80121L12,1512@80720L1366,1535@82126L20,1503@80158L2014:TaskCenterScreen.kt#5tn54d");
            Function2<Composer, Integer, Unit> lambda$1867652132$app = ComposableSingletons$TaskCenterScreenKt.INSTANCE.getLambda$1867652132$app();
            SecureApiClient.TaskInfo taskInfo = taskState.getTasks().get("launch");
            int coins = taskInfo != null ? taskInfo.getCoins() : 20;
            SecureApiClient.TaskInfo taskInfo2 = taskState.getTasks().get("launch");
            ComposerKt.sourceInformationMarkerStart(composer, -2147332585, "CC(remember):TaskCenterScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda82
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215$lambda$214$lambda$202$lambda$201(CoroutineScope.this, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function02 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2147326045, "CC(remember):TaskCenterScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(context);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda83
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215$lambda$214$lambda$204$lambda$203(CoroutineScope.this, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DailyTaskRow(backdrop, lambda$1867652132$app, "启动应用", "打开 App 并联网验证通过即算完成", coins, taskInfo2, sp, "同步", function02, (Function0) rememberedValue2, composer, 12586416);
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            Function2<Composer, Integer, Unit> lambda$721768717$app = ComposableSingletons$TaskCenterScreenKt.INSTANCE.getLambda$721768717$app();
            SecureApiClient.TaskInfo taskInfo3 = taskState.getTasks().get("inject");
            int coins2 = taskInfo3 != null ? taskInfo3.getCoins() : 30;
            SecureApiClient.TaskInfo taskInfo4 = taskState.getTasks().get("inject");
            ComposerKt.sourceInformationMarkerStart(composer, -2147304311, "CC(remember):TaskCenterScreen.kt#9igjgp");
            boolean changed = composer.changed(function0);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda84
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215$lambda$214$lambda$206$lambda$205(Function0.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function03 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2147299197, "CC(remember):TaskCenterScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(coroutineScope) | composer.changedInstance(context);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda85
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215$lambda$214$lambda$208$lambda$207(CoroutineScope.this, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DailyTaskRow(backdrop, lambda$721768717$app, "注入一次", "成功注入任意方案一次", coins2, taskInfo4, sp, "去注入", function03, (Function0) rememberedValue4, composer, 12586416);
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            Function2<Composer, Integer, Unit> lambda$772812332$app = ComposableSingletons$TaskCenterScreenKt.INSTANCE.getLambda$772812332$app();
            SecureApiClient.TaskInfo taskInfo5 = taskState.getTasks().get("share");
            int coins3 = taskInfo5 != null ? taskInfo5.getCoins() : 15;
            SecureApiClient.TaskInfo taskInfo6 = taskState.getTasks().get("share");
            ComposerKt.sourceInformationMarkerStart(composer, -2147276380, "CC(remember):TaskCenterScreen.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(taskState) | composer.changedInstance(context) | composer.changedInstance(coroutineScope);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda86
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215$lambda$214$lambda$211$lambda$210(SecureApiClient.TaskState.this, context, coroutineScope);
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function0 function04 = (Function0) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2147232734, "CC(remember):TaskCenterScreen.kt#9igjgp");
            boolean changedInstance5 = composer.changedInstance(coroutineScope) | composer.changedInstance(context);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda87
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215$lambda$214$lambda$213$lambda$212(CoroutineScope.this, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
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

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215$lambda$214$lambda$202$lambda$201(CoroutineScope coroutineScope, Context context) {
        AppSfx.INSTANCE.playKey();
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TaskCenterScreenKt$TaskCenterScreen$4$1$7$2$1$1$1$1(context, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215$lambda$214$lambda$204$lambda$203(CoroutineScope coroutineScope, Context context) {
        TaskCenterScreen$doClaim(coroutineScope, context, "launch");
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215$lambda$214$lambda$206$lambda$205(Function0 function0) {
        AppSfx.INSTANCE.playKey();
        function0.invoke();
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215$lambda$214$lambda$208$lambda$207(CoroutineScope coroutineScope, Context context) {
        TaskCenterScreen$doClaim(coroutineScope, context, "inject");
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215$lambda$214$lambda$211$lambda$210(SecureApiClient.TaskState taskState, Context context, CoroutineScope coroutineScope) {
        AppSfx.INSTANCE.playKey();
        SecureApiClient.TaskInfo taskInfo = taskState.getTasks().get("share");
        boolean z = false;
        if (taskInfo != null && taskInfo.getDone()) {
            z = true;
        }
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(vj.d);
            intent.putExtra("android.intent.extra.TEXT", "我在用「ICQ极致」，注入超稳不闪退！\n官网（小宇.cn）: https://xn--9swo12g.shop/\n正版频道: 江雪.shop");
            context.startActivity(Intent.createChooser(intent, "分享给好友"));
        } catch (Exception unused) {
            CustomToast.INSTANCE.show(context, "无法打开分享面板");
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TaskCenterScreenKt$TaskCenterScreen$4$1$7$2$1$5$1$1(context, z, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$216$lambda$215$lambda$214$lambda$213$lambda$212(CoroutineScope coroutineScope, Context context) {
        TaskCenterScreen$doClaim(coroutineScope, context, "share");
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$241(final SP sp, final Backdrop backdrop, final SecureApiClient.TaskState taskState, final CoroutineScope coroutineScope, final Context context, final Animatable animatable, final MutableState mutableState, final MutableState mutableState2, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C1553@82697L17,1558@82912L13229,1550@82579L13562:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1748399567, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1550)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -879766782, "CC(remember):TaskCenterScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda0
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(14499331, true, new Function3() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240(SecureApiClient.TaskState.this, coroutineScope, context, animatable, backdrop, sp, mutableState, mutableState2, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240(final SecureApiClient.TaskState taskState, final CoroutineScope coroutineScope, final Context context, final Animatable animatable, Backdrop backdrop, SP sp, final MutableState mutableState, final MutableState mutableState2, BoxScope GlassPanel, Composer composer, int i) {
        long m4738copywmQWz5c$default;
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1559@82934L13189:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(14499331, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1559)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), Dp.m7522constructorimpl(16.0f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m688spacedBy0680j_4, centerHorizontally, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, -632956807, "C1566@83304L9789,1734@93171L1587,1765@95122L780,1733@93119L2783,1782@95928L173:TaskCenterScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1205845668, "C1571@83572L25,1572@83628L5068,1568@83411L5285,1660@88798L908,1660@88768L938,1687@90187L39,1689@90324L2204,1680@89776L3291:TaskCenterScreen.kt#5tn54d");
            Modifier m864size3ABfNKs = SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(240.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -238200896, "CC(remember):TaskCenterScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(animatable);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda73
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240$lambda$239$lambda$235$lambda$220$lambda$219(Animatable.this, (GraphicsLayerScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier graphicsLayer = GraphicsLayerModifierKt.graphicsLayer(m864size3ABfNKs, (Function1) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -238194061, "CC(remember):TaskCenterScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda74
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240$lambda$239$lambda$235$lambda$227$lambda$226((DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(graphicsLayer, (Function1) rememberedValue2, composer, 48);
            Modifier m864size3ABfNKs2 = SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(240.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -238032781, "CC(remember):TaskCenterScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda75
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240$lambda$239$lambda$235$lambda$230$lambda$229((DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(m864size3ABfNKs2, (Function1) rememberedValue3, composer, 54);
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(66.0f)), RoundedCornerShapeKt.getCircleShape()), Gold.INSTANCE.m8422getGold0d7_KjU(), null, 2, null), Dp.m7522constructorimpl(2.0f), Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
            ComposerKt.sourceInformationMarkerStart(composer, -237989202, "CC(remember):TaskCenterScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(rememberedValue4);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -237982653, "CC(remember):TaskCenterScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(context) | composer.changedInstance(animatable);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda76
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240$lambda$239$lambda$235$lambda$233$lambda$232(CoroutineScope.this, mutableState, context, animatable, mutableState2);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue5 = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m295clickableO2vRcR0$default = ClickableKt.m295clickableO2vRcR0$default(m275borderxT4_qwU, mutableInteractionSource, null, false, null, null, (Function0) rememberedValue5, 28, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m295clickableO2vRcR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1772186571, "C1722@92662L375:TaskCenterScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(TaskCenterScreen$lambda$9(mutableState) ? "…" : "GO", null, new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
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
            boolean z = !TaskCenterScreen$lambda$9(mutableState);
            if (taskState.getWheelFreeLeft() > 0) {
                m4738copywmQWz5c$default = Gold.INSTANCE.m8422getGold0d7_KjU();
            } else {
                m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), TaskCenterScreen$lambda$9(mutableState) ? 0.5f : 0.9f, 0.0f, 0.0f, 0.0f, 14, null);
            }
            long j = m4738copywmQWz5c$default;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -435755424, "CC(remember):TaskCenterScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(coroutineScope) | composer.changedInstance(context) | composer.changedInstance(animatable);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                Function0 function02 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda78
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240$lambda$239$lambda$237$lambda$236(CoroutineScope.this, mutableState, context, animatable, mutableState2);
                    }
                };
                composer.updateRememberedValue(function02);
                rememberedValue6 = function02;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LiquidButtonKt.m8339LiquidButtoncm3T3N0((Function0) rememberedValue6, backdrop, fillMaxWidth$default, z, 0L, j, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(996116066, true, new Function3() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda79
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240$lambda$239$lambda$238(SecureApiClient.TaskState.this, mutableState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 100663680, 208);
            AppTextKt.m8326BasicTextRWo7tUw("累计转动 " + taskState.getSpinsTotal() + " 次 · 金币可通过每日任务与宝箱获得", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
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

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240$lambda$239$lambda$235$lambda$220$lambda$219(Animatable animatable, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setRotationZ(((Number) animatable.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240$lambda$239$lambda$235$lambda$227$lambda$226(DrawScope Canvas) {
        long m8422getGold0d7_KjU;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32)) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L)) / 2.0f;
        float m4562getMinDimensionimpl = (Size.m4562getMinDimensionimpl(Canvas.mo5313getSizeNHjbRc()) / 2.0f) - Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(4.0f));
        List<String> list = WHEEL_LABELS;
        float size = 360.0f / list.size();
        boolean z = true;
        Paint paint = new Paint(1);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setFakeBoldText(true);
        paint.setColor(android.graphics.Color.rgb(24, 19, 10));
        paint.setTextSize(Canvas.mo404toPxR2X_6o(TextUnitKt.getSp(11)));
        int i = 0;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float f = (i2 * size) - 90.0f;
            boolean z2 = (i2 == 6 || i2 == 7) ? z : false;
            if (i2 == 6) {
                m8422getGold0d7_KjU = ColorKt.Color(4294437828L);
            } else if (i2 == 7) {
                m8422getGold0d7_KjU = ColorKt.Color(4293975710L);
            } else {
                m8422getGold0d7_KjU = i2 % 2 == 0 ? Gold.INSTANCE.m8422getGold0d7_KjU() : ColorKt.Color(4293449376L);
            }
            long m4486constructorimpl = Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat - m4562getMinDimensionimpl) << 32) | (Float.floatToRawIntBits(intBitsToFloat2 - m4562getMinDimensionimpl) & 4294967295L));
            float f2 = m4562getMinDimensionimpl * 2.0f;
            long m4554constructorimpl = Size.m4554constructorimpl((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L));
            boolean z3 = z;
            Paint paint2 = paint;
            float f3 = m4562getMinDimensionimpl;
            DrawScope.m5292drawArcyD3GUKo$default(Canvas, m8422getGold0d7_KjU, f, size, true, m4486constructorimpl, m4554constructorimpl, 0.0f, null, null, 0, 960, null);
            float f4 = size;
            double radians = Math.toRadians(f);
            long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(ColorKt.Color(4280556558L), 0.55f, 0.0f, 0.0f, 0.0f, 14, null);
            long m4486constructorimpl2 = Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L));
            double d = f3;
            float cos = intBitsToFloat + ((float) (Math.cos(radians) * d));
            DrawScope.m5299drawLineNGM6Ib0$default(Canvas, m4738copywmQWz5c$default, m4486constructorimpl2, Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat2 + ((float) (Math.sin(radians) * d))) & 4294967295L) | (Float.floatToRawIntBits(cos) << 32)), Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.5f)), 0, null, 0.0f, null, 0, 496, null);
            if (z2) {
                double radians2 = Math.toRadians(f + (f4 / 2.0f));
                long m4738copywmQWz5c$default2 = Color.m4738copywmQWz5c$default(ColorKt.Color(4286209064L), 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
                float f5 = Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(3.0f));
                float cos2 = intBitsToFloat + ((float) (Math.cos(radians2) * d * 0.3400000035762787d));
                DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, m4738copywmQWz5c$default2, f5, Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat2 + ((float) (Math.sin(radians2) * d * 0.3400000035762787d))) & 4294967295L) | (Float.floatToRawIntBits(cos2) << 32)), 0.0f, null, null, 0, 120, null);
            }
            m4562getMinDimensionimpl = f3;
            i2 = i3;
            z = z3;
            paint = paint2;
            size = f4;
        }
        Paint paint3 = paint;
        float f6 = m4562getMinDimensionimpl;
        float f7 = size;
        Iterator<T> it = WHEEL_LABELS.iterator();
        while (true) {
            int i4 = i;
            if (it.hasNext()) {
                Object next = it.next();
                i = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) next;
                float f8 = ((i4 * f7) - 90.0f) + (f7 / 2.0f);
                double radians3 = Math.toRadians(f8);
                double d2 = f6;
                float cos3 = intBitsToFloat + ((float) (Math.cos(radians3) * d2 * 0.6200000047683716d));
                float sin = intBitsToFloat2 + ((float) (Math.sin(radians3) * d2 * 0.6200000047683716d));
                DrawContext drawContext = Canvas.getDrawContext();
                long mo5234getSizeNHjbRc = drawContext.mo5234getSizeNHjbRc();
                drawContext.getCanvas().save();
                try {
                    DrawTransform transform = drawContext.getTransform();
                    transform.translate(cos3, sin);
                    transform.mo5240rotateUv8p0NA(f8, Offset.INSTANCE.m4510getZeroF1C5BW0());
                    Paint paint4 = paint3;
                    AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()).drawText(str, 0.0f, 0.0f, paint4);
                    drawContext.getCanvas().restore();
                    drawContext.mo5235setSizeuvyYCjk(mo5234getSizeNHjbRc);
                    paint3 = paint4;
                } catch (Throwable th) {
                    drawContext.getCanvas().restore();
                    drawContext.mo5235setSizeuvyYCjk(mo5234getSizeNHjbRc);
                    throw th;
                }
            } else {
                DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Gold.INSTANCE.m8428getHairlineStrong0d7_KjU(), f6, 0L, 0.0f, new Stroke(Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(3.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                float f9 = f6 * 0.3f;
                DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Gold.INSTANCE.m8437getSurface0d7_KjU(), f9, 0L, 0.0f, null, null, 0, 124, null);
                DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), f9, 0L, 0.0f, new Stroke(Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.5f)), 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                return Unit.INSTANCE;
            }
        }
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240$lambda$239$lambda$235$lambda$230$lambda$229(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32)) / 2.0f;
        float f = Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(20.0f));
        float f2 = Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(24.0f));
        float f3 = Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f));
        Path Path = AndroidPath_androidKt.Path();
        float f4 = f / 2.0f;
        Path.moveTo(intBitsToFloat - f4, f3);
        Path.lineTo(f4 + intBitsToFloat, f3);
        Path.lineTo(intBitsToFloat, f2 + f3);
        Path.close();
        float f5 = f3 + Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f));
        DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), f * 0.72f, Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L)), 0.0f, null, null, 0, 120, null);
        DrawScope.m5303drawPathLG529CI$default(Canvas, Path, Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240$lambda$239$lambda$235$lambda$233$lambda$232(CoroutineScope coroutineScope, MutableState mutableState, Context context, Animatable animatable, MutableState mutableState2) {
        if (!TaskCenterScreen$lambda$9(mutableState)) {
            AppSfx.INSTANCE.playKey();
            TaskCenterScreen$lambda$10(mutableState, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TaskCenterScreenKt$TaskCenterScreen$4$1$8$2$1$1$5$1$1(context, animatable, mutableState2, mutableState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240$lambda$239$lambda$237$lambda$236(CoroutineScope coroutineScope, MutableState mutableState, Context context, Animatable animatable, MutableState mutableState2) {
        if (!TaskCenterScreen$lambda$9(mutableState)) {
            AppSfx.INSTANCE.playKey();
            TaskCenterScreen$lambda$10(mutableState, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TaskCenterScreenKt$TaskCenterScreen$4$1$8$2$1$2$1$1(context, animatable, mutableState2, mutableState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$241$lambda$240$lambda$239$lambda$238(SecureApiClient.TaskState taskState, MutableState mutableState, RowScope LiquidButton, Composer composer, int i) {
        String str;
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C1766@95152L724:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(996116066, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1766)");
            }
            if (TaskCenterScreen$lambda$9(mutableState)) {
                str = "抽奖中…";
            } else {
                str = taskState.getWheelFreeLeft() > 0 ? "免费抽奖 ×" + taskState.getWheelFreeLeft() : "抽奖 · " + taskState.getWheelCost() + " 金币";
            }
            AppTextKt.m8326BasicTextRWo7tUw(str, PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(12.0f), 1, null), new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 1, 0, null, null, composer, 1573296, 952);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$250(final SP sp, final Backdrop backdrop, final SecureApiClient.TaskState taskState, final int i, final CoroutineScope coroutineScope, final Context context, ColumnScope PrefGroup, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C1806@96757L17,1811@96972L5171,1803@96639L5504:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(505892624, i2, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1803)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 831511585, "CC(remember):TaskCenterScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda52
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(-2026175774, true, new Function3() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$250$lambda$249(SecureApiClient.TaskState.this, sp, i, coroutineScope, context, backdrop, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$250$lambda$249(SecureApiClient.TaskState taskState, SP sp, int i, final CoroutineScope coroutineScope, final Context context, Backdrop backdrop, BoxScope GlassPanel, Composer composer, int i2) {
        float f;
        int i3;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer2, "C1812@96994L5131:TaskCenterScreen.kt#5tn54d");
        if (!composer2.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2026175774, i2, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1812)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), Dp.m7522constructorimpl(14.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m4009constructorimpl = Updater.m4009constructorimpl(composer2);
            Updater.m4017setimpl(m4009constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1930037200, "C1818@97282L50,1819@97357L29,1820@97411L4692:TaskCenterScreen.kt#5tn54d");
            m8411ChestArtziNgDLE(taskState.getChestOpened(), Dp.m7522constructorimpl(72.0f), composer2, 48);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(14.0f)), composer2, 6);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, weight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            ComposerKt.sourceInformationMarkerStart(composer2, 1180450797, "C:TaskCenterScreen.kt#5tn54d");
            if (taskState.getChestOpened()) {
                composer2.startReplaceGroup(1180346512);
                ComposerKt.sourceInformation(composer2, "1822@97576L194,1826@97803L167");
                f = 0.0f;
                AppTextKt.m8326BasicTextRWo7tUw("今日宝箱已开启", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 6, 1018);
                composer2 = composer;
                AppTextKt.m8326BasicTextRWo7tUw("明天再来 · 挂机照样攒进度", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 6, 1018);
                composer2.endReplaceGroup();
                i3 = 1;
            } else {
                f = 0.0f;
                composer2.startReplaceGroup(1180861019);
                ComposerKt.sourceInformation(composer2, "1832@98132L544,1843@98859L1009,1862@99901L282");
                int coerceAtLeast = RangesKt.coerceAtLeast(taskState.getChestNeed() - i, 0);
                AppTextKt.m8326BasicTextRWo7tUw(coerceAtLeast <= 0 ? "挂机已满 · 可以开箱了！" : "挂机进度 " + fmtClock(RangesKt.coerceAtMost(i, taskState.getChestNeed())) + " / " + fmtClock(taskState.getChestNeed()), null, new TextStyle(coerceAtLeast <= 0 ? Gold.INSTANCE.m8436getSuccess0d7_KjU() : sp.getContent(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 0, 1018);
                float coerceIn = RangesKt.coerceIn(i / taskState.getChestNeed(), 0.0f, 1.0f);
                Modifier m850height3ABfNKs = SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(7.0f));
                RoundedCornerShape roundedCornerShape = CapsuleShape;
                Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(m850height3ABfNKs, roundedCornerShape), sp.getInset(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, m264backgroundbw27NRU$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer2.useNode();
                }
                Composer m4009constructorimpl3 = Updater.m4009constructorimpl(composer2);
                Updater.m4017setimpl(m4009constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1875404157, "C1850@99224L610:TaskCenterScreen.kt#5tn54d");
                BoxKt.Box(BackgroundKt.background$default(ClipKt.clip(SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, coerceIn), Dp.m7522constructorimpl(7.0f)), roundedCornerShape), Brush.Companion.m4686horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Gold.INSTANCE.m8424getGoldDeep0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composer2, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                i3 = 1;
                AppTextKt.m8326BasicTextRWo7tUw(coerceAtLeast <= 0 ? "点右侧按钮开箱 · 50~200 金币" : "还需 " + (coerceAtLeast / 60) + " 分 " + (coerceAtLeast % 60) + " 秒（保持 App 在前台）", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 0, 1018);
                composer2.endReplaceGroup();
            }
            if (taskState.getChestOpened() || i < taskState.getChestNeed()) {
                composer2.startReplaceGroup(1083569658);
            } else {
                composer2.startReplaceGroup(1183122376);
                ComposerKt.sourceInformation(composer2, "1871@100393L817,1870@100333L1714");
                long m8422getGold0d7_KjU = Gold.INSTANCE.m8422getGold0d7_KjU();
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i3, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 176714617, "CC(remember):TaskCenterScreen.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(coroutineScope) | composer2.changedInstance(context);
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda66
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$250$lambda$249$lambda$248$lambda$247$lambda$246$lambda$245(CoroutineScope.this, context);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                LiquidButtonKt.m8339LiquidButtoncm3T3N0((Function0) rememberedValue, backdrop, fillMaxWidth$default, false, 0L, m8422getGold0d7_KjU, 0.0f, null, ComposableSingletons$TaskCenterScreenKt.INSTANCE.getLambda$516162315$app(), composer, 100860288, 216);
                composer2 = composer;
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
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$250$lambda$249$lambda$248$lambda$247$lambda$246$lambda$245(CoroutineScope coroutineScope, Context context) {
        AppSfx.INSTANCE.playKey();
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TaskCenterScreenKt$TaskCenterScreen$4$1$9$2$1$1$2$1$1(context, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$263(final SP sp, Backdrop backdrop, final SecureApiClient.TaskState taskState, final MutableState mutableState, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C1916@102564L17,1921@102779L3018,1913@102446L3351:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1534782481, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1913)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1752177344, "CC(remember):TaskCenterScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda1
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(228116417, true, new Function3() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$263$lambda$262(SP.this, taskState, mutableState, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$263$lambda$262(SP sp, SecureApiClient.TaskState taskState, final MutableState mutableState, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1922@102801L2978:TaskCenterScreen.kt#5tn54d");
        int i2 = 1;
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(228116417, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1922)");
            }
            Object obj = null;
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(14.0f));
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
            String str = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            int i3 = 6;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            int i4 = -1159599143;
            String str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = -553112988;
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            String str4 = "C89@4557L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1908194638, "C1966@105450L307:TaskCenterScreen.kt#5tn54d");
            composer.startReplaceGroup(-1308480212);
            ComposerKt.sourceInformation(composer, "*1929@103170L2229");
            for (List<MedalInfo> list : CollectionsKt.chunked(MEDAL_CATALOG, 4)) {
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i2, obj);
                Arrangement.HorizontalOrVertical m688spacedBy0680j_42 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(4.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer, i3);
                ComposerKt.sourceInformationMarkerStart(composer, i4, str2);
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, i5, str3);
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
                ComposerKt.sourceInformationMarkerStart(composer, 618916662, "C:TaskCenterScreen.kt#5tn54d");
                composer.startReplaceGroup(-534224086);
                ComposerKt.sourceInformation(composer, "*1940@103841L39,1942@103994L177,1935@103528L1717");
                for (final MedalInfo medalInfo : list) {
                    boolean contains = taskState.getMedals().contains(medalInfo.getId());
                    Modifier clip = ClipKt.clip(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(12.0f)));
                    ComposerKt.sourceInformationMarkerStart(composer, -1928965625, "CC(remember):TaskCenterScreen.kt#9igjgp");
                    Object rememberedValue = composer.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composer.updateRememberedValue(rememberedValue);
                    }
                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -1928960591, "CC(remember):TaskCenterScreen.kt#9igjgp");
                    boolean changed = composer.changed(medalInfo);
                    Object rememberedValue2 = composer.rememberedValue();
                    if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda54
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$263$lambda$262$lambda$261$lambda$260$lambda$259$lambda$257$lambda$255$lambda$254(MedalInfo.this, mutableState);
                            }
                        };
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(ClickableKt.m295clickableO2vRcR0$default(clip, mutableInteractionSource, null, false, null, null, (Function0) rememberedValue2, 28, null), 0.0f, Dp.m7522constructorimpl(6.0f), i2, obj);
                    Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composer, 1341605231, str);
                    MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
                    ComposerKt.sourceInformationMarkerStart(composer, i4, str2);
                    int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                    Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m820paddingVpY3zN4$default);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer, -553112988, str3);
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
                    ComposerKt.sourceInformationMarkerStart(composer, 2093002350, str4);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, -1454816524, "C1949@104414L57,1950@104512L29,1951@104582L625:TaskCenterScreen.kt#5tn54d");
                    m8412MedalArtTDGSqEk(medalInfo.getId(), contains, Dp.m7522constructorimpl(54.0f), composer, RendererCapabilities.DECODER_SUPPORT_MASK);
                    SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(4.0f)), composer, 6);
                    AppTextKt.m8326BasicTextRWo7tUw(medalInfo.getName(), null, new TextStyle(contains ? sp.getContent() : sp.getDim(), TextUnitKt.getSp(9), contains ? FontWeight.INSTANCE.getBold() : FontWeight.INSTANCE.getNormal(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 1597440, 938);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    obj = null;
                    str4 = str4;
                    str = str;
                    str3 = str3;
                    str2 = str2;
                    i4 = -1159599143;
                    i2 = 1;
                }
                Object obj2 = obj;
                String str5 = str4;
                String str6 = str;
                int i6 = i4;
                String str7 = str2;
                String str8 = str3;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-534164693);
                ComposerKt.sourceInformation(composer, "*1963@105340L27");
                int size = 4 - list.size();
                for (int i7 = 0; i7 < size; i7++) {
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                obj = obj2;
                str4 = str5;
                i3 = 6;
                str = str6;
                str3 = str8;
                i5 = -553112988;
                str2 = str7;
                i4 = i6;
                i2 = 1;
            }
            composer.endReplaceGroup();
            AppTextKt.m8326BasicTextRWo7tUw("完成每日任务 / 开宝箱 / 转盘抽奖即可点亮更多勋章", PaddingKt.m822paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), 0.0f, Dp.m7522constructorimpl(2.0f), 0.0f, 0.0f, 13, null), new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 54, 1016);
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

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$263$lambda$262$lambda$261$lambda$260$lambda$259$lambda$257$lambda$255$lambda$254(MedalInfo medalInfo, MutableState mutableState) {
        AppSfx.INSTANCE.playKey();
        mutableState.setValue(medalInfo);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$268(final SP sp, Backdrop backdrop, final SecureApiClient.TaskState taskState, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C1987@106138L17,1992@106353L624,1984@106020L957:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(719509710, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1984)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -40898977, "CC(remember):TaskCenterScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda35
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(-1812558688, true, new Function3() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$269$lambda$268$lambda$267(SecureApiClient.TaskState.this, sp, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$269$lambda$268$lambda$267(SecureApiClient.TaskState taskState, SP sp, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1993@106375L584:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1812558688, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:1993)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(8.0f), Dp.m7522constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, 654974860, "C1998@106590L68,1999@106683L68,2000@106776L68,2001@106869L68:TaskCenterScreen.kt#5tn54d");
            Integer num = taskState.getStats().get("ld");
            StatCell("启动", num != null ? num.intValue() : 0, "天", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), sp, composer, 390);
            Integer num2 = taskState.getStats().get("ic");
            StatCell("注入", num2 != null ? num2.intValue() : 0, "次", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), sp, composer, 390);
            Integer num3 = taskState.getStats().get("sc");
            StatCell("分享", num3 != null ? num3.intValue() : 0, "次", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), sp, composer, 390);
            Integer num4 = taskState.getStats().get(CmcdConfiguration.KEY_STREAM_TYPE);
            StatCell("抽奖", num4 != null ? num4.intValue() : 0, "次", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), sp, composer, 390);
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

    static final Unit TaskCenterScreen$lambda$290$lambda$272$lambda$271(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x01ec, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0 != null ? r0.getType() : null, "medal") != false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit TaskCenterScreen$lambda$290$lambda$279$lambda$278(com.kyant.backdrop.Backdrop r49, final androidx.compose.runtime.MutableState r50, androidx.compose.foundation.layout.BoxScope r51, androidx.compose.runtime.Composer r52, int r53) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$279$lambda$278$lambda$277$lambda$276$lambda$275(MutableState mutableState) {
        AppSfx.INSTANCE.playKey();
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$282$lambda$281(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit TaskCenterScreen$lambda$290$lambda$289$lambda$288(MedalInfo medalInfo, boolean z, Backdrop backdrop, final MutableState mutableState, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C2100@111235L2189:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1396674931, i, -1, "com.icq.wd.ui.screens.TaskCenterScreen.<anonymous>.<anonymous>.<anonymous> (TaskCenterScreen.kt:2100)");
            }
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(22.0f), Dp.m7522constructorimpl(24.0f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m688spacedBy0680j_4, centerHorizontally, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, -319218475, "C2107@111605L57,2108@111687L178,2112@111890L190,2117@112105L355,2126@112537L129,2125@112485L917:TaskCenterScreen.kt#5tn54d");
            m8412MedalArtTDGSqEk(medalInfo.getId(), z, Dp.m7522constructorimpl(84.0f), composer, RendererCapabilities.DECODER_SUPPORT_MASK);
            AppTextKt.m8326BasicTextRWo7tUw(medalInfo.getName(), null, new TextStyle(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), TextUnitKt.getSp(17), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
            AppTextKt.m8326BasicTextRWo7tUw(medalInfo.getDesc(), null, new TextStyle(Gold.INSTANCE.m8442getTextSecondary0d7_KjU(), TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 3, 0, null, null, composer, 1573248, 954);
            AppTextKt.m8326BasicTextRWo7tUw(z ? "✓ 已解锁" : "未解锁", null, new TextStyle(z ? Gold.INSTANCE.m8436getSuccess0d7_KjU() : Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
            long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 266825450, "CC(remember):TaskCenterScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda89
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskCenterScreenKt.TaskCenterScreen$lambda$290$lambda$289$lambda$288$lambda$287$lambda$286$lambda$285(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LiquidButtonKt.m8339LiquidButtoncm3T3N0((Function0) rememberedValue, backdrop, fillMaxWidth$default, false, 0L, m4738copywmQWz5c$default, 0.0f, null, ComposableSingletons$TaskCenterScreenKt.INSTANCE.getLambda$835756916$app(), composer, 100860294, 216);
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

    static final Unit TaskCenterScreen$lambda$290$lambda$289$lambda$288$lambda$287$lambda$286$lambda$285(MutableState mutableState) {
        AppSfx.INSTANCE.playKey();
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    private static final String extractUrl(String str) {
        MatchResult find$default = Regex.find$default(SHARE_URL_REGEX, str, 0, 2, null);
        return find$default == null ? str : StringsKt.trimEnd(find$default.getValue(), '.', ',', ';', ':', '!', '?', ')', ']', '}', '\'', Typography.quote, '*');
    }

    private static final long tierColor(int i) {
        if (i == 0) {
            return ColorKt.Color(4290278195L);
        }
        if (i == 1) {
            return ColorKt.Color(4290823884L);
        }
        if (i == 2) {
            return Gold.INSTANCE.m8422getGold0d7_KjU();
        }
        if (i == 3) {
            return ColorKt.Color(4288663753L);
        }
        if (i == 4) {
            return ColorKt.Color(4288660440L);
        }
        if (i == 5) {
            return ColorKt.Color(4290026456L);
        }
        return Gold.INSTANCE.m8418getDanger0d7_KjU();
    }

    private static final String fmtClock(int i) {
        String format = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i / 60), Integer.valueOf(i % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0393  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void DailyTaskRow(final com.kyant.backdrop.Backdrop r70, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r71, final java.lang.String r72, final java.lang.String r73, final int r74, final com.icq.wd.service.SecureApiClient.TaskInfo r75, final com.icq.wd.ui.screens.SP r76, final java.lang.String r77, final kotlin.jvm.functions.Function0<kotlin.Unit> r78, final kotlin.jvm.functions.Function0<kotlin.Unit> r79, androidx.compose.runtime.Composer r80, final int r81) {
        /*
            Method dump skipped, instructions count: 2052
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit DailyTaskRow$lambda$302$lambda$301(String str, SP sp, RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C2314@119074L499:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-749061324, i, -1, "com.icq.wd.ui.screens.DailyTaskRow.<anonymous>.<anonymous> (TaskCenterScreen.kt:2314)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            Updater.m4017setimpl(m4009constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -241792708, "C2315@119148L159,2319@119328L227:TaskCenterScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(sp.getAccent(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
            IconKt.m2162Iconww6aTOc(ChevronRightKt.getChevronRight(Icons.Filled.INSTANCE), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(13.0f)), sp.getAccent(), composer, 432, 0);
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x005d  */
    /* renamed from: TierBadge-6a0pyJM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8414TierBadge6a0pyJM(final int r22, final java.lang.String r23, float r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit TierBadge_6a0pyJM$lambda$309$lambda$308$lambda$307(float f, State state, DrawScope Canvas) {
        DrawContext drawContext;
        long j;
        long m4738copywmQWz5c$default;
        long m4486constructorimpl;
        float f2;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f3 = Canvas.mo405toPx0680j_4(f) / 2.0f;
        long mo5312getCenterF1C5BW0 = Canvas.mo5312getCenterF1C5BW0();
        DrawScope.m5293drawCircleV9BoPsw$default(Canvas, Brush.Companion.m4690radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(ColorKt.Color(4280951830L)), Color.m4729boximpl(ColorKt.Color(4279373834L))}), 0L, 0.0f, 0, 14, (Object) null), f3 - Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0L, 0.0f, null, null, 0, 124, null);
        DrawScope.m5293drawCircleV9BoPsw$default(Canvas, Brush.Companion.m4692sweepGradientUv8p0NA$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Gold.INSTANCE.m8424getGoldDeep0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8422getGold0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8424getGoldDeep0d7_KjU())}), 0L, 2, (Object) null), f3 - Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.5f)), 0L, 0.0f, new Stroke(Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(2.5f)), 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
        DrawContext drawContext2 = Canvas.getDrawContext();
        long mo5234getSizeNHjbRc = drawContext2.mo5234getSizeNHjbRc();
        drawContext2.getCanvas().save();
        try {
            drawContext2.getTransform().mo5240rotateUv8p0NA(TierBadge_6a0pyJM$lambda$304(state), mo5312getCenterF1C5BW0);
            m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null);
            float intBitsToFloat = Float.intBitsToFloat((int) (mo5312getCenterF1C5BW0 >> 32)) - f3;
            m4486constructorimpl = Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (mo5312getCenterF1C5BW0 & 4294967295L)) - f3) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32));
            f2 = f3 * 2.0f;
        } catch (Throwable th) {
            th = th;
            drawContext = drawContext2;
            j = mo5234getSizeNHjbRc;
        }
        try {
            DrawScope.m5292drawArcyD3GUKo$default(Canvas, m4738copywmQWz5c$default, -34.0f, 46.0f, false, m4486constructorimpl, Size.m4554constructorimpl((4294967295L & Float.floatToRawIntBits(f2)) | (Float.floatToRawIntBits(f2) << 32)), 0.0f, new Stroke(Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(2.5f)), 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
            drawContext2.getCanvas().restore();
            drawContext2.mo5235setSizeuvyYCjk(mo5234getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            drawContext = drawContext2;
            j = mo5234getSizeNHjbRc;
            drawContext.getCanvas().restore();
            drawContext.mo5235setSizeuvyYCjk(j);
            throw th;
        }
    }

    /* renamed from: ChestArt-ziNgDLE, reason: not valid java name */
    private static final void m8411ChestArtziNgDLE(final boolean z, final float f, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1391523953);
        ComposerKt.sourceInformation(startRestartGroup, "C(ChestArt)N(opened,size:c#ui.unit.Dp)2390@121928L45,2391@121994L183,2397@122199L181,2405@122463L2273:TaskCenterScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(f) ? 32 : 16;
        }
        int i3 = i2;
        if (startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1391523953, i3, -1, "com.icq.wd.ui.screens.ChestArt (TaskCenterScreen.kt:2389)");
            }
            final State<Float> animateFloat = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("chestFx", startRestartGroup, 6, 0), 0.0f, 360.0f, AnimationSpecKt.m172infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(5200, 0, EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), "chestShine", startRestartGroup, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            final float abs = (float) Math.abs(Math.sin(ChestArt_ziNgDLE$lambda$312(InfiniteTransitionKt.animateFloat(r4, 0.0f, 1.0f, AnimationSpecKt.m172infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(ProgressIndicatorKt.CircularAnimationAdditionalRotationDelay, 0, EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), "chestPulse", startRestartGroup, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0)) * 3.141592653589793d));
            Modifier m864size3ABfNKs = SizeKt.m864size3ABfNKs(Modifier.INSTANCE, f);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m864size3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1547265104, "C2406@122574L1874,2406@122546L1902,2455@124486L36,2454@124457L273:TaskCenterScreen.kt#5tn54d");
            Modifier m864size3ABfNKs2 = SizeKt.m864size3ABfNKs(Modifier.INSTANCE, f);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 642825469, "CC(remember):TaskCenterScreen.kt#9igjgp");
            boolean changed = ((i3 & 112) == 32) | startRestartGroup.changed(animateFloat) | ((i3 & 14) == 4) | startRestartGroup.changed(abs);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TaskCenterScreenKt.ChestArt_ziNgDLE$lambda$317$lambda$316$lambda$315(f, z, abs, animateFloat, (DrawScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CanvasKt.Canvas(m864size3ABfNKs2, (Function1) rememberedValue, startRestartGroup, 0);
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_chest, startRestartGroup, 0), z ? "宝箱已开启" : "在线宝箱", SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl((z ? 0.64f : 0.58f) * f)), (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m4780tintxETnrds$default(ColorFilter.INSTANCE, Gold.INSTANCE.m8422getGold0d7_KjU(), 0, 2, null), startRestartGroup, Painter.$stable | 1572864, 56);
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
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda51
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskCenterScreenKt.ChestArt_ziNgDLE$lambda$318(z, f, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ChestArt_ziNgDLE$lambda$317$lambda$316$lambda$315(float f, boolean z, float f2, State state, DrawScope Canvas) {
        DrawContext drawContext;
        long j;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f3 = Canvas.mo405toPx0680j_4(f) / 2.0f;
        long mo5312getCenterF1C5BW0 = Canvas.mo5312getCenterF1C5BW0();
        DrawScope.m5293drawCircleV9BoPsw$default(Canvas, Brush.Companion.m4690radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(ColorKt.Color(4280951830L)), Color.m4729boximpl(ColorKt.Color(4279373834L))}), 0L, 0.0f, 0, 14, (Object) null), f3 - Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0L, 0.0f, null, null, 0, 124, null);
        DrawScope.m5293drawCircleV9BoPsw$default(Canvas, Brush.Companion.m4692sweepGradientUv8p0NA$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Gold.INSTANCE.m8424getGoldDeep0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8422getGold0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8424getGoldDeep0d7_KjU())}), 0L, 2, (Object) null), f3 - Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.5f)), 0L, 0.0f, new Stroke(Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(2.5f)), 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
        DrawContext drawContext2 = Canvas.getDrawContext();
        long mo5234getSizeNHjbRc = drawContext2.mo5234getSizeNHjbRc();
        drawContext2.getCanvas().save();
        try {
            drawContext2.getTransform().mo5240rotateUv8p0NA(ChestArt_ziNgDLE$lambda$311(state), mo5312getCenterF1C5BW0);
            int i = (int) (mo5312getCenterF1C5BW0 >> 32);
            int i2 = (int) (mo5312getCenterF1C5BW0 & 4294967295L);
            float f4 = 2.0f * f3;
            try {
                DrawScope.m5292drawArcyD3GUKo$default(Canvas, Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), z ? 0.75f : 0.45f, 0.0f, 0.0f, 0.0f, 14, null), -34.0f, 46.0f, false, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat(i2) - f3) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat(i) - f3) << 32)), Size.m4554constructorimpl((Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L)), 0.0f, new Stroke(Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(2.5f)), 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
                drawContext2.getCanvas().restore();
                drawContext2.mo5235setSizeuvyYCjk(mo5234getSizeNHjbRc);
                if (z) {
                    DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), (f2 * 0.14f) + 0.16f, 0.0f, 0.0f, 0.0f, 14, null), f3 * 0.6f, mo5312getCenterF1C5BW0, 0.0f, null, null, 0, 120, null);
                    float f5 = f2 * 0.4f;
                    m8416fillStarxwkQ0AY(Canvas, Float.intBitsToFloat(i) - (0.56f * f3), Float.intBitsToFloat(i2) - (f3 * 0.5f), f3 * 0.14f, Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), f5 + 0.5f, 0.0f, 0.0f, 0.0f, 14, null));
                    m8416fillStarxwkQ0AY(Canvas, (0.58f * f3) + Float.intBitsToFloat(i), Float.intBitsToFloat(i2) - (0.28f * f3), f3 * 0.11f, Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), f5 + 0.35f, 0.0f, 0.0f, 0.0f, 14, null));
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                drawContext = drawContext2;
                j = mo5234getSizeNHjbRc;
                drawContext.getCanvas().restore();
                drawContext.mo5235setSizeuvyYCjk(j);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            drawContext = drawContext2;
            j = mo5234getSizeNHjbRc;
        }
    }

    /* renamed from: fillStar-xwkQ0AY, reason: not valid java name */
    private static final void m8416fillStarxwkQ0AY(DrawScope drawScope, float f, float f2, float f3, long j) {
        Path Path = AndroidPath_androidKt.Path();
        Path.moveTo(f, f2 - f3);
        float f4 = 0.22f * f3;
        float f5 = f + f4;
        float f6 = f2 - f4;
        Path.lineTo(f5, f6);
        Path.lineTo(f + f3, f2);
        float f7 = f2 + f4;
        Path.lineTo(f5, f7);
        Path.lineTo(f, f2 + f3);
        float f8 = f - f4;
        Path.lineTo(f8, f7);
        Path.lineTo(f - f3, f2);
        Path.lineTo(f8, f6);
        Path.close();
        DrawScope.m5303drawPathLG529CI$default(drawScope, Path, j, 0.0f, null, null, 0, 60, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0123, code lost:
    
        if (r51.equals("inject_10") == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x012a, code lost:
    
        if (r51.equals("share_10") == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x008f, code lost:
    
        if (r51.equals("chest_10") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x00ed, code lost:
    
        r4 = com.icq.wd.R.drawable.medal_art_gift;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x00a7, code lost:
    
        if (r51.equals("share_first") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x00d7, code lost:
    
        r4 = com.icq.wd.R.drawable.medal_art_link;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00ae, code lost:
    
        if (r51.equals("inject_50") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x00f9, code lost:
    
        r4 = com.icq.wd.R.drawable.medal_art_syringe;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x00b5, code lost:
    
        if (r51.equals("inject_10") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x00d4, code lost:
    
        if (r51.equals("share_10") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x00ea, code lost:
    
        if (r51.equals("chest_first") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x00f6, code lost:
    
        if (r51.equals("inject_first") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x010b, code lost:
    
        if (r51.equals("wheel_10") == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x012d, code lost:
    
        r5 = "10";
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0112, code lost:
    
        if (r51.equals("chest_10") == false) goto L106;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: MedalArt-TDGSqEk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8412MedalArtTDGSqEk(final java.lang.String r51, final boolean r52, final float r53, androidx.compose.runtime.Composer r54, final int r55) {
        /*
            Method dump skipped, instructions count: 1400
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit MedalArt_TDGSqEk$lambda$332$lambda$326$lambda$325(float f, State state, State state2, DrawScope Canvas) {
        DrawContext drawContext;
        long j;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f2 = Canvas.mo405toPx0680j_4(f) / 2.0f;
        long mo5312getCenterF1C5BW0 = Canvas.mo5312getCenterF1C5BW0();
        DrawScope.m5293drawCircleV9BoPsw$default(Canvas, Brush.Companion.m4690radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(ColorKt.Color(4280951830L)), Color.m4729boximpl(ColorKt.Color(4279373834L))}), 0L, 0.0f, 0, 14, (Object) null), f2 - Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0L, 0.0f, null, null, 0, 124, null);
        DrawScope.m5293drawCircleV9BoPsw$default(Canvas, Brush.Companion.m4692sweepGradientUv8p0NA$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Gold.INSTANCE.m8424getGoldDeep0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8422getGold0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8424getGoldDeep0d7_KjU())}), 0L, 2, (Object) null), f2 - Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.5f)), 0L, 0.0f, new Stroke(Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(2.5f)), 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
        DrawContext drawContext2 = Canvas.getDrawContext();
        long mo5234getSizeNHjbRc = drawContext2.mo5234getSizeNHjbRc();
        drawContext2.getCanvas().save();
        try {
            drawContext2.getTransform().mo5240rotateUv8p0NA(MedalArt_TDGSqEk$lambda$321(state), mo5312getCenterF1C5BW0);
            int i = (int) (mo5312getCenterF1C5BW0 >> 32);
            int i2 = (int) (mo5312getCenterF1C5BW0 & 4294967295L);
            float f3 = 2.0f * f2;
            try {
                DrawScope.m5292drawArcyD3GUKo$default(Canvas, Color.m4738copywmQWz5c$default(Color.INSTANCE.m4776getWhite0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), -34.0f, 46.0f, false, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat(i) - f2) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i2) - f2) & 4294967295L)), Size.m4554constructorimpl((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L)), 0.0f, new Stroke(Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(2.5f)), 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
                drawContext2.getCanvas().restore();
                drawContext2.mo5235setSizeuvyYCjk(mo5234getSizeNHjbRc);
                float abs = (float) (0.30000001192092896d + (0.6000000238418579d * Math.abs(Math.sin(MedalArt_TDGSqEk$lambda$322(state2) * 3.141592653589793d))));
                float f4 = 0.1f * f2;
                float f5 = f2 * 0.66f;
                int[] iArr = {-1, 1};
                for (int i3 = 0; i3 < 2; i3++) {
                    int i4 = iArr[i3];
                    int[] iArr2 = {-1, 1};
                    int i5 = 0;
                    while (i5 < 2) {
                        float f6 = f4;
                        m8416fillStarxwkQ0AY(Canvas, Float.intBitsToFloat(i) + (i4 * f5), Float.intBitsToFloat(i2) + (iArr2[i5] * f5), f6, Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), abs, 0.0f, 0.0f, 0.0f, 14, null));
                        i5++;
                        f4 = f6;
                        abs = abs;
                    }
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                drawContext = drawContext2;
                j = mo5234getSizeNHjbRc;
                drawContext.getCanvas().restore();
                drawContext.mo5235setSizeuvyYCjk(j);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            drawContext = drawContext2;
            j = mo5234getSizeNHjbRc;
        }
    }

    static final Unit MedalArt_TDGSqEk$lambda$332$lambda$329$lambda$328(float f, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f2 = Canvas.mo405toPx0680j_4(f) / 2.0f;
        DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, ColorKt.Color(4279702543L), f2 - Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0L, 0.0f, null, null, 0, 124, null);
        DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, Gold.INSTANCE.m8428getHairlineStrong0d7_KjU(), f2 - Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0L, 0.0f, new Stroke(Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
        return Unit.INSTANCE;
    }

    static final Unit MedalArt_TDGSqEk$lambda$332$lambda$331$lambda$330(float f, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f2 = Canvas.mo405toPx0680j_4(f) / 2.0f;
        long mo5312getCenterF1C5BW0 = Canvas.mo5312getCenterF1C5BW0();
        float f3 = f2 * 0.74f;
        float f4 = f2 * 0.52f;
        float intBitsToFloat = Float.intBitsToFloat((int) (mo5312getCenterF1C5BW0 >> 32)) - (f3 / 2.0f);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (mo5312getCenterF1C5BW0 & 4294967295L)) - (0.12f * f4);
        float f5 = 0.24f * f4;
        DrawScope.m5309drawRoundRectuAw5IA$default(Canvas, Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), Offset.m4486constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L)), Size.m4554constructorimpl((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L)), CornerRadius.m4448constructorimpl((Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L)), null, 0.0f, null, 0, PsExtractor.VIDEO_STREAM_MASK, null);
        long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, null);
        long m4486constructorimpl = Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat(r1) - (0.32f * f3)) << 32) | (Float.floatToRawIntBits(intBitsToFloat2 - (0.34f * f3)) & 4294967295L));
        float f6 = f3 * 0.64f;
        DrawScope.m5292drawArcyD3GUKo$default(Canvas, m4738copywmQWz5c$default, 180.0f, 180.0f, false, m4486constructorimpl, Size.m4554constructorimpl((Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L)), 0.0f, new Stroke(f2 * 0.13f, 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        DrawScope.m5294drawCircleVaOC9Bg$default(Canvas, ColorKt.Color(4279702543L), f2 * 0.09f, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat(r1)) << 32) | (Float.floatToRawIntBits(intBitsToFloat2 + (f4 * 0.42f)) & 4294967295L)), 0.0f, null, null, 0, 120, null);
        return Unit.INSTANCE;
    }

    /* renamed from: drawStar-xwkQ0AY, reason: not valid java name */
    private static final void m8415drawStarxwkQ0AY(DrawScope drawScope, float f, float f2, float f3, long j) {
        Path Path = AndroidPath_androidKt.Path();
        for (int i = 0; i < 10; i++) {
            float f4 = i % 2 == 0 ? f3 : 0.44f * f3;
            double radians = Math.toRadians((i * 36.0d) - 90.0d);
            double d = f4;
            float cos = ((float) (Math.cos(radians) * d)) + f;
            float sin = ((float) (Math.sin(radians) * d)) + f2;
            if (i == 0) {
                Path.moveTo(cos, sin);
            } else {
                Path.lineTo(cos, sin);
            }
        }
        Path.close();
        DrawScope.m5303drawPathLG529CI$default(drawScope, Path, j, 0.0f, null, null, 0, 60, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: PromoInput-T-CDXwo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8413PromoInputTCDXwo(final java.lang.String r63, final java.lang.String r64, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r65, final com.icq.wd.ui.screens.SP r66, androidx.compose.ui.Modifier r67, int r68, int r69, kotlin.jvm.functions.Function0<kotlin.Unit> r70, boolean r71, androidx.compose.runtime.Composer r72, final int r73, final int r74) {
        /*
            Method dump skipped, instructions count: 927
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit PromoInput_T_CDXwo$lambda$340$lambda$338$lambda$337(Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        function0.invoke();
        return Unit.INSTANCE;
    }

    static final Unit PromoInput_T_CDXwo$lambda$340$lambda$339(String str, String str2, Function2 inner, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(inner, "inner");
        ComposerKt.sourceInformation(composer, "CN(inner)2693@133395L7:TaskCenterScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = i | (composer.changedInstance(inner) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-258628854, i2, -1, "com.icq.wd.ui.screens.PromoInput.<anonymous>.<anonymous> (TaskCenterScreen.kt:2690)");
            }
            if (str.length() != 0) {
                composer.startReplaceGroup(226971384);
            } else {
                composer.startReplaceGroup(359190135);
                ComposerKt.sourceInformation(composer, "2691@133303L57");
                AppTextKt.m8326BasicTextRWo7tUw(str2, null, new TextStyle(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
            }
            composer.endReplaceGroup();
            inner.invoke(composer, Integer.valueOf(i2 & 14));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void StatCell(final String str, int i, final String str2, final Modifier modifier, final SP sp, Composer composer, final int i2) {
        String str3;
        int i3;
        int i4;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-2021594482);
        ComposerKt.sourceInformation(startRestartGroup, "C(StatCell)N(label,value,unit,modifier,sp)2702@133563L698:TaskCenterScreen.kt#5tn54d");
        if ((i2 & 6) == 0) {
            str3 = str;
            i3 = (startRestartGroup.changed(str3) ? 4 : 2) | i2;
        } else {
            str3 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 = i;
            i3 |= startRestartGroup.changed(i4) ? 32 : 16;
        } else {
            i4 = i;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= startRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= startRestartGroup.changed(sp) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2021594482, i3, -1, "com.icq.wd.ui.screens.StatCell (TaskCenterScreen.kt:2701)");
            }
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(modifier, 0.0f, Dp.m7522constructorimpl(4.0f), 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, startRestartGroup, 48);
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
            Updater.m4017setimpl(m4009constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 823369204, "C2706@133700L423,2718@134132L29,2719@134170L85:TaskCenterScreen.kt#5tn54d");
            Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), bottom, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1151617942, "C2707@133756L149,2711@133918L28,2712@133959L154:TaskCenterScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(String.valueOf(i4), null, new TextStyle(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), TextUnitKt.getSp(19), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(2.0f)), startRestartGroup, 6);
            AppTextKt.m8326BasicTextRWo7tUw(str2, PaddingKt.m822paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7522constructorimpl(3.0f), 7, null), new TextStyle(sp.getDim(), TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, ((i3 >> 6) & 14) | 48, 1016);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(2.0f)), startRestartGroup, 6);
            composer2 = startRestartGroup;
            AppTextKt.m8326BasicTextRWo7tUw(str3, null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, i3 & 14, 1018);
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
            final int i5 = i4;
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.TaskCenterScreenKt$$ExternalSyntheticLambda49
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskCenterScreenKt.StatCell$lambda$344(str, i5, str2, modifier, sp, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TaskCenterManager.TaskSnapshot TaskCenterScreen$lambda$3(State<TaskCenterManager.TaskSnapshot> state) {
        return state.getValue();
    }

    private static final int TaskCenterScreen$lambda$4(State<Integer> state) {
        return state.getValue().intValue();
    }

    private static final SecureApiClient.PromoState TaskCenterScreen$lambda$290$lambda$269$lambda$22(State<SecureApiClient.PromoState> state) {
        return state.getValue();
    }

    private static final SecureApiClient.FeedbackState TaskCenterScreen$lambda$290$lambda$269$lambda$44(State<SecureApiClient.FeedbackState> state) {
        return state.getValue();
    }

    private static final float TierBadge_6a0pyJM$lambda$304(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float ChestArt_ziNgDLE$lambda$311(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float ChestArt_ziNgDLE$lambda$312(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float MedalArt_TDGSqEk$lambda$321(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float MedalArt_TDGSqEk$lambda$322(State<Float> state) {
        return state.getValue().floatValue();
    }
}
