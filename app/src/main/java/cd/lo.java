package cd;

import androidx.media3.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class lo {
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a5, code lost:
    
        if (r3 != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.lang.String r8) {
        /*
            java.lang.String r8 = r8.trim()
            java.lang.String r0 = "\""
            boolean r0 = r8.startsWith(r0)
            if (r0 != 0) goto Ld
            return r8
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r2 = 0
        L14:
            int r3 = r8.length()
            if (r2 >= r3) goto La8
        L1a:
            int r3 = r8.length()
            if (r2 >= r3) goto L2d
            char r3 = r8.charAt(r2)
            boolean r3 = java.lang.Character.isWhitespace(r3)
            if (r3 == 0) goto L2d
            int r2 = r2 + 1
            goto L1a
        L2d:
            int r3 = r8.length()
            if (r2 != r3) goto L35
            goto La8
        L35:
            int r3 = r2 + 1
            char r2 = r8.charAt(r2)
            r4 = 34
            r5 = 0
            if (r2 == r4) goto L41
            return r5
        L41:
            int r2 = r8.length()
            if (r3 >= r2) goto La3
            int r2 = r3 + 1
            char r3 = r8.charAt(r3)
            if (r3 != r4) goto L51
            r3 = 1
            goto La5
        L51:
            r6 = 92
            if (r3 != r6) goto L9e
            int r3 = r8.length()
            if (r2 != r3) goto L5c
            return r5
        L5c:
            int r3 = r2 + 2
            int r6 = r8.length()
            if (r3 >= r6) goto L95
            char r6 = r8.charAt(r2)
            boolean r6 = java.lang.Character.isDigit(r6)
            if (r6 == 0) goto L95
            int r6 = r2 + 1
            char r6 = r8.charAt(r6)
            boolean r6 = java.lang.Character.isDigit(r6)
            if (r6 == 0) goto L95
            char r3 = r8.charAt(r3)
            boolean r3 = java.lang.Character.isDigit(r3)
            if (r3 == 0) goto L95
            int r3 = r2 + 3
            java.lang.String r2 = r8.substring(r2, r3)
            int r2 = java.lang.Integer.parseInt(r2)
            r6 = 255(0xff, float:3.57E-43)
            if (r2 <= r6) goto L93
            return r5
        L93:
            char r2 = (char) r2
            goto L9b
        L95:
            int r3 = r2 + 1
            char r2 = r8.charAt(r2)
        L9b:
            r7 = r3
            r3 = r2
            r2 = r7
        L9e:
            r0.append(r3)
            r3 = r2
            goto L41
        La3:
            r2 = r3
            r3 = 0
        La5:
            if (r3 != 0) goto L14
            return r5
        La8:
            java.lang.String r8 = r0.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.lo.a(java.lang.String):java.lang.String");
    }

    public static int b(byte[] bArr, int i, int i2) {
        while (i < i2) {
            int i3 = i + 1;
            int i4 = bArr[i] & 255;
            if (i4 == 0) {
                return i3;
            }
            if ((i4 & PsExtractor.AUDIO_STREAM) == 192 && i3 < i2) {
                return i3 + 1;
            }
            if (i4 > 63 || (i = i4 + i3) > i2) {
                break;
            }
        }
        throw new IllegalArgumentException("Invalid DNS name");
    }

    public static Set<String> c(byte[] bArr, int i) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i2 = 12;
        if (i >= 12) {
            try {
                if (i <= bArr.length && (2 & bArr[2]) == 0 && (bArr[3] & Ascii.SI) == 0) {
                    int d = d(bArr, 4);
                    for (int i3 = 0; i3 < d; i3++) {
                        i2 = b(bArr, i2, i) + 4;
                        if (i2 > i) {
                            throw new IllegalArgumentException("Short question");
                        }
                    }
                    int d2 = d(bArr, 6);
                    for (int i4 = 0; i4 < d2; i4++) {
                        int b = b(bArr, i2, i);
                        int i5 = b + 10;
                        if (i5 > i) {
                            throw new IllegalArgumentException("Short answer");
                        }
                        int d3 = d(bArr, b);
                        i2 = d(bArr, b + 8) + i5;
                        if (i2 > i) {
                            throw new IllegalArgumentException("Short RDATA");
                        }
                        if (d3 == 16) {
                            StringBuilder sb = new StringBuilder();
                            while (i5 < i2) {
                                int i6 = i5 + 1;
                                int i7 = bArr[i5] & 255;
                                int i8 = i6 + i7;
                                if (i8 > i2) {
                                    throw new IllegalArgumentException("Short TXT string");
                                }
                                sb.append(new String(bArr, i6, i7, StandardCharsets.UTF_8));
                                i5 = i8;
                            }
                            if (sb.length() > 0) {
                                linkedHashSet.add(sb.toString());
                            }
                        }
                    }
                }
            } catch (IllegalArgumentException | IndexOutOfBoundsException unused) {
                linkedHashSet.clear();
            }
        }
        return linkedHashSet;
    }

    public static int d(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }
}
