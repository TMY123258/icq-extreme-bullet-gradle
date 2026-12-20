package cd;

import android.graphics.drawable.Drawable;
import com.sadfxg.fasg.App;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes6.dex */
public class j6 {
    public static final String a = "DrawableManager";
    public static j6 b;

    public class a extends e3<File> {
        public final /* synthetic */ e3 a;
        public final /* synthetic */ File b;

        public a(e3 e3Var, File file) {
            this.a = e3Var;
            this.b = file;
        }

        @Override // cd.e3
        public void b(Throwable th) {
            this.a.b(new Exception("download image error."));
        }

        @Override // cd.e3
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void c(File file) {
            if (!this.b.exists() || this.b.length() <= 0) {
                this.a.b(new Exception("getDrawable error."));
            } else {
                this.a.c(j6.this.d(this.b));
            }
        }
    }

    public static j6 e() {
        if (b == null) {
            synchronized (j6.class) {
                if (b == null) {
                    b = new j6();
                }
            }
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(String str, e3 e3Var) {
        try {
            File file = new File(App.getContext().getCacheDir(), wb.f(str));
            if (!file.exists() || file.length() <= 0 || System.currentTimeMillis() - file.lastModified() >= 259200000) {
                ap.e(file);
                a6.b(str, file.getAbsolutePath(), 0, new a(e3Var, file));
            } else {
                e3Var.c(d(file));
            }
        } catch (Exception unused) {
            e3Var.b(new Exception("getDrawable error."));
        }
    }

    public void c(final String str, e3<Drawable> e3Var) {
        pj.g(new lj() { // from class: cd.i6
            @Override // cd.lj
            public final void a(e3 e3Var2) {
                j6.this.f(str, e3Var2);
            }
        }).e(e3Var).f();
    }

    public final Drawable d(File file) {
        try {
            return Drawable.createFromStream(new FileInputStream(file), file.getName());
        } catch (IOException unused) {
            return null;
        }
    }
}
