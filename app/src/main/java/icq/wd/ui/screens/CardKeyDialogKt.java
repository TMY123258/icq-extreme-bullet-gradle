package com.icq.wd.ui.screens;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.material3.TextFieldKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextMeasurerHelperKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.RendererCapabilities;
import com.kyant.backdrop.Backdrop;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.DrawBackdropModifierKt;
import com.kyant.backdrop.effects.BlurKt;
import com.kyant.backdrop.effects.LensKt;
import com.kyant.backdrop.highlight.Highlight;
import com.kyant.shapes.Capsule;
import com.kyant.shapes.RectangleCornerRadii;
import com.kyant.shapes.RoundedCornerStyle;
import com.kyant.shapes.UnevenRoundedRectangle;
import com.icq.wd.R;
import com.icq.wd.components.AppTextKt;
import com.icq.wd.components.AvatarFrameKt;
import com.icq.wd.components.AvatarFrameStyle;
import com.icq.wd.components.GlassDeckKt;
import com.icq.wd.service.LicenseManager;
import com.icq.wd.ui.theme.Gold;
import com.icq.wd.utils.CustomToast;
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
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CardKeyDialog.kt */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001aM\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0007¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001bX\u008a\u0084\u0002"}, d2 = {"dialogLeaf", "Lcom/kyant/shapes/UnevenRoundedRectangle;", "big", "Landroidx/compose/ui/unit/Dp;", "small", "dialogLeaf-YgX7TsA", "(FF)Lcom/kyant/shapes/UnevenRoundedRectangle;", "CardKeyDialog", "", "visible", "", "backdrop", "Lcom/kyant/backdrop/Backdrop;", "currentSummary", "", "isActivated", "onDismiss", "Lkotlin/Function0;", "onActivated", "(ZLcom/kyant/backdrop/Backdrop;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app", "cardKey", "isVerifying", NotificationCompat.CATEGORY_STATUS, "statusColor", "Landroidx/compose/ui/graphics/Color;", "scale", "", "pulse", "sweep", "ringRot"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CardKeyDialogKt {
    static final Unit CardKeyDialog$lambda$94(boolean z, Backdrop backdrop, String str, boolean z2, Function0 function0, Function0 function02, int i, int i2, Composer composer, int i3) {
        CardKeyDialog(z, backdrop, str, z2, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* renamed from: dialogLeaf-YgX7TsA, reason: not valid java name */
    private static final UnevenRoundedRectangle m8360dialogLeafYgX7TsA(float f, float f2) {
        return new UnevenRoundedRectangle(new RectangleCornerRadii(f, f2, f, f2, null), RoundedCornerStyle.Continuous);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.animation.core.Easing, java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CardKeyDialog(final boolean r40, final com.kyant.backdrop.Backdrop r41, java.lang.String r42, boolean r43, final kotlin.jvm.functions.Function0<kotlin.Unit> r44, final kotlin.jvm.functions.Function0<kotlin.Unit> r45, androidx.compose.runtime.Composer r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 969
            To view this dump add '--comments-level debug' option
        */
        
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CardKeyDialog$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean CardKeyDialog$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CardKeyDialog$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String CardKeyDialog$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final long CardKeyDialog$lambda$10(MutableState<Color> mutableState) {
        return mutableState.getValue().m4749unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CardKeyDialog$lambda$11(MutableState<Color> mutableState, long j) {
        mutableState.setValue(Color.m4729boximpl(j));
    }

    private static final void CardKeyDialog$submit(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Color> mutableState4, Context context, Function0<Unit> function0, Function0<Unit> function02) {
        if (CardKeyDialog$lambda$4(mutableState)) {
            return;
        }
        if (!StringsKt.isBlank(CardKeyDialog$lambda$1(mutableState2))) {
            CardKeyDialog$lambda$5(mutableState, true);
            mutableState3.setValue("(⏎) 正在验证...");
            CardKeyDialog$lambda$11(mutableState4, Gold.INSTANCE.m8443getWarning0d7_KjU());
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CardKeyDialogKt$CardKeyDialog$submit$1(context, function0, function02, mutableState2, mutableState, mutableState3, mutableState4, null), 3, null);
            return;
        }
        mutableState3.setValue("(´･_･`) 卡密不能为空");
        CardKeyDialog$lambda$11(mutableState4, Gold.INSTANCE.m8418getDanger0d7_KjU());
    }

    private static final void CardKeyDialog$openUrl(Context context, String str) {
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
            CustomToast.INSTANCE.show(context, "无法打开链接");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit CardKeyDialog$lambda$93(boolean z, final State state, Backdrop backdrop, final boolean z2, final State state2, final State state3, AvatarFrameStyle avatarFrameStyle, String str, final State state4, final CoroutineScope coroutineScope, final Context context, final Function0 function0, final Function0 function02, final FocusRequester focusRequester, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, long j, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        long m8437getSurface0d7_KjU;
        int i2;
        Object obj;
        float f;
        long m8430getInk0d7_KjU;
        int i3;
        Object obj2;
        float f2;
        String str2;
        int i4;
        int i5;
        String str3;
        String str4;
        String str5;
        int i6;
        Object[] objArr;
        String str6;
        int i7;
        String str7;
        Composer composer2;
        char c;
        String str8;
        String str9;
        int i8;
        Object obj3;
        final Context context2;
        String str10;
        Composer composer3;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        Object obj4;
        float f3;
        final Context context3;
        Composer composer4 = composer;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer4, "C272@10010L493,287@10647L2,269@9909L30190:CardKeyDialog.kt#5tn54d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-235346328, i, -1, "com.icq.wd.ui.screens.CardKeyDialog.<anonymous> (CardKeyDialog.kt:259)");
        }
        Gold gold = Gold.INSTANCE;
        if (z) {
            m8437getSurface0d7_KjU = gold.m8438getSurfaceGraphite0d7_KjU();
            i2 = 14;
            obj = null;
            f = 0.72f;
        } else {
            m8437getSurface0d7_KjU = gold.m8437getSurface0d7_KjU();
            i2 = 14;
            obj = null;
            f = 0.68f;
        }
        final long m4738copywmQWz5c$default = Color.m4738copywmQWz5c$default(m8437getSurface0d7_KjU, f, 0.0f, 0.0f, 0.0f, i2, obj);
        Gold gold2 = Gold.INSTANCE;
        if (z) {
            m8430getInk0d7_KjU = gold2.m8431getInkGraphite0d7_KjU();
            i3 = 14;
            obj2 = null;
            f2 = 0.62f;
        } else {
            m8430getInk0d7_KjU = gold2.m8430getInk0d7_KjU();
            i3 = 14;
            obj2 = null;
            f2 = 0.74f;
        }
        final long m4738copywmQWz5c$default2 = Color.m4738copywmQWz5c$default(m8430getInk0d7_KjU, f2, 0.0f, 0.0f, 0.0f, i3, obj2);
        Brush m4686horizontalGradient8A3gB4$default = Brush.Companion.m4686horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8417getBronze0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null);
        Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer4, 1465464469, "CC(remember):CardKeyDialog.kt#9igjgp");
        boolean changed = composer4.changed(m4738copywmQWz5c$default2);
        Object rememberedValue = composer4.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$20$lambda$19(m4738copywmQWz5c$default2, (ContentDrawScope) obj5);
                }
            };
            composer4.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer4);
        Modifier drawWithContent = DrawModifierKt.drawWithContent(fillMaxSize$default, (Function1) rememberedValue);
        ComposerKt.sourceInformationMarkerStart(composer4, 1465484362, "CC(remember):CardKeyDialog.kt#9igjgp");
        Object rememberedValue2 = composer4.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
            composer4.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer4);
        Modifier m295clickableO2vRcR0$default = ClickableKt.m295clickableO2vRcR0$default(drawWithContent, null, null, false, null, null, (Function0) rememberedValue2, 28, null);
        Alignment center = Alignment.INSTANCE.getCenter();
        ComposerKt.sourceInformationMarkerStart(composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
        ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
        CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer4, m295clickableO2vRcR0$default);
        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!(composer4.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer4.startReusableNode();
        if (composer4.getInserting()) {
            composer4.createNode(constructor);
        } else {
            composer4.useNode();
        }
        Composer m4009constructorimpl = Updater.m4009constructorimpl(composer4);
        Updater.m4017setimpl(m4009constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer4, 1694139249, "C295@10914L101,301@11128L16,302@11180L154,306@11372L19,307@11433L22,313@11673L2,291@10741L29348:CardKeyDialog.kt#5tn54d");
        Modifier navigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m820paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7522constructorimpl(30.0f), 0.0f, 2, null));
        ComposerKt.sourceInformationMarkerStart(composer4, 1024457267, "CC(remember):CardKeyDialog.kt#9igjgp");
        boolean changed2 = composer4.changed(state);
        Object rememberedValue3 = composer4.rememberedValue();
        if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$24$lambda$23(State.this, (GraphicsLayerScope) obj5);
                }
            };
            composer4.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer4);
        Modifier graphicsLayer = GraphicsLayerModifierKt.graphicsLayer(navigationBarsPadding, (Function1) rememberedValue3);
        ComposerKt.sourceInformationMarkerStart(composer4, 1024464030, "CC(remember):CardKeyDialog.kt#9igjgp");
        Object rememberedValue4 = composer4.rememberedValue();
        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function0() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Shape m8361dialogLeafYgX7TsA$default;
                    m8361dialogLeafYgX7TsA$default = CardKeyDialogKt.m8361dialogLeafYgX7TsA$default(0.0f, 0.0f, 3, null);
                    return m8361dialogLeafYgX7TsA$default;
                }
            };
            composer4.updateRememberedValue(rememberedValue4);
        }
        Function0 function03 = (Function0) rememberedValue4;
        ComposerKt.sourceInformationMarkerEnd(composer4);
        ComposerKt.sourceInformationMarkerStart(composer4, 1024465832, "CC(remember):CardKeyDialog.kt#9igjgp");
        Object rememberedValue5 = composer4.rememberedValue();
        if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$28$lambda$27((BackdropEffectScope) obj5);
                }
            };
            composer4.updateRememberedValue(rememberedValue5);
        }
        Function1 function1 = (Function1) rememberedValue5;
        ComposerKt.sourceInformationMarkerEnd(composer4);
        ComposerKt.sourceInformationMarkerStart(composer4, 1024471841, "CC(remember):CardKeyDialog.kt#9igjgp");
        Object rememberedValue6 = composer4.rememberedValue();
        if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            rememberedValue6 = new Function0() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Highlight plain;
                    plain = Highlight.INSTANCE.getPlain();
                    return plain;
                }
            };
            composer4.updateRememberedValue(rememberedValue6);
        }
        Function0 function04 = (Function0) rememberedValue6;
        ComposerKt.sourceInformationMarkerEnd(composer4);
        ComposerKt.sourceInformationMarkerStart(composer4, 1024473796, "CC(remember):CardKeyDialog.kt#9igjgp");
        boolean changed3 = composer4.changed(m4738copywmQWz5c$default);
        Object rememberedValue7 = composer4.rememberedValue();
        if (changed3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
            rememberedValue7 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$32$lambda$31(m4738copywmQWz5c$default, (DrawScope) obj5);
                }
            };
            composer4.updateRememberedValue(rememberedValue7);
        }
        ComposerKt.sourceInformationMarkerEnd(composer4);
        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(DrawBackdropModifierKt.drawBackdrop$default(graphicsLayer, backdrop, function03, function1, function04, null, null, null, null, null, null, (Function1) rememberedValue7, null, 3056, null), 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer4, 1024481456, "CC(remember):CardKeyDialog.kt#9igjgp");
        Object rememberedValue8 = composer4.rememberedValue();
        if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = new Function0() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
            composer4.updateRememberedValue(rememberedValue8);
        }
        ComposerKt.sourceInformationMarkerEnd(composer4);
        Modifier m295clickableO2vRcR0$default2 = ClickableKt.m295clickableO2vRcR0$default(fillMaxWidth$default, null, null, false, null, null, (Function0) rememberedValue8, 28, null);
        Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
        ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer4, 48);
        ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
        CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer4, m295clickableO2vRcR0$default2);
        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!(composer4.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer4.startReusableNode();
        if (composer4.getInserting()) {
            composer4.createNode(constructor2);
        } else {
            composer4.useNode();
        }
        Composer m4009constructorimpl2 = Updater.m4009constructorimpl(composer4);
        Updater.m4017setimpl(m4009constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer4, 1053176906, "C318@11862L5920,435@17856L933,458@18807L29,482@19820L8162,636@28050L851,658@28984L2330,710@31398L6917,850@38392L1394,880@39838L237:CardKeyDialog.kt#5tn54d");
        Modifier m850height3ABfNKs = SizeKt.m850height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(152.0f));
        Alignment center2 = Alignment.INSTANCE.getCenter();
        ComposerKt.sourceInformationMarkerStart(composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
        ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
        CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
        Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer4, m850height3ABfNKs);
        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!(composer4.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer4.startReusableNode();
        if (composer4.getInserting()) {
            composer4.createNode(constructor3);
        } else {
            composer4.useNode();
        }
        Composer m4009constructorimpl3 = Updater.m4009constructorimpl(composer4);
        Updater.m4017setimpl(m4009constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer4, -1855121322, "C328@12270L1307,325@12129L1470,355@13782L219,360@14047L804,352@13648L1225,380@15060L1243,377@14924L1401:CardKeyDialog.kt#5tn54d");
        Modifier matchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(composer4, 355799557, "CC(remember):CardKeyDialog.kt#9igjgp");
        boolean changed4 = composer4.changed(state2);
        Object rememberedValue9 = composer4.rememberedValue();
        if (changed4 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
            rememberedValue9 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$44$lambda$36$lambda$35(State.this, (ContentDrawScope) obj5);
                }
            };
            composer4.updateRememberedValue(rememberedValue9);
        }
        ComposerKt.sourceInformationMarkerEnd(composer4);
        BoxKt.Box(DrawModifierKt.drawWithContent(matchParentSize, (Function1) rememberedValue9), composer4, 0);
        Modifier m864size3ABfNKs = SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(124.0f));
        ComposerKt.sourceInformationMarkerStart(composer4, 355846853, "CC(remember):CardKeyDialog.kt#9igjgp");
        boolean changed5 = composer4.changed(state2);
        Object rememberedValue10 = composer4.rememberedValue();
        if (changed5 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
            rememberedValue10 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$44$lambda$38$lambda$37(State.this, (GraphicsLayerScope) obj5);
                }
            };
            composer4.updateRememberedValue(rememberedValue10);
        }
        ComposerKt.sourceInformationMarkerEnd(composer4);
        Modifier graphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(m864size3ABfNKs, (Function1) rememberedValue10);
        ComposerKt.sourceInformationMarkerStart(composer4, 355855918, "CC(remember):CardKeyDialog.kt#9igjgp");
        Object rememberedValue11 = composer4.rememberedValue();
        if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
            rememberedValue11 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$44$lambda$40$lambda$39((ContentDrawScope) obj5);
                }
            };
            composer4.updateRememberedValue(rememberedValue11);
        }
        ComposerKt.sourceInformationMarkerEnd(composer4);
        BoxKt.Box(DrawModifierKt.drawWithContent(graphicsLayer2, (Function1) rememberedValue11), composer4, 0);
        Modifier m864size3ABfNKs2 = SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(104.0f));
        ComposerKt.sourceInformationMarkerStart(composer4, 355888773, "CC(remember):CardKeyDialog.kt#9igjgp");
        boolean changed6 = composer4.changed(state3);
        Object rememberedValue12 = composer4.rememberedValue();
        if (changed6 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
            rememberedValue12 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$44$lambda$43$lambda$42(State.this, (ContentDrawScope) obj5);
                }
            };
            composer4.updateRememberedValue(rememberedValue12);
        }
        ComposerKt.sourceInformationMarkerEnd(composer4);
        BoxKt.Box(DrawModifierKt.drawWithContent(m864size3ABfNKs2, (Function1) rememberedValue12), composer4, 0);
        if (avatarFrameStyle == AvatarFrameStyle.NONE) {
            composer4.startReplaceGroup(-1851004337);
            ComposerKt.sourceInformation(composer4, "407@16510L39,406@16465L473");
            str2 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
            i4 = -1159599143;
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ball_avatar, composer4, 0), (String) null, BorderKt.m275borderxT4_qwU(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(76.0f)), RoundedCornerShapeKt.getCircleShape()), Dp.m7522constructorimpl(1.5f), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composer4, Painter.$stable | 24624, 104);
            composer4.endReplaceGroup();
            str5 = "CC(remember):CardKeyDialog.kt#9igjgp";
            str3 = "C72@3469L9:Box.kt#2w3rfo";
            str4 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            i5 = 1042775818;
            i6 = 0;
        } else {
            str2 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
            i4 = -1159599143;
            composer4.startReplaceGroup(-1850472966);
            ComposerKt.sourceInformation(composer4, "416@16992L750");
            i5 = 1042775818;
            str3 = "C72@3469L9:Box.kt#2w3rfo";
            str4 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            str5 = "CC(remember):CardKeyDialog.kt#9igjgp";
            i6 = 0;
            AvatarFrameKt.m8328AvatarFrameBoxAON4F6Q(avatarFrameStyle, Dp.m7522constructorimpl(76.0f), null, Dp.m7522constructorimpl(11.0f), false, ComposableSingletons$CardKeyDialogKt.INSTANCE.m8362getLambda$787358066$app(), composer, 199728, 20);
            composer4 = composer;
            composer4.endReplaceGroup();
        }
        ComposerKt.sourceInformationMarkerEnd(composer4);
        ComposerKt.sourceInformationMarkerEnd(composer4);
        composer4.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer4);
        ComposerKt.sourceInformationMarkerEnd(composer4);
        ComposerKt.sourceInformationMarkerEnd(composer4);
        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
        Arrangement.HorizontalOrVertical m688spacedBy0680j_4 = Arrangement.INSTANCE.m688spacedBy0680j_4(Dp.m7522constructorimpl(8.0f));
        ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        Modifier.Companion companion = Modifier.INSTANCE;
        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m688spacedBy0680j_4, centerVertically, composer4, 54);
        ComposerKt.sourceInformationMarkerStart(composer4, i4, str4);
        int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, i6));
        CompositionLocalMap currentCompositionLocalMap4 = composer4.getCurrentCompositionLocalMap();
        Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer4, companion);
        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!(composer4.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer4.startReusableNode();
        if (composer4.getInserting()) {
            composer4.createNode(constructor4);
        } else {
            composer4.useNode();
        }
        Composer m4009constructorimpl4 = Updater.m4009constructorimpl(composer4);
        Updater.m4017setimpl(m4009constructorimpl4, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer4, 1373401856, "C439@18040L545:CardKeyDialog.kt#5tn54d");
        boolean z3 = i6;
        String str17 = str3;
        Composer composer5 = composer4;
        int i9 = i5;
        AppTextKt.m8326BasicTextRWo7tUw("ICQ · 使用中心", null, new TextStyle(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), TextUnitKt.getSp(22), FontWeight.INSTANCE.getBlack(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(1.5d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, new Shadow(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 18.0f, 2, null), (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16768888, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer5, 390, 1018);
        if (avatarFrameStyle != AvatarFrameStyle.NONE) {
            composer5.startReplaceGroup(1374031310);
            ComposerKt.sourceInformation(composer5, "454@18721L28");
            objArr = 1456264949;
            str6 = "C101@5233L9:Row.kt#2w3rfo";
            i7 = i9;
            composer2 = composer5;
            str7 = str17;
            c = '6';
            AvatarFrameKt.AvatarNameplate(avatarFrameStyle, null, false, composer2, 0, 6);
        } else {
            objArr = 1456264949;
            str6 = "C101@5233L9:Row.kt#2w3rfo";
            i7 = i9;
            str7 = str17;
            composer2 = composer5;
            c = '6';
            composer2.startReplaceGroup(1355482522);
        }
        composer2.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        composer2.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(7.0f)), composer2, 6);
        if (z2) {
            composer2.startReplaceGroup(1059275504);
            ComposerKt.sourceInformation(composer2, "462@18927L580");
            i8 = 1;
            obj3 = null;
            Modifier m819paddingVpY3zN4 = PaddingKt.m819paddingVpY3zN4(BorderKt.m275borderxT4_qwU(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, new Capsule(null, 1, null)), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), new Capsule(null, 1, null)), Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, i7, str2);
            MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), z3);
            ComposerKt.sourceInformationMarkerStart(composer2, i4, str4);
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, z3 ? 1 : 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN4);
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
            Updater.m4017setimpl(m4009constructorimpl5, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4017setimpl(m4009constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4013initimpl(m4009constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4015reconcileimpl(m4009constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4017setimpl(m4009constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, str7);
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 162709507, "C469@19298L187:CardKeyDialog.kt#5tn54d");
            str9 = str6;
            str8 = str7;
            AppTextKt.m8326BasicTextRWo7tUw("●  当前授权 · " + str, null, new TextStyle(Gold.INSTANCE.m8422getGold0d7_KjU(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endReplaceGroup();
        } else {
            str8 = str7;
            str9 = str6;
            i8 = 1;
            obj3 = null;
            composer2.startReplaceGroup(1059916336);
            ComposerKt.sourceInformation(composer2, "475@19553L166");
            AppTextKt.m8326BasicTextRWo7tUw("输入卡密 · 即刻解锁全部注入功能", null, new TextStyle(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8442getTextSecondary0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer2, 390, 1018);
            composer2.endReplaceGroup();
        }
        Modifier m264backgroundbw27NRU$default = BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m822paddingqDBjuR0$default(PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i8, obj3), Dp.m7522constructorimpl(22.0f), 0.0f, 2, obj3), 0.0f, Dp.m7522constructorimpl(20.0f), 0.0f, 0.0f, 13, null), GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(20.0f), Dp.m7522constructorimpl(7.0f))), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8437getSurface0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
        float m7522constructorimpl = Dp.m7522constructorimpl(1.0f);
        Brush.Companion companion2 = Brush.INSTANCE;
        int i10 = i8;
        Color[] colorArr = new Color[3];
        colorArr[z3 ? 1 : 0] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, null));
        colorArr[i10] = Color.m4729boximpl(Gold.INSTANCE.m8426getHairline0d7_KjU());
        colorArr[2] = Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8417getBronze0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, null));
        Modifier m277borderziNgDLE = BorderKt.m277borderziNgDLE(m264backgroundbw27NRU$default, m7522constructorimpl, Brush.Companion.m4686horizontalGradient8A3gB4$default(companion2, CollectionsKt.listOf((Object[]) colorArr), 0.0f, 0.0f, 0, 14, (Object) null), GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(20.0f), Dp.m7522constructorimpl(7.0f)));
        ComposerKt.sourceInformationMarkerStart(composer2, i7, str2);
        MeasurePolicy maybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), z3);
        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str4);
        int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, z3 ? 1 : 0));
        CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
        Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer2, m277borderziNgDLE);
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
        Updater.m4017setimpl(m4009constructorimpl6, maybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, str8);
        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer2, 493013101, "C505@20852L823,502@20711L986,521@21718L6246:CardKeyDialog.kt#5tn54d");
        Modifier matchParentSize2 = boxScopeInstance4.matchParentSize(Modifier.INSTANCE);
        String str18 = str5;
        ComposerKt.sourceInformationMarkerStart(composer2, 1817017048, str18);
        boolean changed7 = composer2.changed(state4);
        Object rememberedValue13 = composer2.rememberedValue();
        if (changed7 || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
            rememberedValue13 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$60$lambda$48$lambda$47(State.this, (ContentDrawScope) obj5);
                }
            };
            composer2.updateRememberedValue(rememberedValue13);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        BoxKt.Box(DrawModifierKt.drawWithContent(matchParentSize2, (Function1) rememberedValue13), composer2, z3 ? 1 : 0);
        Modifier m819paddingVpY3zN42 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i10, obj3), Dp.m7522constructorimpl(16.0f), Dp.m7522constructorimpl(13.0f));
        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, z3 ? 1 : 0);
        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str4);
        int hashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, z3 ? 1 : 0));
        CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
        Modifier materializeModifier7 = ComposedModifierKt.materializeModifier(composer2, m819paddingVpY3zN42);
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
        Updater.m4017setimpl(m4009constructorimpl7, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl7, Integer.valueOf(hashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl7, materializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer2, -850034953, "C526@21937L1031,547@22994L29,551@23213L4729,551@23169L4773:CardKeyDialog.kt#5tn54d");
        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        Modifier.Companion companion3 = Modifier.INSTANCE;
        MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, 48);
        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str4);
        int hashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, z3 ? 1 : 0));
        CompositionLocalMap currentCompositionLocalMap8 = composer2.getCurrentCompositionLocalMap();
        Modifier materializeModifier8 = ComposedModifierKt.materializeModifier(composer2, companion3);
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
        Updater.m4017setimpl(m4009constructorimpl8, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl8, Integer.valueOf(hashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl8, materializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str9);
        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer2, 1949603665, "C528@22055L409,535@22493L27,536@22549L393:CardKeyDialog.kt#5tn54d");
        BoxKt.Box(BorderKt.m275borderxT4_qwU(BackgroundKt.background$default(ClipKt.clip(SizeKt.m866sizeVpY3zN4(Modifier.INSTANCE, Dp.m7522constructorimpl(27.0f), Dp.m7522constructorimpl(19.0f)), RoundedCornerShapeKt.m1126RoundedCornerShape0680j_4(Dp.m7522constructorimpl(5.0f))), Gold.INSTANCE.ctaBrush(), null, 0.0f, 6, null), Dp.m7522constructorimpl(0.8f), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1126RoundedCornerShape0680j_4(Dp.m7522constructorimpl(5.0f))), composer2, z3 ? 1 : 0);
        SpacerKt.Spacer(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(9.0f)), composer2, 6);
        Composer composer6 = composer2;
        AppTextKt.m8326BasicTextRWo7tUw("CARD KEY · 卡密", null, new TextStyle(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(2), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer6, 390, 1018);
        ComposerKt.sourceInformationMarkerEnd(composer6);
        ComposerKt.sourceInformationMarkerEnd(composer6);
        composer6.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer6);
        ComposerKt.sourceInformationMarkerEnd(composer6);
        ComposerKt.sourceInformationMarkerEnd(composer6);
        SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(4.0f)), composer6, 6);
        String str19 = str8;
        String str20 = str9;
        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(661935853, true, new Function3() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj5, Object obj6, Object obj7) {
                return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$60$lambda$59$lambda$58(CoroutineScope.this, context, function0, function02, focusRequester, mutableState, mutableState2, mutableState3, mutableState4, (BoxWithConstraintsScope) obj5, (Composer) obj6, ((Integer) obj7).intValue());
            }
        }, composer6, 54), composer6, 3078, 6);
        ComposerKt.sourceInformationMarkerEnd(composer6);
        ComposerKt.sourceInformationMarkerEnd(composer6);
        composer6.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer6);
        ComposerKt.sourceInformationMarkerEnd(composer6);
        ComposerKt.sourceInformationMarkerEnd(composer6);
        ComposerKt.sourceInformationMarkerEnd(composer6);
        ComposerKt.sourceInformationMarkerEnd(composer6);
        composer6.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer6);
        ComposerKt.sourceInformationMarkerEnd(composer6);
        ComposerKt.sourceInformationMarkerEnd(composer6);
        Modifier animateContentSize$default = AnimationModifierKt.animateContentSize$default(PaddingKt.m822paddingqDBjuR0$default(PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(24.0f), 0.0f, 2, null), 0.0f, Dp.m7522constructorimpl(6.0f), 0.0f, Dp.m7522constructorimpl(2.0f), 5, null), AnimationSpecKt.spring$default(0.5f, 200.0f, null, 4, null), null, 2, null);
        Alignment center3 = Alignment.INSTANCE.getCenter();
        ComposerKt.sourceInformationMarkerStart(composer6, 1042775818, str2);
        MeasurePolicy maybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
        ComposerKt.sourceInformationMarkerStart(composer6, -1159599143, str4);
        int hashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer6, 0));
        CompositionLocalMap currentCompositionLocalMap9 = composer6.getCurrentCompositionLocalMap();
        Modifier materializeModifier9 = ComposedModifierKt.materializeModifier(composer6, animateContentSize$default);
        Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!(composer6.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer6.startReusableNode();
        if (composer6.getInserting()) {
            composer6.createNode(constructor9);
        } else {
            composer6.useNode();
        }
        Composer m4009constructorimpl9 = Updater.m4009constructorimpl(composer6);
        Updater.m4017setimpl(m4009constructorimpl9, maybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl9, Integer.valueOf(hashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl9, materializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer6, 1833054614, str19);
        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer6, -1249462832, "C:CardKeyDialog.kt#5tn54d");
        if (CardKeyDialog$lambda$7(mutableState3).length() > 0) {
            composer6.startReplaceGroup(-1249438808);
            ComposerKt.sourceInformation(composer6, "650@28693L168");
            context2 = context;
            str11 = str19;
            str10 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            AppTextKt.m8326BasicTextRWo7tUw(CardKeyDialog$lambda$7(mutableState3), null, new TextStyle(CardKeyDialog$lambda$10(mutableState4), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m7400getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer6, 0, 1018);
            composer3 = composer6;
        } else {
            context2 = context;
            str10 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            composer3 = composer6;
            str11 = str19;
            composer3.startReplaceGroup(-1277884160);
        }
        composer3.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd(composer3);
        ComposerKt.sourceInformationMarkerEnd(composer3);
        composer3.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer3);
        ComposerKt.sourceInformationMarkerEnd(composer3);
        ComposerKt.sourceInformationMarkerEnd(composer3);
        Modifier m822paddingqDBjuR0$default = PaddingKt.m822paddingqDBjuR0$default(PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7522constructorimpl(22.0f), 0.0f, 2, null), 0.0f, Dp.m7522constructorimpl(12.0f), 0.0f, 0.0f, 13, null);
        Alignment center4 = Alignment.INSTANCE.getCenter();
        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, str2);
        MeasurePolicy maybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str4);
        int hashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
        CompositionLocalMap currentCompositionLocalMap10 = composer3.getCurrentCompositionLocalMap();
        Modifier materializeModifier10 = ComposedModifierKt.materializeModifier(composer3, m822paddingqDBjuR0$default);
        Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!(composer3.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer3.startReusableNode();
        if (composer3.getInserting()) {
            composer3.createNode(constructor10);
        } else {
            composer3.useNode();
        }
        Composer m4009constructorimpl10 = Updater.m4009constructorimpl(composer3);
        Updater.m4017setimpl(m4009constructorimpl10, maybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl10, Integer.valueOf(hashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl10, materializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, str11);
        BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer3, 1303336113, "C668@29404L185,674@29680L733,665@29265L1170,690@30502L12,695@30777L31,696@30831L465,689@30456L840:CardKeyDialog.kt#5tn54d");
        Modifier matchParentSize3 = boxScopeInstance6.matchParentSize(Modifier.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(composer3, 1843161020, str18);
        boolean changed8 = composer3.changed(state2);
        Object rememberedValue14 = composer3.rememberedValue();
        if (changed8 || rememberedValue14 == Composer.INSTANCE.getEmpty()) {
            rememberedValue14 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$71$lambda$63$lambda$62(State.this, (GraphicsLayerScope) obj5);
                }
            };
            composer3.updateRememberedValue(rememberedValue14);
        }
        ComposerKt.sourceInformationMarkerEnd(composer3);
        Modifier clip = ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(matchParentSize3, (Function1) rememberedValue14), new Capsule(null, 1, null));
        ComposerKt.sourceInformationMarkerStart(composer3, 1843170400, str18);
        Object rememberedValue15 = composer3.rememberedValue();
        if (rememberedValue15 == Composer.INSTANCE.getEmpty()) {
            rememberedValue15 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$71$lambda$65$lambda$64((ContentDrawScope) obj5);
                }
            };
            composer3.updateRememberedValue(rememberedValue15);
        }
        ComposerKt.sourceInformationMarkerEnd(composer3);
        BoxKt.Box(DrawModifierKt.drawWithContent(clip, (Function1) rememberedValue15), composer3, 0);
        ComposerKt.sourceInformationMarkerStart(composer3, 1843195983, str18);
        boolean changedInstance = composer3.changedInstance(coroutineScope) | composer3.changedInstance(context2) | composer3.changed(function0) | composer3.changed(function02);
        Object rememberedValue16 = composer3.rememberedValue();
        if (changedInstance || rememberedValue16 == Composer.INSTANCE.getEmpty()) {
            str12 = str4;
            str13 = str10;
            str14 = str11;
            str15 = str18;
            str16 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            obj4 = null;
            f3 = 0.0f;
            Function0 function05 = new Function0() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$71$lambda$67$lambda$66(CoroutineScope.this, mutableState2, mutableState, mutableState3, mutableState4, context2, function0, function02);
                }
            };
            context3 = context2;
            composer3.updateRememberedValue(function05);
            rememberedValue16 = function05;
        } else {
            str12 = str4;
            str13 = str10;
            str14 = str11;
            str15 = str18;
            context3 = context2;
            str16 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            obj4 = null;
            f3 = 0.0f;
        }
        Function0 function06 = (Function0) rememberedValue16;
        ComposerKt.sourceInformationMarkerEnd(composer3);
        Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f3, 1, obj4);
        float m7522constructorimpl2 = Dp.m7522constructorimpl(54.0f);
        List listOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Gold.INSTANCE.m8423getGoldBright0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8422getGold0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8417getBronze0d7_KjU())});
        String str21 = str15;
        ComposerKt.sourceInformationMarkerStart(composer3, 1843204802, str21);
        Object rememberedValue17 = composer3.rememberedValue();
        if (rememberedValue17 == Composer.INSTANCE.getEmpty()) {
            rememberedValue17 = new Function0() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Shape m8337leafGlassShapeYgX7TsA;
                    m8337leafGlassShapeYgX7TsA = GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(22.0f), Dp.m7522constructorimpl(8.0f));
                    return m8337leafGlassShapeYgX7TsA;
                }
            };
            composer3.updateRememberedValue(rememberedValue17);
        }
        ComposerKt.sourceInformationMarkerEnd(composer3);
        Composer composer7 = composer3;
        GlassDeckKt.m8335HeroButtonb7W0Lw(function06, backdrop, fillMaxWidth$default2, m7522constructorimpl2, listOf, (Function0) rememberedValue17, ComposableLambdaKt.rememberComposableLambda(1341535594, true, new Function3() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj5, Object obj6, Object obj7) {
                return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$71$lambda$70(z2, mutableState2, (RowScope) obj5, (Composer) obj6, ((Integer) obj7).intValue());
            }
        }, composer3, 54), composer7, 1797504, 0);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        composer7.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        Modifier m822paddingqDBjuR0$default2 = PaddingKt.m822paddingqDBjuR0$default(PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f3, 1, obj4), Dp.m7522constructorimpl(22.0f), f3, 2, obj4), 0.0f, Dp.m7522constructorimpl(14.0f), 0.0f, 0.0f, 13, null);
        ComposerKt.sourceInformationMarkerStart(composer7, 1042775818, str2);
        MeasurePolicy maybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
        String str22 = str12;
        ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, str22);
        int hashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
        CompositionLocalMap currentCompositionLocalMap11 = composer7.getCurrentCompositionLocalMap();
        Modifier materializeModifier11 = ComposedModifierKt.materializeModifier(composer7, m822paddingqDBjuR0$default2);
        Function0<ComposeUiNode> constructor11 = ComposeUiNode.INSTANCE.getConstructor();
        String str23 = str16;
        ComposerKt.sourceInformationMarkerStart(composer7, -553112988, str23);
        if (!(composer7.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer7.startReusableNode();
        if (composer7.getInserting()) {
            composer7.createNode(constructor11);
        } else {
            composer7.useNode();
        }
        Composer m4009constructorimpl11 = Updater.m4009constructorimpl(composer7);
        Updater.m4017setimpl(m4009constructorimpl11, maybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl11, Integer.valueOf(hashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl11, materializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
        String str24 = str14;
        ComposerKt.sourceInformationMarkerStart(composer7, 1833054614, str24);
        BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer7, -438713012, "C720@31793L187,726@32089L658,717@31654L1115,765@34064L79,767@34225L47,740@32790L5507:CardKeyDialog.kt#5tn54d");
        Modifier matchParentSize4 = boxScopeInstance7.matchParentSize(Modifier.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(composer7, -291248705, str21);
        boolean changed9 = composer7.changed(state2);
        Object rememberedValue18 = composer7.rememberedValue();
        if (changed9 || rememberedValue18 == Composer.INSTANCE.getEmpty()) {
            rememberedValue18 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$86$lambda$73$lambda$72(State.this, (GraphicsLayerScope) obj5);
                }
            };
            composer7.updateRememberedValue(rememberedValue18);
        }
        ComposerKt.sourceInformationMarkerEnd(composer7);
        Modifier clip2 = ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(matchParentSize4, (Function1) rememberedValue18), GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(24.0f), Dp.m7522constructorimpl(9.0f)));
        ComposerKt.sourceInformationMarkerStart(composer7, -291238762, str21);
        Object rememberedValue19 = composer7.rememberedValue();
        if (rememberedValue19 == Composer.INSTANCE.getEmpty()) {
            rememberedValue19 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$86$lambda$75$lambda$74((ContentDrawScope) obj5);
                }
            };
            composer7.updateRememberedValue(rememberedValue19);
        }
        ComposerKt.sourceInformationMarkerEnd(composer7);
        BoxKt.Box(DrawModifierKt.drawWithContent(clip2, (Function1) rememberedValue19), composer7, 0);
        Modifier m277borderziNgDLE2 = BorderKt.m277borderziNgDLE(BackgroundKt.background$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f3, 1, null), GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(20.0f), Dp.m7522constructorimpl(7.0f))), Brush.Companion.m4694verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8417getBronze0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8437getSurface0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m7522constructorimpl(1.2f), Brush.Companion.m4686horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8423getGoldBright0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8423getGoldBright0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null))}), 0.0f, 0.0f, 0, 14, (Object) null), GlassDeckKt.m8337leafGlassShapeYgX7TsA(Dp.m7522constructorimpl(20.0f), Dp.m7522constructorimpl(7.0f)));
        ComposerKt.sourceInformationMarkerStart(composer7, -291176141, str21);
        Object rememberedValue20 = composer7.rememberedValue();
        if (rememberedValue20 == Composer.INSTANCE.getEmpty()) {
            rememberedValue20 = InteractionSourceKt.MutableInteractionSource();
            composer7.updateRememberedValue(rememberedValue20);
        }
        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) rememberedValue20;
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerStart(composer7, -291171021, str21);
        boolean changedInstance2 = composer7.changedInstance(context3);
        Object rememberedValue21 = composer7.rememberedValue();
        if (changedInstance2 || rememberedValue21 == Composer.INSTANCE.getEmpty()) {
            rememberedValue21 = new Function0() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$86$lambda$78$lambda$77(context3);
                }
            };
            composer7.updateRememberedValue(rememberedValue21);
        }
        ComposerKt.sourceInformationMarkerEnd(composer7);
        Modifier m295clickableO2vRcR0$default3 = ClickableKt.m295clickableO2vRcR0$default(m277borderziNgDLE2, mutableInteractionSource, null, false, null, null, (Function0) rememberedValue21, 28, null);
        ComposerKt.sourceInformationMarkerStart(composer7, 1042775818, str2);
        MeasurePolicy maybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, str22);
        int hashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
        CompositionLocalMap currentCompositionLocalMap12 = composer7.getCurrentCompositionLocalMap();
        Modifier materializeModifier12 = ComposedModifierKt.materializeModifier(composer7, m295clickableO2vRcR0$default3);
        Function0<ComposeUiNode> constructor12 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer7, -553112988, str23);
        if (!(composer7.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer7.startReusableNode();
        if (composer7.getInserting()) {
            composer7.createNode(constructor12);
        } else {
            composer7.useNode();
        }
        Composer m4009constructorimpl12 = Updater.m4009constructorimpl(composer7);
        Updater.m4017setimpl(m4009constructorimpl12, maybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl12, Integer.valueOf(hashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl12, materializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer7, 1833054614, str24);
        BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer7, 1836417010, "C773@34508L879,770@34355L1058,790@35439L2124,833@37623L652:CardKeyDialog.kt#5tn54d");
        Modifier matchParentSize5 = boxScopeInstance8.matchParentSize(Modifier.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(composer7, -1326232208, str21);
        boolean changed10 = composer7.changed(state4);
        Object rememberedValue22 = composer7.rememberedValue();
        if (changed10 || rememberedValue22 == Composer.INSTANCE.getEmpty()) {
            rememberedValue22 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$86$lambda$85$lambda$80$lambda$79(State.this, (ContentDrawScope) obj5);
                }
            };
            composer7.updateRememberedValue(rememberedValue22);
        }
        ComposerKt.sourceInformationMarkerEnd(composer7);
        BoxKt.Box(DrawModifierKt.drawWithContent(matchParentSize5, (Function1) rememberedValue22), composer7, 0);
        Modifier m819paddingVpY3zN43 = PaddingKt.m819paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f3, 1, null), Dp.m7522constructorimpl(15.0f), Dp.m7522constructorimpl(14.0f));
        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
        String str25 = str13;
        ComposerKt.sourceInformationMarkerStart(composer7, 844473419, str25);
        MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composer7, 48);
        ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, str22);
        int hashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
        CompositionLocalMap currentCompositionLocalMap13 = composer7.getCurrentCompositionLocalMap();
        Modifier materializeModifier13 = ComposedModifierKt.materializeModifier(composer7, m819paddingVpY3zN43);
        Function0<ComposeUiNode> constructor13 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer7, -553112988, str23);
        if (!(composer7.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer7.startReusableNode();
        if (composer7.getInserting()) {
            composer7.createNode(constructor13);
        } else {
            composer7.useNode();
        }
        Composer m4009constructorimpl13 = Updater.m4009constructorimpl(composer7);
        Updater.m4017setimpl(m4009constructorimpl13, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl13, Integer.valueOf(hashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl13, materializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer7, 1456264949, str20);
        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer7, -242360220, "C796@35751L1035,817@36851L686:CardKeyDialog.kt#5tn54d");
        Modifier weight$default = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
        ComposerKt.sourceInformationMarkerStart(composer7, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer7, 0);
        ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, str22);
        int hashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
        CompositionLocalMap currentCompositionLocalMap14 = composer7.getCurrentCompositionLocalMap();
        Modifier materializeModifier14 = ComposedModifierKt.materializeModifier(composer7, weight$default);
        Function0<ComposeUiNode> constructor14 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer7, -553112988, str23);
        if (!(composer7.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer7.startReusableNode();
        if (composer7.getInserting()) {
            composer7.createNode(constructor14);
        } else {
            composer7.useNode();
        }
        Composer m4009constructorimpl14 = Updater.m4009constructorimpl(composer7);
        Updater.m4017setimpl(m4009constructorimpl14, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl14, Integer.valueOf(hashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl14, materializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer7, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer7, 891372057, "C797@35813L528,807@36374L29,808@36436L320:CardKeyDialog.kt#5tn54d");
        String str26 = str2;
        AppTextKt.m8326BasicTextRWo7tUw("立即购买卡密", null, new TextStyle(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), TextUnitKt.getSp(17), FontWeight.INSTANCE.getBlack(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(1), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, new Shadow(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 12.0f, 2, null), (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16768888, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer7, 390, 1018);
        SpacerKt.Spacer(SizeKt.m850height3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(4.0f)), composer7, 6);
        AppTextKt.m8326BasicTextRWo7tUw("自助下单 · 秒速发卡 · 全天可买", null, new TextStyle(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8442getTextSecondary0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer7, 390, 1018);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        composer7.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        Modifier m275borderxT4_qwU = BorderKt.m275borderxT4_qwU(BackgroundKt.background$default(ClipKt.clip(SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(36.0f)), RoundedCornerShapeKt.getCircleShape()), Gold.INSTANCE.ctaBrush(), null, 0.0f, 6, null), Dp.m7522constructorimpl(1.0f), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape());
        Alignment center5 = Alignment.INSTANCE.getCenter();
        ComposerKt.sourceInformationMarkerStart(composer7, 1042775818, str26);
        MeasurePolicy maybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(center5, false);
        ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, str22);
        int hashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
        CompositionLocalMap currentCompositionLocalMap15 = composer7.getCurrentCompositionLocalMap();
        Modifier materializeModifier15 = ComposedModifierKt.materializeModifier(composer7, m275borderxT4_qwU);
        Function0<ComposeUiNode> constructor15 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer7, -553112988, str23);
        if (!(composer7.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer7.startReusableNode();
        if (composer7.getInserting()) {
            composer7.createNode(constructor15);
        } else {
            composer7.useNode();
        }
        Composer m4009constructorimpl15 = Updater.m4009constructorimpl(composer7);
        Updater.m4017setimpl(m4009constructorimpl15, maybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl15, Integer.valueOf(hashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl15, materializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer7, 1833054614, str24);
        BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer7, 1538944470, "C825@37313L194:CardKeyDialog.kt#5tn54d");
        AppTextKt.m8326BasicTextRWo7tUw("›", null, new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(24), FontWeight.INSTANCE.getBlack(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer7, 390, 1018);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        composer7.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        composer7.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        Modifier m819paddingVpY3zN44 = PaddingKt.m819paddingVpY3zN4(BackgroundKt.m264backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m822paddingqDBjuR0$default(boxScopeInstance8.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), 0.0f, Dp.m7522constructorimpl(9.0f), Dp.m7522constructorimpl(12.0f), 0.0f, 9, null), new Capsule(null, 1, null)), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8423getGoldBright0d7_KjU(), 0.92f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m7522constructorimpl(8.0f), Dp.m7522constructorimpl(2.5f));
        ComposerKt.sourceInformationMarkerStart(composer7, 1042775818, str26);
        MeasurePolicy maybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, str22);
        int hashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
        CompositionLocalMap currentCompositionLocalMap16 = composer7.getCurrentCompositionLocalMap();
        Modifier materializeModifier16 = ComposedModifierKt.materializeModifier(composer7, m819paddingVpY3zN44);
        Function0<ComposeUiNode> constructor16 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer7, -553112988, str23);
        if (!(composer7.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer7.startReusableNode();
        if (composer7.getInserting()) {
            composer7.createNode(constructor16);
        } else {
            composer7.useNode();
        }
        Composer m4009constructorimpl16 = Updater.m4009constructorimpl(composer7);
        Updater.m4017setimpl(m4009constructorimpl16, maybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl16, Integer.valueOf(hashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl16, materializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer7, 1833054614, str24);
        BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer7, 544359052, "C841@38064L185:CardKeyDialog.kt#5tn54d");
        AppTextKt.m8326BasicTextRWo7tUw("🔥 热销", null, new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(9), FontWeight.INSTANCE.getBlack(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer7, 390, 1018);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        composer7.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        composer7.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        composer7.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        Modifier m822paddingqDBjuR0$default3 = PaddingKt.m822paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(14.0f), 0.0f, Dp.m7522constructorimpl(16.0f), 5, null);
        Arrangement.HorizontalOrVertical center6 = Arrangement.INSTANCE.getCenter();
        Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
        ComposerKt.sourceInformationMarkerStart(composer7, 844473419, str25);
        MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(center6, centerVertically4, composer7, 54);
        ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, str22);
        int hashCode17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
        CompositionLocalMap currentCompositionLocalMap17 = composer7.getCurrentCompositionLocalMap();
        Modifier materializeModifier17 = ComposedModifierKt.materializeModifier(composer7, m822paddingqDBjuR0$default3);
        Function0<ComposeUiNode> constructor17 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer7, -553112988, str23);
        if (!(composer7.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer7.startReusableNode();
        if (composer7.getInserting()) {
            composer7.createNode(constructor17);
        } else {
            composer7.useNode();
        }
        Composer m4009constructorimpl17 = Updater.m4009constructorimpl(composer7);
        Updater.m4017setimpl(m4009constructorimpl17, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4017setimpl(m4009constructorimpl17, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m4013initimpl(m4009constructorimpl17, Integer.valueOf(hashCode17), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m4015reconcileimpl(m4009constructorimpl17, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m4017setimpl(m4009constructorimpl17, materializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer7, 1456264949, str20);
        RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer7, -1968800541, "C862@39007L79,864@39168L49,857@38711L601,867@39333L208,872@39562L206:CardKeyDialog.kt#5tn54d");
        TextStyle textStyle = new TextStyle(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8443getWarning0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null);
        Modifier.Companion companion4 = Modifier.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer7, -1171879858, str21);
        Object rememberedValue23 = composer7.rememberedValue();
        if (rememberedValue23 == Composer.INSTANCE.getEmpty()) {
            rememberedValue23 = InteractionSourceKt.MutableInteractionSource();
            composer7.updateRememberedValue(rememberedValue23);
        }
        MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) rememberedValue23;
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerStart(composer7, -1171874736, str21);
        boolean changedInstance3 = composer7.changedInstance(context);
        Object rememberedValue24 = composer7.rememberedValue();
        if (changedInstance3 || rememberedValue24 == Composer.INSTANCE.getEmpty()) {
            rememberedValue24 = new Function0() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$90$lambda$89$lambda$88(context);
                }
            };
            composer7.updateRememberedValue(rememberedValue24);
        }
        ComposerKt.sourceInformationMarkerEnd(composer7);
        AppTextKt.m8326BasicTextRWo7tUw("解绑卡密", PaddingKt.m819paddingVpY3zN4(ClickableKt.m295clickableO2vRcR0$default(companion4, mutableInteractionSource2, null, false, null, null, (Function0) rememberedValue24, 28, null), Dp.m7522constructorimpl(8.0f), Dp.m7522constructorimpl(4.0f)), textStyle, null, 0, false, 0, 0, null, null, composer7, 390, 1016);
        BoxKt.Box(BackgroundKt.m264backgroundbw27NRU$default(SizeKt.m866sizeVpY3zN4(Modifier.INSTANCE, Dp.m7522constructorimpl(1.0f), Dp.m7522constructorimpl(10.0f)), Color.m4738copywmQWz5c$default(j, 0.18f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composer7, 6);
        AppTextKt.m8326BasicTextRWo7tUw("  一卡一码 · 换绑自由", PaddingKt.m822paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7522constructorimpl(10.0f), 0.0f, 0.0f, 0.0f, 14, null), new TextStyle(Gold.INSTANCE.m8439getTextMuted0d7_KjU(), TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer7, 438, 1016);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        composer7.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        BoxKt.Box(BackgroundKt.background$default(SizeKt.m850height3ABfNKs(PaddingKt.m822paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m7522constructorimpl(14.0f), 7, null), Dp.m7522constructorimpl(0.5f)), m4686horizontalGradient8A3gB4$default, null, 0.0f, 6, null), composer7, 6);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        composer7.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        composer7.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        ComposerKt.sourceInformationMarkerEnd(composer7);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$20$lambda$19(long j, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        ContentDrawScope contentDrawScope = drawWithContent;
        DrawScope.m5307drawRectnJ9OG0$default(contentDrawScope, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        Brush.Companion companion = Brush.INSTANCE;
        List listOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())});
        float intBitsToFloat = Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32)) * 0.5f;
        DrawScope.m5306drawRectAsUm42w$default(contentDrawScope, Brush.Companion.m4690radialGradientP_VxKs$default(companion, listOf, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() & 4294967295L)) * 0.42f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), 0.95f * Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32)), 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$24$lambda$23(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(CardKeyDialog$lambda$15(state));
        graphicsLayer.setScaleY(CardKeyDialog$lambda$15(state));
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$32$lambda$31(long j, DrawScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        DrawScope.m5307drawRectnJ9OG0$default(drawBackdrop, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$44$lambda$36$lambda$35(State state, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        float sin = ((float) Math.sin(CardKeyDialog$lambda$16(state) * 3.141592653589793d)) * drawWithContent.mo405toPx0680j_4(Dp.m7522constructorimpl(14.0f));
        ContentDrawScope contentDrawScope = drawWithContent;
        DrawScope.m5293drawCircleV9BoPsw$default(contentDrawScope, Brush.Companion.m4690radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), (CardKeyDialog$lambda$16(state) * 0.1f) + 0.22f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8420getGlowGold0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), Offset.m4486constructorimpl((Float.floatToRawIntBits((Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32)) * 0.5f) + sin) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() & 4294967295L)) * 0.55f) & 4294967295L)), 0.62f * Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32)), 0, 8, (Object) null), 0.0f, 0L, 0.0f, null, null, 0, 126, null);
        DrawScope.m5293drawCircleV9BoPsw$default(contentDrawScope, Brush.Companion.m4690radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8417getBronze0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32)) * 0.84f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() & 4294967295L)) * 0.14f) & 4294967295L)), 0.42f * Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32)), 0, 8, (Object) null), 0.0f, 0L, 0.0f, null, null, 0, 126, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$44$lambda$38$lambda$37(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha((CardKeyDialog$lambda$16(state) * 0.42f) + 0.32f);
        graphicsLayer.setScaleX((CardKeyDialog$lambda$16(state) * 0.12f) + 0.92f);
        graphicsLayer.setScaleY((CardKeyDialog$lambda$16(state) * 0.12f) + 0.92f);
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$44$lambda$40$lambda$39(ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        Brush.Companion companion = Brush.INSTANCE;
        List listOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())});
        float intBitsToFloat = Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32)) / 2.0f;
        DrawScope.m5293drawCircleV9BoPsw$default(drawWithContent, Brush.Companion.m4690radialGradientP_VxKs$default(companion, listOf, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), Size.m4562getMinDimensionimpl(drawWithContent.mo5313getSizeNHjbRc()) / 2.0f, 0, 8, (Object) null), Size.m4562getMinDimensionimpl(drawWithContent.mo5313getSizeNHjbRc()) / 2.0f, 0L, 0.0f, null, null, 0, 124, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$44$lambda$43$lambda$42(State state, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        ContentDrawScope contentDrawScope = drawWithContent;
        float CardKeyDialog$lambda$18 = CardKeyDialog$lambda$18(state);
        long mo5312getCenterF1C5BW0 = contentDrawScope.mo5312getCenterF1C5BW0();
        DrawContext drawContext = contentDrawScope.getDrawContext();
        long mo5234getSizeNHjbRc = drawContext.mo5234getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo5240rotateUv8p0NA(CardKeyDialog$lambda$18, mo5312getCenterF1C5BW0);
            DrawScope.m5293drawCircleV9BoPsw$default(contentDrawScope, Brush.Companion.m4692sweepGradientUv8p0NA$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8423getGoldBright0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8422getGold0d7_KjU()), Color.m4729boximpl(Gold.INSTANCE.m8417getBronze0d7_KjU()), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())}), 0L, 2, (Object) null), (Size.m4562getMinDimensionimpl(contentDrawScope.mo5313getSizeNHjbRc()) / 2.0f) - contentDrawScope.mo405toPx0680j_4(Dp.m7522constructorimpl(3.0f)), 0L, 0.0f, new Stroke(contentDrawScope.mo405toPx0680j_4(Dp.m7522constructorimpl(3.0f)), 0.0f, StrokeCap.INSTANCE.m5114getRoundKaPHkGw(), 0, null, 26, null), null, 0, 108, null);
            drawContext.getCanvas().restore();
            drawContext.mo5235setSizeuvyYCjk(mo5234getSizeNHjbRc);
            DrawScope.m5294drawCircleVaOC9Bg$default(contentDrawScope, Gold.INSTANCE.m8428getHairlineStrong0d7_KjU(), (Size.m4562getMinDimensionimpl(drawWithContent.mo5313getSizeNHjbRc()) / 2.0f) - drawWithContent.mo405toPx0680j_4(Dp.m7522constructorimpl(9.0f)), 0L, 0.0f, new Stroke(drawWithContent.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
            drawWithContent.drawContent();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            drawContext.getCanvas().restore();
            drawContext.mo5235setSizeuvyYCjk(mo5234getSizeNHjbRc);
            throw th;
        }
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$60$lambda$48$lambda$47(State state, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        float CardKeyDialog$lambda$17 = (CardKeyDialog$lambda$17(state) * (Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32)) + drawWithContent.mo405toPx0680j_4(Dp.m7522constructorimpl(260.0f)))) - drawWithContent.mo405toPx0680j_4(Dp.m7522constructorimpl(130.0f));
        Brush.Companion companion = Brush.INSTANCE;
        List listOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), 0.13f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())});
        long m4486constructorimpl = Offset.m4486constructorimpl((Float.floatToRawIntBits(CardKeyDialog$lambda$17 - drawWithContent.mo405toPx0680j_4(Dp.m7522constructorimpl(100.0f))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L));
        float f = CardKeyDialog$lambda$17 + drawWithContent.mo405toPx0680j_4(Dp.m7522constructorimpl(100.0f));
        DrawScope.m5306drawRectAsUm42w$default(drawWithContent, Brush.Companion.m4688linearGradientmHitzGk$default(companion, listOf, m4486constructorimpl, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)), 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$60$lambda$59$lambda$58(final CoroutineScope coroutineScope, final Context context, final Function0 function0, final Function0 function02, FocusRequester focusRequester, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C552@23262L22,553@23340L7,554@23419L7,562@23923L1219,617@27118L12,619@27225L421,587@25346L170,591@25564L728,585@25238L2678:CardKeyDialog.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(661935853, i2, -1, "com.icq.wd.ui.screens.CardKeyDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardKeyDialog.kt:552)");
            }
            TextMeasurer rememberTextMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(0, composer, 0, 1);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Density density = (Density) consume;
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = composer.consume(localLayoutDirection);
            ComposerKt.sourceInformationMarkerEnd(composer);
            LayoutDirection layoutDirection = (LayoutDirection) consume2;
            int roundToInt = MathKt.roundToInt(density.mo405toPx0680j_4(((Dp) RangesKt.coerceAtLeast(Dp.m7520boximpl(Dp.m7522constructorimpl(BoxWithConstraints.mo714getMaxWidthD9Ej5fM() - Dp.m7522constructorimpl(34.0f))), Dp.m7520boximpl(Dp.m7522constructorimpl(60.0f)))).m7536unboximpl()));
            String CardKeyDialog$lambda$1 = CardKeyDialog$lambda$1(mutableState);
            if (CardKeyDialog$lambda$1.length() == 0) {
                CardKeyDialog$lambda$1 = "XXXX-XXXX-XXXX-XXXX";
            }
            String str = CardKeyDialog$lambda$1;
            float fontScale = density.getFontScale();
            ComposerKt.sourceInformationMarkerStart(composer, 465218864, "CC(remember):CardKeyDialog.kt#9igjgp");
            boolean changed = composer.changed(fontScale) | composer.changed(str) | composer.changed(roundToInt) | composer.changed(layoutDirection.ordinal()) | composer.changed(rememberTextMeasurer);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                float f = 17.0f;
                while (f > 6.0f) {
                    int i3 = roundToInt;
                    String str2 = str;
                    Density density2 = density;
                    if (!TextMeasurer.m6943measurewNUYSr0$default(rememberTextMeasurer, str2, new TextStyle(0L, TextUnitKt.getSp(f), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(f * 0.17f), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777081, (DefaultConstructorMarker) null), 0, false, 1, ConstraintsKt.Constraints$default(0, roundToInt, 0, 0, 13, null), layoutDirection, density2, null, false, 772, null).getDidOverflowWidth()) {
                        break;
                    }
                    f -= 0.5f;
                    roundToInt = i3;
                    str = str2;
                    density = density2;
                }
                rememberedValue = Float.valueOf(f);
                composer.updateRememberedValue(rememberedValue);
            }
            final float floatValue = ((Number) rememberedValue).floatValue();
            ComposerKt.sourceInformationMarkerEnd(composer);
            final long sp = TextUnitKt.getSp(0.17f * floatValue);
            String CardKeyDialog$lambda$12 = CardKeyDialog$lambda$1(mutableState);
            TextStyle textStyle = new TextStyle(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), TextUnitKt.getSp(floatValue), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, sp, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m7400getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744312, (DefaultConstructorMarker) null);
            KeyboardOptions keyboardOptions = new KeyboardOptions(KeyboardCapitalization.INSTANCE.m7183getCharactersIUNYP9k(), (Boolean) null, 0, ImeAction.INSTANCE.m7152getDoneeUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 118, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart(composer, 465319897, "CC(remember):CardKeyDialog.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(context) | composer.changed(function0) | composer.changed(function02);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$60$lambda$59$lambda$58$lambda$54$lambda$53(CoroutineScope.this, mutableState2, mutableState, mutableState3, mutableState4, context, function0, function02, (KeyboardActionScope) obj2);
                    }
                };
                composer.updateRememberedValue(obj);
                rememberedValue2 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            KeyboardActions keyboardActions = new KeyboardActions((Function1) rememberedValue2, null, null, null, null, null, 62, null);
            TextFieldColors m2694colors0hiis_0 = TextFieldDefaults.INSTANCE.m2694colors0hiis_0(0L, 0L, 0L, 0L, Color.INSTANCE.m4774getTransparent0d7_KjU(), Color.INSTANCE.m4774getTransparent0d7_KjU(), 0L, 0L, Gold.INSTANCE.m8422getGold0d7_KjU(), 0L, null, Color.INSTANCE.m4774getTransparent0d7_KjU(), Color.INSTANCE.m4774getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 100884480, 432, 0, 0, 3072, 2147477199, 4095);
            RoundedCornerShape m1126RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1126RoundedCornerShape0680j_4(Dp.m7522constructorimpl(12.0f));
            Modifier focusRequester2 = FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), focusRequester);
            ComposerKt.sourceInformationMarkerStart(composer, 465263351, "CC(remember):CardKeyDialog.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$60$lambda$59$lambda$58$lambda$56$lambda$55(MutableState.this, mutableState3, (String) obj2);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.TextField(CardKeyDialog$lambda$12, (Function1<? super String, Unit>) rememberedValue3, focusRequester2, false, false, textStyle, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1549474408, true, new Function2() { // from class: com.icq.wd.ui.screens.CardKeyDialogKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return CardKeyDialogKt.CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$60$lambda$59$lambda$58$lambda$57(floatValue, sp, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, (Shape) m1126RoundedCornerShape0680j_4, m2694colors0hiis_0, composer, 12582960, 12779520, 0, 1867608);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$60$lambda$59$lambda$58$lambda$56$lambda$55(MutableState mutableState, MutableState mutableState2, String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        mutableState.setValue(LicenseManager.INSTANCE.formatAsTyped(raw));
        mutableState2.setValue("");
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$60$lambda$59$lambda$58$lambda$57(float f, long j, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C592@25602L656:CardKeyDialog.kt#5tn54d");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1549474408, i, -1, "com.icq.wd.ui.screens.CardKeyDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardKeyDialog.kt:592)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("XXXX-XXXX-XXXX-XXXX", SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), new TextStyle(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), 0.26f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(f), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, j, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m7400getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744312, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 54, 1016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$60$lambda$59$lambda$58$lambda$54$lambda$53(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, Context context, Function0 function0, Function0 function02, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        CardKeyDialog$submit(coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, context, function0, function02);
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$71$lambda$63$lambda$62(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha((CardKeyDialog$lambda$16(state) * 0.4f) + 0.4f);
        graphicsLayer.setScaleX(1.0f);
        graphicsLayer.setScaleY(1.5f);
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$71$lambda$65$lambda$64(ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        Brush.Companion companion = Brush.INSTANCE;
        List listOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())});
        float intBitsToFloat = Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32)) / 2.0f;
        DrawScope.m5306drawRectAsUm42w$default(drawWithContent, Brush.Companion.m4690radialGradientP_VxKs$default(companion, listOf, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), Size.m4561getMaxDimensionimpl(drawWithContent.mo5313getSizeNHjbRc()) / 2.0f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$71$lambda$67$lambda$66(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, Context context, Function0 function0, Function0 function02) {
        CardKeyDialog$submit(coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, context, function0, function02);
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$71$lambda$70(boolean z, MutableState mutableState, RowScope HeroButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(HeroButton, "$this$HeroButton");
        ComposerKt.sourceInformation(composer, "C697@30857L417:CardKeyDialog.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1341535594, i, -1, "com.icq.wd.ui.screens.CardKeyDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardKeyDialog.kt:697)");
            }
            AppTextKt.m8326BasicTextRWo7tUw(CardKeyDialog$lambda$4(mutableState) ? "验证中..." : z ? "验证并换卡" : "✦  验证卡密", null, new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getBlack(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(1), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$86$lambda$73$lambda$72(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha((CardKeyDialog$lambda$16(state) * 0.35f) + 0.35f);
        graphicsLayer.setScaleX(1.01f);
        graphicsLayer.setScaleY(1.22f);
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$86$lambda$75$lambda$74(ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        Brush.Companion companion = Brush.INSTANCE;
        List listOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8422getGold0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())});
        float intBitsToFloat = Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32)) / 2.0f;
        DrawScope.m5306drawRectAsUm42w$default(drawWithContent, Brush.Companion.m4690radialGradientP_VxKs$default(companion, listOf, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), Size.m4561getMaxDimensionimpl(drawWithContent.mo5313getSizeNHjbRc()) / 2.0f, 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$86$lambda$78$lambda$77(Context context) {
        CardKeyDialog$openUrl(context, LicenseManager.INSTANCE.getShopUrl(context));
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$86$lambda$85$lambda$80$lambda$79(State state, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        float CardKeyDialog$lambda$17 = (CardKeyDialog$lambda$17(state) * (Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() >> 32)) + drawWithContent.mo405toPx0680j_4(Dp.m7522constructorimpl(300.0f)))) - drawWithContent.mo405toPx0680j_4(Dp.m7522constructorimpl(150.0f));
        Brush.Companion companion = Brush.INSTANCE;
        List listOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU()), Color.m4729boximpl(Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4729boximpl(Color.INSTANCE.m4774getTransparent0d7_KjU())});
        long m4486constructorimpl = Offset.m4486constructorimpl((Float.floatToRawIntBits(CardKeyDialog$lambda$17 - drawWithContent.mo405toPx0680j_4(Dp.m7522constructorimpl(110.0f))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L));
        float f = CardKeyDialog$lambda$17 + drawWithContent.mo405toPx0680j_4(Dp.m7522constructorimpl(110.0f));
        DrawScope.m5306drawRectAsUm42w$default(drawWithContent, Brush.Companion.m4688linearGradientmHitzGk$default(companion, listOf, m4486constructorimpl, Offset.m4486constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.mo5313getSizeNHjbRc() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)), 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$91$lambda$90$lambda$89$lambda$88(Context context) {
        CardKeyDialog$openUrl(context, LicenseManager.INSTANCE.getUnbindUrl(context));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: dialogLeaf-YgX7TsA$default, reason: not valid java name */
    public static /* synthetic */ UnevenRoundedRectangle m8361dialogLeafYgX7TsA$default(float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = Dp.m7522constructorimpl(44.0f);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m7522constructorimpl(14.0f);
        }
        return m8360dialogLeafYgX7TsA(f, f2);
    }

    private static final float CardKeyDialog$lambda$15(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float CardKeyDialog$lambda$16(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float CardKeyDialog$lambda$17(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float CardKeyDialog$lambda$18(State<Float> state) {
        return state.getValue().floatValue();
    }

    static final Unit CardKeyDialog$lambda$93$lambda$92$lambda$28$lambda$27(BackdropEffectScope drawBackdrop) {
        Intrinsics.checkNotNullParameter(drawBackdrop, "$this$drawBackdrop");
        BlurKt.m8249blur3YTHUZs$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(1.0f)), 0, 2, null);
        LensKt.lens$default(drawBackdrop, drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(16.0f)), drawBackdrop.mo405toPx0680j_4(Dp.m7522constructorimpl(32.0f)), true, false, 8, null);
        return Unit.INSTANCE;
    }
}
