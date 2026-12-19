package com.icq.wd.service;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.icq.wd.service.MusicApi;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: MusicApi.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.MusicApi$resolveUrls$2", f = "MusicApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class MusicApi$resolveUrls$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<MusicApi.Song> $songs;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MusicApi$resolveUrls$2(List<MusicApi.Song> list, Continuation<? super MusicApi$resolveUrls$2> continuation) {
        super(2, continuation);
        this.$songs = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicApi$resolveUrls$2(this.$songs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MusicApi$resolveUrls$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String httpGet;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            httpGet = MusicApi.INSTANCE.httpGet("https://music.163.com/api/song/enhance/player/url?ids=" + URLEncoder.encode("[" + CollectionsKt.joinToString$default(this.$songs, ",", null, null, 0, null, new Function1() { // from class: com.icq.wd.service.MusicApi$resolveUrls$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    CharSequence valueOf;
                    valueOf = String.valueOf(((MusicApi.Song) obj2).getId());
                    return valueOf;
                }
            }, 30, null) + "]", "UTF-8") + "&br=320000");
            JSONArray optJSONArray = new JSONObject(httpGet).optJSONArray("data");
            if (optJSONArray == null) {
                return Unit.INSTANCE;
            }
            HashMap hashMap = new HashMap();
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    Object opt = optJSONObject.opt("url");
                    hashMap.put(Boxing.boxLong(optJSONObject.optLong(TtmlNode.ATTR_ID, 0L)), (opt == null || opt == JSONObject.NULL) ? null : opt.toString());
                }
            }
            for (MusicApi.Song song : this.$songs) {
                String str = (String) hashMap.get(Boxing.boxLong(song.getId()));
                if (str != null) {
                    song.setUrl(str);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
