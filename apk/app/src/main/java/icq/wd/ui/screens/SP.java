package com.icq.wd.ui.screens;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: SettingsScreen.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0007\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\n\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/icq/wd/ui/screens/SP;", "", "isLight", "", "content", "Landroidx/compose/ui/graphics/Color;", "accent", "panel", "inset", "hairline", "shadow", "dim", "<init>", "(ZJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "()Z", "getContent-0d7_KjU", "()J", "J", "getAccent-0d7_KjU", "getPanel-0d7_KjU", "getInset-0d7_KjU", "getHairline-0d7_KjU", "getShadow-0d7_KjU", "getDim-0d7_KjU", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SP {
    public static final int $stable = 0;
    private final long accent;
    private final long content;
    private final long dim;
    private final long hairline;
    private final long inset;
    private final boolean isLight;
    private final long panel;
    private final long shadow;

    public /* synthetic */ SP(boolean z, long j, long j2, long j3, long j4, long j5, long j6, long j7, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, j, j2, j3, j4, j5, j6, j7);
    }

    private SP(boolean z, long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.isLight = z;
        this.content = j;
        this.accent = j2;
        this.panel = j3;
        this.inset = j4;
        this.hairline = j5;
        this.shadow = j6;
        this.dim = j7;
    }

    /* renamed from: isLight, reason: from getter */
    public final boolean getIsLight() {
        return this.isLight;
    }

    /* renamed from: getContent-0d7_KjU, reason: not valid java name and from getter */
    public final long getContent() {
        return this.content;
    }

    /* renamed from: getAccent-0d7_KjU, reason: not valid java name and from getter */
    public final long getAccent() {
        return this.accent;
    }

    /* renamed from: getPanel-0d7_KjU, reason: not valid java name and from getter */
    public final long getPanel() {
        return this.panel;
    }

    /* renamed from: getInset-0d7_KjU, reason: not valid java name and from getter */
    public final long getInset() {
        return this.inset;
    }

    /* renamed from: getHairline-0d7_KjU, reason: not valid java name and from getter */
    public final long getHairline() {
        return this.hairline;
    }

    /* renamed from: getShadow-0d7_KjU, reason: not valid java name and from getter */
    public final long getShadow() {
        return this.shadow;
    }

    /* renamed from: getDim-0d7_KjU, reason: not valid java name and from getter */
    public final long getDim() {
        return this.dim;
    }
}
