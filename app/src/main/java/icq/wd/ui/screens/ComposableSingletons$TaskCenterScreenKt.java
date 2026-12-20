package com.icq.wd.ui.screens;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TaskCenterScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$TaskCenterScreenKt {
    public static final ComposableSingletons$TaskCenterScreenKt INSTANCE = new ComposableSingletons$TaskCenterScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2064546593 = ComposableLambdaKt.composableLambdaInstance(2064546593, false, new Function3() { // from class: com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TaskCenterScreenKt.lambda_2064546593$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-20919990, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f132lambda$20919990 = ComposableLambdaKt.composableLambdaInstance(-20919990, false, new Function3() { // from class: com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TaskCenterScreenKt.lambda__20919990$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1867652132 = ComposableLambdaKt.composableLambdaInstance(1867652132, false, new Function2() { // from class: com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TaskCenterScreenKt.lambda_1867652132$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$721768717 = ComposableLambdaKt.composableLambdaInstance(721768717, false, new Function2() { // from class: com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TaskCenterScreenKt.lambda_721768717$lambda$3((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$772812332 = ComposableLambdaKt.composableLambdaInstance(772812332, false, new Function2() { // from class: com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TaskCenterScreenKt.lambda_772812332$lambda$4((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$516162315 = ComposableLambdaKt.composableLambdaInstance(516162315, false, new Function3() { // from class: com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TaskCenterScreenKt.lambda_516162315$lambda$5((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1095004107 = ComposableLambdaKt.composableLambdaInstance(1095004107, false, new Function3() { // from class: com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TaskCenterScreenKt.lambda_1095004107$lambda$6((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$835756916 = ComposableLambdaKt.composableLambdaInstance(835756916, false, new Function3() { // from class: com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TaskCenterScreenKt.lambda_835756916$lambda$7((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-314484076, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f133lambda$314484076 = ComposableLambdaKt.composableLambdaInstance(-314484076, false, new Function3() { // from class: com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TaskCenterScreenKt.lambda__314484076$lambda$8((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: getLambda$-20919990$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8366getLambda$20919990$app() {
        return f132lambda$20919990;
    }

    /* renamed from: getLambda$-314484076$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8367getLambda$314484076$app() {
        return f133lambda$314484076;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1095004107$app() {
        return lambda$1095004107;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1867652132$app() {
        return lambda$1867652132;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2064546593$app() {
        return lambda$2064546593;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$516162315$app() {
        return lambda$516162315;
    }

    public final Function2<Composer, Integer, Unit> getLambda$721768717$app() {
        return lambda$721768717;
    }

    public final Function2<Composer, Integer, Unit> getLambda$772812332$app() {
        return lambda$772812332;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$835756916$app() {
        return lambda$835756916;
    }

    static final Unit lambda_2064546593$lambda$0(RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C746@38303L431:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2064546593, i, -1, "com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt.lambda$2064546593.<anonymous> (TaskCenterScreen.kt:746)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("🚀 提交作品链接", PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(12.0f), 1, null), new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 1, 0, null, null, composer, 1573302, 952);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__20919990$lambda$1(RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C1048@54873L430:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-20919990, i, -1, "com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt.lambda$-20919990.<anonymous> (TaskCenterScreen.kt:1048)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("✏️ 写一条反馈", PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(12.0f), 1, null), new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 1, 0, null, null, composer, 1573302, 952);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1867652132$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1473@78532L42,1473@78527L114:TaskCenterScreen.kt#5tn54d");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1867652132, i, -1, "com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt.lambda$1867652132.<anonymous> (TaskCenterScreen.kt:1473)");
            }
            IconKt.m2161Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_task_launch, composer, 0), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(20.0f)), Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_721768717$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1489@79424L42,1489@79419L114:TaskCenterScreen.kt#5tn54d");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(721768717, i, -1, "com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt.lambda$721768717.<anonymous> (TaskCenterScreen.kt:1489)");
            }
            IconKt.m2161Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_task_inject, composer, 0), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(20.0f)), Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_772812332$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1505@80263L41,1505@80258L113:TaskCenterScreen.kt#5tn54d");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(772812332, i, -1, "com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt.lambda$772812332.<anonymous> (TaskCenterScreen.kt:1505)");
            }
            IconKt.m2161Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_task_share, composer, 0), (String) null, SizeKt.m864size3ABfNKs(Modifier.INSTANCE, Dp.m7522constructorimpl(20.0f)), Gold.INSTANCE.m8425getGoldHighlight0d7_KjU(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_516162315$lambda$5(RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C1888@101474L539:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(516162315, i, -1, "com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt.lambda$516162315.<anonymous> (TaskCenterScreen.kt:1888)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("开箱领奖", PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(9.0f), 1, null), new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 1, 0, null, null, composer, 1573302, 952);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1095004107$lambda$6(RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C2063@109739L466:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1095004107, i, -1, "com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt.lambda$1095004107.<anonymous> (TaskCenterScreen.kt:2063)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("收下", PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(10.0f), 1, null), new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(14), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 1, 0, null, null, composer, 1573302, 952);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_835756916$lambda$7(RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C2134@112910L466:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(835756916, i, -1, "com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt.lambda$835756916.<anonymous> (TaskCenterScreen.kt:2134)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("知道了", PaddingKt.m820paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7522constructorimpl(9.0f), 1, null), new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 1, 0, null, null, composer, 1573302, 952);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__314484076$lambda$8(RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C2301@118574L232:TaskCenterScreen.kt#5tn54d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-314484076, i, -1, "com.icq.wd.ui.screens.ComposableSingletons$TaskCenterScreenKt.lambda$-314484076.<anonymous> (TaskCenterScreen.kt:2301)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("领取", PaddingKt.m819paddingVpY3zN4(Modifier.INSTANCE, Dp.m7522constructorimpl(12.0f), Dp.m7522constructorimpl(6.0f)), new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 438, 1016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
