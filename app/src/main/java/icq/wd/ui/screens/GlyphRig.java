package com.icq.wd.ui.screens;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SplashScreen.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001BU\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0015¨\u0006 "}, d2 = {"Lcom/icq/wd/ui/screens/GlyphRig;", "", "particles", "", "Lcom/icq/wd/ui/screens/GlyphParticle;", "inkW", "", "inkH", "minX", "minY", "fontPx", "textX", "baselineY", "text", "", "<init>", "([Lcom/icq/wd/ui/screens/GlyphParticle;FFFFFFFLjava/lang/String;)V", "getParticles", "()[Lcom/icq/wd/ui/screens/GlyphParticle;", "[Lcom/icq/wd/ui/screens/GlyphParticle;", "getInkW", "()F", "getInkH", "getMinX", "getMinY", "getFontPx", "getTextX", "getBaselineY", "getText", "()Ljava/lang/String;", "aspect", "getAspect", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GlyphRig {
    public static final int $stable = 8;
    private final float baselineY;
    private final float fontPx;
    private final float inkH;
    private final float inkW;
    private final float minX;
    private final float minY;
    private final GlyphParticle[] particles;
    private final String text;
    private final float textX;

    public GlyphRig(GlyphParticle[] particles, float f, float f2, float f3, float f4, float f5, float f6, float f7, String text) {
        Intrinsics.checkNotNullParameter(particles, "particles");
        Intrinsics.checkNotNullParameter(text, "text");
        this.particles = particles;
        this.inkW = f;
        this.inkH = f2;
        this.minX = f3;
        this.minY = f4;
        this.fontPx = f5;
        this.textX = f6;
        this.baselineY = f7;
        this.text = text;
    }

    public final GlyphParticle[] getParticles() {
        return this.particles;
    }

    public final float getInkW() {
        return this.inkW;
    }

    public final float getInkH() {
        return this.inkH;
    }

    public final float getMinX() {
        return this.minX;
    }

    public final float getMinY() {
        return this.minY;
    }

    public final float getFontPx() {
        return this.fontPx;
    }

    public final float getTextX() {
        return this.textX;
    }

    public final float getBaselineY() {
        return this.baselineY;
    }

    public final String getText() {
        return this.text;
    }

    public final float getAspect() {
        return this.inkW / this.inkH;
    }
}
