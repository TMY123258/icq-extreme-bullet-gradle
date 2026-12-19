package com.icq.wd.ui.screens;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: SplashScreen.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/icq/wd/ui/screens/CometArc;", "", "radiusDp", "", "sweep", "speed", "phase0", "widthDp", "yFac", "<init>", "(FFFFFF)V", "getRadiusDp", "()F", "getSweep", "getSpeed", "getPhase0", "getWidthDp", "getYFac", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class CometArc {
    private final float phase0;
    private final float radiusDp;
    private final float speed;
    private final float sweep;
    private final float widthDp;
    private final float yFac;

    public CometArc(float f, float f2, float f3, float f4, float f5, float f6) {
        this.radiusDp = f;
        this.sweep = f2;
        this.speed = f3;
        this.phase0 = f4;
        this.widthDp = f5;
        this.yFac = f6;
    }

    public /* synthetic */ CometArc(float f, float f2, float f3, float f4, float f5, float f6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, f5, (i & 32) != 0 ? 1.0f : f6);
    }

    public final float getRadiusDp() {
        return this.radiusDp;
    }

    public final float getSweep() {
        return this.sweep;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final float getPhase0() {
        return this.phase0;
    }

    public final float getWidthDp() {
        return this.widthDp;
    }

    public final float getYFac() {
        return this.yFac;
    }
}
