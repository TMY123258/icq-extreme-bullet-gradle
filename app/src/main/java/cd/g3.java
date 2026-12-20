package cd;

/* loaded from: classes6.dex */
public class g3<T> {
    public final T a;

    public g3(T t) {
        if (t == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.a = t;
    }

    public T a() {
        return this.a;
    }
}
