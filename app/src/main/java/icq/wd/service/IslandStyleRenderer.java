package com.icq.wd.service;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import androidx.core.view.ViewCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.TsExtractor;
import cd.s4;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: IslandStyle.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J6\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000eJ6\u0010!\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000eJ0\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010)\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010*\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010+\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010,\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010-\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010.\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010/\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u00100\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u00101\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u00102\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u00103\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u00104\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u00105\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u00106\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u00107\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u00108\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u00109\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010:\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010;\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010<\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010=\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010>\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J0\u0010?\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/icq/wd/service/IslandStyleRenderer;", "", "<init>", "()V", "fill", "Landroid/graphics/Paint;", "line", "tmpRect", "Landroid/graphics/RectF;", "tmpMatrix", "Landroid/graphics/Matrix;", "tmpPath", "Landroid/graphics/Path;", "fast", "", TtmlNode.TAG_P, "n", "pulse", "cycles", "alpha", "", TtmlNode.ATTR_TTS_COLOR, "a", "drawShell", "", "canvas", "Landroid/graphics/Canvas;", TtmlNode.TAG_STYLE, "Lcom/icq/wd/service/IslandStyle;", "rect", "radius", "phase", "density", "drawPreview", "w", "h", "drawClassicShell", s4.c, "r", "rad", "d", "drawNeon", "drawFlame", "drawAurora", "drawMatrix", "drawFrost", "drawCyber", "drawRainbow", "drawGold", "drawGalaxy", "drawEmber", "drawOcean", "drawEqualizer", "drawWave", "drawRadar", "drawHalo", "drawSplit", "drawHex", "drawLcd", "drawMinimal", "drawDash", "drawPrism", "drawOrbit", "drawPulse", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class IslandStyleRenderer {
    public static final int $stable;
    public static final IslandStyleRenderer INSTANCE = new IslandStyleRenderer();
    private static final Paint fill;
    private static final Paint line;
    private static final Matrix tmpMatrix;
    private static final Path tmpPath;
    private static final RectF tmpRect;

    /* compiled from: IslandStyle.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IslandStyle.values().length];
            try {
                iArr[IslandStyle.CLASSIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IslandStyle.NEON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IslandStyle.FLAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IslandStyle.AURORA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IslandStyle.MATRIX.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IslandStyle.FROST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IslandStyle.CYBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[IslandStyle.RAINBOW.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[IslandStyle.GOLD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[IslandStyle.GALAXY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[IslandStyle.EMBER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[IslandStyle.OCEAN.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[IslandStyle.EQUALIZER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[IslandStyle.WAVE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[IslandStyle.RADAR.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[IslandStyle.HALO.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[IslandStyle.SPLIT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[IslandStyle.HEX.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[IslandStyle.LCD.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[IslandStyle.MINIMAL.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[IslandStyle.DASH.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[IslandStyle.PRISM.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[IslandStyle.ORBIT.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[IslandStyle.PULSE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final float fast(float p, float n) {
        return (p * n) % 1.0f;
    }

    private IslandStyleRenderer() {
    }

    static {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        fill = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        line = paint2;
        tmpRect = new RectF();
        tmpMatrix = new Matrix();
        tmpPath = new Path();
        $stable = 8;
    }

    private final float pulse(float p, float cycles) {
        return (((float) Math.sin(((p * 3.141592653589793d) * 2.0d) * cycles)) + 1.0f) / 2.0f;
    }

    private final int alpha(int color, int a) {
        return (RangesKt.coerceIn(a, 0, 255) << 24) | (color & ViewCompat.MEASURED_SIZE_MASK);
    }

    public final void drawShell(Canvas canvas, IslandStyle style, RectF rect, float radius, float phase, float density) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(rect, "rect");
        Paint paint = fill;
        paint.setShader(null);
        paint.setPathEffect(null);
        Paint paint2 = line;
        paint2.setShader(null);
        paint2.setPathEffect(null);
        paint2.setStrokeWidth(1.2f * density);
        switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
            case 1:
                drawClassicShell(canvas, rect, radius, phase, density);
                break;
            case 2:
                drawNeon(canvas, rect, radius, phase, density);
                break;
            case 3:
                drawFlame(canvas, rect, radius, phase, density);
                break;
            case 4:
                drawAurora(canvas, rect, radius, phase, density);
                break;
            case 5:
                drawMatrix(canvas, rect, radius, phase, density);
                break;
            case 6:
                drawFrost(canvas, rect, radius, phase, density);
                break;
            case 7:
                drawCyber(canvas, rect, radius, phase, density);
                break;
            case 8:
                drawRainbow(canvas, rect, radius, phase, density);
                break;
            case 9:
                drawGold(canvas, rect, radius, phase, density);
                break;
            case 10:
                drawGalaxy(canvas, rect, radius, phase, density);
                break;
            case 11:
                drawEmber(canvas, rect, radius, phase, density);
                break;
            case 12:
                drawOcean(canvas, rect, radius, phase, density);
                break;
            case 13:
                drawEqualizer(canvas, rect, radius, phase, density);
                break;
            case 14:
                drawWave(canvas, rect, radius, phase, density);
                break;
            case 15:
                drawRadar(canvas, rect, radius, phase, density);
                break;
            case 16:
                drawHalo(canvas, rect, radius, phase, density);
                break;
            case 17:
                drawSplit(canvas, rect, radius, phase, density);
                break;
            case 18:
                drawHex(canvas, rect, radius, phase, density);
                break;
            case 19:
                drawLcd(canvas, rect, radius, phase, density);
                break;
            case 20:
                drawMinimal(canvas, rect, radius, phase, density);
                break;
            case 21:
                drawDash(canvas, rect, radius, phase, density);
                break;
            case 22:
                drawPrism(canvas, rect, radius, phase, density);
                break;
            case 23:
                drawOrbit(canvas, rect, radius, phase, density);
                break;
            case 24:
                drawPulse(canvas, rect, radius, phase, density);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        paint.setShader(null);
        paint2.setShader(null);
        paint2.setPathEffect(null);
    }

    public final void drawPreview(Canvas canvas, IslandStyle style, float w, float h, float phase, float density) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(style, "style");
        float min = Math.min(style.getPillHeightDp(), 30.0f) * density;
        float f = 6.0f * density;
        RectF rectF = new RectF(f, (h - min) / 2.0f, w - f, (h + min) / 2.0f);
        drawShell(canvas, style, rectF, min / 2.0f, phase, density);
        float centerY = rectF.centerY();
        float pillHeightDp = min / (style.getPillHeightDp() * density);
        float insetLeftDp = style.getInsetLeftDp() * density * pillHeightDp;
        float insetRightDp = style.getInsetRightDp() * density * pillHeightDp;
        float f2 = 0.075f * min;
        Paint paint = fill;
        paint.setShader(null);
        paint.setColor(style.getDotColor());
        canvas.drawCircle(rectF.left + insetLeftDp, centerY, f2, paint);
        float f3 = 0.14f * min;
        float coerceAtLeast = RangesKt.coerceAtLeast((rectF.width() - insetLeftDp) - insetRightDp, 20.0f * density) * 0.42f;
        float f4 = rectF.left + insetLeftDp + (f2 * 2.6f);
        paint.setColor(alpha(style.getTitleColor(), 225));
        RectF rectF2 = tmpRect;
        float f5 = 1.9f * f3;
        float f6 = f3 * 0.5f;
        rectF2.set(f4, centerY - f5, f4 + coerceAtLeast, centerY - f6);
        float f7 = f3 / 2.0f;
        canvas.drawRoundRect(rectF2, f7, f7, paint);
        paint.setColor(alpha(style.getLabelColor(), 170));
        rectF2.set(f4, centerY + f6, (coerceAtLeast * 0.62f) + f4, f5 + centerY);
        canvas.drawRoundRect(rectF2, f7, f7, paint);
        float f8 = rectF.right - insetRightDp;
        paint.setColor(alpha(style.getValueColor(), 215));
        float f9 = f3 * 0.75f;
        rectF2.set(f8 - (min * 0.5f), centerY - f9, f8, centerY + f9);
        canvas.drawRoundRect(rectF2, f7, f7, paint);
    }

    private final void drawClassicShell(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-16777216);
        c.drawRoundRect(r, rad, rad, paint);
        float width = r.width() * 1.8f;
        LinearGradient linearGradient = new LinearGradient(r.left, r.top, r.left + width, r.bottom, new int[]{Color.parseColor("#D4AF37"), Color.parseColor("#FFF5D0"), Color.parseColor("#FFFFFF"), Color.parseColor("#FFD700"), Color.parseColor("#A37C1E"), Color.parseColor("#D4AF37")}, new float[]{0.0f, 0.25f, 0.45f, 0.65f, 0.85f, 1.0f}, Shader.TileMode.REPEAT);
        Matrix matrix = tmpMatrix;
        matrix.setTranslate((-p) * width, 0.0f);
        linearGradient.setLocalMatrix(matrix);
        Paint paint2 = line;
        paint2.setShader(linearGradient);
        paint2.setStrokeWidth(1.0f * d);
        c.drawRoundRect(r, rad, rad, paint2);
        paint2.setShader(null);
    }

    private final void drawNeon(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-16447475);
        c.drawRoundRect(r, rad, rad, paint);
        float pulse = pulse(p, 1.0f);
        Paint paint2 = line;
        paint2.setStrokeWidth(5.0f * d);
        paint2.setColor(alpha(-14494738, (int) (24.0f + (30.0f * pulse))));
        c.drawRoundRect(r, rad, rad, paint2);
        paint2.setStrokeWidth(2.4f * d);
        paint2.setColor(alpha(-9967367, (int) (110.0f + (100.0f * pulse))));
        c.drawRoundRect(r, rad, rad, paint2);
        paint2.setStrokeWidth(d * 1.1f);
        paint2.setColor(-5901316);
        c.drawRoundRect(r, rad, rad, paint2);
    }

    private final void drawFlame(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setShader(new LinearGradient(0.0f, r.top, 0.0f, r.bottom, new int[]{-15070720, -13759488, -15070720}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawRoundRect(r, rad, rad, paint);
        paint.setShader(null);
        float width = r.width() * 1.5f;
        LinearGradient linearGradient = new LinearGradient(r.left, 0.0f, r.left + width, 0.0f, new int[]{-49920, -11443, -38144, -49920}, (float[]) null, Shader.TileMode.REPEAT);
        Matrix matrix = tmpMatrix;
        matrix.setTranslate((-p) * width, 0.0f);
        linearGradient.setLocalMatrix(matrix);
        Paint paint2 = line;
        paint2.setShader(linearGradient);
        paint2.setStrokeWidth(1.6f * d);
        c.drawRoundRect(r, rad, rad, paint2);
        paint2.setShader(null);
        for (int i = 0; i < 2; i++) {
            float f = i;
            float fast = fast((0.5f * f) + p, 2.0f);
            float width2 = r.left + (r.width() * ((f * 0.4f) + 0.3f));
            float height = r.bottom - ((r.height() * fast) * 0.9f);
            Paint paint3 = fill;
            float f2 = 1.0f - fast;
            paint3.setColor(alpha(-28117, (int) (190.0f * f2)));
            c.drawCircle(width2, height, (f2 + 1.0f) * d, paint3);
        }
    }

    private final void drawAurora(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setShader(new LinearGradient(0.0f, r.top, 0.0f, r.bottom, new int[]{-16116704, -15988200}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawRoundRect(r, rad, rad, paint);
        paint.setShader(null);
        SweepGradient sweepGradient = new SweepGradient(r.centerX(), r.centerY(), new int[]{0, alpha(-13315175, 150), alpha(-7643914, 150), alpha(-1292135, 150), 0}, (float[]) null);
        Matrix matrix = tmpMatrix;
        matrix.setRotate(p * 360.0f, r.centerX(), r.centerY());
        sweepGradient.setLocalMatrix(matrix);
        Paint paint2 = line;
        paint2.setShader(sweepGradient);
        paint2.setStrokeWidth(d * 2.2f);
        c.drawRoundRect(r, rad, rad, paint2);
        paint2.setShader(null);
    }

    private final void drawMatrix(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-16644606);
        c.drawRoundRect(r, rad, rad, paint);
        line.setStrokeWidth(1.0f * d);
        for (int i = 0; i < 6; i++) {
            float f = i;
            float fast = fast((0.17f * f) + p, (((i % 3) * 0.25f) + 0.6f) * 2.0f);
            float width = r.left + (r.width() * ((f * 0.16f) + 0.1f));
            float height = r.top + (r.height() * fast);
            float coerceAtMost = RangesKt.coerceAtMost(r.height() * 0.42f, r.bottom - height);
            Paint paint2 = line;
            paint2.setColor(alpha(-11870592, (int) (60.0f + (fast * 150.0f))));
            c.drawLine(width, height, width, coerceAtMost + height, paint2);
        }
        Paint paint3 = line;
        paint3.setColor(-15445203);
        paint3.setStrokeWidth(1.1f * d);
        c.drawRoundRect(r, rad, rad, paint3);
    }

    private final void drawFrost(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setShader(new LinearGradient(0.0f, r.top, 0.0f, r.bottom, new int[]{-16116190, -15784906}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawRoundRect(r, rad, rad, paint);
        paint.setShader(null);
        float width = r.width();
        LinearGradient linearGradient = new LinearGradient(r.left, r.top, r.left + width, r.bottom, new int[]{-1, -8530948, -1}, (float[]) null, Shader.TileMode.REPEAT);
        Matrix matrix = tmpMatrix;
        matrix.setTranslate((-fast(p, 1.0f)) * width, 0.0f);
        linearGradient.setLocalMatrix(matrix);
        Paint paint2 = line;
        paint2.setShader(linearGradient);
        paint2.setStrokeWidth(1.4f * d);
        c.drawRoundRect(r, rad, rad, paint2);
        paint2.setShader(null);
        for (int i = 0; i < 4; i++) {
            float pulse = pulse(p, ((i % 3) * 0.5f) + 1.0f);
            float width2 = r.left + (r.width() * ((i * 0.2f) + 0.2f));
            float height = r.top + (r.height() * (i % 2 == 0 ? 0.3f : 0.7f));
            Paint paint3 = fill;
            paint3.setColor(alpha(-1, (int) (210.0f * pulse)));
            c.drawCircle(width2, height, ((pulse * 0.8f) + 0.8f) * d, paint3);
        }
    }

    private final void drawCyber(Canvas c, RectF r, float rad, float p, float d) {
        Canvas canvas = c;
        Paint paint = fill;
        paint.setColor(-16120810);
        canvas.drawRoundRect(r, rad, rad, paint);
        float width = r.width() * 2.0f;
        int i = -53867;
        int i2 = -16715521;
        LinearGradient linearGradient = new LinearGradient(r.left, 0.0f, r.left + width, 0.0f, new int[]{-53867, -16715521, -53867, -16715521}, (float[]) null, Shader.TileMode.REPEAT);
        Matrix matrix = tmpMatrix;
        matrix.setTranslate((-fast(p, 2.0f)) * width, 0.0f);
        linearGradient.setLocalMatrix(matrix);
        Paint paint2 = line;
        paint2.setShader(linearGradient);
        paint2.setStrokeWidth(1.6f * d);
        canvas.drawRoundRect(r, rad, rad, paint2);
        paint2.setShader(null);
        int i3 = 0;
        while (i3 < 2) {
            Object r4 = null;
            float f = (((int) ((p * 6.0f) + (3.0f * r4))) % 6) / 6.0f;
            float height = r.top + (r.height() * ((i3 * 0.42f) + 0.28f + (0.08f * f)));
            float width2 = r.left + (r.width() * ((f * 0.55f) + 0.12f));
            Paint paint3 = fill;
            paint3.setColor(i3 == 0 ? alpha(i, 170) : alpha(i2, 170));
            canvas.drawRect(width2, height, RangesKt.coerceAtMost((r.width() * 0.16f) + width2, r.right), (1.4f * d) + height, paint3);
            i3++;
            canvas = c;
            i = i;
            i2 = i2;
        }
    }

    private final void drawRainbow(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-16448251);
        c.drawRoundRect(r, rad, rad, paint);
        SweepGradient sweepGradient = new SweepGradient(r.centerX(), r.centerY(), new int[]{-50384, -27392, -13312, -13318311, -16726017, -10987818, -53867, -50384}, (float[]) null);
        Matrix matrix = tmpMatrix;
        matrix.setRotate(p * 360.0f, r.centerX(), r.centerY());
        sweepGradient.setLocalMatrix(matrix);
        Paint paint2 = line;
        paint2.setShader(sweepGradient);
        paint2.setStrokeWidth(1.8f * d);
        c.drawRoundRect(r, rad, rad, paint2);
        paint2.setShader(null);
        paint2.setColor(alpha(-1, 70));
        paint2.setStrokeWidth(0.8f * d);
        RectF rectF = tmpRect;
        float f = d * 1.6f;
        rectF.set(r.left + f, r.top + f, r.right - f, r.bottom - f);
        float f2 = rad - f;
        c.drawRoundRect(rectF, RangesKt.coerceAtLeast(f2, 0.0f), RangesKt.coerceAtLeast(f2, 0.0f), paint2);
    }

    private final void drawGold(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setShader(new LinearGradient(0.0f, r.top, 0.0f, r.bottom, new int[]{-12965112, -15265533}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawRoundRect(r, rad, rad, paint);
        paint.setShader(null);
        Paint paint2 = line;
        paint2.setColor(-667551);
        paint2.setStrokeWidth(1.6f * d);
        c.drawRoundRect(r, rad, rad, paint2);
        paint2.setColor(alpha(-8758254, (int) (150.0f + (80.0f * pulse(p, 1.0f)))));
        paint2.setStrokeWidth(0.8f * d);
        RectF rectF = tmpRect;
        float f = d * 2.4f;
        rectF.set(r.left + f, r.top + f, r.right - f, r.bottom - f);
        float coerceAtLeast = RangesKt.coerceAtLeast(rad - f, 0.0f);
        c.drawRoundRect(rectF, coerceAtLeast, coerceAtLeast, paint2);
    }

    private final void drawGalaxy(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setShader(new RadialGradient(r.centerX(), r.centerY(), r.width() * 0.7f, new int[]{-15462349, -16448753}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawRoundRect(r, rad, rad, paint);
        paint.setShader(null);
        for (int i = 0; i < 5; i++) {
            float pulse = pulse(p, ((i % 3) * 0.6f) + 1.0f);
            float width = r.left + (r.width() * ((i * 0.18f) + 0.14f));
            float height = r.top + (r.height() * (i % 2 == 0 ? 0.3f : 0.72f));
            Paint paint2 = fill;
            paint2.setColor(alpha(-1, (int) (235.0f * pulse)));
            c.drawCircle(width, height, ((pulse * 0.9f) + 0.7f) * d, paint2);
        }
        Paint paint3 = line;
        paint3.setColor(alpha(-7643914, 180));
        paint3.setStrokeWidth(d * 1.2f);
        c.drawRoundRect(r, rad, rad, paint3);
    }

    private final void drawEmber(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-15464699);
        c.drawRoundRect(r, rad, rad, paint);
        line.setStrokeWidth(1.2f * d);
        for (int i = 0; i < 3; i++) {
            float f = i;
            float pulse = (pulse(p, (0.33f * f) + 1.0f) * 0.6f) + 0.4f;
            Paint paint2 = line;
            paint2.setColor(alpha(-42465, (int) (pulse * 210.0f)));
            float width = r.left + (r.width() * ((f * 0.28f) + 0.22f));
            Path path = tmpPath;
            path.reset();
            float f2 = 3.0f * d;
            path.moveTo(width, r.top + f2);
            path.lineTo((6.0f * d) + width, r.top + (r.height() * 0.45f));
            path.lineTo(width - (2.0f * d), r.bottom - f2);
            c.drawPath(path, paint2);
        }
        Paint paint3 = line;
        paint3.setColor(-8443378);
        paint3.setStrokeWidth(d * 1.0f);
        c.drawRoundRect(r, rad, rad, paint3);
    }

    private final void drawOcean(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setShader(new LinearGradient(0.0f, r.top, 0.0f, r.bottom, new int[]{-16506837, -16643054}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawRoundRect(r, rad, rad, paint);
        paint.setShader(null);
        for (int i = 0; i < 4; i++) {
            float f = i;
            float fast = fast((0.25f * f) + p, 1.5f);
            float width = r.left + (r.width() * ((f * 0.22f) + 0.18f));
            float height = r.bottom - ((r.height() * fast) * 0.88f);
            Paint paint2 = fill;
            paint2.setColor(alpha(-8530948, (int) (((1.0f - fast) * 150.0f) + 40.0f)));
            c.drawCircle(width, height, (((i % 2) * 0.5f) + 0.9f) * d, paint2);
        }
        Paint paint3 = line;
        paint3.setColor(alpha(-14494738, 150));
        paint3.setStrokeWidth(d * 1.2f);
        c.drawRoundRect(r, rad, rad, paint3);
    }

    private final void drawEqualizer(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-16448251);
        c.drawRoundRect(r, rad, rad, paint);
        float width = r.width() / 20.400002f;
        float f = r.bottom - (4.0f * d);
        float height = r.height() * 0.34f;
        for (int i = 0; i < 12; i++) {
            float abs = ((Math.abs((float) Math.sin((fast(p, 2.0f) * 3.141592653589793d * 2.0d) + (i * 0.7d))) * 0.7f) + 0.3f) * height;
            float width2 = r.left + (r.width() * ((i + 0.5f) / 12.0f));
            Paint paint2 = fill;
            paint2.setColor(i % 2 == 0 ? alpha(-14498466, 210) : alpha(-16718337, 190));
            RectF rectF = tmpRect;
            float f2 = width / 2.0f;
            rectF.set(width2 - f2, f - abs, width2 + f2, f);
            c.drawRoundRect(rectF, f2, f2, paint2);
        }
        Paint paint3 = line;
        paint3.setColor(alpha(-14498466, 150));
        paint3.setStrokeWidth(1.0f * d);
        c.drawRoundRect(r, rad, rad, paint3);
    }

    private final void drawWave(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-16579832);
        c.drawRoundRect(r, rad, rad, paint);
        float height = r.top + (r.height() * 0.72f);
        float height2 = r.height() * 0.16f;
        tmpPath.reset();
        for (int i = 0; i < 25; i++) {
            float width = r.left + (r.width() * (i / 24.0f));
            Object r3 = null;
            float sin = (((float) Math.sin(((r3 * 2.5f) + p) * 3.141592653589793d * 2.0d)) * height2) + height;
            Path path = tmpPath;
            if (i == 0) {
                path.moveTo(width, sin);
            } else {
                path.lineTo(width, sin);
            }
        }
        Paint paint2 = line;
        paint2.setColor(alpha(-13058568, 90));
        paint2.setStrokeWidth(3.2f * d);
        Path path2 = tmpPath;
        c.drawPath(path2, paint2);
        paint2.setColor(-13058568);
        paint2.setStrokeWidth(1.4f * d);
        c.drawPath(path2, paint2);
        paint2.setColor(alpha(-13058568, 100));
        paint2.setStrokeWidth(d * 1.0f);
        c.drawRoundRect(r, rad, rad, paint2);
    }

    private final void drawRadar(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-16643578);
        c.drawRoundRect(r, rad, rad, paint);
        float height = r.height() * 0.44f;
        float centerX = r.centerX();
        float centerY = r.centerY();
        RectF rectF = tmpRect;
        rectF.set(centerX - height, centerY - height, centerX + height, centerY + height);
        paint.setColor(alpha(-16718218, (int) (26.0f + (pulse(p, 1.0f) * 26.0f))));
        float f = p * 360.0f;
        c.drawArc(rectF, f, 300.0f, true, paint);
        Paint paint2 = line;
        paint2.setColor(alpha(-16718218, 80));
        paint2.setStrokeWidth(0.8f * d);
        c.drawOval(rectF, paint2);
        c.drawCircle(centerX, centerY, height * 0.6f, paint2);
        paint2.setColor(alpha(-16718218, 190));
        paint2.setStrokeWidth(1.4f * d);
        c.drawArc(rectF, f, 300.0f, false, paint2);
        paint2.setColor(alpha(-16040658, 200));
        paint2.setStrokeWidth(d * 1.0f);
        c.drawRoundRect(r, rad, rad, paint2);
    }

    private final void drawHalo(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-16777216);
        c.drawRoundRect(r, rad, rad, paint);
        float pulse = pulse(p, 1.0f);
        for (int i = 4; i > 0; i--) {
            float f = i;
            float f2 = 1.7f * f * d;
            RectF rectF = tmpRect;
            rectF.set(r.left - f2, r.top - f2, r.right + f2, r.bottom + f2);
            Paint paint2 = line;
            paint2.setStrokeWidth((3.4f - (f * 0.55f)) * d);
            paint2.setColor(alpha(-5796870, (int) ((((pulse * 0.12d) + 0.16d) * 230.0d) / i)));
            float f3 = f2 + rad;
            c.drawRoundRect(rectF, f3, f3, paint2);
        }
        Paint paint3 = line;
        paint3.setStrokeWidth(d * 1.3f);
        paint3.setColor(alpha(-3885571, (int) (110.0f + (120.0f * pulse))));
        c.drawRoundRect(r, rad, rad, paint3);
    }

    private final void drawSplit(Canvas c, RectF r, float rad, float p, float d) {
        float height = r.height() * 0.8f;
        float height2 = r.height() * 0.18f;
        RectF rectF = tmpRect;
        rectF.set(r.left, r.top, (r.right - height) - height2, r.bottom);
        Paint paint = fill;
        paint.setShader(new LinearGradient(0.0f, r.top, 0.0f, r.bottom, new int[]{-16250870, -16579836}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawRoundRect(rectF, rad, rad, paint);
        paint.setShader(null);
        Paint paint2 = line;
        paint2.setColor(alpha(-2838729, 200));
        paint2.setStrokeWidth(1.2f * d);
        c.drawRoundRect(rectF, rad, rad, paint2);
        RectF rectF2 = new RectF(r.right - height, r.top, r.right, r.bottom);
        paint.setShader(new LinearGradient(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, new int[]{-757066, -5745161}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawRoundRect(rectF2, rad, rad, paint);
        paint.setShader(null);
        float pulse = pulse(p, 2.0f);
        paint.setColor(alpha(-1, (int) (150.0f + (105.0f * pulse))));
        c.drawCircle(rectF2.centerX(), rectF2.centerY(), height * ((pulse * 0.06f) + 0.14f), paint);
    }

    private final void drawHex(Canvas c, RectF r, float rad, float p, float d) {
        float height = r.height() * 0.34f;
        Path path = tmpPath;
        path.reset();
        path.moveTo(r.left + height, r.top);
        path.lineTo(r.right - height, r.top);
        path.lineTo(r.right, r.centerY());
        path.lineTo(r.right - height, r.bottom);
        path.lineTo(r.left + height, r.bottom);
        path.lineTo(r.left, r.centerY());
        path.close();
        Paint paint = fill;
        paint.setShader(new LinearGradient(0.0f, r.top, 0.0f, r.bottom, new int[]{-16117224, -16446962}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawPath(path, paint);
        paint.setShader(null);
        Paint paint2 = line;
        paint2.setColor(alpha(-16718337, (int) (170.0f + (70.0f * pulse(p, 1.0f)))));
        paint2.setStrokeWidth(1.4f * d);
        c.drawPath(path, paint2);
        paint2.setColor(alpha(-16718337, 70));
        paint2.setStrokeWidth(d * 0.8f);
        c.drawLine(r.left + height, r.centerY(), r.right - height, r.centerY(), paint2);
    }

    private final void drawLcd(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-15779825);
        c.drawRoundRect(r, rad, rad, paint);
        int save = c.save();
        Path path = tmpPath;
        path.reset();
        path.addRoundRect(r, rad, rad, Path.Direction.CW);
        c.clipPath(path);
        Paint paint2 = line;
        paint2.setColor(alpha(-14791394, 210));
        paint2.setStrokeWidth(0.7f * d);
        float f = d * 4.0f;
        for (float f2 = r.left; f2 < r.right; f2 += f) {
            c.drawLine(f2, r.top, f2, r.bottom, line);
        }
        for (float f3 = r.top; f3 < r.bottom; f3 += f) {
            c.drawLine(r.left, f3, r.right, f3, line);
        }
        float fast = (fast(p, 1.0f) * r.height()) + r.top;
        Paint paint3 = line;
        paint3.setColor(alpha(-7623665, 60));
        paint3.setStrokeWidth(1.6f * d);
        c.drawLine(r.left, fast, r.right, fast, paint3);
        c.restoreToCount(save);
        paint3.setColor(-13606352);
        paint3.setStrokeWidth(1.2f * d);
        c.drawRoundRect(r, rad, rad, paint3);
    }

    private final void drawMinimal(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-436207616);
        c.drawRoundRect(r, rad, rad, paint);
        Paint paint2 = line;
        paint2.setColor(alpha(-1, (int) (120.0f + (60.0f * pulse(p, 1.0f)))));
        paint2.setStrokeWidth(d * 1.0f);
        c.drawRoundRect(r, rad, rad, paint2);
    }

    private final void drawDash(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-16448246);
        c.drawRoundRect(r, rad, rad, paint);
        Paint paint2 = line;
        paint2.setPathEffect(new DashPathEffect(new float[]{6.0f * d, 4.0f * d}, (-fast(p, 2.0f)) * 40.0f * d));
        paint2.setColor(-10443270);
        paint2.setStrokeWidth(1.4f * d);
        c.drawRoundRect(r, rad, rad, paint2);
        paint2.setPathEffect(null);
        paint2.setColor(alpha(-10443270, 60));
        paint2.setStrokeWidth(0.7f * d);
        RectF rectF = tmpRect;
        float f = d * 2.0f;
        rectF.set(r.left + f, r.top + f, r.right - f, r.bottom - f);
        float coerceAtLeast = RangesKt.coerceAtLeast(rad - f, 0.0f);
        c.drawRoundRect(rectF, coerceAtLeast, coerceAtLeast, paint2);
    }

    private final void drawPrism(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setShader(new LinearGradient(0.0f, r.top, 0.0f, r.bottom, new int[]{-1184270, -3552042}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawRoundRect(r, rad, rad, paint);
        LinearGradient linearGradient = new LinearGradient(r.left, r.bottom, r.right, r.top, new int[]{0, alpha(-1, 165), 0}, (float[]) null, Shader.TileMode.REPEAT);
        Matrix matrix = tmpMatrix;
        matrix.setTranslate((-fast(p, 1.0f)) * r.width() * 1.6f, 0.0f);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
        c.drawRoundRect(r, rad, rad, paint);
        paint.setShader(null);
        Paint paint2 = line;
        paint2.setColor(alpha(-1, 210));
        paint2.setStrokeWidth(1.2f * d);
        c.drawRoundRect(r, rad, rad, paint2);
    }

    private final void drawOrbit(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-16448240);
        c.drawRoundRect(r, rad, rad, paint);
        float f = 3.0f * d;
        RectF rectF = tmpRect;
        rectF.set(r.left + f, r.top + f, r.right - f, r.bottom - f);
        Paint paint2 = line;
        paint2.setColor(alpha(-8286984, 90));
        paint2.setStrokeWidth(0.8f * d);
        c.drawOval(rectF, paint2);
        double d2 = p * 3.141592653589793d * 2.0d;
        float width = rectF.width() / 2.0f;
        float height = rectF.height() / 2.0f;
        paint.setColor(-5917444);
        c.drawCircle(rectF.centerX() + (((float) Math.cos(d2)) * width), rectF.centerY() + (((float) Math.sin(d2)) * height), d * 2.0f, paint);
        paint.setColor(-3885571);
        c.drawCircle(rectF.centerX() - (((float) Math.cos(d2)) * width), rectF.centerY() - (((float) Math.sin(d2)) * height), 1.5f * d, paint);
        paint2.setColor(alpha(-8286984, 150));
        paint2.setStrokeWidth(1.0f * d);
        c.drawRoundRect(r, rad, rad, paint2);
    }

    private final void drawPulse(Canvas c, RectF r, float rad, float p, float d) {
        Paint paint = fill;
        paint.setColor(-16447734);
        c.drawRoundRect(r, rad, rad, paint);
        float height = r.top + (r.height() * 0.74f);
        float height2 = r.height() * 0.3f;
        tmpPath.reset();
        int i = 0;
        while (true) {
            float f = 1.0f;
            if (i < 37) {
                float f2 = i / 36.0f;
                float width = r.left + (r.width() * f2);
                float f3 = f2 - p;
                if (f3 < -0.035f || f3 > 0.035f) {
                    f = 0.0f;
                } else if (f3 < -0.012f) {
                    f = (f3 + 0.035f) / 0.023f;
                } else if (f3 >= 0.008f) {
                    f = f3 < 0.02f ? 1.0f - ((f3 - 0.008f) / 0.012f) : (-0.35f) * ((float) Math.sin(((f3 - 0.02f) / 0.015f) * 3.141592653589793d));
                }
                float f4 = height - (f * height2);
                Path path = tmpPath;
                if (i == 0) {
                    path.moveTo(width, f4);
                } else {
                    path.lineTo(width, f4);
                }
                i++;
            } else {
                Paint paint2 = line;
                paint2.setColor(alpha(-50325, 80));
                paint2.setStrokeWidth(3.4f * d);
                Path path2 = tmpPath;
                c.drawPath(path2, paint2);
                paint2.setColor(-50325);
                paint2.setStrokeWidth(1.4f * d);
                c.drawPath(path2, paint2);
                paint2.setColor(alpha(-50325, TsExtractor.TS_STREAM_TYPE_HDMV_DTS));
                paint2.setStrokeWidth(d * 1.0f);
                c.drawRoundRect(r, rad, rad, paint2);
                return;
            }
        }
    }
}
