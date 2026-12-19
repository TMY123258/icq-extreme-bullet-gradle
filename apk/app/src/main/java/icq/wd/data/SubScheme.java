package com.icq.wd.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Models.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/icq/wd/data/SubScheme;", "", "label", "", "assetDir", "fileName", "localOnly", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getLabel", "()Ljava/lang/String;", "getAssetDir", "getFileName", "getLocalOnly", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SubScheme {
    public static final int $stable = 0;
    private final String assetDir;
    private final String fileName;
    private final String label;
    private final boolean localOnly;

    public static /* synthetic */ SubScheme copy$default(SubScheme subScheme, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subScheme.label;
        }
        if ((i & 2) != 0) {
            str2 = subScheme.assetDir;
        }
        if ((i & 4) != 0) {
            str3 = subScheme.fileName;
        }
        if ((i & 8) != 0) {
            z = subScheme.localOnly;
        }
        return subScheme.copy(str, str2, str3, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAssetDir() {
        return this.assetDir;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getLocalOnly() {
        return this.localOnly;
    }

    public final SubScheme copy(String label, String assetDir, String fileName, boolean localOnly) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(assetDir, "assetDir");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new SubScheme(label, assetDir, fileName, localOnly);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubScheme)) {
            return false;
        }
        SubScheme subScheme = (SubScheme) other;
        return Intrinsics.areEqual(this.label, subScheme.label) && Intrinsics.areEqual(this.assetDir, subScheme.assetDir) && Intrinsics.areEqual(this.fileName, subScheme.fileName) && this.localOnly == subScheme.localOnly;
    }

    public int hashCode() {
        return (((((this.label.hashCode() * 31) + this.assetDir.hashCode()) * 31) + this.fileName.hashCode()) * 31) + Boolean.hashCode(this.localOnly);
    }

    public String toString() {
        return "SubScheme(label=" + this.label + ", assetDir=" + this.assetDir + ", fileName=" + this.fileName + ", localOnly=" + this.localOnly + ")";
    }

    public SubScheme(String label, String assetDir, String fileName, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(assetDir, "assetDir");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.label = label;
        this.assetDir = assetDir;
        this.fileName = fileName;
        this.localOnly = z;
    }

    public /* synthetic */ SubScheme(String str, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "map_lobby_1.37.10.15600.pak" : str3, (i & 8) != 0 ? false : z);
    }

}
