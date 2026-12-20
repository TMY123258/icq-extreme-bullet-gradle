package com.icq.wd.service;

import kotlin.Metadata;

/* compiled from: Obfuscator.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/icq/wd/service/Obfuscator;", "", "<init>", "()V", "KEY_CRYPTO", "", "KEY_SIGNATURE", "KEY_URL", "KEY_FRAG3", "KEY_SIG_HASH", "decodeCryptoFrag1", "", "decodeSigBase64", "decodeFrag3Hex", "decodeApiUrl", "decodeApiUrl2", "decodeSigHashExpected", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Obfuscator {
    public static final int $stable = 0;
    public static final Obfuscator INSTANCE = new Obfuscator();
    private static final byte KEY_CRYPTO = 90;
    private static final byte KEY_FRAG3 = 43;
    private static final byte KEY_SIGNATURE = 60;
    private static final byte KEY_SIG_HASH = 77;
    private static final byte KEY_URL = 123;

    private Obfuscator() {
    }

    public final String decodeCryptoFrag1() {
        return ObfuscatorTransform.INSTANCE.xorDecode$app(ObfuscatorData.INSTANCE.getCRYPTO_FRAG1$app(), KEY_CRYPTO);
    }

    public final String decodeSigBase64() {
        return ObfuscatorTransform.INSTANCE.xorDecode$app(ObfuscatorData.INSTANCE.getSIG_BASE64$app(), KEY_SIGNATURE);
    }

    public final String decodeFrag3Hex() {
        return ObfuscatorTransform.INSTANCE.xorDecode$app(ObfuscatorData.INSTANCE.getFRAG3_HEX$app(), KEY_FRAG3);
    }

    public final String decodeApiUrl() {
        return ObfuscatorTransform.INSTANCE.xorDecode$app(ObfuscatorData.INSTANCE.getAPI_URL$app(), KEY_URL);
    }

    public final String decodeApiUrl2() {
        return ObfuscatorTransform.INSTANCE.xorDecode$app(ObfuscatorData.INSTANCE.getAPI_URL2$app(), KEY_URL);
    }

    public final String decodeSigHashExpected() {
        return ObfuscatorTransform.INSTANCE.xorDecode$app(ObfuscatorData.INSTANCE.getSIG_HASH$app(), KEY_SIG_HASH);
    }
}
