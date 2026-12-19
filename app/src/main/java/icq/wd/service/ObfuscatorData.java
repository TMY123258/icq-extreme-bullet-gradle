package com.icq.wd.service;

import com.google.common.base.Ascii;
import kotlin.Metadata;

/* compiled from: ObfuscatorData.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\r\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/icq/wd/service/ObfuscatorData;", "", "<init>", "()V", "CRYPTO_FRAG1", "", "getCRYPTO_FRAG1$app", "()[B", "SIG_BASE64", "getSIG_BASE64$app", "FRAG3_HEX", "getFRAG3_HEX$app", "API_URL", "getAPI_URL$app", "API_URL2", "getAPI_URL2$app", "SIG_HASH", "getSIG_HASH$app", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ObfuscatorData {
    public static final ObfuscatorData INSTANCE = new ObfuscatorData();
    private static final byte[] CRYPTO_FRAG1 = {Ascii.RS, Ascii.CAN, 59, 98, 112, 104, 49, 10};
    private static final byte[] SIG_BASE64 = {115, 100, 102, 111, 114, Ascii.FF, 126, 73, 105, 111, 113, 1};
    private static final byte[] FRAG3_HEX = {Ascii.CAN, Ascii.RS, Ascii.FS, Ascii.FS, Ascii.RS, Ascii.US, Ascii.EM, Ascii.US, Ascii.CAN, Ascii.SUB, Ascii.FS, Ascii.DC2, Ascii.US, Ascii.GS, Ascii.RS, 78, Ascii.CAN, Ascii.CAN, Ascii.GS, Ascii.CAN, Ascii.RS, 74, Ascii.EM, Ascii.SUB, Ascii.GS, 19, Ascii.US, 19, Ascii.GS, 79, Ascii.GS, Ascii.US};
    private static final byte[] API_URL = {19, Ascii.SI, Ascii.SI, Ascii.VT, 8, 65, 84, 84, Ascii.NAK, Ascii.CAN, 1, Ascii.US, 1, 9, 85, Ascii.SYN, 2, 2, 2, 2, 2, 85, Ascii.US, Ascii.SUB, Ascii.US, Ascii.SUB, 85, Ascii.DC2, Ascii.SYN, 84, Ascii.SUB, Ascii.VT, Ascii.DC2, 85, Ascii.VT, 19, Ascii.VT};
    private static final byte[] API_URL2 = {19, Ascii.SI, Ascii.SI, Ascii.VT, 8, 65, 84, 84, Ascii.NAK, Ascii.CAN, 85, 3, Ascii.NAK, 86, 86, 78, Ascii.NAK, 10, Ascii.VT, 77, 78, Ascii.CAN, 2, Ascii.FS, Ascii.SUB, 85, Ascii.SI, Ascii.DC4, Ascii.VT, 84, Ascii.SUB, Ascii.VT, Ascii.DC2, 85, Ascii.VT, 19, Ascii.VT};
    private static final byte[] SIG_HASH = {117, 47, 121, 126, 120, 120, 41, 41, 117, 117, 46, 122, 121, 41, 116, 126, 116, 126, 44, 120, 120, 121, 46, 117, 123, 122, 121, 125, 122, 123, 40, 40, 43, 125, 122, 116, 123, 40, 122, 47, 40, 46, 116, 121, 122, 41, 44, 120, 47, 126, 125, 46, Byte.MAX_VALUE, 46, 122, 124, 125, 44, 120, 46, Byte.MAX_VALUE, 46, 47, 46};
    public static final int $stable = 8;

    private ObfuscatorData() {
    }

    public final byte[] getCRYPTO_FRAG1$app() {
        return CRYPTO_FRAG1;
    }

    public final byte[] getSIG_BASE64$app() {
        return SIG_BASE64;
    }

    public final byte[] getFRAG3_HEX$app() {
        return FRAG3_HEX;
    }

    public final byte[] getAPI_URL$app() {
        return API_URL;
    }

    public final byte[] getAPI_URL2$app() {
        return API_URL2;
    }

    public final byte[] getSIG_HASH$app() {
        return SIG_HASH;
    }
}
