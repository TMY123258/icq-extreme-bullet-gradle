package cd;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes6.dex */
public class q5 {
    public static final String c = "default_secret_key";
    public Cipher a;
    public Cipher b;

    public q5() {
        this("default_secret_key");
    }

    public static String a(byte[] bArr) throws Exception {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (int i : bArr) {
            while (i < 0) {
                i += 256;
            }
            if (i < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Integer.toString(i, 16));
        }
        return stringBuffer.toString();
    }

    public static String b(String str, String str2) {
        if (!b7.r(str2) && !str2.startsWith("#")) {
            try {
                return new q5(str).c(str2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    public static byte[] f(String str) throws Exception {
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) Integer.parseInt(new String(bytes, i, 2), 16);
        }
        return bArr;
    }

    public String c(String str) throws Exception {
        return new String(d(f(str)));
    }

    public byte[] d(byte[] bArr) throws Exception {
        return this.b.doFinal(bArr);
    }

    public final Key e(byte[] bArr) throws Exception {
        byte[] bArr2 = new byte[8];
        for (int i = 0; i < bArr.length && i < 8; i++) {
            bArr2[i] = bArr[i];
        }
        return new SecretKeySpec(bArr2, "DES");
    }

    public q5(String str) {
        this.a = null;
        this.b = null;
        try {
            Key e = e(str.getBytes());
            Cipher cipher = Cipher.getInstance("DES");
            this.a = cipher;
            cipher.init(1, e);
            Cipher cipher2 = Cipher.getInstance("DES");
            this.b = cipher2;
            cipher2.init(2, e);
        } catch (Exception unused) {
        }
    }
}
