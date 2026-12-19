package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LicenseManager.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003Jw\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010,\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u000bHÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015¨\u00060"}, d2 = {"Lcom/icq/wd/service/LicenseSnapshot;", "", "activated", "", "cardKey", "", "cardType", "activatedAt", "expiredAt", "boundDeviceId", "remainingDays", "", "expired", "valid", "permanent", "summary", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZLjava/lang/String;)V", "getActivated", "()Z", "getCardKey", "()Ljava/lang/String;", "getCardType", "getActivatedAt", "getExpiredAt", "getBoundDeviceId", "getRemainingDays", "()I", "getExpired", "getValid", "getPermanent", "getSummary", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LicenseSnapshot {
    public static final int $stable = 0;
    private final boolean activated;
    private final String activatedAt;
    private final String boundDeviceId;
    private final String cardKey;
    private final String cardType;
    private final boolean expired;
    private final String expiredAt;
    private final boolean permanent;
    private final int remainingDays;
    private final String summary;
    private final boolean valid;

    public LicenseSnapshot() {
        this(false, null, null, null, null, null, 0, false, false, false, null, 2047, null);
    }

    public static /* synthetic */ LicenseSnapshot copy$default(LicenseSnapshot licenseSnapshot, boolean z, String str, String str2, String str3, String str4, String str5, int i, boolean z2, boolean z3, boolean z4, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = licenseSnapshot.activated;
        }
        if ((i2 & 2) != 0) {
            str = licenseSnapshot.cardKey;
        }
        if ((i2 & 4) != 0) {
            str2 = licenseSnapshot.cardType;
        }
        if ((i2 & 8) != 0) {
            str3 = licenseSnapshot.activatedAt;
        }
        if ((i2 & 16) != 0) {
            str4 = licenseSnapshot.expiredAt;
        }
        if ((i2 & 32) != 0) {
            str5 = licenseSnapshot.boundDeviceId;
        }
        if ((i2 & 64) != 0) {
            i = licenseSnapshot.remainingDays;
        }
        if ((i2 & 128) != 0) {
            z2 = licenseSnapshot.expired;
        }
        if ((i2 & 256) != 0) {
            z3 = licenseSnapshot.valid;
        }
        if ((i2 & 512) != 0) {
            z4 = licenseSnapshot.permanent;
        }
        if ((i2 & 1024) != 0) {
            str6 = licenseSnapshot.summary;
        }
        boolean z5 = z4;
        String str7 = str6;
        boolean z6 = z2;
        boolean z7 = z3;
        String str8 = str5;
        int i3 = i;
        String str9 = str4;
        String str10 = str2;
        return licenseSnapshot.copy(z, str, str10, str3, str9, str8, i3, z6, z7, z5, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getActivated() {
        return this.activated;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getPermanent() {
        return this.permanent;
    }

    /* renamed from: component11, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCardKey() {
        return this.cardKey;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* renamed from: component4, reason: from getter */
    public final String getActivatedAt() {
        return this.activatedAt;
    }

    /* renamed from: component5, reason: from getter */
    public final String getExpiredAt() {
        return this.expiredAt;
    }

    /* renamed from: component6, reason: from getter */
    public final String getBoundDeviceId() {
        return this.boundDeviceId;
    }

    /* renamed from: component7, reason: from getter */
    public final int getRemainingDays() {
        return this.remainingDays;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getExpired() {
        return this.expired;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getValid() {
        return this.valid;
    }

    public final LicenseSnapshot copy(boolean activated, String cardKey, String cardType, String activatedAt, String expiredAt, String boundDeviceId, int remainingDays, boolean expired, boolean valid, boolean permanent, String summary) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(activatedAt, "activatedAt");
        Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
        Intrinsics.checkNotNullParameter(boundDeviceId, "boundDeviceId");
        Intrinsics.checkNotNullParameter(summary, "summary");
        return new LicenseSnapshot(activated, cardKey, cardType, activatedAt, expiredAt, boundDeviceId, remainingDays, expired, valid, permanent, summary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LicenseSnapshot)) {
            return false;
        }
        LicenseSnapshot licenseSnapshot = (LicenseSnapshot) other;
        return this.activated == licenseSnapshot.activated && Intrinsics.areEqual(this.cardKey, licenseSnapshot.cardKey) && Intrinsics.areEqual(this.cardType, licenseSnapshot.cardType) && Intrinsics.areEqual(this.activatedAt, licenseSnapshot.activatedAt) && Intrinsics.areEqual(this.expiredAt, licenseSnapshot.expiredAt) && Intrinsics.areEqual(this.boundDeviceId, licenseSnapshot.boundDeviceId) && this.remainingDays == licenseSnapshot.remainingDays && this.expired == licenseSnapshot.expired && this.valid == licenseSnapshot.valid && this.permanent == licenseSnapshot.permanent && Intrinsics.areEqual(this.summary, licenseSnapshot.summary);
    }

    public int hashCode() {
        return (((((((((((((((((((Boolean.hashCode(this.activated) * 31) + this.cardKey.hashCode()) * 31) + this.cardType.hashCode()) * 31) + this.activatedAt.hashCode()) * 31) + this.expiredAt.hashCode()) * 31) + this.boundDeviceId.hashCode()) * 31) + Integer.hashCode(this.remainingDays)) * 31) + Boolean.hashCode(this.expired)) * 31) + Boolean.hashCode(this.valid)) * 31) + Boolean.hashCode(this.permanent)) * 31) + this.summary.hashCode();
    }

    public String toString() {
        return "LicenseSnapshot(activated=" + this.activated + ", cardKey=" + this.cardKey + ", cardType=" + this.cardType + ", activatedAt=" + this.activatedAt + ", expiredAt=" + this.expiredAt + ", boundDeviceId=" + this.boundDeviceId + ", remainingDays=" + this.remainingDays + ", expired=" + this.expired + ", valid=" + this.valid + ", permanent=" + this.permanent + ", summary=" + this.summary + ")";
    }

    public LicenseSnapshot(boolean z, String cardKey, String cardType, String activatedAt, String expiredAt, String boundDeviceId, int i, boolean z2, boolean z3, boolean z4, String summary) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(activatedAt, "activatedAt");
        Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
        Intrinsics.checkNotNullParameter(boundDeviceId, "boundDeviceId");
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.activated = z;
        this.cardKey = cardKey;
        this.cardType = cardType;
        this.activatedAt = activatedAt;
        this.expiredAt = expiredAt;
        this.boundDeviceId = boundDeviceId;
        this.remainingDays = i;
        this.expired = z2;
        this.valid = z3;
        this.permanent = z4;
        this.summary = summary;
    }

    public /* synthetic */ LicenseSnapshot(boolean z, String str, String str2, String str3, String str4, String str5, int i, boolean z2, boolean z3, boolean z4, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? -1 : i, (i2 & 128) != 0 ? false : z2, (i2 & 256) != 0 ? false : z3, (i2 & 512) != 0 ? false : z4, (i2 & 1024) != 0 ? "未激活" : str6);
    }

}
