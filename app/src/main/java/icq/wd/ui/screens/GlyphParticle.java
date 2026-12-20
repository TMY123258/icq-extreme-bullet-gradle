package com.icq.wd.ui.screens;

import kotlin.Metadata;

/* compiled from: SplashScreen.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001f\b\u0001\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u0006\""}, d2 = {"Lcom/icq/wd/ui/screens/GlyphParticle;", "", "u", "", "v", "dShatter", "shatterDur", "angOff", "angBias", "radJit", "orbitW", "chaosDur", "flightDur", "bend", "sizeDp", "phase", "hot", "<init>", "(FFFFFFFFFFFFFF)V", "getU", "()F", "getV", "getDShatter", "getShatterDur", "getAngOff", "getAngBias", "getRadJit", "getOrbitW", "getChaosDur", "getFlightDur", "getBend", "getSizeDp", "getPhase", "getHot", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GlyphParticle {
    public static final int $stable = 0;
    private final float angBias;
    private final float angOff;
    private final float bend;
    private final float chaosDur;
    private final float dShatter;
    private final float flightDur;
    private final float hot;
    private final float orbitW;
    private final float phase;
    private final float radJit;
    private final float shatterDur;
    private final float sizeDp;
    private final float u;
    private final float v;

    public GlyphParticle(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14) {
        this.u = f;
        this.v = f2;
        this.dShatter = f3;
        this.shatterDur = f4;
        this.angOff = f5;
        this.angBias = f6;
        this.radJit = f7;
        this.orbitW = f8;
        this.chaosDur = f9;
        this.flightDur = f10;
        this.bend = f11;
        this.sizeDp = f12;
        this.phase = f13;
        this.hot = f14;
    }

    public final float getU() {
        return this.u;
    }

    public final float getV() {
        return this.v;
    }

    public final float getDShatter() {
        return this.dShatter;
    }

    public final float getShatterDur() {
        return this.shatterDur;
    }

    public final float getAngOff() {
        return this.angOff;
    }

    public final float getAngBias() {
        return this.angBias;
    }

    public final float getRadJit() {
        return this.radJit;
    }

    public final float getOrbitW() {
        return this.orbitW;
    }

    public final float getChaosDur() {
        return this.chaosDur;
    }

    public final float getFlightDur() {
        return this.flightDur;
    }

    public final float getBend() {
        return this.bend;
    }

    public final float getSizeDp() {
        return this.sizeDp;
    }

    public final float getPhase() {
        return this.phase;
    }

    public final float getHot() {
        return this.hot;
    }
}
