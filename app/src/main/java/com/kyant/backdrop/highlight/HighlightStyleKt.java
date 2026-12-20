package com.kyant.backdrop.highlight;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* compiled from: HighlightStyle.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0005"}, d2 = {"getCornerRadii", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "shape", "Landroidx/compose/ui/graphics/Shape;", "backdrop"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HighlightStyleKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final float[] getCornerRadii(DrawScope drawScope, Shape shape) {
        float mo1117toPxTmRCtEA;
        float mo1117toPxTmRCtEA2;
        float mo1117toPxTmRCtEA3;
        float mo1117toPxTmRCtEA4;
        long mo5313getSizeNHjbRc = drawScope.mo5313getSizeNHjbRc();
        float m4562getMinDimensionimpl = Size.m4562getMinDimensionimpl(mo5313getSizeNHjbRc) / 2.0f;
        CornerBasedShape cornerBasedShape = shape instanceof CornerBasedShape ? (CornerBasedShape) shape : null;
        if (cornerBasedShape == null) {
            float[] fArr = new float[4];
            for (int i = 0; i < 4; i++) {
                fArr[i] = m4562getMinDimensionimpl;
            }
            return fArr;
        }
        boolean z = drawScope.getLayoutDirection() == LayoutDirection.Ltr;
        if (z) {
            mo1117toPxTmRCtEA = cornerBasedShape.getTopStart().mo1117toPxTmRCtEA(mo5313getSizeNHjbRc, drawScope);
        } else {
            mo1117toPxTmRCtEA = cornerBasedShape.getTopEnd().mo1117toPxTmRCtEA(mo5313getSizeNHjbRc, drawScope);
        }
        if (z) {
            mo1117toPxTmRCtEA2 = cornerBasedShape.getTopEnd().mo1117toPxTmRCtEA(mo5313getSizeNHjbRc, drawScope);
        } else {
            mo1117toPxTmRCtEA2 = cornerBasedShape.getTopStart().mo1117toPxTmRCtEA(mo5313getSizeNHjbRc, drawScope);
        }
        if (z) {
            mo1117toPxTmRCtEA3 = cornerBasedShape.getBottomEnd().mo1117toPxTmRCtEA(mo5313getSizeNHjbRc, drawScope);
        } else {
            mo1117toPxTmRCtEA3 = cornerBasedShape.getBottomStart().mo1117toPxTmRCtEA(mo5313getSizeNHjbRc, drawScope);
        }
        if (z) {
            mo1117toPxTmRCtEA4 = cornerBasedShape.getBottomStart().mo1117toPxTmRCtEA(mo5313getSizeNHjbRc, drawScope);
        } else {
            mo1117toPxTmRCtEA4 = cornerBasedShape.getBottomEnd().mo1117toPxTmRCtEA(mo5313getSizeNHjbRc, drawScope);
        }
        if (mo1117toPxTmRCtEA > m4562getMinDimensionimpl) {
            mo1117toPxTmRCtEA = m4562getMinDimensionimpl;
        }
        if (mo1117toPxTmRCtEA2 > m4562getMinDimensionimpl) {
            mo1117toPxTmRCtEA2 = m4562getMinDimensionimpl;
        }
        if (mo1117toPxTmRCtEA3 > m4562getMinDimensionimpl) {
            mo1117toPxTmRCtEA3 = m4562getMinDimensionimpl;
        }
        if (mo1117toPxTmRCtEA4 <= m4562getMinDimensionimpl) {
            m4562getMinDimensionimpl = mo1117toPxTmRCtEA4;
        }
        return new float[]{mo1117toPxTmRCtEA, mo1117toPxTmRCtEA2, mo1117toPxTmRCtEA3, m4562getMinDimensionimpl};
    }
}
