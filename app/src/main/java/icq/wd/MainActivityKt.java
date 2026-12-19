package com.icq.wd;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.view.Surface;
import android.view.TextureView;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.EmojiEventsKt;
import androidx.compose.material.icons.filled.HomeKt;
import androidx.compose.material.icons.filled.PaletteKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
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
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.RendererCapabilities;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.DrawBackdropModifierKt;
import com.kyant.backdrop.backdrops.LayerBackdrop;
import com.kyant.backdrop.effects.BlurKt;
import com.kyant.backdrop.effects.LensKt;
import com.kyant.backdrop.highlight.Highlight;
import com.kyant.shapes.RectangleCornerRadii;
import com.kyant.shapes.RoundedCornerStyle;
import com.kyant.shapes.UnevenRoundedRectangle;
import com.sadfxg.fasg.App;
import com.icq.wd.components.AppTextKt;
import com.icq.wd.components.LiquidBottomTabKt;
import com.icq.wd.components.LiquidButtonKt;
import com.icq.wd.data.UserPrefs;
import com.icq.wd.service.AuthMode;
import com.icq.wd.service.CustomBg;
import com.icq.wd.service.FloatingBallService;
import com.icq.wd.service.LicenseSnapshot;
import com.icq.wd.service.Logger;
import com.icq.wd.service.SecureApiClient;
import com.icq.wd.service.StartGatekeeper;
import com.icq.wd.service.UpdateGuard;
import com.icq.wd.ui.screens.HomeScreenKt;
import com.icq.wd.ui.screens.PersonalizationScreenKt;
import com.icq.wd.ui.screens.SettingsScreenKt;
import com.icq.wd.ui.screens.TaskCenterScreenKt;
import com.icq.wd.ui.theme.Gold;
import com.icq.wd.utils.CustomToast;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0082@¢\u0006\u0002\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0002\u0010\r\u001a#\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\r\u0010\u001a\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\u001b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\f\u00100\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\f\u00101\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u000205X\u008a\u0084\u0002²\u0006\n\u00106\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020:X\u008a\u0084\u0002²\u0006\n\u0010;\u001a\u00020<X\u008a\u008e\u0002²\u0006\f\u0010=\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010>\u001a\u00020:X\u008a\u0084\u0002"}, d2 = {"ANNOUNCEMENT_TEXT", "", "ANNOUNCEMENT_ISLAND", "ANNOUNCE_IMAGE_LINK", "loadBitmapCached", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "url", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DialogMainImage", "", "bitmap", "(Landroid/graphics/Bitmap;Landroidx/compose/runtime/Composer;I)V", "leaf", "Lcom/kyant/shapes/UnevenRoundedRectangle;", "big", "Landroidx/compose/ui/unit/Dp;", "small", "leaf-YgX7TsA", "(FF)Lcom/kyant/shapes/UnevenRoundedRectangle;", "LocalAppTheme", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalAppTheme", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", App.TAG, "(Landroidx/compose/runtime/Composer;I)V", "app", "showSplash", "showAd", "showInvasionAnim", "selectedTab", "", "showNotSelectedDialog", "selectedModeName", "serverTotalCount", "serverTodayCount", "serverAnnouncement", "showAnnounceDialog", "hasShownAnnounce", "showUpdateDialog", "isForceUpdate", "updateUrl", "updateTitle", "updateContent", "announceImageUrl", "updateImageUrl", "announceBitmap", "updateBitmap", "announceImgReady", "showVerifyDialog", "licenseSnapshot", "Lcom/icq/wd/service/LicenseSnapshot;", "pendingAnnounce", "pendingUpdate", "pendingVerify", "announceScale", "", "backPressTime", "", "bgBitmap", "updateScale"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MainActivityKt {
    private static final String ANNOUNCEMENT_ISLAND = "此工具为 MY 制作，请勿用于非法用途";
    private static final String ANNOUNCEMENT_TEXT = "此工具为 MY 制作，请勿用于非法用途。\n\n【免责声明】\n本工具仅供学习与技术研究使用。任何因滥用本工具而产生的法律后果，均由使用者自行承担，与作者及分发者无关。\n\n【相关法律】\n《中华人民共和国刑法》第二百八十五条：非法侵入计算机信息系统，或者非法获取计算机信息系统数据、非法控制计算机信息系统，情节严重的，处三年以下有期徒刑或者拘役，并处或者单处罚金；情节特别严重的，处三年以上七年以下有期徒刑，并处罚金。\n\n《中华人民共和国刑法》第二百八十六条：违反国家规定，对计算机信息系统功能进行删除、修改、增加、干扰，造成计算机信息系统不能正常运行，后果严重的，处五年以下有期徒刑或者拘役；后果特别严重的，处五年以上有期徒刑。\n\n《中华人民共和国网络安全法》第二十七条：任何个人和组织不得从事非法侵入他人网络、干扰他人网络正常功能、窃取网络数据等危害网络安全的活动，不得提供专门用于从事侵入网络、干扰网络正常功能及防护措施、窃取网络数据等危害网络安全活动的程序、工具。\n\n《中华人民共和国个人信息保护法》第十条：任何组织、个人不得非法收集、使用、加工、传输他人个人信息，不得非法买卖、提供或者公开他人个人信息。\n\n《中华人民共和国治安管理处罚法》第二十九条：违反国家规定，侵入计算机信息系统、传播计算机病毒等危害计算机信息系统安全的，处五日以下拘留；情节较重的，处五日以上十日以下拘留。\n\n请务必在法律允许范围内合规使用本工具。";
    private static final String ANNOUNCE_IMAGE_LINK = "https://xn--9swo12g.shop/";
    private static final ProvidableCompositionLocal<Boolean> LocalAppTheme = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda58
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(MainActivityKt.LocalAppTheme$lambda$4());
        }
    });

    /* compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthMode.values().length];
            try {
                iArr[AuthMode.ROOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthMode.SHIZUKU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AuthMode.SAF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit App$lambda$223(int i, Composer composer, int i2) {
        App(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DialogMainImage$lambda$0(Bitmap bitmap, int i, Composer composer, int i2) {
        DialogMainImage(bitmap, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DialogMainImage$lambda$3(Bitmap bitmap, int i, Composer composer, int i2) {
        DialogMainImage(bitmap, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final boolean LocalAppTheme$lambda$4() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object loadBitmapCached(Context context, String str, Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new MainActivityKt$loadBitmapCached$2(context, str, null), continuation);
    }

    private static final void DialogMainImage(final Bitmap bitmap, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope endRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer startRestartGroup = composer.startRestartGroup(1664527411);
        ComposerKt.sourceInformation(startRestartGroup, "C(DialogMainImage)N(bitmap)239@10070L7,247@10326L266,240@10082L557:MainActivity.kt#8h1n60");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(bitmap) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1664527411, i2, -1, "com.icq.wd.DialogMainImage (MainActivity.kt:237)");
            }
            if (bitmap == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    function2 = new Function2() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MainActivityKt.DialogMainImage$lambda$0(bitmap, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    endRestartGroup.updateScope(function2);
                }
                return;
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume;
            ImageBitmap asImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
            Modifier clip = ClipKt.clip(SizeKt.m852heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(260.0f), 1, null), RoundedCornerShapeKt.m1126RoundedCornerShape0680j_4(Dp.m7522constructorimpl(14.0f)));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1883020733, "CC(remember):MainActivity.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(context);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.DialogMainImage$lambda$2$lambda$1(context);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ImageKt.m321Image5hnEew(asImageBitmap, "点击前往官网", ClickableKt.m299clickableoSLSa3U$default(clip, false, null, null, null, (Function0) rememberedValue, 15, null), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, startRestartGroup, 24624, 232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            function2 = new Function2() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.DialogMainImage$lambda$3(bitmap, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            endRestartGroup.updateScope(function2);
        }
    }

    static final Unit DialogMainImage$lambda$2$lambda$1(Context context) {
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ANNOUNCE_IMAGE_LINK)));
        } catch (Exception unused) {
            CustomToast.INSTANCE.show(context, "无法打开链接");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: leaf-YgX7TsA, reason: not valid java name */
    public static final UnevenRoundedRectangle m8323leafYgX7TsA(float f, float f2) {
        return new UnevenRoundedRectangle(new RectangleCornerRadii(f, f2, f, f2, null), RoundedCornerStyle.Continuous);
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalAppTheme() {
        return LocalAppTheme;
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x101f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x1076  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x1055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void App(androidx.compose.runtime.Composer r79, final int r80) {
        /*
            Method dump skipped, instructions count: 4238
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean App$lambda$6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void App$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void App$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean App$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final boolean App$lambda$12(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void App$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int App$lambda$15(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final boolean App$lambda$18(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void App$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit App$lambda$23$lambda$22$lambda$21(Context context) {
        CustomBg.INSTANCE.clear(context);
        CustomToast.INSTANCE.show(context, "视频无法播放，已恢复默认背景");
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$26$lambda$25(Context context, boolean z) {
        if (z) {
            Intent intent = new Intent(context, (Class<?>) FloatingBallService.class);
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
        } else {
            CustomToast.INSTANCE.show(context, "需要通知权限才能运行悬浮窗");
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private static final String App$lambda$28(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final int App$lambda$31(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final int App$lambda$34(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String App$lambda$37(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean App$lambda$40(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$lambda$41(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean App$lambda$43(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$lambda$44(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean App$lambda$46(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$lambda$47(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean App$lambda$49(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$lambda$50(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String App$lambda$52(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String App$lambda$55(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String App$lambda$58(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String App$lambda$61(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String App$lambda$64(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final Bitmap App$lambda$67(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    private static final Bitmap App$lambda$70(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean App$lambda$73(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$lambda$74(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean App$lambda$78(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$lambda$79(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean App$lambda$82(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$lambda$83(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean App$lambda$85(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$lambda$86(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean App$lambda$88(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$lambda$89(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$requestVerify(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
        if (App$lambda$78(mutableState) || App$lambda$88(mutableState2)) {
            return;
        }
        App$lambda$89(mutableState2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$verifyLicenseOnline(CoroutineScope coroutineScope, Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new MainActivityKt$App$verifyLicenseOnline$1(context, mutableState, mutableState2, mutableState3, null), 2, null);
    }

    static final Unit App$lambda$92$lambda$91(Context context, ManagedActivityResultLauncher managedActivityResultLauncher) {
        Logger.INSTANCE.i("开始启动悬浮球服务");
        if (!StartGatekeeper.INSTANCE.allow(context)) {
            Logger.INSTANCE.w("启动前置校验未通过");
        } else if (!Settings.canDrawOverlays(context)) {
            Logger.INSTANCE.w("未获取悬浮窗权限，请求权限");
            try {
                context.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
            } catch (Exception unused) {
                CustomToast.INSTANCE.show(context, "请手动开启显示在上层权限");
            }
        } else {
            if (Build.VERSION.SDK_INT >= 33 && context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                Logger.INSTANCE.w("未获取通知权限，请求权限（不阻断服务启动）");
                managedActivityResultLauncher.launch("android.permission.POST_NOTIFICATIONS");
            }
            Logger.INSTANCE.i("权限检查通过，启动服务");
            Intent intent = new Intent(context, (Class<?>) FloatingBallService.class);
            intent.putExtra("show_ball", true);
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
            return Unit.INSTANCE;
        }
        Logger.INSTANCE.w("权限检查未通过，服务未启动");
        Unit unit = Unit.INSTANCE;
        return Unit.INSTANCE;
    }

    private static final long App$lambda$100(MutableLongState mutableLongState) {
        return mutableLongState.getLongValue();
    }

    static final Unit App$lambda$103$lambda$102(Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableIntState mutableIntState, MutableLongState mutableLongState) {
        Activity activity;
        if (!App$lambda$12(mutableState)) {
            if (App$lambda$9(mutableState2)) {
                App$lambda$10(mutableState2, false);
            } else {
                if (App$lambda$6(mutableState3)) {
                    activity = context instanceof Activity ? (Activity) context : null;
                    if (activity != null) {
                        activity.finishAffinity();
                    }
                } else if (App$lambda$40(mutableState4)) {
                    App$lambda$41(mutableState4, false);
                    App$lambda$44(mutableState5, true);
                } else if (App$lambda$46(mutableState6)) {
                    if (!App$lambda$49(mutableState7)) {
                        App$lambda$47(mutableState6, false);
                    }
                } else if (App$lambda$78(mutableState8)) {
                    App$lambda$79(mutableState8, false);
                } else if (App$lambda$15(mutableIntState) == 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - App$lambda$100(mutableLongState) < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                        activity = context instanceof Activity ? (Activity) context : null;
                        if (activity != null) {
                            activity.finishAffinity();
                        }
                    } else {
                        mutableLongState.setLongValue(currentTimeMillis);
                        CustomToast.INSTANCE.show(context, "再按一次退出应用");
                    }
                } else {
                    mutableIntState.setIntValue(0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap App$lambda$222$lambda$106(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    static final TextureView App$lambda$222$lambda$112$lambda$111$lambda$110(final WallpaperVideoHolder wallpaperVideoHolder, final Context context, final String str, final Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final TextureView textureView = new TextureView(ctx);
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.icq.wd.MainActivityKt$App$11$2$1$1$1$1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture st) {
                Intrinsics.checkNotNullParameter(st, "st");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture st, int w, int h) {
                Intrinsics.checkNotNullParameter(st, "st");
                WallpaperVideoHolder.this.attach(ctx, textureView, new Surface(st), CustomBg.INSTANCE.fileOf(context, str).getAbsolutePath(), true);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture st, int w, int h) {
                Intrinsics.checkNotNullParameter(st, "st");
                WallpaperVideoHolder.this.onTextureSizeChanged();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture st) {
                Intrinsics.checkNotNullParameter(st, "st");
                WallpaperVideoHolder.this.release();
                return true;
            }
        });
        return textureView;
    }

    static final LifecyclePauseOrDisposeEffectResult App$lambda$222$lambda$115$lambda$114(final WallpaperVideoHolder wallpaperVideoHolder, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        wallpaperVideoHolder.resume();
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.icq.wd.MainActivityKt$App$lambda$222$lambda$115$lambda$114$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumePauseEffectScope.this;
                wallpaperVideoHolder.pause();
            }
        };
    }

    static final Unit App$lambda$222$lambda$121$lambda$120(MutableState mutableState, MutableState mutableState2) {
        App$lambda$7(mutableState, false);
        App$lambda$10(mutableState2, true);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$123$lambda$122(Context context) {
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.finishAffinity();
        }
        System.exit(0);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$127$lambda$126(Context context, MutableIntState mutableIntState, MutableIntState mutableIntState2, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, SecureApiClient.ServerResponse resp) {
        int i;
        Intrinsics.checkNotNullParameter(resp, "resp");
        mutableIntState.setIntValue(resp.getTotalCount());
        mutableIntState2.setIntValue(resp.getTodayCount());
        mutableState.setValue(resp.getAnnouncement());
        mutableState2.setValue(resp.getAnnounceImage());
        mutableState3.setValue(resp.getUpdateImage());
        Logger logger = Logger.INSTANCE;
        String App$lambda$61 = App$lambda$61(mutableState2);
        if (StringsKt.isBlank(App$lambda$61)) {
            App$lambda$61 = "未下发";
        }
        String App$lambda$64 = App$lambda$64(mutableState3);
        logger.i("弹窗图片URL: 公告=" + ((Object) App$lambda$61) + ", 更新=" + ((Object) (StringsKt.isBlank(App$lambda$64) ? "未下发" : App$lambda$64)));
        context.getSharedPreferences("quanjianq_autopak", 0).edit().putString("overlay_text", resp.getOverlayText()).apply();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            i = Build.VERSION.SDK_INT >= 28 ? (int) packageInfo.getLongVersionCode() : packageInfo.versionCode;
        } catch (Exception unused) {
            i = 1;
        }
        if (UpdateGuard.INSTANCE.shouldPrompt(resp, i)) {
            App$lambda$50(mutableState4, UpdateGuard.INSTANCE.isHard(resp, i));
            mutableState5.setValue(resp.getDownloadUrl());
            if (resp.getForceUpdate()) {
                mutableState6.setValue("⚠️ 强制更新");
                mutableState7.setValue(resp.getForceUpdateContent());
            } else {
                mutableState6.setValue("发现新版本");
                mutableState7.setValue(resp.getOptionalUpdateContent());
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$129$lambda$128(MutableState mutableState) {
        App$lambda$10(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$146$lambda$138(LayerBackdrop layerBackdrop, final Context context, final UserPrefs userPrefs, final CoroutineScope coroutineScope, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableIntState mutableIntState, MutableState mutableState6, MutableIntState mutableIntState2, MutableIntState mutableIntState3, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C1029@42267L1456,1056@43841L33,1057@43913L117,1064@44229L19,1027@42177L2089:MainActivity.kt#8h1n60");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1027900373, i, -1, "com.icq.wd.App.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:1027)");
        }
        LayerBackdrop layerBackdrop2 = layerBackdrop;
        ComposerKt.sourceInformationMarkerStart(composer, -30214587, "CC(remember):MainActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(context) | composer.changedInstance(userPrefs) | composer.changedInstance(coroutineScope);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            Function0 function0 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.App$lambda$222$lambda$146$lambda$138$lambda$131$lambda$130(context, userPrefs, mutableState, mutableState2, coroutineScope, mutableState3, mutableState4, mutableState5);
                }
            };
            composer.updateRememberedValue(function0);
            rememberedValue = function0;
        }
        Function0 function02 = (Function0) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        boolean App$lambda$18 = App$lambda$18(mutableState);
        ComposerKt.sourceInformationMarkerStart(composer, -30165642, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.App$lambda$222$lambda$146$lambda$138$lambda$133$lambda$132(MutableState.this);
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function0 function03 = (Function0) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -30163254, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue3 = composer.rememberedValue();
        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda34
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.App$lambda$222$lambda$146$lambda$138$lambda$135$lambda$134(MutableState.this, mutableIntState);
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        Function0 function04 = (Function0) rememberedValue3;
        ComposerKt.sourceInformationMarkerEnd(composer);
        String App$lambda$28 = App$lambda$28(mutableState6);
        int App$lambda$31 = App$lambda$31(mutableIntState2);
        int App$lambda$34 = App$lambda$34(mutableIntState3);
        ComposerKt.sourceInformationMarkerStart(composer, -30153240, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue4 = composer.rememberedValue();
        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.App$lambda$222$lambda$146$lambda$138$lambda$137$lambda$136(MutableState.this, mutableState4);
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        HomeScreenKt.HomeScreen(layerBackdrop2, function02, App$lambda$18, function03, function04, App$lambda$28, App$lambda$31, App$lambda$34, (Function0) rememberedValue4, composer, 100690944, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final Unit App$lambda$222$lambda$146$lambda$138$lambda$131$lambda$130(Context context, UserPrefs userPrefs, MutableState mutableState, MutableState mutableState2, CoroutineScope coroutineScope, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5) {
        return kotlin.Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$146$lambda$138$lambda$133$lambda$132(MutableState mutableState) {
        App$lambda$19(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$146$lambda$138$lambda$135$lambda$134(MutableState mutableState, MutableIntState mutableIntState) {
        App$lambda$19(mutableState, false);
        mutableIntState.setIntValue(3);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$146$lambda$138$lambda$137$lambda$136(MutableState mutableState, MutableState mutableState2) {
        App$requestVerify(mutableState, mutableState2);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$146$lambda$141(LayerBackdrop layerBackdrop, final MutableIntState mutableIntState, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C1075@44652L19,1073@44554L139:MainActivity.kt#8h1n60");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1847240706, i, -1, "com.icq.wd.App.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:1073)");
        }
        LayerBackdrop layerBackdrop2 = layerBackdrop;
        ComposerKt.sourceInformationMarkerStart(composer, -1376821359, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.App$lambda$222$lambda$146$lambda$141$lambda$140$lambda$139(MutableIntState.this);
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TaskCenterScreenKt.TaskCenterScreen(layerBackdrop2, (Function0) rememberedValue, composer, 48, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$146$lambda$141$lambda$140$lambda$139(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(0);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$146$lambda$142(LayerBackdrop layerBackdrop, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C1084@44974L42:MainActivity.kt#8h1n60");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(790720349, i, -1, "com.icq.wd.App.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:1084)");
        }
        PersonalizationScreenKt.PersonalizationScreen(layerBackdrop, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$146$lambda$145(LayerBackdrop layerBackdrop, final MutableState mutableState, final MutableState mutableState2, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C1092@45344L19,1092@45290L74:MainActivity.kt#8h1n60");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-866285892, i, -1, "com.icq.wd.App.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:1092)");
        }
        LayerBackdrop layerBackdrop2 = layerBackdrop;
        ComposerKt.sourceInformationMarkerStart(composer, 722915663, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda57
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.App$lambda$222$lambda$146$lambda$145$lambda$144$lambda$143(MutableState.this, mutableState2);
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        SettingsScreenKt.SettingsScreen(layerBackdrop2, (Function0) rememberedValue, composer, 48, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$146$lambda$145$lambda$144$lambda$143(MutableState mutableState, MutableState mutableState2) {
        App$requestVerify(mutableState, mutableState2);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$171(boolean z, final MutableState mutableState, final MutableState mutableState2, final State state, LayerBackdrop layerBackdrop, final long j, MutableState mutableState3, MutableState mutableState4, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        long m8437getSurface0d7_KjU;
        int i2;
        Object obj;
        float f;
        long m8430getInk0d7_KjU;
        int i3;
        Object obj2;
        float f2;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C1106@45968L116,1113@46260L146,1103@45843L3687:MainActivity.kt#8h1n60");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-912514917, i, -1, "com.icq.wd.App.<anonymous>.<anonymous> (MainActivity.kt:1101)");
        }
        Gold gold = Gold.INSTANCE;
        if (z) {
            m8437getSurface0d7_KjU = gold.m8438getSurfaceGraphite0d7_KjU();
            i2 = 14;
            obj = null;
            f = 0.7f;
        } else {
            m8437getSurface0d7_KjU = gold.m8437getSurface0d7_KjU();
            i2 = 14;
            obj = null;
            f = 0.65f;
        }
        final long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(m8437getSurface0d7_KjU, f, 0.0f, 0.0f, 0.0f, i2, obj);
        Gold gold2 = Gold.INSTANCE;
        if (z) {
            m8430getInk0d7_KjU = gold2.m8431getInkGraphite0d7_KjU();
            i3 = 14;
            obj2 = null;
            f2 = 0.48f;
        } else {
            m8430getInk0d7_KjU = gold2.m8430getInk0d7_KjU();
            i3 = 14;
            obj2 = null;
            f2 = 0.55f;
        }
        final long m4738copywmQWz5c$default2 = Color.m4738copywmQWz5c$default(m8430getInk0d7_KjU, f2, 0.0f, 0.0f, 0.0f, i3, obj2);
        Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, -753495249, "CC(remember):MainActivity.kt#9igjgp");
        boolean changed = composer.changed(m4738copywmQWz5c$default2);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return MainActivityKt.App$lambda$222$lambda$171$lambda$148$lambda$147(m4738copywmQWz5c$default2, (ContentDrawScope) obj3);
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier drawWithContent = DrawModifierKt.drawWithContent(fillMaxSize$default, (Function1) rememberedValue);
        ComposerKt.sourceInformationMarkerStart(composer, -753485875, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.App$lambda$222$lambda$171$lambda$150$lambda$149(MutableState.this, mutableState2);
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
        ComposerKt.sourceInformationMarkerStart(composer, 2924392, "C1123@46669L141,1129@46947L22,1130@47013L178,1134@47237L19,1135@47306L22,1141@47594L2,1120@46530L2982:MainActivity.kt#8h1n60");
        Modifier m818padding3ABfNKs = PaddingKt.m818padding3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(40.0f));
        ComposerKt.sourceInformationMarkerStart(composer, -138451390, "CC(remember):MainActivity.kt#9igjgp");
        boolean changed2 = composer.changed(state);
        Object rememberedValue3 = composer.rememberedValue();
        if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function1() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return MainActivityKt.App$lambda$222$lambda$171$lambda$170$lambda$152$lambda$151(State.this, (GraphicsLayerScope) obj3);
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier graphicsLayer = GraphicsLayerModifierKt.graphicsLayer(m818padding3ABfNKs, (Function1) rememberedValue3);
        LayerBackdrop layerBackdrop2 = layerBackdrop;
        ComposerKt.sourceInformationMarkerStart(composer, -138442613, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue4 = composer.rememberedValue();
        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Shape m8323leafYgX7TsA;
                    m8323leafYgX7TsA = MainActivityKt.m8323leafYgX7TsA(Dp.m7522constructorimpl(44.0f), Dp.m7522constructorimpl(14.0f));
                    return m8323leafYgX7TsA;
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        Function0 function0 = (Function0) rememberedValue4;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -138440345, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue5 = composer.rememberedValue();
        if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = new Function1() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return MainActivityKt.App$lambda$222$lambda$171$lambda$170$lambda$156$lambda$155((BackdropEffectScope) obj3);
                }
            };
            composer.updateRememberedValue(rememberedValue5);
        }
        Function1 function1 = (Function1) rememberedValue5;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -138433336, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue6 = composer.rememberedValue();
        if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            rememberedValue6 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Highlight plain;
                    plain = Highlight.INSTANCE.getPlain();
                    return plain;
                }
            };
            composer.updateRememberedValue(rememberedValue6);
        }
        Function0 function02 = (Function0) rememberedValue6;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -138431125, "CC(remember):MainActivity.kt#9igjgp");
        boolean changed3 = composer.changed(m4738copywmQWz5c$default);
        Object rememberedValue7 = composer.rememberedValue();
        if (changed3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
            rememberedValue7 = new Function1() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda42
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return MainActivityKt.App$lambda$222$lambda$171$lambda$170$lambda$160$lambda$159(m4738copywmQWz5c$default, (DrawScope) obj3);
                }
            };
            composer.updateRememberedValue(rememberedValue7);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(DrawBackdropModifierKt.drawBackdrop$default(graphicsLayer, layerBackdrop2, function0, function1, function02, null, null, null, null, null, null, (Function1) rememberedValue7, null, 3056, null), 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, -138421929, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue8 = composer.rememberedValue();
        if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda43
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
        ComposerKt.sourceInformationMarkerStart(composer, 1114021645, "C1144@47675L243,1153@48151L21,1149@47943L653,1162@48621L869:MainActivity.kt#8h1n60");
        AppTextKt.m8326BasicTextRWo7tUw("📢 公告", PaddingKt.m821paddingqDBjuR0(Modifier.INSTANCE, Dp.m7522constructorimpl(28.0f), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(28.0f), Dp.m7522constructorimpl(8.0f)), new TextStyle(j, TextUnitKt.getSp(22), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 438, 1016);
        Modifier m821paddingqDBjuR0 = PaddingKt.m821paddingqDBjuR0(ScrollKt.verticalScroll$default(SizeKt.m852heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(300.0f), 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(8.0f), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(8.0f));
        ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
        Updater.m4017setimpl(m4009constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 2103034441, "C1156@48297L31,1157@48357L213:MainActivity.kt#8h1n60");
        DialogMainImage(App$lambda$67(mutableState3), composer, 0);
        String App$lambda$37 = App$lambda$37(mutableState4);
        if (StringsKt.isBlank(App$lambda$37)) {
            App$lambda$37 = ANNOUNCEMENT_TEXT;
        }
        AppTextKt.m8326BasicTextRWo7tUw(App$lambda$37, null, new TextStyle(Color.m4738copywmQWz5c$default(j, 0.85f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m821paddingqDBjuR0(Modifier.INSTANCE, Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(24.0f)), 0.0f, 1, null);
        Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
        ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(center2, Alignment.INSTANCE.getTop(), composer, 6);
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
        ComposerKt.sourceInformationMarkerStart(composer, -1001526148, "C1169@48964L158,1174@49206L258,1168@48908L556:MainActivity.kt#8h1n60");
        ComposerKt.sourceInformationMarkerStart(composer, -1971968551, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue9 = composer.rememberedValue();
        if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
            rememberedValue9 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.App$lambda$222$lambda$171$lambda$170$lambda$169$lambda$168$lambda$166$lambda$165(MutableState.this, mutableState2);
                }
            };
            composer.updateRememberedValue(rememberedValue9);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        LiquidButtonKt.m8339LiquidButtoncm3T3N0((Function0) rememberedValue9, layerBackdrop2, null, false, 0L, 0L, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1590555440, true, new Function3() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda46
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return MainActivityKt.App$lambda$222$lambda$171$lambda$170$lambda$169$lambda$168$lambda$167(j, (RowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
            }
        }, composer, 54), composer, 100663302, 252);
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

    static final Unit App$lambda$222$lambda$171$lambda$148$lambda$147(long j, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        DrawScope.m5307drawRectnJ9OG0$default(drawWithContent, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$171$lambda$150$lambda$149(MutableState mutableState, MutableState mutableState2) {
        App$lambda$41(mutableState, false);
        App$lambda$44(mutableState2, true);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$171$lambda$170$lambda$152$lambda$151(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(App$lambda$93(state));
        graphicsLayer.setScaleY(App$lambda$93(state));
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$171$lambda$170$lambda$160$lambda$159(long j, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$171$lambda$170$lambda$169$lambda$168$lambda$166$lambda$165(MutableState mutableState, MutableState mutableState2) {
        App$lambda$41(mutableState, false);
        App$lambda$44(mutableState2, true);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$171$lambda$170$lambda$169$lambda$168$lambda$167(long j, RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C1175@49240L194:MainActivity.kt#8h1n60");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1590555440, i, -1, "com.icq.wd.App.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:1175)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("知道了", null, new TextStyle(j, TextUnitKt.getSp(16), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$198(boolean z, final MutableState mutableState, final MutableState mutableState2, final State state, LayerBackdrop layerBackdrop, final long j, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, final Context context, final MutableState mutableState6, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        long m8437getSurface0d7_KjU;
        int i2;
        Object obj;
        float f;
        long m8430getInk0d7_KjU;
        int i3;
        Object obj2;
        float f2;
        final MutableState mutableState7;
        String str;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer2, "C1205@50515L116,1212@50807L48,1202@50390L4927:MainActivity.kt#8h1n60");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1741513860, i, -1, "com.icq.wd.App.<anonymous>.<anonymous> (MainActivity.kt:1200)");
        }
        Gold gold = Gold.INSTANCE;
        if (z) {
            m8437getSurface0d7_KjU = gold.m8438getSurfaceGraphite0d7_KjU();
            i2 = 14;
            obj = null;
            f = 0.7f;
        } else {
            m8437getSurface0d7_KjU = gold.m8437getSurface0d7_KjU();
            i2 = 14;
            obj = null;
            f = 0.65f;
        }
        final long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(m8437getSurface0d7_KjU, f, 0.0f, 0.0f, 0.0f, i2, obj);
        Gold gold2 = Gold.INSTANCE;
        if (z) {
            m8430getInk0d7_KjU = gold2.m8431getInkGraphite0d7_KjU();
            i3 = 14;
            obj2 = null;
            f2 = 0.48f;
        } else {
            m8430getInk0d7_KjU = gold2.m8430getInk0d7_KjU();
            i3 = 14;
            obj2 = null;
            f2 = 0.55f;
        }
        final long m4738copywmQWz5c$default2 = Color.m4738copywmQWz5c$default(m8430getInk0d7_KjU, f2, 0.0f, 0.0f, 0.0f, i3, obj2);
        Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer2, -1442414376, "CC(remember):MainActivity.kt#9igjgp");
        boolean changed = composer2.changed(m4738copywmQWz5c$default2);
        Object rememberedValue = composer2.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return MainActivityKt.App$lambda$222$lambda$198$lambda$174$lambda$173(m4738copywmQWz5c$default2, (ContentDrawScope) obj3);
                }
            };
            composer2.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        Modifier drawWithContent = DrawModifierKt.drawWithContent(fillMaxSize$default, (Function1) rememberedValue);
        ComposerKt.sourceInformationMarkerStart(composer2, -1442405100, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue2 = composer2.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.App$lambda$222$lambda$198$lambda$176$lambda$175(MutableState.this, mutableState2);
                }
            };
            composer2.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        Modifier m295clickableO2vRcR0$default = ClickableKt.m295clickableO2vRcR0$default(drawWithContent, null, null, false, null, null, (Function0) rememberedValue2, 28, null);
        Alignment center = Alignment.INSTANCE.getCenter();
        ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m295clickableO2vRcR0$default);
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
        Updater.m4017setimpl(m4009constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer2, -1136246939, "C1219@51118L137,1225@51392L22,1226@51458L178,1230@51682L19,1231@51751L22,1237@52039L2,1216@50979L4320:MainActivity.kt#8h1n60");
        Modifier m818padding3ABfNKs = PaddingKt.m818padding3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(40.0f));
        ComposerKt.sourceInformationMarkerStart(composer2, 1210273127, "CC(remember):MainActivity.kt#9igjgp");
        boolean changed2 = composer2.changed(state);
        Object rememberedValue3 = composer2.rememberedValue();
        if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function1() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return MainActivityKt.App$lambda$222$lambda$198$lambda$197$lambda$178$lambda$177(State.this, (GraphicsLayerScope) obj3);
                }
            };
            composer2.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        Modifier graphicsLayer = GraphicsLayerModifierKt.graphicsLayer(m818padding3ABfNKs, (Function1) rememberedValue3);
        LayerBackdrop layerBackdrop2 = layerBackdrop;
        ComposerKt.sourceInformationMarkerStart(composer2, 1210281780, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue4 = composer2.rememberedValue();
        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Shape m8323leafYgX7TsA;
                    m8323leafYgX7TsA = MainActivityKt.m8323leafYgX7TsA(Dp.m7522constructorimpl(44.0f), Dp.m7522constructorimpl(14.0f));
                    return m8323leafYgX7TsA;
                }
            };
            composer2.updateRememberedValue(rememberedValue4);
        }
        Function0 function0 = (Function0) rememberedValue4;
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerStart(composer2, 1210284048, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue5 = composer2.rememberedValue();
        if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = new Function1() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return MainActivityKt.App$lambda$222$lambda$198$lambda$197$lambda$182$lambda$181((BackdropEffectScope) obj3);
                }
            };
            composer2.updateRememberedValue(rememberedValue5);
        }
        Function1 function1 = (Function1) rememberedValue5;
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerStart(composer2, 1210291057, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue6 = composer2.rememberedValue();
        if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            rememberedValue6 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Highlight plain;
                    plain = Highlight.INSTANCE.getPlain();
                    return plain;
                }
            };
            composer2.updateRememberedValue(rememberedValue6);
        }
        Function0 function02 = (Function0) rememberedValue6;
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerStart(composer2, 1210293268, "CC(remember):MainActivity.kt#9igjgp");
        boolean changed3 = composer2.changed(m4738copywmQWz5c$default);
        Object rememberedValue7 = composer2.rememberedValue();
        if (changed3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
            rememberedValue7 = new Function1() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return MainActivityKt.App$lambda$222$lambda$198$lambda$197$lambda$186$lambda$185(m4738copywmQWz5c$default, (DrawScope) obj3);
                }
            };
            composer2.updateRememberedValue(rememberedValue7);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(DrawBackdropModifierKt.drawBackdrop$default(graphicsLayer, layerBackdrop2, function0, function1, function02, null, null, null, null, null, null, (Function1) rememberedValue7, null, 3056, null), 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer2, 1210302464, "CC(remember):MainActivity.kt#9igjgp");
        Object rememberedValue8 = composer2.rememberedValue();
        if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
            composer2.updateRememberedValue(rememberedValue8);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        Modifier m295clickableO2vRcR0$default2 = ClickableKt.m295clickableO2vRcR0$default(fillMaxWidth$default, null, null, false, null, null, (Function0) rememberedValue8, 28, null);
        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m295clickableO2vRcR0$default2);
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
        ComposerKt.sourceInformationMarkerStart(composer2, 1507244550, "C1240@52120L247,1249@52600L21,1245@52392L616,1258@53033L2244:MainActivity.kt#8h1n60");
        AppTextKt.m8326BasicTextRWo7tUw(App$lambda$55(mutableState3), PaddingKt.m821paddingqDBjuR0(Modifier.INSTANCE, Dp.m7522constructorimpl(28.0f), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(28.0f), Dp.m7522constructorimpl(8.0f)), new TextStyle(j, TextUnitKt.getSp(22), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 432, 1016);
        Modifier m821paddingqDBjuR0 = PaddingKt.m821paddingqDBjuR0(ScrollKt.verticalScroll$default(SizeKt.m852heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(300.0f), 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(8.0f), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(8.0f));
        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
        CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
        Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, m821paddingqDBjuR0);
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
        Updater.m4017setimpl(m4009constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer2, -1492160315, "C1252@52746L29,1253@52804L178:MainActivity.kt#8h1n60");
        DialogMainImage(App$lambda$70(mutableState4), composer2, 0);
        AppTextKt.m8326BasicTextRWo7tUw(App$lambda$58(mutableState5), null, new TextStyle(Color.m4738copywmQWz5c$default(j, 0.85f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        composer2.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m821paddingqDBjuR0(Modifier.INSTANCE, Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(24.0f)), 0.0f, 1, null);
        Arrangement.Horizontal m689spacedByD5KLDUw = Arrangement.INSTANCE.m689spacedByD5KLDUw(Dp.m7522constructorimpl(12.0f), Alignment.INSTANCE.getCenterHorizontally());
        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m689spacedByD5KLDUw, Alignment.INSTANCE.getTop(), composer2, 6);
        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
        CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
        Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default2);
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
        Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer2, 19004859, "C1277@54069L759,1276@54013L1238:MainActivity.kt#8h1n60");
        if (!App$lambda$49(mutableState)) {
            composer2.startReplaceGroup(18984801);
            ComposerKt.sourceInformation(composer2, "1266@53473L28,1269@53677L277,1265@53413L541");
            str = "CC(remember):MainActivity.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composer2, 139162176, str);
            Object rememberedValue9 = composer2.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                mutableState7 = mutableState2;
                rememberedValue9 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.App$lambda$222$lambda$198$lambda$197$lambda$196$lambda$195$lambda$191$lambda$190(MutableState.this);
                    }
                };
                composer2.updateRememberedValue(rememberedValue9);
            } else {
                mutableState7 = mutableState2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            LiquidButtonKt.m8339LiquidButtoncm3T3N0((Function0) rememberedValue9, layerBackdrop2, null, false, 0L, Color.m4738copywmQWz5c$default(j, 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, ComposableLambdaKt.rememberComposableLambda(686796734, true, new Function3() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return MainActivityKt.App$lambda$222$lambda$198$lambda$197$lambda$196$lambda$195$lambda$192(j, (RowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer2, 54), composer2, 100859910, 220);
            composer2 = composer2;
        } else {
            mutableState7 = mutableState2;
            str = "CC(remember):MainActivity.kt#9igjgp";
            composer2.startReplaceGroup(-33986914);
        }
        composer2.endReplaceGroup();
        ComposerKt.sourceInformationMarkerStart(composer2, 139181979, str);
        boolean changedInstance = composer2.changedInstance(context);
        Object rememberedValue10 = composer2.rememberedValue();
        if (changedInstance || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
            rememberedValue10 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.App$lambda$222$lambda$198$lambda$197$lambda$196$lambda$195$lambda$194$lambda$193(context, mutableState6, mutableState, mutableState7);
                }
            };
            composer2.updateRememberedValue(rememberedValue10);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        LiquidButtonKt.m8339LiquidButtoncm3T3N0((Function0) rememberedValue10, layerBackdrop2, null, false, 0L, Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, ComposableSingletons$MainActivityKt.INSTANCE.m8322getLambda$1315367047$app(), composer2, 100859904, 220);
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

    static final Unit App$lambda$222$lambda$198$lambda$174$lambda$173(long j, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        DrawScope.m5307drawRectnJ9OG0$default(drawWithContent, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$198$lambda$176$lambda$175(MutableState mutableState, MutableState mutableState2) {
        if (!App$lambda$49(mutableState)) {
            App$lambda$47(mutableState2, false);
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$198$lambda$197$lambda$178$lambda$177(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(App$lambda$222$lambda$172(state));
        graphicsLayer.setScaleY(App$lambda$222$lambda$172(state));
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$198$lambda$197$lambda$186$lambda$185(long j, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$198$lambda$197$lambda$196$lambda$195$lambda$191$lambda$190(MutableState mutableState) {
        App$lambda$47(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$198$lambda$197$lambda$196$lambda$195$lambda$192(long j, RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C1270@53715L205:MainActivity.kt#8h1n60");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(686796734, i, -1, "com.icq.wd.App.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:1270)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("取消", null, new TextStyle(j, TextUnitKt.getSp(16), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$198$lambda$197$lambda$196$lambda$195$lambda$194$lambda$193(Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        String App$lambda$52 = App$lambda$52(mutableState);
        if (App$lambda$52.length() > 0) {
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(App$lambda$52)));
            } catch (Exception unused) {
                CustomToast.INSTANCE.show(context, "无法打开下载链接");
            }
        }
        if (!App$lambda$49(mutableState2)) {
            App$lambda$47(mutableState3, false);
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$200$lambda$199(MutableState mutableState, MutableState mutableState2) {
        App$lambda$79(mutableState, false);
        App$lambda$89(mutableState2, false);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$202$lambda$201(MutableState mutableState) {
        App$lambda$13(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$206$lambda$205(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$219(final MutableIntState mutableIntState, final long j, RowScope LiquidBottomTabs, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(LiquidBottomTabs, "$this$LiquidBottomTabs");
        ComposerKt.sourceInformation(composer, "C1328@56305L19,1328@56326L409,1328@56289L446,1340@56768L19,1340@56789L416,1340@56752L453,1352@57238L19,1352@57259L414,1352@57222L451,1364@57706L19,1364@57727L413,1364@57690L450:MainActivity.kt#8h1n60");
        if ((i & 6) == 0) {
            i2 = (composer.changed(LiquidBottomTabs) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1370525516, i2, -1, "com.icq.wd.App.<anonymous>.<anonymous> (MainActivity.kt:1328)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1479940103, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.App$lambda$222$lambda$219$lambda$208$lambda$207(MutableIntState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            int i3 = (i2 & 14) | 3120;
            LiquidBottomTabKt.LiquidBottomTab(LiquidBottomTabs, (Function0) rememberedValue, null, ComposableLambdaKt.rememberComposableLambda(-861702203, true, new Function3() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda48
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainActivityKt.App$lambda$222$lambda$219$lambda$209(j, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, i3, 2);
            ComposerKt.sourceInformationMarkerStart(composer, 1479954919, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.App$lambda$222$lambda$219$lambda$211$lambda$210(MutableIntState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LiquidBottomTabKt.LiquidBottomTab(LiquidBottomTabs, (Function0) rememberedValue2, null, ComposableLambdaKt.rememberComposableLambda(-666876932, true, new Function3() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainActivityKt.App$lambda$222$lambda$219$lambda$212(j, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, i3, 2);
            ComposerKt.sourceInformationMarkerStart(composer, 1479969959, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.App$lambda$222$lambda$219$lambda$214$lambda$213(MutableIntState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LiquidBottomTabKt.LiquidBottomTab(LiquidBottomTabs, (Function0) rememberedValue3, null, ComposableLambdaKt.rememberComposableLambda(1525636861, true, new Function3() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainActivityKt.App$lambda$222$lambda$219$lambda$215(j, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, i3, 2);
            ComposerKt.sourceInformationMarkerStart(composer, 1479984935, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda53
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.App$lambda$222$lambda$219$lambda$217$lambda$216(MutableIntState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LiquidBottomTabKt.LiquidBottomTab(LiquidBottomTabs, (Function0) rememberedValue4, null, ComposableLambdaKt.rememberComposableLambda(-576816642, true, new Function3() { // from class: com.icq.wd.MainActivityKt$$ExternalSyntheticLambda54
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainActivityKt.App$lambda$222$lambda$219$lambda$218(j, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, i3, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$219$lambda$208$lambda$207(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(0);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$219$lambda$209(long j, ColumnScope LiquidBottomTab, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidBottomTab, "$this$LiquidBottomTab");
        ComposerKt.sourceInformation(composer, "C1329@56348L223,1335@56592L125:MainActivity.kt#8h1n60");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-861702203, i, -1, "com.icq.wd.App.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:1329)");
            }
            IconKt.m2162Iconww6aTOc(HomeKt.getHome(Icons.INSTANCE.getDefault()), "主页", SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(28.0f)), j, composer, 3504, 0);
            AppTextKt.m8326BasicTextRWo7tUw("主页", null, new TextStyle(j, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$219$lambda$211$lambda$210(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(1);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$219$lambda$212(long j, ColumnScope LiquidBottomTab, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidBottomTab, "$this$LiquidBottomTab");
        ComposerKt.sourceInformation(composer, "C1341@56811L230,1347@57062L125:MainActivity.kt#8h1n60");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-666876932, i, -1, "com.icq.wd.App.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:1341)");
            }
            IconKt.m2162Iconww6aTOc(EmojiEventsKt.getEmojiEvents(Icons.INSTANCE.getDefault()), "任务", SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(28.0f)), j, composer, 3504, 0);
            AppTextKt.m8326BasicTextRWo7tUw("任务", null, new TextStyle(j, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$219$lambda$214$lambda$213(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(2);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$219$lambda$215(long j, ColumnScope LiquidBottomTab, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidBottomTab, "$this$LiquidBottomTab");
        ComposerKt.sourceInformation(composer, "C1353@57281L227,1359@57529L126:MainActivity.kt#8h1n60");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1525636861, i, -1, "com.icq.wd.App.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:1353)");
            }
            IconKt.m2162Iconww6aTOc(PaletteKt.getPalette(Icons.INSTANCE.getDefault()), "个性化", SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(28.0f)), j, composer, 3504, 0);
            AppTextKt.m8326BasicTextRWo7tUw("个性化", null, new TextStyle(j, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$219$lambda$217$lambda$216(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(3);
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$219$lambda$218(long j, ColumnScope LiquidBottomTab, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidBottomTab, "$this$LiquidBottomTab");
        ComposerKt.sourceInformation(composer, "C1365@57749L227,1371@57997L125:MainActivity.kt#8h1n60");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-576816642, i, -1, "com.icq.wd.App.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:1365)");
            }
            IconKt.m2162Iconww6aTOc(SettingsKt.getSettings(Icons.INSTANCE.getDefault()), "设置", SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(28.0f)), j, composer, 3504, 0);
            AppTextKt.m8326BasicTextRWo7tUw("设置", null, new TextStyle(j, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit App$lambda$222$lambda$221$lambda$220(Function0 function0, MutableState mutableState) {
        App$lambda$13(mutableState, false);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* renamed from: leaf-YgX7TsA$default, reason: not valid java name */
    static /* synthetic */ UnevenRoundedRectangle m8324leafYgX7TsA$default(float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = Dp.m7522constructorimpl(44.0f);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m7522constructorimpl(14.0f);
        }
        return m8323leafYgX7TsA(f, f2);
    }

    private static final LicenseSnapshot App$lambda$80(State<LicenseSnapshot> state) {
        return state.getValue();
    }

    private static final float App$lambda$93(State<Float> state) {
        return state.getValue().floatValue();
    }

    static final DisposableEffectResult App$lambda$222$lambda$118$lambda$117(final WallpaperVideoHolder wallpaperVideoHolder, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.icq.wd.MainActivityKt$App$lambda$222$lambda$118$lambda$117$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                WallpaperVideoHolder.this.release();
            }
        };
    }

    static final Unit App$lambda$222$lambda$171$lambda$170$lambda$156$lambda$155(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(16.0f)), drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(32.0f)), true, false, 8, null);
        return Unit.INSTANCE;
    }

    private static final float App$lambda$222$lambda$172(State<Float> state) {
        return state.getValue().floatValue();
    }

    static final Unit App$lambda$222$lambda$198$lambda$197$lambda$182$lambda$181(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(16.0f)), drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(32.0f)), true, false, 8, null);
        return Unit.INSTANCE;
    }
}
