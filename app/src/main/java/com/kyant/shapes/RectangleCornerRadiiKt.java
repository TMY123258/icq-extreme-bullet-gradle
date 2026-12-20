package com.kyant.shapes;

import androidx.compose.ui.unit.DpKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RectangleCornerRadii.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"lerp", "Lcom/kyant/shapes/RectangleCornerRadii;", TtmlNode.START, "stop", "fraction", "", "shapes"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RectangleCornerRadiiKt {
    public static final RectangleCornerRadii lerp(RectangleCornerRadii start, RectangleCornerRadii stop, float f) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(stop, "stop");
        return new RectangleCornerRadii(DpKt.m7565lerpMdfbLM(start.m8310getTopStartD9Ej5fM(), stop.m8310getTopStartD9Ej5fM(), f), DpKt.m7565lerpMdfbLM(start.m8309getTopEndD9Ej5fM(), stop.m8309getTopEndD9Ej5fM(), f), DpKt.m7565lerpMdfbLM(start.m8307getBottomEndD9Ej5fM(), stop.m8307getBottomEndD9Ej5fM(), f), DpKt.m7565lerpMdfbLM(start.m8308getBottomStartD9Ej5fM(), stop.m8308getBottomStartD9Ej5fM(), f), null);
    }
}
