package com.icq.wd.service;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;

/* compiled from: PulseSfx.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0019\b\u0007\u0018\u0000 :2\u00020\u0001:\u0002:;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000f\u001a\u00020\u0007J\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0011J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015H\u0002J\u001a\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002J8\u0010$\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u0015H\u0002J8\u0010)\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J(\u0010,\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010-\u001a\u00020\u001bH\u0002J\u0010\u0010.\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J(\u0010/\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u00100\u001a\u00020\u001bH\u0002J\b\u00101\u001a\u00020\u001bH\u0002J\b\u00102\u001a\u00020\u001bH\u0002J\u0010\u00103\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u0015H\u0002J\b\u00104\u001a\u00020\u001bH\u0002J\b\u00105\u001a\u00020\u001bH\u0002J\b\u00106\u001a\u00020\u001bH\u0002J\b\u00107\u001a\u00020\u001bH\u0002J\b\u00108\u001a\u00020\u001bH\u0002J\b\u00109\u001a\u00020\u001bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/icq/wd/service/PulseSfx;", "", "<init>", "()V", "track", "Landroid/media/AudioTrack;", "released", "", "releaseNanos", "", "lock", "voices", "Ljava/util/ArrayList;", "Lcom/icq/wd/service/PulseSfx$Voice;", "Lkotlin/collections/ArrayList;", TtmlNode.START, "play", "", "fx", "Lcom/icq/wd/service/PulseFx;", "param", "", "gain", "release", "mixLoop", "t", "synthesize", "", "rnd", "Lkotlin/random/Random$Default;", "n", "", "sec", "render", "buf", "", "note", "dur", "freq", "tau", "amp", "mixSweep", "f0", "f1", "sweep", "pulse", "charge", "zap", "crackle", "impact", "shatter", "riser", "lockHit", "tick", "blip", "sparkle", "chime", "finale", "Companion", "Voice", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PulseSfx {
    private static final int CHUNK = 1024;
    private static final int MAX_VOICES = 24;
    private static final int SR = 44100;
    private static final String TAG = "PulseSfx";
    private long releaseNanos;
    private volatile boolean released;
    private AudioTrack track;
    public static final int $stable = 8;
    private final Object lock = new Object();
    private final ArrayList<Voice> voices = new ArrayList<>();
    private final Random.Companion rnd = Random.INSTANCE;

    /* compiled from: PulseSfx.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PulseFx.values().length];
            try {
                iArr[PulseFx.PULSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PulseFx.CHARGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PulseFx.SWEEP_UP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PulseFx.ZAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PulseFx.CRACKLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PulseFx.IMPACT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PulseFx.SHATTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PulseFx.RISER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PulseFx.LOCK.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[PulseFx.TICK.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[PulseFx.BLIP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[PulseFx.CHIRP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[PulseFx.SHIMMER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[PulseFx.SPARKLE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[PulseFx.CHIME.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[PulseFx.FINALE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: PulseSfx.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/icq/wd/service/PulseSfx$Voice;", "", "pcm", "", "pos", "", "gain", "", "<init>", "([SIF)V", "getPcm", "()[S", "getPos", "()I", "setPos", "(I)V", "getGain", "()F", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Voice {
        private final float gain;
        private final short[] pcm;
        private int pos;

        public Voice(short[] pcm, int i, float f) {
            Intrinsics.checkNotNullParameter(pcm, "pcm");
            this.pcm = pcm;
            this.pos = i;
            this.gain = f;
        }

        public final float getGain() {
            return this.gain;
        }

        public final short[] getPcm() {
            return this.pcm;
        }

        public final int getPos() {
            return this.pos;
        }

        public final void setPos(int i) {
            this.pos = i;
        }
    }

    public final boolean start() {
        if (this.track != null) {
            return true;
        }
        try {
            final AudioTrack build = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(13).setContentType(4).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(SR).setChannelMask(4).build()).setBufferSizeInBytes(Math.max(AudioTrack.getMinBufferSize(SR, 4, 2), 8192)).setTransferMode(1).build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            build.play();
            this.track = build;
            Thread thread = new Thread(new Runnable() { // from class: com.icq.wd.service.PulseSfx$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PulseSfx.this.mixLoop(build);
                }
            }, "pulse-sfx-mixer");
            thread.setDaemon(true);
            thread.start();
            return true;
        } catch (Throwable th) {
            Log.w(TAG, "AudioTrack init failed: " + th);
            return false;
        }
    }

    public static /* synthetic */ void play$default(PulseSfx pulseSfx, PulseFx pulseFx, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        pulseSfx.play(pulseFx, f, f2);
    }

    public final void play(PulseFx fx, float param, float gain) {
        Intrinsics.checkNotNullParameter(fx, "fx");
        if (this.released) {
            return;
        }
        try {
            short[] synthesize = synthesize(fx, param);
            if (synthesize.length == 0) {
                return;
            }
            synchronized (this.lock) {
                if (this.voices.size() >= 24) {
                    this.voices.remove(0);
                }
                this.voices.add(new Voice(synthesize, 0, gain));
            }
        } catch (Throwable th) {
            Log.w(TAG, "synthesize " + fx + " failed: " + th);
        }
    }

    public final void release() {
        if (this.released) {
            return;
        }
        this.releaseNanos = System.nanoTime();
        this.released = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0105, code lost:
    
        r14.release();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mixLoop(android.media.AudioTrack r14) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        
    }

    private final short[] synthesize(PulseFx fx, float param) {
        switch (WhenMappings.$EnumSwitchMapping$0[fx.ordinal()]) {
            case 1:
                return pulse();
            case 2:
                return charge(param);
            case 3:
                return sweep(0.55f, 520.0f, 4200.0f, 0.3f);
            case 4:
                return zap(0.24f, 2600.0f, 380.0f, 0.42f);
            case 5:
                return crackle();
            case 6:
                return impact();
            case 7:
                return shatter();
            case 8:
                return riser(RangesKt.coerceIn(param, 0.2f, 3.0f));
            case 9:
                return lockHit();
            case 10:
                return tick();
            case 11:
                return blip();
            case 12:
                return sweep(0.42f, 700.0f, 2800.0f, 0.34f);
            case 13:
                return sweep(0.65f, 950.0f, 6800.0f, 0.3f);
            case 14:
                return sparkle();
            case 15:
                return chime();
            case 16:
                return finale();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final int n(float sec) {
        return RangesKt.coerceAtLeast((int) (sec * 44100.0f), 2);
    }

    static /* synthetic */ short[] render$default(PulseSfx pulseSfx, float[] fArr, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        return pulseSfx.render(fArr, f);
    }

    private final short[] render(float[] buf, float gain) {
        short[] sArr = new short[buf.length];
        int length = buf.length;
        for (int i = 0; i < length; i++) {
            sArr[i] = (short) RangesKt.coerceIn((int) (buf[i] * gain * 32767.0f), -32768, 32767);
        }
        return sArr;
    }

    private final void note(float[] buf, int start, float dur, float freq, float tau, float amp) {
        int n = n(dur);
        double d = 0.0d;
        for (int i = 0; i < n; i++) {
            int i2 = start + i;
            if (i2 >= buf.length) {
                return;
            }
            d += (freq * 6.283185307179586d) / 44100.0d;
            Object r6 = null;
            buf[i2] = buf[i2] + ((float) (((Math.sin(d) * 0.8d) + (Math.sin(2.0d * d) * 0.2d)) * (i / 44100.0f < 0.006f ? r6 / 0.006f : 1.0f) * ((float) Math.exp((-r6) / tau)) * amp));
        }
    }

    private final void mixSweep(float[] buf, int start, float dur, float f0, float f1, float gain) {
        int n = n(dur);
        float f = f1 / f0;
        double d = 0.0d;
        for (int i = 0; i < n; i++) {
            int i2 = start + i;
            if (i2 >= buf.length) {
                return;
            }
            float coerceIn = RangesKt.coerceIn((i / 44100.0f) / dur, 0.0f, 1.0f);
            d += (RangesKt.coerceIn((float) (f0 * Math.pow(f, coerceIn)), 60.0f, 15000.0f) * 6.283185307179586d) / 44100.0d;
            buf[i2] = buf[i2] + ((float) ((Math.sin(d) + (Math.sin(2.0d * d) * 0.2199999988079071d)) * ((float) Math.pow((float) Math.sin(coerceIn * 3.1415927f), 0.75d)) * gain * 0.75d));
        }
    }

    private final short[] sweep(float dur, float f0, float f1, float gain) {
        float[] fArr = new float[n(dur)];
        mixSweep(fArr, 0, dur, f0, f1, gain);
        return render$default(this, fArr, 0.0f, 2, null);
    }

    private final short[] pulse() {
        int n = n(0.55f);
        float[] fArr = new float[n];
        double d = 0.0d;
        for (int i = 0; i < n; i++) {
            float f = i / 44100.0f;
            float f2 = -f;
            d += (((((float) Math.exp(f2 / 0.055f)) * 47.0f) + 48.0f) * 6.283185307179586d) / 44100.0d;
            double sin = Math.sin(d) * ((float) Math.exp(f2 / 0.2f));
            if (f < 0.014f) {
                sin += ((this.rnd.nextFloat() * 2.0f) - 1.0f) * (1.0f - (f / 0.014f)) * 0.35f;
            }
            fArr[i] = (float) (sin * 0.6200000047683716d);
        }
        return render$default(this, fArr, 0.0f, 2, null);
    }

    private final short[] charge(float param) {
        int n = n(0.2f);
        float[] fArr = new float[n];
        float f = 145.0f * param;
        double d = 0.0d;
        double d2 = 0.0d;
        for (int i = 0; i < n; i++) {
            float f2 = -(i / 44100.0f);
            d += ((((((float) Math.exp(f2 / 0.028f)) * 0.55f) + 1.0f) * f) * 6.283185307179586d) / 44100.0d;
            double sin = Math.sin(d);
            d2 += (((0.65d * sin) + (sin >= 0.0d ? 0.35d : -0.35d)) - d2) * 0.42d;
            fArr[i] = (float) (((float) Math.exp(f2 / 0.07f)) * d2 * 0.5d);
        }
        return render$default(this, fArr, 0.0f, 2, null);
    }

    private final short[] zap(float dur, float f0, float f1, float gain) {
        int n = n(dur);
        float[] fArr = new float[n];
        float f = f1 / f0;
        double d = 0.0d;
        for (int i = 0; i < n; i++) {
            float f2 = i / 44100.0f;
            d += ((((float) Math.pow(f, f2 / dur)) * f0) * 6.283185307179586d) / 44100.0d;
            fArr[i] = (float) (((Math.sin(d) * 0.85d) + (Math.sin(2.0d * d) * 0.15d)) * ((float) Math.exp((-f2) / (0.3f * dur))) * gain);
        }
        return render$default(this, fArr, 0.0f, 2, null);
    }

    private final short[] crackle() {
        int n = n(0.8f);
        float[] fArr = new float[n];
        for (int i = 0; i < 4; i++) {
            double d = 44100.0d;
            int nextFloat = (int) (((i * 0.17d) + 0.02d + (this.rnd.nextFloat() * 0.05d)) * 44100.0d);
            float nextFloat2 = (this.rnd.nextFloat() * 900.0f) + 1700.0f;
            float f = 0.16f;
            int n2 = n(0.16f);
            double d2 = 0.0d;
            int i2 = 0;
            while (i2 < n2) {
                int i3 = nextFloat + i2;
                if (i3 < n) {
                    float f2 = i2 / 44100.0f;
                    double d3 = d;
                    d2 += ((nextFloat2 * (1.0f - ((f2 / f) * 0.65f))) * 6.283185307179586d) / d3;
                    fArr[i3] = fArr[i3] + ((float) (0.30000001192092896d * (Math.sin(d2) + (Math.sin(2.0d * d2) * 0.20000000298023224d)) * ((float) Math.exp((-f2) / 0.05f))));
                    i2++;
                    n2 = n2;
                    d = d3;
                    f = 0.16f;
                }
            }
        }
        return render$default(this, fArr, 0.0f, 2, null);
    }

    private final short[] impact() {
        double d;
        int n = n(1.5f);
        float[] fArr = new float[n];
        int i = 0;
        int i2 = 0;
        double d2 = 0.0d;
        while (true) {
            d = 44100.0d;
            if (i2 >= n) {
                break;
            }
            float f = -(i2 / 44100.0f);
            d2 += (((((float) Math.exp(f / 0.05f)) * 135.0f) + 30.0f) * 6.283185307179586d) / 44100.0d;
            fArr[i2] = fArr[i2] + ((float) (Math.sin(d2) * ((float) Math.exp(f / 0.42f)) * 0.949999988079071d));
            i2++;
        }
        double d3 = 0.0d;
        double d4 = 0.0d;
        while (i < n) {
            float f2 = -(i / 44100.0f);
            d3 += (1.0d - Math.exp((((((float) Math.exp(f2 / 0.25f)) * 1600.0f) + 200.0f) * (-6.283185307179586d)) / d)) * (((this.rnd.nextFloat() * 2.0f) - 1.0f) - d3);
            d4 += (1.0d - Math.exp(-0.02849517146113191d)) * (d3 - d4);
            fArr[i] = fArr[i] + ((float) ((d3 - d4) * 3.0d * ((float) Math.exp(f2 / 0.14f)) * 0.1599999964237213d));
            i++;
            d = 44100.0d;
        }
        note(fArr, 0, 1.2f, 618.0f, 0.45f, 0.16f);
        note(fArr, 0, 1.2f, 931.0f, 0.4f, 0.11f);
        return render(fArr, 0.85f);
    }

    private final short[] shatter() {
        int n = n(0.75f);
        float[] fArr = new float[n];
        double d = 0.0d;
        for (int i = 0; i < n; i++) {
            float f = -(i / 44100.0f);
            d += (((((float) Math.exp(f / 0.04f)) * 120.0f) + 190.0f) * 6.283185307179586d) / 44100.0d;
            fArr[i] = fArr[i] + ((float) (Math.sin(d) * ((float) Math.exp(f / 0.1f)) * 0.550000011920929d));
        }
        float f2 = 0.3f;
        int n2 = n(0.3f);
        int i2 = 0;
        double d2 = 0.0d;
        while (i2 < n2) {
            float f3 = i2 / 44100.0f;
            float[] fArr2 = fArr;
            d2 += ((((float) Math.pow(0.25d, f3 / f2)) * 2400.0f) * 6.283185307179586d) / 44100.0d;
            fArr2[i2] = fArr2[i2] + ((float) (Math.sin(d2) * ((float) Math.exp((-f3) / 0.1f)) * 0.30000001192092896d));
            i2++;
            fArr = fArr2;
            f2 = 0.3f;
        }
        float[] fArr3 = fArr;
        for (int i3 = 0; i3 < 12; i3++) {
            note(fArr3, (int) (this.rnd.nextFloat() * 0.4f * 44100.0f), 0.06f, (this.rnd.nextFloat() * 1500.0f) + 900.0f, 0.02f, 0.13f);
        }
        return render(fArr3, 0.9f);
    }

    private final short[] riser(float dur) {
        int n = n(dur);
        float[] fArr = new float[n];
        double d = 0.0d;
        double d2 = 0.0d;
        for (int i = 0; i < n; i++) {
            float f = i / 44100.0f;
            float f2 = f / dur;
            d += (((float) (Math.pow(13.0d, f2) * 165.0d)) * 6.283185307179586d) / 44100.0d;
            double d3 = d / 6.283185307179586d;
            d2 += (((float) (((d3 - Math.floor(d3)) * 2.0d) - 1.0d)) - d2) * 0.3d;
            double sin = 0.7200000286102295d + (0.2800000011920929d * Math.sin(((16.0f * f2) + 6.0f) * 6.283185307179586d * f));
            float f3 = f2 * f2;
            if (f2 > 0.985f) {
                f3 *= (1.0f - f2) / 0.015f;
            }
            fArr[i] = (float) (sin * d2 * f3 * 0.6200000047683716d);
        }
        return render$default(this, fArr, 0.0f, 2, null);
    }

    private final short[] lockHit() {
        int n = n(1.0f);
        float[] fArr = new float[n];
        double d = 0.0d;
        for (int i = 0; i < n; i++) {
            float f = -(i / 44100.0f);
            d += (((((float) Math.exp(f / 0.04f)) * 120.0f) + 44.0f) * 6.283185307179586d) / 44100.0d;
            fArr[i] = fArr[i] + ((float) (Math.sin(d) * ((float) Math.exp(f / 0.26f)) * 0.8999999761581421d));
        }
        note(fArr, 0, 1.0f, 880.0f, 0.3f, 0.3f);
        note(fArr, 0, 1.0f, 1318.5f, 0.22f, 0.18f);
        note(fArr, 0, 1.0f, 1760.0f, 0.18f, 0.1f);
        mixSweep(fArr, n(0.02f), 0.3f, 900.0f, 5000.0f, 0.24f);
        return render(fArr, 0.85f);
    }

    private final short[] tick() {
        int n = n(0.07f);
        float[] fArr = new float[n];
        double d = 0.0d;
        for (int i = 0; i < n; i++) {
            float f = i / 44100.0f;
            d += 0.2493327502849042d;
            double sin = Math.sin(d) * ((float) Math.exp((-f) / 0.016f));
            if (f < 0.006f) {
                sin += ((this.rnd.nextFloat() * 2.0f) - 1.0f) * (1.0f - (f / 0.006f)) * 0.4f;
            }
            fArr[i] = (float) (sin * 0.44999998807907104d);
        }
        return render$default(this, fArr, 0.0f, 2, null);
    }

    private final short[] blip() {
        float[] fArr = new float[n(0.3f)];
        note(fArr, 0, 0.16f, 660.0f, 0.055f, 0.4f);
        note(fArr, n(0.075f), 0.22f, 988.0f, 0.085f, 0.36f);
        return render$default(this, fArr, 0.0f, 2, null);
    }

    private final short[] sparkle() {
        float[] fArr = new float[n(0.95f)];
        for (int i = 0; i < 11; i++) {
            float nextFloat = this.rnd.nextFloat();
            note(fArr, (int) (nextFloat * nextFloat * 0.75f * 44100.0f), 0.07f, 1300.0f + (this.rnd.nextFloat() * 1700.0f), 0.024f, (1.0f - (nextFloat * 0.55f)) * 0.17f);
        }
        return render$default(this, fArr, 0.0f, 2, null);
    }

    private final short[] chime() {
        int n = n(1.0f);
        float[] fArr = new float[n];
        double d = 0.0d;
        for (int i = 0; i < n; i++) {
            d += 0.011683020299064083d;
            fArr[i] = fArr[i] + ((float) (Math.sin(d) * ((float) Math.exp((-(i / 44100.0f)) / 0.22f)) * 0.44999998807907104d));
        }
        note(fArr, 0, 0.9f, 523.25f, 0.34f, 0.26f);
        note(fArr, n(0.07f), 0.9f, 659.25f, 0.36f, 0.24f);
        note(fArr, n(0.14f), 0.9f, 784.0f, 0.4f, 0.22f);
        return render$default(this, fArr, 0.0f, 2, null);
    }

    private final short[] finale() {
        int n = n(1.45f);
        float[] fArr = new float[n];
        mixSweep(fArr, 0, 0.3f, 480.0f, 1500.0f, 0.26f);
        note(fArr, 0, 1.3f, 392.0f, 0.55f, 0.28f);
        note(fArr, n(0.09f), 1.3f, 587.33f, 0.58f, 0.24f);
        note(fArr, n(0.18f), 1.2f, 783.99f, 0.62f, 0.2f);
        double d = 0.0d;
        for (int i = 0; i < n; i++) {
            float f = -(i / 44100.0f);
            d += (((((float) Math.exp(f / 0.1f)) * 45.0f) + 40.0f) * 6.283185307179586d) / 44100.0d;
            fArr[i] = fArr[i] + ((float) (Math.sin(d) * ((float) Math.exp(f / 0.45f)) * 0.550000011920929d));
        }
        return render(fArr, 0.95f);
    }
}
