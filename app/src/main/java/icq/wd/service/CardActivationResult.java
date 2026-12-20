package com.icq.wd.service;

import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LicenseManager.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/icq/wd/service/CardActivationResult;", "", NotificationCompat.CATEGORY_STATUS, "", "cardType", "expiredAt", "remainingDays", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getCardType", "getExpiredAt", "getRemainingDays", "()I", "getMessage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CardActivationResult {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String cardType;
    private final String expiredAt;
    private final String message;
    private final int remainingDays;
    private final String status;

    public static /* synthetic */ CardActivationResult copy$default(CardActivationResult cardActivationResult, String str, String str2, String str3, int i, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cardActivationResult.status;
        }
        if ((i2 & 2) != 0) {
            str2 = cardActivationResult.cardType;
        }
        if ((i2 & 4) != 0) {
            str3 = cardActivationResult.expiredAt;
        }
        if ((i2 & 8) != 0) {
            i = cardActivationResult.remainingDays;
        }
        if ((i2 & 16) != 0) {
            str4 = cardActivationResult.message;
        }
        String str5 = str4;
        String str6 = str3;
        return cardActivationResult.copy(str, str2, str6, i, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getExpiredAt() {
        return this.expiredAt;
    }

    /* renamed from: component4, reason: from getter */
    public final int getRemainingDays() {
        return this.remainingDays;
    }

    /* renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final CardActivationResult copy(String status, String cardType, String expiredAt, int remainingDays, String message) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
        Intrinsics.checkNotNullParameter(message, "message");
        return new CardActivationResult(status, cardType, expiredAt, remainingDays, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardActivationResult)) {
            return false;
        }
        CardActivationResult cardActivationResult = (CardActivationResult) other;
        return Intrinsics.areEqual(this.status, cardActivationResult.status) && Intrinsics.areEqual(this.cardType, cardActivationResult.cardType) && Intrinsics.areEqual(this.expiredAt, cardActivationResult.expiredAt) && this.remainingDays == cardActivationResult.remainingDays && Intrinsics.areEqual(this.message, cardActivationResult.message);
    }

    public int hashCode() {
        return (((((((this.status.hashCode() * 31) + this.cardType.hashCode()) * 31) + this.expiredAt.hashCode()) * 31) + Integer.hashCode(this.remainingDays)) * 31) + this.message.hashCode();
    }

    public String toString() {
        return "CardActivationResult(status=" + this.status + ", cardType=" + this.cardType + ", expiredAt=" + this.expiredAt + ", remainingDays=" + this.remainingDays + ", message=" + this.message + ")";
    }

    public CardActivationResult(String status, String cardType, String expiredAt, int i, String message) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
        Intrinsics.checkNotNullParameter(message, "message");
        this.status = status;
        this.cardType = cardType;
        this.expiredAt = expiredAt;
        this.remainingDays = i;
        this.message = message;
    }


    /* compiled from: LicenseManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/icq/wd/service/CardActivationResult$Companion;", "", "<init>", "()V", "Success", "Lcom/icq/wd/service/CardActivationResult;", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "days", "", "Failed", NotificationCompat.CATEGORY_MESSAGE, "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        private Companion() {
        }


        public final CardActivationResult Failed(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new CardActivationResult("error", "", "", 0, msg);
        }
    }
}
