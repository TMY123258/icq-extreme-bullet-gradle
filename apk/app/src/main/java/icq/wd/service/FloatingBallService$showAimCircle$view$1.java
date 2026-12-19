package com.icq.wd.service;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FloatingBallService.kt */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"com/icq/wd/service/FloatingBallService$showAimCircle$view$1", "Landroid/view/View;", "paint", "Landroid/graphics/Paint;", "pulseScale", "", "pulseAlpha", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FloatingBallService$showAimCircle$view$1 extends View {
    final /* synthetic */ int $extraPadding;
    private final Paint paint;
    private float pulseAlpha;
    private float pulseScale;
    final /* synthetic */ FloatingBallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingBallService$showAimCircle$view$1(FloatingBallService floatingBallService, int i) {
        super(floatingBallService);
        int i2;
        float dpToPx;
        this.this$0 = floatingBallService;
        this.$extraPadding = i;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        i2 = floatingBallService.aimCircleStrokeWidthDp;
        dpToPx = floatingBallService.dpToPx(i2);
        paint.setStrokeWidth(dpToPx);
        paint.setColor(Color.argb(200, 74, 144, 217));
        this.paint = paint;
        this.pulseScale = 1.0f;
        this.pulseAlpha = 1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.icq.wd.service.FloatingBallService$showAimCircle$view$1$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FloatingBallService$showAimCircle$view$1.lambda$2$lambda$1(FloatingBallService$showAimCircle$view$1.this, valueAnimator);
            }
        });
        ofFloat.start();
    }

    static final void lambda$2$lambda$1(FloatingBallService$showAimCircle$view$1 floatingBallService$showAimCircle$view$1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        floatingBallService$showAimCircle$view$1.pulseScale = (((Float) animatedValue).floatValue() * 0.3f) + 1.0f;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        floatingBallService$showAimCircle$view$1.pulseAlpha = 1.0f - ((Float) animatedValue2).floatValue();
        floatingBallService$showAimCircle$view$1.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        float dpToPx;
        int i2;
        int i3;
        float dpToPx2;
        float dpToPx3;
        int i4;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        FloatingBallService floatingBallService = this.this$0;
        i = floatingBallService.aimCircleStrokeWidthDp;
        dpToPx = floatingBallService.dpToPx(i);
        float min = ((Math.min(getWidth(), getHeight()) / 2.0f) - (dpToPx / 2.0f)) - this.$extraPadding;
        Paint paint = this.paint;
        i2 = this.this$0.aimCircleColor;
        paint.setColor(i2);
        canvas.drawCircle(width, height, min, this.paint);
        Paint paint2 = new Paint(1);
        i3 = this.this$0.aimCircleColor;
        paint2.setColor(i3);
        paint2.setAlpha(200);
        paint2.setStyle(Paint.Style.FILL);
        dpToPx2 = this.this$0.dpToPx(2.0f);
        canvas.drawCircle(width, height, dpToPx2, paint2);
        if (this.pulseAlpha > 0.01f) {
            Paint paint3 = new Paint(1);
            FloatingBallService floatingBallService2 = this.this$0;
            paint3.setStyle(Paint.Style.STROKE);
            dpToPx3 = floatingBallService2.dpToPx(1.5f);
            paint3.setStrokeWidth(dpToPx3);
            i4 = floatingBallService2.aimCircleColor;
            paint3.setColor(i4);
            paint3.setAlpha((int) (this.pulseAlpha * 120.0f));
            canvas.drawCircle(width, height, min * this.pulseScale, paint3);
        }
    }
}
