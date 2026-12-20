package cd;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cd.fi;
import com.cloudinject.feature.ann.Dex2C;
import com.cloudinject.feature.net.HttpModule;
import com.cloudinject.feature.net.probe.NetworkProbeConfig;
import com.cloudinject.feature.net.probe.a;
import com.sadfxg.fasg.App;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexClassLoader;
import dalvik.system.InMemoryDexClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

@SuppressLint({"StaticFieldLeak"})
@Dex2C
/* loaded from: classes6.dex */
public class ua {
    public static final String f = "JCore";
    public static ua g;
    public final fi<f> a;
    public Activity b;
    public File c;
    public Object d;
    public BaseDexClassLoader e;

    public class a implements g {
        public a() {
        }

        @Override // cd.ua.g
        public void a(Throwable th) {
            HttpModule.m("get jar detail error.", f5.a(App.getContext(), th));
        }

        @Override // cd.ua.g
        public void b() {
            ua.this.l();
        }

        @Override // cd.ua.g
        public void c(String str, String str2, Runnable runnable) {
            ua.this.r(str, str2, runnable);
        }
    }

    public class b implements fi.b<String> {
        public final /* synthetic */ fi.b a;

        public b(fi.b bVar) {
            this.a = bVar;
        }

        @Override // cd.fi.b
        public void a(Throwable th) {
            this.a.a(th);
        }

