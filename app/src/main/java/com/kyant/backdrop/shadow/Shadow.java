package com.kyant.backdrop.shadow;

import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: Shadow.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001,B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001d\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0012J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u0010\u0010 \u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\u0017JB\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u00020\u000b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006-"}, d2 = {"Lcom/kyant/backdrop/shadow/Shadow;", "", "radius", "Landroidx/compose/ui/unit/Dp;", "offset", "Landroidx/compose/ui/unit/DpOffset;", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "alpha", "", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "<init>", "(FJJFILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getRadius-D9Ej5fM", "()F", "F", "getOffset-RKDOV3M", "()J", "J", "getColor-0d7_KjU", "getAlpha", "getBlendMode-0nO6VwU", "()I", "I", "component1", "component1-D9Ej5fM", "component2", "component2-RKDOV3M", "component3", "component3-0d7_KjU", "component4", "component5", "component5-0nO6VwU", "copy", "copy-Qp58iTY", "(FJJFI)Lcom/kyant/backdrop/shadow/Shadow;", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "backdrop"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Shadow {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Shadow Default = new Shadow(0.0f, 0, 0, 0.0f, 0, 31, null);
    private final float alpha;
    private final int blendMode;
    private final long color;
    private final long offset;
    private final float radius;

    public /* synthetic */ Shadow(float f, long j, long j2, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, j, j2, f2, i);
    }

    /* renamed from: copy-Qp58iTY$default, reason: not valid java name */
    public static /* synthetic */ Shadow m8276copyQp58iTY$default(Shadow shadow, float f, long j, long j2, float f2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = shadow.radius;
        }
        if ((i2 & 2) != 0) {
            j = shadow.offset;
        }
        if ((i2 & 4) != 0) {
            j2 = shadow.color;
        }
        if ((i2 & 8) != 0) {
            f2 = shadow.alpha;
        }
        if ((i2 & 16) != 0) {
            i = shadow.blendMode;
        }
        long j3 = j2;
        return shadow.m8281copyQp58iTY(f, j, j3, f2, i);
    }

    /* renamed from: component1-D9Ej5fM, reason: not valid java name and from getter */
    public final float getRadius() {
        return this.radius;
    }

    /* renamed from: component2-RKDOV3M, reason: not valid java name and from getter */
    public final long getOffset() {
        return this.offset;
    }

    /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    /* renamed from: component4, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    /* renamed from: component5-0nO6VwU, reason: not valid java name and from getter */
    public final int getBlendMode() {
        return this.blendMode;
    }

    /* renamed from: copy-Qp58iTY, reason: not valid java name */
    public final Shadow m8281copyQp58iTY(float radius, long offset, long color, float alpha, int blendMode) {
        return new Shadow(radius, offset, color, alpha, blendMode, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Shadow)) {
            return false;
        }
        Shadow shadow = (Shadow) other;
        return Dp.m7527equalsimpl0(this.radius, shadow.radius) && DpOffset.m7582equalsimpl0(this.offset, shadow.offset) && Color.m4740equalsimpl0(this.color, shadow.color) && Float.compare(this.alpha, shadow.alpha) == 0 && BlendMode.m4648equalsimpl0(this.blendMode, shadow.blendMode);
    }

    public int hashCode() {
        return (((((((Dp.m7528hashCodeimpl(this.radius) * 31) + DpOffset.m7587hashCodeimpl(this.offset)) * 31) + Color.m4746hashCodeimpl(this.color)) * 31) + Float.hashCode(this.alpha)) * 31) + BlendMode.m4649hashCodeimpl(this.blendMode);
    }

    public String toString() {
        return "Shadow(radius=" + Dp.m7533toStringimpl(this.radius) + ", offset=" + DpOffset.m7590toStringimpl(this.offset) + ", color=" + Color.m4747toStringimpl(this.color) + ", alpha=" + this.alpha + ", blendMode=" + BlendMode.m4650toStringimpl(this.blendMode) + ")";
    }

    private Shadow(float f, long j, long j2, float f2, int i) {
        this.radius = f;
        this.offset = j;
        this.color = j2;
        this.alpha = f2;
        this.blendMode = i;
    }

    /* renamed from: getRadius-D9Ej5fM, reason: not valid java name */
    public final float m8285getRadiusD9Ej5fM() {
        return this.radius;
    }

    /* renamed from: getOffset-RKDOV3M, reason: not valid java name */
    public final long m8284getOffsetRKDOV3M() {
        return this.offset;
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m8283getColor0d7_KjU() {
        return this.color;
    }

    /* renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public final int m8282getBlendMode0nO6VwU() {
        return this.blendMode;
    }

    /* compiled from: Shadow.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kyant/backdrop/shadow/Shadow$Companion;", "", "<init>", "()V", "Default", "Lcom/kyant/backdrop/shadow/Shadow;", "getDefault$annotations", "getDefault", "()Lcom/kyant/backdrop/shadow/Shadow;", "backdrop"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getDefault$annotations() {
        }

        private Companion() {
        }

        public final Shadow getDefault() {
            return Shadow.Default;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ Shadow(float r13, long r14, long r16, float r18, int r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r12 = this;
            r0 = r20 & 1
            if (r0 == 0) goto La
            r13 = 1103101952(0x41c00000, float:24.0)
            float r13 = androidx.compose.ui.unit.Dp.m7522constructorimpl(r13)
        La:
            r1 = r13
            r13 = r20 & 2
            if (r13 == 0) goto L34
            r13 = 0
            float r13 = androidx.compose.ui.unit.Dp.m7522constructorimpl(r13)
            r14 = 1086324736(0x40c00000, float:6.0)
            float r14 = r1 / r14
            float r14 = androidx.compose.ui.unit.Dp.m7522constructorimpl(r14)
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            long r2 = (long) r13
            int r13 = java.lang.Float.floatToRawIntBits(r14)
            long r13 = (long) r13
            r15 = 32
            long r2 = r2 << r15
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r13 = r13 & r4
            long r13 = r13 | r2
            long r14 = androidx.compose.ui.unit.DpOffset.m7578constructorimpl(r13)
        L34:
            r2 = r14
            r13 = r20 & 4
            if (r13 == 0) goto L4e
            androidx.compose.ui.graphics.Color$Companion r13 = androidx.compose.ui.graphics.Color.INSTANCE
            long r4 = r13.m4765getBlack0d7_KjU()
            r10 = 14
            r11 = 0
            r6 = 1036831949(0x3dcccccd, float:0.1)
            r7 = 0
            r8 = 0
            r9 = 0
            long r13 = androidx.compose.ui.graphics.Color.m4738copywmQWz5c$default(r4, r6, r7, r8, r9, r10, r11)
            r4 = r13
            goto L50
        L4e:
            r4 = r16
        L50:
            r13 = r20 & 8
            if (r13 == 0) goto L58
            r13 = 1065353216(0x3f800000, float:1.0)
            r6 = r13
            goto L5a
        L58:
            r6 = r18
        L5a:
            r13 = r20 & 16
            if (r13 == 0) goto L66
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r13 = androidx.compose.ui.graphics.drawscope.DrawScope.INSTANCE
            int r13 = r13.m5315getDefaultBlendMode0nO6VwU()
            r7 = r13
            goto L68
        L66:
            r7 = r19
        L68:
            r8 = 0
            r0 = r12
            r0.<init>(r1, r2, r4, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kyant.backdrop.shadow.Shadow.<init>(float, long, long, float, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
