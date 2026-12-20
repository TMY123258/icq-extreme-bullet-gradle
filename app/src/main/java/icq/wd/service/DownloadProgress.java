package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FloatingPanelView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/icq/wd/service/DownloadProgress;", "", "pct", "", "text", "", "visible", "", "token", "", "<init>", "(ILjava/lang/String;ZJ)V", "getPct", "()I", "getText", "()Ljava/lang/String;", "getVisible", "()Z", "getToken", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DownloadProgress {
    public static final int $stable = 0;
    private final int pct;
    private final String text;
    private final long token;
    private final boolean visible;

    public static /* synthetic */ DownloadProgress copy$default(DownloadProgress downloadProgress, int i, String str, boolean z, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = downloadProgress.pct;
        }
        if ((i2 & 2) != 0) {
            str = downloadProgress.text;
        }
        if ((i2 & 4) != 0) {
            z = downloadProgress.visible;
        }
        if ((i2 & 8) != 0) {
            j = downloadProgress.token;
        }
        boolean z2 = z;
        return downloadProgress.copy(i, str, z2, j);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPct() {
        return this.pct;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    /* renamed from: component4, reason: from getter */
    public final long getToken() {
        return this.token;
    }

    public final DownloadProgress copy(int pct, String text, boolean visible, long token) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new DownloadProgress(pct, text, visible, token);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadProgress)) {
            return false;
        }
        DownloadProgress downloadProgress = (DownloadProgress) other;
        return this.pct == downloadProgress.pct && Intrinsics.areEqual(this.text, downloadProgress.text) && this.visible == downloadProgress.visible && this.token == downloadProgress.token;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.pct) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.visible)) * 31) + Long.hashCode(this.token);
    }

    public String toString() {
        return "DownloadProgress(pct=" + this.pct + ", text=" + this.text + ", visible=" + this.visible + ", token=" + this.token + ")";
    }

    public DownloadProgress(int i, String text, boolean z, long j) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.pct = i;
        this.text = text;
        this.visible = z;
        this.token = j;
    }

}
