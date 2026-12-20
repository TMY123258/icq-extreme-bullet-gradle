package com.icq.wd.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Models.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/icq/wd/data/RemoteFile;", "", "fileName", "", "fileUrl", "isZip", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getFileName", "()Ljava/lang/String;", "getFileUrl", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RemoteFile {
    public static final int $stable = 0;
    private final String fileName;
    private final String fileUrl;
    private final boolean isZip;

    public static /* synthetic */ RemoteFile copy$default(RemoteFile remoteFile, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = remoteFile.fileName;
        }
        if ((i & 2) != 0) {
            str2 = remoteFile.fileUrl;
        }
        if ((i & 4) != 0) {
            z = remoteFile.isZip;
        }
        return remoteFile.copy(str, str2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsZip() {
        return this.isZip;
    }

    public final RemoteFile copy(String fileName, String fileUrl, boolean isZip) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        return new RemoteFile(fileName, fileUrl, isZip);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteFile)) {
            return false;
        }
        RemoteFile remoteFile = (RemoteFile) other;
        return Intrinsics.areEqual(this.fileName, remoteFile.fileName) && Intrinsics.areEqual(this.fileUrl, remoteFile.fileUrl) && this.isZip == remoteFile.isZip;
    }

    public int hashCode() {
        return (((this.fileName.hashCode() * 31) + this.fileUrl.hashCode()) * 31) + Boolean.hashCode(this.isZip);
    }

    public String toString() {
        return "RemoteFile(fileName=" + this.fileName + ", fileUrl=" + this.fileUrl + ", isZip=" + this.isZip + ")";
    }

    public RemoteFile(String fileName, String fileUrl, boolean z) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        this.fileName = fileName;
        this.fileUrl = fileUrl;
        this.isZip = z;
    }

    public /* synthetic */ RemoteFile(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z);
    }

    public final boolean isZip() {
        return this.isZip;
    }
}
