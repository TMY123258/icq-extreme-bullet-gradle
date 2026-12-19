package com.icq.wd.ui.screens;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.BoltKt;
import androidx.compose.material.icons.filled.ChevronRightKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.icq.wd.R;
import com.icq.wd.components.AppTextKt;
import com.icq.wd.ui.theme.Gold;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$HomeScreenKt {
    public static final ComposableSingletons$HomeScreenKt INSTANCE = new ComposableSingletons$HomeScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1072389862 = ComposableLambdaKt.composableLambdaInstance(1072389862, false, new Function3() { // from class: com.icq.wd.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HomeScreenKt.lambda_1072389862$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-466949462, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f129lambda$466949462 = ComposableLambdaKt.composableLambdaInstance(-466949462, false, new Function3() { // from class: com.icq.wd.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HomeScreenKt.lambda__466949462$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<BoxScope, Composer, Integer, Unit> lambda$1626080362 = ComposableLambdaKt.composableLambdaInstance(1626080362, false, new Function3() { // from class: com.icq.wd.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HomeScreenKt.lambda_1626080362$lambda$2((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: getLambda$-466949462$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8363getLambda$466949462$app() {
        return f129lambda$466949462;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1072389862$app() {
        return lambda$1072389862;
    }

    public final Function3<BoxScope, Composer, Integer, Unit> getLambda$1626080362$app() {
        return lambda$1626080362;
    }

    static final Unit lambda_1072389862$lambda$0(RowScope HeroButton, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(HeroButton, "$this$HeroButton");
        ComposerKt.sourceInformation(composer, "C675@29274L285,681@29592L418,690@30043L38,691@30114L313:HomeScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(HeroButton) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1072389862, i2, -1, "com.icq.wd.ui.screens.ComposableSingletons$HomeScreenKt.lambda$1072389862.<anonymous> (HomeScreen.kt:675)");
            }
            IconKt.m2162Iconww6aTOc(BoltKt.getBolt(Icons.Filled.INSTANCE), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(18.0f)), Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), composer, 3504, 0);
            AppTextKt.m8326BasicTextRWo7tUw("I C Q入侵", null, new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getSp(3), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777080, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
            SpacerKt.Spacer(RowScope.weight$default(HeroButton, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            IconKt.m2162Iconww6aTOc(ChevronRightKt.getChevronRight(Icons.Filled.INSTANCE), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(16.0f)), Color.m4738copywmQWz5c$default(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null), composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__466949462$lambda$1(RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C1463@68026L261:HomeScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-466949462, i, -1, "com.icq.wd.ui.screens.ComposableSingletons$HomeScreenKt.lambda$-466949462.<anonymous> (HomeScreen.kt:1463)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("去设置", PaddingKt.m820paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7522constructorimpl(2.0f), 1, null), new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 438, 1016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1626080362$lambda$2(BoxScope AvatarFrameBox, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AvatarFrameBox, "$this$AvatarFrameBox");
        ComposerKt.sourceInformation(composer, "C1708@76192L39,1707@76151L355:HomeScreen.kt#5tn54d");
        if ((i & 6) == 0) {
            i |= composer.changed(AvatarFrameBox) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1626080362, i, -1, "com.icq.wd.ui.screens.ComposableSingletons$HomeScreenKt.lambda$1626080362.<anonymous> (HomeScreen.kt:1707)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.qiyuan_logo, composer, 0), "ICQ", ClipKt.clip(AvatarFrameBox.matchParentSize(Modifier.INSTANCE), RoundedCornerShapeKt.getCircleShape()), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composer, Painter.$stable | 24624, 104);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
