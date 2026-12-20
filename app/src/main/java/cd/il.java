package cd;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import cd.il;
// import cd.zl;
import com.google.common.base.Ascii;
import com.google.common.net.HttpHeaders;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.security.Key;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class il {
    public static final String q = "SpeedTest";
    public static final il r = new il();
    public static final String s = "EPbL7Axw";
    public static final String t = "EPbL7Axw";
    public static final String u = "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEaCYojklZqZXNUJYsud3rKzF3/B17eJD2NuEYUKpicQ0uoXJZPzwMdLoN6uCr7gbPGOMNYToYqBQFKEhuGX8zdg==";
    public static final String v = "SHA256withECDSA";
    public static final long w = 15000;
    public static final String x = "signed_txt_records";
    public static final String y = "/test";
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String eF;
    public final String[] fF;
    public SharedPreferences g;
    public f h;
    public final ExecutorService i;
    public final AtomicBoolean j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public final AtomicBoolean m;
    public volatile long n;
    public Context o;
    public volatile d p;

    public class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            il.this.m0("network-available");
        }
    }

    public static class b {
        public String[] a;
        public String[] b;
        public String[] c;
        public String[] d;

        public String[] a() {
            return this.a;
        }

        public String[] b() {
            return this.d;
        }

        public String[] c() {
            return this.b;
        }

        public String[] d() {
            return this.c;
        }

        public void e(String[] strArr) {
            this.a = strArr;
        }

        public void f(String[] strArr) {
            this.d = strArr;
        }

        public void g(String[] strArr) {
            this.b = strArr;
        }

        public void h(String[] strArr) {
            this.c = strArr;
        }

        public String toString() {
            return "AntiConfig{cfHost=" + Arrays.toString(this.a) + ", directHost=" + Arrays.toString(this.b) + ", dnsHost=" + Arrays.toString(this.c) + ", cfIps=" + Arrays.toString(this.d) + '}';
        }
    }

    public class c {
        public static final String d = "microsoft.com";
        public Cipher a;
        public Cipher b;

        public c(il ilVar) {
            this(d);
        }

        public String a(byte[] bArr) throws Exception {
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

        public String b(String str) {
            try {
                return new String(c(e(str)));
            } catch (Exception unused) {
                return null;
            }
        }

        public byte[] c(byte[] bArr) throws Exception {
            return this.b.doFinal(bArr);
        }

        public final Key d(byte[] bArr) throws Exception {
            byte[] bArr2 = new byte[8];
            for (int i = 0; i < bArr.length && i < 8; i++) {
                bArr2[i] = bArr[i];
            }
            return new SecretKeySpec(bArr2, "DES");
        }

        public byte[] e(String str) throws Exception {
            byte[] bytes = str.getBytes();
            int length = bytes.length;
            byte[] bArr = new byte[length / 2];
            for (int i = 0; i < length; i += 2) {
                bArr[i / 2] = (byte) Integer.parseInt(new String(bytes, i, 2), 16);
            }
            return bArr;
        }

        public c(String str) {
            this.a = null;
            this.b = null;
            try {
                Key d2 = d(str.getBytes());
                Cipher cipher = Cipher.getInstance("DES");
                this.a = cipher;
                cipher.init(1, d2);
                Cipher cipher2 = Cipher.getInstance("DES");
                this.b = cipher2;
                cipher2.init(2, d2);
            } catch (Exception unused) {
            }
        }
    }

    public static final class d {
        public final zl a;
        public final long b = System.currentTimeMillis();
        public final Set<String> c = new LinkedHashSet();
        public final Set<String> d = new LinkedHashSet();
        public final Set<String> e = new LinkedHashSet();
        public final Set<String> f = new LinkedHashSet();
        public final Set<String> g = new LinkedHashSet();
        public final Set<String> h = new LinkedHashSet();
        public final Set<String> i = new LinkedHashSet();
        public final CountDownLatch j = new CountDownLatch(1);
        public final CountDownLatch k = new CountDownLatch(1);
        public final CountDownLatch l = new CountDownLatch(1);
        public String m = il.y;
        public boolean n;

        public d(zl zlVar) {
            this.a = zlVar;
        }
    }

    public static class e {
        public static final String[][] a = {new String[]{"https://120.53.53.53/resolve", "?name=%s&type=16"}, new String[]{"https://1.12.12.12/resolve", "?name=%s&type=16"}, new String[]{"https://223.5.5.5/resolve", "?name=%s&type=16"}, new String[]{"https://1.1.1.1/dns-query", "?name=%s&type=TXT"}, new String[]{"https://8.8.8.8/resolve", "?name=%s&type=16"}};

        public static /* synthetic */ void b(String[] strArr, String str, dn dnVar, dn dnVar2) {
            long currentTimeMillis = System.currentTimeMillis();
            String f = f(strArr[0]);
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(strArr[0] + String.format(strArr[1], str)).openConnection();
                ja.b(httpURLConnection);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(3000);
                httpURLConnection.setReadTimeout(3000);
                httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, "application/dns-json");
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    if (responseCode == 200) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            } else {
                                sb.append(readLine);
                            }
                        }
                        bufferedReader.close();
                        String sb2 = sb.toString();
                        if (c(sb2) == 3) {
                            dnVar.a(currentTimeMillis2 + "ms " + f + " → NXDOMAIN");
                            return;
                        }
                        Set<String> d = d(sb2);
                        dnVar.a(currentTimeMillis2 + "ms " + f + " → TXT记录数=" + d.size());
                        Iterator<String> it = d.iterator();
                        while (it.hasNext()) {
                            dnVar2.a(it.next());
                        }
                    } else {
                        dnVar.a((System.currentTimeMillis() - currentTimeMillis) + "ms " + f + " → HTTP " + responseCode);
                    }
                    httpURLConnection.disconnect();
                } finally {
                    httpURLConnection.disconnect();
                }
            } catch (Throwable th) {
                dnVar.a((System.currentTimeMillis() - currentTimeMillis) + "ms " + f + " → ERR " + th.getMessage());
            }
        }

        public static int c(String str) {
            try {
                return new JSONObject(str).optInt("Status", -1);
            } catch (Throwable unused) {
                return -1;
            }
        }

        public static Set<String> d(String str) {
            JSONArray optJSONArray;
            String a2;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            try {
                optJSONArray = new JSONObject(str).optJSONArray("Answer");
            } catch (Exception unused) {
            }
            if (optJSONArray == null) {
                return linkedHashSet;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject jSONObject = optJSONArray.getJSONObject(i);
                if (jSONObject.optInt(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY) == 16 && (a2 = lo.a(jSONObject.optString("data", ""))) != null && !a2.isEmpty()) {
                    linkedHashSet.add(a2);
                }
            }
            return linkedHashSet;
        }

        public static void e(final String str, Executor executor, final dn dnVar, final dn dnVar2) {
            for (final String[] strArr : a) {
                executor.execute(new Runnable() { // from class: cd.jl
                    @Override // java.lang.Runnable
                    public final void run() {
                        e.b(strArr, str, dnVar, dnVar2);
                    }
                });
            }
        }

        public static String f(String str) {
            return str.contains("120.53") ? "腾讯" : str.contains("1.12") ? "腾讯2" : str.contains("223.5") ? "阿里" : str.contains("1.1.1.1") ? "CF" : str.contains("8.8.8.8") ? "Google" : str;
        }
    }

    public static class f {
        public static final String g = "speed_test_logs";
        public static final String h = "speedtest_";
        public static final String i = ".log";
        public static final long j = 5242880;
        public static final int k = 5;
        public final boolean a = false;
        public Context b;
        public File c;
        public ExecutorService d;
        public SimpleDateFormat e;
        public SimpleDateFormat f;

        public f(Context context) {
        }

        public static /* synthetic */ boolean p(File file, String str) {
            return str.startsWith(h) && str.endsWith(i);
        }

        public static /* synthetic */ int q(File file, File file2) {
            return Long.compare(file.lastModified(), file2.lastModified());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r() {
            File[] m = m();
            if (m != null) {
                for (File file : m) {
                    file.delete();
                }
            }
        }

        public static /* synthetic */ boolean s(File file, String str) {
            return str.startsWith(h) && str.endsWith(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(String str, String str2, String str3) {
            try {
                File k2 = k();
                String format = String.format("[%s] %s/%s: %s%n", this.e.format(new Date()), str, str2, str3);
                FileWriter fileWriter = new FileWriter(k2, true);
                try {
                    fileWriter.write(format);
                    fileWriter.flush();
                    fileWriter.close();
                } finally {
                }
            } catch (IOException unused) {
            }
        }

        public final void f() {
            File[] listFiles = this.c.listFiles(new FilenameFilter() { // from class: cd.ml
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    boolean p;
                    p = f.p(file, str);
                    return p;
                }
            });
            if (listFiles == null || listFiles.length <= 5) {
                return;
            }
            Arrays.sort(listFiles, new Comparator() { // from class: cd.nl
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int q;
                    q = f.q((File) obj, (File) obj2);
                    return q;
                }
            });
            for (int i2 = 0; i2 < listFiles.length - 5; i2++) {
                listFiles[i2].delete();
            }
        }

        public void g() {
            ExecutorService executorService = this.d;
            if (executorService == null || executorService.isShutdown()) {
                return;
            }
            this.d.execute(null);
        }

        public void h(String str, String str2) {
            if (this.a) {
                w("DEBUG", str, str2);
            }
        }

        public void i(String str, String str2) {
            if (this.a) {
                w("ERROR", str, str2);
            }
        }

        public void j(String str, String str2, Throwable th) {
            if (this.a) {
                w("ERROR", str, str2 + "\n" + Log.getStackTraceString(th));
            }
        }

        public final File k() {
            File file = new File(this.c, h + this.f.format(new Date()) + i);
            if (!file.exists() || file.length() <= 5242880) {
                return file;
            }
            return new File(this.c, h + this.f.format(new Date()) + "_" + new SimpleDateFormat("HHmmss", Locale.getDefault()).format(new Date()) + i);
        }

        public File l() {
            return this.c;
        }

        public File[] m() {
            return this.c.listFiles(new FilenameFilter() { // from class: cd.kl
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    boolean s;
                    s = f.s(file, str);
                    return s;
                }
            });
        }

        public void n(String str, String str2) {
            if (this.a) {
                w("INFO", str, str2);
            }
        }

        public final void o() {
            File file = new File(this.b.getFilesDir(), g);
            this.c = file;
            if (!file.exists()) {
                this.c.mkdirs();
            }
            f();
        }

        public void u() {
            ExecutorService executorService = this.d;
            if (executorService == null || executorService.isShutdown()) {
                return;
            }
            this.d.shutdown();
        }

        public void v(String str, String str2) {
            if (this.a) {
                w("WARN", str, str2);
            }
        }

        public final void w(final String str, final String str2, final String str3) {
            ExecutorService executorService;
            if (!this.a || (executorService = this.d) == null || executorService.isShutdown()) {
                return;
            }
            this.d.execute(null);
        }
    }

    public static class g {
        public static final int a = 5000;
        public static final int b = 5000;

        public static String a(String str) {
            Throwable th;
            HttpURLConnection httpURLConnection;
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    ja.b(httpURLConnection);
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(5000);
                    httpURLConnection.setRequestProperty(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Android; Mobile)");
                    if (httpURLConnection.getResponseCode() != 200) {
                        httpURLConnection.disconnect();
                        return null;
                    }
                    String b2 = b(httpURLConnection.getInputStream());
                    httpURLConnection.disconnect();
                    return b2;
                } catch (Exception unused) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                httpURLConnection = null;
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection = null;
            }
        }

        public static String b(InputStream inputStream) throws IOException {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    bufferedReader.close();
                    return sb.toString();
                }
                sb.append(readLine);
            }
        }
    }

    public static class h {
        public static final String[] a = {"119.29.29.29", "223.5.5.5", "114.114.114.114", "1.1.1.1", "8.8.8.8"};
        public static final int b = 53;
        public static final int c = 3000;

        public static byte[] c(String str) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            short currentTimeMillis = (short) (System.currentTimeMillis() & 65535);
            byteArrayOutputStream.write((currentTimeMillis >> 8) & 255);
            byteArrayOutputStream.write(currentTimeMillis & 255);
            byteArrayOutputStream.write(1);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(1);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(0);
            for (String str2 : str.split("\\.")) {
                byteArrayOutputStream.write(str2.length());
                for (char c2 : str2.toCharArray()) {
                    byteArrayOutputStream.write(c2);
                }
            }
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(16);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(1);
            return byteArrayOutputStream.toByteArray();
        }

        public static List<String> d() {
            LinkedList linkedList = new LinkedList();
            for (int i = 1; i <= 4; i++) {
                try {
                    String property = System.getProperty("net.dns" + i);
                    if (property != null && !property.isEmpty()) {
                        linkedList.add(property.trim());
                    }
                } catch (Throwable unused) {
                }
            }
            if (linkedList.isEmpty()) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/etc/resolv.conf")));
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            String trim = readLine.trim();
                            if (trim.startsWith("nameserver")) {
                                String trim2 = trim.substring(10).trim();
                                if (!trim2.isEmpty()) {
                                    linkedList.add(trim2);
                                }
                            }
                        } catch (Throwable th) {
                            bufferedReader.close();
                            throw th;
                        }
                    }
                    bufferedReader.close();
                } catch (Throwable unused2) {
                }
            }
            return linkedList;
        }

        public static /* synthetic */ void e(String str, String str2, dn dnVar, dn dnVar2) {
            long currentTimeMillis = System.currentTimeMillis();
            String g = g(str);
            try {
                byte[] c2 = c(str2);
                DatagramSocket datagramSocket = new DatagramSocket();
                datagramSocket.setSoTimeout(3000);
                try {
                    datagramSocket.send(new DatagramPacket(c2, c2.length, InetAddress.getByName(str), 53));
                    byte[] bArr = new byte[65535];
                    DatagramPacket datagramPacket = new DatagramPacket(bArr, 65535);
                    datagramSocket.receive(datagramPacket);
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    if ((bArr[3] & Ascii.SI) == 3) {
                        dnVar.a(currentTimeMillis2 + "ms " + g + " → NXDOMAIN");
                        return;
                    }
                    Set<String> c3 = lo.c(bArr, datagramPacket.getLength());
                    dnVar.a(currentTimeMillis2 + "ms " + g + " → TXT记录数=" + c3.size());
                    Iterator<String> it = c3.iterator();
                    while (it.hasNext()) {
                        dnVar2.a(it.next());
                    }
                    datagramSocket.close();
                } finally {
                    datagramSocket.close();
                }
            } catch (Throwable th) {
                dnVar.a((System.currentTimeMillis() - currentTimeMillis) + "ms " + g + " → ERR " + th.getMessage());
            }
        }

        public static void f(final String str, Executor executor, final dn dnVar, final dn dnVar2) {
            LinkedList<String> linkedList = new LinkedList(Arrays.asList(a));
            for (String str2 : d()) {
                if (!linkedList.contains(str2)) {
                    linkedList.add(str2);
                }
            }
            for (final String str3 : linkedList) {
                executor.execute(null);
            }
        }

        public static String g(String str) {
            if (str.contains("119.29")) {
                return "腾讯UDP";
            }
            if (str.contains("223.5")) {
                return "阿里UDP";
            }
            if (str.contains("114.114")) {
                return "114UDP";
            }
            if (str.contains("1.1.1.1")) {
                return "CF_UDP";
            }
            if (str.contains("8.8.8.8")) {
                return "Google_UDP";
            }
            return str + "_UDP";
        }
    }

    public il() {
        this("lark_speedtest", "");
    }

    public static il C() {
        return r;
    }

    public static String P(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < jSONArray.length(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(jSONArray.optString(i, ""));
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(JSONObject jSONObject, d dVar, boolean z, String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet<String> linkedHashSet2 = new LinkedHashSet();
        v(jSONObject.optJSONArray("directHosts"), linkedHashSet);
        v(jSONObject.optJSONArray("configUrls"), linkedHashSet2);
        Iterator it = linkedHashSet.iterator();
        while (true) {
            String str2 = "TXT实时";
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            dVar.g.add(str3);
            zl zlVar = dVar.a;
            if (!str3.startsWith("http")) {
                str3 = "http://" + str3 + ":2052";
            }
            String str4 = dVar.m;
            if (!z) {
                str2 = "TXT缓存";
            }
            zlVar.o(str3, str4, str2);
        }
        for (String str5 : linkedHashSet2) {
            dVar.h.add(str5);
            o0(dVar, str5, z ? "TXT实时" : "TXT缓存");
        }
        if (!dVar.g.isEmpty()) {
            dVar.k.countDown();
        }
        if (!dVar.h.isEmpty()) {
            dVar.l.countDown();
        }
        if (z && dVar.i.add(str)) {
            this.g.edit().putStringSet(x, new LinkedHashSet(dVar.i)).apply();
            dVar.a.r("TXT", "✓ 已验签并缓存:" + dVar.i.size() + "条 直连:" + dVar.g.size() + " 配置URL:" + dVar.h.size());
        }
    }

    public static /* synthetic */ boolean R(String str) throws Exception {
        String a2 = g.a(str);
        return a2 != null && a2.startsWith("success");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Runnable runnable, String str, String str2, long j) {
        this.g.edit().putString("host", str).putString("host_probe_path", str2).putLong("host_latency_ms", TimeUnit.NANOSECONDS.toMillis(j)).apply();
        if (this.l.compareAndSet(false, true)) {
            q0(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(String str) {
        this.h.h(q, str);
    }

    public static /* synthetic */ void W(d dVar, String str, String str2) {
        dVar.a.r("TXT", str + " · " + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(final d dVar, final String str) {
        dn dnVar = new dn() { // from class: cd.hl
            @Override // cd.dn
            public final void a(String str2) {
                il.this.a0(dVar, str2);
            }
        };
        dn dnVar2 = new dn() { // from class: cd.pk
            @Override // cd.dn
            public final void a(String str2) {
                il.W(p, str, str2);
            }
        };
        e.e(str, dVar.a, dnVar2, dnVar);
        h.f(str, dVar.a, dnVar2, dnVar);
        xm.c(h.c(str), this.i, dnVar2, dnVar, dVar.a.v());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(d dVar) {
        dVar.m = y;
        dVar.a.n("开始测速");
        dVar.a.o(this.g.getString("host", ""), y, "上次地址");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(d dVar) {
        for (String str : this.g.getString("dns_ips_cache", "").split(",")) {
            if (!str.trim().isEmpty()) {
                dVar.e.add(str.trim());
                k0(dVar, str.trim(), dVar.m, "DNS缓存");
            }
        }
        if (dVar.e.isEmpty()) {
            return;
        }
        dVar.j.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(d dVar, String str) {
        u(dVar, str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(String str) {
        if (str.equals(this.g.getString("host", ""))) {
            this.g.edit().remove("host").remove("host_probe_path").remove("host_latency_ms").apply();
            this.h.h(q, "host 失效已清除: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(d dVar) {
        try {
            dVar.a.g();
        } finally {
            this.k.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(d dVar, String str, long j, String str2, String str3, String str4) {
        boolean z = !dVar.n;
        if (z) {
            this.g.edit().putString("antiBlockingConfig", str).apply();
            dVar.n = true;
        }
        zl zlVar = dVar.a;
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "★ " : "✓ ");
        sb.append(j);
        sb.append("ms ");
        sb.append(str2);
        sb.append(" [");
        sb.append(str3);
        sb.append("]");
        sb.append(z ? " 已缓存" : "");
        zlVar.r("配置", sb.toString());
        j0(dVar, str4, "在线配置 " + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(final String str, final d dVar, final String str2) {
        long nanoTime = System.nanoTime();
        final String a2 = g.a(str);
        final long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
        final String b2 = new c("EPbL7Axw").b(a2);
        if (b2 != null && b2.contains("http") && w0(b2)) {
            dVar.a.f(null);
            return;
        }
        dVar.a.r("配置", "✗ " + millis + "ms " + str + " [" + str2 + "]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(final d dVar, final String str, final String str2) {
        if (dVar.c.add(str)) {
            dVar.a.execute(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(InetAddress[] inetAddressArr, d dVar, String str, String str2, String str3, long j) {
        for (InetAddress inetAddress : inetAddressArr) {
            String hostAddress = inetAddress.getHostAddress();
            if (!TextUtils.isEmpty(hostAddress)) {
                dVar.e.add(hostAddress);
                dVar.f.add(hostAddress);
                k0(dVar, hostAddress, str, str2 + " DNS " + str3);
            }
        }
        if (!dVar.f.isEmpty()) {
            this.g.edit().putString("dns_ips_cache", TextUtils.join(",", dVar.f)).apply();
            dVar.j.countDown();
        }
        dVar.a.r("DNS", "✓ " + TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - j) + "ms " + str3 + " → " + inetAddressArr.length + "个IP");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(final String str, final d dVar, final String str2, final String str3) {
        final long nanoTime = System.nanoTime();
        try {
            final InetAddress[] allByName = InetAddress.getAllByName(str);
            dVar.a.f(null);
        } catch (Exception e2) {
            dVar.a.r("DNS", "✗ " + TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime) + "ms " + str + " " + e2.getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(final d dVar, final String str, final String str2, final String str3) {
        if (dVar.d.add(str + "\n" + str2)) {
            dVar.a.execute(null);
        }
    }

    public static void q0(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            runnable.run();
        } catch (Throwable unused) {
        }
    }

    public static void v(JSONArray jSONArray, Set<String> set) {
        if (jSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String trim = jSONArray.optString(i, "").trim();
            if (!trim.isEmpty()) {
                set.add(trim);
            }
        }
    }

    public static Context v0(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Context is required");
        }
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    public static void w(CountDownLatch countDownLatch, long j) {
        try {
            countDownLatch.await(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public static String[] z(String str, String str2) {
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            v(new JSONObject(str).optJSONArray(str2), linkedHashSet);
            return (String[]) linkedHashSet.toArray(new String[0]);
        } catch (Exception unused) {
            return new String[0];
        }
    }

    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public final void V(final d dVar) {
        int i;
        String L = L();
        String b2 = new c("EPbL7Axw").b(this.eF);
        if (dVar.a.f(null)) {
            j0(dVar, L, "缓存配置");
            j0(dVar, b2, "内置配置");
            dVar.a.f(null);
            Iterator<String> it = this.g.getStringSet(x, Collections.emptySet()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else {
                    u(dVar, it.next(), false);
                }
            }
            n0(dVar);
            for (String str : z(L, "reseedConfigUrls")) {
                o0(dVar, str, "缓存reseed");
            }
            if (this.c.isEmpty()) {
                return;
            }
            for (final String str2 : kk.d(dVar.b, this.c, z(b2, "txtDomains"))) {
                dVar.a.f(null);
            }
        }
    }

    public final synchronized d B() {
        return this.p != null ? this.p : x();
    }

    public final String[] D() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(Arrays.asList(ql.d(L())));
        linkedHashSet.addAll(Arrays.asList(ql.d(new c("EPbL7Axw").b(this.eF))));
        return (String[]) linkedHashSet.toArray(new String[0]);
    }

    public String[] E() {
        String[] strArr;
        d B = B();
        w(B.j, 1500L);
        synchronized (B.a) {
            strArr = (String[]) B.e.toArray(new String[0]);
        }
        return strArr;
    }

    public String[] F() {
        String[] strArr;
        d B = B();
        w(B.l, 3000L);
        synchronized (B.a) {
            strArr = (String[]) B.h.toArray(new String[0]);
        }
        return strArr;
    }

    public String[] G() {
        String[] strArr;
        d B = B();
        w(B.k, 3000L);
        synchronized (B.a) {
            strArr = (String[]) B.g.toArray(new String[0]);
        }
        return strArr;
    }

    public String H() {
        d dVar = this.p;
        if (dVar != null) {
            dVar.a.g();
        }
        return I();
    }

    public final String I() {
        String string = this.g.getString("host", "");
        if (!TextUtils.isEmpty(string) && string.startsWith("http")) {
            return string;
        }
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        String[] D = D();
        return D.length > 0 ? D[0] : "";
    }

    public String J() {
        return y;
    }

    public String K() {
        SharedPreferences sharedPreferences = this.g;
        return sharedPreferences == null ? "" : sharedPreferences.getString("host", "");
    }

    public final String L() {
        try {
            String b2 = new c("EPbL7Axw").b(this.g.getString("antiBlockingConfig", ""));
            if (b2 == null) {
                return null;
            }
            if (w0(b2)) {
                return b2;
            }
            this.h.i(q, "saved config 验签失败，已弃用");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void M(Context context) {
        Context v0 = v0(context);
        this.o = v0;
        this.g = v0.getSharedPreferences(this.a, 0);
        this.h = new f(v0);
    }

    public synchronized void N(final String str) {
        if (this.g != null && !TextUtils.isEmpty(str)) {
            Runnable runnable = null;
            if (this.p != null) {
                this.p.a.f(runnable);
            } else {
                runnable.run();
            }
            m0("host-invalidate");
        }
    }

    public boolean O() {
        return this.l.get();
    }

    public final void j0(d dVar, String str, String str2) {
        if (str == null) {
            return;
        }
        for (String str3 : ql.d(str)) {
            dVar.a.o(str3, y, str2);
        }
        for (String str4 : ql.g(new LinkedHashSet(Arrays.asList(ql.e(str))), dVar.b)) {
            if (!TextUtils.isEmpty(str4)) {
                p0(dVar, str4, y, str2);
            }
        }
    }

    public final void k0(d dVar, String str, String str2, String str3) {
        if (str.contains(":")) {
            str = "[" + str + "]";
        }
        dVar.a.o("http://" + str + ":45876", str2, str3);
        dVar.a.o("https://" + str + ":45346", str2, str3);
    }

    public final void l0() {
        if (this.o == null || Build.VERSION.SDK_INT < 24 || !this.m.compareAndSet(false, true)) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.o.getSystemService("connectivity");
            if (connectivityManager == null) {
                this.m.set(false);
            } else {
                connectivityManager.registerDefaultNetworkCallback(new a());
            }
        } catch (Throwable th) {
            this.m.set(false);
            f fVar = this.h;
            if (fVar != null) {
                fVar.j(q, "registerNetworkCallback failed", th);
            }
        }
    }

    public void m0(String str) {
        if (!this.j.get() || this.g == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.n >= 15000 && this.k.compareAndSet(false, true)) {
            this.n = currentTimeMillis;
            this.h.h(q, "reprobe 触发: " + str);
            final d x2 = x();
            this.i.execute(null);
        }
    }

    public final void n0(d dVar) {
        for (String str : this.fF) {
            o0(dVar, str, "内置入口");
        }
    }

    public final void o0(final d dVar, final String str, final String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!str.startsWith("http")) {
            str = new c("EPbL7Axw").b(str);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        dVar.a.f(null);
    }

    public final void p0(final d dVar, final String str, final String str2, final String str3) {
        dVar.a.f(null);
    }

    public void r0(String str) {
        SharedPreferences sharedPreferences = this.g;
        if (sharedPreferences == null) {
            throw new IllegalStateException("Call init before setHost");
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (str == null) {
            str = "";
        }
        edit.putString("host", str).apply();
    }

    public void s0() {
        u0(null, null, true);
    }

    public void t0(Runnable runnable, Runnable runnable2) {
        u0(runnable, runnable2, false);
    }

    public final void u(final d dVar, final String str, final boolean z) {
        String f2 = kk.f(str);
        if (f2 == null) {
            return;
        }
        try {
            final JSONObject jSONObject = new JSONObject(f2);
            dVar.a.f(null);
        } catch (Exception e2) {
            dVar.a.r("TXT", "✗ 内容解析失败: " + e2.getMessage());
        }
    }

    public final synchronized void u0(Runnable runnable, Runnable runnable2, boolean z) {
        this.n = System.currentTimeMillis();
        this.j.set(true);
        y(runnable, runnable2);
        if (z) {
            l0();
        }
    }

    public final boolean w0(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!this.c.isEmpty() && !this.c.equals(jSONObject.optString("scope", ""))) {
                return false;
            }
            String optString = jSONObject.optString("sig", "");
            if (TextUtils.isEmpty(optString)) {
                return true;
            }
            if (TextUtils.isEmpty(u)) {
                return false;
            }
            String str2 = "v=" + jSONObject.optInt("ver", 0) + "\nexp=" + jSONObject.optLong("expireAt", 0L) + "\npp=" + jSONObject.optString("probePath", "") + "\ncf=" + P(jSONObject.optJSONArray("cfHost")) + "\ndh=" + P(jSONObject.optJSONArray("directHost")) + "\ndns=" + P(jSONObject.optJSONArray("dnsHost")) + "\ncfip=" + P(jSONObject.optJSONArray("cfIps")) + "\nrtd=" + P(jSONObject.optJSONArray("reseedTxtDomains")) + "\nrcu=" + P(jSONObject.optJSONArray("reseedConfigUrls")) + "\nsc=" + jSONObject.optString("scope", "");
            PublicKey generatePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode(u, 0)));
            Signature signature = Signature.getInstance("SHA256withECDSA");
            signature.initVerify(generatePublic);
            signature.update(str2.getBytes("UTF-8"));
            return signature.verify(new c("EPbL7Axw").e(optString));
        } catch (Throwable unused) {
            return false;
        }
    }

    public final synchronized d x() {
        return y(null, null);
    }

    public final synchronized d y(final Runnable runnable, final Runnable runnable2) {
        final d dVar;
        if (this.p != null) {
            this.p.a.s();
        }
        this.l.set(false);
        dVar = new d(new zl(this.i, new zl.a() { // from class: cd.tk
            @Override // cd.zl.a
            public final boolean a(String str) {
                boolean R;
                R = il.R(str);
                return R;
            }
        }, new zl.b() { // from class: cd.uk
            @Override // cd.zl.b
            public final void a(String str, String str2, long j) {
                il.this.S(runnable, str, str2, j);
            }
        }, new dn() { // from class: cd.vk
            @Override // cd.dn
            public final void a(String str) {
                il.this.T(str);
            }
        }, null));
        this.p = dVar;
        dVar.a.execute(null);
        return dVar;
    }

    public il(String str, String str2) {
        this(str, str2, "", "", "", new String[0]);
    }

    public il(String str, String str2, String str3, String str4, String str5, String[] strArr) {
        this.i = Executors.newCachedThreadPool();
        this.j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        if (str != null && !str.isEmpty()) {
            this.a = str;
            this.b = str2 == null ? "" : str2;
            this.c = str3 == null ? "" : str3;
            this.d = str4 == null ? "" : str4;
            this.e = str5 == null ? "" : str5;
            this.f = strArr == null ? new String[0] : (String[]) strArr.clone();
            return;
        }
        throw new IllegalArgumentException("preferencesName");
    }
}
