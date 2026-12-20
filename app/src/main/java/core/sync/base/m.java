package com.core.sync.base;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.soloader.SoLoader;
import com.facebook.soloader.bj5;
import com.facebook.soloader.b;
import dalvik.system.BaseDexClassLoader;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.net.Socket;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import sgc.SgcSoLoader;
import sgc.StrDec;

/* compiled from: ispro.java */
/* loaded from: classes.dex */
public class m extends ContentProvider {
    private static final String H1 = "i;9?j8jlcbbb>mihchnkn?cjmckcjllbc9bjcklm";
    public static Context soCtx;
    private String SHA1 = d(StrDec.d("ᬎ᭝᭜᭛ᬉ᭚ᬋᬌᬌᬌᬏᬎ᭕ᬇᬀᬀᬔᬞᬛᬟᬝ\u1b4dᬒᬚᬒᬝᬖᬟᬑᬖᬕᬚᬤ\u1b7fᬧᬮᬠᬩᬭᬭ"));
    private String MD5 = d(StrDec.d("ᬆᬄ᭓ᬇᬆᬂᬋ᭔᭙᭙᭝ᬈᬏᬏᬋᬏᭁᭀᬕᬕᭀᭆᬗᬛᬟᬝ\u1b4cᭈᬟᭋᬘᬞ"));

