package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: ObfuscatorTransform.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/icq/wd/service/ObfuscatorTransform;", "", "<init>", "()V", "xorDecode", "", "data", "", "key", "", "xorDecode$app", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ObfuscatorTransform {
    public static final int $stable = 0;
    public static final ObfuscatorTransform INSTANCE = new ObfuscatorTransform();

    private ObfuscatorTransform() {
    }

    public final String xorDecode$app(byte[] data, byte key) {
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] bArr = new byte[data.length];
        int length = data.length;
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (data[i] ^ key);
        }
        return new String(bArr, Charsets.UTF_8);
    }
}
