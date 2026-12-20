package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TextOverlayView.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/icq/wd/service/InjectState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "INJECTING", "SUCCESS", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InjectState {
    private final int $ordinal;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InjectState[] $VALUES;
    public static final InjectState IDLE = new InjectState("IDLE", 0);
    public static final InjectState INJECTING = new InjectState("INJECTING", 1);
    public static final InjectState SUCCESS = new InjectState("SUCCESS", 2);

    private static final /* synthetic */ InjectState[] $values() {
        return new InjectState[]{IDLE, INJECTING, SUCCESS};
    }

    public static EnumEntries<InjectState> getEntries() {
        return $ENTRIES;
    }

    public static InjectState valueOf(String str) {
        return null;
    }

    public static InjectState[] values() {
        return (InjectState[]) $VALUES.clone();
    }

    private InjectState(String str, int i) {

        this.$ordinal = i;
    }

    static {
        InjectState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final int ordinal() {
        return this.$ordinal;
    }

}
