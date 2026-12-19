package com.cloudinject.feature.net;

import androidx.media3.extractor.text.ttml.TtmlNode;
import cd.ap;
import cd.k8;
import cd.oa;
import cd.uo;
import cd.zo;
import com.cloudinject.feature.ann.Dex2C;
import com.cloudinject.feature.net.HttpModule;
import com.cloudinject.feature.net.probe.NetworkProbeConfig;
import com.sadfxg.fasg.App;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import kotlin.text.Typography;

@Dex2C
/* loaded from: classes6.dex */
public class HttpModule {
    public static final c a = new c(new k8(), new a() { // from class: cd.l8
        @Override // com.cloudinject.feature.net.HttpModule.a
        public final String a(NetworkProbeConfig.Scope scope) {
            String j;
            j = HttpModule.j(scope);
            return j;
        }
    }, new b() { // from class: cd.m8
        @Override // com.cloudinject.feature.net.HttpModule.b
        public final Map get() {
            Map g;
            g = HttpModule.g();
            return g;
        }
    });

    public enum ValidationMode {
        REQUIRED_HEADERS,
        OPTIONAL_HEADERS
    }

    public interface a {
        String a(NetworkProbeConfig.Scope scope);
    }

    public interface b {
        Map<String, String> get();
    }

    public static final class c {
        public final k8 a;
        public final a b;
        public final b c;

        public c(k8 k8Var, a aVar, b bVar) {
            this.a = k8Var;
            this.b = aVar;
            this.c = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:25:0x015e  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0145  */
        /* JADX WARN: Removed duplicated region for block: B:42:? A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r11v12, types: [java.io.Closeable[]] */
        /* JADX WARN: Type inference failed for: r11v17, types: [java.io.Closeable[]] */
        /* JADX WARN: Type inference failed for: r11v19, types: [java.io.Closeable[]] */
        /* JADX WARN: Type inference failed for: r11v4, types: [java.io.Closeable[]] */
        /* JADX WARN: Type inference failed for: r13v3 */
        /* JADX WARN: Type inference failed for: r13v4 */
        /* JADX WARN: Type inference failed for: r13v5 */
        /* JADX WARN: Type inference failed for: r13v6, types: [java.io.BufferedReader] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String a(java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11, boolean r12, boolean r13, com.cloudinject.feature.net.HttpModule.ValidationMode r14) {
            /*
                Method dump skipped, instructions count: 354
                To view this dump add '--comments-level debug' option
            */
        return "";
    }
    }

    public static Map<String, String> g() {
        HashMap hashMap = new HashMap();
        hashMap.put("app_id", App.APP_ID);
        hashMap.put("device_code", zo.b(App.getContext()));
        hashMap.put("platform", String.valueOf(App.PLATFORM));
        hashMap.put("api_version", String.valueOf(App.API_VERSION));
        hashMap.put("app_version", App.VERSION_NAME);
        hashMap.put("version_code", String.valueOf(App.VERSION_CODE));
        hashMap.put("lang", Locale.getDefault().getLanguage());
        hashMap.put(TtmlNode.TAG_REGION, Locale.getDefault().getCountry());
        return hashMap;
    }

    @Dex2C
    public static String h(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            for (Map.Entry entry : new TreeMap(map).entrySet()) {
                if (sb.length() > 0) {
                    sb.append(Typography.amp);
                }
                sb.append((String) entry.getKey());
                sb.append('=');
                sb.append((String) entry.getValue());
            }
        }
        return sb.toString();
    }

    public static /* synthetic */ void i(String str, String str2) {
        Hashtable hashtable = new Hashtable();
        hashtable.put("app_id", App.APP_ID);
        hashtable.put("pkg", App.getContext().getPackageName());
        hashtable.put("txt", str.concat("\n\n").concat(str2));
        q(uo.e, hashtable);
    }

    public static /* synthetic */ String j(NetworkProbeConfig.Scope scope) {
        return com.cloudinject.feature.net.probe.a.f().g(scope);
    }

    public static String k(String str) throws Exception {
        byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes(StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        for (byte b2 : digest) {
            sb.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b2 & 255)));
        }
        return sb.toString();
    }

    public static boolean l(String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }

    public static void m(final String str, final String str2) {
        oa.c(ap.a(App.getContext().getExternalCacheDir(), "crash.txt"), str2);
        App.sExecutorService.execute(new Runnable() { // from class: cd.n8
            @Override // java.lang.Runnable
            public final void run() {
                HttpModule.i(str, str2);
            }
        });
    }

    public static String n(String str, Map<String, String> map) {
        return a.b(str, map);
    }

    public static String o(String str, Map<String, String> map) {
        return r(NetworkProbeConfig.Scope.JAR, str, map, ValidationMode.OPTIONAL_HEADERS);
    }

    public static String p(String str, Map<String, String> map) {
        return a.c(str, map);
    }

    public static String q(String str, Map<String, String> map) {
        return a.d(str, map);
    }

    public static String r(NetworkProbeConfig.Scope scope, String str, Map<String, String> map, ValidationMode validationMode) {
        return a.e(scope, str, map, validationMode);
    }
}
