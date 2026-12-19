package com.icq.wd.service;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.icq.wd.ui.theme.AppFont;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: DynamicIslandView.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u00105\u001a\u0002062\u0006\u00107\u001a\u00020.J\u000e\u00109\u001a\u0002062\u0006\u0010:\u001a\u00020\u0007J\b\u0010;\u001a\u00020\rH\u0002J\b\u0010<\u001a\u00020\rH\u0002J\b\u0010=\u001a\u000206H\u0002J\u000e\u0010>\u001a\u0002062\u0006\u0010?\u001a\u00020\u0015J\u000e\u0010@\u001a\u0002062\u0006\u0010A\u001a\u00020\u0015J\u000e\u0010B\u001a\u0002062\u0006\u0010C\u001a\u00020\nJ\u000e\u0010D\u001a\u0002062\u0006\u0010C\u001a\u00020\nJ\b\u0010E\u001a\u00020\rH\u0002J\b\u0010F\u001a\u000206H\u0002J\u0010\u0010G\u001a\u0002062\u0006\u0010H\u001a\u00020IH\u0014J\u0010\u0010J\u001a\u0002062\u0006\u0010H\u001a\u00020IH\u0002J\u0010\u0010K\u001a\u0002062\u0006\u0010H\u001a\u00020IH\u0002J\u0018\u0010L\u001a\u0002062\u0006\u0010M\u001a\u00020\u00152\u0006\u0010N\u001a\u00020\u0015H\u0014J\b\u0010O\u001a\u000206H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/icq/wd/service/DynamicIslandView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "fpsText", "", "gpuText", "showFps", "", "showGpu", "density", "", "gradientOffset", "matrix", "Landroid/graphics/Matrix;", "textGradientShader", "Landroid/graphics/LinearGradient;", "borderShader", "borderShaderWidthKey", "", "rect", "Landroid/graphics/RectF;", "borderMatrix", "borderColors", "", "borderStops", "", "bgPaint", "Landroid/graphics/Paint;", "borderPaint", "dotPaint", "titlePaint", "labelPaint", "valuePaint", "dividerPaint", "pillHeight", "baseWidth", "getBaseWidth", "()F", "currentWidth", "widthAnimator", "Landroid/animation/ValueAnimator;", "flowAnimator", TtmlNode.TAG_STYLE, "Lcom/icq/wd/service/IslandStyle;", "styledRect", "styledDotPaint", "styledTitlePaint", "styledLabelPaint", "styledValuePaint", "styledDividerPaint", "setStyle", "", "newStyle", "fontId", "setFontId", TtmlNode.ATTR_ID, "styleExtra", "pillHeightPx", "startFlowAnimation", "setFps", "fps", "setGpu", "gpu", "toggleFps", "show", "toggleGpu", "targetWidth", "animateToTargetWidth", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawStyled", "drawClassic", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onDetachedFromWindow", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DynamicIslandView extends View {
    public static final int $stable = 8;
    private final Paint bgPaint;
    private final int[] borderColors;
    private final Matrix borderMatrix;
    private final Paint borderPaint;
    private LinearGradient borderShader;
    private int borderShaderWidthKey;
    private final float[] borderStops;
    private float currentWidth;
    private final float density;
    private final Paint dividerPaint;
    private final Paint dotPaint;
    private ValueAnimator flowAnimator;
    private String fontId;
    private String fpsText;
    private String gpuText;
    private float gradientOffset;
    private final Paint labelPaint;
    private final Matrix matrix;
    private final float pillHeight;
    private final RectF rect;
    private boolean showFps;
    private boolean showGpu;
    private IslandStyle style;
    private final Paint styledDividerPaint;
    private final Paint styledDotPaint;
    private final Paint styledLabelPaint;
    private final RectF styledRect;
    private final Paint styledTitlePaint;
    private final Paint styledValuePaint;
    private LinearGradient textGradientShader;
    private final Paint titlePaint;
    private final Paint valuePaint;
    private ValueAnimator widthAnimator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicIslandView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.fpsText = "60";
        this.gpuText = "45%";
        float f = getResources().getDisplayMetrics().density;
        this.density = f;
        this.matrix = new Matrix();
        this.borderShaderWidthKey = -1;
        this.rect = new RectF();
        this.borderMatrix = new Matrix();
        this.borderColors = new int[]{Color.parseColor("#D4AF37"), Color.parseColor("#FFF5D0"), Color.parseColor("#FFFFFF"), Color.parseColor("#FFD700"), Color.parseColor("#A37C1E"), Color.parseColor("#D4AF37")};
        this.borderStops = new float[]{0.0f, 0.25f, 0.45f, 0.65f, 0.85f, 1.0f};
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#000000"));
        paint.setStyle(Paint.Style.FILL);
        this.bgPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.parseColor("#D4AF37"));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f * 1.0f);
        this.borderPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.parseColor("#22C55E"));
        paint3.setStyle(Paint.Style.FILL);
        this.dotPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(-1);
        paint4.setTextSize(f * 11.0f);
        paint4.setTextAlign(Paint.Align.LEFT);
        paint4.setTypeface(Typeface.DEFAULT_BOLD);
        this.titlePaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(Color.parseColor("#9CA3AF"));
        paint5.setTextSize(f * 9.0f);
        paint5.setTextAlign(Paint.Align.LEFT);
        this.labelPaint = paint5;
        Paint paint6 = new Paint(1);
        paint6.setColor(-1);
        paint6.setTextSize(f * 10.0f);
        paint6.setTextAlign(Paint.Align.LEFT);
        paint6.setTypeface(Typeface.DEFAULT_BOLD);
        this.valuePaint = paint6;
        Paint paint7 = new Paint(1);
        paint7.setColor(Color.parseColor("#333333"));
        paint7.setStrokeWidth(f * 1.0f);
        this.dividerPaint = paint7;
        this.pillHeight = 36.0f * f;
        this.currentWidth = getBaseWidth();
        this.style = IslandStyle.CLASSIC;
        this.styledRect = new RectF();
        Paint paint8 = new Paint(1);
        paint8.setColor(Color.parseColor("#22C55E"));
        paint8.setStyle(Paint.Style.FILL);
        this.styledDotPaint = paint8;
        Paint paint9 = new Paint(1);
        paint9.setColor(-1);
        paint9.setTextSize(11.0f * f);
        paint9.setTextAlign(Paint.Align.LEFT);
        paint9.setTypeface(Typeface.DEFAULT_BOLD);
        this.styledTitlePaint = paint9;
        Paint paint10 = new Paint(1);
        paint10.setColor(Color.parseColor("#9CA3AF"));
        paint10.setTextSize(9.0f * f);
        paint10.setTextAlign(Paint.Align.LEFT);
        this.styledLabelPaint = paint10;
        Paint paint11 = new Paint(1);
        paint11.setColor(-1);
        paint11.setTextSize(10.0f * f);
        paint11.setTextAlign(Paint.Align.LEFT);
        paint11.setTypeface(Typeface.DEFAULT_BOLD);
        this.styledValuePaint = paint11;
        Paint paint12 = new Paint(1);
        paint12.setColor(Color.parseColor("#333333"));
        paint12.setStrokeWidth(f * 1.0f);
        this.styledDividerPaint = paint12;
        startFlowAnimation();
    }

    private final float getBaseWidth() {
        float f = this.density;
        return (14.0f * f) + (3.0f * f) + (f * 5.0f) + this.titlePaint.measureText("ICQ 极致子弹") + (this.density * 20.0f);
    }

    public final void setStyle(IslandStyle newStyle) {
        Intrinsics.checkNotNullParameter(newStyle, "newStyle");
        if (newStyle == this.style) {
            return;
        }
        this.style = newStyle;
        animateToTargetWidth();
        requestLayout();
        postInvalidate();
    }

    public final void setFontId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(id, this.fontId)) {
            return;
        }
        this.fontId = id;
        AppFont appFont = AppFont.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Typeface viewTypeface$default = AppFont.viewTypeface$default(appFont, context, false, 2, null);
        Typeface typeface = viewTypeface$default == null ? Typeface.DEFAULT_BOLD : viewTypeface$default;
        if (viewTypeface$default == null) {
            viewTypeface$default = Typeface.DEFAULT;
        }
        this.titlePaint.setTypeface(typeface);
        this.valuePaint.setTypeface(typeface);
        this.styledTitlePaint.setTypeface(typeface);
        this.styledValuePaint.setTypeface(typeface);
        this.labelPaint.setTypeface(viewTypeface$default);
        this.styledLabelPaint.setTypeface(viewTypeface$default);
        animateToTargetWidth();
        requestLayout();
        postInvalidate();
    }

    private final float styleExtra() {
        if (this.style == IslandStyle.CLASSIC) {
            return 0.0f;
        }
        return (RangesKt.coerceAtLeast(this.style.getInsetLeftDp() - 14.0f, 0.0f) + RangesKt.coerceAtLeast(this.style.getInsetRightDp() - 14.0f, 0.0f)) * this.density;
    }

    private final float pillHeightPx() {
        return this.style == IslandStyle.CLASSIC ? this.pillHeight : this.style.getPillHeightDp() * this.density;
    }

    private final void startFlowAnimation() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(3000L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.icq.wd.service.DynamicIslandView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DynamicIslandView.startFlowAnimation$lambda$13$lambda$12(DynamicIslandView.this, valueAnimator);
            }
        });
        ofFloat.start();
        this.flowAnimator = ofFloat;
    }

    static final void startFlowAnimation$lambda$13$lambda$12(DynamicIslandView dynamicIslandView, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        dynamicIslandView.gradientOffset = ((Float) animatedValue).floatValue();
        dynamicIslandView.postInvalidate();
    }

    public final void setFps(int fps) {
        String valueOf = String.valueOf(fps);
        if (Intrinsics.areEqual(valueOf, this.fpsText)) {
            return;
        }
        this.fpsText = valueOf;
        postInvalidate();
    }

    public final void setGpu(int gpu) {
        String str = gpu < 0 ? "—" : gpu + "%";
        if (Intrinsics.areEqual(str, this.gpuText)) {
            return;
        }
        this.gpuText = str;
        postInvalidate();
    }

    public final void toggleFps(boolean show) {
        this.showFps = show;
        animateToTargetWidth();
    }

    public final void toggleGpu(boolean show) {
        this.showGpu = show;
        animateToTargetWidth();
    }

    private final float targetWidth() {
        float measureText;
        float measureText2;
        float f;
        float f2;
        float styleExtra;
        if (this.showFps || this.showGpu) {
            float f3 = this.density;
            float measureText3 = (f3 * 14.0f) + (3.0f * f3) + (f3 * 5.0f) + this.titlePaint.measureText("ICQ 极致子弹");
            float f4 = this.density;
            float f5 = measureText3 + (f4 * 10.0f) + (f4 * 10.0f);
            boolean z = this.showFps;
            if (z && this.showGpu) {
                f = Math.max(this.labelPaint.measureText("FPS") + f5 + (this.density * 4.0f) + this.valuePaint.measureText(this.fpsText), f5 + this.labelPaint.measureText("GPU") + (this.density * 4.0f) + this.valuePaint.measureText(this.gpuText));
            } else {
                Paint paint = this.labelPaint;
                if (z) {
                    measureText = f5 + paint.measureText("FPS") + (this.density * 4.0f);
                    measureText2 = this.valuePaint.measureText(this.fpsText);
                } else {
                    measureText = f5 + paint.measureText("GPU") + (this.density * 4.0f);
                    measureText2 = this.valuePaint.measureText(this.gpuText);
                }
                f = measureText2 + measureText;
            }
            f2 = f + (this.density * 14.0f);
            styleExtra = styleExtra();
        } else {
            f2 = getBaseWidth();
            styleExtra = styleExtra();
        }
        return f2 + styleExtra;
    }

    private final void animateToTargetWidth() {
        ValueAnimator valueAnimator = this.widthAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.currentWidth, targetWidth());
        ofFloat.setDuration(350L);
        ofFloat.setInterpolator(new OvershootInterpolator(1.8f));
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.icq.wd.service.DynamicIslandView$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DynamicIslandView.animateToTargetWidth$lambda$15$lambda$14(DynamicIslandView.this, valueAnimator2);
            }
        });
        ofFloat.start();
        this.widthAnimator = ofFloat;
    }

    static final void animateToTargetWidth$lambda$15$lambda$14(DynamicIslandView dynamicIslandView, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        dynamicIslandView.currentWidth = ((Float) animatedValue).floatValue();
        dynamicIslandView.requestLayout();
        dynamicIslandView.postInvalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.style != IslandStyle.CLASSIC) {
            drawStyled(canvas);
        } else {
            drawClassic(canvas);
        }
    }

    private final void drawStyled(Canvas canvas) {
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float pillHeightPx = pillHeightPx();
        RectF rectF = this.styledRect;
        float f = this.currentWidth;
        float f2 = pillHeightPx / 2.0f;
        float f3 = height - f2;
        float f4 = height + f2;
        rectF.set(width - (f / 2.0f), f3, width + (f / 2.0f), f4);
        IslandStyleRenderer.INSTANCE.drawShell(canvas, this.style, this.styledRect, f2, this.gradientOffset, this.density);
        float f5 = this.styledRect.left;
        float insetLeftDp = this.style.getInsetLeftDp();
        float f6 = this.density;
        float f7 = f5 + (insetLeftDp * f6);
        float f8 = f6 * 3.0f;
        this.styledDotPaint.setColor(this.style.getDotColor());
        canvas.drawCircle(f7, height, f8, this.styledDotPaint);
        float f9 = f7 + f8 + (this.density * 5.0f);
        float measureText = this.styledTitlePaint.measureText("ICQ 极致子弹");
        this.styledTitlePaint.setColor(this.style.getTitleColor());
        this.styledTitlePaint.setShader(null);
        canvas.drawText("ICQ 极致子弹", f9, (this.styledTitlePaint.getTextSize() * 0.35f) + height, this.styledTitlePaint);
        if (this.showFps || this.showGpu) {
            float f10 = f9 + measureText;
            float f11 = this.density;
            float f12 = f10 + (f11 * 10.0f);
            float f13 = f12 + (10.0f * f11);
            float f14 = f11 * 4.0f;
            this.styledDividerPaint.setColor(this.style.getDividerColor());
            float f15 = this.density;
            canvas.drawLine(f12, f3 + (f15 * 6.0f), f12, f4 - (f15 * 6.0f), this.styledDividerPaint);
            this.styledLabelPaint.setColor(this.style.getLabelColor());
            this.styledValuePaint.setColor(this.style.getValueColor());
            boolean z = this.showFps;
            if (z && this.showGpu) {
                canvas.drawText("FPS", f13, height - (this.density * 3.0f), this.styledLabelPaint);
                canvas.drawText(this.fpsText, this.styledLabelPaint.measureText("FPS") + f13 + f14, height - (this.density * 2.0f), this.styledValuePaint);
                canvas.drawText("GPU", f13, (this.density * 11.0f) + height, this.styledLabelPaint);
                canvas.drawText(this.gpuText, f13 + this.styledLabelPaint.measureText("GPU") + f14, height + (this.density * 12.0f), this.styledValuePaint);
                return;
            }
            float f16 = this.density;
            if (z) {
                canvas.drawText("FPS", f13, height - (f16 * 3.0f), this.styledLabelPaint);
                canvas.drawText(this.fpsText, f13 + this.styledLabelPaint.measureText("FPS") + f14, height - (this.density * 2.0f), this.styledValuePaint);
            } else {
                canvas.drawText("GPU", f13, height - (f16 * 3.0f), this.styledLabelPaint);
                canvas.drawText(this.gpuText, f13 + this.styledLabelPaint.measureText("GPU") + f14, height - (this.density * 2.0f), this.styledValuePaint);
            }
        }
    }

    private final void drawClassic(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f = this.pillHeight;
        float f2 = f / 2.0f;
        RectF rectF = this.rect;
        float f3 = this.currentWidth;
        rectF.set(width - (f3 / 2.0f), height - (f / 2.0f), (f3 / 2.0f) + width, (f / 2.0f) + height);
        canvas.drawRoundRect(this.rect, f2, f2, this.bgPaint);
        float width2 = this.rect.width() * 1.8f;
        int width3 = (int) this.rect.width();
        if (this.borderShader == null || width3 != this.borderShaderWidthKey) {
            this.borderShaderWidthKey = width3;
            this.borderShader = new LinearGradient(this.rect.left, this.rect.top, this.rect.left + width2, this.rect.bottom, this.borderColors, this.borderStops, Shader.TileMode.REPEAT);
        }
        this.borderMatrix.setTranslate((-this.gradientOffset) * width2, 0.0f);
        LinearGradient linearGradient = this.borderShader;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(this.borderMatrix);
        }
        this.borderPaint.setShader(this.borderShader);
        canvas.drawRoundRect(this.rect, f2, f2, this.borderPaint);
        float f4 = this.density;
        float f5 = f4 * 3.0f;
        float f6 = (width - (this.currentWidth / 2.0f)) + (f4 * 14.0f);
        canvas.drawCircle(f6, height, f5, this.dotPaint);
        float measureText = this.titlePaint.measureText("ICQ 极致子弹");
        if (measureText > 0.0f) {
            float f7 = f6 + f5 + (this.density * 5.0f);
            float f8 = measureText * 2.0f;
            if (this.textGradientShader == null) {
                this.textGradientShader = new LinearGradient(0.0f, 0.0f, f8, 0.0f, new int[]{Color.parseColor("#FFE8A3"), Color.parseColor("#D4AF37"), Color.parseColor("#332810"), Color.parseColor("#FFF2C2"), Color.parseColor("#D4AF37"), Color.parseColor("#FFE8A3")}, new float[]{0.0f, 0.25f, 0.5f, 0.75f, 0.9f, 1.0f}, Shader.TileMode.REPEAT);
            }
            this.matrix.setTranslate((-this.gradientOffset) * f8, 0.0f);
            LinearGradient linearGradient2 = this.textGradientShader;
            if (linearGradient2 != null) {
                linearGradient2.setLocalMatrix(this.matrix);
            }
            this.titlePaint.setShader(this.textGradientShader);
            canvas.drawText("ICQ 极致子弹", f7, (this.titlePaint.getTextSize() * 0.35f) + height, this.titlePaint);
        }
        if (this.showFps || this.showGpu) {
            float measureText2 = f6 + f5 + (this.density * 5.0f) + this.titlePaint.measureText("ICQ 极致子弹");
            float f9 = this.density;
            float f10 = measureText2 + (f9 * 10.0f);
            float f11 = f10 + (10.0f * f9);
            float f12 = f9 * 4.0f;
            float f13 = this.pillHeight;
            canvas.drawLine(f10, (height - (f13 / 2.0f)) + (f9 * 6.0f), f10, ((f13 / 2.0f) + height) - (f9 * 6.0f), this.dividerPaint);
            boolean z = this.showFps;
            if (z && this.showGpu) {
                canvas.drawText("FPS", f11, height - (this.density * 3.0f), this.labelPaint);
                canvas.drawText(this.fpsText, this.labelPaint.measureText("FPS") + f11 + f12, height - (this.density * 2.0f), this.valuePaint);
                canvas.drawText("GPU", f11, (this.density * 11.0f) + height, this.labelPaint);
                canvas.drawText(this.gpuText, f11 + this.labelPaint.measureText("GPU") + f12, height + (this.density * 12.0f), this.valuePaint);
                return;
            }
            float f14 = this.density;
            if (z) {
                canvas.drawText("FPS", f11, height - (f14 * 3.0f), this.labelPaint);
                canvas.drawText(this.fpsText, f11 + this.labelPaint.measureText("FPS") + f12, height - (this.density * 2.0f), this.valuePaint);
            } else {
                canvas.drawText("GPU", f11, height - (f14 * 3.0f), this.labelPaint);
                canvas.drawText(this.gpuText, f11 + this.labelPaint.measureText("GPU") + f12, height - (this.density * 2.0f), this.valuePaint);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        float outPadDp = this.style.getOutPadDp() * 2.0f * this.density;
        setMeasuredDimension((int) (this.currentWidth + outPadDp), (int) (pillHeightPx() + outPadDp));
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.widthAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.flowAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }
}
