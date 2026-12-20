package com.icq.wd;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.MediaPlayer;
import android.view.Surface;
import android.view.TextureView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0007J\u0006\u0010 \u001a\u00020\u0012J\b\u0010!\u001a\u00020\u0012H\u0002J\u0006\u0010\"\u001a\u00020\u0012J\u0006\u0010#\u001a\u00020\u0012J\u0006\u0010$\u001a\u00020\u0012R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/icq/wd/WallpaperVideoHolder;", "", "<init>", "()V", "player", "Landroid/media/MediaPlayer;", "prepared", "", "userPaused", "completed", "textureView", "Landroid/view/TextureView;", "videoW", "", "videoH", "usingCustom", "onCustomFailed", "Lkotlin/Function0;", "", "getOnCustomFailed", "()Lkotlin/jvm/functions/Function0;", "setOnCustomFailed", "(Lkotlin/jvm/functions/Function0;)V", "attach", "context", "Landroid/content/Context;", "tv", "surface", "Landroid/view/Surface;", "filePath", "", "loop", "onTextureSizeChanged", "reapplyTransform", "resume", "pause", "release", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class WallpaperVideoHolder {
    private boolean completed;
    private Function0<Unit> onCustomFailed;
    private MediaPlayer player;
    private boolean prepared;
    private TextureView textureView;
    private boolean userPaused;
    private boolean usingCustom;
    private int videoH;
    private int videoW;

    public final Function0<Unit> getOnCustomFailed() {
        return this.onCustomFailed;
    }

    public final void setOnCustomFailed(Function0<Unit> function0) {
        this.onCustomFailed = function0;
    }

    public static /* synthetic */ void attach$default(WallpaperVideoHolder wallpaperVideoHolder, Context context, TextureView textureView, Surface surface, String str, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            z = false;
        }
        wallpaperVideoHolder.attach(context, textureView, surface, str2, z);
    }

    public final void attach(Context context, final TextureView tv, Surface surface, String filePath, boolean loop) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tv, "tv");
        Intrinsics.checkNotNullParameter(surface, "surface");
        boolean z = filePath != null;
        release();
        this.userPaused = false;
        this.completed = false;
        this.usingCustom = z;
        this.textureView = tv;
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            if (filePath != null) {
                mediaPlayer.setDataSource(filePath);
            } else {
                AssetFileDescriptor openRawResourceFd = context.getApplicationContext().getResources().openRawResourceFd(R.raw.wallpaper_video);
                if (openRawResourceFd == null) {
                    release();
                    return;
                } else {
                    mediaPlayer.setDataSource(openRawResourceFd.getFileDescriptor(), openRawResourceFd.getStartOffset(), openRawResourceFd.getLength());
                    openRawResourceFd.close();
                }
            }
            mediaPlayer.setSurface(surface);
            mediaPlayer.setLooping(loop);
            mediaPlayer.setVolume(0.0f, 0.0f);
            mediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.icq.wd.WallpaperVideoHolder$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
                public final void onVideoSizeChanged(MediaPlayer mediaPlayer2, int i, int i2) {
                    WallpaperVideoHolder.attach$lambda$0(WallpaperVideoHolder.this, mediaPlayer2, i, i2);
                }
            });
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.icq.wd.WallpaperVideoHolder$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    WallpaperVideoHolder.attach$lambda$2(WallpaperVideoHolder.this, tv, mediaPlayer2);
                }
            });
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.icq.wd.WallpaperVideoHolder$$ExternalSyntheticLambda2
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    WallpaperVideoHolder.this.completed = true;
                }
            });
            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.icq.wd.WallpaperVideoHolder$$ExternalSyntheticLambda3
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                    return WallpaperVideoHolder.attach$lambda$4(WallpaperVideoHolder.this, mediaPlayer2, i, i2);
                }
            });
            mediaPlayer.prepareAsync();
            this.player = mediaPlayer;
        } catch (Exception unused) {
            boolean z2 = this.usingCustom;
            release();
            if (!z2 || (function0 = this.onCustomFailed) == null) {
                return;
            }
            function0.invoke();
        }
    }

    static final void attach$lambda$0(WallpaperVideoHolder wallpaperVideoHolder, MediaPlayer mediaPlayer, int i, int i2) {
        wallpaperVideoHolder.videoW = i;
        wallpaperVideoHolder.videoH = i2;
        wallpaperVideoHolder.reapplyTransform();
    }

    static final void attach$lambda$2(final WallpaperVideoHolder wallpaperVideoHolder, TextureView textureView, MediaPlayer mediaPlayer) {
        wallpaperVideoHolder.prepared = true;
        wallpaperVideoHolder.videoW = mediaPlayer.getVideoWidth();
        wallpaperVideoHolder.videoH = mediaPlayer.getVideoHeight();
        wallpaperVideoHolder.reapplyTransform();
        textureView.post(new Runnable() { // from class: com.icq.wd.WallpaperVideoHolder$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                WallpaperVideoHolder.this.reapplyTransform();
            }
        });
        if (wallpaperVideoHolder.userPaused) {
            return;
        }
        try {
            mediaPlayer.start();
        } catch (Exception unused) {
        }
    }

    static final boolean attach$lambda$4(WallpaperVideoHolder wallpaperVideoHolder, MediaPlayer mediaPlayer, int i, int i2) {
        Function0<Unit> function0;
        boolean z = wallpaperVideoHolder.usingCustom;
        wallpaperVideoHolder.release();
        if (!z || (function0 = wallpaperVideoHolder.onCustomFailed) == null) {
            return true;
        }
        function0.invoke();
        return true;
    }

    public final void onTextureSizeChanged() {
        reapplyTransform();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reapplyTransform() {
        TextureView textureView = this.textureView;
        if (textureView == null) {
            return;
        }
        try {
            int width = textureView.getWidth();
            int height = textureView.getHeight();
            if (width > 0 && height > 0 && this.videoW > 0 && this.videoH > 0) {
                Matrix matrix = new Matrix();
                float f = width;
                float f2 = height;
                RectF rectF = new RectF(0.0f, 0.0f, f, f2);
                RectF rectF2 = new RectF(0.0f, 0.0f, this.videoW, this.videoH);
                rectF2.offset((width - this.videoW) / 2.0f, (height - this.videoH) / 2.0f);
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                float max = Math.max(f / this.videoW, f2 / this.videoH);
                matrix.postScale(max, max, f / 2.0f, f2 / 2.0f);
                textureView.setTransform(matrix);
            }
        } catch (Exception unused) {
        }
    }

    public final void resume() {
        this.userPaused = false;
        if (!this.prepared || this.completed) {
            return;
        }
        try {
            MediaPlayer mediaPlayer = this.player;
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
        } catch (Exception unused) {
        }
    }

    public final void pause() {
        this.userPaused = true;
        try {
            MediaPlayer mediaPlayer = this.player;
            if (mediaPlayer != null) {
                mediaPlayer.pause();
            }
        } catch (Exception unused) {
        }
    }

    public final void release() {
        this.prepared = false;
        this.usingCustom = false;
        this.textureView = null;
        this.videoW = 0;
        this.videoH = 0;
        try {
            MediaPlayer mediaPlayer = this.player;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Exception unused) {
        }
        this.player = null;
    }
}
