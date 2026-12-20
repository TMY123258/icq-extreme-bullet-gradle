package cd;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.cloudinject.feature.ann.Dex2C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Callable;

@Dex2C
/* loaded from: classes6.dex */
public class a7 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class a<E> extends k<E> {
        public final /* synthetic */ k a;

        public a(k kVar) {
            this.a = kVar;
        }

        @Override // cd.a7.k
        public boolean b(E e) {
            return !this.a.b(e);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class b<E> extends k<E> {
        public final /* synthetic */ Object a;

        public b(Object obj) {
            this.a = obj;
        }

        @Override // cd.a7.k
        public boolean b(E e) {
            return e.equals(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class c<E> extends k<E> {
        public final /* synthetic */ i a;
        public final /* synthetic */ Object b;

        public c(i iVar, Object obj) {
            this.a = iVar;
            this.b = obj;
        }

        @Override // cd.a7.k
        public boolean b(E e) {
            return this.a.b(this.b, e);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class d<E> extends i<E> {
        @Override // cd.a7.i
        public boolean b(E e, E e2) {
            return e2.equals(e);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class e<E> extends i<E> {
        @Override // cd.a7.i
        public boolean b(E e, E e2) {
            return a7.x(e, e2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class f<T> extends i<T> {
        @Override // cd.a7.i
        public boolean b(T t, T t2) {
            return a7.x(t, t2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class g<T> extends i<T> {
        @Override // cd.a7.i
        public boolean b(T t, T t2) {
            return a7.x(t, t2);
        }
    }

    public interface h<R, A, B> {
        R apply(A a, B b);
    }

    public static abstract class i<A> implements h<Boolean, A, A> {
        @Override // cd.a7.h
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(A a, A a2) {
            return Boolean.valueOf(b(a, a2));
        }

        public abstract boolean b(A a, A a2);
    }

    public static class j {
        public static <V> Map<Integer, V> a(SparseArray<V> sparseArray) {
            TreeMap treeMap = new TreeMap();
            if (!a7.p(sparseArray)) {
                for (int i = 0; i < sparseArray.size(); i++) {
                    treeMap.put(Integer.valueOf(sparseArray.keyAt(i)), sparseArray.valueAt(i));
                }
            }
            return treeMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static <K extends Comparable<K>, V> Map<K, V> b(List<Pair<K, V>> list) {
            TreeMap treeMap = new TreeMap();
            if (!a7.s(list)) {
                for (Pair<K, V> pair : list) {
                    treeMap.put((Comparable) pair.first, pair.second);
                }
            }
            return treeMap;
        }

        public static <K, V> List<Pair<K, V>> c(Map<K, V> map) {
            ArrayList arrayList = new ArrayList();
            if (!a7.t(map)) {
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    arrayList.add(Pair.create(entry.getKey(), entry.getValue()));
                }
            }
            return arrayList;
        }

        public static <V> List<V> d(SparseArray<V> sparseArray) {
            ArrayList arrayList = new ArrayList();
            int v0 = a7.v0(sparseArray);
            for (int i = 0; i < v0; i++) {
                arrayList.add(sparseArray.valueAt(i));
            }
            return arrayList;
        }
    }

    public static abstract class k<A> implements m<Boolean, A> {
        @Override // cd.a7.m
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(A a) {
            return Boolean.valueOf(b(a));
        }

        public abstract boolean b(A a);
    }

    public static class l<A, B, C> {
        public A a;
        public B b;
        public C c;

        public l(A a, B b, C c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }
    }

    public interface m<R, A> {
        R apply(A a);
    }

    public static <E> E A(E e2, List<E> list) {
        return (E) z(new b(e2), list);
    }

    public static int A0(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        return iArr.length;
    }

    public static <E> int B(k<E> kVar, List<E> list) {
        int O = O(list);
        int i2 = 0;
        while (i2 < O && !kVar.b(list.get(i2))) {
            i2++;
        }
        if (i2 == O) {
            return -1;
        }
        return i2;
    }

    public static int B0(long[] jArr) {
        if (jArr == null) {
            return 0;
        }
        return jArr.length;
    }

    public static <E> E C(Collection<E> collection) {
        if (s(collection)) {
            return null;
        }
        return collection.iterator().next();
    }

    public static <T> int C0(T[] tArr) {
        if (tArr == null) {
            return 0;
        }
        return tArr.length;
    }

    public static <E> E D(List<E> list) {
        if (s(list)) {
            return null;
        }
        return list.get(0);
    }

    public static <E> List<E> D0(Comparator<E> comparator, List<E> list) {
        List<E> n0 = n0(list);
        try {
            Collections.sort(n0, comparator);
        } catch (Exception unused) {
        }
        return n0;
    }

    public static <S, E> S E(h<S, S, E> hVar, S s, Collection<E> collection) {
        if (!s(collection)) {
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                s = hVar.apply(s, it.next());
            }
        }
        return s;
    }

    public static <E> Pair<List<E>, List<E>> E0(k<E> kVar, List<E> list) {
        return Pair.create(P0(kVar, list), m(kVar, list));
    }

    public static <E> E F(LinkedList<E> linkedList) {
        if (s(linkedList)) {
            return null;
        }
        return linkedList.element();
    }

    public static int F0(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += it.next().intValue();
        }
        return i2;
    }

    public static <E> List<E> G(Comparator<E> comparator, E e2, List<E> list) {
        int binarySearch = Collections.binarySearch(list, e2, comparator);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        list.add((-binarySearch) - 1, e2);
        return list;
    }

    public static int G0(Integer[] numArr) {
        int i2 = 0;
        for (Integer num : numArr) {
            i2 += num.intValue();
        }
        return i2;
    }

    public static boolean H(String str, String str2) {
        if (r(str)) {
            return true;
        }
        if (r(str2)) {
            return false;
        }
        return str2.startsWith(str);
    }

    public static long H0(List<Long> list, Long l2) {
        Iterator<Long> it = list.iterator();
        long j2 = 0;
        while (it.hasNext()) {
            j2 += it.next().longValue();
        }
        return j2;
    }

    public static <E> boolean I(List<E> list, List<E> list2) {
        if (s(list)) {
            return true;
        }
        if (s(list2)) {
            return false;
        }
        return x(list, N0(O(list), list2));
    }

    public static long I0(Long[] lArr) {
        long j2 = 0;
        for (Long l2 : lArr) {
            j2 += l2.longValue();
        }
        return j2;
    }

    public static <E> E J(List<E> list) {
        if (s(list)) {
            return null;
        }
        return list.get(K(list));
    }

    public static <T> void J0(List<T> list, int i2, int i3) {
        T t = list.get(i2);
        list.set(i2, list.get(i3));
        list.set(i3, t);
    }

    public static int K(List<?> list) {
        if (s(list)) {
            return -1;
        }
        return list.size() - 1;
    }

    public static <T> void K0(T[] tArr, int i2, int i3) {
        T t = tArr[i2];
        tArr[i2] = tArr[i3];
        tArr[i3] = t;
    }

    public static int L(SparseArray<?> sparseArray) {
        return v0(sparseArray);
    }

    public static <E> LinkedList<E> L0(LinkedList<E> linkedList) {
        if (s(linkedList)) {
            return linkedList;
        }
        LinkedList<E> linkedList2 = new LinkedList<>(linkedList);
        linkedList2.remove();
        return linkedList2;
    }

    public static int M(SparseIntArray sparseIntArray) {
        return w0(sparseIntArray);
    }

    public static String M0(int i2, String str) {
        return str.substring(0, S(i2, 0, N(str)));
    }

    public static int N(CharSequence charSequence) {
        return x0(charSequence);
    }

    public static <E> List<E> N0(int i2, List<E> list) {
        ArrayList arrayList = new ArrayList();
        if (!s(list) && i2 > 0) {
            arrayList.addAll(list.subList(0, Math.min(i2, O(list))));
        }
        return arrayList;
    }

    public static int O(Collection<?> collection) {
        return y0(collection);
    }

    public static <K, V> Map<K, V> O0(int i2, Map<K, V> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            int i3 = i2 - 1;
            if (i2 > 0) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            i2 = i3;
        }
        return hashMap;
    }

    public static int P(Map<?, ?> map) {
        return z0(map);
    }

    public static <E> List<E> P0(k<E> kVar, List<E> list) {
        int O = O(list);
        int i2 = 0;
        while (i2 < O && kVar.b(list.get(i2))) {
            i2++;
        }
        return N0(i2, list);
    }

    public static int Q(int[] iArr) {
        return A0(iArr);
    }

    public static int[] Q0(List<Integer> list) {
        int O = O(list);
        int[] iArr = new int[O];
        for (int i2 = 0; i2 < O; i2++) {
            iArr[i2] = list.get(i2).intValue();
        }
        return iArr;
    }

    public static <T> int R(T[] tArr) {
        return C0(tArr);
    }

    public static List<Integer> R0(List<Long> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().intValue()));
        }
        return arrayList;
    }

    public static int S(int i2, int i3, int i4) {
        return Math.min(Math.max(i3, i2), i4);
    }

    public static <E> List<Pair<Integer, E>> S0(SparseArray<E> sparseArray) {
        ArrayList arrayList = new ArrayList();
        if (!p(sparseArray)) {
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                arrayList.add(Pair.create(Integer.valueOf(sparseArray.keyAt(i2)), sparseArray.valueAt(i2)));
            }
        }
        return arrayList;
    }

    public static <E> E T(int i2, SparseArray<E> sparseArray) {
        if (p(sparseArray)) {
            return null;
        }
        return sparseArray.get(i2);
    }

    public static List<Pair<Integer, Integer>> T0(SparseIntArray sparseIntArray) {
        ArrayList arrayList = new ArrayList();
        if (!q(sparseIntArray)) {
            for (int i2 = 0; i2 < sparseIntArray.size(); i2++) {
                arrayList.add(Pair.create(Integer.valueOf(sparseIntArray.keyAt(i2)), Integer.valueOf(sparseIntArray.valueAt(i2))));
            }
        }
        return arrayList;
    }

    public static <K, V> V U(K k2, List<Pair<K, V>> list) {
        if (s(list)) {
            return null;
        }
        for (Pair<K, V> pair : list) {
            if (k2 == pair.first) {
                return (V) pair.second;
            }
        }
        return null;
    }

    public static <T> List<T> U0(T t) {
        return Collections.singletonList(t);
    }

    public static <A, B, C> l<A, B, C> V(A a2, B b2, C c2) {
        return new l<>(a2, b2, c2);
    }

    public static <E> List<E> V0(Collection<? extends E> collection) {
        return s(collection) ? new ArrayList() : new ArrayList(collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <A, B> List<B> W(m<B, A> mVar, List<A> list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = n0(list).iterator();
        while (it.hasNext()) {
            arrayList.add(mVar.apply(it.next()));
        }
        return arrayList;
    }

    public static List<Integer> W0(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        if (!u(iArr)) {
            for (int i2 : iArr) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return arrayList;
    }

    public static int X(int... iArr) {
        int i2 = Integer.MIN_VALUE;
        for (int i3 : iArr) {
            i2 = Math.max(i2, i3);
        }
        return i2;
    }

    public static List<Long> X0(long[] jArr) {
        ArrayList arrayList = new ArrayList();
        if (!v(jArr)) {
            for (long j2 : jArr) {
                arrayList.add(Long.valueOf(j2));
            }
        }
        return arrayList;
    }

    public static <E> k<E> Y(k<E> kVar) {
        return new a(kVar);
    }

    public static <T> List<T> Y0(T[] tArr) {
        ArrayList arrayList = new ArrayList();
        if (!w(tArr)) {
            for (T t : tArr) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static String Z(String str) {
        return str == null ? "" : str;
    }

    public static List<Long> Z0(List<Integer> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().longValue()));
        }
        return arrayList;
    }

    public static <E> List<E> a(List<E> list, E e2) {
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(e2);
        return list;
    }

    public static boolean a0(SparseArray<?> sparseArray) {
        return sparseArray == null && sparseArray.size() == 0;
    }

    public static <T> List<T> a1(List<T> list, List<T> list2) {
        return b1(new f(), list, list2);
    }

    public static <T> List<T> b(List<T> list, List<T> list2) {
        List<T> n0 = n0(list);
        n0.addAll(n0(list2));
        return n0;
    }

    public static boolean b0(SparseIntArray sparseIntArray) {
        return sparseIntArray != null && sparseIntArray.size() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> List<T> b1(i<T> iVar, List<T> list, List<T> list2) {
        boolean z;
        List<T> n0 = n0(list2);
        if (s(list)) {
            return n0;
        }
        for (T t : n0) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (iVar.b(it.next(), t)) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                list.add(t);
            }
        }
        return list;
    }

    public static int[] c(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[Q(iArr) + Q(iArr2)];
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            iArr3[i4] = iArr[i3];
            i3++;
            i4++;
        }
        int length2 = iArr2.length;
        while (i2 < length2) {
            iArr3[i4] = iArr2[i2];
            i2++;
            i4++;
        }
        return iArr3;
    }

    public static boolean c0(CharSequence charSequence) {
        return (charSequence == null || charSequence.length() <= 0 || "null".contentEquals(charSequence)) ? false : true;
    }

    public static <A, B> List<Pair<A, B>> c1(List<A> list, List<B> list2) {
        ArrayList arrayList = new ArrayList();
        if (!s(list) && !s(list2)) {
            Iterator<A> it = list.iterator();
            Iterator<B> it2 = list2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                arrayList.add(Pair.create(it.next(), it2.next()));
            }
        }
        return arrayList;
    }

    public static <T> T[] d(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) new Object[R(tArr) + R(tArr2)];
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            tArr3[i4] = tArr[i3];
            i3++;
            i4++;
        }
        int length2 = tArr2.length;
        while (i2 < length2) {
            tArr3[i4] = tArr2[i2];
            i2++;
            i4++;
        }
        return tArr3;
    }

    public static boolean d0(Collection<?> collection) {
        return (collection == null || collection.isEmpty()) ? false : true;
    }

    public static <E> LinkedList<E> e(E e2, LinkedList<E> linkedList) {
        if (s(linkedList)) {
            linkedList = new LinkedList<>();
        }
        linkedList.addFirst(e2);
        return linkedList;
    }

    public static boolean e0(Map<?, ?> map) {
        return (map == null || map.isEmpty()) ? false : true;
    }

    public static <T> void f(T[] tArr, Object[] objArr) {
        for (int i2 = 0; i2 < objArr.length; i2++) {
            tArr[i2] = objArr;
        }
    }

    public static boolean f0(int[] iArr) {
        return iArr != null && iArr.length > 0;
    }

    public static <E> List<E> g(List<E> list, E e2) {
        return h(new e(), list, e2);
    }

    public static boolean g0(long[] jArr) {
        return jArr != null && jArr.length > 0;
    }

    public static <E> List<E> h(i<E> iVar, List<E> list, E e2) {
        int O = O(list);
        int i2 = 0;
        while (i2 < O && !iVar.b(list.get(i2), e2)) {
            i2++;
        }
        if (i2 < O) {
            list.remove(i2);
        }
        return list;
    }

    public static <T> boolean h0(T[] tArr) {
        return tArr != null && tArr.length > 0;
    }

    public static <T> List<T> i(List<T> list, List<T> list2) {
        return j(new g(), list, list2);
    }

    public static <E> List<E> i0(List<E> list) {
        return j0(new d(), list);
    }

    public static <T> List<T> j(i<T> iVar, List<T> list, List<T> list2) {
        List<T> V0 = V0(list);
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            V0 = h(iVar, V0, it.next());
        }
        return V0;
    }

    public static <E> List<E> j0(i<E> iVar, List<E> list) {
        ArrayList arrayList = new ArrayList();
        if (!s(list)) {
            for (E e2 : list) {
                if (z(new c(iVar, e2), arrayList) == null) {
                    arrayList.add(e2);
                }
            }
        }
        return arrayList;
    }

    public static String k(int i2, String str) {
        return (str == null || i2 > N(str)) ? "" : str.substring(Math.max(0, i2));
    }

    public static int k0(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static <E> List<E> l(int i2, List<E> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && i2 <= O(list)) {
            arrayList.addAll(list.subList(Math.max(0, i2), O(list)));
        }
        return arrayList;
    }

    public static int l0(boolean z) {
        return z ? 1 : 0;
    }

    public static <E> List<E> m(k<E> kVar, List<E> list) {
        int O = O(list);
        for (int i2 = 0; i2 < O && kVar.b(list.get(i2)); i2++) {
        }
        return l(O, list);
    }

    public static String m0(String str) {
        return str == null ? "" : str;
    }

    public static <T> boolean n(T t, Collection<T> collection) {
        return !s(collection) && collection.contains(t);
    }

    public static <E> List<E> n0(List<E> list) {
        return list == null ? new ArrayList() : list;
    }

    public static <T> boolean o(T t, T[] tArr) {
        return !w(tArr) && Arrays.asList(tArr).contains(t);
    }

    public static int[] o0(int[] iArr) {
        return iArr == null ? new int[0] : iArr;
    }

    public static boolean p(SparseArray<?> sparseArray) {
        return sparseArray == null || sparseArray.size() == 0;
    }

    public static <E> E[] p0(E[] eArr) {
        return eArr == null ? (E[]) new Object[0] : eArr;
    }

    public static boolean q(SparseIntArray sparseIntArray) {
        return sparseIntArray == null || sparseIntArray.size() == 0;
    }

    public static <E> List<E> q0(int i2, E e2) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i3 = i2 - 1;
            if (i2 <= 0) {
                return arrayList;
            }
            arrayList.add(e2);
            i2 = i3;
        }
    }

    public static boolean r(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static <E> List<E> r0(int i2, Callable<E> callable) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i3 = i2 - 1;
            if (i2 <= 0) {
                break;
            }
            try {
                arrayList.add(callable.call());
                i2 = i3;
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    public static boolean s(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static <E> E s0(List<E> list) {
        if (y0(list) < 2) {
            return null;
        }
        return list.get(1);
    }

    public static boolean t(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    public static <T> void t0(List<T> list, int i2, int i3) {
        T t = list.get(i2);
        int i4 = i2 < i3 ? 1 : -1;
        while (i2 != i3) {
            int i5 = i2 + i4;
            list.set(i2, list.get(i5));
            i2 = i5;
        }
        list.set(i3, t);
    }

    public static boolean u(int[] iArr) {
        return iArr == null || iArr.length == 0;
    }

    public static <T> void u0(T[] tArr, int i2, int i3) {
        T t = tArr[i2];
        int i4 = i2 < i3 ? 1 : -1;
        while (i2 != i3) {
            int i5 = i2 + i4;
            tArr[i2] = tArr[i5];
            i2 = i5;
        }
        tArr[i3] = t;
    }

    public static boolean v(long[] jArr) {
        return jArr == null || jArr.length == 0;
    }

    public static int v0(SparseArray<?> sparseArray) {
        if (sparseArray == null) {
            return 0;
        }
        return sparseArray.size();
    }

    public static <T> boolean w(T[] tArr) {
        return tArr == null || tArr.length == 0;
    }

    public static int w0(SparseIntArray sparseIntArray) {
        if (sparseIntArray == null) {
            return 0;
        }
        return sparseIntArray.size();
    }

    public static boolean x(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public static int x0(CharSequence charSequence) {
        if (charSequence == null) {
            return 0;
        }
        return charSequence.length();
    }

    public static <E> List<E> y(k<E> kVar, List<E> list) {
        ArrayList arrayList = new ArrayList();
        for (E e2 : list) {
            if (kVar.b(e2)) {
                arrayList.add(e2);
            }
        }
        return arrayList;
    }

    public static int y0(Collection<?> collection) {
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    public static <E> E z(k<E> kVar, List<E> list) {
        if (s(list)) {
            return null;
        }
        for (E e2 : list) {
            if (kVar.b(e2)) {
                return e2;
            }
        }
        return null;
    }

    public static int z0(Map<?, ?> map) {
        if (map == null) {
            return 0;
        }
        return map.size();
    }
}
