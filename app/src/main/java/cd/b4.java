package cd;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes6.dex */
public class b4 {
    public static void a(Closeable... closeableArr) {
        if (a7.w(closeableArr)) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException unused) {
                }
            }
        }
    }
}
