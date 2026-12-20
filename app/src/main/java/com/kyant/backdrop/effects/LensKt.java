package com.kyant.backdrop.effects;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.os.Build;
import androidx.compose.foundation.shape.AbsoluteRoundedCornerShape;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.LayoutDirection;
import com.kyant.backdrop.BackdropEffectScope;
import com.kyant.backdrop.ShadersKt;
import com.kyant.shapes.RoundedRectangularShape;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Lens.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\u001a2\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007\u001a\b\u0010\r\u001a\u00020\u000eH\u0002\"\u001a\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"lens", "", "Lcom/kyant/backdrop/BackdropEffectScope;", "refractionHeight", "", "refractionAmount", "depthEffect", "", "chromaticAberration", "cornerRadii", "", "getCornerRadii", "(Lcom/kyant/backdrop/BackdropEffectScope;)[F", "throwUnsupportedSDFException", "", "backdrop"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LensKt {
    public static /* synthetic */ void lens$default(BackdropEffectScope backdropEffectScope, float f, float f2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        lens(backdropEffectScope, f, f2, z, z2);
    }

    public static final void lens(BackdropEffectScope backdropEffectScope, float f, float f2, boolean z, boolean z2) {
        RuntimeShader obtainRuntimeShader;
        Intrinsics.checkNotNullParameter(backdropEffectScope, "<this>");
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        if (backdropEffectScope.getPadding() > 0.0f) {
            float padding = backdropEffectScope.getPadding() - f;
            if (padding < 0.0f) {
                padding = 0.0f;
            }
            backdropEffectScope.setPadding(padding);
        }
        float[] cornerRadii = getCornerRadii(backdropEffectScope);
        if (cornerRadii != null) {
            if (!z2) {
                obtainRuntimeShader = backdropEffectScope.obtainRuntimeShader("Refraction", ShadersKt.RoundedRectRefractionShaderString);
            } else {
                obtainRuntimeShader = backdropEffectScope.obtainRuntimeShader("RefractionWithDispersion", ShadersKt.getRoundedRectRefractionWithDispersionShaderString());
            }
            obtainRuntimeShader.setFloatUniform("size", Float.intBitsToFloat((int) (backdropEffectScope.mo8231getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (backdropEffectScope.mo8231getSizeNHjbRc() & 4294967295L)));
            obtainRuntimeShader.setFloatUniform("offset", -backdropEffectScope.getPadding(), -backdropEffectScope.getPadding());
            obtainRuntimeShader.setFloatUniform("cornerRadii", cornerRadii);
            obtainRuntimeShader.setFloatUniform("refractionHeight", f);
            obtainRuntimeShader.setFloatUniform("refractionAmount", -f2);
            obtainRuntimeShader.setFloatUniform("depthEffect", z ? 1.0f : 0.0f);
            if (z2) {
                obtainRuntimeShader.setFloatUniform("chromaticAberration", 1.0f);
            }
            RenderEffect createRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(obtainRuntimeShader, "content");
            Intrinsics.checkNotNull(createRuntimeShaderEffect);
            RenderEffectKt.effect(backdropEffectScope, createRuntimeShaderEffect);
            return;
        }
        throwUnsupportedSDFException();
        throw new KotlinNothingValueException();
    }

    private static final float[] getCornerRadii(BackdropEffectScope backdropEffectScope) {
        float mo1117toPxTmRCtEA;
        float mo1117toPxTmRCtEA2;
        float mo1117toPxTmRCtEA3;
        float mo1117toPxTmRCtEA4;
        Shape shape = backdropEffectScope.getShape();
        if (shape instanceof RoundedRectangularShape) {
            RoundedRectangularShape.Corners mo8286cornersPq9zytI = ((RoundedRectangularShape) shape).mo8286cornersPq9zytI(backdropEffectScope.mo8231getSizeNHjbRc(), backdropEffectScope.getLayoutDirection(), backdropEffectScope);
            return new float[]{mo8286cornersPq9zytI.getTopLeft(), mo8286cornersPq9zytI.getTopRight(), mo8286cornersPq9zytI.getBottomRight(), mo8286cornersPq9zytI.getBottomLeft()};
        }
        if (shape instanceof AbsoluteRoundedCornerShape) {
            long mo8231getSizeNHjbRc = backdropEffectScope.mo8231getSizeNHjbRc();
            float m4562getMinDimensionimpl = Size.m4562getMinDimensionimpl(mo8231getSizeNHjbRc) / 2.0f;
            AbsoluteRoundedCornerShape absoluteRoundedCornerShape = (AbsoluteRoundedCornerShape) shape;
            BackdropEffectScope backdropEffectScope2 = backdropEffectScope;
            float mo1117toPxTmRCtEA5 = absoluteRoundedCornerShape.getTopStart().mo1117toPxTmRCtEA(mo8231getSizeNHjbRc, backdropEffectScope2);
            float mo1117toPxTmRCtEA6 = absoluteRoundedCornerShape.getTopEnd().mo1117toPxTmRCtEA(mo8231getSizeNHjbRc, backdropEffectScope2);
            float mo1117toPxTmRCtEA7 = absoluteRoundedCornerShape.getBottomEnd().mo1117toPxTmRCtEA(mo8231getSizeNHjbRc, backdropEffectScope2);
            float mo1117toPxTmRCtEA8 = absoluteRoundedCornerShape.getBottomStart().mo1117toPxTmRCtEA(mo8231getSizeNHjbRc, backdropEffectScope2);
            if (mo1117toPxTmRCtEA5 > m4562getMinDimensionimpl) {
                mo1117toPxTmRCtEA5 = m4562getMinDimensionimpl;
            }
            if (mo1117toPxTmRCtEA6 > m4562getMinDimensionimpl) {
                mo1117toPxTmRCtEA6 = m4562getMinDimensionimpl;
            }
            if (mo1117toPxTmRCtEA7 > m4562getMinDimensionimpl) {
                mo1117toPxTmRCtEA7 = m4562getMinDimensionimpl;
            }
            if (mo1117toPxTmRCtEA8 <= m4562getMinDimensionimpl) {
                m4562getMinDimensionimpl = mo1117toPxTmRCtEA8;
            }
            return new float[]{mo1117toPxTmRCtEA5, mo1117toPxTmRCtEA6, mo1117toPxTmRCtEA7, m4562getMinDimensionimpl};
        }
        if (!(shape instanceof CornerBasedShape)) {
            return null;
        }
        long mo8231getSizeNHjbRc2 = backdropEffectScope.mo8231getSizeNHjbRc();
        float m4562getMinDimensionimpl2 = Size.m4562getMinDimensionimpl(mo8231getSizeNHjbRc2) / 2.0f;
        boolean z = backdropEffectScope.getLayoutDirection() == LayoutDirection.Ltr;
        if (z) {
            mo1117toPxTmRCtEA = ((CornerBasedShape) shape).getTopStart().mo1117toPxTmRCtEA(mo8231getSizeNHjbRc2, backdropEffectScope);
        } else {
            mo1117toPxTmRCtEA = ((CornerBasedShape) shape).getTopEnd().mo1117toPxTmRCtEA(mo8231getSizeNHjbRc2, backdropEffectScope);
        }
        if (z) {
            mo1117toPxTmRCtEA2 = ((CornerBasedShape) shape).getTopEnd().mo1117toPxTmRCtEA(mo8231getSizeNHjbRc2, backdropEffectScope);
        } else {
            mo1117toPxTmRCtEA2 = ((CornerBasedShape) shape).getTopStart().mo1117toPxTmRCtEA(mo8231getSizeNHjbRc2, backdropEffectScope);
        }
        if (z) {
            mo1117toPxTmRCtEA3 = ((CornerBasedShape) shape).getBottomEnd().mo1117toPxTmRCtEA(mo8231getSizeNHjbRc2, backdropEffectScope);
        } else {
            mo1117toPxTmRCtEA3 = ((CornerBasedShape) shape).getBottomStart().mo1117toPxTmRCtEA(mo8231getSizeNHjbRc2, backdropEffectScope);
        }
        if (z) {
            mo1117toPxTmRCtEA4 = ((CornerBasedShape) shape).getBottomStart().mo1117toPxTmRCtEA(mo8231getSizeNHjbRc2, backdropEffectScope);
        } else {
            mo1117toPxTmRCtEA4 = ((CornerBasedShape) shape).getBottomEnd().mo1117toPxTmRCtEA(mo8231getSizeNHjbRc2, backdropEffectScope);
        }
        if (mo1117toPxTmRCtEA > m4562getMinDimensionimpl2) {
            mo1117toPxTmRCtEA = m4562getMinDimensionimpl2;
        }
        if (mo1117toPxTmRCtEA2 > m4562getMinDimensionimpl2) {
            mo1117toPxTmRCtEA2 = m4562getMinDimensionimpl2;
        }
        if (mo1117toPxTmRCtEA3 > m4562getMinDimensionimpl2) {
            mo1117toPxTmRCtEA3 = m4562getMinDimensionimpl2;
        }
        if (mo1117toPxTmRCtEA4 <= m4562getMinDimensionimpl2) {
            m4562getMinDimensionimpl2 = mo1117toPxTmRCtEA4;
        }
        return new float[]{mo1117toPxTmRCtEA, mo1117toPxTmRCtEA2, mo1117toPxTmRCtEA3, m4562getMinDimensionimpl2};
    }

    private static final Void throwUnsupportedSDFException() {
        throw new UnsupportedOperationException("Only RoundedRectangularShape or CornerBasedShape is supported in lens effects.");
    }
}