    public static byte[] aesGcmDecrypt(byte[] bArr) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance(StrDec.d("ᬛᬁᬋ᭦\u1b7e᭸᭸")).digest(hexToBytes(deobf(H1))), StrDec.d("ᬍᬈᬝ"));
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, Arrays.copyOfRange(bArr, 0, 12));
        Cipher cipher = Cipher.getInstance(StrDec.d("ᬟᬚᬏ᭲ᬝᬘᬕ᭶ᬘᬸᬄ᬴ᬶᬷᬹᬿᬩ"));
        cipher.init(2, secretKeySpec, gCMParameterSpec);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    private static String bytesToHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format(StrDec.d("᭮᭺᭻ᬰ"), Integer.valueOf(b & 255)));
        }
        return sb.toString();
    }

    public static void checkDebugger() {
        try {
            if (Debug.isDebuggerConnected()) {
                System.exit(1);
            }
        } catch (Exception unused) {
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(StrDec.d("᭱ᬯᬮᬲᬹ᭴ᬫᬼᬺᬱ᭻ᬦᬦᬲᬤᬤᬽ")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (readLine.startsWith(StrDec.d("ᬑᬶᬦᬥᬤᬲᬓᬫᬩ᭶"))) {
                    if (!readLine.split(StrDec.d("᭴"))[1].trim().equals(StrDec.d("\u1b7e"))) {
                        bufferedReader.close();
                        System.exit(1);
                    }
                }
            }
            bufferedReader.close();
        } catch (Exception unused2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0088, code lost:
    
        if (r0.contains(sgc.StrDec.d("ᬻᬩᬥᬩᬥᬹ")) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0033, code lost:
    
        if (r0.contains(sgc.StrDec.d("ᬂᬷᬵᬨᬢᬨᬱᬭᬨᬋᬄᬌ")) == false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d A[Catch: Throwable -> 0x008a, TryCatch #0 {Throwable -> 0x008a, blocks: (B:21:0x006e, B:23:0x007d), top: B:20:0x006e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean checkEmulator() {
        return false;
    }

    public static void checkHooks() {
        String readLine;
        try {
            Class.forName(StrDec.d("ᬈᬈᭀᬝᬇᬋᬜᭅᬅᬋᬂᬕᬏᬈᬆ\u1b4dᬄᬍᬑᬌᬝᬝ᭔ᬣᬄᬚᬅᬒᬔᬳᬀᬚᬨᬪᬫ"));
            System.exit(1);
        } catch (ClassNotFoundException unused) {
        }
        try {
            Class.forName(StrDec.d("ᬏᬏᭇᬚᬀᬌᬛᭂᬂᬌᬅᬒᬈᬏᬁᭊᬃᬊᬖᬋᬚᬚ᭓ᬤᬃᬝᬂᬕᬓᬾᬐᬘᬻᬯᬻᬻ"));
            System.exit(1);
        } catch (ClassNotFoundException unused2) {
        }
        try {
            Class.forName(StrDec.d("ᬆᬁᭃᬋᬂᬞᬁᬝᬅᭈᬉᬗᬓᬍᬒᬅᬛ᭐ᬑᬏᬋᬞ᭗ᬛᬘᬄᬐ᭚ᬾᬓᬘᬞ"));
            System.exit(1);
        } catch (ClassNotFoundException unused3) {
        }
        try {
            Class.forName(StrDec.d("ᬻᬶᬷ᭵ᬯᬼᬫᬭᬹᬺ᭼ᬠᬡᬷᬥᬣᬺᬨᬾᬮ᭢ᬀᬝ"));
            System.exit(1);
        } catch (ClassNotFoundException unused4) {
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(StrDec.d("᭯ᬱᬰᬬᬧ᭪ᬵᬢᬤᬯ᭥ᬦᬭᬽᬽ")));
            do {
                readLine = bufferedReader.readLine();
                if (readLine != null) {
                    if (readLine.contains(StrDec.d("ᬬᬹᬡᬭᬯ"))) {
                        break;
                    }
                } else {
                    break;
                }
            } while (!readLine.contains(StrDec.d("ᬮᬩᬯᬭᬨᬸ")));
            bufferedReader.close();
            System.exit(1);
            bufferedReader.close();
        } catch (Exception unused5) {
        }
        try {
            new Socket(StrDec.d("᭷᭵᭳᭫᭲᭭᭰᭯\u1b7f"), 27042).close();
            System.exit(1);
        } catch (Exception unused6) {
        }
    }

    private static String computeMD5(byte[] bArr) {
        try {
            return bytesToHex(MessageDigest.getInstance(StrDec.d("ᬁᬉ᭻")).digest(bArr));
        } catch (Exception e) {
            return null;
        }
    }

    private static String computeSHA1(byte[] bArr) {
        try {
            return bytesToHex(MessageDigest.getInstance(StrDec.d("ᬙᬃᬉ᭤\u1b7f")).digest(bArr));
        } catch (Exception e) {
            return null;
        }
    }

    private static String d(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append((char) (str.charAt(i) ^ 'Z'));
        }
        return sb.toString();
    }

    public static String deobf(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append((char) (str.charAt(i) ^ 'Z'));
        }
        return sb.toString();
    }

    private static byte[] extractCertFromApk(String str) {
        RandomAccessFile randomAccessFile;
        long findApkSigBlockMagic;
        int i;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(str, StrDec.d("ᬼ"));
            } catch (Exception e) {
            }
            try {
                findApkSigBlockMagic = findApkSigBlockMagic(randomAccessFile);
            } catch (Exception e2) {
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                return null;
            } catch (Throwable th) {
                th = th;
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (Exception e3) {
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            randomAccessFile = null;
        } catch (Throwable th2) {
            Object th = null;
            th = th2;
        }
        if (findApkSigBlockMagic < 0) {
            try {
                randomAccessFile.close();
            } catch (Exception e5) {
            }
            return null;
        }
        long j = findApkSigBlockMagic - 8;
        randomAccessFile.seek(j);
        long readUint64LE = readUint64LE(randomAccessFile);
        if (readUint64LE <= 0 || readUint64LE > 10485760) {
            try {
                randomAccessFile.close();
            } catch (Exception e6) {
            }
            return null;
        }
        long j2 = j - readUint64LE;
        if (j2 < 0) {
            try {
                randomAccessFile.close();
            } catch (Exception e7) {
            }
            return null;
        }
        randomAccessFile.seek(j2);
        int i2 = (int) readUint64LE;
        byte[] bArr = new byte[i2];
        randomAccessFile.readFully(bArr);
        int i3 = 0;
        while (i3 < i2 - 12) {
            int i4 = i3 + 1;
            int i5 = (bArr[i3] & 255) | ((bArr[i4] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16) | ((bArr[i3 + 3] & 255) << 24);
            if ((i5 == 1896449818 || i5 == -262969152) && (i = (bArr[i3 + 4] & 255) | ((bArr[i3 + 5] & 255) << 8) | ((bArr[i3 + 6] & 255) << 16) | ((bArr[i3 + 7] & 255) << 24)) > 0 && i < readUint64LE) {
                int i6 = i3 + 8;
                if (i6 + i <= i2) {
                    byte[] bArr2 = new byte[i];
                    System.arraycopy(bArr, i6, bArr2, 0, i);
                    byte[] extractCertFromProto = extractCertFromProto(bArr2);
                    if (extractCertFromProto != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception e8) {
                        }
                        return extractCertFromProto;
                    }
                } else {
                    continue;
                }
            }
            i3 = i4;
        }
        randomAccessFile.close();
        return null;
    }

    private static byte[] extractCertFromProto(byte[] bArr) {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(StrDec.d("ᬒ᭥\u1b7d᭹᭷"));
            int i = 0;
            while (true) {
                int i2 = 4;
                if (i >= bArr.length - 4) {
                    return null;
                }
                if (bArr[i] == 48) {
                    int i3 = bArr[i + 1];
                    if ((i3 & 255) >= 128) {
                        int i4 = i3 & 255;
                        if (i4 == 130) {
                            i4 = ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
                        } else if (i4 == 131) {
                            i4 = ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 8) | (bArr[i + 4] & 255);
                            i2 = 5;
                        } else if (i4 == 129) {
                            i4 = bArr[i + 2] & 255;
                            i2 = 3;
                        } else {
                            i2 = 2;
                        }
                        int i5 = i2 + i4;
                        int i6 = i + i5;
                        if (i6 <= bArr.length && i4 > 100) {
                            byte[] bArr2 = new byte[i5];
                            System.arraycopy(bArr, i, bArr2, 0, i5);
                            try {
                                certificateFactory.generateCertificate(new ByteArrayInputStream(bArr2));
                                return bArr2;
                            } catch (Exception e) {
                            }
                        }
                        i = i6;
                    }
                }
                i++;
            }
        } catch (Exception e2) {
            return null;
        }
    }

    private static long findApkSigBlockMagic(RandomAccessFile randomAccessFile) throws Exception {
        byte[] bytes = StrDec.d("ᬞᬎᬖ᭼ᬈᬳᬾ᭸ᬕᬺᬺᬷᬸ᭲᭥᭢").getBytes(StrDec.d("ᬟᬟᬎ᭤᭶"));
        long length = randomAccessFile.length();
        long max = Math.max(0L, length - PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH);
        int i = (int) (length - max);
        randomAccessFile.seek(max);
        byte[] bArr = new byte[i];
        randomAccessFile.readFully(bArr);
        for (int length2 = i - bytes.length; length2 >= 0; length2--) {
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= bytes.length) {
                    z = true;
                    break;
                }
                if (bArr[length2 + i2] != bytes[i2]) {
                    break;
                }
                i2++;
            }
            if (z) {
                return max + length2;
            }
        }
        return -1L;
    }

    public static byte[] hexToBytes(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (Character.digit(str.charAt(i2 + 1), 16) | (Character.digit(str.charAt(i2), 16) << 4));
        }
        return bArr;
    }

    public static byte[] readAll(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (read < 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    private static long readUint64LE(RandomAccessFile randomAccessFile) throws Exception {
        randomAccessFile.readFully(new byte[8]);
        byte[] r1 = null;
        return ((r1[7] & 255) << 56) | (r1[0] & 255) | ((r1[1] & 255) << 8) | ((r1[2] & 255) << 16) | ((r1[3] & 255) << 24) | ((r1[4] & 255) << 32) | ((r1[5] & 255) << 40) | ((r1[6] & 255) << 48);
    }

    public static void soInit(Context context) {
        String str;
        Object newInstance;
        try {
            SgcSoLoader.ctx = context;
            if (context != null) {
                File file = new File(context.getCodeCacheDir(), wz(new byte[]{-15, -27, -31, -35, -15, -19}));
                file.mkdirs();
                String[] strArr = Build.VERSION.SDK_INT >= 21 ? Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI};
                try {
                    Object primaryCpuAbi = null;
                    str = context.getApplicationInfo().primaryCpuAbi;
                } catch (Throwable unused) {
                    str = null;
                }
                if (str != null && !strArr[0].equals(str)) {
                    int length = strArr.length;
                    String[] strArr2 = new String[length + 1];
                    strArr2[0] = str;
                    System.arraycopy(strArr, 0, strArr2, 1, length);
                    strArr = strArr2;
                }
                AssetManager assets = context.getAssets();
                for (String str2 : strArr) {
                    try {
                        InputStream open = assets.open(wz(new byte[]{-15, -27, -31, -35, -15, -19, -83}) + str2 + wz(new byte[]{-83, -18, -21, -32, -64, -9, -27, -18, -5, -84, -15, -19, -84, -15, -27, -31}));
                        byte[] readAll = readAll(open);
                        open.close();
                        byte[] aesGcmDecrypt = aesGcmDecrypt(readAll);
                        File file2 = new File(file, wz(new byte[]{-18, -21, -32, -64, -9, -27, -18, -5, -84, -15, -19}));
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        fileOutputStream.write(aesGcmDecrypt);
                        fileOutputStream.close();
                        System.load(file2.getAbsolutePath());
                        break;
                    } catch (Throwable unused2) {
                    }
                }
                AssetManager assets2 = context.getAssets();
                for (String str3 : strArr) {
                    try {
                        InputStream open2 = assets2.open(wz(new byte[]{-15, -27, -31, -35, -15, -19, -83}) + str3 + wz(new byte[]{-83, -18, -21, -32, -18, -19, -31, -47, -58, -55, -75, -84, -15, -19, -84, -15, -27, -31}));
                        byte[] readAll2 = readAll(open2);
                        open2.close();
                        byte[] aesGcmDecrypt2 = aesGcmDecrypt(readAll2);
                        File file3 = new File(file, wz(new byte[]{-18, -21, -32, -18, -19, -31, -47, -58, -55, -75, -84, -15, -19}));
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                        fileOutputStream2.write(aesGcmDecrypt2);
                        fileOutputStream2.close();
                        System.load(file3.getAbsolutePath());
                        break;
                    } catch (Throwable unused3) {
                    }
                }
                try {
                    bj5[] bj5VarArr = SoLoader.d;
                    int length2 = bj5VarArr.length;
                    bj5[] bj5VarArr2 = new bj5[length2 + 1];
                    bj5VarArr2[0] = new b(file, 0);
                    for (int i = 0; i < length2; i++) {
                        bj5VarArr2[i + 1] = bj5VarArr[i];
                    }
                    SoLoader.d = bj5VarArr2;
                } catch (Throwable unused4) {
                }
                try {
                    ClassLoader classLoader = context.getClassLoader();
                    Field declaredField = BaseDexClassLoader.class.getDeclaredField(StrDec.d("ᬷᬧᬱᬬᬏᬫᬲ᬴"));
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(classLoader);
                    Field declaredField2 = obj.getClass().getDeclaredField(StrDec.d("ᬸᬶᬠᬼᬤᬶᬜᬸᬼᬭᬽᬯᬣᬋᬹᬭᬮᬂᬨᬠᬯᬦᬮᬵᬽ"));
                    declaredField2.setAccessible(true);
                    Object obj2 = declaredField2.get(obj);
                    Class<?> componentType = obj2.getClass().getComponentType();
                    Object[] objArr = (Object[]) Array.newInstance(componentType, Array.getLength(obj2) + 1);
                    try {
                        Constructor<?> declaredConstructor = componentType.getDeclaredConstructor(File.class);
                        declaredConstructor.setAccessible(true);
                        newInstance = declaredConstructor.newInstance(file);
                    } catch (Throwable unused5) {
                        Constructor<?> declaredConstructor2 = componentType.getDeclaredConstructor(File.class, Boolean.TYPE);
                        declaredConstructor2.setAccessible(true);
                        newInstance = declaredConstructor2.newInstance(file, Boolean.FALSE);
                    }
                    objArr[0] = newInstance;
                    int length3 = Array.getLength(obj2);
                    for (int i2 = 0; i2 < length3; i2++) {
                        objArr[i2 + 1] = Array.get(obj2, i2);
                    }
                    Field declaredField3 = obj.getClass().getDeclaredField(StrDec.d("ᬸᬶᬠᬼᬤᬶᬜᬸᬼᬭᬽᬯᬣᬋᬹᬭᬮᬂᬨᬠᬯᬦᬮᬵᬽ"));
                    declaredField3.setAccessible(true);
                    declaredField3.set(obj, objArr);
                } catch (Throwable unused6) {
                }
                System.load(new File(file, StrDec.d("ᬨᬬᬤᬆᬦᬮᬺ᭢ᬾᬡ")).getAbsolutePath());
                System.load(new File(file, StrDec.d("ᬮᬪᬢᬭᬩᬤᬗᬁᬁ᭼᭦ᬺᬡ")).getAbsolutePath());
            }
        } catch (Throwable unused7) {
        }
    }

    public static void vz() {
        Context context = soCtx;
        if (context != null) {
            AssetManager assets = context.getAssets();
            String[] strArr = Build.VERSION.SDK_INT >= 21 ? Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI};
            String wz = wz(new byte[]{-15, -27, -31, -35, -15, -19, -83});
            for (String str : new String[]{wz(new byte[]{-83, -18, -21, -32, -64, -9, -27, -18, -5, -84, -15, -19, -84, -15, -27, -31}), wz(new byte[]{-83, -18, -21, -32, -18, -19, -31, -47, -58, -55, -75, -84, -15, -19, -84, -15, -27, -31})}) {
                boolean z = false;
                for (String str2 : strArr) {
                    try {
                        assets.open(wz + str2 + str).close();
                        z = true;
                        break;
                    } catch (Throwable unused) {
                    }
                }
                if (!z) {
                    Process.killProcess(Process.myPid());
                    throw null;
                }
            }
        }
    }

    public static String wz(byte[] bArr) {
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (bArr[i] ^ 130);
        }
        return new String(bArr);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
