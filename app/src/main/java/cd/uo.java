package cd;

import com.cloudinject.feature.ann.Dex2C;
import com.cloudinject.feature.net.probe.NetworkProbeConfig;

@Dex2C
/* loaded from: classes6.dex */
public class uo {
    public static final String a = "/feature/config";
    public static final String b = "/feature/pack/verify";
    public static final String c = "/feature/enterpassword/verify";
    public static final String d = "/jd";
    public static String e = "https://log-report.com/report";
    public static String f = "";
    public static String g = "";
    public static String h;
    public static String i;
    public static String j;
    public static String k;

    public static void a() {
        f = com.cloudinject.feature.net.probe.a.f().g(NetworkProbeConfig.Scope.API);
        g = com.cloudinject.feature.net.probe.a.f().g(NetworkProbeConfig.Scope.JAR);
        h = f + a;
        i = f + b;
        j = f + c;
        k = g + d;
    }
}
