package com.icq.wd.service;

import androidx.autofill.HintConstants;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.icq.wd.service.MusicApi;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: MusicApi.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/icq/wd/service/MusicApi$Song;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.MusicApi$searchAndResolve$2", f = "MusicApi.kt", i = {0, 0, 0, 0, 0}, l = {101}, m = "invokeSuspend", n = {"kw", "searchUrl", "json", "arr", "songs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes3.dex */
final class MusicApi$searchAndResolve$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MusicApi.Song>>, Object> {
    final /* synthetic */ String $keyword;
    final /* synthetic */ int $limit;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MusicApi$searchAndResolve$2(String str, int i, Continuation<? super MusicApi$searchAndResolve$2> continuation) {
        super(2, continuation);
        this.$keyword = str;
        this.$limit = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicApi$searchAndResolve$2(this.$keyword, this.$limit, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MusicApi.Song>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<MusicApi.Song>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<MusicApi.Song>> continuation) {
        return ((MusicApi$searchAndResolve$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String httpGet;
        JSONArray optJSONArray;
        Object resolveUrls;
        String str;
        String optString;
        String str2;
        String str3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list = (List) this.L$4;
            try {
                ResultKt.throwOnFailure(obj);
                return list;
            } catch (IOException unused) {
                return list;
            }
        }
        ResultKt.throwOnFailure(obj);
        String obj2 = StringsKt.trim((CharSequence) this.$keyword).toString();
        if (obj2.length() == 0) {
            return CollectionsKt.emptyList();
        }
        String str4 = "https://music.163.com/api/search/get/web?s=" + URLEncoder.encode(obj2, "UTF-8") + "&type=1&limit=" + this.$limit + "&offset=0";
        try {
            httpGet = MusicApi.INSTANCE.httpGet(str4);
            JSONObject jSONObject = new JSONObject(httpGet);
            int i2 = 0;
            if (jSONObject.optInt("code", 0) != 200) {
                throw new IOException("搜索接口返回异常");
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("result");
            if (optJSONObject == null || (optJSONArray = optJSONObject.optJSONArray("songs")) == null) {
                return CollectionsKt.emptyList();
            }
            List createListBuilder = CollectionsKt.createListBuilder();
            int length = optJSONArray.length();
            int i3 = 0;
            while (i3 < length) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i3);
                if (optJSONObject2 == null) {
                    str = obj2;
                } else {
                    JSONArray optJSONArray2 = optJSONObject2.optJSONArray("artists");
                    StringBuilder sb = new StringBuilder();
                    if (optJSONArray2 != null) {
                        int length2 = optJSONArray2.length();
                        while (i2 < length2) {
                            if (sb.length() > 0) {
                                str2 = obj2;
                                sb.append(" / ");
                            } else {
                                str2 = obj2;
                            }
                            JSONObject optJSONObject3 = optJSONArray2.optJSONObject(i2);
                            if (optJSONObject3 == null || (str3 = optJSONObject3.optString(HintConstants.AUTOFILL_HINT_NAME)) == null) {
                                str3 = "";
                            }
                            sb.append(str3);
                            i2++;
                            obj2 = str2;
                        }
                    }
                    str = obj2;
                    String sb2 = sb.toString();
                    long optLong = optJSONObject2.optLong(TtmlNode.ATTR_ID, 0L);
                    if (optLong > 0) {
                        String optString2 = optJSONObject2.optString(HintConstants.AUTOFILL_HINT_NAME, "未知歌曲");
                        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
                        String str5 = sb2;
                        if (StringsKt.isBlank(str5)) {
                            str5 = "未知歌手";
                        }
                        String str6 = str5;
                        JSONObject optJSONObject4 = optJSONObject2.optJSONObject("album");
                        i2 = 0;
                        createListBuilder.add(new MusicApi.Song(optLong, optString2, str6, (optJSONObject4 == null || (optString = optJSONObject4.optString(HintConstants.AUTOFILL_HINT_NAME)) == null) ? "" : optString, optJSONObject2.optLong("duration", 0L), optJSONObject2.optInt("fee", 0), null, 64, null));
                    } else {
                        i2 = 0;
                    }
                }
                i3++;
                obj2 = str;
            }
            String str7 = obj2;
            List build = CollectionsKt.build(createListBuilder);
            if (!build.isEmpty()) {
                try {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str7);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(jSONObject);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(optJSONArray);
                    this.L$4 = build;
                    this.label = 1;
                    resolveUrls = MusicApi.INSTANCE.resolveUrls(build, this);
                    if (resolveUrls == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (IOException unused2) {
                    return build;
                }
            }
            return build;
        } catch (IOException e) {
            throw new IOException("搜索失败：" + e.getMessage());
        }
    }
}
