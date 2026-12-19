package com.icq.wd;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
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
import androidx.compose.ui.unit.TextUnitKt;
import com.icq.wd.components.AppTextKt;
import com.icq.wd.service.MusicManager;
import com.icq.wd.service.ThemeMode;
import com.icq.wd.ui.theme.AppFont;
import com.icq.wd.ui.theme.Gold;
import com.icq.wd.utils.RippleKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$MainActivityKt {
    public static final ComposableSingletons$MainActivityKt INSTANCE = new ComposableSingletons$MainActivityKt();
    private static Function2<Composer, Integer, Unit> lambda$954004752 = ComposableLambdaKt.composableLambdaInstance(954004752, false, new Function2() { // from class: com.icq.wd.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_954004752$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$73843152 = ComposableLambdaKt.composableLambdaInstance(73843152, false, new Function2() { // from class: com.icq.wd.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_73843152$lambda$11((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-1315367047, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f124lambda$1315367047 = ComposableLambdaKt.composableLambdaInstance(-1315367047, false, new Function3() { // from class: com.icq.wd.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__1315367047$lambda$12((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: getLambda$-1315367047$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8322getLambda$1315367047$app() {
        return f124lambda$1315367047;
    }

    public final Function2<Composer, Integer, Unit> getLambda$73843152$app() {
        return lambda$73843152;
    }

    public final Function2<Composer, Integer, Unit> getLambda$954004752$app() {
        return lambda$954004752;
    }

    static final Unit lambda_73843152$lambda$11(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C425@16705L7,426@16741L117,429@16889L480,439@17406L178,439@17382L202,443@17623L234,443@17597L260,450@17918L68,450@17895L91,455@18199L7,458@18303L258:MainActivity.kt#8h1n60");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(73843152, i, -1, "com.icq.wd.ComposableSingletons$MainActivityKt.lambda$73843152.<anonymous> (MainActivity.kt:425)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart(composer, -2051172379, "CC(remember):MainActivity.kt#9igjgp");
            boolean changed = composer.changed(context);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ThemeMode.INSTANCE.getSaved(context), null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2051167280, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.icq.wd.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                        ComposableSingletons$MainActivityKt.lambda_73843152$lambda$11$lambda$3$lambda$2(MutableState.this, context, sharedPreferences, str);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2051151038, "CC(remember):MainActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context) | composer.changedInstance(onSharedPreferenceChangeListener);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = (Function2) new ComposableSingletons$MainActivityKt$lambda$73843152$1$1$1(context, onSharedPreferenceChangeListener, null);
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(context, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -2051144038, "CC(remember):MainActivity.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(context) | composer.changedInstance(onSharedPreferenceChangeListener);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.icq.wd.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$MainActivityKt.lambda_73843152$lambda$11$lambda$7$lambda$6(context, onSharedPreferenceChangeListener, (DisposableEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.DisposableEffect(context, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue4, composer, 0);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2051134764, "CC(remember):MainActivity.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.icq.wd.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$MainActivityKt.lambda_73843152$lambda$11$lambda$10$lambda$9((DisposableEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue5, composer, 54);
            boolean z = mutableState.getValue() != ThemeMode.DARK;
            ProvidableCompositionLocal<TextStyle> localTextStyle = TextKt.getLocalTextStyle();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = composer.consume(localTextStyle);
            ComposerKt.sourceInformationMarkerEnd(composer);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{MainActivityKt.getLocalAppTheme().provides(Boolean.valueOf(z)), TextKt.getLocalTextStyle().provides(TextStyle.m6983copyp1EtxEg$default((TextStyle) consume2, 0L, 0L, null, null, null, AppFont.INSTANCE.familyFor(AppFont.INSTANCE.getStyleId()), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null)), IndicationKt.getLocalIndication().provides(RippleKt.m8453rippleH2RKhps$default(false, 0.0f, Gold.INSTANCE.m8441getTextPrimary0d7_KjU(), 3, null))}, lambda$954004752, composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final void lambda_73843152$lambda$11$lambda$3$lambda$2(MutableState mutableState, Context context, SharedPreferences sharedPreferences, String str) {
        if (str != null && str.hashCode() == 549040729 && str.equals("theme_mode")) {
            mutableState.setValue(ThemeMode.INSTANCE.getSaved(context));
            AppCompatDelegate.setDefaultNightMode(ThemeMode.INSTANCE.toNightMode((ThemeMode) mutableState.getValue()));
        }
    }

    static final Unit lambda_954004752$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C463@18542L5:MainActivity.kt#8h1n60");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(954004752, i, -1, "com.icq.wd.ComposableSingletons$MainActivityKt.lambda$954004752.<anonymous> (MainActivity.kt:463)");
            }
            MainActivityKt.App(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1315367047$lambda$12(RowScope LiquidButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LiquidButton, "$this$LiquidButton");
        ComposerKt.sourceInformation(composer, "C1294@55024L197:MainActivity.kt#8h1n60");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1315367047, i, -1, "com.icq.wd.ComposableSingletons$MainActivityKt.lambda$-1315367047.<anonymous> (MainActivity.kt:1294)");
            }
            AppTextKt.m8326BasicTextRWo7tUw("去更新", null, new TextStyle(Gold.INSTANCE.m8440getTextOnGold0d7_KjU(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), null, 0, false, 0, 0, null, null, composer, 390, 1018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final DisposableEffectResult lambda_73843152$lambda$11$lambda$7$lambda$6(final Context context, final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.icq.wd.ComposableSingletons$MainActivityKt$lambda_73843152$lambda$11$lambda$7$lambda$6$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                context.getSharedPreferences("quanjianq_autopak", 0).unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            }
        };
    }

    static final DisposableEffectResult lambda_73843152$lambda$11$lambda$10$lambda$9(DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.icq.wd.ComposableSingletons$MainActivityKt$lambda_73843152$lambda$11$lambda$10$lambda$9$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                MusicManager.INSTANCE.release();
            }
        };
    }
}
