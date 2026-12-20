package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PulseSfx.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/icq/wd/service/PulseFx;", "", "<init>", "(Ljava/lang/String;I)V", "PULSE", "CHARGE", "SWEEP_UP", "ZAP", "CRACKLE", "IMPACT", "SHATTER", "RISER", "LOCK", "TICK", "BLIP", "CHIRP", "SHIMMER", "SPARKLE", "CHIME", "FINALE", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PulseFx {
    private final int $ordinal;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PulseFx[] $VALUES;
    public static final PulseFx PULSE = new PulseFx("PULSE", 0);
    public static final PulseFx CHARGE = new PulseFx("CHARGE", 1);
    public static final PulseFx SWEEP_UP = new PulseFx("SWEEP_UP", 2);
    public static final PulseFx ZAP = new PulseFx("ZAP", 3);
    public static final PulseFx CRACKLE = new PulseFx("CRACKLE", 4);
    public static final PulseFx IMPACT = new PulseFx("IMPACT", 5);
    public static final PulseFx SHATTER = new PulseFx("SHATTER", 6);
    public static final PulseFx RISER = new PulseFx("RISER", 7);
    public static final PulseFx LOCK = new PulseFx("LOCK", 8);
    public static final PulseFx TICK = new PulseFx("TICK", 9);
    public static final PulseFx BLIP = new PulseFx("BLIP", 10);
    public static final PulseFx CHIRP = new PulseFx("CHIRP", 11);
    public static final PulseFx SHIMMER = new PulseFx("SHIMMER", 12);
    public static final PulseFx SPARKLE = new PulseFx("SPARKLE", 13);
    public static final PulseFx CHIME = new PulseFx("CHIME", 14);
    public static final PulseFx FINALE = new PulseFx("FINALE", 15);

    private static final /* synthetic */ PulseFx[] $values() {
        return new PulseFx[]{PULSE, CHARGE, SWEEP_UP, ZAP, CRACKLE, IMPACT, SHATTER, RISER, LOCK, TICK, BLIP, CHIRP, SHIMMER, SPARKLE, CHIME, FINALE};
    }

    public static EnumEntries<PulseFx> getEntries() {
        return $ENTRIES;
    }

    public static PulseFx valueOf(String str) {
        return null;
    }

    public static PulseFx[] values() {
        return (PulseFx[]) $VALUES.clone();
    }

    private PulseFx(String str, int i) {

        this.$ordinal = i;
    }

    static {
        PulseFx[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final int ordinal() {
        return this.$ordinal;
    }

}
