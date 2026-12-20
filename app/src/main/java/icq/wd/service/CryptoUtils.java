package com.icq.wd.service;

import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: CryptoUtils.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/icq/wd/service/CryptoUtils;", "", "<init>", "()V", "GCM_TAG_LEN", "", "aesKey", "Ljavax/crypto/spec/SecretKeySpec;", "getAesKey", "()Ljavax/crypto/spec/SecretKeySpec;", "aesKey$delegate", "Lkotlin/Lazy;", "encrypt", "", "plaintext", "decrypt", "encryptedStr", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CryptoUtils {
    private static final int GCM_TAG_LEN = 128;
    public static final CryptoUtils INSTANCE = new CryptoUtils();

    /* renamed from: aesKey$delegate, reason: from kotlin metadata */
    private static final Lazy aesKey = LazyKt.lazy(new Function0() { // from class: com.icq.wd.service.CryptoUtils$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CryptoUtils.aesKey_delegate$lambda$0();
        }
    });
    public static final int $stable = 8;

    private CryptoUtils() {
    }

    private final SecretKeySpec getAesKey() {
        return (SecretKeySpec) aesKey.getValue();
    }

    static final SecretKeySpec aesKey_delegate$lambda$0() {
        byte[] bytes = (Obfuscator.INSTANCE.decodeCryptoFrag1() + SignatureUtils.INSTANCE.getKeyFragment2() + SecureApiClient.INSTANCE.getKeyFragment3()).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new SecretKeySpec(bytes, "AES");
    }

    public final String encrypt(String plaintext) {
        Intrinsics.checkNotNullParameter(plaintext, "plaintext");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, getAesKey());
        byte[] iv = cipher.getIV();
        byte[] bytes = plaintext.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] doFinal = cipher.doFinal(bytes);
        byte[] bArr = new byte[iv.length + doFinal.length];
        System.arraycopy(iv, 0, bArr, 0, iv.length);
        System.arraycopy(doFinal, 0, bArr, iv.length, doFinal.length);
        String encodeToString = Base64.encodeToString(bArr, 2);
        Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(...)");
        return encodeToString;
    }

    public final String decrypt(String encryptedStr) {
        Intrinsics.checkNotNullParameter(encryptedStr, "encryptedStr");
        try {
            byte[] decode = Base64.decode(encryptedStr, 2);
            Intrinsics.checkNotNull(decode);
            byte[] copyOfRange = ArraysKt.copyOfRange(decode, 0, 12);
            byte[] copyOfRange2 = ArraysKt.copyOfRange(decode, 12, decode.length);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, getAesKey(), new GCMParameterSpec(128, copyOfRange));
            byte[] doFinal = cipher.doFinal(copyOfRange2);
            Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
            return new String(doFinal, Charsets.UTF_8);
        } catch (Exception unused) {
            return null;
        }
    }
}
