package cd;

import com.google.common.base.Ascii;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes6.dex */
public final class kk {
    public static final String a = "SHA256withECDSA";
    public static final String b = "3059301306072a8648ce3d020106082a8648ce3d030107034200046826288e4959a995cd50962cb9ddeb2b3177fc1d7b7890f636e11850aa62710d2ea172593f3c0c74ba0deae0abee06cf18e30d613a18a8140528486e197f3376";

    public static Cipher a(int i) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
        cipher.init(i, new SecretKeySpec("EPbL7Axw".getBytes(StandardCharsets.UTF_8), "DES"));
        return cipher;
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(Character.forDigit((b2 & 255) >>> 4, 16));
            sb.append(Character.forDigit(b2 & Ascii.SI, 16));
        }
        return sb.toString();
    }

    public static String c(String str, int i, int i2) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("scopeLabel");
        }
        try {
            return b(MessageDigest.getInstance("SHA-256").digest(String.format(Locale.US, "cloud-doh-txt-v2|%s|%04d-Q%d", str, Integer.valueOf(i), Integer.valueOf(i2)).getBytes(StandardCharsets.UTF_8))).substring(0, 16) + ".org";
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    public static Set<String> d(long j, String str, String... strArr) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("scopeLabel");
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(strArr));
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        Locale locale = Locale.US;
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, locale);
        gregorianCalendar.setTimeInMillis(j);
        gregorianCalendar.set(5, 1);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMMyy", locale);
        simpleDateFormat.setTimeZone(gregorianCalendar.getTimeZone());
        int[] iArr = {0, -1, 1};
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            Calendar calendar = (Calendar) gregorianCalendar.clone();
            calendar.add(2, i2);
            String lowerCase = simpleDateFormat.format(calendar.getTime()).toLowerCase(Locale.US);
            String c = c(str, calendar.get(1), (calendar.get(2) / 3) + 1);
            linkedHashSet.add(lowerCase + "_" + str + ".ustatuscheck.com");
            StringBuilder sb = new StringBuilder();
            sb.append(lowerCase);
            sb.append(".");
            sb.append(c);
            linkedHashSet.add(sb.toString());
        }
        return linkedHashSet;
    }

    public static byte[] e(String str) {
        if (str.isEmpty() || str.length() % 2 != 0) {
            throw new IllegalArgumentException("Invalid hex");
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            int digit = Character.digit(str.charAt(i2), 16);
            int digit2 = Character.digit(str.charAt(i2 + 1), 16);
            if (digit < 0 || digit2 < 0) {
                throw new IllegalArgumentException("Invalid hex");
            }
            bArr[i] = (byte) (digit2 | (digit << 4));
        }
        return bArr;
    }

    public static String f(String str) {
        try {
            return g(str, KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(e(b))));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String g(String str, PublicKey publicKey) {
        try {
            String[] split = str.trim().split("\\.", -1);
            if (split.length != 2) {
                return null;
            }
            Signature signature = Signature.getInstance("SHA256withECDSA");
            signature.initVerify(publicKey);
            signature.update(split[0].getBytes(StandardCharsets.UTF_8));
            if (signature.verify(e(split[1]))) {
                return new String(a(2).doFinal(e(split[0])), StandardCharsets.UTF_8);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
