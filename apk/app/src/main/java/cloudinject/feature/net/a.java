package com.cloudinject.feature.net;

import cd.a7;
import cd.e3;
import cd.lj;
import cd.pj;
import com.cloudinject.feature.ann.Dex2C;
import com.cloudinject.feature.net.HttpModule;
import com.cloudinject.feature.net.a;
import com.cloudinject.feature.net.probe.NetworkProbeConfig;
import java.io.InputStream;
import java.net.URL;
import java.util.Map;

@Dex2C
/* loaded from: classes6.dex */
public class a {

    /* renamed from: com.cloudinject.feature.net.a$a, reason: collision with other inner class name */
    public interface InterfaceC0039a {
        String get();
    }

    public static InputStream e(String str) {
        try {
            return new URL(str).openStream();
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ void f(InterfaceC0039a interfaceC0039a, e3 e3Var) {
        try {
            String str = interfaceC0039a.get();
            if (a7.r(str)) {
                e3Var.b(new IllegalArgumentException("HTTP response unavailable"));
            } else {
                e3Var.c(str);
            }
        } catch (Throwable th) {
            e3Var.b(th);
        }
    }

    public static /* synthetic */ String g(String str, Map map) {
        return HttpModule.r(NetworkProbeConfig.Scope.API, str, map, HttpModule.ValidationMode.REQUIRED_HEADERS);
    }

    public static void j(final InterfaceC0039a interfaceC0039a, e3<String> e3Var) {
        pj.g(new lj() { // from class: cd.p8
            @Override // cd.lj
            public final void a(e3 e3Var2) {
                com.cloudinject.feature.net.a.f(a.InterfaceC0039a.this, e3Var2);
            }
        }).e(e3Var).f();
    }

    public static void k(final String str, final Map<String, String> map, e3<String> e3Var) {
        j(new InterfaceC0039a() { // from class: cd.r8
            @Override // com.cloudinject.feature.net.a.InterfaceC0039a
            public final String get() {
                String g;
                g = com.cloudinject.feature.net.a.g(str, map);
                return g;
            }
        }, e3Var);
    }

    public static void l(final String str, final Map<String, String> map, e3<String> e3Var) {
        j(new InterfaceC0039a() { // from class: cd.q8
            @Override // com.cloudinject.feature.net.a.InterfaceC0039a
            public final String get() {
                String p;
                p = HttpModule.p(str, map);
                return p;
            }
        }, e3Var);
    }

    public static void m(final String str, final Map<String, String> map, e3<String> e3Var) {
        j(new InterfaceC0039a() { // from class: cd.o8
            @Override // com.cloudinject.feature.net.a.InterfaceC0039a
            public final String get() {
                String n;
                n = HttpModule.n(str, map);
                return n;
            }
        }, e3Var);
    }
}
