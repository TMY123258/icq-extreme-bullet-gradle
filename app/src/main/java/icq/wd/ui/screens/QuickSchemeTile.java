package com.icq.wd.ui.screens;

import com.icq.wd.ui.QuickSettingsTile;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/icq/wd/ui/screens/QuickSchemeTile;", "", QuickSettingsTile.SCHEME_EXTRA, "", "title", "desc", "tint", "Landroidx/compose/ui/graphics/Color;", "isRepeat", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getScheme", "()Ljava/lang/String;", "getTitle", "getDesc", "getTint-0d7_KjU", "()J", "J", "()Z", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class QuickSchemeTile {
    private final String desc;
    private final boolean isRepeat;
    private final String scheme;
    private final long tint;
    private final String title;

    public /* synthetic */ QuickSchemeTile(String str, String str2, String str3, long j, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, z);
    }

    private QuickSchemeTile(String scheme, String title, String str, long j, boolean z) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(title, "title");
        this.scheme = scheme;
        this.title = title;
        this.desc = str;
        this.tint = j;
        this.isRepeat = z;
    }

    public /* synthetic */ QuickSchemeTile(String str, String str2, String str3, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, (i & 16) != 0 ? false : z, null);
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDesc() {
        return this.desc;
    }

    /* renamed from: getTint-0d7_KjU, reason: not valid java name and from getter */
    public final long getTint() {
        return this.tint;
    }

    /* renamed from: isRepeat, reason: from getter */
    public final boolean getIsRepeat() {
        return this.isRepeat;
    }
}
