package com.kyant.backdrop;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShapeProvider.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/kyant/backdrop/ShapeProvider;", "", "shapeBlock", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/Shape;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getShapeBlock", "()Lkotlin/jvm/functions/Function0;", "_shape", "_outline", "Landroidx/compose/ui/graphics/Outline;", "_size", "Landroidx/compose/ui/geometry/Size;", "J", "_layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "_density", "", "Ljava/lang/Float;", "innerShape", "getInnerShape", "()Landroidx/compose/ui/graphics/Shape;", "shape", "getShape", "backdrop"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ShapeProvider {
    public static final int $stable = 0;
    private Float _density;
    private LayoutDirection _layoutDirection;
    private Outline _outline;
    private Shape _shape;
    private long _size;
    private final Shape shape;
    private final Function0<Shape> shapeBlock;

    /* JADX WARN: Multi-variable type inference failed */
    public ShapeProvider(Function0<? extends Shape> shapeBlock) {
        Intrinsics.checkNotNullParameter(shapeBlock, "shapeBlock");
        this.shapeBlock = shapeBlock;
        this._size = Size.INSTANCE.m4571getUnspecifiedNHjbRc();
        this.shape = new Shape() { // from class: com.kyant.backdrop.ShapeProvider$shape$1
            /* JADX WARN: Code restructure failed: missing block: B:11:0x0057, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r7.getDensity()) == false) goto L13;
             */
            @Override // androidx.compose.ui.graphics.Shape
            /* renamed from: createOutline-Pq9zytI */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public androidx.compose.ui.graphics.Outline mo320createOutlinePq9zytI(long r4, androidx.compose.ui.unit.LayoutDirection r6, androidx.compose.ui.unit.Density r7) {
                /*
                    r3 = this;
                    java.lang.String r0 = "layoutDirection"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "density"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    com.kyant.backdrop.ShapeProvider r0 = com.kyant.backdrop.ShapeProvider.this
                    kotlin.jvm.functions.Function0 r0 = r0.getShapeBlock()
                    java.lang.Object r0 = r0.invoke()
                    androidx.compose.ui.graphics.Shape r0 = (androidx.compose.ui.graphics.Shape) r0
                    com.kyant.backdrop.ShapeProvider r1 = com.kyant.backdrop.ShapeProvider.this
                    androidx.compose.ui.graphics.Shape r1 = com.kyant.backdrop.ShapeProvider.access$get_shape$p(r1)
                    boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r1 != 0) goto L2d
                    com.kyant.backdrop.ShapeProvider r1 = com.kyant.backdrop.ShapeProvider.this
                    com.kyant.backdrop.ShapeProvider.access$set_shape$p(r1, r0)
                    com.kyant.backdrop.ShapeProvider r1 = com.kyant.backdrop.ShapeProvider.this
                    r2 = 0
                    com.kyant.backdrop.ShapeProvider.access$set_outline$p(r1, r2)
                L2d:
                    com.kyant.backdrop.ShapeProvider r1 = com.kyant.backdrop.ShapeProvider.this
                    androidx.compose.ui.graphics.Outline r1 = com.kyant.backdrop.ShapeProvider.access$get_outline$p(r1)
                    if (r1 == 0) goto L59
                    com.kyant.backdrop.ShapeProvider r1 = com.kyant.backdrop.ShapeProvider.this
                    long r1 = com.kyant.backdrop.ShapeProvider.access$get_size$p(r1)
                    boolean r1 = androidx.compose.ui.geometry.Size.m4559equalsimpl0(r1, r4)
                    if (r1 == 0) goto L59
                    com.kyant.backdrop.ShapeProvider r1 = com.kyant.backdrop.ShapeProvider.this
                    androidx.compose.ui.unit.LayoutDirection r1 = com.kyant.backdrop.ShapeProvider.access$get_layoutDirection$p(r1)
                    if (r1 != r6) goto L59
                    com.kyant.backdrop.ShapeProvider r1 = com.kyant.backdrop.ShapeProvider.this
                    java.lang.Float r1 = com.kyant.backdrop.ShapeProvider.access$get_density$p(r1)
                    float r2 = r7.getDensity()
                    boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                    if (r1 != 0) goto L79
                L59:
                    com.kyant.backdrop.ShapeProvider r1 = com.kyant.backdrop.ShapeProvider.this
                    com.kyant.backdrop.ShapeProvider.access$set_size$p(r1, r4)
                    com.kyant.backdrop.ShapeProvider r1 = com.kyant.backdrop.ShapeProvider.this
                    com.kyant.backdrop.ShapeProvider.access$set_layoutDirection$p(r1, r6)
                    com.kyant.backdrop.ShapeProvider r1 = com.kyant.backdrop.ShapeProvider.this
                    float r2 = r7.getDensity()
                    java.lang.Float r2 = java.lang.Float.valueOf(r2)
                    com.kyant.backdrop.ShapeProvider.access$set_density$p(r1, r2)
                    com.kyant.backdrop.ShapeProvider r1 = com.kyant.backdrop.ShapeProvider.this
                    androidx.compose.ui.graphics.Outline r4 = r0.mo320createOutlinePq9zytI(r4, r6, r7)
                    com.kyant.backdrop.ShapeProvider.access$set_outline$p(r1, r4)
                L79:
                    com.kyant.backdrop.ShapeProvider r3 = com.kyant.backdrop.ShapeProvider.this
                    androidx.compose.ui.graphics.Outline r3 = com.kyant.backdrop.ShapeProvider.access$get_outline$p(r3)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.kyant.backdrop.ShapeProvider$shape$1.mo320createOutlinePq9zytI(long, androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density):androidx.compose.ui.graphics.Outline");
            }
        };
    }

    public final Function0<Shape> getShapeBlock() {
        return this.shapeBlock;
    }

    public final Shape getInnerShape() {
        return this.shapeBlock.invoke();
    }

    public final Shape getShape() {
        return this.shape;
    }
}
