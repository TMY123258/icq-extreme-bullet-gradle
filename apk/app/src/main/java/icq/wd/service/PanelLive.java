package com.icq.wd.service;

import android.content.Context;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.graphics.Color;
import com.icq.wd.data.InjectionHistory;
import com.icq.wd.service.MusicApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FloatingPanelUi.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020~H\u0086@¢\u0006\u0002\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020z2\u0006\u0010{\u001a\u00020|H\u0002R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\nR+\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R+\u0010!\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0018\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016R+\u0010&\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020%8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u0018\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R+\u0010,\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020%8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010\u0018\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R7\u00102\u001a\b\u0012\u0004\u0012\u000201002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u000201008F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010\u0018\u001a\u0004\b3\u00104\"\u0004\b5\u00106R+\u00108\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010\u0018\u001a\u0004\b9\u0010\u0014\"\u0004\b:\u0010\u0016R+\u0010=\u001a\u00020<2\u0006\u0010\u0004\u001a\u00020<8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010\u0018\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR+\u0010C\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020%8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010\u0018\u001a\u0004\bD\u0010(\"\u0004\bE\u0010*R+\u0010G\u001a\u00020<2\u0006\u0010\u0004\u001a\u00020<8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010\u0018\u001a\u0004\bH\u0010?\"\u0004\bI\u0010AR+\u0010K\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010\f\u001a\u0004\bL\u0010\b\"\u0004\bM\u0010\nR7\u0010P\u001a\b\u0012\u0004\u0012\u00020O002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020O008F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bS\u0010\u0018\u001a\u0004\bQ\u00104\"\u0004\bR\u00106R+\u0010T\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bW\u0010\f\u001a\u0004\bU\u0010\b\"\u0004\bV\u0010\nR+\u0010X\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b[\u0010\f\u001a\u0004\bY\u0010\b\"\u0004\bZ\u0010\nR+\u0010\\\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010\f\u001a\u0004\b]\u0010\b\"\u0004\b^\u0010\nR/\u0010`\u001a\u0004\u0018\u00010%2\b\u0010\u0004\u001a\u0004\u0018\u00010%8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bc\u0010\u0018\u001a\u0004\ba\u0010(\"\u0004\bb\u0010*R/\u0010d\u001a\u0004\u0018\u00010%2\b\u0010\u0004\u001a\u0004\u0018\u00010%8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010\u0018\u001a\u0004\be\u0010(\"\u0004\bf\u0010*R+\u0010h\u001a\u00020<2\u0006\u0010\u0004\u001a\u00020<8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bk\u0010\u0018\u001a\u0004\bi\u0010?\"\u0004\bj\u0010AR+\u0010l\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020%8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010\u0018\u001a\u0004\bm\u0010(\"\u0004\bn\u0010*R+\u0010q\u001a\u00020p2\u0006\u0010\u0004\u001a\u00020p8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bt\u0010\u0018\u001a\u0004\br\u0010?\"\u0004\bs\u0010AR+\u0010u\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bx\u0010\u0018\u001a\u0004\bv\u0010\u0014\"\u0004\bw\u0010\u0016¨\u0006\u0081\u0001"}, d2 = {"Lcom/icq/wd/service/PanelLive;", "", "<init>", "()V", "<set-?>", "", "fps", "getFps", "()I", "setFps", "(I)V", "fps$delegate", "Landroidx/compose/runtime/MutableIntState;", "gpu", "getGpu", "setGpu", "gpu$delegate", "", "firewall", "getFirewall", "()Z", "setFirewall", "(Z)V", "firewall$delegate", "Landroidx/compose/runtime/MutableState;", "blocked", "getBlocked", "setBlocked", "blocked$delegate", "volumeKey", "getVolumeKey", "setVolumeKey", "volumeKey$delegate", "musicPlaying", "getMusicPlaying", "setMusicPlaying", "musicPlaying$delegate", "", "musicTrack", "getMusicTrack", "()Ljava/lang/String;", "setMusicTrack", "(Ljava/lang/String;)V", "musicTrack$delegate", "musicQuery", "getMusicQuery", "setMusicQuery", "musicQuery$delegate", "", "Lcom/icq/wd/service/MusicApi$Song;", "musicResults", "getMusicResults", "()Ljava/util/List;", "setMusicResults", "(Ljava/util/List;)V", "musicResults$delegate", "musicSearching", "getMusicSearching", "setMusicSearching", "musicSearching$delegate", "", "musicLoadingId", "getMusicLoadingId", "()J", "setMusicLoadingId", "(J)V", "musicLoadingId$delegate", "musicError", "getMusicError", "setMusicError", "musicError$delegate", "musicSongId", "getMusicSongId", "setMusicSongId", "musicSongId$delegate", "brightness", "getBrightness", "setBrightness", "brightness$delegate", "Lcom/icq/wd/data/InjectionHistory$Record;", "records", "getRecords", "setRecords", "records$delegate", "today", "getToday", "setToday", "today$delegate", "successRate", "getSuccessRate", "setSuccessRate", "successRate$delegate", "injectCount", "getInjectCount", "setInjectCount", "injectCount$delegate", "lastScheme", "getLastScheme", "setLastScheme", "lastScheme$delegate", "failMsg", "getFailMsg", "setFailMsg", "failMsg$delegate", "failAt", "getFailAt", "setFailAt", "failAt$delegate", "authText", "getAuthText", "setAuthText", "authText$delegate", "Landroidx/compose/ui/graphics/Color;", "authColor", "getAuthColor-0d7_KjU", "setAuthColor-8_81llA", "authColor$delegate", "operating", "getOperating", "setOperating", "operating$delegate", "poll", "", "context", "Landroid/content/Context;", "host", "Lcom/icq/wd/service/FloatingPanelView;", "(Landroid/content/Context;Lcom/icq/wd/service/FloatingPanelView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshAuth", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PanelLive {
    public static final int $stable = 0;

    /* renamed from: authColor$delegate, reason: from kotlin metadata */
    private final MutableState authColor;

    /* renamed from: operating$delegate, reason: from kotlin metadata */
    private final MutableState operating;

    /* renamed from: fps$delegate, reason: from kotlin metadata */
    private final MutableIntState fps = SnapshotIntStateKt.mutableIntStateOf(0);

    /* renamed from: gpu$delegate, reason: from kotlin metadata */
    private final MutableIntState gpu = SnapshotIntStateKt.mutableIntStateOf(-1);

    /* renamed from: firewall$delegate, reason: from kotlin metadata */
    private final MutableState firewall = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* renamed from: blocked$delegate, reason: from kotlin metadata */
    private final MutableIntState blocked = SnapshotIntStateKt.mutableIntStateOf(0);

    /* renamed from: volumeKey$delegate, reason: from kotlin metadata */
    private final MutableState volumeKey = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* renamed from: musicPlaying$delegate, reason: from kotlin metadata */
    private final MutableState musicPlaying = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* renamed from: musicTrack$delegate, reason: from kotlin metadata */
    private final MutableState musicTrack = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: musicQuery$delegate, reason: from kotlin metadata */
    private final MutableState musicQuery = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: musicResults$delegate, reason: from kotlin metadata */
    private final MutableState musicResults = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* renamed from: musicSearching$delegate, reason: from kotlin metadata */
    private final MutableState musicSearching = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* renamed from: musicLoadingId$delegate, reason: from kotlin metadata */
    private final MutableState musicLoadingId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0L, null, 2, null);

    /* renamed from: musicError$delegate, reason: from kotlin metadata */
    private final MutableState musicError = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: musicSongId$delegate, reason: from kotlin metadata */
    private final MutableState musicSongId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0L, null, 2, null);

    /* renamed from: brightness$delegate, reason: from kotlin metadata */
    private final MutableIntState brightness = SnapshotIntStateKt.mutableIntStateOf(0);

    /* renamed from: records$delegate, reason: from kotlin metadata */
    private final MutableState records = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* renamed from: today$delegate, reason: from kotlin metadata */
    private final MutableIntState today = SnapshotIntStateKt.mutableIntStateOf(0);

    /* renamed from: successRate$delegate, reason: from kotlin metadata */
    private final MutableIntState successRate = SnapshotIntStateKt.mutableIntStateOf(0);

    /* renamed from: injectCount$delegate, reason: from kotlin metadata */
    private final MutableIntState injectCount = SnapshotIntStateKt.mutableIntStateOf(0);

    /* renamed from: lastScheme$delegate, reason: from kotlin metadata */
    private final MutableState lastScheme = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: failMsg$delegate, reason: from kotlin metadata */
    private final MutableState failMsg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: failAt$delegate, reason: from kotlin metadata */
    private final MutableState failAt = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0L, null, 2, null);

    /* renamed from: authText$delegate, reason: from kotlin metadata */
    private final MutableState authText = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("未激活", null, 2, null);

    public PanelLive() {
        long j;
        j = FloatingPanelUiKt.dangerC;
        this.authColor = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m4729boximpl(j), null, 2, null);
        this.operating = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    public final int getFps() {
        return this.fps.getIntValue();
    }

    public final void setFps(int i) {
        this.fps.setIntValue(i);
    }

    public final int getGpu() {
        return this.gpu.getIntValue();
    }

    public final void setGpu(int i) {
        this.gpu.setIntValue(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getFirewall() {
        return ((Boolean) this.firewall.getValue()).booleanValue();
    }

    public final void setFirewall(boolean z) {
        this.firewall.setValue(Boolean.valueOf(z));
    }

    public final int getBlocked() {
        return this.blocked.getIntValue();
    }

    public final void setBlocked(int i) {
        this.blocked.setIntValue(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getVolumeKey() {
        return ((Boolean) this.volumeKey.getValue()).booleanValue();
    }

    public final void setVolumeKey(boolean z) {
        this.volumeKey.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getMusicPlaying() {
        return ((Boolean) this.musicPlaying.getValue()).booleanValue();
    }

    public final void setMusicPlaying(boolean z) {
        this.musicPlaying.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getMusicTrack() {
        return (String) this.musicTrack.getValue();
    }

    public final void setMusicTrack(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicTrack.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getMusicQuery() {
        return (String) this.musicQuery.getValue();
    }

    public final void setMusicQuery(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicQuery.setValue(str);
    }

    public final List<MusicApi.Song> getMusicResults() {
        return (List) this.musicResults.getValue();
    }

    public final void setMusicResults(List<MusicApi.Song> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.musicResults.setValue(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getMusicSearching() {
        return ((Boolean) this.musicSearching.getValue()).booleanValue();
    }

    public final void setMusicSearching(boolean z) {
        this.musicSearching.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long getMusicLoadingId() {
        return ((Number) this.musicLoadingId.getValue()).longValue();
    }

    public final void setMusicLoadingId(long j) {
        this.musicLoadingId.setValue(Long.valueOf(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getMusicError() {
        return (String) this.musicError.getValue();
    }

    public final void setMusicError(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicError.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long getMusicSongId() {
        return ((Number) this.musicSongId.getValue()).longValue();
    }

    public final void setMusicSongId(long j) {
        this.musicSongId.setValue(Long.valueOf(j));
    }

    public final int getBrightness() {
        return this.brightness.getIntValue();
    }

    public final void setBrightness(int i) {
        this.brightness.setIntValue(i);
    }

    public final List<InjectionHistory.Record> getRecords() {
        return (List) this.records.getValue();
    }

    public final void setRecords(List<InjectionHistory.Record> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.records.setValue(list);
    }

    public final int getToday() {
        return this.today.getIntValue();
    }

    public final void setToday(int i) {
        this.today.setIntValue(i);
    }

    public final int getSuccessRate() {
        return this.successRate.getIntValue();
    }

    public final void setSuccessRate(int i) {
        this.successRate.setIntValue(i);
    }

    public final int getInjectCount() {
        return this.injectCount.getIntValue();
    }

    public final void setInjectCount(int i) {
        this.injectCount.setIntValue(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getLastScheme() {
        return (String) this.lastScheme.getValue();
    }

    public final void setLastScheme(String str) {
        this.lastScheme.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getFailMsg() {
        return (String) this.failMsg.getValue();
    }

    public final void setFailMsg(String str) {
        this.failMsg.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long getFailAt() {
        return ((Number) this.failAt.getValue()).longValue();
    }

    public final void setFailAt(long j) {
        this.failAt.setValue(Long.valueOf(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getAuthText() {
        return (String) this.authText.getValue();
    }

    public final void setAuthText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authText.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: getAuthColor-0d7_KjU, reason: not valid java name */
    public final long m8358getAuthColor0d7_KjU() {
        return ((Color) this.authColor.getValue()).m4749unboximpl();
    }

    /* renamed from: setAuthColor-8_81llA, reason: not valid java name */
    public final void m8359setAuthColor8_81llA(long j) {
        this.authColor.setValue(Color.m4729boximpl(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getOperating() {
        return ((Boolean) this.operating.getValue()).booleanValue();
    }

    public final void setOperating(boolean z) {
        this.operating.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d2 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:12:0x0061, B:14:0x0097, B:17:0x00a2, B:19:0x00d2, B:20:0x00dc, B:22:0x00e2, B:26:0x00f5, B:28:0x00f9, B:29:0x00ff, B:31:0x0157, B:34:0x0183, B:37:0x01ca, B:39:0x01e5, B:46:0x018e, B:48:0x0195, B:51:0x01bf, B:52:0x01a0, B:53:0x01a5, B:55:0x01ab, B:58:0x01b7, B:61:0x01bb, B:67:0x0162, B:68:0x0167, B:70:0x016d, B:73:0x017b, B:76:0x017f), top: B:11:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0157 A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:12:0x0061, B:14:0x0097, B:17:0x00a2, B:19:0x00d2, B:20:0x00dc, B:22:0x00e2, B:26:0x00f5, B:28:0x00f9, B:29:0x00ff, B:31:0x0157, B:34:0x0183, B:37:0x01ca, B:39:0x01e5, B:46:0x018e, B:48:0x0195, B:51:0x01bf, B:52:0x01a0, B:53:0x01a5, B:55:0x01ab, B:58:0x01b7, B:61:0x01bb, B:67:0x0162, B:68:0x0167, B:70:0x016d, B:73:0x017b, B:76:0x017f), top: B:11:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01e5 A[Catch: Exception -> 0x01e8, TRY_LEAVE, TryCatch #0 {Exception -> 0x01e8, blocks: (B:12:0x0061, B:14:0x0097, B:17:0x00a2, B:19:0x00d2, B:20:0x00dc, B:22:0x00e2, B:26:0x00f5, B:28:0x00f9, B:29:0x00ff, B:31:0x0157, B:34:0x0183, B:37:0x01ca, B:39:0x01e5, B:46:0x018e, B:48:0x0195, B:51:0x01bf, B:52:0x01a0, B:53:0x01a5, B:55:0x01ab, B:58:0x01b7, B:61:0x01bb, B:67:0x0162, B:68:0x0167, B:70:0x016d, B:73:0x017b, B:76:0x017f), top: B:11:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x018e A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:12:0x0061, B:14:0x0097, B:17:0x00a2, B:19:0x00d2, B:20:0x00dc, B:22:0x00e2, B:26:0x00f5, B:28:0x00f9, B:29:0x00ff, B:31:0x0157, B:34:0x0183, B:37:0x01ca, B:39:0x01e5, B:46:0x018e, B:48:0x0195, B:51:0x01bf, B:52:0x01a0, B:53:0x01a5, B:55:0x01ab, B:58:0x01b7, B:61:0x01bb, B:67:0x0162, B:68:0x0167, B:70:0x016d, B:73:0x017b, B:76:0x017f), top: B:11:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016d A[Catch: Exception -> 0x01e8, TryCatch #0 {Exception -> 0x01e8, blocks: (B:12:0x0061, B:14:0x0097, B:17:0x00a2, B:19:0x00d2, B:20:0x00dc, B:22:0x00e2, B:26:0x00f5, B:28:0x00f9, B:29:0x00ff, B:31:0x0157, B:34:0x0183, B:37:0x01ca, B:39:0x01e5, B:46:0x018e, B:48:0x0195, B:51:0x01bf, B:52:0x01a0, B:53:0x01a5, B:55:0x01ab, B:58:0x01b7, B:61:0x01bb, B:67:0x0162, B:68:0x0167, B:70:0x016d, B:73:0x017b, B:76:0x017f), top: B:11:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object poll(android.content.Context r19, com.icq.wd.service.FloatingPanelView r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    private final void refreshAuth(Context context) {
        String str;
        long j;
        LicenseManager.INSTANCE.attach(context);
        LicenseSnapshot value = LicenseManager.INSTANCE.getState().getValue();
        if (!value.getActivated()) {
            str = "未激活";
        } else if (value.getExpired()) {
            str = "已过期";
        } else if (Intrinsics.areEqual(value.getCardType(), "permanent")) {
            str = "永久卡";
        } else {
            str = value.getRemainingDays() > 0 ? value.getRemainingDays() + " 天" : "已授权";
        }
        setAuthText(str);
        if (!value.getActivated() || value.getExpired()) {
            j = FloatingPanelUiKt.dangerC;
        } else if (Intrinsics.areEqual(value.getCardType(), "permanent")) {
            j = FloatingPanelUiKt.successC;
        } else {
            int remainingDays = value.getRemainingDays();
            j = (1 > remainingDays || remainingDays >= 4) ? FloatingPanelUiKt.accent : FloatingPanelUiKt.warningC;
        }
        m8359setAuthColor8_81llA(j);
    }
}
