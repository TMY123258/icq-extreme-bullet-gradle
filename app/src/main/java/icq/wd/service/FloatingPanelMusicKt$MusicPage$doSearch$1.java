package com.icq.wd.service;

import com.icq.wd.service.MusicApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FloatingPanelMusic.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FloatingPanelMusicKt$MusicPage$doSearch$1", f = "FloatingPanelMusic.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class FloatingPanelMusicKt$MusicPage$doSearch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $kw;
    final /* synthetic */ PanelLive $live;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingPanelMusicKt$MusicPage$doSearch$1(String str, PanelLive panelLive, Continuation<? super FloatingPanelMusicKt$MusicPage$doSearch$1> continuation) {
        super(2, continuation);
        this.$kw = str;
        this.$live = panelLive;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatingPanelMusicKt$MusicPage$doSearch$1(this.$kw, this.$live, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FloatingPanelMusicKt$MusicPage$doSearch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = MusicApi.searchAndResolve$default(MusicApi.INSTANCE, this.$kw, 0, this, 2, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                List<MusicApi.Song> list = (List) obj;
                this.$live.setMusicResults(list);
                PanelLive panelLive = this.$live;
                if (list.isEmpty()) {
                    str = "没搜到「" + this.$kw + "」，换个关键词试试";
                } else {
                    str = "";
                }
                panelLive.setMusicError(str);
            } catch (Exception e) {
                this.$live.setMusicResults(CollectionsKt.emptyList());
                PanelLive panelLive2 = this.$live;
                String message = e.getMessage();
                if (message == null) {
                    message = "搜索失败，请稍后再试";
                }
                panelLive2.setMusicError(message);
            }
            this.$live.setMusicSearching(false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.$live.setMusicSearching(false);
            throw th;
        }
    }
}
