package com.icq.wd.service;

import android.content.Context;
import com.icq.wd.service.MusicApi;
import com.icq.wd.utils.CustomToast;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FloatingPanelMusic.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FloatingPanelMusicKt$MusicPage$playSong$1", f = "FloatingPanelMusic.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class FloatingPanelMusicKt$MusicPage$playSong$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ PanelLive $live;
    final /* synthetic */ MusicApi.Song $song;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingPanelMusicKt$MusicPage$playSong$1(MusicApi.Song song, Context context, PanelLive panelLive, Continuation<? super FloatingPanelMusicKt$MusicPage$playSong$1> continuation) {
        super(2, continuation);
        this.$song = song;
        this.$context = context;
        this.$live = panelLive;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatingPanelMusicKt$MusicPage$playSong$1(this.$song, this.$context, this.$live, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FloatingPanelMusicKt$MusicPage$playSong$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        List<MusicApi.Song> MusicPage$queue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = MusicApi.INSTANCE.resolveUrl(this.$song.getId(), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                str = (String) obj;
                if (str == null) {
                    str = this.$song.getUrl();
                }
            } catch (Exception e) {
                CustomToast customToast = CustomToast.INSTANCE;
                Context context = this.$context;
                String message = e.getMessage();
                if (message == null) {
                    message = "网络异常";
                }
                customToast.show(context, "解析播放地址失败：" + message);
            }
            if (str == null) {
                CustomToast.INSTANCE.show(this.$context, "该歌曲是 VIP 版权，暂时无法播放");
                return Unit.INSTANCE;
            }
            this.$song.setUrl(str);
            MusicPage$queue = FloatingPanelMusicKt.MusicPage$queue(this.$live);
            MusicApi.Song song = this.$song;
            Iterator<MusicApi.Song> it = MusicPage$queue.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (it.next().getId() == song.getId()) {
                    break;
                }
                i2++;
            }
            MusicManager.INSTANCE.playOnline(this.$context, MusicPage$queue, RangesKt.coerceAtLeast(i2, 0));
            this.$live.setMusicPlaying(true);
            this.$live.setMusicTrack(MusicManager.INSTANCE.currentTrackName());
            this.$live.setMusicSongId(this.$song.getId());
            this.$live.setMusicLoadingId(0L);
            return Unit.INSTANCE;
        } finally {
            this.$live.setMusicLoadingId(0L);
        }
    }
}
