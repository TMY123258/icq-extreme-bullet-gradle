package com.kyant.backdrop.backdrops;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.media3.exoplayer.RendererCapabilities;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CombinedBackdrop.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0004\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0006\u001a!\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\b\"\u00020\u0001H\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"rememberCombinedBackdrop", "Lcom/kyant/backdrop/Backdrop;", "backdrop1", "backdrop2", "(Lcom/kyant/backdrop/Backdrop;Lcom/kyant/backdrop/Backdrop;Landroidx/compose/runtime/Composer;I)Lcom/kyant/backdrop/Backdrop;", "backdrop3", "(Lcom/kyant/backdrop/Backdrop;Lcom/kyant/backdrop/Backdrop;Lcom/kyant/backdrop/Backdrop;Landroidx/compose/runtime/Composer;I)Lcom/kyant/backdrop/Backdrop;", "backdrops", "", "([Lcom/kyant/backdrop/Backdrop;Landroidx/compose/runtime/Composer;I)Lcom/kyant/backdrop/Backdrop;", "backdrop"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CombinedBackdropKt {
    public static final com.kyant.backdrop.Backdrop rememberCombinedBackdrop(com.kyant.backdrop.Backdrop backdrop1, com.kyant.backdrop.Backdrop backdrop2, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(backdrop1, "backdrop1");
        Intrinsics.checkNotNullParameter(backdrop2, "backdrop2");
        ComposerKt.sourceInformationMarkerStart(composer, 1779906952, "C(rememberCombinedBackdrop)N(backdrop1,backdrop2)16@519L87:CombinedBackdrop.kt#3v2h7d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1779906952, i, -1, "com.kyant.backdrop.backdrops.rememberCombinedBackdrop (CombinedBackdrop.kt:15)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 1093600863, "CC(remember):CombinedBackdrop.kt#9igjgp");
        boolean z = ((((i & 14) ^ 6) > 4 && composer.changed(backdrop1)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && composer.changed(backdrop2)) || (i & 48) == 32);
        Object rememberedValue = composer.rememberedValue();
        if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Combined2Backdrops(backdrop1, backdrop2);
            composer.updateRememberedValue(rememberedValue);
        }
        Combined2Backdrops combined2Backdrops = (Combined2Backdrops) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return combined2Backdrops;
    }

    public static final com.kyant.backdrop.Backdrop rememberCombinedBackdrop(com.kyant.backdrop.Backdrop backdrop1, com.kyant.backdrop.Backdrop backdrop2, com.kyant.backdrop.Backdrop backdrop3, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(backdrop1, "backdrop1");
        Intrinsics.checkNotNullParameter(backdrop2, "backdrop2");
        Intrinsics.checkNotNullParameter(backdrop3, "backdrop3");
        ComposerKt.sourceInformationMarkerStart(composer, 2026926298, "C(rememberCombinedBackdrop)N(backdrop1,backdrop2,backdrop3)27@751L109:CombinedBackdrop.kt#3v2h7d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2026926298, i, -1, "com.kyant.backdrop.backdrops.rememberCombinedBackdrop (CombinedBackdrop.kt:26)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -2038975385, "CC(remember):CombinedBackdrop.kt#9igjgp");
        boolean z = ((((i & 14) ^ 6) > 4 && composer.changed(backdrop1)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && composer.changed(backdrop2)) || (i & 48) == 32) | ((((i & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) > 256 && composer.changed(backdrop3)) || (i & RendererCapabilities.DECODER_SUPPORT_MASK) == 256);
        Object rememberedValue = composer.rememberedValue();
        if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Combined3Backdrops(backdrop1, backdrop2, backdrop3);
            composer.updateRememberedValue(rememberedValue);
        }
        Combined3Backdrops combined3Backdrops = (Combined3Backdrops) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return combined3Backdrops;
    }

    public static final com.kyant.backdrop.Backdrop rememberCombinedBackdrop(com.kyant.backdrop.Backdrop[] backdrops, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(backdrops, "backdrops");
        ComposerKt.sourceInformationMarkerStart(composer, 1059779611, "C(rememberCombinedBackdrop)N(backdrops)34@956L66:CombinedBackdrop.kt#3v2h7d");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1059779611, i, -1, "com.kyant.backdrop.backdrops.rememberCombinedBackdrop (CombinedBackdrop.kt:33)");
        }
        Object[] copyOf = Arrays.copyOf(backdrops, backdrops.length);
        ComposerKt.sourceInformationMarkerStart(composer, -568225417, "CC(remember)N(keys,calculation):Composables.kt#9igjgp");
        boolean z = false;
        for (Object obj : copyOf) {
            z |= composer.changed(obj);
        }
        Object rememberedValue = composer.rememberedValue();
        if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new CombinedBackdrops((com.kyant.backdrop.Backdrop[]) Arrays.copyOf(backdrops, backdrops.length));
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        CombinedBackdrops combinedBackdrops = (CombinedBackdrops) rememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return combinedBackdrops;
    }
}
