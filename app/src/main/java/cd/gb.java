package cd;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.cloudinject.feature.ann.Dex2C;
import dalvik.system.DexClassLoader;
import java.io.File;

@Dex2C
/* loaded from: classes6.dex */
public class gb {
    public File a;
    public Context b;
    public Context c;
    public AssetManager d;
    public Resources e;
    public ClassLoader f;
    public String g;
    public File h;
    public ij i;

    public gb(Context context, File file) throws Exception {
        this.a = file;
        this.b = context;
        this.h = context.getDir("clib", 0);
        try {
            this.g = xo.a(context, file.getAbsolutePath());
            this.f = b(context, file, this.h, context.getClassLoader());
            AssetManager a = a(this.a);
            this.d = a;
            this.e = c(context, a);
            this.c = new lf(this);
            this.i = new ij(this);
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("init error", e);
        }
    }

    public AssetManager a(File file) throws Exception {
        AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
        hi.u(assetManager).l("addAssetPath", String.class).b(file.getAbsolutePath());
        return assetManager;
    }

    public ClassLoader b(Context context, File file, File file2, ClassLoader classLoader) throws Exception {
        return new DexClassLoader(file.getAbsolutePath(), context.getFilesDir().getAbsolutePath(), file2.getAbsolutePath(), classLoader);
    }

    public Resources c(Context context, AssetManager assetManager) throws Exception {
        return new Resources(assetManager, context.getResources().getDisplayMetrics(), context.getResources().getConfiguration());
    }

    public File d() {
        return this.a;
    }

    public Context e() {
        return this.b;
    }

    public File f() {
        return this.h;
    }

    public AssetManager g() {
        return this.e.getAssets();
    }

    public ClassLoader h() {
        return this.f;
    }

    public Context i() {
        return this.c;
    }

    public String j() {
        return this.g;
    }

    public Resources k() {
        return this.e;
    }

    public ij l() {
        return this.i;
    }
}
