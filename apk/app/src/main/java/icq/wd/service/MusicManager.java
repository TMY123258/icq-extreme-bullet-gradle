package com.icq.wd.service;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import androidx.autofill.HintConstants;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.icq.wd.R;
import com.icq.wd.service.MusicApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: MusicManager.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\bÇ\u0002\u0018\u00002\u00020\u0001:\u00010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0007J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u000fJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ$\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u0006\u0010\u001d\u001a\u00020\u0007J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0007H\u0002J\u0018\u0010!\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0007H\u0002J\u0006\u0010\"\u001a\u00020\u0018J\u0006\u0010#\u001a\u00020\u0018J\u0006\u0010$\u001a\u00020\u000fJ\u000e\u0010%\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010&\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010'\u001a\u00020\u000fJ\u0006\u0010(\u001a\u00020\u0007J\u0006\u0010)\u001a\u00020\u0007J\u000e\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u0007J\u0006\u0010,\u001a\u00020\u0007J\u0006\u0010-\u001a\u00020\u0018J\b\u0010.\u001a\u00020\u0018H\u0002J\u0006\u0010/\u001a\u00020\u000fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/icq/wd/service/MusicManager;", "", "<init>", "()V", "mediaPlayer", "Landroid/media/MediaPlayer;", "currentTrackIndex", "", "playlist", "", "Lcom/icq/wd/service/MusicManager$Track;", "onlineSongs", "Lcom/icq/wd/service/MusicApi$Song;", "onlineIndex", "onlineMode", "", "errorStreak", "currentTrackName", "", "trackCount", "currentOnlineId", "", "isOnlineMode", TtmlNode.START, "", "context", "Landroid/content/Context;", "playOnline", "songs", "index", "playOnlineCurrent", "advance", "delta", "playTrack", "pause", "resume", "toggle", "next", "prev", "isPlaying", "currentPositionMs", "currentDurationMs", "seekTo", "ms", "audioSessionId", "release", "releaseInternal", "isInitialized", "Track", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MusicManager {
    private static int currentTrackIndex;
    private static int errorStreak;
    private static MediaPlayer mediaPlayer;
    private static int onlineIndex;
    private static boolean onlineMode;
    public static final MusicManager INSTANCE = new MusicManager();
    private static final List<Track> playlist = CollectionsKt.listOf((Object[]) new Track[]{new Track(R.raw.bgm, "快手 1"), new Track(R.raw.bgm2, "快手 2"), new Track(R.raw.bgm3, "快手 3")});
    private static List<MusicApi.Song> onlineSongs = CollectionsKt.emptyList();
    public static final int $stable = 8;

    private MusicManager() {
    }

    /* compiled from: MusicManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/icq/wd/service/MusicManager$Track;", "", "resId", "", HintConstants.AUTOFILL_HINT_NAME, "", "<init>", "(ILjava/lang/String;)V", "getResId", "()I", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Track {
        public static final int $stable = 0;
        private final String name;
        private final int resId;

        public static /* synthetic */ Track copy$default(Track track, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = track.resId;
            }
            if ((i2 & 2) != 0) {
                str = track.name;
            }
            return track.copy(i, str);
        }

        /* renamed from: component1, reason: from getter */
        public final int getResId() {
            return this.resId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final Track copy(int resId, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Track(resId, name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Track)) {
                return false;
            }
            Track track = (Track) other;
            return this.resId == track.resId && Intrinsics.areEqual(this.name, track.name);
        }

        public int hashCode() {
            return (Integer.hashCode(this.resId) * 31) + this.name.hashCode();
        }

        public String toString() {
            return "Track(resId=" + this.resId + ", name=" + this.name + ")";
        }

        public Track(int i, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.resId = i;
            this.name = name;
        }

    }

    public final String currentTrackName() {
        String name;
        if (onlineMode) {
            MusicApi.Song song = (MusicApi.Song) CollectionsKt.getOrNull(onlineSongs, onlineIndex);
            if (song == null) {
                return "";
            }
            if (StringsKt.isBlank(song.getArtist())) {
                return song.getName();
            }
            return song.getName() + " - " + song.getArtist();
        }
        Track track = (Track) CollectionsKt.getOrNull(playlist, currentTrackIndex);
        return (track == null || (name = track.getName()) == null) ? "" : name;
    }

    public final int trackCount() {
        return (onlineMode ? onlineSongs : playlist).size();
    }

    public final long currentOnlineId() {
        MusicApi.Song song;
        if (!onlineMode || (song = (MusicApi.Song) CollectionsKt.getOrNull(onlineSongs, onlineIndex)) == null) {
            return 0L;
        }
        return song.getId();
    }

    public final boolean isOnlineMode() {
        return onlineMode;
    }

    public final void start(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (mediaPlayer != null) {
            return;
        }
        playTrack(context, currentTrackIndex);
    }

    public final void playOnline(Context context, List<MusicApi.Song> songs, int index) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(songs, "songs");
        if (songs.isEmpty()) {
            return;
        }
        onlineSongs = songs;
        onlineIndex = RangesKt.coerceIn(index, 0, CollectionsKt.getLastIndex(songs));
        onlineMode = true;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        playOnlineCurrent(applicationContext);
    }

    private final void playOnlineCurrent(final Context context) {
        final MusicApi.Song song = (MusicApi.Song) CollectionsKt.getOrNull(onlineSongs, onlineIndex);
        if (song == null) {
            return;
        }
        String url = song.getUrl();
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            int i = errorStreak + 1;
            errorStreak = i;
            if (i < Math.max(3, onlineSongs.size())) {
                advance(context, 1);
                return;
            } else {
                release();
                return;
            }
        }
        releaseInternal();
        try {
            final MediaPlayer mediaPlayer2 = new MediaPlayer();
            mediaPlayer2.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build());
            mediaPlayer2.setDataSource(url);
            mediaPlayer2.setVolume(0.7f, 0.7f);
            mediaPlayer2.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.icq.wd.service.MusicManager$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer3) {
                    MusicManager.playOnlineCurrent$lambda$3$lambda$0(mediaPlayer3);
                }
            });
            mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.icq.wd.service.MusicManager$$ExternalSyntheticLambda2
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer3) {
                    MusicManager.INSTANCE.advance(context, 1);
                }
            });
            mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.icq.wd.service.MusicManager$$ExternalSyntheticLambda3
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer3, int i2, int i3) {
                    return MusicManager.playOnlineCurrent$lambda$3$lambda$2(MusicApi.Song.this, context, mediaPlayer2, mediaPlayer3, i2, i3);
                }
            });
            mediaPlayer2.prepareAsync();
            mediaPlayer = mediaPlayer2;
        } catch (Exception e) {
            Logger.INSTANCE.e("MusicManager playOnline 失败: " + e.getMessage());
            release();
        }
    }

    static final void playOnlineCurrent$lambda$3$lambda$0(MediaPlayer mediaPlayer2) {
        errorStreak = 0;
        try {
            mediaPlayer2.start();
        } catch (Exception unused) {
        }
    }

    static final boolean playOnlineCurrent$lambda$3$lambda$2(MusicApi.Song song, Context context, MediaPlayer mediaPlayer2, MediaPlayer mediaPlayer3, int i, int i2) {
        Logger.INSTANCE.w("MusicManager 在线播放失败 id=" + song.getId() + " what=" + i + " extra=" + i2);
        int i3 = errorStreak;
        MusicManager musicManager = INSTANCE;
        int i4 = i3 + 1;
        errorStreak = i4;
        if (i4 < Math.max(3, onlineSongs.size())) {
            musicManager.advance(context, 1);
        } else {
            Logger.INSTANCE.w("MusicManager 连续播放失败 " + errorStreak + " 次，停止在线队列");
            mediaPlayer2.release();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void advance(Context context, int delta) {
        int size = onlineSongs.size();
        if (size == 0) {
            return;
        }
        onlineIndex = ((onlineIndex + delta) + size) % size;
        playOnlineCurrent(context);
    }

    private final void playTrack(Context context, int index) {
        releaseInternal();
        onlineMode = false;
        onlineSongs = CollectionsKt.emptyList();
        try {
            final MediaPlayer create = MediaPlayer.create(context.getApplicationContext(), playlist.get(index).getResId());
            if (create != null) {
                create.setLooping(true);
                create.setVolume(0.5f, 0.5f);
                create.start();
                create.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.icq.wd.service.MusicManager$$ExternalSyntheticLambda0
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                        return MusicManager.playTrack$lambda$5$lambda$4(create, mediaPlayer2, i, i2);
                    }
                });
            } else {
                create = null;
            }
            mediaPlayer = create;
            currentTrackIndex = index;
            errorStreak = 0;
        } catch (Exception e) {
            Logger.INSTANCE.e("MusicManager 播放失败: " + e.getMessage());
            release();
        }
    }

    static final boolean playTrack$lambda$5$lambda$4(MediaPlayer mediaPlayer2, MediaPlayer mediaPlayer3, int i, int i2) {
        mediaPlayer2.release();
        return true;
    }

    public final void pause() {
        MediaPlayer mediaPlayer2;
        try {
            MediaPlayer mediaPlayer3 = mediaPlayer;
            if (mediaPlayer3 == null || !mediaPlayer3.isPlaying() || (mediaPlayer2 = mediaPlayer) == null) {
                return;
            }
            mediaPlayer2.pause();
        } catch (Exception unused) {
        }
    }

    public final void resume() {
        MediaPlayer mediaPlayer2;
        try {
            MediaPlayer mediaPlayer3 = mediaPlayer;
            if (mediaPlayer3 != null) {
                Intrinsics.checkNotNull(mediaPlayer3);
                if (mediaPlayer3.isPlaying() || (mediaPlayer2 = mediaPlayer) == null) {
                    return;
                }
                mediaPlayer2.start();
            }
        } catch (Exception unused) {
        }
    }

    public final boolean toggle() {
        try {
            MediaPlayer mediaPlayer2 = mediaPlayer;
            if (mediaPlayer2 == null) {
                return false;
            }
            if (mediaPlayer2.isPlaying()) {
                mediaPlayer2.pause();
                return false;
            }
            mediaPlayer2.start();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void next(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (onlineMode && !onlineSongs.isEmpty()) {
            errorStreak = 0;
            advance(context, 1);
        } else {
            playTrack(context, (currentTrackIndex + 1) % playlist.size());
        }
    }

    public final void prev(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (onlineMode && !onlineSongs.isEmpty()) {
            errorStreak = 0;
            advance(context, -1);
        } else {
            int i = currentTrackIndex - 1;
            List<Track> list = playlist;
            playTrack(context, (i + list.size()) % list.size());
        }
    }

    public final boolean isPlaying() {
        try {
            MediaPlayer mediaPlayer2 = mediaPlayer;
            if (mediaPlayer2 != null) {
                if (mediaPlayer2.isPlaying()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final int currentPositionMs() {
        try {
            MediaPlayer mediaPlayer2 = mediaPlayer;
            if (mediaPlayer2 != null) {
                return mediaPlayer2.getCurrentPosition();
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public final int currentDurationMs() {
        try {
            MediaPlayer mediaPlayer2 = mediaPlayer;
            if (mediaPlayer2 != null) {
                return mediaPlayer2.getDuration();
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public final void seekTo(int ms) {
        try {
            MediaPlayer mediaPlayer2 = mediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.seekTo(ms);
            }
        } catch (Exception unused) {
        }
    }

    public final int audioSessionId() {
        try {
            MediaPlayer mediaPlayer2 = mediaPlayer;
            if (mediaPlayer2 != null) {
                return mediaPlayer2.getAudioSessionId();
            }
            return -1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public final void release() {
        releaseInternal();
    }

    private final void releaseInternal() {
        try {
            MediaPlayer mediaPlayer2 = mediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.stop();
            }
            MediaPlayer mediaPlayer3 = mediaPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.release();
            }
        } catch (Exception unused) {
        }
        mediaPlayer = null;
    }

    public final boolean isInitialized() {
        return mediaPlayer != null;
    }
}
