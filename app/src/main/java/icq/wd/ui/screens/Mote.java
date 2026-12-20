package com.icq.wd.ui.screens;

import kotlin.Metadata;

/* compiled from: PublicServiceAdScreen.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/icq/wd/ui/screens/Mote;", "", "x0", "", "y0", "speed", "sway", "phase", "sizeDp", "<init>", "(FFFFFF)V", "getX0", "()F", "getY0", "getSpeed", "getSway", "getPhase", "getSizeDp", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class Mote {
    private final float phase;
    private final float sizeDp;
    private final float speed;
    private final float sway;
    private final float x0;
    private final float y0;

    public Mote(float f, float f2, float f3, float f4, float f5, float f6) {
        this.x0 = f;
        this.y0 = f2;
        this.speed = f3;
        this.sway = f4;
        this.phase = f5;
        this.sizeDp = f6;
    }

    public final float getX0() {
        return this.x0;
    }

    public final float getY0() {
        return this.y0;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final float getSway() {
        return this.sway;
    }

    public final float getPhase() {
        return this.phase;
    }

    public final float getSizeDp() {
        return this.sizeDp;
    }
}
