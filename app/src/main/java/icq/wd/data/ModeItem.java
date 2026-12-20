package com.icq.wd.data;

import androidx.autofill.HintConstants;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Models.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u0087\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00100\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0019R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015¨\u00065"}, d2 = {"Lcom/icq/wd/data/ModeItem;", "", TtmlNode.ATTR_ID, "", HintConstants.AUTOFILL_HINT_NAME, "author", "description", "isDanger", "", "tags", "", "fileName", "size", "", "md5", "downloadUrl", "gongnengFileName", "gongnengDownloadUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getAuthor", "getDescription", "()Z", "getTags", "()Ljava/util/List;", "getFileName", "getSize", "()J", "getMd5", "getDownloadUrl", "getGongnengFileName", "getGongnengDownloadUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ModeItem {
    public static final int $stable = 8;
    private final String author;
    private final String description;
    private final String downloadUrl;
    private final String fileName;
    private final String gongnengDownloadUrl;
    private final String gongnengFileName;
    private final String id;
    private final boolean isDanger;
    private final String md5;
    private final String name;
    private final long size;
    private final List<String> tags;

    public static /* synthetic */ ModeItem copy$default(ModeItem modeItem, String str, String str2, String str3, String str4, boolean z, List list, String str5, long j, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modeItem.id;
        }
        return modeItem.copy(str, (i & 2) != 0 ? modeItem.name : str2, (i & 4) != 0 ? modeItem.author : str3, (i & 8) != 0 ? modeItem.description : str4, (i & 16) != 0 ? modeItem.isDanger : z, (i & 32) != 0 ? modeItem.tags : list, (i & 64) != 0 ? modeItem.fileName : str5, (i & 128) != 0 ? modeItem.size : j, (i & 256) != 0 ? modeItem.md5 : str6, (i & 512) != 0 ? modeItem.downloadUrl : str7, (i & 1024) != 0 ? modeItem.gongnengFileName : str8, (i & 2048) != 0 ? modeItem.gongnengDownloadUrl : str9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    /* renamed from: component11, reason: from getter */
    public final String getGongnengFileName() {
        return this.gongnengFileName;
    }

    /* renamed from: component12, reason: from getter */
    public final String getGongnengDownloadUrl() {
        return this.gongnengDownloadUrl;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsDanger() {
        return this.isDanger;
    }

    public final List<String> component6() {
        return this.tags;
    }

    /* renamed from: component7, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* renamed from: component8, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* renamed from: component9, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    public final ModeItem copy(String id, String name, String author, String description, boolean isDanger, List<String> tags, String fileName, long size, String md5, String downloadUrl, String gongnengFileName, String gongnengDownloadUrl) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(gongnengFileName, "gongnengFileName");
        Intrinsics.checkNotNullParameter(gongnengDownloadUrl, "gongnengDownloadUrl");
        return new ModeItem(id, name, author, description, isDanger, tags, fileName, size, md5, downloadUrl, gongnengFileName, gongnengDownloadUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModeItem)) {
            return false;
        }
        ModeItem modeItem = (ModeItem) other;
        return Intrinsics.areEqual(this.id, modeItem.id) && Intrinsics.areEqual(this.name, modeItem.name) && Intrinsics.areEqual(this.author, modeItem.author) && Intrinsics.areEqual(this.description, modeItem.description) && this.isDanger == modeItem.isDanger && Intrinsics.areEqual(this.tags, modeItem.tags) && Intrinsics.areEqual(this.fileName, modeItem.fileName) && this.size == modeItem.size && Intrinsics.areEqual(this.md5, modeItem.md5) && Intrinsics.areEqual(this.downloadUrl, modeItem.downloadUrl) && Intrinsics.areEqual(this.gongnengFileName, modeItem.gongnengFileName) && Intrinsics.areEqual(this.gongnengDownloadUrl, modeItem.gongnengDownloadUrl);
    }

    public int hashCode() {
        return (((((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.author.hashCode()) * 31) + this.description.hashCode()) * 31) + Boolean.hashCode(this.isDanger)) * 31) + this.tags.hashCode()) * 31) + this.fileName.hashCode()) * 31) + Long.hashCode(this.size)) * 31) + this.md5.hashCode()) * 31) + this.downloadUrl.hashCode()) * 31) + this.gongnengFileName.hashCode()) * 31) + this.gongnengDownloadUrl.hashCode();
    }

    public String toString() {
        return "ModeItem(id=" + this.id + ", name=" + this.name + ", author=" + this.author + ", description=" + this.description + ", isDanger=" + this.isDanger + ", tags=" + this.tags + ", fileName=" + this.fileName + ", size=" + this.size + ", md5=" + this.md5 + ", downloadUrl=" + this.downloadUrl + ", gongnengFileName=" + this.gongnengFileName + ", gongnengDownloadUrl=" + this.gongnengDownloadUrl + ")";
    }

    public ModeItem(String id, String name, String author, String description, boolean z, List<String> tags, String fileName, long j, String md5, String downloadUrl, String gongnengFileName, String gongnengDownloadUrl) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(gongnengFileName, "gongnengFileName");
        Intrinsics.checkNotNullParameter(gongnengDownloadUrl, "gongnengDownloadUrl");
        this.id = id;
        this.name = name;
        this.author = author;
        this.description = description;
        this.isDanger = z;
        this.tags = tags;
        this.fileName = fileName;
        this.size = j;
        this.md5 = md5;
        this.downloadUrl = downloadUrl;
        this.gongnengFileName = gongnengFileName;
        this.gongnengDownloadUrl = gongnengDownloadUrl;
    }

    public final boolean isDanger() {
        return this.isDanger;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ ModeItem(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, boolean r21, java.util.List r22, java.lang.String r23, long r24, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, int r30, kotlin.jvm.internal.DefaultConstructorMarker r31) {
        this(str, str2, str3, str4, z, list, str5, j, str6, str7, str8, str9);
    }

    public final List<String> getTags() {
        return this.tags;
    }

}
