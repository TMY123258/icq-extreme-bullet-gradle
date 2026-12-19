package com.icq.wd.components;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.icq.wd.data.UserPrefs;
import com.icq.wd.service.CheckinManager;
import com.icq.wd.service.LicenseManager;
import com.icq.wd.ui.theme.Gold;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: AvatarFrame.kt */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u001a\r\u0010\u0007\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\b\u001a[\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00012\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a)\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0019\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a\u001a3\u0010\u001b\u001a\u00020\n*\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a<\u0010!\u001a\u00020\n*\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020$H\u0002\u001a;\u0010)\u001a\u00020\n*\u00020\"2\u0006\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020$2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020$H\u0002¢\u0006\u0004\b0\u00101\u001a\u001b\u00102\u001a\u00020\n*\u00020\"2\u0006\u00103\u001a\u00020.H\u0002¢\u0006\u0004\b4\u00105¨\u00066²\u0006\n\u00107\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020$X\u008a\u0084\u0002"}, d2 = {"isAvatarFrameUnlocked", "", TtmlNode.TAG_STYLE, "Lcom/icq/wd/components/AvatarFrameStyle;", "licenseValid", "checkinDays", "", "rememberAvatarFrame", "(Landroidx/compose/runtime/Composer;I)Lcom/icq/wd/components/AvatarFrameStyle;", "AvatarFrameBox", "", "avatarSize", "Landroidx/compose/ui/unit/Dp;", "modifier", "Landroidx/compose/ui/Modifier;", "ringPad", "showBadge", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "AvatarFrameBox-AON4F6Q", "(Lcom/icq/wd/components/AvatarFrameStyle;FLandroidx/compose/ui/Modifier;FZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "AvatarNameplate", "compact", "(Lcom/icq/wd/components/AvatarFrameStyle;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "FrameBadge", "total", "FrameBadge-3y5xvt0", "(Landroidx/compose/foundation/layout/BoxScope;Lcom/icq/wd/components/AvatarFrameStyle;FFFLandroidx/compose/runtime/Composer;I)V", "paletteFor", "Lcom/icq/wd/components/FramePalette;", "drawFrameRing", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "ringR", "", "stroke", "rotation", "twinkle", "orbit", "drawSparkle", "cx", "cy", "r", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "alpha", "drawSparkle-jzV_Hc0", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFFJF)V", "drawCrown", "fill", "drawCrown-4WTKRHQ", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;J)V", "app", "rot"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AvatarFrameKt {

    /* compiled from: AvatarFrame.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AvatarFrameStyle.values().length];
            try {
                iArr[AvatarFrameStyle.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AvatarFrameStyle.VIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AvatarFrameStyle.CHECKIN30.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit AvatarFrameBox_AON4F6Q$lambda$0(AvatarFrameStyle avatarFrameStyle, float f, Modifier modifier, float f2, boolean z, Function3 function3, int i, int i2, Composer composer, int i3) {
        m8328AvatarFrameBoxAON4F6Q(avatarFrameStyle, f, modifier, f2, z, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit AvatarFrameBox_AON4F6Q$lambda$7(AvatarFrameStyle avatarFrameStyle, float f, Modifier modifier, float f2, boolean z, Function3 function3, int i, int i2, Composer composer, int i3) {
        m8328AvatarFrameBoxAON4F6Q(avatarFrameStyle, f, modifier, f2, z, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit AvatarNameplate$lambda$12(AvatarFrameStyle avatarFrameStyle, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        AvatarNameplate(avatarFrameStyle, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit AvatarNameplate$lambda$8(AvatarFrameStyle avatarFrameStyle, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        AvatarNameplate(avatarFrameStyle, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit FrameBadge_3y5xvt0$lambda$16(BoxScope boxScope, AvatarFrameStyle avatarFrameStyle, float f, float f2, float f3, int i, Composer composer, int i2) {
        m8329FrameBadge3y5xvt0(boxScope, avatarFrameStyle, f, f2, f3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final boolean isAvatarFrameUnlocked(AvatarFrameStyle style, boolean z, int i) {
        Intrinsics.checkNotNullParameter(style, "style");
        int i2 = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return z;
        }
        if (i2 == 3) {
            return i >= 30;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final AvatarFrameStyle rememberAvatarFrame(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 1267350682, "C(rememberAvatarFrame)149@5496L7:AvatarFrame.kt#h1kcak");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1267350682, i, -1, "com.icq.wd.components.rememberAvatarFrame (AvatarFrame.kt:148)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) consume;
        LicenseManager.INSTANCE.attach(context);
        boolean valid = LicenseManager.INSTANCE.getState().getValue().getValid();
        int max = Math.max(new UserPrefs(context).getCheckinTotalDays(), CheckinManager.INSTANCE.getState().getValue().getStreak());
        AvatarFrameStyle current = AvatarFrameStore.INSTANCE.current(context);
        if (!isAvatarFrameUnlocked(current, valid, max)) {
            current = AvatarFrameStyle.NONE;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return current;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* renamed from: AvatarFrameBox-AON4F6Q, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8328AvatarFrameBoxAON4F6Q(final com.icq.wd.components.AvatarFrameStyle r30, final float r31, androidx.compose.ui.Modifier r32, float r33, boolean r34, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.BoxScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.Composer r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 1316
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AvatarNameplate(final com.icq.wd.components.AvatarFrameStyle r52, androidx.compose.ui.Modifier r53, boolean r54, androidx.compose.runtime.Composer r55, final int r56, final int r57) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit AvatarNameplate$lambda$11$lambda$10$lambda$9(AvatarFrameStyle avatarFrameStyle, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        if (avatarFrameStyle == AvatarFrameStyle.VIP) {
            m8330drawCrown4WTKRHQ(Canvas, Gold.INSTANCE.m8440getTextOnGold0d7_KjU());
        } else {
            m8331drawSparklejzV_Hc0(Canvas, Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32)) / 2.0f, Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L)) / 2.0f, Size.m4562getMinDimensionimpl(Canvas.mo5313getSizeNHjbRc()) * 0.46f, Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), 1.0f);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: FrameBadge-3y5xvt0, reason: not valid java name */
    private static final void m8329FrameBadge3y5xvt0(final BoxScope boxScope, final AvatarFrameStyle avatarFrameStyle, final float f, final float f2, final float f3, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Brush m4688linearGradientmHitzGk$default;
        Composer startRestartGroup = composer.startRestartGroup(-728189820);
        ComposerKt.sourceInformation(startRestartGroup, "C(FrameBadge)N(style,avatarSize:c#ui.unit.Dp,ringPad:c#ui.unit.Dp,total:c#ui.unit.Dp)308@10364L963:AvatarFrame.kt#h1kcak");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(boxScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(avatarFrameStyle.ordinal()) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(f2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changed(f3) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-728189820, i2, -1, "com.icq.wd.components.FrameBadge (AvatarFrame.kt:303)");
            }
            float m7536unboximpl = ((Dp) RangesKt.coerceIn(Dp.m7520boximpl(Dp.m7522constructorimpl(0.34f * f)), Dp.m7520boximpl(Dp.m7522constructorimpl(15.0f)), Dp.m7520boximpl(Dp.m7522constructorimpl(30.0f)))).m7536unboximpl();
            float m7522constructorimpl = Dp.m7522constructorimpl(Dp.m7522constructorimpl(Dp.m7522constructorimpl(m7536unboximpl / 2.0f) + Dp.m7522constructorimpl(Dp.m7522constructorimpl(Dp.m7522constructorimpl(f / 2.0f) + Dp.m7522constructorimpl(0.55f * f2)) * 0.7071f)) - Dp.m7522constructorimpl(f3 / 2.0f));
            Modifier clip = ClipKt.clip(SizeKt.m864size3ABfNKs(OffsetKt.m777offsetVpY3zN4(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), m7522constructorimpl, m7522constructorimpl), m7536unboximpl), RoundedCornerShapeKt.getCircleShape());
            if (avatarFrameStyle == AvatarFrameStyle.VIP) {
                m4688linearGradientmHitzGk$default = Gold.INSTANCE.ctaBrush();
            } else {
                m4688linearGradientmHitzGk$default = Brush.Companion.m4688linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Gold.INSTANCE.m8436getSuccess0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8422getGold0d7_KjU())}), 0L, 0L, 0, 14, (Object) null);
            }
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(BackgroundKt.background$default(clip, m4688linearGradientmHitzGk$default, null, 0.0f, 6, null), Dp.m7522constructorimpl(1.5f), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8430getInk0d7_KjU(), 0.92f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape());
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 785419594, "C:AvatarFrame.kt#h1kcak");
            if (avatarFrameStyle == AvatarFrameStyle.VIP) {
                startRestartGroup.startReplaceGroup(785444641);
                ComposerKt.sourceInformation(startRestartGroup, "325@11004L30,325@10971L63");
                Modifier m864size3ABfNKs = SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(m7536unboximpl * 0.64f));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1272264360, "CC(remember):AvatarFrame.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.icq.wd.components.AvatarFrameKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AvatarFrameKt.FrameBadge_3y5xvt0$lambda$15$lambda$14$lambda$13((DrawScope) obj);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                CanvasKt.Canvas(m864size3ABfNKs, (Function1) rememberedValue, startRestartGroup, 48);
                startRestartGroup.endReplaceGroup();
                composer2 = startRestartGroup;
            } else {
                startRestartGroup.startReplaceGroup(785542601);
                ComposerKt.sourceInformation(startRestartGroup, "327@11064L247");
                composer2 = startRestartGroup;
                AppTextKt.m8326BasicTextRWo7tUw("30", null, new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(m7536unboximpl * 0.4f), FontWeight.INSTANCE.getBlack(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 6, 1018);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.components.AvatarFrameKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AvatarFrameKt.FrameBadge_3y5xvt0$lambda$16(BoxScope.this, avatarFrameStyle, f, f2, f3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FrameBadge_3y5xvt0$lambda$15$lambda$14$lambda$13(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        m8330drawCrown4WTKRHQ(Canvas, Gold.INSTANCE.m8440getTextOnGold0d7_KjU());
        return Unit.INSTANCE;
    }

    private static final FramePalette paletteFor(AvatarFrameStyle avatarFrameStyle) {
        if (WhenMappings.$EnumSwitchMapping$0[avatarFrameStyle.ordinal()] == 2) {
            return new FramePalette(CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8423getGoldBright0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8422getGold0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8417getBronze0d7_KjU()), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.34f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8423getGoldBright0d7_KjU(), 0.26f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8417getBronze0d7_KjU(), 0.34f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), null);
        }
        return new FramePalette(CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8436getSuccess0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8422getGold0d7_KjU()), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8436getSuccess0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), 0.26f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8436getSuccess0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), Gold.INSTANCE.m8436getSuccess0d7_KjU(), null);
    }

    private static final void drawFrameRing(DrawScope drawScope, AvatarFrameStyle avatarFrameStyle, float f, float f2, float f3, float f4, float f5) {
        FramePalette paletteFor = paletteFor(avatarFrameStyle);
        long mo5312getCenterF1C5BW0 = drawScope.mo5312getCenterF1C5BW0();
        DrawContext drawContext = drawScope.getDrawContext();
        long mo5234getSizeNHjbRc = drawContext.mo5234getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo5240rotateUv8p0NA(f3, mo5312getCenterF1C5BW0);
            DrawScope.m5293drawCircleV9BoPsw$default(drawScope, Brush.Companion.m4692sweepGradientUv8p0NA$default(Brush.INSTANCE, paletteFor.getGlow(), 0L, 2, (Object) null), f, 0L, 0.0f, new Stroke(f2 * 2.3f, 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 108, null);
            drawContext.getCanvas().restore();
            drawContext.mo5235setSizeuvyYCjk(mo5234getSizeNHjbRc);
            long mo5312getCenterF1C5BW02 = drawScope.mo5312getCenterF1C5BW0();
            drawContext = drawScope.getDrawContext();
            mo5234getSizeNHjbRc = drawContext.mo5234getSizeNHjbRc();
            drawContext.getCanvas().save();
            try {
                drawContext.getTransform().mo5240rotateUv8p0NA(f3, mo5312getCenterF1C5BW02);
                DrawScope.m5293drawCircleV9BoPsw$default(drawScope, Brush.Companion.m4692sweepGradientUv8p0NA$default(Brush.INSTANCE, paletteFor.getMain(), 0L, 2, (Object) null), f, 0L, 0.0f, new Stroke(f2, 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 108, null);
                drawContext.getCanvas().restore();
                drawContext.mo5235setSizeuvyYCjk(mo5234getSizeNHjbRc);
                float f6 = drawScope.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f));
                float f7 = 0.78f * f2;
                DrawScope.m5294drawCircleVaOC9Bg$default(drawScope, Gold.INSTANCE.m8428getHairlineStrong0d7_KjU(), f + f7, 0L, 0.0f, new Stroke(f6, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                DrawScope.m5294drawCircleVaOC9Bg$default(drawScope, Gold.INSTANCE.m8428getHairlineStrong0d7_KjU(), f - f7, 0L, 0.0f, new Stroke(f6, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                float intBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() >> 32)) / 2.0f;
                float intBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() & 4294967295L)) / 2.0f;
                for (int i = 0; i < 4; i++) {
                    double d = ((i * 90.0d) * 3.141592653589793d) / 180.0d;
                    m8331drawSparklejzV_Hc0(drawScope, intBitsToFloat + (((float) Math.cos(d)) * f), intBitsToFloat2 + (((float) Math.sin(d)) * f), f2 * 0.95f, paletteFor.getSparkle(), (((float) Math.abs(Math.sin(((f4 + (i * 0.25f)) % 1.0f) * 2.0d * 3.141592653589793d))) * 0.72f) + 0.28f);
                }
                for (int i2 = 0; i2 < 2; i2++) {
                    double d2 = (((360.0f * f5) + (i2 * 180.0f)) * 3.141592653589793d) / 180.0d;
                    float cos = (((float) Math.cos(d2)) * f) + intBitsToFloat;
                    float sin = (((float) Math.sin(d2)) * f) + intBitsToFloat2;
                    DrawScope.m5294drawCircleVaOC9Bg$default(drawScope, Color.m4738copywmQWz5c$default(paletteFor.getOrbit(), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), f2 * 0.34f, Offset.m4486constructorimpl((Float.floatToRawIntBits(sin) & 4294967295L) | (Float.floatToRawIntBits(cos) << 32)), 0.0f, null, null, 0, 120, null);
                }
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: drawSparkle-jzV_Hc0, reason: not valid java name */
    private static final void m8331drawSparklejzV_Hc0(DrawScope drawScope, float f, float f2, float f3, long j, float f4) {
        if (f3 <= 0.0f || f4 <= 0.02f) {
            return;
        }
        long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(j, RangesKt.coerceIn(f4, 0.0f, 1.0f), 0.0f, 0.0f, 0.0f, 14, null);
        float f5 = 0.3f * f3;
        Path Path = AndroidPath_androidKt.Path();
        Path.moveTo(f, f2 - f3);
        float f6 = f + f5;
        float f7 = f2 - f5;
        Path.lineTo(f6, f7);
        Path.lineTo(f + f3, f2);
        float f8 = f2 + f5;
        Path.lineTo(f6, f8);
        Path.lineTo(f, f2 + f3);
        float f9 = f - f5;
        Path.lineTo(f9, f8);
        Path.lineTo(f - f3, f2);
        Path.lineTo(f9, f7);
        Path.close();
        DrawScope.m5303drawPathLG529CI$default(drawScope, Path, m4738copywmQWz5c$default, 0.0f, null, null, 0, 60, null);
        DrawScope.m5294drawCircleVaOC9Bg$default(drawScope, m4738copywmQWz5c$default, f5, Offset.m4486constructorimpl((Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)), 0.0f, null, null, 0, 120, null);
    }

    /* renamed from: drawCrown-4WTKRHQ, reason: not valid java name */
    private static final void m8330drawCrown4WTKRHQ(DrawScope drawScope, long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() >> 32)) * 0.74f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() & 4294967295L)) * 0.52f;
        float intBitsToFloat3 = (Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() >> 32)) - intBitsToFloat) / 2.0f;
        float intBitsToFloat4 = ((Float.intBitsToFloat((int) (drawScope.mo5313getSizeNHjbRc() & 4294967295L)) - intBitsToFloat2) / 2.0f) + (Float.intBitsToFloat((int) (4294967295L & drawScope.mo5313getSizeNHjbRc())) * 0.05f);
        Path Path = AndroidPath_androidKt.Path();
        float f = intBitsToFloat4 + intBitsToFloat2;
        Path.moveTo(intBitsToFloat3, f);
        float f2 = (0.24f * intBitsToFloat2) + intBitsToFloat4;
        Path.lineTo(intBitsToFloat3, f2);
        float f3 = (intBitsToFloat2 * 0.56f) + intBitsToFloat4;
        Path.lineTo((0.25f * intBitsToFloat) + intBitsToFloat3, f3);
        Path.lineTo((0.5f * intBitsToFloat) + intBitsToFloat3, intBitsToFloat4);
        Path.lineTo((0.75f * intBitsToFloat) + intBitsToFloat3, f3);
        float f4 = intBitsToFloat3 + intBitsToFloat;
        Path.lineTo(f4, f2);
        Path.lineTo(f4, f);
        Path.close();
        DrawScope.m5303drawPathLG529CI$default(drawScope, Path, j, 0.0f, null, null, 0, 60, null);
    }

    private static final float AvatarFrameBox_AON4F6Q$lambda$1(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float AvatarFrameBox_AON4F6Q$lambda$2(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float AvatarFrameBox_AON4F6Q$lambda$3(State<Float> state) {
        return state.getValue().floatValue();
    }

    static final Unit AvatarFrameBox_AON4F6Q$lambda$6$lambda$5$lambda$4(float f, float f2, AvatarFrameStyle avatarFrameStyle, State state, State state2, State state3, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        drawFrameRing(Canvas, avatarFrameStyle, Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(Dp.m7522constructorimpl(f / 2.0f) + Dp.m7522constructorimpl(0.55f * f2))), RangesKt.coerceAtLeast(Canvas.mo405toPx0680j_4(Dp.m7522constructorimpl(f2 * 0.4f)), 1.5f), AvatarFrameBox_AON4F6Q$lambda$1(state), AvatarFrameBox_AON4F6Q$lambda$2(state2), AvatarFrameBox_AON4F6Q$lambda$3(state3));
        return Unit.INSTANCE;
    }
}