        @Override // cd.fi.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str) {
            try {
                JSONObject jSONObject = new JSONObject(str).getJSONObject("result");
                String optString = jSONObject.optString("v");
                this.a.b(new f(optString, a7.c0(optString) ? new p5("google.com").c(jSONObject.optString("checksum")) : null));
            } catch (Throwable th) {
                this.a.a(th);
            }
        }
    }

    public class c implements fi.c<f> {
        public final /* synthetic */ g a;

        public c(g gVar) {
            this.a = gVar;
        }

        @Override // cd.fi.c
        public void a(Throwable th) {
            this.a.a(th);
        }

        @Override // cd.fi.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(f fVar, Runnable runnable) {
            if (a7.c0(fVar.a)) {
                this.a.c(fVar.a, fVar.b, runnable);
                return;
            }
            try {
                this.a.b();
            } finally {
                runnable.run();
            }
        }
    }

    public class d extends e3<String> {
        public final /* synthetic */ fi.b a;

        public d(fi.b bVar) {
            this.a = bVar;
        }

        @Override // cd.e3
        public void b(Throwable th) {
            this.a.a(th);
        }

        @Override // cd.e3
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void c(String str) {
            this.a.b(str);
        }
    }

    public class e extends e3<File> {
        public final /* synthetic */ Runnable a;
        public final /* synthetic */ String b;

        public e(Runnable runnable, String str) {
            this.a = runnable;
            this.b = str;
        }

        @Override // cd.e3
        public void b(Throwable th) {
            this.a.run();
        }

        @Override // cd.e3
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void c(File file) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("update: ");
                sb.append(this.b);
                s4.p(this.b);
                ua uaVar = ua.this;
                uaVar.y(uaVar.c.getAbsolutePath());
                ua.this.l();
            } finally {
                this.a.run();
            }
        }
    }

    public static final class f {
        public final String a;
        public final String b;

        public f(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public interface g {
        void a(Throwable th);

        void b();

        void c(String str, String str2, Runnable runnable);
    }

    public ua() {
        this.c = new File(App.getContext().getCacheDir(), "google_analytics.jar");
        this.a = n(new fi.f() { // from class: cd.pa
            @Override // cd.fi.f
            public final void a(fi.b bVar) {
                ua.this.D(bVar);
            }
        }, new fi.d() { // from class: cd.qa
            @Override // cd.fi.d
            public final void a(NetworkProbeConfig.Scope scope, fi.e eVar) {
                ua.C(scope, eVar);
            }
        }, new a());
        if (this.c.length() > 0) {
            y(this.c.getAbsolutePath());
        }
        m();
    }

    public static /* synthetic */ void A(fi.e eVar, boolean z) {
        uo.a();
        eVar.a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(e3 e3Var) {
        try {
            String o = HttpModule.o(uo.d, w());
            if (a7.r(o)) {
                e3Var.b(new IllegalArgumentException("JAR metadata unavailable"));
            } else {
                e3Var.c(o);
            }
        } catch (Throwable th) {
            e3Var.b(th);
        }
    }

    public static void C(NetworkProbeConfig.Scope scope, final fi.e eVar) {
        com.cloudinject.feature.net.probe.a.f().m(scope, new a.b() { // from class: cd.ra
            @Override // com.cloudinject.feature.net.probe.a.b
            public final void a(boolean z) {
                ua.A(fi.e.this, z);
            }
        });
    }

    public static synchronized ua t() {
        ua uaVar;
        synchronized (ua.class) {
            if (g == null) {
                g = new ua();
            }
            uaVar = g;
        }
        return uaVar;
    }

    public static synchronized ua u(Activity activity) {
        ua uaVar;
        synchronized (ua.class) {
            if (g == null) {
                g = new ua();
            }
            uaVar = g;
            uaVar.b = activity;
        }
        return uaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(fi.f fVar, fi.b bVar) {
        fVar.a(new b(bVar));
    }

    public final void D(fi.b<String> bVar) {
        pj.g(new lj() { // from class: cd.sa
            @Override // cd.lj
            public final void a(e3 e3Var) {
                ua.this.B(e3Var);
            }
        }).e(new d(bVar)).f();
    }

    public boolean j(Context context) {
        try {
            Application application = (Application) context;
            if (this.e == null || this.d == null) {
                y(this.c.getAbsolutePath());
            }
            Method declaredMethod = this.e.loadClass("com.google.stat.StatCore").getDeclaredMethod("applicationCreate", Application.class);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(this.d, application);
            StringBuilder sb = new StringBuilder();
            sb.append("applicationCreate: ok, result: ");
            sb.append(invoke);
            return ((Boolean) invoke).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean k(Context context) {
        try {
            if (this.e == null || this.d == null) {
                y(this.c.getAbsolutePath());
            }
            Method declaredMethod = this.e.loadClass("com.google.stat.StatCore").getDeclaredMethod("applicationAttach", Context.class);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(this.d, context);
            StringBuilder sb = new StringBuilder();
            sb.append("attachBaseContext: ok, result: ");
            sb.append(invoke);
            return ((Boolean) invoke).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void l() {
        String sb;
        StringBuilder sb2 = new StringBuilder();
        try {
            try {
                try {
                    if (this.e == null || this.d == null) {
                        y(this.c.getAbsolutePath());
                    }
                    Method declaredMethod = this.e.loadClass("com.google.stat.StatCore").getDeclaredMethod("init", Activity.class, String.class, String.class);
                    declaredMethod.setAccessible(true);
                    Object obj = this.d;
                    Activity activity = this.b;
                    declaredMethod.invoke(obj, activity, App.APP_ID, zo.b(activity));
                    sb = sb2.toString();
                    if (!a7.c0(sb)) {
                        return;
                    }
                } catch (ClassNotFoundException e2) {
                    sb2.append(f5.a(App.getContext(), e2));
                    sb = sb2.toString();
                    if (!a7.c0(sb)) {
                        return;
                    }
                } catch (IllegalAccessException e3) {
                    sb2.append(f5.a(App.getContext(), e3));
                    sb = sb2.toString();
                    if (!a7.c0(sb)) {
                        return;
                    }
                }
            } catch (NoSuchMethodException e4) {
                sb2.append(f5.a(App.getContext(), e4));
                sb = sb2.toString();
                if (!a7.c0(sb)) {
                    return;
                }
            } catch (InvocationTargetException e5) {
                sb2.append(f5.a(App.getContext(), e5));
                sb = sb2.toString();
                if (!a7.c0(sb)) {
                    return;
                }
            }
            HttpModule.m("error：invoke jar error", sb);
        } catch (Throwable th) {
            String sb3 = sb2.toString();
            if (a7.c0(sb3)) {
                HttpModule.m("error：invoke jar error", sb3);
            }
            throw th;
        }
    }

    public void m() {
        this.a.n();
    }

    public final fi<f> n(final fi.f<String> fVar, fi.d dVar, g gVar) {
        return new fi<>(NetworkProbeConfig.Scope.JAR, 3, new fi.f() { // from class: cd.ta
            @Override // cd.fi.f
            public final void a(fi.b bVar) {
                ua.this.z(fVar, bVar);
            }
        }, dVar, new c(gVar));
    }

    public final byte[] o(String str) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                int available = fileInputStream.available();
                byte[] bArr = new byte[available];
                fileInputStream.read(bArr);
                for (int i = 0; i < available; i++) {
                    byte b2 = (byte) ((bArr[i] ^ 2) - 5);
                    bArr[i] = b2;
                    bArr[i] = (byte) (b2 ^ 7);
                }
                int i2 = 0;
                while (i2 < available) {
                    int i3 = i2 + 1;
                    int i4 = i2 + 2;
                    int i5 = i2 + 3;
                    int i6 = i2 + 4;
                    int i7 = i2 + 5;
                    if (bArr[i2] == 100 && bArr[i3] == 101 && bArr[i4] == 120 && bArr[i5] == 10 && bArr[i6] == 48 && bArr[i7] == 51) {
                        byte[] bArr2 = new byte[available - i2];
                        int i8 = 0;
                        while (i2 < available) {
                            int i9 = i8 + 1;
                            bArr2[i8] = bArr[i2];
                            i2++;
                            i8 = i9;
                        }
                        b4.a(fileInputStream);
                        return bArr2;
                    }
                    i2 = i3;
                }
                b4.a(fileInputStream);
            } catch (Throwable th) {
                th = th;
                try {
                    HttpModule.m("error：jar d error", f5.a(App.getContext(), th));
                    b4.a(fileInputStream);
                    return null;
                } catch (Throwable th2) {
                    b4.a(fileInputStream);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
        return null;
    }

    public final ByteBuffer p(String str) {
        byte[] o = o(str);
        if (o != null) {
            return ByteBuffer.wrap(o);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String q(java.lang.String r6) {
        /*
            r5 = this;
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            java.lang.String r2 = ".dex"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r1 = 0
            r2 = 1
            r3 = 0
            byte[] r6 = r5.o(r6)     // Catch: java.lang.Throwable -> L36
            if (r6 == 0) goto L2d
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L36
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L36
            r4.write(r6)     // Catch: java.lang.Throwable -> L2b
            r4.flush()     // Catch: java.lang.Throwable -> L2b
            goto L2e
        L2b:
            r6 = move-exception
            goto L38
        L2d:
            r4 = r3
        L2e:
            java.io.Closeable[] r6 = new java.io.Closeable[r2]
            r6[r1] = r4
            cd.b4.a(r6)
            goto L42
        L36:
            r6 = move-exception
            r4 = r3
        L38:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L4d
            java.io.Closeable[] r6 = new java.io.Closeable[r2]
            r6[r1] = r4
            cd.b4.a(r6)
        L42:
            boolean r6 = r0.exists()
            if (r6 == 0) goto L4c
            java.lang.String r3 = r0.getAbsolutePath()
        L4c:
            return r3
        L4d:
            r6 = move-exception
            java.io.Closeable[] r0 = new java.io.Closeable[r2]
            r0[r1] = r4
            cd.b4.a(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.ua.q(java.lang.String):java.lang.String");
    }

    public final void r(String str, String str2, Runnable runnable) {
        a6.b(str2, this.c.getAbsolutePath(), 0, new e(runnable, str));
    }

    public BaseDexClassLoader s() {
        return this.e;
    }

    public Object v() {
        return this.d;
    }

    public final Map<String, String> w() {
        Hashtable hashtable = new Hashtable();
        hashtable.put("a", App.APP_ID);
        hashtable.put("d", zo.b(App.getContext()));
        hashtable.put("v", s4.f());
        hashtable.put(TtmlNode.TAG_P, App.getContext().getPackageName());
        hashtable.put(CmcdData.Factory.OBJECT_TYPE_MUXED_AUDIO_AND_VIDEO, String.valueOf(yo.f(App.getContext())));
        hashtable.put("vc", String.valueOf(yo.k(App.getContext())));
        hashtable.put("cv", String.valueOf(App.VERSION_CODE));
        hashtable.put("lang", Locale.getDefault().getLanguage());
        hashtable.put(TtmlNode.TAG_REGION, Locale.getDefault().getCountry());
        return hashtable;
    }

    public void x() {
        BaseDexClassLoader baseDexClassLoader;
        if (this.d == null || (baseDexClassLoader = this.e) == null) {
            return;
        }
        try {
            Method declaredMethod = baseDexClassLoader.loadClass("com.google.stat.StatCore").getDeclaredMethod("add", Activity.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this.d, this.b);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    public final synchronized void y(String str) {
        String str2;
        String sb;
        String str3;
        Object r2;
        String q;
        StringBuilder sb2 = new StringBuilder();
        File a2 = ap.a(App.getContext().getFilesDir(), "out");
        ap.h(a2);
        try {
            BaseDexClassLoader baseDexClassLoader = this.e;
            if (baseDexClassLoader != null && this.d != null) {
                try {
                    Method declaredMethod = baseDexClassLoader.loadClass("com.google.stat.StatCore").getDeclaredMethod("unInit", new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this.d, new Object[0]);
                    this.e = null;
                } catch (Throwable unused) {
                    this.e = null;
                }
                this.d = null;
            }
            r2 = Build.VERSION.SDK_INT;
        } catch (Throwable th) {
            th = th;
            str2 = str;
        }
        try {
            if (r2 >= 26) {
                ByteBuffer p = p(str);
                if (p == null) {
                    s4.p("0");
                    ap.f(str);
                    ap.e(a2);
                    ap.e(ap.b(new File(str).getParent(), "oat"));
                    String sb3 = sb2.toString();
                    if (a7.c0(sb3)) {
                        ap.f(str);
                        s4.p("0");
                        HttpModule.m("error：invoke jar error", sb3);
                    }
                    return;
                }
                this.e = new InMemoryDexClassLoader(p, ClassLoader.getSystemClassLoader());
                q = str;
            } else {
                q = q(str);
                if (q == null) {
                    s4.p("0");
                    ap.f(str);
                    ap.e(a2);
                    ap.e(ap.b(new File(q).getParent(), "oat"));
                    String sb4 = sb2.toString();
                    if (a7.c0(sb4)) {
                        ap.f(str);
                        s4.p("0");
                        HttpModule.m("error：invoke jar error", sb4);
                    }
                    return;
                }
                this.e = new DexClassLoader(q, a2.getAbsolutePath(), null, ClassLoader.getSystemClassLoader());
            }
            this.d = this.e.loadClass("com.google.stat.StatCore").getConstructor(new Class[0]).newInstance(new Object[0]);
            ap.e(a2);
            ap.e(ap.b(new File(q).getParent(), "oat"));
            sb = sb2.toString();
        } catch (Throwable th2) {
            str2 = r2;
            th = th2;
            try {
                sb2.append(f5.a(App.getContext(), th));
                ap.e(a2);
                ap.e(ap.b(new File(str2).getParent(), "oat"));
                sb = sb2.toString();
                if (a7.c0(sb)) {
                    ap.f(str);
                    s4.p("0");
                    str3 = "error：invoke jar error";
                    HttpModule.m(str3, sb);
                }
            } catch (Throwable th3) {
                ap.e(a2);
                ap.e(ap.b(new File(str2).getParent(), "oat"));
                String sb5 = sb2.toString();
                if (a7.c0(sb5)) {
                    ap.f(str);
                    s4.p("0");
                    HttpModule.m("error：invoke jar error", sb5);
                }
                throw th3;
            }
        }
        if (a7.c0(sb)) {
            ap.f(str);
            s4.p("0");
            str3 = "error：invoke jar error";
            HttpModule.m(str3, sb);
        }
    }

    public ua(fi.f<String> fVar, fi.d dVar, g gVar) {
        this.a = n(fVar, dVar, gVar);
    }
}
