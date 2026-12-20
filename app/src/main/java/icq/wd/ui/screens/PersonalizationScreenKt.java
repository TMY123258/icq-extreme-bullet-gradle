package com.icq.wd.ui.screens;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AdjustKt;
import androidx.compose.material.icons.filled.AutoAwesomeKt;
import androidx.compose.material.icons.filled.BlurOnKt;
import androidx.compose.material.icons.filled.BoltKt;
import androidx.compose.material.icons.filled.BuildKt;
import androidx.compose.material.icons.filled.CropFreeKt;
import androidx.compose.material.icons.filled.EcoKt;
import androidx.compose.material.icons.filled.EmojiEventsKt;
import androidx.compose.material.icons.filled.FavoriteKt;
import androidx.compose.material.icons.filled.LocalFloristKt;
import androidx.compose.material.icons.filled.LockKt;
import androidx.compose.material.icons.filled.MinimizeKt;
import androidx.compose.material.icons.filled.MovieKt;
import androidx.compose.material.icons.filled.MusicNoteKt;
import androidx.compose.material.icons.filled.RestoreKt;
import androidx.compose.material.icons.filled.SportsEsportsKt;
import androidx.compose.material.icons.filled.TouchAppKt;
import androidx.compose.material.icons.filled.VideocamKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.WaterDropKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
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
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import cd.vj;
import com.kyant.backdrop.Backdrop;
import com.kyant.shapes.Capsule;
import com.icq.wd.MainActivityKt;
import com.icq.wd.R;
import com.icq.wd.components.AppTextKt;
import com.icq.wd.components.AvatarFrameKt;
import com.icq.wd.components.AvatarFrameStore;
import com.icq.wd.components.AvatarFrameStyle;
import com.icq.wd.components.GlassDeckKt;
import com.icq.wd.components.LiquidSwitchKt;
import com.icq.wd.data.UserPrefs;
import com.icq.wd.service.AppSfx;
import com.icq.wd.service.BallStyle;
import com.icq.wd.service.BallStyleRenderer;
import com.icq.wd.service.CheckinManager;
import com.icq.wd.service.CustomBg;
import com.icq.wd.service.FloatingBallService;
import com.icq.wd.service.IslandStyle;
import com.icq.wd.service.LicenseManager;
import com.icq.wd.service.SfxPack;
import com.icq.wd.service.TaskCenterManager;
import com.icq.wd.ui.theme.AppFont;
import com.icq.wd.ui.theme.AppFontStyle;
import com.icq.wd.ui.theme.Gold;
import com.icq.wd.utils.CustomToast;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PersonalizationScreen.kt */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a%\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\n\u001aG\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0003¢\u0006\u0002\u0010\u0015\u001a=\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0003¢\u0006\u0002\u0010\u001a\u001a=\u0010\u001e\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0003¢\u0006\u0002\u0010 \u001aM\u0010!\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0003¢\u0006\u0002\u0010&\"\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006'²\u0006\n\u0010(\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020\tX\u008a\u0084\u0002²\u0006\f\u0010*\u001a\u0004\u0018\u00010+X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\tX\u008a\u008e\u0002"}, d2 = {"PersonalizationScreen", "", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "(Lcom/kyant/backdrop/Backdrop;Landroidx/compose/runtime/Composer;I)V", "PzHeader", "sp", "Lcom/icq/wd/ui/screens/SP;", "chipText", "", "(Lcom/kyant/backdrop/Backdrop;Lcom/icq/wd/ui/screens/SP;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "BgActionButton", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", FloatingBallService.EXTRA_ENABLED, "", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLcom/icq/wd/ui/screens/SP;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "FontStyleTile", "entry", "Lcom/icq/wd/ui/theme/AppFontStyle;", "selected", "(Landroidx/compose/ui/Modifier;Lcom/icq/wd/ui/theme/AppFontStyle;ZLcom/icq/wd/ui/screens/SP;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Lcom/icq/wd/service/SfxPack;", "getIcon", "(Lcom/icq/wd/service/SfxPack;)Landroidx/compose/ui/graphics/vector/ImageVector;", "SfxPackTile", "pack", "(Landroidx/compose/ui/Modifier;Lcom/icq/wd/service/SfxPack;ZLcom/icq/wd/ui/screens/SP;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "FrameTile", TtmlNode.TAG_STYLE, "Lcom/icq/wd/components/AvatarFrameStyle;", "unlocked", "progressText", "(Landroidx/compose/ui/Modifier;Lcom/icq/wd/components/AvatarFrameStyle;ZZLjava/lang/String;Lcom/icq/wd/ui/screens/SP;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app", "bgType", "bgFile", "bgPreview", "Landroid/graphics/Bitmap;", "ballSize", "", "ballAlpha", "ballAlwaysShow", "ballStyleId", "islandStyleId", "islandPhase", "ballTrailOn", "invasionStyleId"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PersonalizationScreenKt {

    /* compiled from: PersonalizationScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AvatarFrameStyle.values().length];
            try {
                iArr[AvatarFrameStyle.VIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AvatarFrameStyle.CHECKIN30.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AvatarFrameStyle.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SfxPack.values().length];
            try {
                iArr2[SfxPack.ARCADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SfxPack.GLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SfxPack.MINIMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SfxPack.SOFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SfxPack.SCIFI.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[SfxPack.MECHANICAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[SfxPack.RUBBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[SfxPack.ZEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[SfxPack.ORGANIC.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[SfxPack.DREAMY.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[SfxPack.CINEMATIC.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[SfxPack.KENNEY.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static final Unit BgActionButton$lambda$204(Modifier modifier, ImageVector imageVector, String str, boolean z, SP sp, Function0 function0, int i, int i2, Composer composer, int i3) {
        BgActionButton(modifier, imageVector, str, z, sp, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit FontStyleTile$lambda$208(Modifier modifier, AppFontStyle appFontStyle, boolean z, SP sp, Function0 function0, int i, int i2, Composer composer, int i3) {
        FontStyleTile(modifier, appFontStyle, z, sp, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit FrameTile$lambda$221(Modifier modifier, AvatarFrameStyle avatarFrameStyle, boolean z, boolean z2, String str, SP sp, Function0 function0, int i, int i2, Composer composer, int i3) {
        FrameTile(modifier, avatarFrameStyle, z, z2, str, sp, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$192(Backdrop backdrop, int i, Composer composer, int i2) {
        PersonalizationScreen(backdrop, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PzHeader$lambda$199(Backdrop backdrop, SP sp, String str, int i, Composer composer, int i2) {
        PzHeader(backdrop, sp, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SfxPackTile$lambda$212(Modifier modifier, SfxPack sfxPack, boolean z, SP sp, Function0 function0, int i, int i2, Composer composer, int i3) {
        SfxPackTile(modifier, sfxPack, z, sp, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PersonalizationScreen(final Backdrop backdrop, Composer composer, final int i) {
        int i2;
        final Backdrop backdrop2;
        Composer composer2;
        SharedPreferences sharedPreferences;
        String str;
        MutableState mutableState;
        MutableState<String> mutableState2;
        PersonalizationScreenKt$PersonalizationScreen$1$1 personalizationScreenKt$PersonalizationScreen$1$1;
        MutableFloatState mutableFloatState;
        Object obj;
        String str2;
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Composer startRestartGroup = composer.startRestartGroup(111144059);
        ComposerKt.sourceInformation(startRestartGroup, "C(PersonalizationScreen)N(backdrop)130@5810L7,131@5871L7,132@5892L520,145@6433L84,146@6539L78,151@6795L59,152@6873L24,154@6988L440,154@6957L471,164@7523L429,164@7451L501,178@8047L427,178@7975L499,195@8627L21,203@8952L74,204@9048L71,205@9146L77,207@9311L244,214@9621L32,215@9681L84,218@9864L262,225@10223L38,228@10346L73,231@10510L244,277@12206L1380,274@12122L55793:PersonalizationScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(backdrop) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            backdrop2 = backdrop;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(111144059, i2, -1, "com.icq.wd.ui.screens.PersonalizationScreen (PersonalizationScreen.kt:129)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume;
            ProvidableCompositionLocal<Boolean> localAppTheme = MainActivityKt.getLocalAppTheme();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localAppTheme);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            boolean booleanValue = ((Boolean) consume2).booleanValue();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564735645, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(booleanValue);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                long m8441getTextPrimary0d7_KjU = Gold.INSTANCE.m8441getTextPrimary0d7_KjU();
                long m8422getGold0d7_KjU = Gold.INSTANCE.m8422getGold0d7_KjU();
                Gold gold = Gold.INSTANCE;
                long m8435getPanelGlassGraphite0d7_KjU = booleanValue ? gold.m8435getPanelGlassGraphite0d7_KjU() : gold.m8434getPanelGlass0d7_KjU();
                Gold gold2 = Gold.INSTANCE;
                rememberedValue = new SP(booleanValue, m8441getTextPrimary0d7_KjU, m8422getGold0d7_KjU, m8435getPanelGlassGraphite0d7_KjU, Color.m4738copywmQWz5c$default(booleanValue ? gold2.m8433getInsetGraphite0d7_KjU() : gold2.m8432getInset0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), Gold.INSTANCE.m8426getHairline0d7_KjU(), Color.m4738copywmQWz5c$default(Color.INSTANCE.m4765getBlack0d7_KjU(), booleanValue ? 0.18f : 0.34f, 0.0f, 0.0f, 0.0f, 14, null), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8442getTextSecondary0d7_KjU(), 0.58f, 0.0f, 0.0f, 0.0f, 14, null), null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final SP sp = (SP) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564718769, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = context.getSharedPreferences("quanjianq_autopak", 0);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final SharedPreferences sharedPreferences2 = (SharedPreferences) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564715383, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = context.getSharedPreferences("float_prefs", 0);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            SharedPreferences sharedPreferences3 = (SharedPreferences) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MutableState<String> typeState = CustomBg.INSTANCE.getTypeState();
            MutableState<String> fileState = CustomBg.INSTANCE.getFileState();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564707210, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            MutableState mutableState3 = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            String PersonalizationScreen$lambda$3 = PersonalizationScreen$lambda$3(typeState);
            String PersonalizationScreen$lambda$4 = PersonalizationScreen$lambda$4(fileState);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564700653, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(context);
            int i3 = i2;
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                sharedPreferences = sharedPreferences3;
                str = PersonalizationScreen$lambda$3;
                PersonalizationScreenKt$PersonalizationScreen$1$1 personalizationScreenKt$PersonalizationScreen$1$12 = new PersonalizationScreenKt$PersonalizationScreen$1$1(mutableState3, context, typeState, fileState, null);
                mutableState = mutableState3;
                context = context;
                mutableState2 = typeState;
                personalizationScreenKt$PersonalizationScreen$1$1 = personalizationScreenKt$PersonalizationScreen$1$12;
                startRestartGroup.updateRememberedValue(personalizationScreenKt$PersonalizationScreen$1$1);
            } else {
                personalizationScreenKt$PersonalizationScreen$1$1 = rememberedValue6;
                sharedPreferences = sharedPreferences3;
                mutableState = mutableState3;
                str = PersonalizationScreen$lambda$3;
                mutableState2 = typeState;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(str, PersonalizationScreen$lambda$4, (Function2) personalizationScreenKt$PersonalizationScreen$1$1, startRestartGroup, 0);
            ActivityResultContracts.GetContent getContent = new ActivityResultContracts.GetContent();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564683544, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(context) | startRestartGroup.changedInstance(coroutineScope);
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function1() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$10$lambda$9(context, coroutineScope, (Uri) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(getContent, (Function1) rememberedValue7, startRestartGroup, 0);
            ActivityResultContracts.GetContent getContent2 = new ActivityResultContracts.GetContent();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564666778, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean changedInstance3 = startRestartGroup.changedInstance(context) | startRestartGroup.changedInstance(coroutineScope);
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function1() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$12$lambda$11(context, coroutineScope, (Uri) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ManagedActivityResultLauncher rememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(getContent2, (Function1) rememberedValue8, startRestartGroup, 0);
            final AvatarFrameStyle current = AvatarFrameStore.INSTANCE.current(context);
            final AvatarFrameStyle rememberAvatarFrame = AvatarFrameKt.rememberAvatarFrame(startRestartGroup, 0);
            final boolean valid = LicenseManager.INSTANCE.getState().getValue().getValid();
            final int max = Math.max(new UserPrefs(context).getCheckinTotalDays(), CheckinManager.INSTANCE.getState().getValue().getStreak());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564638171, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue9 = startRestartGroup.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = PrimitiveSnapshotStateKt.mutableFloatStateOf(sharedPreferences.getFloat("ball_size_dp", 30.0f));
                startRestartGroup.updateRememberedValue(rememberedValue9);
            }
            MutableFloatState mutableFloatState2 = (MutableFloatState) rememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564635102, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue10 = startRestartGroup.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = PrimitiveSnapshotStateKt.mutableFloatStateOf(sharedPreferences.getFloat("ball_alpha", 1.0f));
                startRestartGroup.updateRememberedValue(rememberedValue10);
            }
            final MutableFloatState mutableFloatState3 = (MutableFloatState) rememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564631960, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue11 = startRestartGroup.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(sharedPreferences.getBoolean("ball_always_show", false)), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue11);
            }
            final MutableState mutableState4 = (MutableState) rememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564626513, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue12 = startRestartGroup.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                String str3 = "gold_glass";
                if (!sharedPreferences2.contains("ball_style") ? (string3 = sharedPreferences.getString("ball_style", "gold_glass")) != null : (string3 = sharedPreferences2.getString("ball_style", "gold_glass")) != null) {
                    str3 = string3;
                }
                MutableState mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str3, null, 2, null);
                startRestartGroup.updateRememberedValue(mutableStateOf$default);
                rememberedValue12 = mutableStateOf$default;
            }
            final MutableState mutableState5 = (MutableState) rememberedValue12;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564616805, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue13 = startRestartGroup.rememberedValue();
            if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = new BallStyleRenderer();
                startRestartGroup.updateRememberedValue(rememberedValue13);
            }
            final BallStyleRenderer ballStyleRenderer = (BallStyleRenderer) rememberedValue13;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564614833, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue14 = startRestartGroup.rememberedValue();
            if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                rememberedValue14 = BitmapFactory.decodeResource(context.getResources(), R.drawable.ball_avatar);
                startRestartGroup.updateRememberedValue(rememberedValue14);
            }
            final Bitmap bitmap = (Bitmap) rememberedValue14;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564608799, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue15 = startRestartGroup.rememberedValue();
            String str4 = "classic";
            if (rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                if (!sharedPreferences2.contains("dynamic_island_style") ? (string2 = sharedPreferences.getString("dynamic_island_style", "classic")) == null : (string2 = sharedPreferences2.getString("dynamic_island_style", "classic")) == null) {
                    string2 = "classic";
                }
                mutableFloatState = mutableFloatState2;
                rememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(string2, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue15);
            } else {
                mutableFloatState = mutableFloatState2;
            }
            final MutableState mutableState6 = (MutableState) rememberedValue15;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564597535, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue16 = startRestartGroup.rememberedValue();
            if (rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                rememberedValue16 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.5f);
                startRestartGroup.updateRememberedValue(rememberedValue16);
            }
            final MutableFloatState mutableFloatState4 = (MutableFloatState) rememberedValue16;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564593564, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue17 = startRestartGroup.rememberedValue();
            if (rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                rememberedValue17 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(sharedPreferences.getBoolean("ball_trail_on", true)), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue17);
            }
            final MutableState mutableState7 = (MutableState) rememberedValue17;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564588145, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue18 = startRestartGroup.rememberedValue();
            if (rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                if (!sharedPreferences2.contains("invasion_style") ? (string = sharedPreferences.getString("invasion_style", "classic")) != null : (string = sharedPreferences2.getString("invasion_style", "classic")) != null) {
                    str4 = string;
                }
                obj = null;
                rememberedValue18 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue18);
            } else {
                obj = null;
            }
            final MutableState mutableState8 = (MutableState) rememberedValue18;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final float f = 0.0f;
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, obj);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -564532737, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(sp);
            Object rememberedValue19 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue19 == Composer.INSTANCE.getEmpty()) {
                rememberedValue19 = new Function1() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$40$lambda$39(f, sp, (DrawScope) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue19);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier drawBehind = DrawModifierKt.drawBehind(fillMaxSize$default, (Function1) rememberedValue19);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, drawBehind);
            final SharedPreferences sharedPreferences4 = sharedPreferences;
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2139161623, "C310@13735L21,307@13632L54020,1367@67691L218:PersonalizationScreen.kt#5tn54d");
            Modifier m822paddingqDBjuR0$default = PaddingKt.m822paddingqDBjuR0$default(WindowInsetsPadding_androidKt.statusBarsPadding(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null)), 0.0f, Dp.m7522constructorimpl(76.0f), 0.0f, 0.0f, 13, null);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(16.0f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m688spacedBy0680j_4, centerHorizontally, startRestartGroup, 54);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1124664569, "C322@14185L11970,317@14031L12124,563@26446L4419,557@26225L4640,655@31148L4473,649@30929L4692,749@35914L3741,743@35697L3958,832@39971L8979,826@39760L9190,1014@49265L10967,1008@49036L11196,1221@60653L6944,1211@60324L7273,1363@67611L31:PersonalizationScreen.kt#5tn54d");
            final float f2 = 0.0f;
            final MutableFloatState mutableFloatState5 = mutableFloatState;
            SettingsScreenKt.PrefGroup(0, "FLOATING BALL", "悬浮球调校", sp, null, ComposableLambdaKt.rememberComposableLambda(-1435530813, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82(SP.this, backdrop, sharedPreferences4, sharedPreferences2, ballStyleRenderer, bitmap, mutableFloatState5, mutableFloatState3, f2, mutableState5, mutableState4, mutableState7, context, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 197046, 16);
            final Context context2 = context;
            SettingsScreenKt.PrefGroup(1, "DYNAMIC ISLAND", "灵动岛样式", sp, "共 " + IslandStyle.getEntries().size() + " 款", ComposableLambdaKt.rememberComposableLambda(-449458836, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda54
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$96(SP.this, backdrop, mutableState6, sharedPreferences4, sharedPreferences2, context2, mutableFloatState4, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 197046, 0);
            final Context context3 = context;
            SettingsScreenKt.PrefGroup(2, "INVASION FX", "入侵动画", sp, "共 " + InvasionStyle.getEntries().size() + " 款", ComposableLambdaKt.rememberComposableLambda(1804833355, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda55
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$111(SP.this, backdrop, mutableState8, sharedPreferences4, sharedPreferences2, context3, mutableFloatState4, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 197046, 0);
            SettingsScreenKt.PrefGroup(3, "FONT STORE", "字体商店", sp, "共 " + AppFontStyle.getEntries().size() + " 款", ComposableLambdaKt.rememberComposableLambda(-235841750, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$123(SP.this, backdrop, context, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 197046, 0);
            SettingsScreenKt.PrefGroup(4, "SOUND PACK", "音效包", sp, "共 " + SfxPack.getEntries().size() + " 款", ComposableLambdaKt.rememberComposableLambda(2018450441, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda57
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$152(SP.this, backdrop, context, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 197046, 0);
            final Context context4 = context;
            SettingsScreenKt.PrefGroup(5, "AVATAR FRAME", "专属头像框 · 铭牌", sp, "共 " + AvatarFrameStyle.getEntries().size() + " 款", ComposableLambdaKt.rememberComposableLambda(-22224664, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda58
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$171(SP.this, backdrop, rememberAvatarFrame, valid, max, current, context4, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 197046, 0);
            String PersonalizationScreen$lambda$32 = PersonalizationScreen$lambda$3(mutableState2);
            if (Intrinsics.areEqual(PersonalizationScreen$lambda$32, "image")) {
                str2 = "图片";
            } else {
                str2 = Intrinsics.areEqual(PersonalizationScreen$lambda$32, MimeTypes.BASE_TYPE_VIDEO) ? "视频" : "默认";
            }
            String str5 = str2;
            final Context context5 = context;
            final MutableState<String> mutableState9 = mutableState2;
            final MutableState mutableState10 = mutableState;
            backdrop2 = backdrop;
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2062899769, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$189(SP.this, backdrop, mutableState9, mutableState10, rememberLauncherForActivityResult, rememberLauncherForActivityResult2, context5, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, startRestartGroup, 54);
            composer2 = startRestartGroup;
            SettingsScreenKt.PrefGroup(6, "CUSTOM BACKGROUND", "自定义背景", sp, str5, rememberComposableLambda, composer2, 197046, 0);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(140.0f)), composer2, 6);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            PzHeader(backdrop2, sp, "共 " + (BallStyle.getEntries().size() + IslandStyle.getEntries().size() + InvasionStyle.getEntries().size() + AvatarFrameStyle.getEntries().size()) + " 款样式", composer2, i3 & 14);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$192(Backdrop.this, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PersonalizationScreen$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PersonalizationScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final Bitmap PersonalizationScreen$lambda$6(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    static final Unit PersonalizationScreen$lambda$10$lambda$9(Context context, CoroutineScope coroutineScope, Uri uri) {
        if (uri != null) {
            CustomToast.INSTANCE.show(context, "正在设置背景图片…");
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PersonalizationScreenKt$PersonalizationScreen$pickBgImage$1$1$1(context, uri, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$12$lambda$11(Context context, CoroutineScope coroutineScope, Uri uri) {
        if (uri != null) {
            CustomToast.INSTANCE.show(context, "正在导入视频…");
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PersonalizationScreenKt$PersonalizationScreen$pickBgVideo$1$1$1(context, uri, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    private static final float PersonalizationScreen$lambda$14(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final float PersonalizationScreen$lambda$17(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final boolean PersonalizationScreen$lambda$20(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void PersonalizationScreen$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String PersonalizationScreen$lambda$23(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PersonalizationScreen$lambda$28(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final float PersonalizationScreen$lambda$31(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final boolean PersonalizationScreen$lambda$34(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void PersonalizationScreen$lambda$35(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String PersonalizationScreen$lambda$37(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final void PersonalizationScreen$persistBallAppearance(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, MutableState<Boolean> mutableState, MutableState<String> mutableState2) {
        sharedPreferences.edit().putFloat("ball_size_dp", PersonalizationScreen$lambda$14(mutableFloatState)).putFloat("ball_alpha", PersonalizationScreen$lambda$17(mutableFloatState2)).putBoolean("ball_always_show", PersonalizationScreen$lambda$20(mutableState)).putString("ball_style", PersonalizationScreen$lambda$23(mutableState2)).apply();
        sharedPreferences2.edit().putFloat("ball_size_dp", PersonalizationScreen$lambda$14(mutableFloatState)).putFloat("ball_alpha", PersonalizationScreen$lambda$17(mutableFloatState2)).putBoolean("ball_always_show", PersonalizationScreen$lambda$20(mutableState)).putString("ball_style", PersonalizationScreen$lambda$23(mutableState2)).apply();
    }

    private static final void PersonalizationScreen$persistIslandStyle(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, String str) {
        sharedPreferences.edit().putString("dynamic_island_style", str).apply();
        sharedPreferences2.edit().putString("dynamic_island_style", str).apply();
    }

    private static final void PersonalizationScreen$persistBallTrail(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, MutableState<Boolean> mutableState) {
        sharedPreferences.edit().putBoolean("ball_trail_on", PersonalizationScreen$lambda$34(mutableState)).apply();
        sharedPreferences2.edit().putBoolean("ball_trail_on", PersonalizationScreen$lambda$34(mutableState)).apply();
    }

    private static final void PersonalizationScreen$persistInvasionStyle(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, String str) {
        sharedPreferences.edit().putString("invasion_style", str).apply();
        sharedPreferences2.edit().putString("invasion_style", str).apply();
    }

    static final Unit PersonalizationScreen$lambda$40$lambda$39(float f, SP sp, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        double d = f * 3.141592653589793d;
        float sin = (float) Math.sin(d);
        float cos = (float) Math.cos(d);
        Brush.Companion companion = Brush.INSTANCE;
        Color[] colorArr = new Color[2];
        colorArr[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), sp.getIsLight() ? 0.1f : 0.15f, 0.0f, 0.0f, 0.0f, 14, null));
        colorArr[1] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
        List listOf = CollectionsKt.listOf((Object[]) colorArr);
        float intBitsToFloat = Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * ((sin * 0.05f) + 0.88f);
        float f2 = cos * 0.04f;
        DrawScope.m5306drawRectAsUm42w$default(drawBehind, Brush.Companion.m4690radialGradientP_VxKs$default(companion, listOf, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() & 4294967295L)) * (f2 + 0.04f)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * 0.9f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        Brush.Companion companion2 = Brush.INSTANCE;
        Color[] colorArr2 = new Color[2];
        colorArr2[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8417getBronze0d7_KjU(), sp.getIsLight() ? 0.08f : 0.12f, 0.0f, 0.0f, 0.0f, 14, null));
        colorArr2[1] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
        DrawScope.m5306drawRectAsUm42w$default(drawBehind, Brush.Companion.m4690radialGradientP_VxKs$default(companion2, CollectionsKt.listOf((Object[]) colorArr2), Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * (0.06f - (sin * 0.04f))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() & 4294967295L)) * (0.93f - f2)) & 4294967295L)), 1.0f * Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)), 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        Brush.Companion companion3 = Brush.INSTANCE;
        Color[] colorArr3 = new Color[2];
        colorArr3[0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), sp.getIsLight() ? 0.05f : 0.07f, 0.0f, 0.0f, 0.0f, 14, null));
        colorArr3[1] = Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU());
        List listOf2 = CollectionsKt.listOf((Object[]) colorArr3);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * ((cos * 0.06f) + 0.5f);
        DrawScope.m5306drawRectAsUm42w$default(drawBehind, Brush.Companion.m4690radialGradientP_VxKs$default(companion3, listOf2, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() & 4294967295L)) * 1.02f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat2) << 32)), Float.intBitsToFloat((int) (drawBehind.mo5313getSizeNHjbRc() >> 32)) * 0.8f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82(final SP sp, final Backdrop backdrop, final SharedPreferences sharedPreferences, final SharedPreferences sharedPreferences2, final BallStyleRenderer ballStyleRenderer, final Bitmap bitmap, final MutableFloatState mutableFloatState, final MutableFloatState mutableFloatState2, final float f, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final Context context, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C326@14321L17,331@14536L11605,323@14203L11938:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1435530813, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:323)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -860604908, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda7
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(908200469, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81(SP.this, sharedPreferences, sharedPreferences2, ballStyleRenderer, bitmap, mutableFloatState, mutableFloatState2, f, mutableState, mutableState2, backdrop, mutableState3, context, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81(SP sp, final SharedPreferences sharedPreferences, final SharedPreferences sharedPreferences2, final BallStyleRenderer ballStyleRenderer, final Bitmap bitmap, final MutableFloatState mutableFloatState, final MutableFloatState mutableFloatState2, final float f, final MutableState mutableState, final MutableState mutableState2, Backdrop backdrop, final MutableState mutableState3, Context context, BoxScope GlassPanel, Composer composer, int i) {
        final MutableState mutableState4;
        final MutableFloatState mutableFloatState3;
        String str;
        String str2;
        float f2;
        int i2;
        final MutableFloatState mutableFloatState4;
        String str3;
        int i3;
        Context context2;
        char c;
        final boolean z;
        String str4;
        boolean changed;
        Object rememberedValue;
        String str5;
        String str6;
        String str7;
        String str8;
        char c2;
        int i4;
        boolean z2;
        BallStyle ballStyle;
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C332@14558L11565:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(908200469, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:332)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1587090260, "C334@14653L2460,380@17138L12,392@17656L17,393@17727L27,383@17206L574,395@17805L12,407@18331L18,408@18403L27,398@17874L582,410@18481L12,418@18841L39,420@18970L216,414@18640L1983,453@20649L12,461@21015L39,463@21144L288,457@20814L2120,498@22960L12,501@23062L3039:PersonalizationScreen.kt#5tn54d");
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -1221442594, "C340@14965L486,350@15480L1607:PersonalizationScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1803452140, "C341@15027L193,345@15253L168:PersonalizationScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("实时预览", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("拖动滑杆即时看到大小与透明度", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(64.0f)), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(16.0f))), sp.getInset(), null, 2, null), Dp.m7522constructorimpl(1.0f), sp.getHairline(), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(16.0f)));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, m275borderxT4_qwU);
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
            Updater.m4017setimpl(m4009constructorimpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1926959336, "C362@16157L21,363@16213L844,359@15979L1078:PersonalizationScreen.kt#5tn54d");
            Modifier m864size3ABfNKs = SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(PersonalizationScreen$lambda$14(mutableFloatState)));
            ComposerKt.sourceInformationMarkerStart(composer, 1738959978, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$50$lambda$49$lambda$45$lambda$44(MutableFloatState.this, (GraphicsLayerScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier graphicsLayer = GraphicsLayerModifierKt.graphicsLayer(m864size3ABfNKs, (Function1) rememberedValue2);
            ComposerKt.sourceInformationMarkerStart(composer, 1738962593, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(ballStyleRenderer) | composer.changedInstance(bitmap);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                mutableState4 = mutableState;
                rememberedValue3 = new Function1() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$50$lambda$49$lambda$48$lambda$47(BallStyleRenderer.this, f, bitmap, mutableState4, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            } else {
                mutableState4 = mutableState;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(graphicsLayer, (Function1) rememberedValue3, composer, 0);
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
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            ImageVector cropFree = CropFreeKt.getCropFree(Icons.Filled.INSTANCE);
            String str9 = ((int) PersonalizationScreen$lambda$14(mutableFloatState)) + " dp";
            float PersonalizationScreen$lambda$14 = PersonalizationScreen$lambda$14(mutableFloatState);
            ClosedFloatingPointRange<Float> rangeTo = RangesKt.rangeTo(20.0f, 60.0f);
            long accent = sp.getAccent();
            ComposerKt.sourceInformationMarkerStart(composer, -1020943120, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                mutableFloatState3 = mutableFloatState;
                rememberedValue4 = new Function1() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$52$lambda$51(MutableFloatState.this, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            } else {
                mutableFloatState3 = mutableFloatState;
            }
            Function1 function1 = (Function1) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1020940838, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(sharedPreferences) | composer.changedInstance(sharedPreferences2);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                str = "C89@4557L9:Column.kt#2w3rfo";
                str2 = "CC(remember):PersonalizationScreen.kt#9igjgp";
                final MutableFloatState mutableFloatState5 = mutableFloatState3;
                f2 = 0.0f;
                i2 = 0;
                Function0 function0 = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$54$lambda$53(sharedPreferences, sharedPreferences2, mutableFloatState5, mutableFloatState2, mutableState2, mutableState4);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue5 = function0;
            } else {
                str = "C89@4557L9:Column.kt#2w3rfo";
                str2 = "CC(remember):PersonalizationScreen.kt#9igjgp";
                f2 = 0.0f;
                i2 = 0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            String str10 = str;
            float f3 = f2;
            int i5 = i2;
            SettingsScreenKt.m8403SliderBlockmwpFuRA(cropFree, "悬浮球大小", str9, "20 ~ 60 dp", PersonalizationScreen$lambda$14, rangeTo, accent, sp, function1, (Function0) rememberedValue5, composer, 100666416);
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp, f3, composer, i5, 2);
            ImageVector blurOn = BlurOnKt.getBlurOn(Icons.Filled.INSTANCE);
            String str11 = ((int) (PersonalizationScreen$lambda$17(mutableFloatState2) * 100.0f)) + "%";
            float PersonalizationScreen$lambda$17 = PersonalizationScreen$lambda$17(mutableFloatState2);
            ClosedFloatingPointRange<Float> rangeTo2 = RangesKt.rangeTo(0.2f, 1.0f);
            long accent2 = sp.getAccent();
            String str12 = str2;
            ComposerKt.sourceInformationMarkerStart(composer, -1020921519, str12);
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                mutableFloatState4 = mutableFloatState2;
                rememberedValue6 = new Function1() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$56$lambda$55(MutableFloatState.this, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            } else {
                mutableFloatState4 = mutableFloatState2;
            }
            Function1 function12 = (Function1) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1020919206, str12);
            boolean changedInstance3 = composer.changedInstance(sharedPreferences) | composer.changedInstance(sharedPreferences2);
            Object rememberedValue7 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                str3 = str12;
                final MutableFloatState mutableFloatState6 = mutableFloatState4;
                Function0 function02 = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$58$lambda$57(sharedPreferences, sharedPreferences2, mutableFloatState, mutableFloatState6, mutableState2, mutableState);
                    }
                };
                composer.updateRememberedValue(function02);
                rememberedValue7 = function02;
            } else {
                str3 = str12;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SettingsScreenKt.m8403SliderBlockmwpFuRA(blurOn, "悬浮球透明度", str11, "20% ~ 100%", PersonalizationScreen$lambda$17, rangeTo2, accent2, sp, function12, (Function0) rememberedValue7, composer, 100666416);
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp, f3, composer, i5, 2);
            final boolean PersonalizationScreen$lambda$20 = PersonalizationScreen$lambda$20(mutableState2);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f3, 1, null);
            String str13 = str3;
            ComposerKt.sourceInformationMarkerStart(composer, -1020905178, str13);
            Object rememberedValue8 = composer.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(rememberedValue8);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1020900873, str13);
            boolean changed2 = composer.changed(PersonalizationScreen$lambda$20) | composer.changedInstance(sharedPreferences) | composer.changedInstance(sharedPreferences2);
            Object rememberedValue9 = composer.rememberedValue();
            if (changed2 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                Function0 function03 = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$61$lambda$60(PersonalizationScreen$lambda$20, mutableState2, sharedPreferences, sharedPreferences2, mutableFloatState, mutableFloatState2, mutableState);
                    }
                };
                composer.updateRememberedValue(function03);
                rememberedValue9 = function03;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(fillMaxWidth$default2, mutableInteractionSource, null, false, null, null, (Function0) rememberedValue9, 28, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, i5));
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
            Updater.m4017setimpl(m4009constructorimpl5, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1036997168, "C428@19398L56,429@19483L29,430@19541L483,440@20053L29,443@20233L157,441@20111L486:PersonalizationScreen.kt#5tn54d");
            SettingsScreenKt.m8397IconBadge7njIho0(VisibilityKt.getVisibility(Icons.Filled.INSTANCE), sp.getAccent(), Dp.m7522constructorimpl(34.0f), sp, 0.0f, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 16);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f)), composer, 6);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, i5);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, i5));
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer, weight$default2);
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
            Updater.m4017setimpl(m4009constructorimpl6, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, str10);
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1954777874, "C431@19603L194,435@19830L164:PersonalizationScreen.kt#5tn54d");
            final SharedPreferences sharedPreferences3 = sharedPreferences;
            int i6 = 6;
            final SharedPreferences sharedPreferences4 = sharedPreferences2;
            AppTextKt.m8326BasicTextRWo7tUw("悬浮球常显", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("不随服务状态自动隐藏", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f)), composer, 6);
            boolean PersonalizationScreen$lambda$202 = PersonalizationScreen$lambda$20(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, 659310817, str13);
            boolean changedInstance4 = composer.changedInstance(sharedPreferences3) | composer.changedInstance(sharedPreferences4);
            Object rememberedValue10 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                Function1 function13 = new Function1() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$65$lambda$64$lambda$63(MutableState.this, sharedPreferences3, sharedPreferences4, mutableFloatState, mutableFloatState2, mutableState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(function13);
                rememberedValue10 = function13;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LiquidSwitchKt.m8340LiquidSwitchwBJOh4Y(PersonalizationScreen$lambda$202, (Function1) rememberedValue10, backdrop, null, sp.getAccent(), Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            final boolean PersonalizationScreen$lambda$34 = PersonalizationScreen$lambda$34(mutableState3);
            Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1020835610, str13);
            Object rememberedValue11 = composer.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(rememberedValue11);
            }
            MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) rememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1020831233, str13);
            boolean changed3 = composer.changed(PersonalizationScreen$lambda$34) | composer.changedInstance(sharedPreferences3) | composer.changedInstance(sharedPreferences4);
            Object rememberedValue12 = composer.rememberedValue();
            if (changed3 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda52
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$68$lambda$67(PersonalizationScreen$lambda$34, mutableState3, sharedPreferences3, sharedPreferences4);
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN43 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(fillMaxWidth$default3, mutableInteractionSource2, null, false, null, null, (Function0) rememberedValue12, 28, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier7 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN43);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor7);
            } else {
                composer.useNode();
            }
            Composer m4009constructorimpl7 = Updater.m4009constructorimpl(composer);
            Updater.m4017setimpl(m4009constructorimpl7, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl7, Integer.valueOf(hashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl7, materializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 545356912, "C472@21644L57,473@21730L29,474@21788L484,484@22301L29,487@22478L223,485@22359L549:PersonalizationScreen.kt#5tn54d");
            SettingsScreenKt.m8397IconBadge7njIho0(AutoAwesomeKt.getAutoAwesome(Icons.Filled.INSTANCE), sp.getAccent(), Dp.m7522constructorimpl(34.0f), sp, 0.0f, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 16);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f)), composer, 6);
            Modifier weight$default3 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier8 = ComposedModifierKt.materializeModifier(composer, weight$default3);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor8);
            } else {
                composer.useNode();
            }
            Composer m4009constructorimpl8 = Updater.m4009constructorimpl(composer);
            Updater.m4017setimpl(m4009constructorimpl8, columnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl8, Integer.valueOf(hashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl8, materializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, str10);
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -372425778, "C475@21850L193,479@22076L166:PersonalizationScreen.kt#5tn54d");
            String str14 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            String str15 = "C101@5233L9:Row.kt#2w3rfo";
            AppTextKt.m8326BasicTextRWo7tUw("移动拖尾", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("拖动悬浮球时洒落金色尾焰", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f)), composer, 6);
            boolean PersonalizationScreen$lambda$342 = PersonalizationScreen$lambda$34(mutableState3);
            ComposerKt.sourceInformationMarkerStart(composer, 710354466, str13);
            boolean changedInstance5 = composer.changedInstance(sharedPreferences3) | composer.changedInstance(sharedPreferences4);
            Object rememberedValue13 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = new Function1() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda53
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$70(MutableState.this, sharedPreferences3, sharedPreferences4, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LiquidSwitchKt.m8340LiquidSwitchwBJOh4Y(PersonalizationScreen$lambda$342, (Function1) rememberedValue13, backdrop, null, sp.getAccent(), Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            Modifier m819paddingVpY3zN44 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap9 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier9 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN44);
            Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor9);
            } else {
                composer.useNode();
            }
            Composer m4009constructorimpl9 = Updater.m4009constructorimpl(composer);
            Updater.m4017setimpl(m4009constructorimpl9, columnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl9, Integer.valueOf(hashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl9, materializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, str10);
            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2026860857, "C506@23290L181,510@23500L182,514@23711L30:PersonalizationScreen.kt#5tn54d");
            String str16 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            String str17 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            String str18 = str13;
            AppTextKt.m8326BasicTextRWo7tUw("球体样式", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            Composer composer2 = composer;
            AppTextKt.m8326BasicTextRWo7tUw("共 " + BallStyle.getEntries().size() + " 款可选 · 点击立即应用", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 0, 1018);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f)), composer2, 6);
            List chunked = CollectionsKt.chunked(BallStyle.getEntries(), 4);
            composer2.startReplaceGroup(2005062711);
            ComposerKt.sourceInformation(composer2, "*517@23922L2026");
            int i7 = 0;
            for (Object obj : chunked) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List<BallStyle> list = (List) obj;
                Modifier fillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(7.0f));
                String str19 = str14;
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str19);
                MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, i6);
                String str20 = str17;
                char c3 = 60377;
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str20);
                int hashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap10 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier10 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default4);
                Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                List list2 = chunked;
                String str21 = str16;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str21);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor10);
                } else {
                    composer2.useNode();
                }
                Composer m4009constructorimpl10 = Updater.m4009constructorimpl(composer2);
                Updater.m4017setimpl(m4009constructorimpl10, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl10, Integer.valueOf(hashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl10, materializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                String str22 = str15;
                char c4 = 55029;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str22);
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 340123899, "C:PersonalizationScreen.kt#5tn54d");
                composer2.startReplaceGroup(1534992501);
                ComposerKt.sourceInformation(composer2, "*533@25031L633,525@24492L1214");
                for (final BallStyle ballStyle2 : list) {
                    if (ballStyle2 == BallStyle.AURORA || ballStyle2 == BallStyle.DRAGON) {
                        context2 = context;
                        if (!TaskCenterManager.INSTANCE.isSkinUnlocked(context2, ballStyle2.getId())) {
                            c = c4;
                            z = true;
                            Modifier weight$default4 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
                            boolean areEqual = Intrinsics.areEqual(ballStyle2.getId(), PersonalizationScreen$lambda$23(mutableState));
                            str4 = str18;
                            ComposerKt.sourceInformationMarkerStart(composer2, 24300714, str4);
                            changed = composer2.changed(z) | composer2.changedInstance(context2) | composer2.changed(ballStyle2.ordinal()) | composer2.changedInstance(sharedPreferences3) | composer2.changedInstance(sharedPreferences4);
                            rememberedValue = composer2.rememberedValue();
                            if (!changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                str5 = str22;
                                str6 = str4;
                                str7 = str19;
                                final Context context3 = context2;
                                str8 = str20;
                                final SharedPreferences sharedPreferences5 = sharedPreferences4;
                                final SharedPreferences sharedPreferences6 = sharedPreferences3;
                                c2 = 60377;
                                i4 = i7;
                                Function0 function04 = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda43
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77$lambda$75$lambda$74$lambda$73(z, context3, ballStyle2, mutableState, sharedPreferences6, sharedPreferences5, mutableFloatState, mutableFloatState2, mutableState2);
                                    }
                                };
                                z2 = z;
                                ballStyle = ballStyle2;
                                composer2.updateRememberedValue(function04);
                                rememberedValue = function04;
                            } else {
                                str5 = str22;
                                z2 = z;
                                ballStyle = ballStyle2;
                                str6 = str4;
                                str7 = str19;
                                i4 = i7;
                                str8 = str20;
                                c2 = 60377;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            SettingsScreenKt.BallStyleTile(weight$default4, ballStyle, areEqual, ballStyleRenderer, bitmap, sp, z2, (Function0) rememberedValue, composer, 0, 0);
                            sharedPreferences3 = sharedPreferences;
                            composer2 = composer;
                            i7 = i4;
                            c3 = c2;
                            str19 = str7;
                            c4 = c;
                            str22 = str5;
                            str20 = str8;
                            str18 = str6;
                            sharedPreferences4 = sharedPreferences2;
                        }
                    } else {
                        context2 = context;
                    }
                    c = c4;
                    z = false;
                    Modifier weight$default42 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
                    boolean areEqual2 = Intrinsics.areEqual(ballStyle2.getId(), PersonalizationScreen$lambda$23(mutableState));
                    str4 = str18;
                    ComposerKt.sourceInformationMarkerStart(composer2, 24300714, str4);
                    changed = composer2.changed(z) | composer2.changedInstance(context2) | composer2.changed(ballStyle2.ordinal()) | composer2.changedInstance(sharedPreferences3) | composer2.changedInstance(sharedPreferences4);
                    rememberedValue = composer2.rememberedValue();
                    if (changed) {
                    }
                    str5 = str22;
                    str6 = str4;
                    str7 = str19;
                    final Context context32 = context2;
                    str8 = str20;
                    final SharedPreferences sharedPreferences52 = sharedPreferences4;
                    final SharedPreferences sharedPreferences62 = sharedPreferences3;
                    c2 = 60377;
                    i4 = i7;
                    Function0 function042 = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77$lambda$75$lambda$74$lambda$73(z, context32, ballStyle2, mutableState, sharedPreferences62, sharedPreferences52, mutableFloatState, mutableFloatState2, mutableState2);
                        }
                    };
                    z2 = z;
                    ballStyle = ballStyle2;
                    composer2.updateRememberedValue(function042);
                    rememberedValue = function042;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    SettingsScreenKt.BallStyleTile(weight$default42, ballStyle, areEqual2, ballStyleRenderer, bitmap, sp, z2, (Function0) rememberedValue, composer, 0, 0);
                    sharedPreferences3 = sharedPreferences;
                    composer2 = composer;
                    i7 = i4;
                    c3 = c2;
                    str19 = str7;
                    c4 = c;
                    str22 = str5;
                    str20 = str8;
                    str18 = str6;
                    sharedPreferences4 = sharedPreferences2;
                }
                String str23 = str22;
                String str24 = str19;
                int i9 = i7;
                String str25 = str20;
                String str26 = str18;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1535042705);
                ComposerKt.sourceInformation(composer2, "*546@25849L27");
                int size = 4 - list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (i9 != CollectionsKt.getLastIndex(list2)) {
                    composer2.startReplaceGroup(-277538835);
                    ComposerKt.sourceInformation(composer2, "549@26016L29");
                    i3 = 6;
                    SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer2, 6);
                } else {
                    i3 = 6;
                    composer2.startReplaceGroup(-39579054);
                }
                composer2.endReplaceGroup();
                sharedPreferences3 = sharedPreferences;
                sharedPreferences4 = sharedPreferences2;
                chunked = list2;
                str16 = str21;
                i7 = i8;
                str14 = str24;
                str15 = str23;
                str17 = str25;
                str18 = str26;
                i6 = i3;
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

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$50$lambda$49$lambda$45$lambda$44(MutableFloatState mutableFloatState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(PersonalizationScreen$lambda$17(mutableFloatState));
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$52$lambda$51(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$54$lambda$53(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, MutableState mutableState, MutableState mutableState2) {
        PersonalizationScreen$persistBallAppearance(sharedPreferences, sharedPreferences2, mutableFloatState, mutableFloatState2, mutableState, mutableState2);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$56$lambda$55(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$58$lambda$57(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, MutableState mutableState, MutableState mutableState2) {
        PersonalizationScreen$persistBallAppearance(sharedPreferences, sharedPreferences2, mutableFloatState, mutableFloatState2, mutableState, mutableState2);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$61$lambda$60(boolean z, MutableState mutableState, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, MutableState mutableState2) {
        AppSfx.INSTANCE.playKey();
        PersonalizationScreen$lambda$21(mutableState, !z);
        PersonalizationScreen$persistBallAppearance(sharedPreferences, sharedPreferences2, mutableFloatState, mutableFloatState2, mutableState, mutableState2);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$65$lambda$64$lambda$63(MutableState mutableState, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, MutableState mutableState2, boolean z) {
        PersonalizationScreen$lambda$21(mutableState, z);
        PersonalizationScreen$persistBallAppearance(sharedPreferences, sharedPreferences2, mutableFloatState, mutableFloatState2, mutableState, mutableState2);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$68$lambda$67(boolean z, MutableState mutableState, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        AppSfx.INSTANCE.playKey();
        PersonalizationScreen$lambda$35(mutableState, !z);
        FloatingBallService.INSTANCE.setTrailEnabled(PersonalizationScreen$lambda$34(mutableState));
        PersonalizationScreen$persistBallTrail(sharedPreferences, sharedPreferences2, mutableState);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71$lambda$70(MutableState mutableState, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, boolean z) {
        PersonalizationScreen$lambda$35(mutableState, z);
        FloatingBallService.INSTANCE.setTrailEnabled(z);
        PersonalizationScreen$persistBallTrail(sharedPreferences, sharedPreferences2, mutableState);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77$lambda$75$lambda$74$lambda$73(boolean z, Context context, BallStyle ballStyle, MutableState mutableState, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, MutableState mutableState2) {
        AppSfx.INSTANCE.playKey();
        if (z) {
            CustomToast.INSTANCE.show(context, "限定皮肤 · 「任务中心」幸运转盘抽取解锁");
        } else {
            mutableState.setValue(ballStyle.getId());
            PersonalizationScreen$persistBallAppearance(sharedPreferences, sharedPreferences2, mutableFloatState, mutableFloatState2, mutableState2, mutableState);
            CustomToast.INSTANCE.show(context, "样式已切换：" + ballStyle.getLabel());
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$96(final SP sp, Backdrop backdrop, final MutableState mutableState, final SharedPreferences sharedPreferences, final SharedPreferences sharedPreferences2, final Context context, final MutableFloatState mutableFloatState, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C567@26582L17,572@26797L4054,564@26464L4387:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-449458836, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:564)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1861759869, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda17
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(1313440062, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$96$lambda$95(SP.this, mutableState, sharedPreferences, sharedPreferences2, context, mutableFloatState, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$96$lambda$95(SP sp, final MutableState mutableState, final SharedPreferences sharedPreferences, final SharedPreferences sharedPreferences2, final Context context, MutableFloatState mutableFloatState, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C573@26819L4014:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1313440062, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:573)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1545251299, "C574@26877L2072,612@28974L12,613@29011L1800:PersonalizationScreen.kt#5tn54d");
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -2035936615, "C580@27189L497,591@27755L1168:PersonalizationScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1341233824, "C581@27251L195,585@27479L177:PersonalizationScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("顶部悬浮胶囊", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            Composer composer2 = composer;
            AppTextKt.m8326BasicTextRWo7tUw("需在主页开启「灵动岛」后生效 · 点击立即切换", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), Dp.m7522constructorimpl(9.0f), Dp.m7522constructorimpl(4.0f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN42);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor4);
            } else {
                composer2.useNode();
            }
            Composer m4009constructorimpl4 = Updater.m4009constructorimpl(composer2);
            Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -189397966, "C599@28268L308,605@28609L28,606@28670L223:PersonalizationScreen.kt#5tn54d");
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), ColorKt.Color(IslandStyle.INSTANCE.fromId(PersonalizationScreen$lambda$28(mutableState)).getAccent()), null, 2, null), composer2, 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer2, 6);
            String str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            String str2 = "C101@5233L9:Row.kt#2w3rfo";
            int i2 = -1159599143;
            AppTextKt.m8326BasicTextRWo7tUw(IslandStyle.INSTANCE.fromId(PersonalizationScreen$lambda$28(mutableState)).getLabel(), null, new TextStyle(sp.getAccent(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 0, 1018);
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
            SP sp2 = sp;
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp2, 0.0f, composer2, 0, 2);
            Object obj = null;
            Modifier m819paddingVpY3zN43 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN43);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m4017setimpl(m4009constructorimpl5, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1417665639, "C:PersonalizationScreen.kt#5tn54d");
            List chunked = CollectionsKt.chunked(IslandStyle.getEntries(), 2);
            composer2.startReplaceGroup(-1616833829);
            ComposerKt.sourceInformation(composer2, "*620@29405L1247");
            int i3 = 0;
            for (Object obj2 : chunked) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List<IslandStyle> list = (List) obj2;
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj);
                Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(7.0f));
                String str3 = str;
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str3);
                MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, i2, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default2);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor6);
                } else {
                    composer2.useNode();
                }
                Composer m4009constructorimpl6 = Updater.m4009constructorimpl(composer2);
                Updater.m4017setimpl(m4009constructorimpl6, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                String str4 = str2;
                char c = 55029;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str4);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -310861667, "C:PersonalizationScreen.kt#5tn54d");
                composer2.startReplaceGroup(1929635046);
                ComposerKt.sourceInformation(composer2, "*631@30103L348,625@29705L788");
                for (final IslandStyle islandStyle : list) {
                    Modifier weight$default2 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
                    boolean areEqual = Intrinsics.areEqual(islandStyle.getId(), PersonalizationScreen$lambda$28(mutableState));
                    float PersonalizationScreen$lambda$31 = PersonalizationScreen$lambda$31(mutableFloatState);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1713209876, "CC(remember):PersonalizationScreen.kt#9igjgp");
                    boolean changed = composer2.changed(islandStyle.ordinal()) | composer2.changedInstance(sharedPreferences) | composer2.changedInstance(sharedPreferences2) | composer2.changedInstance(context);
                    Object rememberedValue = composer2.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$96$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91$lambda$90$lambda$89$lambda$88(IslandStyle.this, context, mutableState, sharedPreferences, sharedPreferences2);
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    String str5 = str3;
                    Composer composer3 = composer2;
                    SettingsScreenKt.IslandStyleTile(weight$default2, islandStyle, areEqual, PersonalizationScreen$lambda$31, sp2, (Function0) rememberedValue, composer3, 0, 0);
                    sp2 = sp;
                    i3 = i3;
                    str4 = str4;
                    c = 55029;
                    composer2 = composer3;
                    str3 = str5;
                }
                int i5 = i3;
                String str6 = str3;
                Composer composer4 = composer2;
                String str7 = str4;
                composer4.endReplaceGroup();
                if (list.size() < 2) {
                    composer4.startReplaceGroup(1929664304);
                    ComposerKt.sourceInformation(composer4, "639@30591L27");
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), composer4, 0);
                } else {
                    composer4.startReplaceGroup(-340296819);
                }
                composer4.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                if (i5 != CollectionsKt.getLastIndex(chunked)) {
                    composer4.startReplaceGroup(-514304650);
                    ComposerKt.sourceInformation(composer4, "641@30726L29");
                    SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer4, 6);
                } else {
                    composer4.startReplaceGroup(1205942953);
                }
                composer4.endReplaceGroup();
                sp2 = sp;
                str2 = str7;
                str = str6;
                i3 = i4;
                obj = null;
                i2 = -1159599143;
                composer2 = composer4;
            }
            Composer composer5 = composer2;
            composer5.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$96$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91$lambda$90$lambda$89$lambda$88(IslandStyle islandStyle, Context context, MutableState mutableState, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        AppSfx.INSTANCE.playKey();
        mutableState.setValue(islandStyle.getId());
        PersonalizationScreen$persistIslandStyle(sharedPreferences, sharedPreferences2, islandStyle.getId());
        CustomToast.INSTANCE.show(context, "灵动岛样式：" + islandStyle.getLabel());
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$111(final SP sp, Backdrop backdrop, final MutableState mutableState, final SharedPreferences sharedPreferences, final SharedPreferences sharedPreferences2, final Context context, final MutableFloatState mutableFloatState, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C659@31284L17,664@31499L4108,656@31166L4441:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1804833355, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:656)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -721929060, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda23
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(-727235043, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$111$lambda$110(SP.this, mutableState, sharedPreferences, sharedPreferences2, context, mutableFloatState, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$111$lambda$110(SP sp, final MutableState mutableState, final SharedPreferences sharedPreferences, final SharedPreferences sharedPreferences2, final Context context, MutableFloatState mutableFloatState, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C665@31521L4068:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-727235043, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:665)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -35227800, "C666@31579L2043,704@33647L12,705@33684L1883:PersonalizationScreen.kt#5tn54d");
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -525915689, "C672@31891L502,683@32462L1134:PersonalizationScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1443711492, "C673@31953L199,677@32185L178:PersonalizationScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("激活后的全屏入场动画", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            Composer composer2 = composer;
            AppTextKt.m8326BasicTextRWo7tUw("点「ICQ」或激活成功时播放 · 点击立即切换", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), Dp.m7522constructorimpl(9.0f), Dp.m7522constructorimpl(4.0f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN42);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor4);
            } else {
                composer2.useNode();
            }
            Composer m4009constructorimpl4 = Updater.m4009constructorimpl(composer2);
            Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1320622805, "C691@32975L270,697@33278L28,698@33339L227:PersonalizationScreen.kt#5tn54d");
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), sp.getAccent(), null, 2, null), composer2, 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer2, 6);
            String str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            String str2 = "C101@5233L9:Row.kt#2w3rfo";
            int i2 = -1159599143;
            AppTextKt.m8326BasicTextRWo7tUw(InvasionStyle.INSTANCE.fromId(PersonalizationScreen$lambda$37(mutableState)).getLabel(), null, new TextStyle(sp.getAccent(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 0, 1018);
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
            SP sp2 = sp;
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp2, 0.0f, composer2, 0, 2);
            Object obj = null;
            Modifier m819paddingVpY3zN43 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN43);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m4017setimpl(m4009constructorimpl5, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1367277259, "C:PersonalizationScreen.kt#5tn54d");
            char c = 3;
            List chunked = CollectionsKt.chunked(InvasionStyle.getEntries(), 3);
            composer2.startReplaceGroup(94444497);
            ComposerKt.sourceInformation(composer2, "*712@34074L1337");
            int i3 = 0;
            for (Object obj2 : chunked) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List<InvasionStyle> list = (List) obj2;
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj);
                Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(7.0f));
                String str3 = str;
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str3);
                MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, i2, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default2);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                char c2 = c;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor6);
                } else {
                    composer2.useNode();
                }
                Composer m4009constructorimpl6 = Updater.m4009constructorimpl(composer2);
                Updater.m4017setimpl(m4009constructorimpl6, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                String str4 = str2;
                char c3 = 55029;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str4);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1199162948, "C:PersonalizationScreen.kt#5tn54d");
                composer2.startReplaceGroup(-654053876);
                ComposerKt.sourceInformation(composer2, "*723@34776L351,717@34374L795");
                for (final InvasionStyle invasionStyle : list) {
                    Modifier weight$default2 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
                    boolean areEqual = Intrinsics.areEqual(invasionStyle.getId(), PersonalizationScreen$lambda$37(mutableState));
                    int i5 = i3;
                    float PersonalizationScreen$lambda$31 = PersonalizationScreen$lambda$31(mutableFloatState);
                    ComposerKt.sourceInformationMarkerStart(composer2, 557759486, "CC(remember):PersonalizationScreen.kt#9igjgp");
                    boolean changed = composer2.changed(invasionStyle.ordinal()) | composer2.changedInstance(sharedPreferences) | composer2.changedInstance(sharedPreferences2) | composer2.changedInstance(context);
                    Object rememberedValue = composer2.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda35
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$111$lambda$110$lambda$109$lambda$108$lambda$107$lambda$106$lambda$104$lambda$103$lambda$102(InvasionStyle.this, context, mutableState, sharedPreferences, sharedPreferences2);
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    String str5 = str3;
                    Composer composer3 = composer2;
                    SettingsScreenKt.InvasionStyleTile(weight$default2, invasionStyle, areEqual, PersonalizationScreen$lambda$31, sp2, (Function0) rememberedValue, composer3, 0, 0);
                    sp2 = sp;
                    i3 = i5;
                    str4 = str4;
                    c3 = 55029;
                    composer2 = composer3;
                    str3 = str5;
                }
                int i6 = i3;
                String str6 = str3;
                Composer composer4 = composer2;
                String str7 = str4;
                composer4.endReplaceGroup();
                composer4.startReplaceGroup(-654025031);
                ComposerKt.sourceInformation(composer4, "*732@35312L27");
                int size = 3 - list.size();
                for (int i7 = 0; i7 < size; i7++) {
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), composer4, 0);
                }
                composer4.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                if (i6 != CollectionsKt.getLastIndex(chunked)) {
                    composer4.startReplaceGroup(1196976501);
                    ComposerKt.sourceInformation(composer4, "735@35482L29");
                    SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer4, 6);
                } else {
                    composer4.startReplaceGroup(-1583634166);
                }
                composer4.endReplaceGroup();
                sp2 = sp;
                str2 = str7;
                str = str6;
                c = c2;
                i3 = i4;
                obj = null;
                i2 = -1159599143;
                composer2 = composer4;
            }
            Composer composer5 = composer2;
            composer5.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$111$lambda$110$lambda$109$lambda$108$lambda$107$lambda$106$lambda$104$lambda$103$lambda$102(InvasionStyle invasionStyle, Context context, MutableState mutableState, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        AppSfx.INSTANCE.playKey();
        mutableState.setValue(invasionStyle.getId());
        PersonalizationScreen$persistInvasionStyle(sharedPreferences, sharedPreferences2, invasionStyle.getId());
        CustomToast.INSTANCE.show(context, "入侵动画：" + invasionStyle.getLabel());
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$123(final SP sp, Backdrop backdrop, final Context context, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C753@36050L17,758@36265L3376,750@35932L3709:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-235841750, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:750)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 989349307, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda38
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(1527057148, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$123$lambda$122(SP.this, context, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$123$lambda$122(SP sp, final Context context, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C759@36287L3336:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1527057148, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:759)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1474771333, "C760@36345L2050,798@38420L12,799@38457L1144:PersonalizationScreen.kt#5tn54d");
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 984106353, "C766@36657L494,777@37236L1133:PersonalizationScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(composer, 66310085, "C767@36719L193,771@36945L176:PersonalizationScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("界面字体", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            Composer composer2 = composer;
            AppTextKt.m8326BasicTextRWo7tUw("全界面文本立即换肤 · 缺字自动回退系统字体", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), Dp.m7522constructorimpl(9.0f), Dp.m7522constructorimpl(4.0f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN42);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor4);
            } else {
                composer2.useNode();
            }
            Composer m4009constructorimpl4 = Updater.m4009constructorimpl(composer2);
            Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1464322697, "C785@37749L270,791@38052L28,792@38113L226:PersonalizationScreen.kt#5tn54d");
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), sp.getAccent(), null, 2, null), composer2, 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer2, 6);
            AppTextKt.m8326BasicTextRWo7tUw(AppFontStyle.INSTANCE.fromId(AppFont.INSTANCE.getStyleId()).getLabel(), null, new TextStyle(sp.getAccent(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 0, 1018);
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
            SP sp2 = sp;
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp2, 0.0f, composer2, 0, 2);
            Modifier m819paddingVpY3zN43 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(7.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN43);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m4017setimpl(m4009constructorimpl5, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -2124996810, "C:PersonalizationScreen.kt#5tn54d");
            composer2.startReplaceGroup(1316925688);
            ComposerKt.sourceInformation(composer2, "*811@39134L377,806@38841L704");
            for (final AppFontStyle appFontStyle : AppFontStyle.getEntries()) {
                Modifier weight$default2 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
                RowScopeInstance rowScopeInstance4 = rowScopeInstance3;
                boolean areEqual = Intrinsics.areEqual(appFontStyle.getId(), AppFont.INSTANCE.getStyleId());
                ComposerKt.sourceInformationMarkerStart(composer2, 381493508, "CC(remember):PersonalizationScreen.kt#9igjgp");
                boolean changed = composer2.changed(appFontStyle.ordinal()) | composer2.changedInstance(context);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119$lambda$118$lambda$117(AppFontStyle.this, context);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FontStyleTile(weight$default2, appFontStyle, areEqual, sp2, (Function0) rememberedValue, composer2, 0, 0);
                sp2 = sp;
                composer2 = composer;
                rowScopeInstance3 = rowScopeInstance4;
            }
            composer.endReplaceGroup();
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

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119$lambda$118$lambda$117(AppFontStyle appFontStyle, Context context) {
        if (!Intrinsics.areEqual(AppFont.INSTANCE.getStyleId(), appFontStyle.getId())) {
            AppSfx.INSTANCE.playKey();
            AppFont.INSTANCE.persist(context, appFontStyle.getId());
            CustomToast.INSTANCE.show(context, "界面字体：" + appFontStyle.getLabel());
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$152(final SP sp, final Backdrop backdrop, final Context context, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C836@40107L17,841@40322L8614,833@39989L8947:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2018450441, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:833)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1594339622, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda40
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(-513617957, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$152$lambda$151(SP.this, backdrop, context, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$152$lambda$151(SP sp, Backdrop backdrop, final Context context, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C842@40344L8574:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-513617957, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:842)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1309972359, "C844@40443L2019,882@42487L12,892@42967L39,894@43096L165,888@42766L1801,922@44592L12,930@44944L39,932@45073L159,926@44743L1805,960@46573L12,963@46705L2191:PersonalizationScreen.kt#5tn54d");
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -1800840079, "C850@40755L503,861@41328L1108:PersonalizationScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1576332189, "C851@40817L198,855@41048L180:PersonalizationScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("按键音 · 成功音", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("点按按钮即试听 · 成功音在激活 / 注入成功时播放", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), Dp.m7522constructorimpl(9.0f), Dp.m7522constructorimpl(4.0f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN42);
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
            ComposerKt.sourceInformationMarkerStart(composer, 45698353, "C869@41841L270,875@42144L28,876@42205L201:PersonalizationScreen.kt#5tn54d");
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), sp.getAccent(), null, 2, null), composer, 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer, 6);
            AppTextKt.m8326BasicTextRWo7tUw(AppSfx.INSTANCE.getPack().getLabel(), null, new TextStyle(sp.getAccent(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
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
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            final boolean keyOn = AppSfx.INSTANCE.getKeyOn();
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1150563476, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(rememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1150559222, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean changed = composer.changed(keyOn);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$152$lambda$151$lambda$150$lambda$131$lambda$130(keyOn);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN43 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(fillMaxWidth$default2, mutableInteractionSource, null, false, null, null, (Function0) rememberedValue2, 28, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN43);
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
            Updater.m4017setimpl(m4009constructorimpl5, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -614966739, "C901@43473L54,902@43556L29,903@43614L490,913@44133L29,916@44311L23,914@44191L350:PersonalizationScreen.kt#5tn54d");
            SettingsScreenKt.m8397IconBadge7njIho0(TouchAppKt.getTouchApp(Icons.Filled.INSTANCE), sp.getAccent(), Dp.m7522constructorimpl(34.0f), sp, 0.0f, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 16);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f)), composer, 6);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer, weight$default2);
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
            Updater.m4017setimpl(m4009constructorimpl6, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2113688447, "C904@43676L192,908@43901L173:PersonalizationScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("按键音", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("点按按钮 / 开关 / 样式瓷砖时播放", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f)), composer, 6);
            boolean keyOn2 = AppSfx.INSTANCE.getKeyOn();
            ComposerKt.sourceInformationMarkerStart(composer, -1266737855, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$152$lambda$151$lambda$150$lambda$135$lambda$134$lambda$133(((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LiquidSwitchKt.m8340LiquidSwitchwBJOh4Y(keyOn2, (Function1) rememberedValue3, backdrop, null, sp.getAccent(), Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), composer, 196656, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            final boolean successOn = AppSfx.INSTANCE.getSuccessOn();
            Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1150500212, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(rememberedValue4);
            }
            MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1150495964, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean changed2 = composer.changed(successOn);
            Object rememberedValue5 = composer.rememberedValue();
            if (changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$152$lambda$151$lambda$150$lambda$138$lambda$137(successOn);
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN44 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(fillMaxWidth$default3, mutableInteractionSource2, null, false, null, null, (Function0) rememberedValue5, 28, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier7 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN44);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor7);
            } else {
                composer.useNode();
            }
            Composer m4009constructorimpl7 = Updater.m4009constructorimpl(composer);
            Updater.m4017setimpl(m4009constructorimpl7, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl7, Integer.valueOf(hashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl7, materializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -393054748, "C939@45444L57,940@45530L29,941@45588L489,951@46106L29,954@46288L27,952@46164L358:PersonalizationScreen.kt#5tn54d");
            SettingsScreenKt.m8397IconBadge7njIho0(EmojiEventsKt.getEmojiEvents(Icons.Filled.INSTANCE), sp.getAccent(), Dp.m7522constructorimpl(34.0f), sp, 0.0f, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 16);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f)), composer, 6);
            Modifier weight$default3 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier8 = ComposedModifierKt.materializeModifier(composer, weight$default3);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor8);
            } else {
                composer.useNode();
            }
            Composer m4009constructorimpl8 = Updater.m4009constructorimpl(composer);
            Updater.m4017setimpl(m4009constructorimpl8, columnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl8, Integer.valueOf(hashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl8, materializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1891776797, "C942@45650L192,946@45875L172:PersonalizationScreen.kt#5tn54d");
            String str = "CC(remember):PersonalizationScreen.kt#9igjgp";
            String str2 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            String str3 = "C101@5233L9:Row.kt#2w3rfo";
            AppTextKt.m8326BasicTextRWo7tUw("成功音", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("卡密激活成功 / 方案注入成功时播放", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f)), composer, 6);
            boolean successOn2 = AppSfx.INSTANCE.getSuccessOn();
            ComposerKt.sourceInformationMarkerStart(composer, 541536100, str);
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$152$lambda$151$lambda$150$lambda$142$lambda$141$lambda$140(((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LiquidSwitchKt.m8340LiquidSwitchwBJOh4Y(successOn2, (Function1) rememberedValue6, backdrop, null, sp.getAccent(), Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), composer, 196656, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            Modifier m819paddingVpY3zN45 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap9 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier9 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN45);
            Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
            String str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, str4);
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor9);
            } else {
                composer.useNode();
            }
            Composer m4009constructorimpl9 = Updater.m4009constructorimpl(composer);
            Updater.m4017setimpl(m4009constructorimpl9, columnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl9, Integer.valueOf(hashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl9, materializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1652775939, "C968@46933L180,972@47142L183,976@47354L30:PersonalizationScreen.kt#5tn54d");
            String str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            int i2 = 1;
            AppTextKt.m8326BasicTextRWo7tUw("音效包", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("共 " + SfxPack.getEntries().size() + " 款可选 · 点击立即应用并试听", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
            Composer composer2 = composer;
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f)), composer2, 6);
            List chunked = CollectionsKt.chunked(SfxPack.getEntries(), 4);
            composer2.startReplaceGroup(-777951373);
            ComposerKt.sourceInformation(composer2, "*979@47559L1186");
            int i3 = 0;
            for (Object obj : chunked) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List<SfxPack> list = (List) obj;
                Modifier fillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i2, null);
                Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(7.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str2);
                MeasurePolicy rowMeasurePolicy5 = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str5);
                int hashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap10 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier10 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default4);
                Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                String str6 = str5;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str4);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor10);
                } else {
                    composer2.useNode();
                }
                Composer m4009constructorimpl10 = Updater.m4009constructorimpl(composer2);
                Updater.m4017setimpl(m4009constructorimpl10, rowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl10, Integer.valueOf(hashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl10, materializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                char c = 55029;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str3);
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -75765379, "C:PersonalizationScreen.kt#5tn54d");
                composer2.startReplaceGroup(-1526464589);
                ComposerKt.sourceInformation(composer2, "*989@48187L274,984@47859L644");
                for (final SfxPack sfxPack : list) {
                    Modifier weight$default4 = RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null);
                    boolean areEqual = Intrinsics.areEqual(sfxPack.getId(), AppSfx.INSTANCE.getPackId());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1040355677, str);
                    boolean changed3 = composer2.changed(sfxPack.ordinal()) | composer2.changedInstance(context);
                    Object rememberedValue7 = composer2.rememberedValue();
                    if (changed3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue7 = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$152$lambda$151$lambda$150$lambda$149$lambda$148$lambda$147$lambda$145$lambda$144$lambda$143(SfxPack.this, context);
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Composer composer3 = composer2;
                    SfxPackTile(weight$default4, sfxPack, areEqual, sp, (Function0) rememberedValue7, composer3, 0, 0);
                    str2 = str2;
                    str = str;
                    str3 = str3;
                    c = 55029;
                    str4 = str4;
                    composer2 = composer3;
                }
                String str7 = str;
                String str8 = str4;
                String str9 = str3;
                Composer composer4 = composer2;
                String str10 = str2;
                composer4.endReplaceGroup();
                composer4.startReplaceGroup(-1526440425);
                ComposerKt.sourceInformation(composer4, "*997@48646L27");
                int size = 4 - list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), composer4, 0);
                }
                composer4.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                if (i3 != CollectionsKt.getLastIndex(chunked)) {
                    composer4.startReplaceGroup(324560947);
                    ComposerKt.sourceInformation(composer4, "1000@48811L29");
                    SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer4, 6);
                } else {
                    composer4.startReplaceGroup(1423032364);
                }
                composer4.endReplaceGroup();
                str2 = str10;
                i3 = i4;
                str = str7;
                str3 = str9;
                i2 = 1;
                str5 = str6;
                composer2 = composer4;
                str4 = str8;
            }
            Composer composer5 = composer2;
            composer5.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$152$lambda$151$lambda$150$lambda$131$lambda$130(boolean z) {
        if (z) {
            AppSfx.INSTANCE.playKey();
        }
        AppSfx.INSTANCE.setKeyOn(!z);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$152$lambda$151$lambda$150$lambda$135$lambda$134$lambda$133(boolean z) {
        AppSfx.INSTANCE.setKeyOn(z);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$152$lambda$151$lambda$150$lambda$138$lambda$137(boolean z) {
        AppSfx.INSTANCE.playKey();
        AppSfx.INSTANCE.setSuccessOn(!z);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$152$lambda$151$lambda$150$lambda$142$lambda$141$lambda$140(boolean z) {
        AppSfx.INSTANCE.setSuccessOn(z);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$152$lambda$151$lambda$150$lambda$149$lambda$148$lambda$147$lambda$145$lambda$144$lambda$143(SfxPack sfxPack, Context context) {
        AppSfx.INSTANCE.setPack(sfxPack.getId());
        AppSfx.INSTANCE.preview(sfxPack);
        CustomToast.INSTANCE.show(context, "音效包：" + sfxPack.getLabel());
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$171(final SP sp, Backdrop backdrop, final AvatarFrameStyle avatarFrameStyle, final boolean z, final int i, final AvatarFrameStyle avatarFrameStyle2, final Context context, ColumnScope PrefGroup, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C1018@49401L17,1023@49616L10602,1015@49283L10935:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-22224664, i2, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:1015)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 116938745, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda36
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(1740674234, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$171$lambda$170(SP.this, avatarFrameStyle, z, i, avatarFrameStyle2, context, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$171$lambda$170(SP sp, AvatarFrameStyle avatarFrameStyle, boolean z, int i, AvatarFrameStyle avatarFrameStyle2, final Context context, BoxScope GlassPanel, Composer composer, int i2) {
        String str;
        long accent;
        String str2;
        String str3;
        final SP sp2 = sp;
        final int i3 = i;
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1024@49638L10562:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1740674234, i2, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:1024)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            ComposerKt.sourceInformationMarkerStart(composer, 200110133, "C1026@49736L2094,1064@51855L12,1067@51953L3825,1133@55803L12,1136@55897L4281:PersonalizationScreen.kt#5tn54d");
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            String str5 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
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
            ComposerKt.sourceInformationMarkerStart(composer, -290815929, "C1032@50048L619,1043@50696L1108:PersonalizationScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1208609686, "C1033@50110L197,1037@50340L297:PersonalizationScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("头像框 · 铭牌", null, new TextStyle(sp2.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw(avatarFrameStyle == AvatarFrameStyle.NONE ? "默认无框 · 点击下方款式切换" : avatarFrameStyle.getLabel() + " · " + avatarFrameStyle.getDesc(), null, new TextStyle(sp2.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), Color.m4738copywmQWz5c$default(sp2.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(sp2.getAccent(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), Dp.m7522constructorimpl(9.0f), Dp.m7522constructorimpl(4.0f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN42);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1555720178, "C1051@51209L270,1057@51512L28,1058@51573L201:PersonalizationScreen.kt#5tn54d");
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), sp2.getAccent(), null, 2, null), composer, 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer, 6);
            AppTextKt.m8326BasicTextRWo7tUw(avatarFrameStyle.getLabel(), null, new TextStyle(sp2.getAccent(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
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
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp2, 0.0f, composer, 0, 2);
            Modifier m819paddingVpY3zN43 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN43);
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
            Updater.m4017setimpl(m4009constructorimpl5, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 895130075, "C1073@52265L1059,1093@53353L29,1094@53411L2341:PersonalizationScreen.kt#5tn54d");
            Modifier m864size3ABfNKs = SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(76.0f));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer, m864size3ABfNKs);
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
            Updater.m4017setimpl(m4009constructorimpl6, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -5190971, "C1081@52682L612,1077@52467L827:PersonalizationScreen.kt#5tn54d");
            String str6 = "C101@5233L9:Row.kt#2w3rfo";
            int i4 = 6;
            AvatarFrameKt.m8328AvatarFrameBoxAON4F6Q(avatarFrameStyle, Dp.m7522constructorimpl(56.0f), null, Dp.m7522constructorimpl(10.0f), false, ComposableLambdaKt.rememberComposableLambda(917103299, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$171$lambda$170$lambda$169$lambda$161$lambda$159$lambda$158(SP.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 199728, 20);
            Composer composer2 = composer;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(14.0f)), composer2, 6);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier7 = ComposedModifierKt.materializeModifier(composer2, weight$default2);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -603609241, "C1095@53473L190,1099@53696L29,1109@54263L29,1110@54325L1397:PersonalizationScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("铭牌预览", null, new TextStyle(sp2.getDim(), TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 6, 1018);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(5.0f)), composer2, 6);
            if (avatarFrameStyle == AvatarFrameStyle.NONE) {
                composer2.startReplaceGroup(-603344533);
                ComposerKt.sourceInformation(composer2, "1102@53897L193");
                AppTextKt.m8326BasicTextRWo7tUw("选择下方任意款式 · 解锁后头像框与铭牌同时生效", null, new TextStyle(sp2.getContent(), TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 6, 1018);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-603024117);
                ComposerKt.sourceInformation(composer2, "1107@54168L28");
                AvatarFrameKt.AvatarNameplate(avatarFrameStyle, null, false, composer, 0, 6);
                composer2 = composer;
                composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(5.0f)), composer2, 6);
            int i5 = WhenMappings.$EnumSwitchMapping$0[avatarFrameStyle.ordinal()];
            if (i5 != 1) {
                if (i5 != 2) {
                    str = "主页顶栏 / 悬浮面板 / 卡密弹窗同步生效";
                } else if (i3 >= 30) {
                    str = "✓ 已累计签到 " + i3 + " 天 · 已解锁";
                } else {
                    str = "累计签到 30 天解锁 · 当前 " + i3 + " 天";
                }
            } else if (z) {
                str = "✓ 授权有效 · VIP 金框已解锁";
            } else {
                str = "需有效授权解锁";
            }
            String str7 = str;
            if (avatarFrameStyle == AvatarFrameStyle.VIP && !z) {
                accent = sp2.getDim();
            } else if (avatarFrameStyle != AvatarFrameStyle.CHECKIN30 || i3 >= 30) {
                accent = avatarFrameStyle != AvatarFrameStyle.NONE ? sp2.getAccent() : sp2.getDim();
            } else {
                accent = sp2.getDim();
            }
            AppTextKt.m8326BasicTextRWo7tUw(str7, null, new TextStyle(accent, TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 0, 1018);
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
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp2, 0.0f, composer2, 0, 2);
            Modifier m819paddingVpY3zN44 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier8 = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN44);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m4017setimpl(m4009constructorimpl8, columnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl8, Integer.valueOf(hashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl8, materializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1132104742, "C1141@56125L182,1145@56336L168,1149@56533L30:PersonalizationScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("选择头像框", null, new TextStyle(sp2.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("VIP 金框随授权生效 · 签到30天框累计签到解锁", null, new TextStyle(sp2.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f)), composer, 6);
            List chunked = CollectionsKt.chunked(AvatarFrameStyle.getEntries(), 3);
            composer.startReplaceGroup(933329084);
            ComposerKt.sourceInformation(composer, "*1152@56751L3274");
            int i6 = 0;
            for (Object obj : chunked) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List<AvatarFrameStyle> list = (List) obj;
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(7.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, str5);
                MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, i4);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap9 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier9 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default2);
                Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str4);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor9);
                } else {
                    composer.useNode();
                }
                Composer m4009constructorimpl9 = Updater.m4009constructorimpl(composer);
                Updater.m4017setimpl(m4009constructorimpl9, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl9, Integer.valueOf(hashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl9, materializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                String str8 = str6;
                char c = 55029;
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, str8);
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1434321174, "C:PersonalizationScreen.kt#5tn54d");
                composer.startReplaceGroup(184815866);
                ComposerKt.sourceInformation(composer, "*1175@58284L1457,1162@57379L2404");
                for (final AvatarFrameStyle avatarFrameStyle3 : list) {
                    String str9 = str4;
                    final boolean isAvatarFrameUnlocked = AvatarFrameKt.isAvatarFrameUnlocked(avatarFrameStyle3, z, i3);
                    Modifier weight$default3 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
                    char c2 = c;
                    boolean z2 = avatarFrameStyle3 == avatarFrameStyle2;
                    String str10 = str8;
                    int i8 = WhenMappings.$EnumSwitchMapping$0[avatarFrameStyle3.ordinal()];
                    boolean z3 = z2;
                    if (i8 == 1) {
                        str2 = isAvatarFrameUnlocked ? "已解锁" : "需有效授权";
                    } else if (i8 == 3) {
                        str2 = "默认";
                    } else {
                        str2 = isAvatarFrameUnlocked ? "已解锁" : i3 + "/30 天";
                    }
                    String str11 = str2;
                    ComposerKt.sourceInformationMarkerStart(composer, 615775814, "CC(remember):PersonalizationScreen.kt#9igjgp");
                    boolean changed = composer.changed(isAvatarFrameUnlocked) | composer.changedInstance(context) | composer.changed(avatarFrameStyle3.ordinal()) | composer.changed(i3);
                    Object rememberedValue = composer.rememberedValue();
                    if (changed) {
                        str3 = str5;
                    } else {
                        str3 = str5;
                        if (rememberedValue != Composer.INSTANCE.getEmpty()) {
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            FrameTile(weight$default3, avatarFrameStyle3, z3, isAvatarFrameUnlocked, str11, sp2, (Function0) rememberedValue, composer, 0, 0);
                            sp2 = sp;
                            chunked = chunked;
                            i3 = i;
                            str5 = str3;
                            str4 = str9;
                            c = c2;
                            str8 = str10;
                        }
                    }
                    rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$171$lambda$170$lambda$169$lambda$168$lambda$167$lambda$166$lambda$164$lambda$163$lambda$162(isAvatarFrameUnlocked, context, avatarFrameStyle3, i3);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    FrameTile(weight$default3, avatarFrameStyle3, z3, isAvatarFrameUnlocked, str11, sp2, (Function0) rememberedValue, composer, 0, 0);
                    sp2 = sp;
                    chunked = chunked;
                    i3 = i;
                    str5 = str3;
                    str4 = str9;
                    c = c2;
                    str8 = str10;
                }
                str6 = str8;
                String str12 = str4;
                String str13 = str5;
                List list2 = chunked;
                composer.endReplaceGroup();
                composer.startReplaceGroup(184904758);
                ComposerKt.sourceInformation(composer, "*1200@59926L27");
                int size = 3 - list.size();
                for (int i9 = 0; i9 < size; i9++) {
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (i6 != CollectionsKt.getLastIndex(list2)) {
                    composer.startReplaceGroup(2035906194);
                    ComposerKt.sourceInformation(composer, "1203@60093L29");
                    i4 = 6;
                    SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer, 6);
                } else {
                    i4 = 6;
                    composer.startReplaceGroup(-1371031571);
                }
                composer.endReplaceGroup();
                sp2 = sp;
                chunked = list2;
                i3 = i;
                i6 = i7;
                str5 = str13;
                str4 = str12;
            }
            composer.endReplaceGroup();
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

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$171$lambda$170$lambda$169$lambda$161$lambda$159$lambda$158(SP sp, BoxScope AvatarFrameBox, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AvatarFrameBox, "$this$AvatarFrameBox");
        ComposerKt.sourceInformation(composer, "C1083@52777L39,1082@52720L540:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(917103299, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:1082)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ball_avatar, composer, 0), (String) null, BorderKt.m275borderxT4_qwU(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(56.0f)), RoundedCornerShapeKt.getCircleShape()), Dp.m7522constructorimpl(1.0f), sp.getHairline(), RoundedCornerShapeKt.getCircleShape()), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composer, Painter.$stable | 24624, 104);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$171$lambda$170$lambda$169$lambda$168$lambda$167$lambda$166$lambda$164$lambda$163$lambda$162(boolean z, Context context, AvatarFrameStyle avatarFrameStyle, int i) {
        String str;
        String str2;
        if (z) {
            AppSfx.INSTANCE.playKey();
            AvatarFrameStore.INSTANCE.set(context, avatarFrameStyle);
            CustomToast customToast = CustomToast.INSTANCE;
            if (avatarFrameStyle == AvatarFrameStyle.NONE) {
                str2 = "已关闭头像框";
            } else {
                str2 = "头像框：" + avatarFrameStyle.getLabel();
            }
            customToast.show(context, str2);
        } else {
            AppSfx.INSTANCE.playKey();
            CustomToast customToast2 = CustomToast.INSTANCE;
            if (WhenMappings.$EnumSwitchMapping$0[avatarFrameStyle.ordinal()] == 1) {
                str = "VIP 金框需有效授权解锁";
            } else {
                str = "签到30天框需累计签到30天 · 当前 " + i + " 天";
            }
            customToast2.show(context, str);
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$189(final SP sp, Backdrop backdrop, final MutableState mutableState, final MutableState mutableState2, final ManagedActivityResultLauncher managedActivityResultLauncher, final ManagedActivityResultLauncher managedActivityResultLauncher2, final Context context, ColumnScope PrefGroup, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(PrefGroup, "$this$PrefGroup");
        ComposerKt.sourceInformation(composer, "C1225@60789L17,1230@61004L6579,1222@60671L6912:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2062899769, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:1222)");
            }
            long panel = sp.getPanel();
            long shadow = sp.getShadow();
            Modifier m820paddingVpY3zN4$default = PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1828217112, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda5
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
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, m820paddingVpY3zN4$default, panel, (Function0) rememberedValue, shadow, null, ComposableLambdaKt.rememberComposableLambda(-300000871, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$189$lambda$188(SP.this, mutableState, mutableState2, managedActivityResultLauncher, managedActivityResultLauncher2, context, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1575984, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$189$lambda$188(SP sp, MutableState mutableState, MutableState mutableState2, final ManagedActivityResultLauncher managedActivityResultLauncher, final ManagedActivityResultLauncher managedActivityResultLauncher2, final Context context, BoxScope GlassPanel, Composer composer, int i) {
        String str;
        Composer composer2;
        String str2;
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1231@61026L6539:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-300000871, i, -1, "com.icq.wd.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:1231)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1710007245, "C1233@61124L2178,1274@63327L12,1277@63399L2319,1320@65743L12,1323@65815L1728:PersonalizationScreen.kt#5tn54d");
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 1219208500, "C1239@61436L496,1249@61961L1315:PersonalizationScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(composer, 301408326, "C1240@61498L193,1244@61724L178:PersonalizationScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("软件背景", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            AppTextKt.m8326BasicTextRWo7tUw("图片 / 视频都能当背景 · 选完立即全界面生效", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(sp.getAccent(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), Dp.m7522constructorimpl(9.0f), Dp.m7522constructorimpl(4.0f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN42);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1229218876, "C1257@62474L270,1263@62777L28,1264@62838L408:PersonalizationScreen.kt#5tn54d");
            BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), sp.getAccent(), null, 2, null), composer, 0);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(6.0f)), composer, 6);
            String PersonalizationScreen$lambda$3 = PersonalizationScreen$lambda$3(mutableState);
            if (Intrinsics.areEqual(PersonalizationScreen$lambda$3, "image")) {
                str = "图片背景";
            } else {
                str = Intrinsics.areEqual(PersonalizationScreen$lambda$3, MimeTypes.BASE_TYPE_VIDEO) ? "视频背景" : "默认背景";
            }
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(sp.getAccent(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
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
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            Modifier m819paddingVpY3zN43 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN43);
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
            Updater.m4017setimpl(m4009constructorimpl5, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1889862082, "C1283@63711L1081,1303@64821L29,1304@64879L813:PersonalizationScreen.kt#5tn54d");
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m866sizeVpY3zN4(Modifier.INSTANCE, Dp.m7522constructorimpl(120.0f), Dp.m7522constructorimpl(68.0f)), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f))), sp.getInset(), null, 2, null), Dp.m7522constructorimpl(1.0f), sp.getHairline(), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f)));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer, m275borderxT4_qwU);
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
            Updater.m4017setimpl(m4009constructorimpl6, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1504823631, "C:PersonalizationScreen.kt#5tn54d");
            Bitmap PersonalizationScreen$lambda$6 = PersonalizationScreen$lambda$6(mutableState2);
            if (PersonalizationScreen$lambda$6 != null) {
                composer.startReplaceGroup(1504884080);
                ComposerKt.sourceInformation(composer, "1293@64273L328");
                ImageKt.m321Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(PersonalizationScreen$lambda$6), null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composer, 25008, 232);
                composer.endReplaceGroup();
                composer2 = composer;
            } else {
                composer.startReplaceGroup(1505278183);
                ComposerKt.sourceInformation(composer, "1300@64679L49");
                AppTextKt.m8326BasicTextRWo7tUw("预览", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
                composer2 = composer;
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m869width3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(14.0f)), composer2, 6);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier7 = ComposedModifierKt.materializeModifier(composer2, weight$default2);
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
            ComposerKt.sourceInformationMarkerStart(composer2, 906365216, "C1305@64941L430,1313@65404L29,1314@65466L196:PersonalizationScreen.kt#5tn54d");
            String PersonalizationScreen$lambda$32 = PersonalizationScreen$lambda$3(mutableState);
            if (Intrinsics.areEqual(PersonalizationScreen$lambda$32, "image")) {
                str2 = "自定义图片背景";
            } else {
                str2 = Intrinsics.areEqual(PersonalizationScreen$lambda$32, MimeTypes.BASE_TYPE_VIDEO) ? "自定义视频背景 · 循环播放" : "默认壁纸（内置图片）";
            }
            Composer composer3 = composer2;
            AppTextKt.m8326BasicTextRWo7tUw(str2, null, new TextStyle(sp.getContent(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer3, 0, 1018);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(4.0f)), composer3, 6);
            AppTextKt.m8326BasicTextRWo7tUw("支持 jpg/png/webp 图片与 mp4 等视频（≤400MB）；更换后重启也保持", null, new TextStyle(sp.getDim(), TextUnitKt.getSp(9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 6, 1018);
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
            SettingsScreenKt.m8396HairLinerAjV9yQ(sp, 0.0f, composer, 0, 2);
            Modifier m819paddingVpY3zN44 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(7.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier8 = ComposedModifierKt.materializeModifier(composer, m819paddingVpY3zN44);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor8);
            } else {
                composer.useNode();
            }
            Composer m4009constructorimpl8 = Updater.m4009constructorimpl(composer);
            Updater.m4017setimpl(m4009constructorimpl8, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl8, Integer.valueOf(hashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl8, materializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1667968846, "C1334@66388L142,1329@66131L399,1343@66819L142,1338@66559L402,1353@67312L205,1347@66990L527:PersonalizationScreen.kt#5tn54d");
            Modifier weight$default3 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
            ImageVector image = androidx.compose.material.icons.filled.ImageKt.getImage(Icons.Filled.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composer, -330893131, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$189$lambda$188$lambda$187$lambda$186$lambda$181$lambda$180(ManagedActivityResultLauncher.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BgActionButton(weight$default3, image, "选择图片", false, sp, (Function0) rememberedValue, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 8);
            Modifier weight$default4 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
            ImageVector videocam = VideocamKt.getVideocam(Icons.Filled.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composer, -330879339, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(managedActivityResultLauncher2);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$189$lambda$188$lambda$187$lambda$186$lambda$183$lambda$182(ManagedActivityResultLauncher.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BgActionButton(weight$default4, videocam, "选择视频", false, sp, (Function0) rememberedValue2, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 8);
            Modifier weight$default5 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
            ImageVector restore = RestoreKt.getRestore(Icons.Filled.INSTANCE);
            boolean z = PersonalizationScreen$lambda$3(mutableState).length() > 0;
            ComposerKt.sourceInformationMarkerStart(composer, -330863500, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(context);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalizationScreenKt.PersonalizationScreen$lambda$191$lambda$190$lambda$189$lambda$188$lambda$187$lambda$186$lambda$185$lambda$184(context);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BgActionButton(weight$default5, restore, "恢复默认", z, sp, (Function0) rememberedValue3, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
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

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$189$lambda$188$lambda$187$lambda$186$lambda$181$lambda$180(ManagedActivityResultLauncher managedActivityResultLauncher) {
        AppSfx.INSTANCE.playKey();
        managedActivityResultLauncher.launch(vj.e);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$189$lambda$188$lambda$187$lambda$186$lambda$183$lambda$182(ManagedActivityResultLauncher managedActivityResultLauncher) {
        AppSfx.INSTANCE.playKey();
        managedActivityResultLauncher.launch(vj.g);
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$189$lambda$188$lambda$187$lambda$186$lambda$185$lambda$184(Context context) {
        AppSfx.INSTANCE.playKey();
        CustomBg.INSTANCE.clear(context);
        CustomToast.INSTANCE.show(context, "已恢复默认背景");
        return Unit.INSTANCE;
    }

    private static final void PzHeader(final Backdrop backdrop, final SP sp, final String str, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(860916716);
        ComposerKt.sourceInformation(startRestartGroup, "C(PzHeader)N(backdrop,sp,chipText)1382@68058L1418:PersonalizationScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(backdrop) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(sp) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changed(str) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(860916716, i2, -1, "com.icq.wd.ui.screens.PzHeader (PersonalizationScreen.kt:1381)");
            }
            Modifier m822paddingqDBjuR0$default = PaddingKt.m822paddingqDBjuR0$default(WindowInsetsPadding_androidKt.statusBarsPadding(ZIndexModifierKt.zIndex(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 10.0f)), Dp.m7522constructorimpl(20.0f), Dp.m7522constructorimpl(8.0f), Dp.m7522constructorimpl(16.0f), 0.0f, 8, null);
            Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, centerVertically, startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m822paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1564547495, "C1391@68370L572,1410@69045L13,1412@69106L364,1407@68951L519:PersonalizationScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 362553909, "C1392@68412L311,1401@68736L29,1402@68778L154:PersonalizationScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw("STYLE · PERSONALIZATION", null, new TextStyle(Color.m4738copywmQWz5c$default(sp.getAccent(), 0.78f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(8.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(1.7d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, 6, 1018);
            SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(1.0f)), startRestartGroup, 6);
            AppTextKt.m8326BasicTextRWo7tUw("个性化", null, new TextStyle(sp.getContent(), TextUnitKt.getSp(21), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(0.5d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, startRestartGroup, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i3 = i2;
            long panel = sp.getPanel();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2027720195, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalizationScreenKt.PzHeader$lambda$198$lambda$195$lambda$194();
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            GlassDeckKt.m8334GlassPanelFAJjwEA(backdrop, null, panel, (Function0) rememberedValue, sp.getShadow(), null, ComposableLambdaKt.rememberComposableLambda(-959258590, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalizationScreenKt.PzHeader$lambda$198$lambda$197(str, sp, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, (i3 & 14) | 1575936, 34);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalizationScreenKt.PzHeader$lambda$199(Backdrop.this, sp, str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Shape PzHeader$lambda$198$lambda$195$lambda$194() {
        return new Capsule(null, 1, null);
    }

    static final Unit PzHeader$lambda$198$lambda$197(String str, SP sp, BoxScope GlassPanel, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassPanel, "$this$GlassPanel");
        ComposerKt.sourceInformation(composer, "C1413@69120L340:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-959258590, i, -1, "com.icq.wd.ui.screens.PzHeader.<anonymous>.<anonymous> (PersonalizationScreen.kt:1413)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1192674613, "C1417@69302L144:PersonalizationScreen.kt#5tn54d");
            AppTextKt.m8326BasicTextRWo7tUw(str, null, new TextStyle(sp.getAccent(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 0, 1018);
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

    /* JADX WARN: Removed duplicated region for block: B:100:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void BgActionButton(androidx.compose.ui.Modifier r54, final androidx.compose.ui.graphics.vector.ImageVector r55, final java.lang.String r56, boolean r57, final com.icq.wd.ui.screens.SP r58, final kotlin.jvm.functions.Function0<kotlin.Unit> r59, androidx.compose.runtime.Composer r60, final int r61, final int r62) {
        /*
            Method dump skipped, instructions count: 805
            To view this dump add '--comments-level debug' option
        */
        
    }

    static final Unit BgActionButton$lambda$202$lambda$201(boolean z, Function0 function0) {
        if (z) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    private static final void FontStyleTile(Modifier modifier, final AppFontStyle appFontStyle, final boolean z, final SP sp, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        SP sp2;
        Composer composer2;
        final Modifier modifier3;
        float m7522constructorimpl;
        Composer startRestartGroup = composer.startRestartGroup(-380265464);
        ComposerKt.sourceInformation(startRestartGroup, "C(FontStyleTile)N(modifier,entry,selected,sp,onClick)1487@71399L39,1477@70992L1655:PersonalizationScreen.kt#5tn54d");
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
            i3 |= startRestartGroup.changed(appFontStyle.ordinal()) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            sp2 = sp;
            i3 |= startRestartGroup.changed(sp2) ? 2048 : 1024;
        } else {
            sp2 = sp;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-380265464, i3, -1, "com.icq.wd.ui.screens.FontStyleTile (PersonalizationScreen.kt:1476)");
            }
            Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(companion, SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f))), z ? Color.m4738copywmQWz5c$default(sp2.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null) : sp2.getInset(), null, 2, null);
            if (z) {
                m7522constructorimpl = Dp.m7522constructorimpl(1.5f);
            } else {
                m7522constructorimpl = Dp.m7522constructorimpl(1.0f);
            }
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(m264backgroundbw27NRU$default, m7522constructorimpl, z ? sp2.getAccent() : sp2.getHairline(), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f)));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -362872369, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(m275borderxT4_qwU, (MutableInteractionSource) rememberedValue, null, false, null, null, function0, 28, null), Dp.m7522constructorimpl(6.0f), Dp.m7522constructorimpl(8.0f));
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 4032444, "C1493@71596L503,1509@72108L345,1519@72462L179:PersonalizationScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -674601097, "C1499@71769L320:PersonalizationScreen.kt#5tn54d");
            composer2 = startRestartGroup;
            AppTextKt.m8326BasicTextRWo7tUw("永Aa88", null, new TextStyle(z ? sp2.getAccent() : sp2.getContent(), TextUnitKt.getSp(17), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, AppFont.INSTANCE.familyFor(appFontStyle.getId()), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777176, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 6, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            String label = appFontStyle.getLabel();
            long accent = z ? sp.getAccent() : sp.getContent();
            long sp3 = TextUnitKt.getSp(10.5d);
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            AppTextKt.m8326BasicTextRWo7tUw(label, null, new TextStyle(accent, sp3, z ? companion2.getBold() : companion2.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 1597440, 938);
            AppTextKt.m8326BasicTextRWo7tUw(appFontStyle.getDesc(), null, new TextStyle(sp.getDim(), TextUnitKt.getSp(8), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 1597440, 938);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = companion;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalizationScreenKt.FontStyleTile$lambda$208(Modifier.this, appFontStyle, z, sp, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ImageVector getIcon(SfxPack sfxPack) {
        switch (WhenMappings.$EnumSwitchMapping$1[sfxPack.ordinal()]) {
            case 1:
                return SportsEsportsKt.getSportsEsports(Icons.Filled.INSTANCE);
            case 2:
                return WaterDropKt.getWaterDrop(Icons.Filled.INSTANCE);
            case 3:
                return MinimizeKt.getMinimize(Icons.Filled.INSTANCE);
            case 4:
                return FavoriteKt.getFavorite(Icons.Filled.INSTANCE);
            case 5:
                return BoltKt.getBolt(Icons.Filled.INSTANCE);
            case 6:
                return BuildKt.getBuild(Icons.Filled.INSTANCE);
            case 7:
                return AdjustKt.getAdjust(Icons.Filled.INSTANCE);
            case 8:
                return EcoKt.getEco(Icons.Filled.INSTANCE);
            case 9:
                return LocalFloristKt.getLocalFlorist(Icons.Filled.INSTANCE);
            case 10:
                return AutoAwesomeKt.getAutoAwesome(Icons.Filled.INSTANCE);
            case 11:
                return MovieKt.getMovie(Icons.Filled.INSTANCE);
            case 12:
                return MusicNoteKt.getMusicNote(Icons.Filled.INSTANCE);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final void SfxPackTile(Modifier modifier, final SfxPack sfxPack, final boolean z, SP sp, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        SP sp2;
        Function0<Unit> function02;
        Composer composer2;
        final Modifier.Companion companion;
        float m7522constructorimpl;
        Composer startRestartGroup = composer.startRestartGroup(-2120761083);
        ComposerKt.sourceInformation(startRestartGroup, "C(SfxPackTile)N(modifier,pack,selected,sp,onClick)1565@74041L39,1555@73634L1630:PersonalizationScreen.kt#5tn54d");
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
            i3 |= startRestartGroup.changed(sfxPack.ordinal()) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            sp2 = sp;
            i3 |= startRestartGroup.changed(sp2) ? 2048 : 1024;
        } else {
            sp2 = sp;
        }
        if ((i & 24576) == 0) {
            function02 = function0;
            i3 |= startRestartGroup.changedInstance(function02) ? 16384 : 8192;
        } else {
            function02 = function0;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            companion = modifier2;
        } else {
            companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2120761083, i3, -1, "com.icq.wd.ui.screens.SfxPackTile (PersonalizationScreen.kt:1554)");
            }
            Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(companion, SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f))), z ? Color.m4738copywmQWz5c$default(sp2.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null) : sp2.getInset(), null, 2, null);
            if (z) {
                m7522constructorimpl = Dp.m7522constructorimpl(1.5f);
            } else {
                m7522constructorimpl = Dp.m7522constructorimpl(1.0f);
            }
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(m264backgroundbw27NRU$default, m7522constructorimpl, z ? sp2.getAccent() : sp2.getHairline(), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f)));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2058082956, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(m275borderxT4_qwU, (MutableInteractionSource) rememberedValue, null, false, null, null, function02, 28, null), Dp.m7522constructorimpl(6.0f), Dp.m7522constructorimpl(8.0f));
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 303268972, "C1571@74238L480,1585@74727L344,1595@75080L178:PersonalizationScreen.kt#5tn54d");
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1438990673, "C1578@74467L241:PersonalizationScreen.kt#5tn54d");
            IconKt.m2162Iconww6aTOc(getIcon(sfxPack), sfxPack.getLabel(), SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(24.0f)), z ? sp2.getAccent() : Color.m4738copywmQWz5c$default(sp2.getContent(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null), startRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
            composer2 = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            String label = sfxPack.getLabel();
            long accent = z ? sp2.getAccent() : sp2.getContent();
            long sp3 = TextUnitKt.getSp(10.5d);
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            AppTextKt.m8326BasicTextRWo7tUw(label, null, new TextStyle(accent, sp3, z ? companion2.getBold() : companion2.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 1597440, 938);
            AppTextKt.m8326BasicTextRWo7tUw(sfxPack.getDesc(), null, new TextStyle(sp2.getDim(), TextUnitKt.getSp(8), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 1597440, 938);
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
            final SP sp4 = sp2;
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalizationScreenKt.SfxPackTile$lambda$212(Modifier.this, sfxPack, z, sp4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void FrameTile(Modifier modifier, final AvatarFrameStyle avatarFrameStyle, final boolean z, final boolean z2, final String str, final SP sp, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        String str2;
        Function0<Unit> function02;
        final Modifier modifier3;
        float m7522constructorimpl;
        Composer startRestartGroup = composer.startRestartGroup(-499161978);
        ComposerKt.sourceInformation(startRestartGroup, "C(FrameTile)N(modifier,style,selected,unlocked,progressText,sp,onClick)1625@75948L39,1615@75541L3031:PersonalizationScreen.kt#5tn54d");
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
            i3 |= startRestartGroup.changed(avatarFrameStyle.ordinal()) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            str2 = str;
            i3 |= startRestartGroup.changed(str2) ? 16384 : 8192;
        } else {
            str2 = str;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changed(sp) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            function02 = function0;
            i3 |= startRestartGroup.changedInstance(function02) ? 1048576 : 524288;
        } else {
            function02 = function0;
        }
        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-499161978, i3, -1, "com.icq.wd.ui.screens.FrameTile (PersonalizationScreen.kt:1614)");
            }
            Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(companion, SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f))), z ? Color.m4738copywmQWz5c$default(sp.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null) : sp.getInset(), null, 2, null);
            if (z) {
                m7522constructorimpl = Dp.m7522constructorimpl(1.5f);
            } else {
                m7522constructorimpl = Dp.m7522constructorimpl(1.0f);
            }
            Modifier modifier4 = companion;
            Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(m264backgroundbw27NRU$default, m7522constructorimpl, z ? sp.getAccent() : sp.getHairline(), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(14.0f)));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341696237, "CC(remember):PersonalizationScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(m275borderxT4_qwU, (MutableInteractionSource) rememberedValue, null, false, null, null, function02, 28, null), Dp.m7522constructorimpl(6.0f), Dp.m7522constructorimpl(8.0f));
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 48946034, "C1631@76145L1877,1682@78031L345,1692@78385L181:PersonalizationScreen.kt#5tn54d");
            Modifier m850height3ABfNKs = SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(58.0f));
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1814798954, "C1639@76424L75,1638@76369L864:PersonalizationScreen.kt#5tn54d");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1305467699, "CC(remember):PersonalizationScreen.kt#9igjgp");
            boolean z3 = (i3 & 7168) == 2048;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z3 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalizationScreenKt.FrameTile$lambda$220$lambda$219$lambda$215$lambda$214(z2, (GraphicsLayerScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier graphicsLayer = GraphicsLayerModifierKt.graphicsLayer(companion2, (Function1) rememberedValue2);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, graphicsLayer);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -766663935, "C1649@76767L452,1644@76585L634:PersonalizationScreen.kt#5tn54d");
            AvatarFrameKt.m8328AvatarFrameBoxAON4F6Q(avatarFrameStyle, Dp.m7522constructorimpl(40.0f), null, Dp.m7522constructorimpl(6.0f), true, ComposableLambdaKt.rememberComposableLambda(-567385592, true, new Function3() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalizationScreenKt.FrameTile$lambda$220$lambda$219$lambda$217$lambda$216(SP.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, ((i3 >> 3) & 14) | 224304, 4);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (!z2) {
                startRestartGroup.startReplaceGroup(-1813913874);
                ComposerKt.sourceInformation(startRestartGroup, "1663@77308L690");
                Modifier m275borderxT4_qwU2 = BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(SizeKt.m864size3ABfNKs(PaddingKt.m822paddingqDBjuR0$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), 0.0f, Dp.m7522constructorimpl(4.0f), Dp.m7522constructorimpl(4.0f), 0.0f, 9, null), Dp.m7522constructorimpl(16.0f)), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f))), sp.getInset(), null, 2, null), Dp.m7522constructorimpl(1.0f), sp.getHairline(), SettingsScreenKt.m8408pebble0680j_4(Dp.m7522constructorimpl(50.0f)));
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(startRestartGroup, m275borderxT4_qwU2);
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
                Updater.m4017setimpl(m4009constructorimpl4, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1236502170, "C1673@77750L230:PersonalizationScreen.kt#5tn54d");
                IconKt.m2162Iconww6aTOc(LockKt.getLock(Icons.Filled.INSTANCE), "未解锁", SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(9.0f)), sp.getDim(), startRestartGroup, 432, 0);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            } else {
                startRestartGroup.startReplaceGroup(-1890608928);
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            String label = avatarFrameStyle.getLabel();
            long accent = z ? sp.getAccent() : sp.getContent();
            long sp2 = TextUnitKt.getSp(10.5d);
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            AppTextKt.m8326BasicTextRWo7tUw(label, null, new TextStyle(accent, sp2, z ? companion3.getBold() : companion3.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, startRestartGroup, 1597440, 938);
            AppTextKt.m8326BasicTextRWo7tUw(str2, null, new TextStyle(sp.getDim(), TextUnitKt.getSp(8), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, TextOverflow.INSTANCE.m7458getEllipsisgIe3tQ8(), false, 1, 0, null, null, startRestartGroup, ((i3 >> 12) & 14) | 1597440, 938);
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
            modifier3 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.icq.wd.ui.screens.PersonalizationScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalizationScreenKt.FrameTile$lambda$221(Modifier.this, avatarFrameStyle, z, z2, str, sp, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FrameTile$lambda$220$lambda$219$lambda$215$lambda$214(boolean z, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(z ? 1.0f : 0.38f);
        return Unit.INSTANCE;
    }

    static final Unit FrameTile$lambda$220$lambda$219$lambda$217$lambda$216(SP sp, BoxScope AvatarFrameBox, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AvatarFrameBox, "$this$AvatarFrameBox");
        ComposerKt.sourceInformation(composer, "C1651@76830L39,1650@76789L412:PersonalizationScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-567385592, i, -1, "com.icq.wd.ui.screens.FrameTile.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalizationScreen.kt:1650)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ball_avatar, composer, 0), (String) null, BorderKt.m275borderxT4_qwU(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(40.0f)), RoundedCornerShapeKt.getCircleShape()), Dp.m7522constructorimpl(1.0f), sp.getHairline(), RoundedCornerShapeKt.getCircleShape()), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composer, Painter.$stable | 24624, 104);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$191$lambda$190$lambda$82$lambda$81$lambda$80$lambda$50$lambda$49$lambda$48$lambda$47(BallStyleRenderer ballStyleRenderer, float f, Bitmap bitmap, MutableState mutableState, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        ballStyleRenderer.draw(AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()), BallStyle.INSTANCE.fromId(PersonalizationScreen$lambda$23(mutableState)), Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() >> 32)) / 2.0f, Float.intBitsToFloat((int) (Canvas.mo5313getSizeNHjbRc() & 4294967295L)) / 2.0f, Size.m4562getMinDimensionimpl(Canvas.mo5313getSizeNHjbRc()) / 2.0f, f / 3.0f, f, 0.6f, bitmap);
        return Unit.INSTANCE;
    }
}
