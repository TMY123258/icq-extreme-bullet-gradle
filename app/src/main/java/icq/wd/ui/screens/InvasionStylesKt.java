package com.icq.wd.ui.screens;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import androidx.compose.runtime.ComposerKt;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.extractor.ts.TsExtractor;
import cd.hp;
import cd.s4;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Typography;

/* compiled from: InvasionStyles.kt */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002\u001a\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002\u001a(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002\u001a\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002\u001a@\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001bH\u0002\u001a(\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002\u001ab\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\b\b\u0002\u0010(\u001a\u00020\u0006H\u0002\u001a@\u0010)\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002\u001a@\u0010+\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002\u001a8\u0010,\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0006H\u0002\u001a8\u00101\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002\u001aX\u00102\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00062\u0006\u00103\u001a\u0002042\u0006\u0010\b\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002\u001a6\u00108\u001a\u00020\u001d2\u0006\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020;2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006\u001a8\u0010<\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002\u001a8\u0010=\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002\u001a8\u0010>\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002\u001a8\u0010?\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002\u001a8\u0010@\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002\u001a8\u0010A\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002\u001a8\u0010B\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010D\u001a\u00020\u000bH\u0002\u001a8\u0010E\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002\u001aP\u0010F\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0002\u001a8\u0010I\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"fill", "Landroid/graphics/Paint;", "line", "hudText", "memeText", "FINALE_AT", "", "easeOut", "x", "bell", "argb", "", "a", "r", s4.e, s4.b, "deg", "rad", "boltPath", "Landroid/graphics/Path;", "x0", "y0", "x1", "y1", "segs", "jitter", "rnd", "Lkotlin/random/Random;", "drawBolt", "", s4.c, "Landroid/graphics/Canvas;", hp.o, "d", "shockRing", "cx", "cy", "t", "maxR", "fade", "widthDp", "starRays", "ft", "confetti", "glitchBlocks", "w", "h", TtmlNode.TAG_P, "amount", "dataRain", "hudLabel", NotificationCompat.CATEGORY_MESSAGE, "", "y", "sizeFrac", "alpha", "drawInvasionStyle", "canvas", TtmlNode.TAG_STYLE, "Lcom/icq/wd/ui/screens/InvasionStyle;", "drawFinale", "drawLightning", "drawLaser", "drawPixel", "drawFlame", "drawThunder", "drawSparkle", CmcdData.Factory.STREAMING_FORMAT_SS, "seed", "drawAnime", "drawMemeFace", "rot", "expr", "drawMeme", "app"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InvasionStylesKt {
    private static final float FINALE_AT = 0.76f;
    private static final Paint fill;
    private static final Paint hudText;
    private static final Paint line;
    private static final Paint memeText;

    /* compiled from: InvasionStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InvasionStyle.values().length];
            try {
                iArr[InvasionStyle.LIGHTNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvasionStyle.LASER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InvasionStyle.PIXEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InvasionStyle.FLAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InvasionStyle.THUNDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[InvasionStyle.ANIME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[InvasionStyle.MEME.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[InvasionStyle.CLASSIC.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final float deg(float f) {
        return f * 57.295776f;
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
        Paint paint3 = new Paint(1);
        paint3.setTypeface(Typeface.create(Typeface.MONOSPACE, 1));
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setLetterSpacing(0.14f);
        hudText = paint3;
        Paint paint4 = new Paint(1);
        paint4.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        paint4.setTextAlign(Paint.Align.CENTER);
        memeText = paint4;
    }

    private static final float easeOut(float f) {
        float clamp01 = 1.0f - SplashScreenKt.clamp01(f);
        return 1.0f - (clamp01 * clamp01);
    }

    private static final float bell(float f) {
        return RangesKt.coerceAtLeast((float) Math.sin(SplashScreenKt.clamp01(f) * 3.1415927f), 0.0f);
    }

    private static final int argb(float f, int i, int i2, int i3) {
        return Color.argb(RangesKt.coerceIn((int) f, 0, 255), i, i2, i3);
    }

    private static final Path boltPath(float f, float f2, float f3, float f4, int i, float f5, Random random) {
        Path path = new Path();
        path.moveTo(f, f2);
        for (int i2 = 1; i2 < i; i2++) {
            float f6 = i2 / i;
            path.lineTo(SplashScreenKt.lerpF(f, f3, f6) + ((random.nextFloat() - 0.5f) * f5), SplashScreenKt.lerpF(f2, f4, f6) + ((random.nextFloat() - 0.5f) * f5 * 0.6f));
        }
        path.lineTo(f3, f4);
        return path;
    }

    private static final void drawBolt(Canvas canvas, Path path, float f, float f2) {
        if (f <= 0.01f) {
            return;
        }
        Paint paint = line;
        paint.setStrokeWidth(13.0f * f2);
        paint.setColor(argb(55.0f * f, 255, 215, 64));
        canvas.drawPath(path, paint);
        paint.setStrokeWidth(5.5f * f2);
        paint.setColor(argb(165.0f * f, 255, 232, 163));
        canvas.drawPath(path, paint);
        paint.setStrokeWidth(f2 * 2.0f);
        paint.setColor(argb(f * 255.0f, 255, 255, 255));
        canvas.drawPath(path, paint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shockRing(Canvas canvas, float f, float f2, float f3, float f4, int i, int i2, int i3, float f5, float f6, float f7) {
        if (f3 <= 0.0f || f3 >= 1.0f) {
            return;
        }
        Paint paint = line;
        float f8 = 1.0f - f3;
        paint.setStrokeWidth(((f7 * f8) + 0.6f) * f6);
        paint.setColor(argb(f8 * f8 * 235.0f * f5, i, i2, i3));
        canvas.drawCircle(f, f2, easeOut(f3) * f4, paint);
    }

    private static final void starRays(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f3 <= 0.0f || f3 >= 0.96f) {
            return;
        }
        float easeOut = easeOut(3.0f * f3);
        float clamp01 = 1.0f - (SplashScreenKt.clamp01((f3 - 0.35f) / 0.65f) * 0.75f);
        float f7 = 1.4f * f3;
        fill.setShader(null);
        for (int i = 0; i < 16; i++) {
            float f8 = ((6.2831855f * i) / 16.0f) + f7;
            float sin = ((((((float) Math.sin(2.4f * r5)) * 0.5f) + 0.5f) * 0.55f) + 0.45f) * f4 * easeOut * clamp01;
            if (sin > 1.0f) {
                float sin2 = (((float) Math.sin(1.7f * r5)) * 0.03f) + 0.05f;
                float f9 = 8.0f * f6;
                Path path = new Path();
                double d = f8 - sin2;
                path.moveTo(f + (((float) Math.cos(d)) * f9), f2 + (((float) Math.sin(d)) * f9));
                double d2 = f8;
                path.lineTo(f + (((float) Math.cos(d2)) * sin), f2 + (((float) Math.sin(d2)) * sin));
                double d3 = f8 + sin2;
                path.lineTo(f + (((float) Math.cos(d3)) * f9), f2 + (((float) Math.sin(d3)) * f9));
                path.close();
                float sin3 = (1.0f - f3) * 165.0f * f5 * ((((float) Math.sin((r5 * 3.1f) + (9.0f * f3))) * 0.4f) + 0.6f);
                Paint paint = fill;
                paint.setColor(argb(sin3, 255, 222, TsExtractor.TS_STREAM_TYPE_DTS));
                canvas.drawPath(path, paint);
            }
        }
    }

    private static final void confetti(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        Paint paint;
        if (f3 <= 0.0f || f3 >= 1.0f) {
            return;
        }
        float easeOut = easeOut(f3);
        for (int i = 0; i < 56; i++) {
            Random Random = RandomKt.Random(77000 + i);
            float nextFloat = Random.nextFloat() * 6.2831855f;
            float nextFloat2 = easeOut * f4 * ((Random.nextFloat() * 0.75f) + 0.45f);
            float nextFloat3 = f3 * f3 * 70.0f * f6 * ((Random.nextFloat() * 0.7f) + 0.3f);
            double d = nextFloat;
            float cos = (((float) Math.cos(d)) * nextFloat2) + f;
            float sin = (((float) Math.sin(d)) * nextFloat2 * 0.85f) + f2 + nextFloat3;
            float f7 = 1.0f - f3;
            float sin2 = f7 * f7 * 255.0f * ((((float) Math.sin((34.0f * f3) + (i * 1.7f))) * 0.45f) + 0.55f) * f5;
            int i2 = i % 5;
            if (i2 == 0) {
                paint = fill;
                paint.setColor(argb(sin2, 255, 255, 255));
            } else if (i2 == 1) {
                paint = fill;
                paint.setColor(argb(sin2, 111, 232, 255));
            } else if (i2 == 2) {
                paint = fill;
                paint.setColor(argb(sin2, 255, 92, 200));
            } else if (i2 == 3) {
                paint = fill;
                paint.setColor(argb(sin2, 255, 232, 163));
            } else {
                paint = fill;
                paint.setColor(argb(sin2, ComposerKt.providerKey, 168, 76));
            }
            canvas.drawCircle(cos, sin, RangesKt.coerceAtLeast(((Random.nextFloat() * 2.4f) + 1.4f) * f6 * (1.0f - (f3 * 0.4f)), 0.4f), paint);
        }
    }

    private static final void glitchBlocks(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        int argb;
        if (f5 <= 0.01f) {
            return;
        }
        for (int i = 0; i < 14; i++) {
            Random Random = RandomKt.Random(i + 4400);
            float nextFloat = Random.nextFloat();
            float nextFloat2 = Random.nextFloat();
            float nextFloat3 = Random.nextFloat();
            float nextFloat4 = Random.nextFloat();
            if (((float) Math.sin((51.0f * f3) + (i * 2.3f))) >= 0.5f) {
                float f6 = nextFloat * f;
                float f7 = nextFloat2 * f2;
                float f8 = ((nextFloat3 * 0.16f) + 0.04f) * f;
                float f9 = ((nextFloat4 * 0.02f) + 0.006f) * f2;
                Paint paint = fill;
                paint.setShader(null);
                int i2 = i % 3;
                if (i2 == 0) {
                    argb = argb(f5 * f4 * 70.0f, 111, 232, 255);
                } else if (i2 == 1) {
                    argb = argb(f5 * f4 * 60.0f, 255, 92, 200);
                } else {
                    argb = argb(f5 * f4 * 55.0f, 255, 232, 163);
                }
                paint.setColor(argb);
                canvas.drawRect(f6, f7, f6 + f8, f7 + f9, paint);
            }
        }
    }

    private static final void dataRain(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        for (int i = 0; i < 20; i++) {
            Random Random = RandomKt.Random(i + 8800);
            float nextFloat = (((i + 0.35f) + (Random.nextFloat() * 0.3f)) * f) / 20.0f;
            float nextFloat2 = (Random.nextFloat() * 0.75f) + 0.35f;
            float nextFloat3 = Random.nextFloat();
            int nextInt = Random.nextInt(4) + 3;
            for (int i2 = 0; i2 < nextInt; i2++) {
                float nextFloat4 = Random.nextFloat();
                float f6 = ((((f3 * nextFloat2) + nextFloat3) + (i2 * 0.17f)) % 1.0f) * f2;
                float sin = ((((float) Math.sin(r8 * 3.1415927f)) * 80.0f) + 30.0f) * f4;
                Paint paint = fill;
                paint.setShader(null);
                paint.setColor(argb(sin, 90, 200, 232));
                canvas.drawRect(nextFloat, f6, (1.6f * f5) + nextFloat, f6 + (((nextFloat4 * 14.0f) + 6.0f) * f5), paint);
            }
        }
    }

    private static final void hudLabel(Canvas canvas, float f, String str, float f2, float f3, float f4, float f5, int i, int i2, int i3) {
        if (f <= 400.0f || f5 <= 0.01f) {
            return;
        }
        Paint paint = hudText;
        paint.setTextSize(f * f4);
        paint.setColor(argb(f5, i, i2, i3));
        canvas.drawText(str, f2, f3, paint);
    }

    public static final void drawInvasionStyle(Canvas canvas, InvasionStyle style, float f, float f2, float f3, float f4) {
        float f5;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(style, "style");
        float coerceIn = f3 > 0.9f ? RangesKt.coerceIn((1.0f - f3) / 0.1f, 0.0f, 1.0f) : 1.0f;
        float clamp01 = SplashScreenKt.clamp01((f3 - FINALE_AT) / 0.24000001f);
        canvas.saveLayer(0.0f, 0.0f, f, f2, null);
        Paint paint = fill;
        paint.setShader(null);
        boolean z = false;
        paint.setColor(Color.argb(RangesKt.coerceIn((int) (216.0f * coerceIn), 0, 255), 6, 6, 9));
        canvas.drawRect(0.0f, 0.0f, f, f2, paint);
        float f6 = 1.0f - clamp01;
        float f7 = f6 * f6;
        if (f3 >= FINALE_AT && f7 > 0.02f) {
            z = true;
        }
        if (z) {
            canvas.save();
            float f8 = 6.0f * f4 * f7;
            canvas.translate(((float) Math.sin(271.0f * f3)) * f8, ((float) Math.cos(317.0f * f3)) * f8 * 0.7f);
            float f9 = (f7 * 0.06f) + 1.0f;
            canvas.scale(f9, f9, f / 2.0f, f2 / 2.0f);
        }
        switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
            case 1:
                f5 = coerceIn;
                drawLightning(canvas, f, f2, f3, f5, f4);
                break;
            case 2:
                f5 = coerceIn;
                drawLaser(canvas, f, f2, f3, f5, f4);
                break;
            case 3:
                f5 = coerceIn;
                drawPixel(canvas, f, f2, f3, f5, f4);
                break;
            case 4:
                f5 = coerceIn;
                drawFlame(canvas, f, f2, f3, f5, f4);
                break;
            case 5:
                f5 = coerceIn;
                drawThunder(canvas, f, f2, f3, f5, f4);
                break;
            case 6:
                f5 = coerceIn;
                drawAnime(canvas, f, f2, f3, f5, f4);
                break;
            case 7:
                f5 = coerceIn;
                drawMeme(canvas, f, f2, f3, f5, f4);
                break;
            case 8:
                f5 = coerceIn;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (clamp01 > 0.0f) {
            drawFinale(canvas, f, f2, clamp01, f5, f4);
        }
        if (z) {
            canvas.restore();
        }
        canvas.restore();
    }

    private static final void drawFinale(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        float f6 = f / 2.0f;
        float f7 = f2 * 0.46f;
        float hypot = ((float) Math.hypot(f, f2)) * 0.55f;
        Paint paint = fill;
        paint.setShader(null);
        float f8 = 1.0f - f3;
        paint.setColor(argb(f8 * f8 * 250.0f * f4, 255, 246, 220));
        canvas.drawRect((-f) * 0.25f, (-f2) * 0.25f, f * 1.25f, f2 * 1.25f, paint);
        shockRing(canvas, f6, f7, f3 * 1.5f, hypot, 255, 232, 163, f4, f5, 6.5f);
        shockRing(canvas, f6, f7, (1.15f * f3) - 0.12f, hypot * 0.7f, 255, 255, 255, f4, f5, 3.5f);
        float f9 = 1.3f * f3;
        if (0.0f <= f9 && f9 <= 1.0f) {
            float easeOut = easeOut(f9) * f * 0.42f;
            Path path = new Path();
            for (int i = 0; i < 6; i++) {
                double d = (1.8f * f9) + (i * 1.0471976f);
                float cos = (((float) Math.cos(d)) * easeOut) + f6;
                float sin = (((float) Math.sin(d)) * easeOut) + f7;
                if (i == 0) {
                    path.moveTo(cos, sin);
                } else {
                    path.lineTo(cos, sin);
                }
            }
            path.close();
            Paint paint2 = line;
            float f10 = 1.0f - f9;
            paint2.setStrokeWidth(((3.4f * f10) + 0.5f) * f5);
            paint2.setColor(argb(f10 * 210.0f * f4, PsExtractor.VIDEO_STREAM_MASK, 222, 158));
            canvas.drawPath(path, paint2);
        }
        starRays(canvas, f6, f7, f3, hypot, f4, f5);
        float f11 = ((130.0f * f8) + 30.0f) * f5;
        Paint paint3 = fill;
        paint3.setShader(new RadialGradient(f6, f7, f11, new int[]{argb(230.0f * f8 * f4, 255, 255, 232), argb(f8 * 120.0f * f4, 255, 208, 96), 0}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawCircle(f6, f7, f11, paint3);
        paint3.setShader(null);
        confetti(canvas, f6, f7, f3, hypot, f4, f5);
        float clamp01 = SplashScreenKt.clamp01((f3 - 0.16f) / 0.2f) * (1.0f - SplashScreenKt.clamp01((f3 - 0.78f) / 0.22f)) * f4;
        float f12 = f7 + (0.19f * f2);
        hudLabel(canvas, f, "BREACH COMPLETE", f6, f12, 0.042f, clamp01 * 245.0f, 255, 232, 163);
        hudLabel(canvas, f, "// INJECT SEQUENCE OK", f6, f12 + (0.036f * f), 0.021f, clamp01 * 170.0f, PsExtractor.VIDEO_STREAM_MASK, 222, 158);
    }

    private static final void drawLightning(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        float f9;
        Canvas canvas2;
        int i;
        float f10;
        float f11 = f;
        float f12 = f2;
        float f13 = f11 / 2.0f;
        float f14 = f12 * 0.46f;
        float sin = (((float) Math.sin(57.0f * f3)) * 0.28f * ((float) Math.sin(19.0f * f3))) + 0.72f;
        Paint paint = fill;
        float f15 = -f12;
        paint.setShader(new RadialGradient(f11 * 0.5f, f15 * 0.08f, f11 * 0.8f, new int[]{argb(105.0f * f4 * sin, 106, 77, 18), 0}, (float[]) null, Shader.TileMode.CLAMP));
        float f16 = -f11;
        float f17 = f16 * 0.15f;
        float f18 = f15 * 0.15f;
        float f19 = f11 * 1.15f;
        canvas.drawRect(f17, f18, f19, f12 * 0.8f, paint);
        paint.setShader(new RadialGradient(f11 * 0.32f, 0.0f, f11 * 0.55f, new int[]{argb(f4 * 70.0f * sin, 36, 90, 140), 0}, (float[]) null, Shader.TileMode.CLAMP));
        Canvas canvas3 = canvas;
        canvas3.drawRect(f17, f18, f19, f12 * 0.7f, paint);
        Shader shader = null;
        paint.setShader(null);
        int i2 = 0;
        while (true) {
            f6 = 0.0f;
            f7 = 1.0f;
            if (i2 >= 3) {
                break;
            }
            Random Random = RandomKt.Random(i2 + 7100);
            float nextFloat = Random.nextFloat() * f11;
            float nextFloat2 = Random.nextFloat() * f12 * 0.5f;
            float nextFloat3 = ((Random.nextFloat() * 160.0f) + 60.0f) * f5;
            float nextFloat4 = (f3 - ((Random.nextFloat() * 0.62f) + 0.04f)) / 0.05f;
            if (nextFloat4 >= 0.0f && nextFloat4 <= 1.0f) {
                Paint paint2 = fill;
                paint2.setShader(new RadialGradient(nextFloat, nextFloat2, nextFloat3, new int[]{argb((1.0f - nextFloat4) * 70.0f * f4, ComposerKt.reuseKey, 232, 255), 0}, (float[]) null, Shader.TileMode.CLAMP));
                canvas3.drawCircle(nextFloat, nextFloat2, nextFloat3, paint2);
                paint2.setShader(null);
            }
            i2++;
        }
        int i3 = 0;
        while (true) {
            f8 = f15;
            if (i3 >= 30) {
                break;
            }
            Random Random2 = RandomKt.Random(i3 + 3100);
            float nextFloat5 = (Random2.nextFloat() * 0.8f) + 0.4f;
            float nextFloat6 = Random2.nextFloat();
            float nextFloat7 = (Random2.nextFloat() * 1.6f) + 0.8f;
            float f20 = (((nextFloat5 * f3) * 1.6f) + nextFloat6) % f7;
            float f21 = f7;
            Paint paint3 = fill;
            paint3.setShader(shader);
            paint3.setColor(argb(((float) Math.sin(f20 * 3.1415927f)) * 150.0f * f4, 255, 232, 163));
            canvas3.drawCircle((Random2.nextFloat() * f11) + (((float) Math.sin((9.0f * f20) + i3)) * 12.0f * f5), f12 * (f21 - f20), nextFloat7 * f5, paint3);
            i3++;
            f15 = f8;
            f13 = f13;
            f6 = f6;
            f7 = f21;
            shader = null;
        }
        float f22 = f6;
        float f23 = f7;
        float f24 = f13;
        int i4 = 6;
        float[] fArr = {0.08f, 0.19f, 0.3f, 0.41f, 0.52f, 0.63f};
        int i5 = 0;
        while (i5 < i4) {
            float f25 = (f3 - fArr[i5]) / 0.14f;
            if (f25 < f22 || f25 > f23) {
                canvas2 = canvas3;
                i = i5;
                f10 = f16;
            } else {
                Random Random3 = RandomKt.Random(i5 * 991);
                float nextFloat8 = ((Random3.nextFloat() * FINALE_AT) + 0.12f) * f11;
                float nextFloat9 = f24 + ((Random3.nextFloat() - 0.5f) * f11 * 0.36f);
                float nextFloat10 = f14 + ((Random3.nextFloat() - 0.5f) * f12 * 0.18f);
                Path boltPath = boltPath(nextFloat8, -14.0f, nextFloat9, nextFloat10, 7, f11 * 0.16f, Random3);
                float lerpF = SplashScreenKt.lerpF(nextFloat8, nextFloat9, 0.45f) + ((Random3.nextFloat() - 0.5f) * f11 * 0.1f);
                float f26 = nextFloat10 * 0.45f;
                Path boltPath2 = boltPath(lerpF, f26, lerpF + ((Random3.nextFloat() - 0.5f) * f11 * 0.3f), f26 + (0.16f * f12), 4, f11 * 0.07f, Random3);
                float lerpF2 = SplashScreenKt.lerpF(nextFloat8, nextFloat9, 0.68f) + ((Random3.nextFloat() - 0.5f) * f11 * 0.08f);
                float f27 = nextFloat10 * 0.68f;
                Path boltPath3 = boltPath(lerpF2, f27, lerpF2 + ((Random3.nextFloat() - 0.5f) * f11 * 0.26f), f27 + (f12 * 0.14f), 4, f11 * 0.06f, Random3);
                float f28 = f23 - f25;
                float sin2 = ((((float) Math.sin((63.0f * f25) + i5)) * 0.2f) + 0.8f) * f28 * f4;
                drawBolt(canvas3, boltPath, sin2, f5);
                drawBolt(canvas3, boltPath2, 0.75f * sin2, f5);
                drawBolt(canvas3, boltPath3, sin2 * 0.62f, f5);
                if (f25 > 0.38f) {
                    float coerceIn = RangesKt.coerceIn((f25 - 0.38f) / 0.62f, f22, f23);
                    i = i5;
                    f10 = f16;
                    shockRing(canvas3, nextFloat9, nextFloat10, coerceIn, f11 * 0.3f, 255, 232, 163, f4, f5, 4.0f);
                    Random Random4 = RandomKt.Random(i * 7717);
                    for (int i6 = 0; i6 < 10; i6++) {
                        float nextFloat11 = Random4.nextFloat() * 2.0f * 3.1415927f;
                        float easeOut = easeOut(coerceIn) * f * 0.17f * ((Random4.nextFloat() * 0.7f) + 0.5f);
                        double d = nextFloat11;
                        float cos = nextFloat9 + (((float) Math.cos(d)) * easeOut);
                        float sin3 = nextFloat10 + (((float) Math.sin(d)) * easeOut * 0.9f) + (coerceIn * coerceIn * 45.0f * f5);
                        float cos2 = (((float) Math.cos(d)) * easeOut * 0.72f) + nextFloat9;
                        float sin4 = nextFloat10 + (((float) Math.sin(d)) * easeOut * 0.65f);
                        Paint paint4 = line;
                        paint4.setStrokeWidth(2.2f * f5);
                        paint4.setColor(argb((f23 - coerceIn) * 200.0f * f4, 255, 232, 163));
                        canvas.drawLine(cos2, sin4, cos, sin3, paint4);
                    }
                    canvas3 = canvas;
                    Paint paint5 = fill;
                    paint5.setShader(null);
                    float f29 = f23 - coerceIn;
                    paint5.setColor(argb(f29 * f29 * 180.0f * f4, 255, 232, 163));
                    canvas3.drawCircle(nextFloat9, nextFloat10, ((easeOut(coerceIn) * 70.0f) + 10.0f) * f5, paint5);
                    if (coerceIn <= 0.95f) {
                        Random Random5 = RandomKt.Random(i * 331);
                        int i7 = 0;
                        while (i7 < 3) {
                            float nextFloat12 = Random5.nextFloat() * 2.0f * 3.1415927f;
                            float easeOut2 = easeOut(coerceIn) * f * 0.13f * ((Random5.nextFloat() * 0.6f) + 0.6f);
                            Path path = new Path();
                            path.moveTo(nextFloat9, nextFloat10);
                            int i8 = 1;
                            while (i8 < 4) {
                                float f30 = i8 / 3.0f;
                                Random random = Random5;
                                double d2 = nextFloat12;
                                path.lineTo((((float) Math.cos(d2)) * easeOut2 * f30) + nextFloat9 + ((random.nextFloat() - 0.5f) * 22.0f * f5), (((float) Math.sin(d2)) * easeOut2 * f30) + nextFloat10 + ((random.nextFloat() - 0.5f) * 22.0f * f5));
                                i8++;
                                Random5 = random;
                                i7 = i7;
                                nextFloat12 = nextFloat12;
                            }
                            Random random2 = Random5;
                            Paint paint6 = line;
                            paint6.setStrokeWidth(((2.4f * f29) + 0.5f) * f5);
                            paint6.setColor(argb(170.0f * f29 * f4, 255, PsExtractor.AUDIO_STREAM, 64));
                            canvas3.drawPath(path, paint6);
                            i7++;
                            Random5 = random2;
                        }
                    }
                } else {
                    i = i5;
                    f10 = f16;
                }
                Paint paint7 = fill;
                paint7.setShader(null);
                paint7.setColor(argb(f28 * f28 * 66.0f * f4, 255, 255, 255));
                canvas3.drawRect(f10 * 0.1f, f8 * 0.1f, f * 1.1f, f2 * 1.1f, paint7);
                canvas2 = canvas3;
            }
            i5 = i + 1;
            f11 = f;
            f12 = f2;
            canvas3 = canvas2;
            f16 = f10;
            i4 = 6;
            f22 = 0.0f;
        }
        Canvas canvas4 = canvas3;
        float f31 = f16;
        for (int i9 = 0; i9 < 2; i9++) {
            float f32 = i9;
            float f33 = (f3 - ((0.33f * f32) + 0.14f)) / 0.24f;
            if (f33 >= 0.0f && f33 <= f23) {
                Random Random6 = RandomKt.Random(i9 + 6600);
                float sin5 = f2 * ((0.42f * f32) + 0.24f + (((float) Math.sin((17.0f * f3) + f32)) * 0.04f));
                Path path2 = new Path();
                path2.moveTo(-10.0f, sin5);
                for (int i10 = 1; i10 < 11; i10++) {
                    path2.lineTo((i10 * f) / 10.0f, ((Random6.nextFloat() - 0.5f) * f2 * 0.07f) + sin5);
                }
                drawBolt(canvas4, path2, ((float) Math.sin(f33 * 3.1415927f)) * 0.78f * f4, f5);
            }
        }
        float coerceIn2 = RangesKt.coerceIn((f3 - 0.64f) / 0.14f, 0.0f, f23);
        if (coerceIn2 > 0.0f) {
            Random Random7 = RandomKt.Random(8888);
            int i11 = 0;
            while (i11 < 6) {
                float easeOut3 = (f * 0.62f * (1.0f - (easeOut(coerceIn2) * 0.86f))) + (30.0f * f5);
                double d3 = (1.0471976f * i11) + (f3 * 2.0f);
                float f34 = f14;
                float f35 = f24;
                drawBolt(canvas4, boltPath(f24 + (((float) Math.cos(d3)) * easeOut3), f14 + (((float) Math.sin(d3)) * easeOut3 * 0.9f), f35, f34, 5, f * 0.07f, Random7), ((((float) Math.sin((20.0f * coerceIn2) + r13)) * 0.45f) + 0.55f) * coerceIn2 * f4 * 0.9f, f5);
                i11++;
                f24 = f35;
                f14 = f34;
            }
            float f36 = f14;
            float f37 = f24;
            float f38 = ((74.0f * coerceIn2 * coerceIn2) + 8.0f) * f5;
            Paint paint8 = fill;
            float f39 = 220.0f * coerceIn2 * f4;
            int i12 = 0;
            f9 = f37;
            paint8.setShader(new RadialGradient(f37, f36, f38, new int[]{argb(f39, 255, 246, 220), argb(120.0f * coerceIn2 * f4, 255, 208, 96), 0}, (float[]) null, Shader.TileMode.CLAMP));
            canvas4.drawCircle(f9, f36, f38, paint8);
            paint8.setShader(null);
            line.setStrokeWidth(2.4f * f5);
            float f40 = f38 * 1.5f;
            RectF rectF = new RectF(f9 - f40, f36 - f40, f9 + f40, f36 + f40);
            while (i12 < 12) {
                Paint paint9 = line;
                paint9.setColor(argb(f39, 255, 232, 163));
                canvas4.drawArc(rectF, deg((10.0f * f3) + (i12 * 0.5235988f)), 18.0f, false, paint9);
                i12++;
                canvas4 = canvas;
            }
            if (coerceIn2 > 0.55f) {
                Paint paint10 = fill;
                paint10.setShader(null);
                paint10.setColor(argb(((coerceIn2 - 0.55f) / 0.45f) * 55.0f * f4, 255, 255, 255));
                canvas.drawRect(f31 * 0.1f, f8 * 0.1f, f * 1.1f, f2 * 1.1f, paint10);
            }
        } else {
            f9 = f24;
        }
        hudLabel(canvas, f, "⚠ OVERVOLTAGE", f9, f2 * 0.13f, 0.024f, bell((f3 - 0.1f) / 0.62f) * 190.0f * f4, 255, 232, 163);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x04dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void drawLaser(android.graphics.Canvas r39, float r40, float r41, float r42, float r43, float r44) {
        /*
            Method dump skipped, instructions count: 1503
            To view this dump add '--comments-level debug' option
        */
        
    }

    private static final void drawPixel(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        Shader shader;
        int i;
        float f9;
        float f10;
        float f11;
        int i2;
        float f12;
        float f13;
        float f14 = f / 2.0f;
        float f15 = f2 * 0.46f;
        float f16 = 18.0f * f5;
        int coerceIn = RangesKt.coerceIn((int) (f / f16), 8, 64);
        int coerceIn2 = RangesKt.coerceIn((int) (f2 / f16), 8, 96);
        float f17 = f / coerceIn;
        float f18 = f2 / coerceIn2;
        float hypot = (float) Math.hypot(f14, f15);
        int[] iArr = {-2838729, -5981, -6063074, -9443073, -41784};
        float f19 = f3 / 0.14f;
        float bell = bell((f3 - 0.15f) / 0.15f);
        float f20 = 0.0f;
        float f21 = 1.0f;
        float coerceIn3 = RangesKt.coerceIn((f3 - 0.28f) / 0.54f, 0.0f, 1.0f);
        int i3 = 0;
        while (true) {
            int[] iArr2 = iArr;
            float f22 = f19;
            if (i3 >= coerceIn2) {
                break;
            }
            Random Random = RandomKt.Random(i3 + 90000);
            float nextFloat = (bell <= 0.02f || Random.nextFloat() >= 0.12f) ? f20 : (Random.nextFloat() - 0.5f) * f16 * 3.4f * bell;
            int i4 = 0;
            while (i4 < coerceIn) {
                int i5 = (i4 * 7) + (i3 * 13);
                float f23 = ((i4 + 0.5f) * f17) + nextFloat;
                float f24 = (i3 + 0.5f) * f18;
                float f25 = f20;
                float f26 = f23 - f14;
                int i6 = i3;
                float f27 = f24 - f15;
                float f28 = f16;
                float f29 = f14;
                int i7 = coerceIn;
                int i8 = coerceIn2;
                float hypot2 = (float) Math.hypot(f26, f27);
                float clamp01 = SplashScreenKt.clamp01((f22 - ((Math.min(Math.min(f23, f - f23), Math.min(f24, f2 - f24)) / (Math.min(f, f2) * 0.5f)) * 0.72f)) / 0.28f);
                if (clamp01 > f25) {
                    float sin = (bell <= 0.02f || i5 % 5 != 0) ? f25 : ((float) Math.sin((43.0f * f3) + i5)) * f28 * 1.1f * bell;
                    float coerceIn4 = RangesKt.coerceIn((coerceIn3 - ((hypot2 / hypot) * 0.5f)) / 0.5f, f25, 1.0f);
                    double d = ((i5 % 7) - 3) * 0.3f * coerceIn4;
                    float cos = (float) Math.cos(d);
                    float sin2 = (float) Math.sin(d);
                    float f30 = hypot2 > 0.001f ? f26 / hypot2 : 0.0f;
                    float f31 = hypot2 > 0.001f ? f27 / hypot2 : 0.0f;
                    float f32 = (f30 * cos) - (f31 * sin2);
                    float f33 = (f30 * sin2) + (f31 * cos);
                    float f34 = coerceIn4 * coerceIn4 * hypot * 0.75f;
                    float f35 = f23 + sin + (f32 * f34);
                    float f36 = f24 + (f34 * f33);
                    float easeOutBack = SplashScreenKt.easeOutBack(clamp01) * (1.0f - (0.7f * coerceIn4));
                    float f37 = 0.44f * f17 * easeOutBack;
                    float f38 = f18 * 0.44f * easeOutBack;
                    if (f37 >= 0.4f) {
                        if (coerceIn4 > 0.03f) {
                            float f39 = ((50.0f * coerceIn4) + 8.0f) * f5;
                            Paint paint = line;
                            paint.setStrokeWidth(1.6f * f5);
                            f10 = clamp01;
                            f11 = coerceIn4;
                            paint.setColor(argb((1.0f - coerceIn4) * 170.0f * f4, 255, 232, 163));
                            canvas.drawLine(f35 - (f32 * f39), f36 - (f33 * f39), f35, f36, paint);
                        } else {
                            f10 = clamp01;
                            f11 = coerceIn4;
                        }
                        double d2 = ((i5 % 13) - 6) * 0.24f * f11;
                        float cos2 = (float) Math.cos(d2);
                        float sin3 = (float) Math.sin(d2);
                        Path path = new Path();
                        float f40 = -f37;
                        float f41 = -f38;
                        float[] fArr = {f40, f41, f37, f41, f37, f38, f40, f38};
                        int i9 = 0;
                        for (int i10 = 4; i9 < i10; i10 = 4) {
                            int i11 = i9 * 2;
                            float f42 = fArr[i11];
                            float f43 = fArr[i11 + 1];
                            float f44 = (f35 + (f42 * cos2)) - (f43 * sin3);
                            float f45 = f36 + (f42 * sin3) + (f43 * cos2);
                            if (i9 == 0) {
                                path.moveTo(f44, f45);
                            } else {
                                path.lineTo(f44, f45);
                            }
                            i9++;
                        }
                        path.close();
                        if (i5 % 31 == 0) {
                            i2 = 3;
                        } else {
                            i2 = i5 % 37 == 0 ? 4 : i5 % 3;
                        }
                        f9 = 1.0f;
                        float f46 = 1.0f - f11;
                        float f47 = f46 * f10 * 255.0f * f4;
                        if (bell <= 0.3f || i5 % 11 != 0) {
                            f12 = f46;
                            f13 = 1.0f;
                        } else {
                            f12 = f46;
                            f13 = 0.55f + (((float) Math.sin((60.0f * f3) + i5)) * 0.45f);
                        }
                        float f48 = f47 * f13;
                        Paint paint2 = fill;
                        paint2.setShader(null);
                        float f49 = f12;
                        paint2.setColor(argb(f48, Color.red(iArr2[i2]), Color.green(iArr2[i2]), Color.blue(iArr2[i2])));
                        canvas.drawPath(path, paint2);
                        if (f11 > 0.45f && i5 % 3 == 0) {
                            float f50 = f49 * f28 * 0.9f;
                            paint2.setColor(argb(f48 * 0.75f, 255, 255, 255));
                            float f51 = f35 + (f32 * f50);
                            float f52 = f37 * 0.3f;
                            float f53 = f36 + (f33 * f50);
                            float f54 = f38 * 0.3f;
                            canvas.drawRect(f51 - f52, f53 - f54, f51 + f52, f53 + f54, paint2);
                        }
                        i4++;
                        f21 = f9;
                        i3 = i6;
                        f14 = f29;
                        f16 = f28;
                        coerceIn = i7;
                        coerceIn2 = i8;
                        f20 = 0.0f;
                    }
                }
                f9 = 1.0f;
                i4++;
                f21 = f9;
                i3 = i6;
                f14 = f29;
                f16 = f28;
                coerceIn = i7;
                coerceIn2 = i8;
                f20 = 0.0f;
            }
            i3++;
            iArr = iArr2;
            f19 = f22;
            f20 = 0.0f;
        }
        float f55 = f16;
        float f56 = f14;
        float f57 = f21;
        fill.setAlpha(255);
        if (bell > 0.02f) {
            for (int i12 = 0; i12 < 3; i12++) {
                Random Random2 = RandomKt.Random(i12 + 6100);
                float nextFloat2 = Random2.nextFloat() * f2;
                float nextFloat3 = ((Random2.nextFloat() * 26.0f) + 10.0f) * f5;
                float nextFloat4 = (Random2.nextFloat() - 0.5f) * f55 * 4.0f * bell;
                Paint paint3 = fill;
                paint3.setShader(null);
                paint3.setColor(argb(55.0f * bell, 111, 232, 255));
                canvas.drawRect(nextFloat4, nextFloat2, f + nextFloat4, nextFloat2 + nextFloat3, paint3);
            }
            for (int i13 = 0; i13 < 40; i13++) {
                Random Random3 = RandomKt.Random(i13 + 5200);
                float nextFloat5 = Random3.nextFloat() * f;
                float nextFloat6 = Random3.nextFloat() * f2;
                float nextFloat7 = ((Random3.nextFloat() * 6.0f) + 2.0f) * f5;
                if (((float) Math.sin((70.0f * f3) + (i13 * 3.7f))) >= 0.3f) {
                    Paint paint4 = fill;
                    paint4.setShader(null);
                    paint4.setColor(argb(130.0f * bell, 255, 255, 255));
                    canvas.drawRect(nextFloat5, nextFloat6, nextFloat5 + nextFloat7, nextFloat6 + nextFloat7, paint4);
                }
            }
            float f58 = bell * 220.0f * f4;
            f6 = f;
            shader = null;
            i = 255;
            f7 = f57;
            hudLabel(canvas, f6, "SIGNAL LOST…", f56, 0.13f * f2, 0.026f, f58, 111, 232, 255);
            f8 = f56;
        } else {
            f6 = f;
            f7 = f57;
            f8 = f56;
            shader = null;
            i = 255;
        }
        float coerceIn5 = RangesKt.coerceIn((f3 - 0.29f) / 0.3f, 0.0f, f7);
        if (0.0f > coerceIn5 || coerceIn5 > f7) {
            return;
        }
        Paint paint5 = fill;
        paint5.setShader(shader);
        float f59 = f7 - coerceIn5;
        paint5.setColor(argb(f59 * f59 * 150.0f * f4, i, 246, 220));
        canvas.drawRect((-f6) * 0.2f, (-f2) * 0.2f, f6 * 1.2f, f2 * 1.2f, paint5);
        shockRing(canvas, f8, f15, coerceIn5, f6 * 0.45f, 255, 232, 163, f4, f5, 5.0f);
        float f60 = hypot * 0.9f;
        starRays(canvas, f8, f15, coerceIn5 * 0.92f, f60, f4, f5);
        confetti(canvas, f8, f15, coerceIn5, f60, f4, f5);
    }

    private static final void drawFlame(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        float f6;
        Shader shader;
        float f7;
        int i;
        float f8;
        Shader shader2;
        float f9;
        int i2;
        float f10;
        Shader shader3;
        float f11;
        float f12;
        float f13 = f;
        float f14 = f13 / 2.0f;
        float easeOut = easeOut(SplashScreenKt.clamp01(f3 / 0.14f));
        Paint paint = fill;
        Shader shader4 = null;
        float f15 = f2;
        paint.setShader(new RadialGradient(f14, f15, f2 * 0.7f * ((easeOut * 0.6f) + 0.4f), new int[]{argb(95.0f * f4, 255, 107, 0), 0}, (float[]) null, Shader.TileMode.CLAMP));
        float f16 = -f13;
        float f17 = -f15;
        float f18 = 1.1f;
        Canvas canvas2 = canvas;
        canvas2.drawRect(f16 * 0.1f, f17 * 0.1f, f13 * 1.1f, f15 * 1.1f, paint);
        paint.setShader(null);
        int i3 = 0;
        while (true) {
            f6 = 1.0f;
            if (i3 >= 6) {
                break;
            }
            Random Random = RandomKt.Random(i3 + 5100);
            float nextFloat = Random.nextFloat() * f13;
            float nextFloat2 = (((((Random.nextFloat() * 0.5f) + 0.4f) * f3) * f18) + Random.nextFloat()) % 1.0f;
            float f19 = (f15 * 0.75f) - ((nextFloat2 * f15) * 0.78f);
            float f20 = ((95.0f * nextFloat2) + 30.0f) * f5;
            float clamp01 = (1.0f - nextFloat2) * 42.0f * f4 * SplashScreenKt.clamp01(nextFloat2 * 4.0f);
            Paint paint2 = fill;
            paint2.setShader(shader4);
            paint2.setColor(argb(clamp01, 26, 20, 12));
            canvas2.drawCircle(nextFloat + (((float) Math.sin(r4 + i3)) * 30.0f * f5), f19, f20, paint2);
            i3++;
            f18 = 1.1f;
            shader4 = null;
        }
        if (easeOut > 0.01f) {
            float f21 = f13 * 0.5f * easeOut;
            Paint paint3 = fill;
            paint3.setShader(null);
            paint3.setColor(argb(easeOut * 200.0f * f4, 255, TsExtractor.TS_STREAM_TYPE_DTS, 26));
            shader = null;
            canvas2.drawRect(f14 - f21, f15 - (10.0f * f5), f14 + f21, f15, paint3);
            paint3.setColor(argb(240.0f * easeOut * f4, 255, PsExtractor.VIDEO_STREAM_MASK, PsExtractor.AUDIO_STREAM));
            float f22 = 0.96f * f21;
            float f23 = f14 + f22;
            canvas2 = canvas;
            canvas2.drawRect(f14 - f22, f2 - (f5 * 4.0f), f23, f2, paint3);
            f15 = f2;
            int[] iArr = {-1, 1};
            int i4 = 0;
            while (i4 < 2) {
                int i5 = iArr[i4];
                Paint paint4 = fill;
                paint4.setColor(argb(230.0f * easeOut * f4, 255, 232, 163));
                canvas2.drawCircle(f14 + (i5 * f21), f15 - (6.0f * f5), ((((float) Math.sin(f3 * 30.0f)) * 4.0f) + 3.0f) * f5, paint4);
                i4++;
                f6 = f6;
                f21 = f21;
            }
        } else {
            shader = null;
        }
        float f24 = f6;
        float easeOut2 = easeOut(SplashScreenKt.clamp01((f3 - 0.06f) / 0.5f));
        int i6 = 0;
        while (i6 < 16) {
            float f25 = ((i6 + 0.5f) * f13) / 16.0f;
            float clamp012 = SplashScreenKt.clamp01((((f13 * 0.5f) * easeOut) - Math.abs(f25 - f14)) / (f13 * 0.1f));
            if (clamp012 > 0.02f) {
                float sin = ((((float) Math.sin(1.7f * r3)) * 0.3f) + 0.7f) * 0.62f * f15 * easeOut2 * clamp012;
                if (sin > f24) {
                    float sin2 = ((((float) Math.sin((12.56f * f3) + (1.3f * r3))) * 9.0f) + (((float) Math.sin((31.0f * f3) + (r3 * 2.7f))) * 4.0f)) * f5;
                    float f26 = f13 * 0.075f;
                    Path path = new Path();
                    path.moveTo(f25 - f26, f15);
                    float f27 = f26 * 0.6f;
                    float f28 = f15 - (0.55f * sin);
                    f9 = easeOut2;
                    float f29 = f15 - sin;
                    path.quadTo((f25 - f27) + sin2, f28, f25 + sin2, f29);
                    path.quadTo(f27 + f25 + sin2, f28, f25 + f26, f15);
                    path.close();
                    Paint paint5 = fill;
                    i2 = i6;
                    Shader shader5 = shader;
                    f12 = f17;
                    shader3 = shader5;
                    f10 = f16;
                    f11 = f24;
                    paint5.setShader(new LinearGradient(0.0f, f15, 0.0f, f29, new int[]{argb(240.0f * f4, 255, 90, 0), argb(215.0f * f4, 255, 177, 42), argb(14.0f * f4, 255, 232, 163)}, (float[]) null, Shader.TileMode.CLAMP));
                    canvas2.drawPath(path, paint5);
                    paint5.setShader(shader3);
                    float f30 = sin * 0.8f;
                    Path path2 = new Path();
                    float f31 = f26 * 0.4f;
                    path2.moveTo(f25 - f31, f15);
                    float f32 = f26 * 0.25f;
                    float f33 = sin2 * 0.7f;
                    float f34 = f15 - (0.55f * f30);
                    float f35 = f15 - f30;
                    path2.quadTo((f25 - f32) + f33, f34, f25 + f33, f35);
                    path2.quadTo(f25 + f32 + f33, f34, f25 + f31, f15);
                    path2.close();
                    paint5.setShader(new LinearGradient(0.0f, f15, 0.0f, f35, new int[]{argb(230.0f * f4, 255, 216, 96), argb(f4 * 200.0f, 255, 246, 220), 0}, (float[]) null, Shader.TileMode.CLAMP));
                    canvas2.drawPath(path2, paint5);
                    paint5.setShader(shader3);
                    i6 = i2 + 1;
                    f16 = f10;
                    f17 = f12;
                    easeOut2 = f9;
                    f24 = f11;
                    shader = shader3;
                }
            }
            f9 = easeOut2;
            i2 = i6;
            f10 = f16;
            shader3 = shader;
            f11 = f24;
            f12 = f17;
            i6 = i2 + 1;
            f16 = f10;
            f17 = f12;
            easeOut2 = f9;
            f24 = f11;
            shader = shader3;
        }
        float f36 = f16;
        Shader shader6 = shader;
        float f37 = f24;
        int i7 = 255;
        float f38 = f17;
        int i8 = 0;
        while (true) {
            f7 = 8.0f;
            if (i8 >= 6) {
                break;
            }
            Random Random2 = RandomKt.Random(i8 + 3300);
            float nextFloat3 = (Random2.nextFloat() * 0.6f) + 0.4f;
            float nextFloat4 = Random2.nextFloat();
            float nextFloat5 = (Random2.nextFloat() * 9.0f) + 5.0f;
            float f39 = f15 * (f37 - ((((nextFloat3 * f3) * 1.3f) + nextFloat4) % f37)) * 0.9f;
            float sin3 = ((float) Math.sin(r5 * 3.1415927f)) * 46.0f * f4;
            if (sin3 > f37) {
                Path path3 = new Path();
                path3.moveTo(-10.0f, f39);
                for (int i9 = 1; i9 < 9; i9++) {
                    path3.lineTo((i9 * f13) / 8.0f, (((float) Math.sin((r11 / (18.0f * f5)) + (12.0f * f3) + i8)) * 8.0f * f5) + f39);
                }
                Paint paint6 = line;
                paint6.setStrokeWidth(nextFloat5 * f5 * 0.6f);
                paint6.setColor(argb(sin3, 255, 160, 48));
                canvas2.drawPath(path3, paint6);
            }
            i8++;
        }
        int i10 = 0;
        while (i10 < 3) {
            float f40 = i10;
            float coerceIn = RangesKt.coerceIn((f3 - ((0.14f * f40) + 0.3f)) / 0.3f, 0.0f, f37);
            if (coerceIn > 0.0f) {
                float sin4 = (((0.2f * f40) + 0.3f) * f13) + (((float) Math.sin((9.0f * f3) + f40)) * 20.0f * f5);
                float f41 = f15 * (0.75f - (0.45f * coerceIn));
                float sin5 = ((((float) Math.sin(3.1415927f * coerceIn)) * 40.0f) + 26.0f) * f5;
                if (sin5 > 1.0f) {
                    Paint paint7 = fill;
                    paint7.setShader(new RadialGradient(sin4, f41, sin5, new int[]{argb((1.0f - (coerceIn * 0.7f)) * 200.0f * f4, 255, TsExtractor.TS_STREAM_TYPE_DTS, 26), 0}, (float[]) null, Shader.TileMode.CLAMP));
                    canvas2.drawCircle(sin4, f41, sin5, paint7);
                    paint7.setShader(shader6);
                    paint7.setColor(argb((1.0f - coerceIn) * 200.0f * f4, 255, 232, 163));
                    canvas2.drawCircle(sin4, f41, sin5 * 0.4f, paint7);
                    i10++;
                    f37 = 1.0f;
                }
            }
            i10++;
            f37 = 1.0f;
        }
        int i11 = 232;
        int i12 = 0;
        char c = Typography.pound;
        int i13 = 0;
        while (i13 < 44) {
            Random Random3 = RandomKt.Random(i13 + FragmentTransaction.TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN);
            float nextFloat6 = Random3.nextFloat();
            float nextFloat7 = (Random3.nextFloat() * 0.9f) + 0.5f;
            float nextFloat8 = Random3.nextFloat();
            float nextFloat9 = (Random3.nextFloat() * 2.4f) + 1.0f;
            float f42 = (((nextFloat7 * f3) * 1.7f) + nextFloat8) % 1.0f;
            float coerceAtLeast = RangesKt.coerceAtLeast(f42 - 0.04f, 0.0f);
            float f43 = nextFloat6 * f13;
            float f44 = i13;
            float sin6 = (((float) Math.sin((f42 * f7) + f44)) * 26.0f * f5) + f43;
            float f45 = f15 - ((f42 * f15) * 1.05f);
            Paint paint8 = line;
            paint8.setStrokeWidth(1.4f * f5);
            float f46 = 1.0f - f42;
            paint8.setColor(argb(140.0f * f46 * f4, i7, ComposerKt.providerKey, 77));
            int i14 = i7;
            char c2 = c;
            canvas2.drawLine(f43 + (((float) Math.sin((coerceAtLeast * f7) + f44)) * 26.0f * f5), f15 - ((coerceAtLeast * f15) * 1.05f), sin6, f45, paint8);
            Paint paint9 = fill;
            paint9.setShader(null);
            paint9.setColor(argb(220.0f * f46 * f4, i14, ComposerKt.providerKey, 77));
            canvas2.drawCircle(sin6, f45, nextFloat9 * f5, paint9);
            if (f42 > 0.85f) {
                paint9.setColor(argb((f46 / 0.15f) * 180.0f * f4, i14, 246, 220));
                canvas2.drawCircle(sin6, f45, nextFloat9 * 2.4f * f5, paint9);
            }
            i13++;
            c = c2;
            i7 = i14;
            i12 = 0;
            i11 = 232;
            f7 = 8.0f;
            f13 = f;
        }
        int i15 = i11;
        int i16 = i12;
        int i17 = i7;
        float coerceIn2 = RangesKt.coerceIn((f3 - 0.58f) / 0.18f, 0.0f, 1.0f);
        if (coerceIn2 > 0.0f) {
            float easeOut3 = easeOut(coerceIn2) * f15 * 1.02f;
            float sin7 = ((((float) Math.sin(24.0f * f3)) * 0.06f) + 0.17f) * f * (1.0f - (0.35f * coerceIn2));
            float sin8 = ((float) Math.sin(f3 * 30.0f)) * 20.0f * f5;
            Path path4 = new Path();
            path4.moveTo(f14 - sin7, f15);
            float f47 = sin7 * 0.5f;
            float f48 = f15 - (easeOut3 * 0.6f);
            float f49 = f15 - easeOut3;
            path4.quadTo((f14 - f47) + sin8, f48, f14 + (1.4f * sin8), f49);
            path4.quadTo(f14 + f47 + sin8, f48, f14 + sin7, f15);
            path4.close();
            Paint paint10 = fill;
            f8 = 0.15f;
            Shader shader7 = null;
            paint10.setShader(new LinearGradient(0.0f, f15, 0.0f, f49, new int[]{argb(245.0f * f4, i17, 74, i16), argb(225.0f * f4, i17, 177, 42), argb(160.0f * f4, i17, 246, 220)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas2.drawPath(path4, paint10);
            paint10.setShader(null);
            float f50 = sin7 * 0.38f;
            Path path5 = new Path();
            path5.moveTo(f14 - f50, f15);
            float f51 = f50 * 0.5f;
            float f52 = sin8 * 0.7f;
            float f53 = f15 - (0.92f * easeOut3);
            path5.quadTo((f14 - f51) + f52, f48, f14 + sin8, f53);
            path5.quadTo(f14 + f51 + f52, f48, f14 + f50, f15);
            path5.close();
            int i18 = 0;
            paint10.setShader(new LinearGradient(0.0f, f15, 0.0f, f53, new int[]{argb(235.0f * f4, 255, i15, 163), argb(210.0f * f4, 255, 255, PsExtractor.VIDEO_STREAM_MASK), 0}, (float[]) null, Shader.TileMode.CLAMP));
            canvas2.drawPath(path5, paint10);
            paint10.setShader(null);
            Random Random4 = RandomKt.Random(9500);
            while (i18 < 24) {
                float nextFloat10 = (((i18 / 24.0f) * 3.1415927f) - 3.1415927f) + ((Random4.nextFloat() - 0.5f) * 0.3f);
                float easeOut4 = easeOut(coerceIn2) * f2 * 0.75f * ((Random4.nextFloat() * 0.8f) + 0.5f);
                double d = nextFloat10;
                float cos = f14 + (((float) Math.cos(d)) * easeOut4 * 0.8f);
                float sin9 = f2 + (((float) Math.sin(d)) * easeOut4) + (coerceIn2 * coerceIn2 * 40.0f * f5);
                float cos2 = f14 + (((float) Math.cos(d)) * easeOut4 * 0.55f);
                float sin10 = f2 + (((float) Math.sin(d)) * easeOut4 * 0.6f);
                Paint paint11 = line;
                paint11.setStrokeWidth(2.0f * f5);
                paint11.setColor(argb((1.0f - coerceIn2) * 210.0f * f4, 255, i15, 163));
                canvas2.drawLine(cos2, sin10, cos, sin9, paint11);
                i18++;
                canvas2 = canvas;
                shader7 = shader7;
            }
            shader2 = shader7;
            i = 255;
            if (coerceIn2 > 0.6f) {
                Paint paint12 = fill;
                paint12.setShader(shader2);
                paint12.setColor(argb(((coerceIn2 - 0.6f) / 0.4f) * 90.0f * f4, 255, 216, 122));
                canvas.drawRect(f36 * 0.15f, f38 * 0.15f, f * 1.15f, f2 * 1.15f, paint12);
            }
        } else {
            i = i17;
            f8 = 0.15f;
            shader2 = null;
        }
        float bell = bell((f3 - 0.7f) / 0.16f);
        if (bell > 0.01f) {
            Paint paint13 = fill;
            paint13.setShader(shader2);
            paint13.setColor(argb(bell * 150.0f * f4, i, 177, 42));
            canvas.drawRect(f36 * f8, f38 * f8, f * 1.15f, f2 * 1.15f, paint13);
        }
        hudLabel(canvas, f, "THERMAL ▸ OVERDRIVE", f14, f2 * 0.13f, 0.024f, bell((f3 - 0.1f) / 0.62f) * 190.0f * f4, 255, ComposerKt.providerKey, 77);
    }

    private static final void drawThunder(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        int i;
        float f6;
        int i2;
        float f7;
        float f8;
        Shader shader;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        int i3;
        float f14;
        int i4;
        float f15 = f;
        float f16 = f5;
        float f17 = f15 / 2.0f;
        float f18 = f2 * 0.46f;
        float f19 = f2 * 0.62f;
        float sin = (((float) Math.sin(43.0f * f3)) * 0.32f * ((float) Math.sin(13.0f * f3))) + 0.68f;
        Paint paint = fill;
        float f20 = f15 * 0.5f;
        float f21 = -f2;
        paint.setShader(new RadialGradient(f20, f21 * 0.12f, f15 * 0.95f, new int[]{argb(118.0f * f4 * sin, 36, 51, 102), 0}, (float[]) null, Shader.TileMode.CLAMP));
        float f22 = -f15;
        float f23 = f22 * 0.15f;
        float f24 = f21 * 0.15f;
        float f25 = 1.15f * f15;
        canvas.drawRect(f23, f24, f25, f2 * 0.9f, paint);
        float f26 = f21 * 0.04f;
        paint.setShader(new RadialGradient(f20, f26, f15 * 0.58f, new int[]{argb(92.0f * f4 * sin, 83, 62, 158), 0}, (float[]) null, Shader.TileMode.CLAMP));
        float f27 = 0.7f;
        canvas.drawRect(f23, f24, f25, f2 * 0.7f, paint);
        paint.setShader(null);
        int i5 = 0;
        while (true) {
            i = 3;
            f6 = 0.0f;
            if (i5 >= 3) {
                break;
            }
            Random Random = RandomKt.Random(i5 + 7600);
            float nextFloat = f15 * ((Random.nextFloat() * 0.64f) + 0.18f);
            float nextFloat2 = ((Random.nextFloat() * 130.0f) + 70.0f) * f16;
            float nextFloat3 = (f3 - ((Random.nextFloat() * 0.26f) + 0.03f)) / 0.06f;
            if (nextFloat3 < 0.0f || nextFloat3 > 1.0f) {
                i4 = i5;
            } else {
                Paint paint2 = fill;
                paint2.setShader(new RadialGradient(nextFloat, 0.0f, nextFloat2, new int[]{argb((1.0f - nextFloat3) * 80.0f * f4, 196, 210, 255), 0}, (float[]) null, Shader.TileMode.CLAMP));
                i4 = i5;
                canvas.drawRect(f22 * 0.1f, f21 * 0.1f, 1.1f * f15, 0.55f * f2, paint2);
                paint2.setShader(null);
            }
            i5 = i4 + 1;
        }
        Canvas canvas2 = canvas;
        float[] fArr = {0.04f, 0.13f, 0.22f};
        int i6 = 0;
        while (i6 < i) {
            float f28 = (f3 - fArr[i6]) / 0.08f;
            if (f28 < f6 || f28 > 1.0f) {
                f14 = f27;
            } else {
                Random Random2 = RandomKt.Random(i6 + 4200);
                float nextFloat4 = f15 * ((Random2.nextFloat() * f27) + 0.15f);
                float nextFloat5 = f17 + ((Random2.nextFloat() - 0.5f) * f15 * 0.5f);
                float nextFloat6 = f18 + ((Random2.nextFloat() - 0.5f) * f2 * 0.3f);
                f14 = f27;
                float f29 = 1.0f - f28;
                drawBolt(canvas2, boltPath(nextFloat4, -12.0f, nextFloat5, nextFloat6, 6, f15 * 0.12f, Random2), 0.8f * f29 * f4, f16);
                if (f28 > 0.4f) {
                    Paint paint3 = fill;
                    paint3.setShader(null);
                    paint3.setColor(argb(f29 * 130.0f * f4, 255, 255, 255));
                    canvas2.drawCircle(nextFloat5, nextFloat6, ((((f28 - 0.4f) / 0.6f) * 30.0f) + 4.0f) * f16, paint3);
                }
            }
            i6++;
            f27 = f14;
            i = 3;
            f6 = 0.0f;
        }
        float f30 = f27;
        float f31 = f3 - 0.28f;
        float bell = bell(f31 / 0.5f);
        if (bell > 0.01f) {
            float easeOut = easeOut(RangesKt.coerceIn(f31 / 0.09f, 0.0f, 1.0f));
            float sin2 = ((((float) Math.sin(96.0f * f3)) * 0.24f) + FINALE_AT) * bell * f4;
            float f32 = f21 * 0.06f;
            float lerpF = SplashScreenKt.lerpF(f32, f19, easeOut);
            float f33 = 0.15f * f15;
            Paint paint4 = fill;
            float f34 = f17 - f33;
            float f35 = f17 + f33;
            f9 = 0.13f;
            f11 = 0.42f;
            paint4.setShader(new LinearGradient(f34, 0.0f, f35, 0.0f, new int[]{0, argb(58.0f * sin2, 111, 140, 255), 0}, (float[]) null, Shader.TileMode.CLAMP));
            float f36 = 1.0f;
            float f37 = 0.0f;
            f10 = 0.34f;
            canvas2.drawRect(f34, f32, f35, lerpF, paint4);
            paint4.setShader(new LinearGradient(f34, 0.0f, f35, 0.0f, new int[]{0, argb(150.0f * sin2, 184, 200, 255), 0}, (float[]) null, Shader.TileMode.CLAMP));
            float f38 = f33 * 0.42f;
            canvas.drawRect(f17 - f38, f32, f17 + f38, lerpF, paint4);
            paint4.setShader(new LinearGradient(f34, 0.0f, f35, 0.0f, new int[]{0, argb(255.0f * sin2, 255, 255, 255), 0}, (float[]) null, Shader.TileMode.CLAMP));
            float f39 = f33 * 0.13f;
            float f40 = f17 - f39;
            float f41 = f17 + f39;
            canvas2 = canvas;
            canvas2.drawRect(f40, f32, f41, lerpF, paint4);
            paint4.setShader(null);
            Random Random3 = RandomKt.Random(5150);
            float f42 = f33 * 0.34f;
            float f43 = f33 * 0.12f;
            float f44 = f15 * 0.05f;
            float f45 = sin2 * 0.95f;
            drawBolt(canvas2, boltPath(f17 - f42, f32, f17 - f43, lerpF, 9, f44, Random3), f45, f16);
            drawBolt(canvas2, boltPath(f17 + f42, f32, f17 + f43, lerpF, 9, f44, Random3), f45, f16);
            int i7 = 0;
            while (i7 < 2) {
                float f46 = i7;
                float coerceIn = RangesKt.coerceIn((f3 - ((0.07f * f46) + 0.34f)) / 0.1f, f37, f36) * bell * 0.6f * f4;
                if (coerceIn > 0.02f) {
                    float f47 = f17 + ((i7 == 0 ? -1.0f : f36) * f15 * ((f46 * 0.06f) + 0.26f));
                    float f48 = f19 * ((f46 * 0.1f) + 0.8f);
                    Paint paint5 = fill;
                    float f49 = f47 - f44;
                    float f50 = f47 + f44;
                    f13 = f36;
                    paint5.setShader(new LinearGradient(f49, 0.0f, f50, 0.0f, new int[]{0, argb(140.0f * coerceIn, 168, TsExtractor.TS_PACKET_SIZE, 255), 0}, (float[]) null, Shader.TileMode.CLAMP));
                    i3 = i7;
                    canvas2.drawRect(f49, f26, f50, f48, paint5);
                    paint5.setShader(null);
                    drawBolt(canvas2, boltPath(f47, f26, f47 + (0.03f * f15), f48, 7, f15 * 0.07f, RandomKt.Random(i3 + 4700)), coerceIn, f16);
                } else {
                    f13 = f36;
                    i3 = i7;
                }
                i7 = i3 + 1;
                f36 = f13;
                f37 = 0.0f;
            }
            float f51 = f36;
            if (easeOut >= f51) {
                float f52 = f3 - 0.36f;
                float bell2 = bell(f52 / 0.12f);
                if (bell2 > 0.01f) {
                    Paint paint6 = fill;
                    paint6.setShader(null);
                    paint6.setColor(argb(140.0f * bell2 * f4, 255, 255, 255));
                    canvas2.drawCircle(f17, f19, ((bell2 * 90.0f) + 30.0f) * f16, paint6);
                    i2 = 255;
                    f7 = f17;
                    shader = null;
                    f8 = f19;
                    shockRing(canvas2, f7, f8, RangesKt.coerceIn(f52 / 0.16f, 0.0f, f51), f15 * 0.4f, 184, 200, 255, f4, f16, 5.0f);
                }
            }
            f7 = f17;
            i2 = 255;
            f8 = f19;
            shader = null;
        } else {
            i2 = 255;
            f7 = f17;
            f8 = f19;
            shader = null;
            f9 = 0.13f;
            f10 = 0.34f;
            f11 = 0.42f;
        }
        float coerceIn2 = RangesKt.coerceIn((f3 - 0.36f) / f11, 0.0f, 1.0f);
        if (coerceIn2 > 0.0f) {
            float bell3 = bell(coerceIn2);
            canvas2.save();
            canvas2.translate(f7, f8);
            canvas2.scale(1.0f, f10);
            Paint paint7 = fill;
            float f53 = f15 * f11;
            paint7.setShader(new RadialGradient(0.0f, 0.0f, f53, new int[]{argb(120.0f * bell3 * f4, 126, 156, i2), 0}, (float[]) null, Shader.TileMode.CLAMP));
            float f54 = 0.0f;
            canvas2.drawCircle(0.0f, 0.0f, f53, paint7);
            paint7.setShader(shader);
            int i8 = 0;
            while (i8 < 3) {
                float coerceIn3 = RangesKt.coerceIn((coerceIn2 - (i8 * 0.18f)) / 0.34f, f54, 1.0f);
                if (coerceIn3 <= f54 || coerceIn3 >= 1.0f) {
                    f12 = 0.0f;
                } else {
                    Paint paint8 = line;
                    float f55 = 1.0f - coerceIn3;
                    paint8.setStrokeWidth(((4.5f * f55) + f30) * f16);
                    paint8.setColor(argb(f55 * f55 * 235.0f * f4, 158, 184, i2));
                    f12 = 0.0f;
                    canvas2.drawCircle(0.0f, 0.0f, easeOut(coerceIn3) * f15 * 0.46f, paint8);
                }
                i8++;
                f54 = f12;
            }
            canvas2.restore();
            int i9 = 0;
            while (i9 < 6) {
                float f56 = (i9 * 1.0471976f) + (3.0f * f3);
                float f57 = ((0.16f * coerceIn2) + 0.26f) * f15;
                double d = f56;
                double d2 = f56 + 0.55f;
                drawBolt(canvas2, boltPath(f7 + (((float) Math.cos(d)) * f57), f8 + (((float) Math.sin(d)) * f57 * 0.34f), f7 + (((float) Math.cos(d2)) * f57), f8 + (((float) Math.sin(d2)) * f57 * 0.34f), 4, f16 * 24.0f, RandomKt.Random(i9 + 3900)), 0.85f * bell3 * f4, f16);
                i9++;
                f15 = f;
            }
            int i10 = 0;
            while (i10 < 18) {
                Random Random4 = RandomKt.Random(i10 + 8300);
                float nextFloat7 = (Random4.nextFloat() - 0.5f) * f * 0.5f;
                float nextFloat8 = (((((Random4.nextFloat() * 0.9f) + 0.5f) * f3) * 1.7f) + Random4.nextFloat()) % 1.0f;
                Paint paint9 = fill;
                paint9.setShader(null);
                paint9.setColor(argb(((float) Math.sin(nextFloat8 * 3.1415927f)) * 190.0f * bell3 * f4, 196, 210, 255));
                canvas2.drawCircle(nextFloat7 + f7 + (((float) Math.sin((7.0f * nextFloat8) + i10)) * 16.0f * f16), f8 - ((nextFloat8 * f2) * f11), ((Random4.nextFloat() * 1.5f) + 0.9f) * f5, paint9);
                i10++;
                f16 = f5;
            }
        }
        hudLabel(canvas2, f, "⚠ THUNDER DESCENDS", f7, f2 * f9, 0.024f, bell((f3 - 0.1f) / 0.62f) * 190.0f * f4, 196, 210, 255);
    }

    private static final void drawSparkle(Canvas canvas, float f, float f2, float f3, float f4, int i) {
        if (f3 <= 0.4f || f4 <= 3.0f) {
            return;
        }
        float nextFloat = RandomKt.Random((i * 31) + 7).nextFloat() * 3.1415927f;
        Path path = new Path();
        for (int i2 = 0; i2 < 8; i2++) {
            float f5 = (i2 * 0.7853982f) + nextFloat;
            float f6 = i2 % 2 == 0 ? f3 : 0.3f * f3;
            double d = f5;
            float cos = (((float) Math.cos(d)) * f6) + f;
            float sin = (((float) Math.sin(d)) * f6) + f2;
            if (i2 == 0) {
                path.moveTo(cos, sin);
            } else {
                path.lineTo(cos, sin);
            }
        }
        path.close();
        Paint paint = fill;
        paint.setShader(null);
        paint.setColor(argb(f4, 255, 246, 220));
        canvas.drawPath(path, paint);
    }

    private static final void drawAnime(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        float clamp01;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        int argb;
        Canvas canvas2 = canvas;
        float f12 = f;
        float f13 = f12 / 2.0f;
        float f14 = f2 * 0.46f;
        float f15 = 0.6f;
        float hypot = ((float) Math.hypot(f12, f2)) * 0.6f;
        float f16 = 0.3f;
        float clamp012 = SplashScreenKt.clamp01(f3 / 0.3f);
        float f17 = 0.01f;
        float f18 = 0.1f;
        Shader shader = null;
        if (clamp012 > 0.01f) {
            float f19 = f12 / 16.0f;
            float f20 = f19 * 0.5f;
            float f21 = f20;
            int i = 0;
            while (f21 < f2) {
                float f22 = f16;
                float f23 = f20 + (i % 2 == 1 ? f20 : 0.0f);
                while (f23 < f12) {
                    float f24 = f15;
                    float clamp013 = SplashScreenKt.clamp01(((float) Math.hypot(f23 - f13, f21 - f14)) / (hypot * 0.9f));
                    Paint paint = fill;
                    paint.setShader(shader);
                    paint.setColor(argb(((clamp013 * 0.5f) + 0.1f) * 255.0f * clamp012 * f4, 232, 222, PsExtractor.AUDIO_STREAM));
                    canvas2.drawCircle(f23, f21, ((clamp013 * 2.8f) + f24) * f5 * clamp012, paint);
                    f23 += f19;
                    f12 = f;
                    f15 = f24;
                    f17 = f17;
                    shader = null;
                }
                f21 += f19;
                i++;
                f12 = f;
                f16 = f22;
                shader = null;
            }
        }
        float f25 = f16;
        float f26 = f15;
        float f27 = f17;
        float f28 = 0.12f;
        if (f3 < 0.32f) {
            clamp01 = SplashScreenKt.clamp01((f3 - 0.02f) / 0.24f);
        } else {
            clamp01 = 1.0f - (SplashScreenKt.clamp01((f3 - 0.32f) / 0.12f) * 0.8f);
        }
        float f29 = clamp01;
        float f30 = 0.34f;
        int i2 = 220;
        int i3 = 255;
        if (f29 > 0.02f) {
            int i4 = 0;
            while (i4 < 44) {
                Random Random = RandomKt.Random(i4 + 6400);
                float nextFloat = (i4 * 0.14279968f) + ((Random.nextFloat() - 0.5f) * 0.05f);
                float f31 = 1.25f * hypot;
                float nextFloat2 = ((Random.nextFloat() * f18) + f30) * hypot * (((1.0f - f29) * 0.25f) + 1.0f);
                float f32 = f28;
                float f33 = (((((i4 * 7) % 5) * 0.55f) / 4.0f) + 0.45f) * f29 * 225.0f * f4;
                Paint paint2 = line;
                float f34 = f30;
                paint2.setStrokeWidth(((((i4 * 3) % 4) * 0.7f) + 0.9f) * f5);
                if (i4 % 5 == 0) {
                    f11 = f18;
                    argb = argb(f33, i3, 232, 163);
                } else {
                    f11 = f18;
                    argb = argb(f33, 242, 236, i2);
                }
                paint2.setColor(argb);
                double d = nextFloat;
                canvas2.drawLine((((float) Math.cos(d)) * f31) + f13, (((float) Math.sin(d)) * f31) + f14, (((float) Math.cos(d)) * nextFloat2) + f13, (((float) Math.sin(d)) * nextFloat2) + f14, paint2);
                i4++;
                canvas2 = canvas;
                i3 = 255;
                f28 = f32;
                f18 = f11;
                f30 = f34;
                hypot = hypot;
                i2 = 220;
            }
        }
        float f35 = f28;
        float f36 = hypot;
        float f37 = f30;
        float f38 = f18;
        int i5 = 0;
        int i6 = i3;
        for (int i7 = 0; i7 < 14; i7++) {
            Random Random2 = RandomKt.Random(i7 + 9700);
            float sin = (((float) Math.sin((11.0f * f3) + (i7 * 2.1f))) * 0.65f) + 0.35f;
            float nextFloat3 = ((Random2.nextFloat() * 0.65f) + 0.35f) * sin * 235.0f * f4;
            if (nextFloat3 > 4.0f) {
                drawSparkle(canvas, Random2.nextFloat() * f, Random2.nextFloat() * f2, ((Random2.nextFloat() * 9.0f) + 4.0f) * f5 * ((sin * 0.4f) + f26), nextFloat3, i7);
            }
        }
        float clamp014 = SplashScreenKt.clamp01((f3 - 0.16f) / 0.14f);
        float f39 = f3 - f25;
        float coerceIn = RangesKt.coerceIn(f39 / f35, 0.0f, 1.0f);
        if (clamp014 <= f27 || coerceIn >= 1.0f) {
            f6 = 235.0f;
            f7 = f13;
            f8 = f14;
            f9 = 0.0f;
        } else {
            float f40 = ((90.0f * clamp014) + 10.0f) * f5;
            float f41 = (1.0f - coerceIn) * clamp014;
            Paint paint3 = fill;
            f6 = 235.0f;
            f9 = 0.0f;
            f8 = f14;
            f7 = f13;
            paint3.setShader(new RadialGradient(f7, f8, f40, new int[]{argb(200.0f * f41 * f4, i6, 246, 220), argb(f41 * 90.0f * f4, i6, 140, 200), 0}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawCircle(f7, f8, f40, paint3);
            paint3.setShader(null);
        }
        if (coerceIn > f9) {
            float easeOutBack = f * f37 * SplashScreenKt.easeOutBack(coerceIn) * ((((float) Math.sin(26.0f * f3)) * 0.035f) + 1.0f);
            float f42 = f3 * 0.9f;
            float f43 = f8;
            float f44 = f7;
            Path drawAnime$starPath = drawAnime$starPath(12, f42, easeOutBack, f44, f43, 1.0f);
            Paint paint4 = fill;
            paint4.setShader(new LinearGradient(f44 - easeOutBack, f43 - easeOutBack, f44 + easeOutBack, f43 + easeOutBack, new int[]{argb(250.0f * f4, i6, 216, 74), argb(240.0f * f4, i6, 122, 176)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawPath(drawAnime$starPath, paint4);
            paint4.setShader(null);
            Paint paint5 = line;
            paint5.setStrokeWidth(5.0f * f5);
            paint5.setColor(argb(245.0f * f4, i6, i6, i6));
            canvas.drawPath(drawAnime$starPath, paint5);
            Path drawAnime$starPath2 = drawAnime$starPath(12, f42, easeOutBack, f44, f43, 0.56f);
            paint4.setColor(argb(f4 * f6, i6, 246, 220));
            canvas.drawPath(drawAnime$starPath2, paint4);
            paint5.setStrokeWidth(2.4f * f5);
            paint5.setColor(argb(200.0f * f4, i6, 184, 58));
            canvas.drawPath(drawAnime$starPath2, paint5);
            paint4.setColor(argb(255.0f * f4, i6, 92, 200));
            canvas.drawCircle(f44, f43, easeOutBack * f38, paint4);
            shockRing(canvas, f44, f43, coerceIn, f36, 255, 232, 163, f4, f5, 6.0f);
            f10 = f44;
            float bell = bell(f39 / 0.13f);
            float f45 = 1.15f;
            if (bell > f27) {
                paint4.setShader(null);
                paint4.setColor(argb(bell * 165.0f * f4, i6, i6, i6));
                canvas.drawRect(0.15f * (-f), 0.15f * (-f2), f * 1.15f, f2 * 1.15f, paint4);
            }
            while (i5 < 10) {
                float sin2 = ((((float) Math.sin((9.0f * f3) + r0)) * 0.35f) + f45) * easeOutBack;
                double d2 = (0.62831855f * i5) + (2.4f * f3);
                drawSparkle(canvas, (((float) Math.cos(d2)) * sin2) + f10, f43 + (((float) Math.sin(d2)) * sin2), ((Math.abs((float) Math.sin((7.0f * f3) + r0)) * 5.0f) + 4.0f) * f5, coerceIn * ((((float) Math.sin((13.0f * f3) + (1.7f * r0))) * 0.5f) + 0.5f) * 230.0f * f4, i5 + 3);
                i5++;
                f45 = 1.15f;
            }
        } else {
            f10 = f7;
        }
        hudLabel(canvas, f, "★ SPARKLE IMPACT", f10, f2 * 0.13f, 0.024f, bell((f3 - 0.08f) / f26) * 190.0f * f4, 255, 232, 163);
    }

    private static final Path drawAnime$starPath(int i, float f, float f2, float f3, float f4, float f5) {
        Path path = new Path();
        int i2 = i * 2;
        for (int i3 = 0; i3 < i2; i3++) {
            float f6 = (i3 * (3.1415927f / i)) + f;
            float nextFloat = (RandomKt.Random(i3 + 2600).nextFloat() * 0.2f) + 0.8f;
            float f7 = (i3 % 2 == 0 ? nextFloat * f2 : nextFloat * 0.52f * f2) * f5;
            double d = f6;
            float cos = (((float) Math.cos(d)) * f7) + f3;
            float sin = (((float) Math.sin(d)) * f7) + f4;
            if (i3 == 0) {
                path.moveTo(cos, sin);
            } else {
                path.lineTo(cos, sin);
            }
        }
        path.close();
        return path;
    }

    private static final void drawMemeFace(Canvas canvas, float f, float f2, float f3, float f4, int i, float f5, float f6, float f7) {
        if (f3 <= 1.0f || f5 <= 0.03f) {
            return;
        }
        canvas.save();
        canvas.translate(f, f2);
        canvas.rotate(deg(f4));
        Paint paint = fill;
        paint.setShader(null);
        paint.setColor(argb(255.0f * f5 * f7, 255, 216, 74));
        canvas.drawCircle(0.0f, 0.0f, f3, paint);
        Paint paint2 = line;
        paint2.setStrokeWidth(2.6f * f6);
        float f8 = 235.0f * f5 * f7;
        paint2.setColor(argb(f8, 58, 42, 10));
        canvas.drawCircle(0.0f, 0.0f, f3, paint2);
        float f9 = 245.0f * f5 * f7;
        paint2.setColor(argb(f9, 42, 30, 8));
        if (i == 0) {
            paint2.setStrokeWidth(f3 * 0.11f);
            float f10 = -f3;
            float f11 = 0.5f * f10;
            float f12 = f10 * 0.08f;
            canvas.drawArc(new RectF(f10 * 0.64f, f11, f10 * 0.14f, f12), 180.0f, 180.0f, false, paint2);
            canvas.drawArc(new RectF(f3 * 0.14f, f11, f3 * 0.64f, f12), 180.0f, 180.0f, false, paint2);
            canvas.drawArc(new RectF(f10 * 0.52f, f10 * 0.22f, f3 * 0.52f, 0.56f * f3), 25.0f, 130.0f, false, paint2);
        } else if (i == 1) {
            paint2.setStrokeWidth(f3 * 0.11f);
            float f13 = -f3;
            float f14 = f13 * 0.52f;
            float f15 = 0.06f * f13;
            canvas.drawArc(new RectF(f13 * 0.64f, f14, f13 * 0.14f, f15), 180.0f, 180.0f, false, paint2);
            canvas.drawArc(new RectF(f3 * 0.14f, f14, f3 * 0.64f, f15), 180.0f, 180.0f, false, paint2);
            paint.setColor(argb(f9, 42, 30, 8));
            float f16 = f3 * 0.62f;
            canvas.drawArc(new RectF(f13 * 0.48f, f13 * 0.16f, 0.48f * f3, f16), 0.0f, 180.0f, true, paint);
            paint.setColor(argb(225.0f * f5 * f7, 111, 180, 255));
            float f17 = 0.46f * f13;
            float f18 = 0.18f * f3;
            canvas.drawOval(new RectF(f13 * 0.94f, f17, f13 * 0.62f, f18), paint);
            canvas.drawOval(new RectF(f16, f17, 0.94f * f3, f18), paint);
        } else if (i == 2) {
            paint.setColor(argb(f9, 42, 30, 8));
            float f19 = -f3;
            float f20 = f19 * 0.22f;
            float f21 = f3 * 0.14f;
            canvas.drawCircle(f19 * 0.36f, f20, f21, paint);
            canvas.drawCircle(f3 * 0.36f, f20, f21, paint);
            float f22 = f3 * 0.52f;
            canvas.drawOval(new RectF(f20, f21, f3 * 0.22f, f22), paint);
            paint.setColor(argb(f8, 143, 200, 255));
            canvas.drawOval(new RectF(f22, 1.02f * f19, 0.86f * f3, f19 * 0.52f), paint);
        } else {
            paint2.setStrokeWidth(0.1f * f3);
            float f23 = -f3;
            float f24 = 0.26f * f23;
            float f25 = 0.3f * f23;
            canvas.drawLine(f23 * 0.62f, f24, f23 * 0.16f, f25, paint2);
            canvas.drawLine(f3 * 0.16f, f25, f3 * 0.62f, f24, paint2);
            paint.setColor(argb(f9, 42, 30, 8));
            float f26 = 0.12f * f23;
            float f27 = 0.09f * f3;
            canvas.drawCircle(f23 * 0.36f, f26, f27, paint);
            canvas.drawCircle(f3 * 0.36f, f26, f27, paint);
            paint2.setColor(argb(f9, 42, 30, 8));
            canvas.drawArc(new RectF(0.5f * f23, f23 * 0.04f, 0.44f * f3, f3 * 0.52f), 300.0f, 110.0f, false, paint2);
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void drawMeme(android.graphics.Canvas r35, float r36, float r37, float r38, float r39, float r40) {
        /*
            Method dump skipped, instructions count: 1007
            To view this dump add '--comments-level debug' option
        */
        
    }
}
