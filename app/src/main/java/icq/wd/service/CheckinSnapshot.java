package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CheckinManager.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003Jm\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\tHÆ\u0001J\u0013\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0007HÖ\u0001J\t\u0010,\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018¨\u0006-"}, d2 = {"Lcom/icq/wd/service/CheckinSnapshot;", "", "loaded", "", "hasCard", "checkedToday", "streak", "", "lastCheckinDate", "", "granted", "grantedHours", "expiredAt", "message", "error", "<init>", "(ZZZILjava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLoaded", "()Z", "getHasCard", "getCheckedToday", "getStreak", "()I", "getLastCheckinDate", "()Ljava/lang/String;", "getGranted", "getGrantedHours", "getExpiredAt", "getMessage", "getError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CheckinSnapshot {
    public static final int $stable = 0;
    private final boolean checkedToday;
    private final String error;
    private final String expiredAt;
    private final boolean granted;
    private final int grantedHours;
    private final boolean hasCard;
    private final String lastCheckinDate;
    private final boolean loaded;
    private final String message;
    private final int streak;

    public CheckinSnapshot() {
        this(false, false, false, 0, null, false, 0, null, null, null, 1023, null);
    }

    public static /* synthetic */ CheckinSnapshot copy$default(CheckinSnapshot checkinSnapshot, boolean z, boolean z2, boolean z3, int i, String str, boolean z4, int i2, String str2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = checkinSnapshot.loaded;
        }
        if ((i3 & 2) != 0) {
            z2 = checkinSnapshot.hasCard;
        }
        if ((i3 & 4) != 0) {
            z3 = checkinSnapshot.checkedToday;
        }
        if ((i3 & 8) != 0) {
            i = checkinSnapshot.streak;
        }
        if ((i3 & 16) != 0) {
            str = checkinSnapshot.lastCheckinDate;
        }
        if ((i3 & 32) != 0) {
            z4 = checkinSnapshot.granted;
        }
        if ((i3 & 64) != 0) {
            i2 = checkinSnapshot.grantedHours;
        }
        if ((i3 & 128) != 0) {
            str2 = checkinSnapshot.expiredAt;
        }
        if ((i3 & 256) != 0) {
            str3 = checkinSnapshot.message;
        }
        if ((i3 & 512) != 0) {
            str4 = checkinSnapshot.error;
        }
        String str5 = str3;
        String str6 = str4;
        int i4 = i2;
        String str7 = str2;
        String str8 = str;
        boolean z5 = z4;
        return checkinSnapshot.copy(z, z2, z3, i, str8, z5, i4, str7, str5, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getLoaded() {
        return this.loaded;
    }

    /* renamed from: component10, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getHasCard() {
        return this.hasCard;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getCheckedToday() {
        return this.checkedToday;
    }

    /* renamed from: component4, reason: from getter */
    public final int getStreak() {
        return this.streak;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLastCheckinDate() {
        return this.lastCheckinDate;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getGranted() {
        return this.granted;
    }

    /* renamed from: component7, reason: from getter */
    public final int getGrantedHours() {
        return this.grantedHours;
    }

    /* renamed from: component8, reason: from getter */
    public final String getExpiredAt() {
        return this.expiredAt;
    }

    /* renamed from: component9, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final CheckinSnapshot copy(boolean loaded, boolean hasCard, boolean checkedToday, int streak, String lastCheckinDate, boolean granted, int grantedHours, String expiredAt, String message, String error) {
        Intrinsics.checkNotNullParameter(lastCheckinDate, "lastCheckinDate");
        Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(error, "error");
        return new CheckinSnapshot(loaded, hasCard, checkedToday, streak, lastCheckinDate, granted, grantedHours, expiredAt, message, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckinSnapshot)) {
            return false;
        }
        CheckinSnapshot checkinSnapshot = (CheckinSnapshot) other;
        return this.loaded == checkinSnapshot.loaded && this.hasCard == checkinSnapshot.hasCard && this.checkedToday == checkinSnapshot.checkedToday && this.streak == checkinSnapshot.streak && Intrinsics.areEqual(this.lastCheckinDate, checkinSnapshot.lastCheckinDate) && this.granted == checkinSnapshot.granted && this.grantedHours == checkinSnapshot.grantedHours && Intrinsics.areEqual(this.expiredAt, checkinSnapshot.expiredAt) && Intrinsics.areEqual(this.message, checkinSnapshot.message) && Intrinsics.areEqual(this.error, checkinSnapshot.error);
    }

    public int hashCode() {
        return (((((((((((((((((Boolean.hashCode(this.loaded) * 31) + Boolean.hashCode(this.hasCard)) * 31) + Boolean.hashCode(this.checkedToday)) * 31) + Integer.hashCode(this.streak)) * 31) + this.lastCheckinDate.hashCode()) * 31) + Boolean.hashCode(this.granted)) * 31) + Integer.hashCode(this.grantedHours)) * 31) + this.expiredAt.hashCode()) * 31) + this.message.hashCode()) * 31) + this.error.hashCode();
    }

    public String toString() {
        return "CheckinSnapshot(loaded=" + this.loaded + ", hasCard=" + this.hasCard + ", checkedToday=" + this.checkedToday + ", streak=" + this.streak + ", lastCheckinDate=" + this.lastCheckinDate + ", granted=" + this.granted + ", grantedHours=" + this.grantedHours + ", expiredAt=" + this.expiredAt + ", message=" + this.message + ", error=" + this.error + ")";
    }

    public CheckinSnapshot(boolean z, boolean z2, boolean z3, int i, String lastCheckinDate, boolean z4, int i2, String expiredAt, String message, String error) {
        Intrinsics.checkNotNullParameter(lastCheckinDate, "lastCheckinDate");
        Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(error, "error");
        this.loaded = z;
        this.hasCard = z2;
        this.checkedToday = z3;
        this.streak = i;
        this.lastCheckinDate = lastCheckinDate;
        this.granted = z4;
        this.grantedHours = i2;
        this.expiredAt = expiredAt;
        this.message = message;
        this.error = error;
    }

    public /* synthetic */ CheckinSnapshot(boolean z, boolean z2, boolean z3, int i, String str, boolean z4, int i2, String str2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? false : z2, (i3 & 4) != 0 ? false : z3, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? "" : str, (i3 & 32) != 0 ? false : z4, (i3 & 64) != 0 ? 0 : i2, (i3 & 128) != 0 ? "" : str2, (i3 & 256) != 0 ? "" : str3, (i3 & 512) != 0 ? "" : str4);
    }

}
