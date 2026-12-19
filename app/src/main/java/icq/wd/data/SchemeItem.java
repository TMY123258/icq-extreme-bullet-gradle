package com.icq.wd.data;

import androidx.autofill.HintConstants;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Models.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B½\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u0012\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J\u001b\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0016HÆ\u0003JÇ\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00072\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0016HÆ\u0001J\u0013\u0010=\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR#\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006B"}, d2 = {"Lcom/icq/wd/data/SchemeItem;", "", TtmlNode.ATTR_ID, "", HintConstants.AUTOFILL_HINT_NAME, "description", "isDanger", "", "assetDir", "fileName", "subSchemes", "", "Lcom/icq/wd/data/SubScheme;", "isGongneng", "isMeihua", "section", "subtitle", "localOnly", "showOriginalButton", "injectButtonText", "injectToGameRoot", "remoteFiles", "", "", "Lcom/icq/wd/data/RemoteFile;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZLjava/util/Map;)V", "getId", "()Ljava/lang/String;", "getName", "getDescription", "()Z", "getAssetDir", "getFileName", "getSubSchemes", "()Ljava/util/List;", "getSection", "getSubtitle", "getLocalOnly", "getShowOriginalButton", "getInjectButtonText", "getInjectToGameRoot", "getRemoteFiles", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SchemeItem {
    public static final int $stable = 8;
    private final String assetDir;
    private final String description;
    private final String fileName;
    private final String id;
    private final String injectButtonText;
    private final boolean injectToGameRoot;
    private final boolean isDanger;
    private final boolean isGongneng;
    private final boolean isMeihua;
    private final boolean localOnly;
    private final String name;
    private final Map<String, List<RemoteFile>> remoteFiles;
    private final String section;
    private final boolean showOriginalButton;
    private final List<SubScheme> subSchemes;
    private final String subtitle;

    public static /* synthetic */ SchemeItem copy$default(SchemeItem schemeItem, String str, String str2, String str3, boolean z, String str4, String str5, List list, boolean z2, boolean z3, String str6, String str7, boolean z4, boolean z5, String str8, boolean z6, Map map, int i, Object obj) {
        String str9 = (i & 1) != 0 ? schemeItem.id : str;
        return schemeItem.copy(str9, (i & 2) != 0 ? schemeItem.name : str2, (i & 4) != 0 ? schemeItem.description : str3, (i & 8) != 0 ? schemeItem.isDanger : z, (i & 16) != 0 ? schemeItem.assetDir : str4, (i & 32) != 0 ? schemeItem.fileName : str5, (i & 64) != 0 ? schemeItem.subSchemes : list, (i & 128) != 0 ? schemeItem.isGongneng : z2, (i & 256) != 0 ? schemeItem.isMeihua : z3, (i & 512) != 0 ? schemeItem.section : str6, (i & 1024) != 0 ? schemeItem.subtitle : str7, (i & 2048) != 0 ? schemeItem.localOnly : z4, (i & 4096) != 0 ? schemeItem.showOriginalButton : z5, (i & 8192) != 0 ? schemeItem.injectButtonText : str8, (i & 16384) != 0 ? schemeItem.injectToGameRoot : z6, (i & 32768) != 0 ? schemeItem.remoteFiles : map);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    /* renamed from: component11, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getLocalOnly() {
        return this.localOnly;
    }

    /* renamed from: component13, reason: from getter */
    public final boolean getShowOriginalButton() {
        return this.showOriginalButton;
    }

    /* renamed from: component14, reason: from getter */
    public final String getInjectButtonText() {
        return this.injectButtonText;
    }

    /* renamed from: component15, reason: from getter */
    public final boolean getInjectToGameRoot() {
        return this.injectToGameRoot;
    }

    public final Map<String, List<RemoteFile>> component16() {
        return this.remoteFiles;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsDanger() {
        return this.isDanger;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAssetDir() {
        return this.assetDir;
    }

    /* renamed from: component6, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    public final List<SubScheme> component7() {
        return this.subSchemes;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsGongneng() {
        return this.isGongneng;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsMeihua() {
        return this.isMeihua;
    }

    public final SchemeItem copy(String id, String name, String description, boolean isDanger, String assetDir, String fileName, List<SubScheme> subSchemes, boolean isGongneng, boolean isMeihua, String section, String subtitle, boolean localOnly, boolean showOriginalButton, String injectButtonText, boolean injectToGameRoot, Map<String, List<RemoteFile>> remoteFiles) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(assetDir, "assetDir");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(injectButtonText, "injectButtonText");
        Intrinsics.checkNotNullParameter(remoteFiles, "remoteFiles");
        return new SchemeItem(id, name, description, isDanger, assetDir, fileName, subSchemes, isGongneng, isMeihua, section, subtitle, localOnly, showOriginalButton, injectButtonText, injectToGameRoot, remoteFiles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SchemeItem)) {
            return false;
        }
        SchemeItem schemeItem = (SchemeItem) other;
        return Intrinsics.areEqual(this.id, schemeItem.id) && Intrinsics.areEqual(this.name, schemeItem.name) && Intrinsics.areEqual(this.description, schemeItem.description) && this.isDanger == schemeItem.isDanger && Intrinsics.areEqual(this.assetDir, schemeItem.assetDir) && Intrinsics.areEqual(this.fileName, schemeItem.fileName) && Intrinsics.areEqual(this.subSchemes, schemeItem.subSchemes) && this.isGongneng == schemeItem.isGongneng && this.isMeihua == schemeItem.isMeihua && Intrinsics.areEqual(this.section, schemeItem.section) && Intrinsics.areEqual(this.subtitle, schemeItem.subtitle) && this.localOnly == schemeItem.localOnly && this.showOriginalButton == schemeItem.showOriginalButton && Intrinsics.areEqual(this.injectButtonText, schemeItem.injectButtonText) && this.injectToGameRoot == schemeItem.injectToGameRoot && Intrinsics.areEqual(this.remoteFiles, schemeItem.remoteFiles);
    }

    public int hashCode() {
        int hashCode = ((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + Boolean.hashCode(this.isDanger)) * 31) + this.assetDir.hashCode()) * 31) + this.fileName.hashCode()) * 31;
        List<SubScheme> list = this.subSchemes;
        int hashCode2 = (((((hashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.isGongneng)) * 31) + Boolean.hashCode(this.isMeihua)) * 31;
        String str = this.section;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        return ((((((((((hashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.localOnly)) * 31) + Boolean.hashCode(this.showOriginalButton)) * 31) + this.injectButtonText.hashCode()) * 31) + Boolean.hashCode(this.injectToGameRoot)) * 31) + this.remoteFiles.hashCode();
    }

    public String toString() {
        return "SchemeItem(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", isDanger=" + this.isDanger + ", assetDir=" + this.assetDir + ", fileName=" + this.fileName + ", subSchemes=" + this.subSchemes + ", isGongneng=" + this.isGongneng + ", isMeihua=" + this.isMeihua + ", section=" + this.section + ", subtitle=" + this.subtitle + ", localOnly=" + this.localOnly + ", showOriginalButton=" + this.showOriginalButton + ", injectButtonText=" + this.injectButtonText + ", injectToGameRoot=" + this.injectToGameRoot + ", remoteFiles=" + this.remoteFiles + ")";
    }

    public SchemeItem(String id, String name, String description, boolean z, String assetDir, String fileName, List<SubScheme> list, boolean z2, boolean z3, String str, String str2, boolean z4, boolean z5, String injectButtonText, boolean z6, Map<String, List<RemoteFile>> remoteFiles) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(assetDir, "assetDir");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(injectButtonText, "injectButtonText");
        Intrinsics.checkNotNullParameter(remoteFiles, "remoteFiles");
        this.id = id;
        this.name = name;
        this.description = description;
        this.isDanger = z;
        this.assetDir = assetDir;
        this.fileName = fileName;
        this.subSchemes = list;
        this.isGongneng = z2;
        this.isMeihua = z3;
        this.section = str;
        this.subtitle = str2;
        this.localOnly = z4;
        this.showOriginalButton = z5;
        this.injectButtonText = injectButtonText;
        this.injectToGameRoot = z6;
        this.remoteFiles = remoteFiles;
    }

    public final boolean isDanger() {
        return this.isDanger;
    }

    public /* synthetic */ SchemeItem(String str, String str2, String str3, boolean z, String str4, String str5, List list, boolean z2, boolean z3, String str6, String str7, boolean z4, boolean z5, String str8, boolean z6, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? false : z, str4, (i & 32) != 0 ? "map_lobby_1.37.10.15600.pak" : str5, (i & 64) != 0 ? null : list, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? false : z3, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? false : z4, (i & 4096) != 0 ? false : z5, (i & 8192) != 0 ? "注入方案" : str8, (i & 16384) != 0 ? false : z6, (i & 32768) != 0 ? new LinkedHashMap() : map);
    }

    public final List<SubScheme> getSubSchemes() {
        return this.subSchemes;
    }

    public final boolean isGongneng() {
        return this.isGongneng;
    }

    public final boolean isMeihua() {
        return this.isMeihua;
    }

    public final Map<String, List<RemoteFile>> getRemoteFiles() {
        return this.remoteFiles;
    }
}
