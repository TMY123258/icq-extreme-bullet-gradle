package cd;

import java.nio.charset.StandardCharsets;

/* loaded from: classes6.dex */
public final class km implements g9 {
    public static byte[] d(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            if (i2 >= length2) {
                i2 = 0;
            }
            bArr[i] = (byte) (bArr[i] ^ bArr2[i2]);
            i++;
            i2++;
        }
        return bArr;
    }

    @Override // cd.g9
    public boolean a(String str) {
        return true;
    }

    @Override // cd.g9
    public byte[] b(String str, byte[] bArr) {
        return d(str.getBytes(StandardCharsets.UTF_8), bArr);
    }

    @Override // cd.g9
    public String c(byte[] bArr, byte[] bArr2) {
        return new String(d(bArr, bArr2), StandardCharsets.UTF_8);
    }
}
