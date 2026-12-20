package cd;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public class jk implements InvocationHandler {
    public static final int d = 64;
    public final Object a;
    public final byte[][] b;
    public String c;

    public jk(Object obj, byte[][] bArr, String str) {
        this.a = obj;
        this.b = bArr;
        this.c = str;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
            if ("getPackageInfo".equals(method.getName())) {
                int i = 0;
                String str = (String) objArr[0];
                if ((((Integer) objArr[1]).intValue() & 64) != 0 && this.c.equals(str)) {
                    PackageInfo packageInfo = (PackageInfo) method.invoke(this.a, objArr);
                    packageInfo.signatures = new Signature[this.b.length];
                    while (true) {
                        Signature[] signatureArr = packageInfo.signatures;
                        if (i >= signatureArr.length) {
                            return packageInfo;
                        }
                        signatureArr[i] = new Signature(this.b[i]);
                        i++;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return method.invoke(this.a, objArr);
    }
}
