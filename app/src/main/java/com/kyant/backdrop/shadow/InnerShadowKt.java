package com.kyant.backdrop.shadow;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InnerShadow.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"lerp", "Lcom/kyant/backdrop/shadow/InnerShadow;", TtmlNode.START, "stop", "fraction", "", "backdrop"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InnerShadowKt {
    public static final InnerShadow lerp(InnerShadow start, InnerShadow stop, float f) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(stop, "stop");
        return new InnerShadow(DpKt.m7565lerpMdfbLM(start.m8275getRadiusD9Ej5fM(), stop.m8275getRadiusD9Ej5fM(), f), DpKt.m7566lerpxhh869w(start.m8274getOffsetRKDOV3M(), stop.m8274getOffsetRKDOV3M(), f), ColorKt.m4790lerpjxsXWHM(start.m8273getColor0d7_KjU(), stop.m8273getColor0d7_KjU(), f), MathHelpersKt.lerp(start.getAlpha(), stop.getAlpha(), f), f < 0.5f ? start.m8272getBlendMode0nO6VwU() : stop.m8272getBlendMode0nO6VwU(), null);
    }
}
