package com.icq.wd.service;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LicenseManager.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/icq/wd/service/VerifyOutcome;", "", "<init>", "()V", "Valid", "Revoked", "Expired", "NetworkError", "Lcom/icq/wd/service/VerifyOutcome$Expired;", "Lcom/icq/wd/service/VerifyOutcome$NetworkError;", "Lcom/icq/wd/service/VerifyOutcome$Revoked;", "Lcom/icq/wd/service/VerifyOutcome$Valid;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class VerifyOutcome {
    public static final int $stable = 0;

    public /* synthetic */ VerifyOutcome(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: LicenseManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/icq/wd/service/VerifyOutcome$Valid;", "Lcom/icq/wd/service/VerifyOutcome;", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "remainingDays", "", "announcement", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "getRemainingDays", "()I", "getAnnouncement", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Valid extends VerifyOutcome {
        public static final int $stable = 0;
        private final String announcement;
        private final int remainingDays;
        private final String type;

        public static /* synthetic */ Valid copy$default(Valid valid, String str, int i, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = valid.type;
            }
            if ((i2 & 2) != 0) {
                i = valid.remainingDays;
            }
            if ((i2 & 4) != 0) {
                str2 = valid.announcement;
            }
            return valid.copy(str, i, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final int getRemainingDays() {
            return this.remainingDays;
        }

        /* renamed from: component3, reason: from getter */
        public final String getAnnouncement() {
            return this.announcement;
        }

        public final Valid copy(String type, int remainingDays, String announcement) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(announcement, "announcement");
            return new Valid(type, remainingDays, announcement);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Valid)) {
                return false;
            }
            Valid valid = (Valid) other;
            return Intrinsics.areEqual(this.type, valid.type) && this.remainingDays == valid.remainingDays && Intrinsics.areEqual(this.announcement, valid.announcement);
        }

        public int hashCode() {
            return (((this.type.hashCode() * 31) + Integer.hashCode(this.remainingDays)) * 31) + this.announcement.hashCode();
        }

        public String toString() {
            return "Valid(type=" + this.type + ", remainingDays=" + this.remainingDays + ", announcement=" + this.announcement + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Valid(String type, int i, String announcement) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(announcement, "announcement");
            this.type = type;
            this.remainingDays = i;
            this.announcement = announcement;
        }

        public /* synthetic */ Valid(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, (i2 & 4) != 0 ? "" : str2);
        }

    }

    private VerifyOutcome() {
    }

    /* compiled from: LicenseManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/icq/wd/service/VerifyOutcome$Revoked;", "Lcom/icq/wd/service/VerifyOutcome;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Revoked extends VerifyOutcome {
        public static final int $stable = 0;
        private final String reason;

        /* JADX WARN: Multi-variable type inference failed */
        public Revoked() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Revoked copy$default(Revoked revoked, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = revoked.reason;
            }
            return revoked.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Revoked copy(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Revoked(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Revoked) && Intrinsics.areEqual(this.reason, ((Revoked) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Revoked(reason=" + this.reason + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Revoked(String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public /* synthetic */ Revoked(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }

    }

    /* compiled from: LicenseManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/icq/wd/service/VerifyOutcome$Expired;", "Lcom/icq/wd/service/VerifyOutcome;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Expired extends VerifyOutcome {
        public static final int $stable = 0;
        public static final Expired INSTANCE = new Expired();

        private Expired() {
            super(null);
        }
    }

    /* compiled from: LicenseManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/icq/wd/service/VerifyOutcome$NetworkError;", "Lcom/icq/wd/service/VerifyOutcome;", "<init>", "()V", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NetworkError extends VerifyOutcome {
        public static final int $stable = 0;
        public static final NetworkError INSTANCE = new NetworkError();

        private NetworkError() {
            super(null);
        }
    }
}
