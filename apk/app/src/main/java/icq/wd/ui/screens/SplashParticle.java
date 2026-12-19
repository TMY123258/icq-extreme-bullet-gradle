package com.icq.wd.ui.screens;

import kotlin.Metadata;

/* compiled from: SplashScreen.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/icq/wd/ui/screens/SplashParticle;", "", "angle", "", "dist0", "", "driftR", "sizeDp", "speed", "phase", "delay", "<init>", "(DFFFFFF)V", "getAngle", "()D", "getDist0", "()F", "getDriftR", "getSizeDp", "getSpeed", "getPhase", "getDelay", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class SplashParticle {
    private final double angle;
    private final float delay;
    private final float dist0;
    private final float driftR;
    private final float phase;
    private final float sizeDp;
    private final float speed;

    public SplashParticle(double d, float f, float f2, float f3, float f4, float f5, float f6) {
        this.angle = d;
        this.dist0 = f;
        this.driftR = f2;
        this.sizeDp = f3;
        this.speed = f4;
        this.phase = f5;
        this.delay = f6;
    }

    public final double getAngle() {
        return this.angle;
    }

    public final float getDist0() {
        return this.dist0;
    }

    public final float getDriftR() {
        return this.driftR;
    }

    public final float getSizeDp() {
        return this.sizeDp;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final float getPhase() {
        return this.phase;
    }

    public final float getDelay() {
        return this.delay;
    }
}
