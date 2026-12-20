package com.icq.wd.service;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.zip.GZIPInputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: ImageCrypto.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0013\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\tH\u0002¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/icq/wd/service/ImageCrypto;", "", "<init>", "()V", "N", "", "N_D", "", "cosTable", "", "", "getCosTable", "()[[D", "cosTable$delegate", "Lkotlin/Lazy;", "alpha", "k", "dct2D", "pixels", "", "([[I)[[D", "extractEncryptedBytes", "", "bitmap", "Landroid/graphics/Bitmap;", "extractAndDecrypt", "", "bytes", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ImageCrypto {
    private static final int N = 96;
    private static final double N_D = 96.0d;
    public static final ImageCrypto INSTANCE = new ImageCrypto();

    /* renamed from: cosTable$delegate, reason: from kotlin metadata */
    private static final Lazy cosTable = LazyKt.lazy(new Function0() { // from class: com.icq.wd.service.ImageCrypto$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ImageCrypto.cosTable_delegate$lambda$0();
        }
    });
    public static final int $stable = 8;

    private ImageCrypto() {
    }

    private final double[][] getCosTable() {
        return (double[][]) cosTable.getValue();
    }

    static final double[][] cosTable_delegate$lambda$0() {
        double[][] dArr = new double[96][];
        for (int i = 0; i < 96; i++) {
            double[] dArr2 = new double[96];
            for (int i2 = 0; i2 < 96; i2++) {
                dArr2[i2] = Math.cos(((((i2 * 2) + 1) * i) * 3.141592653589793d) / 192.0d);
            }
            dArr[i] = dArr2;
        }
        return dArr;
    }

    private final double alpha(int k) {
        return Math.sqrt(k == 0 ? 0.010416666666666666d : 0.020833333333333332d);
    }

    private final double[][] dct2D(int[][] pixels) {
        int i = 96;
        double[][] dArr = new double[96][];
        for (int i2 = 0; i2 < 96; i2++) {
            dArr[i2] = new double[96];
        }
        int i3 = 0;
        while (i3 < i) {
            double alpha = alpha(i3);
            int i4 = 0;
            while (i4 < i) {
                double alpha2 = alpha(i4);
                double d = 0.0d;
                int i5 = 0;
                while (i5 < i) {
                    double d2 = getCosTable()[i3][i5];
                    int i6 = 0;
                    while (i6 < i) {
                        d += pixels[i6][i5] * d2 * getCosTable()[i4][i6];
                        i6++;
                        i3 = i3;
                        i = 96;
                    }
                    i5++;
                    i = 96;
                }
                dArr[i3][i4] = d * alpha * alpha2;
                i4++;
                i = 96;
            }
            i3++;
            i = 96;
        }
        return dArr;
    }

    public final byte[] extractEncryptedBytes(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int min = Math.min(bitmap.getWidth(), Math.min(bitmap.getHeight(), 96));
        int[][] iArr = new int[96][];
        int i = 0;
        while (i < 96) {
            int[] iArr2 = new int[96];
            int i2 = 0;
            while (i2 < 96) {
                iArr2[i2] = (i2 >= min || i >= min) ? 128 : Color.red(bitmap.getPixel(i2, i));
                i2++;
            }
            iArr[i] = iArr2;
            i++;
        }
        double[][] dct2D = dct2D(iArr);
        int i3 = 1;
        int i4 = 0;
        for (int i5 = 0; i5 < 16 && i3 < 9216; i5++) {
            i4 = (i4 << 1) | (dct2D[i3 / 96][i3 % 96] > 0.0d ? 1 : 0);
            i3++;
        }
        if (i4 <= 0 || i4 > 2000) {
            return new byte[0];
        }
        byte[] bArr = new byte[i4];
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < 8 && i3 < 9216; i8++) {
                i7 = (i7 << 1) | (dct2D[i3 / 96][i3 % 96] > 0.0d ? 1 : 0);
                i3++;
            }
            bArr[i6] = (byte) i7;
        }
        return bArr;
    }

    public final String extractAndDecrypt(byte[] bytes) {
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
        byte[] extractEncryptedBytes = extractEncryptedBytes(bitmap);
        bitmap.recycle();
        if (extractEncryptedBytes.length == 0) {
            return null;
        }
        String encodeToString = Base64.encodeToString(extractEncryptedBytes, 2);
        CryptoUtils cryptoUtils = CryptoUtils.INSTANCE;
        Intrinsics.checkNotNull(encodeToString);
        String decrypt = cryptoUtils.decrypt(encodeToString);
        if (decrypt == null) {
            return null;
        }
        try {
            byte[] bytes2 = decrypt.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            Reader inputStreamReader = new InputStreamReader(new GZIPInputStream(new ByteArrayInputStream(bytes2)), Charsets.UTF_8);
            return TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
        } catch (Exception unused2) {
            return decrypt;
        }
    }
}
