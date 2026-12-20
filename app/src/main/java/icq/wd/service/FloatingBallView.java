package com.icq.wd.service;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.icq.wd.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FloatingBallView.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u00106\u001a\u00020\u0019H\u0014J\u0010\u00107\u001a\u00020\u00192\u0006\u00108\u001a\u000209H\u0014J\u0010\u0010:\u001a\u0002022\u0006\u0010;\u001a\u00020<H\u0016J\u0010\u0010=\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\u0012H\u0002J\u000e\u0010?\u001a\u00020\u00192\u0006\u0010@\u001a\u00020\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dRL\u0010\u001e\u001a4\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010\u001dR\"\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001b\"\u0004\b.\u0010\u001dR\u000e\u0010/\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/icq/wd/service/FloatingBallView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "avatarBitmap", "Landroid/graphics/Bitmap;", "renderer", "Lcom/icq/wd/service/BallStyleRenderer;", "value", "Lcom/icq/wd/service/BallStyle;", TtmlNode.TAG_STYLE, "getStyle", "()Lcom/icq/wd/service/BallStyle;", "setStyle", "(Lcom/icq/wd/service/BallStyle;)V", "rotationDeg", "", "glowAlpha", "rotationAnim", "Landroid/animation/ValueAnimator;", "glowAnim", "onTap", "Lkotlin/Function0;", "", "getOnTap", "()Lkotlin/jvm/functions/Function0;", "setOnTap", "(Lkotlin/jvm/functions/Function0;)V", "onDragMoved", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "newX", "newY", "getOnDragMoved", "()Lkotlin/jvm/functions/Function2;", "setOnDragMoved", "(Lkotlin/jvm/functions/Function2;)V", "onDragStart", "getOnDragStart", "setOnDragStart", "onDragEnd", "getOnDragEnd", "setOnDragEnd", "downX", "downY", "isDragging", "", "downTime", "", "hasHapticked", "onDetachedFromWindow", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "dpToPx", "dp", "updateAvatar", "bitmap", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FloatingBallView extends View {
    public static final int $stable = 8;
    private Bitmap avatarBitmap;
    private long downTime;
    private float downX;
    private float downY;
    private float glowAlpha;
    private final ValueAnimator glowAnim;
    private boolean hasHapticked;
    private boolean isDragging;
    private Function0<Unit> onDragEnd;
    private Function2<? super Integer, ? super Integer, Unit> onDragMoved;
    private Function0<Unit> onDragStart;
    private Function0<Unit> onTap;
    private final BallStyleRenderer renderer;
    private final ValueAnimator rotationAnim;
    private float rotationDeg;
    private BallStyle style;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBallView(Context context) {
        super(context);
        Bitmap createBitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        this.renderer = new BallStyleRenderer();
        this.style = BallStyle.GOLD_GLASS;
        this.glowAlpha = 0.4f;
        Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.ball_avatar);
        if (decodeResource != null) {
            int i = (int) (getResources().getDisplayMetrics().density * 30.0f);
            createBitmap = Bitmap.createScaledBitmap(decodeResource, i, i, true);
            Intrinsics.checkNotNull(createBitmap);
        } else {
            createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNull(createBitmap);
        }
        this.avatarBitmap = createBitmap;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        ofFloat.setDuration(12000L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setRepeatCount(-1);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.icq.wd.service.FloatingBallView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FloatingBallView.lambda$1$lambda$0(FloatingBallView.this, valueAnimator);
            }
        });
        ofFloat.start();
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        this.rotationAnim = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.4f, 0.8f);
        ofFloat2.setDuration(2200L);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setRepeatMode(2);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.icq.wd.service.FloatingBallView$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FloatingBallView.lambda$3$lambda$2(FloatingBallView.this, valueAnimator);
            }
        });
        ofFloat2.start();
        Intrinsics.checkNotNullExpressionValue(ofFloat2, "apply(...)");
        this.glowAnim = ofFloat2;
    }

    public final BallStyle getStyle() {
        return this.style;
    }

    public final void setStyle(BallStyle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.style != value) {
            this.style = value;
            invalidate();
        }
    }

    public final Function0<Unit> getOnTap() {
        return this.onTap;
    }

    public final void setOnTap(Function0<Unit> function0) {
        this.onTap = function0;
    }

    public final Function2<Integer, Integer, Unit> getOnDragMoved() {
        return this.onDragMoved;
    }

    public final void setOnDragMoved(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.onDragMoved = function2;
    }

    public final Function0<Unit> getOnDragStart() {
        return this.onDragStart;
    }

    public final void setOnDragStart(Function0<Unit> function0) {
        this.onDragStart = function0;
    }

    public final Function0<Unit> getOnDragEnd() {
        return this.onDragEnd;
    }

    public final void setOnDragEnd(Function0<Unit> function0) {
        this.onDragEnd = function0;
    }

    static final void lambda$1$lambda$0(FloatingBallView floatingBallView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        floatingBallView.rotationDeg = ((Float) animatedValue).floatValue();
        floatingBallView.invalidate();
    }

    static final void lambda$3$lambda$2(FloatingBallView floatingBallView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        floatingBallView.glowAlpha = ((Float) animatedValue).floatValue();
        floatingBallView.invalidate();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.rotationAnim.cancel();
        this.glowAnim.cancel();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float min = Math.min(width, height) / 2.0f;
        float f = this.rotationDeg;
        this.renderer.draw(canvas, this.style, width / 2.0f, height / 2.0f, min, f, f * 3.0f, this.glowAlpha, this.avatarBitmap);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(event, "event");
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        int action = event.getAction();
        if (action == 0) {
            this.downX = event.getRawX();
            this.downY = event.getRawY();
            this.isDragging = false;
            this.downTime = System.currentTimeMillis();
            this.hasHapticked = false;
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                float rawX = event.getRawX() - this.downX;
                float rawY = event.getRawY() - this.downY;
                if (((float) Math.sqrt((rawX * rawX) + (rawY * rawY))) > dpToPx(5.0f)) {
                    if (!this.isDragging) {
                        this.isDragging = true;
                        Function0<Unit> function02 = this.onDragStart;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                    if (!this.hasHapticked) {
                        this.hasHapticked = true;
                        performHapticFeedback(0);
                    }
                    ViewGroup.LayoutParams layoutParams = getLayoutParams();
                    WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        int i = (int) (layoutParams2.x + rawX);
                        int i2 = (int) (layoutParams2.y + rawY);
                        layoutParams2.x = i;
                        layoutParams2.y = i2;
                        Function2<? super Integer, ? super Integer, Unit> function2 = this.onDragMoved;
                        if (function2 != null) {
                            function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
                        }
                    }
                    this.downX = event.getRawX();
                    this.downY = event.getRawY();
                }
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        if (!this.isDragging && System.currentTimeMillis() - this.downTime < 500) {
            performHapticFeedback(3);
            Function0<Unit> function03 = this.onTap;
            if (function03 != null) {
                function03.invoke();
            }
        } else if (this.isDragging && (function0 = this.onDragEnd) != null) {
            function0.invoke();
        }
        this.isDragging = false;
        ViewParent parent2 = getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(false);
        }
        return true;
    }

    private final float dpToPx(float dp) {
        return dp * getResources().getDisplayMetrics().density;
    }

    public final void updateAvatar(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int dpToPx = (int) dpToPx(30.0f);
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, dpToPx, dpToPx, true);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
        this.avatarBitmap = createScaledBitmap;
        invalidate();
    }
}
