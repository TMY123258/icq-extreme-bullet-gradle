package cd;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* loaded from: classes6.dex */
public class k8 {
    public final a a;

    public interface a {
        HttpURLConnection a(URL url) throws IOException;
    }

    public k8() {
        this(new a() { // from class: cd.j8
            @Override // cd.k8.a
            public final HttpURLConnection a(URL url) {
                HttpURLConnection b;
                b = k8.b(url);
                return b;
            }
        });
    }

    public static /* synthetic */ HttpURLConnection b(URL url) throws IOException {
        URLConnection openConnection = url.openConnection();
        if (openConnection instanceof HttpURLConnection) {
            return (HttpURLConnection) openConnection;
        }
        throw new IOException("HTTP URL required");
    }

    public HttpURLConnection c(URL url, int i, int i2) throws IOException {
        String protocol = url.getProtocol();
        if (!"http".equalsIgnoreCase(protocol) && !"https".equalsIgnoreCase(protocol)) {
            throw new IOException("HTTP URL required");
        }
        HttpURLConnection a2 = this.a.a(url);
        try {
            a2.setConnectTimeout(Math.max(1, i));
            a2.setReadTimeout(Math.max(1, i2));
            a2.setUseCaches(false);
            return a2;
        } catch (RuntimeException e) {
            a2.disconnect();
            throw e;
        }
    }

    public k8(a aVar) {
        if (aVar == null) {
            throw new NullPointerException("opener");
        }
        this.a = aVar;
    }
}
