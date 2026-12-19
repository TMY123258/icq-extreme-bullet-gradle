package com.icq.wd.service;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.media3.exoplayer.Renderer;
import com.icq.wd.service.BallTrailView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: BallTrailView.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u0014H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/icq/wd/service/BallTrailView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "density", "", "points", "Ljava/util/ArrayList;", "Lcom/icq/wd/service/BallTrailView$Pt;", "Lkotlin/collections/ArrayList;", "lifeMs", "maxSegPx", "dotPaint", "Landroid/graphics/Paint;", "linePaint", "animator", "Landroid/animation/ValueAnimator;", "pushPoint", "", "x", "y", "ensureAnimating", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onDetachedFromWindow", "Pt", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BallTrailView extends View {
    public static final int $stable = 8;
    private ValueAnimator animator;
    private final float density;
    private final Paint dotPaint;
    private final float lifeMs;
    private final Paint linePaint;
    private final float maxSegPx;
    private final ArrayList<Pt> points;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BallTrailView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        float f = getResources().getDisplayMetrics().density;
        this.density = f;
        this.points = new ArrayList<>(96);
        this.lifeMs = 480.0f;
        this.maxSegPx = f * 90.0f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.dotPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.linePaint = paint2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BallTrailView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/icq/wd/service/BallTrailView$Pt;", "", "x", "", "y", "t", "", "<init>", "(FFJ)V", "getX", "()F", "getY", "getT", "()J", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class Pt {
        private final long t;
        private final float x;
        private final float y;

        public Pt(float f, float f2, long j) {
            this.x = f;
            this.y = f2;
            this.t = j;
        }

        public final long getT() {
            return this.t;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }
    }

    public final void pushPoint(float x, float y) {
        if (FloatingBallService.INSTANCE.getTrailEnabled()) {
            long currentTimeMillis = System.currentTimeMillis();
            Pt pt = (Pt) CollectionsKt.lastOrNull((List) this.points);
            if (pt != null) {
                if (currentTimeMillis - pt.getT() < 16) {
                    return;
                }
                float x2 = x - pt.getX();
                float y2 = y - pt.getY();
                float f = (x2 * x2) + (y2 * y2);
                float f2 = this.maxSegPx;
                if (f > f2 * f2) {
                    this.points.clear();
                }
            }
            this.points.add(new Pt(x, y, currentTimeMillis));
            if (this.points.size() > 96) {
                this.points.remove(0);
            }
            ensureAnimating();
        }
    }

    private final void ensureAnimating() {
        if (this.animator != null) {
            return;
        }
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.icq.wd.service.BallTrailView$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                BallTrailView.ensureAnimating$lambda$4$lambda$3(BallTrailView.this, ofFloat, valueAnimator);
            }
        });
        ofFloat.start();
        this.animator = ofFloat;
    }

    static final void ensureAnimating$lambda$4$lambda$3(final BallTrailView ballTrailView, ValueAnimator valueAnimator, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final long currentTimeMillis = System.currentTimeMillis();
        CollectionsKt.removeAll((List) ballTrailView.points, new Function1() { // from class: com.icq.wd.service.BallTrailView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BallTrailView.ensureAnimating$lambda$4$lambda$3$lambda$2(currentTimeMillis, ballTrailView, (BallTrailView.Pt) obj));
            }
        });
        if (ballTrailView.points.isEmpty()) {
            valueAnimator.cancel();
            ballTrailView.animator = null;
            ballTrailView.invalidate();
            return;
        }
        ballTrailView.invalidate();
    }

    static final boolean ensureAnimating$lambda$4$lambda$3$lambda$2(long j, BallTrailView ballTrailView, Pt it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((float) (j - it.getT())) > ballTrailView.lifeMs;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.points.isEmpty()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int size = this.points.size();
        int i = 1;
        while (true) {
            ArrayList<Pt> arrayList = this.points;
            if (i < size) {
                Pt pt = arrayList.get(i - 1);
                Intrinsics.checkNotNullExpressionValue(pt, "get(...)");
                Pt pt2 = pt;
                Pt pt3 = this.points.get(i);
                Intrinsics.checkNotNullExpressionValue(pt3, "get(...)");
                Pt pt4 = pt3;
                float coerceIn = 1.0f - RangesKt.coerceIn((currentTimeMillis - pt4.getT()) / this.lifeMs, 0.0f, 1.0f);
                this.linePaint.setStrokeWidth(((4.2f * coerceIn) + 1.4f) * this.density);
                float f = coerceIn * coerceIn;
                this.linePaint.setColor(Color.argb((int) (170.0f * f), 212, 175, 55));
                canvas.drawLine(pt2.getX(), pt2.getY(), pt4.getX(), pt4.getY(), this.linePaint);
                this.dotPaint.setColor(Color.argb((int) (235.0f * f), 255, 232, 163));
                canvas.drawCircle(pt4.getX(), pt4.getY(), ((coerceIn * 3.0f) + 1.2f) * this.density, this.dotPaint);
                i++;
            } else {
                Pt pt5 = (Pt) CollectionsKt.last((List) arrayList);
                float coerceIn2 = 1.0f - RangesKt.coerceIn((currentTimeMillis - pt5.getT()) / this.lifeMs, 0.0f, 1.0f);
                this.dotPaint.setColor(Color.argb((int) (90.0f * coerceIn2), 255, 232, 163));
                canvas.drawCircle(pt5.getX(), pt5.getY(), ((coerceIn2 * 9.0f) + 2.0f) * this.density, this.dotPaint);
                return;
            }
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.animator = null;
        this.points.clear();
    }
}
