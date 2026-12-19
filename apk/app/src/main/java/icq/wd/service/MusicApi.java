package com.icq.wd.service;

import androidx.autofill.HintConstants;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.common.net.HttpHeaders;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MusicApi.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/icq/wd/service/MusicApi;", "", "<init>", "()V", "UA", "", "searchAndResolve", "", "Lcom/icq/wd/service/MusicApi$Song;", "keyword", "limit", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveUrl", TtmlNode.ATTR_ID, "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveUrls", "", "songs", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "httpGet", "urlStr", "Song", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MusicApi {
    public static final int $stable = 0;
    public static final MusicApi INSTANCE = new MusicApi();
    private static final String UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0 Safari/537.36";

    private MusicApi() {
    }

    /* compiled from: MusicApi.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003JQ\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010)\u001a\u00020\u001b2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\nHÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b \u0010\u0011¨\u0006-"}, d2 = {"Lcom/icq/wd/service/MusicApi$Song;", "", TtmlNode.ATTR_ID, "", HintConstants.AUTOFILL_HINT_NAME, "", "artist", "album", "durationMs", "fee", "", "url", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getArtist", "getAlbum", "getDurationMs", "getFee", "()I", "getUrl", "setUrl", "(Ljava/lang/String;)V", "isVip", "", "()Z", "playable", "getPlayable", "durationText", "getDurationText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Song {
        public static final int $stable = 8;
        private final String album;
        private final String artist;
        private final long durationMs;
        private final int fee;
        private final long id;
        private final String name;
        private volatile String url;

        public static /* synthetic */ Song copy$default(Song song, long j, String str, String str2, String str3, long j2, int i, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = song.id;
            }
            long j3 = j;
            if ((i2 & 2) != 0) {
                str = song.name;
            }
            String str5 = str;
            if ((i2 & 4) != 0) {
                str2 = song.artist;
            }
            String str6 = str2;
            if ((i2 & 8) != 0) {
                str3 = song.album;
            }
            return song.copy(j3, str5, str6, str3, (i2 & 16) != 0 ? song.durationMs : j2, (i2 & 32) != 0 ? song.fee : i, (i2 & 64) != 0 ? song.url : str4);
        }

        /* renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component3, reason: from getter */
        public final String getArtist() {
            return this.artist;
        }

        /* renamed from: component4, reason: from getter */
        public final String getAlbum() {
            return this.album;
        }

        /* renamed from: component5, reason: from getter */
        public final long getDurationMs() {
            return this.durationMs;
        }

        /* renamed from: component6, reason: from getter */
        public final int getFee() {
            return this.fee;
        }

        /* renamed from: component7, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final Song copy(long id, String name, String artist, String album, long durationMs, int fee, String url) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(artist, "artist");
            Intrinsics.checkNotNullParameter(album, "album");
            return new Song(id, name, artist, album, durationMs, fee, url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Song)) {
                return false;
            }
            Song song = (Song) other;
            return this.id == song.id && Intrinsics.areEqual(this.name, song.name) && Intrinsics.areEqual(this.artist, song.artist) && Intrinsics.areEqual(this.album, song.album) && this.durationMs == song.durationMs && this.fee == song.fee && Intrinsics.areEqual(this.url, song.url);
        }

        public int hashCode() {
            return (((((((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.artist.hashCode()) * 31) + this.album.hashCode()) * 31) + Long.hashCode(this.durationMs)) * 31) + Integer.hashCode(this.fee)) * 31) + (this.url == null ? 0 : this.url.hashCode());
        }

        public String toString() {
            return "Song(id=" + this.id + ", name=" + this.name + ", artist=" + this.artist + ", album=" + this.album + ", durationMs=" + this.durationMs + ", fee=" + this.fee + ", url=" + this.url + ")";
        }

        public Song(long j, String name, String artist, String album, long j2, int i, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(artist, "artist");
            Intrinsics.checkNotNullParameter(album, "album");
            this.id = j;
            this.name = name;
            this.artist = artist;
            this.album = album;
            this.durationMs = j2;
            this.fee = i;
            this.url = str;
        }

        public /* synthetic */ Song(long j, String str, String str2, String str3, long j2, int i, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, str, str2, str3, j2, i, (i2 & 64) != 0 ? null : str4);
        }

        public final void setUrl(String str) {
            this.url = str;
        }

        public final boolean isVip() {
            return this.fee == 1;
        }

        public final boolean getPlayable() {
            return this.url != null;
        }

        public final String getDurationText() {
            int i = (int) (this.durationMs / 1000);
            String format = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i / 60), Integer.valueOf(i % 60)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
    }

    public static /* synthetic */ Object searchAndResolve$default(MusicApi musicApi, String str, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 20;
        }
        return musicApi.searchAndResolve(str, i, continuation);
    }

    public final Object searchAndResolve(String str, int i, Continuation<? super List<Song>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new MusicApi$searchAndResolve$2(str, i, null), continuation);
    }

    public final Object resolveUrl(long j, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new MusicApi$resolveUrl$2(j, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object resolveUrls(List<Song> list, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new MusicApi$resolveUrls$2(list, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String httpGet(String urlStr) {
        URLConnection openConnection = new URL(urlStr).openConnection();
        Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        try {
            httpURLConnection.setConnectTimeout(12000);
            httpURLConnection.setReadTimeout(12000);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestProperty(HttpHeaders.USER_AGENT, UA);
            httpURLConnection.setRequestProperty(HttpHeaders.REFERER, "https://music.163.com/");
            httpURLConnection.setRequestProperty(HttpHeaders.COOKIE, "appver=2.0.2; os=pc");
            int responseCode = httpURLConnection.getResponseCode();
            if (200 > responseCode || responseCode >= 300) {
                throw new IOException("接口请求失败(" + responseCode + ")");
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            return TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
        } finally {
            try {
                httpURLConnection.disconnect();
            } catch (Exception unused) {
            }
        }
    }
}
