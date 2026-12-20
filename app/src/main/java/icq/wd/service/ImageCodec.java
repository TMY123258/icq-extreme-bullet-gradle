package com.icq.wd.service;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: ImageCodec.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u000b"}, d2 = {"Lcom/icq/wd/service/ImageCodec;", "", "<init>", "()V", "extractAndDecompress", "", "bytes", "", "extractBytes", "bitmap", "Landroid/graphics/Bitmap;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ImageCodec {
    public static final int $stable = 0;
    public static final ImageCodec INSTANCE = new ImageCodec();

    private ImageCodec() {
    }

    public final String extractAndDecompress(byte[] bytes) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        try {
            bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
        } catch (Exception unused) {
            bitmap = null;
        }
        if (bitmap == null) {
            return null;
        }
        byte[] extractBytes = extractBytes(bitmap);
        bitmap.recycle();
        if (extractBytes.length == 0) {
            return null;
        }
        try {
            Reader inputStreamReader = new InputStreamReader(new GZIPInputStream(new ByteArrayInputStream(extractBytes)), Charsets.UTF_8);
            return TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
        } catch (Exception unused2) {
            return null;
        }
    }

    private final byte[] extractBytes(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width < 2 || height < 2) {
            return new byte[0];
        }
        int min = Math.min(width, height);
        int i = min * min;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, min, 0, 0, min, min);
        int i2 = (iArr[0] & 255) | ((iArr[1] & 255) << 8);
        if (i2 <= 0 || i2 > i - 2) {
            return new byte[0];
        }
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 + 2;
            bArr[i3] = (byte) (iArr[((i4 / min) * min) + (i4 % min)] & 255);
        }
        return bArr;
    }
}
