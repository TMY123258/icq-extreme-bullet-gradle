package cd;

import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import android.support.v7.view.menu.k;
import android.util.SparseArray;
import android.view.Menu;
import android.view.Window;
/* loaded from: classes6.dex */
public interface m5 {
    boolean a();

    void b();

    boolean c();

    boolean d();

    void e(Menu menu, k.a aVar);

    boolean f();

    boolean g();

    CharSequence getTitle();

    boolean h();

    boolean i();

    void j(SparseArray<Parcelable> sparseArray);

    void k(int i);

    void l();

    void m(SparseArray<Parcelable> sparseArray);

    void setIcon(int i);

    void setIcon(Drawable drawable);

    void setLogo(int i);

    void setUiOptions(int i);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
