package com.icq.wd;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.icq.wd.service.Logger;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.MainActivityKt$loadBitmapCached$2", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class MainActivityKt$loadBitmapCached$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$loadBitmapCached$2(Context context, String str, Continuation<? super MainActivityKt$loadBitmapCached$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$loadBitmapCached$2(this.$context, this.$url, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((MainActivityKt$loadBitmapCached$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap decodeByteArray;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            File file = new File(this.$context.getFilesDir(), "imgcache");
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = this.$url.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] digest = messageDigest.digest(bytes);
            Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
            File file2 = new File(file, ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.icq.wd.MainActivityKt$loadBitmapCached$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MainActivityKt$loadBitmapCached$2.invokeSuspend$lambda$0(((Byte) obj2).byteValue());
                }
            }, 30, (Object) null) + ".png");
            if (file2.exists() && file2.length() > 0 && (decodeByteArray = BitmapFactory.decodeByteArray(FilesKt.readBytes(file2), 0, (int) file2.length())) != null) {
                Logger.INSTANCE.i("弹窗图片(本地缓存) " + decodeByteArray.getWidth() + "x" + decodeByteArray.getHeight() + ": " + this.$url);
                return decodeByteArray;
            }
            URLConnection openConnection = new URL(this.$url).openConnection();
            Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.connect();
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                InputStream inputStream2 = inputStream;
                Intrinsics.checkNotNull(inputStream2);
                byte[] readBytes = ByteStreamsKt.readBytes(inputStream2);
                CloseableKt.closeFinally(inputStream, null);
                httpURLConnection.disconnect();
                Bitmap decodeByteArray2 = BitmapFactory.decodeByteArray(readBytes, 0, readBytes.length);
                if (decodeByteArray2 != null) {
                    try {
                        file.mkdirs();
                        FilesKt.writeBytes(file2, readBytes);
                    } catch (Exception unused) {
                    }
                    Logger.INSTANCE.i("弹窗图片加载成功 " + decodeByteArray2.getWidth() + "x" + decodeByteArray2.getHeight() + ": " + this.$url);
                } else {
                    Logger.INSTANCE.w("弹窗图片解码失败（不是有效图片？）: " + this.$url);
                }
                return decodeByteArray2;
            } finally {
            }
        } catch (Exception e) {
            Logger.INSTANCE.w("弹窗图片加载失败: " + this.$url + " - " + e.getClass().getSimpleName() + ": " + e.getMessage());
            return null;
        }
    }

    static final CharSequence invokeSuspend$lambda$0(byte b) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
