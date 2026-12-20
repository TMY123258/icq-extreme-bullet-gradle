package com.kyant.shapes;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Lerp.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\b"}, d2 = {"lerp", "Lcom/kyant/shapes/RoundedRectangularShape;", TtmlNode.START, "stop", "fraction", "", TtmlNode.TAG_STYLE, "Lcom/kyant/shapes/RoundedCornerStyle;", "shapes"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LerpKt {
    public static final RoundedRectangularShape lerp(RoundedRectangularShape start, RoundedRectangularShape stop, float f, RoundedCornerStyle style) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(style, "style");
        return f == 0.0f ? start : f == 1.0f ? stop : new LerpRoundedRectangle(start, stop, f, style);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r5 < 0.5f) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.kyant.shapes.RoundedRectangularShape lerp(com.kyant.shapes.RoundedRectangularShape r3, com.kyant.shapes.RoundedRectangularShape r4, float r5) {
        /*
            java.lang.String r0 = "start"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "stop"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto L10
            return r3
        L10:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto L17
            return r4
        L17:
            com.kyant.shapes.RoundedCornerStyle r0 = r3.getStyle()
            com.kyant.shapes.RoundedCornerStyle r1 = r4.getStyle()
            if (r0 == 0) goto L2a
            if (r1 == 0) goto L2a
            r2 = 1056964608(0x3f000000, float:0.5)
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 >= 0) goto L30
            goto L31
        L2a:
            if (r0 != 0) goto L31
            if (r1 != 0) goto L30
            r0 = 0
            goto L31
        L30:
            r0 = r1
        L31:
            com.kyant.shapes.LerpRoundedRectangle r1 = new com.kyant.shapes.LerpRoundedRectangle
            r1.<init>(r3, r4, r5, r0)
            com.kyant.shapes.RoundedRectangularShape r1 = (com.kyant.shapes.RoundedRectangularShape) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kyant.shapes.LerpKt.lerp(com.kyant.shapes.RoundedRectangularShape, com.kyant.shapes.RoundedRectangularShape, float):com.kyant.shapes.RoundedRectangularShape");
    }
}
