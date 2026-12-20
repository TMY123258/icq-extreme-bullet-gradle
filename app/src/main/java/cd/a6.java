package cd;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes6.dex */
public class a6 {
    public static int a = 5;

    public static void b(final String str, final String str2, final int i, final e3<File> e3Var) {
        if (i > a) {
            e3Var.b(new RuntimeException("download error."));
        } else {
            pj.g(new lj() { // from class: cd.z5
                @Override // cd.lj
                public final void a(e3 e3Var2) {
                    a6.c(str, str2, i, e3Var, e3Var2);
                }
            }).e(e3Var).f();
        }
    }

    public static /* synthetic */ void c(String str, String str2, int i, e3 e3Var, e3 e3Var2) {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            InputStream inputStream2 = ((HttpURLConnection) new URL(str).openConnection()).getInputStream();
            try {
                fileOutputStream = new FileOutputStream(str2);
                try {
                    byte[] bArr = new byte[5120];
                    while (true) {
                        int read = inputStream2.read(bArr);
                        if (read == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, read);
                        }
                    }
                    File file = new File(str2);
                    if (!file.exists()) {
                        throw new RuntimeException("download file not found");
                    }
                    e3Var2.c(file);
                    b4.a(inputStream2, fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStream2;
                    try {
                        th.printStackTrace();
                        ap.f(str2);
                        b(str, str2, i + 1, e3Var);
                        b4.a(inputStream, fileOutputStream);
                    } catch (Throwable th2) {
                        b4.a(inputStream, fileOutputStream);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }
}
