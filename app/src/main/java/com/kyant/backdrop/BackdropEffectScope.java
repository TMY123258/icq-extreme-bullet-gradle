package com.kyant.backdrop;

import android.graphics.RenderEffect;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BackdropEffectScope.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u00020\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0016X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u0082\u0001\u0001\u001b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/kyant/backdrop/BackdropEffectScope;", "Landroidx/compose/ui/unit/Density;", "Lcom/kyant/backdrop/RuntimeShaderCache;", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "()J", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "padding", "", "getPadding", "()F", "setPadding", "(F)V", "renderEffect", "Landroid/graphics/RenderEffect;", "getRenderEffect", "()Landroid/graphics/RenderEffect;", "setRenderEffect", "(Landroid/graphics/RenderEffect;)V", "Lcom/kyant/backdrop/BackdropEffectScopeImpl;", "backdrop"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface BackdropEffectScope extends Density, RuntimeShaderCache {
    LayoutDirection getLayoutDirection();

    float getPadding();

    RenderEffect getRenderEffect();

    Shape getShape();

    /* renamed from: getSize-NH-jbRc, reason: not valid java name */
    long mo8231getSizeNHjbRc();

    void setPadding(float f);

    void setRenderEffect(RenderEffect renderEffect);

    /* compiled from: BackdropEffectScope.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        /* renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m8232roundToPxR2X_6o(BackdropEffectScope backdropEffectScope, long j) {
            return backdropEffectScope.mo398roundToPxR2X_6o(j);
        }

        @Deprecated
        /* renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m8233roundToPx0680j_4(BackdropEffectScope backdropEffectScope, float f) {
            return backdropEffectScope.mo399roundToPx0680j_4(f);
        }

        @Deprecated
        /* renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m8234toDpGaN1DYA(BackdropEffectScope backdropEffectScope, long j) {
            return backdropEffectScope.mo400toDpGaN1DYA(j);
        }

        @Deprecated
        /* renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m8235toDpu2uoSUM(BackdropEffectScope backdropEffectScope, float f) {
            return backdropEffectScope.mo401toDpu2uoSUM(f);
        }

        @Deprecated
        /* renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m8236toDpu2uoSUM(BackdropEffectScope backdropEffectScope, int i) {
            return backdropEffectScope.mo402toDpu2uoSUM(i);
        }

        @Deprecated
        /* renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m8237toDpSizekrfVVM(BackdropEffectScope backdropEffectScope, long j) {
            return backdropEffectScope.mo403toDpSizekrfVVM(j);
        }

        @Deprecated
        /* renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m8238toPxR2X_6o(BackdropEffectScope backdropEffectScope, long j) {
            return backdropEffectScope.mo404toPxR2X_6o(j);
        }

        @Deprecated
        /* renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m8239toPx0680j_4(BackdropEffectScope backdropEffectScope, float f) {
            return backdropEffectScope.mo405toPx0680j_4(f);
        }

        @Deprecated
        public static Rect toRect(BackdropEffectScope backdropEffectScope, DpRect receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return backdropEffectScope.toRect(receiver);
        }

        @Deprecated
        /* renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m8240toSizeXkaWNTQ(BackdropEffectScope backdropEffectScope, long j) {
            return backdropEffectScope.mo406toSizeXkaWNTQ(j);
        }

        @Deprecated
        /* renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m8241toSp0xMU5do(BackdropEffectScope backdropEffectScope, float f) {
            return backdropEffectScope.mo407toSp0xMU5do(f);
        }

        @Deprecated
        /* renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m8242toSpkPz2Gy4(BackdropEffectScope backdropEffectScope, float f) {
            return backdropEffectScope.mo408toSpkPz2Gy4(f);
        }

        @Deprecated
        /* renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m8243toSpkPz2Gy4(BackdropEffectScope backdropEffectScope, int i) {
            return backdropEffectScope.mo409toSpkPz2Gy4(i);
        }
    }
}
