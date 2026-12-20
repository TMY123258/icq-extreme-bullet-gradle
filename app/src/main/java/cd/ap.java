package cd;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* loaded from: classes6.dex */
public class ap {
    public static final long a = 31457280;

    public static File a(File file, String str) {
        if (file == null || a7.r(str)) {
            return null;
        }
        return b(file.getAbsolutePath(), str);
    }

    public static File b(String str, String str2) {
        if (a7.r(str) || a7.r(str2)) {
            return null;
        }
        return new File(str, str2);
    }

    public static void c(File file, File file2) {
        FileChannel fileChannel;
        FileChannel fileChannel2 = null;
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                fileChannel2 = new FileOutputStream(file2).getChannel();
                fileChannel2.transferFrom(channel, 0L, channel.size());
                b4.a(channel, fileChannel2);
            } catch (Exception e) {
                e = e;
                FileChannel fileChannel3 = fileChannel2;
                fileChannel2 = channel;
                fileChannel = fileChannel3;
                try {
                    e.printStackTrace();
                    b4.a(fileChannel2, fileChannel);
                } catch (Throwable th) {
                    th = th;
                    b4.a(fileChannel2, fileChannel);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                FileChannel fileChannel4 = fileChannel2;
                fileChannel2 = channel;
                fileChannel = fileChannel4;
                b4.a(fileChannel2, fileChannel);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileChannel = null;
        } catch (Throwable th3) {
            th = th3;
            fileChannel = null;
        }
    }

    public static void d(InputStream inputStream, File file) {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[5120];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    b4.a(inputStream, fileOutputStream);
                    return;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            b4.a(inputStream, fileOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            b4.a(inputStream, fileOutputStream2);
            throw th;
        }
    }

    public static void e(File file) {
        if (file != null && file.exists()) {
            if (file.isFile()) {
                file.delete();
            } else {
                File[] listFiles = file.listFiles();
                if (a7.h0(listFiles)) {
                    for (File file2 : listFiles) {
                        e(file2);
                    }
                }
            }
            file.delete();
        }
    }

    public static void f(String str) {
        if (a7.r(str)) {
            return;
        }
        e(new File(str));
    }

    public static boolean g(File file, long j) {
        return j == 0 ? file.length() > a : file.length() > j;
    }

    public static void h(File file) {
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public static String i(Context context, String str) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = context.getAssets().open(str);
                byte[] bArr = new byte[inputStream.available()];
                inputStream.read(bArr);
                String str2 = new String(bArr);
                b4.a(inputStream);
                return str2;
            } catch (IOException unused) {
                throw new NullPointerException();
            }
        } catch (Throwable th) {
            b4.a(inputStream);
            throw th;
        }
    }
}
