package com.icq.wd.ui.screens;

import com.icq.wd.service.PulseFx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SplashScreen.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/icq/wd/ui/screens/SfxEvent;", "", "at", "", "fx", "Lcom/icq/wd/service/PulseFx;", "param", "gain", "<init>", "(FLcom/icq/wd/service/PulseFx;FF)V", "getAt", "()F", "getFx", "()Lcom/icq/wd/service/PulseFx;", "getParam", "getGain", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class SfxEvent {
    private final float at;
    private final PulseFx fx;
    private final float gain;
    private final float param;

    public SfxEvent(float f, PulseFx fx, float f2, float f3) {
        Intrinsics.checkNotNullParameter(fx, "fx");
        this.at = f;
        this.fx = fx;
        this.param = f2;
        this.gain = f3;
    }

    public /* synthetic */ SfxEvent(float f, PulseFx pulseFx, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, pulseFx, (i & 4) != 0 ? 1.0f : f2, (i & 8) != 0 ? 1.0f : f3);
    }

    public final float getAt() {
        return this.at;
    }

    public final PulseFx getFx() {
        return this.fx;
    }

    public final float getParam() {
        return this.param;
    }

    public final float getGain() {
        return this.gain;
    }
}
