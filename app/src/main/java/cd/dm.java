package cd;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.cloudinject.core.utils.compat.BuildCompat;

/* loaded from: classes6.dex */
public class dm {
    public static int a;
    public static int b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static int j;
    public static int k;
    public static int l;

    static {
        if (!BuildCompat.p()) {
            int i2 = a;
            int i3 = i2 + 1;
            b = i2;
            int i4 = i3 + 1;
            c = i3;
            int i5 = i4 + 1;
            e = i4;
            int i6 = i5 + 1;
            f = i5;
            int i7 = i6 + 1;
            g = i6;
            int i8 = i7 + 1;
            h = i7;
            int i9 = i8 + 1;
            i = i8;
            int i10 = i9 + 1;
            j = i9;
            int i11 = i10 + 1;
            k = i10;
            a = i11 + 1;
            l = i11;
            return;
        }
        int i12 = a;
        int i13 = i12 + 1;
        b = i12;
        int i14 = i13 + 1;
        c = i13;
        int i15 = i14 + 1;
        d = i14;
        int i16 = i15 + 1;
        e = i15;
        int i17 = i16 + 1;
        f = i16;
        int i18 = i17 + 1;
        g = i17;
        int i19 = i18 + 1;
        h = i18;
        int i20 = i19 + 1;
        i = i19;
        int i21 = i20 + 1;
        j = i20;
        int i22 = i21 + 1;
        k = i21;
        a = i22 + 1;
        l = i22;
    }

    public static void A(int i2) {
        i = i2;
    }

    public static void B(int i2) {
        f = i2;
    }

    public static void C(int i2) {
        g = i2;
    }

    public static void D(int i2) {
        h = i2;
    }

    public static int a() {
        return b;
    }

    public static String b(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i2 = c;
        if (length < i2) {
            return null;
        }
        return (String) objArr[i2];
    }

    public static int c() {
        return c;
    }

    public static int d(Object[] objArr) {
        if (objArr == null) {
            return -1;
        }
        int length = objArr.length;
        int i2 = j;
        if (length < i2) {
            return -1;
        }
        return ((Integer) objArr[i2]).intValue();
    }

    public static int e() {
        return j;
    }

    public static Object f(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i2 = b;
        if (length < i2) {
            return null;
        }
        return objArr[i2];
    }

    public static Intent g(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i2 = e;
        if (length < i2) {
            return null;
        }
        return (Intent) objArr[i2];
    }

    public static int h() {
        return e;
    }

    public static Bundle i(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i2 = l;
        if (length < i2) {
            return null;
        }
        return (Bundle) objArr[i2];
    }

    public static int j() {
        return l;
    }

    public static Object k(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i2 = k;
        if (length < i2) {
            return null;
        }
        return objArr[i2];
    }

    public static int l() {
        return k;
    }

    public static int m(Object[] objArr) {
        if (objArr == null) {
            return -1;
        }
        int length = objArr.length;
        int i2 = i;
        if (length < i2) {
            return -1;
        }
        return ((Integer) objArr[i2]).intValue();
    }

    public static int n() {
        return i;
    }

    public static String o(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i2 = f;
        if (length < i2) {
            return null;
        }
        return (String) objArr[i2];
    }

    public static int p() {
        return f;
    }

    public static IBinder q(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i2 = g;
        if (length < i2) {
            return null;
        }
        return (IBinder) objArr[i2];
    }

    public static int r() {
        return g;
    }

    public static String s(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        int i2 = h;
        if (length < i2) {
            return null;
        }
        return (String) objArr[i2];
    }

    public static int t() {
        return h;
    }

    public static void u(int i2) {
        b = i2;
    }

    public static void v(int i2) {
        c = i2;
    }

    public static void w(int i2) {
        j = i2;
    }

    public static void x(int i2) {
        e = i2;
    }

    public static void y(int i2) {
        l = i2;
    }

    public static void z(int i2) {
        k = i2;
    }
}
