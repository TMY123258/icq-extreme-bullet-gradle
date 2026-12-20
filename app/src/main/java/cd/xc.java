package cd;

import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes6.dex */
public class xc {
    public static Class<?>[] a(Class cls) {
        HashSet hashSet = new HashSet();
        b(cls, hashSet);
        Class<?>[] clsArr = new Class[hashSet.size()];
        hashSet.toArray(clsArr);
        return clsArr;
    }

    public static void b(Class cls, HashSet<Class<?>> hashSet) {
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length != 0) {
            hashSet.addAll(Arrays.asList(interfaces));
        }
        if (cls.getSuperclass() != Object.class) {
            b(cls.getSuperclass(), hashSet);
        }
    }

    public static int c(Object[] objArr, Class<?> cls) {
        return d(objArr, cls, 0);
    }

    public static int d(Object[] objArr, Class<?> cls, int i) {
        while (i < objArr.length) {
            Object obj = objArr[i];
            if (obj != null && obj.getClass() == cls) {
                return i;
            }
            if (cls.isInstance(obj)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int e(Class[] clsArr, Class<?> cls) {
        for (int i = 0; i < clsArr.length; i++) {
            if (clsArr[i].equals(cls)) {
                return i;
            }
        }
        return -1;
    }
}
