package cd;

import android.annotation.TargetApi;
import android.net.DnsResolver;
import android.os.Build;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class xm {

    @TargetApi(29)
    public static final class a {
        public static void a(byte[] bArr, Executor executor, dn dnVar, dn dnVar2, Runnable runnable) {
            DnsResolver dnsResolver;
            dnsResolver = DnsResolver.getInstance();
            dnsResolver.rawQuery(null, bArr, 0, executor, null, new b(dnVar, dnVar2, runnable));
        }
    }

    @TargetApi(29)
    public static final class b implements DnsResolver.Callback<byte[]> {
        public final dn a;
        public final dn b;
        public final Runnable c;

        public b(dn dnVar, dn dnVar2, Runnable runnable) {
            this.a = dnVar;
            this.b = dnVar2;
            this.c = runnable;
        }

        @Override // android.net.DnsResolver.Callback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAnswer(byte[] bArr, int i) {
            try {
                if (i != 0) {
                    this.a.a("系统DNS → RCODE=" + i);
                    return;
                }
                Set<String> c = lo.c(bArr, bArr.length);
                this.a.a("系统DNS → TXT记录数=" + c.size());
                Iterator<String> it = c.iterator();
                while (it.hasNext()) {
                    this.b.a(it.next());
                }
            } finally {
                this.c.run();
            }
        }

        @Override // android.net.DnsResolver.Callback
        public void onError(DnsResolver.DnsException dnsException) {
            String message;
            try {
                dn dnVar = this.a;
                StringBuilder sb = new StringBuilder();
                sb.append("系统DNS → ERR ");
                message = dnsException.getMessage();
                sb.append(message);
                dnVar.a(sb.toString());
            } finally {
                this.c.run();
            }
        }
    }

    public static /* synthetic */ void b(byte[] bArr, Executor executor, dn dnVar, dn dnVar2, Runnable runnable) {
        try {
            a.a(bArr, executor, dnVar, dnVar2, runnable);
        } catch (Exception e) {
            try {
                dnVar.a("系统DNS → ERR " + e.getMessage());
            } finally {
                runnable.run();
            }
        }
    }

    public static void c(final byte[] bArr, final Executor executor, final dn dnVar, final dn dnVar2, final Runnable runnable) {
        if (Build.VERSION.SDK_INT < 29) {
            runnable.run();
        } else {
            executor.execute(new Runnable() { // from class: cd.um
                @Override // java.lang.Runnable
                public final void run() {
                    xm.b(bArr, executor, dnVar, dnVar2, runnable);
                }
            });
        }
    }
}
