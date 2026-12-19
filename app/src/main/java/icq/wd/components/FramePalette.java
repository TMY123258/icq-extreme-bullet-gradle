package com.icq.wd.components;

import androidx.compose.ui.graphics.Color;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AvatarFrame.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0006\u001a\u00020\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u00020\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/icq/wd/components/FramePalette;", "", "main", "", "Landroidx/compose/ui/graphics/Color;", "glow", "sparkle", "orbit", "<init>", "(Ljava/util/List;Ljava/util/List;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMain", "()Ljava/util/List;", "getGlow", "getSparkle-0d7_KjU", "()J", "J", "getOrbit-0d7_KjU", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class FramePalette {
    private final List<Color> glow;
    private final List<Color> main;
    private final long orbit;
    private final long sparkle;

    public /* synthetic */ FramePalette(List list, List list2, long j, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j, j2);
    }

    private FramePalette(List<Color> main, List<Color> glow, long j, long j2) {
        Intrinsics.checkNotNullParameter(main, "main");
        Intrinsics.checkNotNullParameter(glow, "glow");
        this.main = main;
        this.glow = glow;
        this.sparkle = j;
        this.orbit = j2;
    }

    public final List<Color> getMain() {
        return this.main;
    }

    public final List<Color> getGlow() {
        return this.glow;
    }

    /* renamed from: getSparkle-0d7_KjU, reason: not valid java name and from getter */
    public final long getSparkle() {
        return this.sparkle;
    }

    /* renamed from: getOrbit-0d7_KjU, reason: not valid java name and from getter */
    public final long getOrbit() {
        return this.orbit;
    }
}
