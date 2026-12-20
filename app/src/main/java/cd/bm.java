package cd;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import cd.uj;
import com.cloudinject.feature.ann.Dex2C;
import com.sadfxg.fasg.App;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;

@Dex2C
/* loaded from: classes6.dex */
public class bm {
    public static final String e = "SplashCore";
    public static bm f;
    public WindowManager a;
    public WeakReference<LinearLayout> b;
    public boolean c = false;
    public File d;

    public class a extends e3<File> {
        public final /* synthetic */ Activity a;
        public final /* synthetic */ yi b;

        public a(Activity activity, yi yiVar) {
            this.a = activity;
            this.b = yiVar;
        }

        @Override // cd.e3
        public void b(Throwable th) {
            Toast.makeText(this.a, "图片加载失败！", 0).show();
            bm.this.e();
        }

        @Override // cd.e3
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void c(File file) {
            if (bm.this.d.exists() && bm.this.d.length() > 0) {
                bm.this.l(this.b);
            } else {
                Toast.makeText(this.a, "图片加载失败！", 0).show();
                bm.this.e();
            }
        }
    }

    public class b implements View.OnClickListener {
        public String a;
        public int b;
        public Activity c;

        public b(String str, int i, Activity activity) {
            this.a = str;
            this.b = i;
            this.c = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = this.b;
            if (i == 1) {
                ep.a(this.c, this.a);
                return;
            }
            if (i == 2) {
                ro.d(this.c, this.a);
            } else if (i == 3) {
                System.exit(0);
            } else {
                if (i != 4) {
                    return;
                }
                new uj.b(this.c).l(vj.d).p(this.a).q("分享").j().c();
            }
        }
    }

    public static bm i() {
        if (f == null) {
            f = new bm();
        }
        return f;
    }

    public static boolean j(Activity activity) {
        if (activity != null) {
            return !activity.isFinishing();
        }
        return false;
    }

    public final void e() {
        WeakReference<LinearLayout> weakReference;
        LinearLayout linearLayout;
        WindowManager windowManager;
        try {
            WeakReference<LinearLayout> weakReference2 = this.b;
            if (weakReference2 != null && (linearLayout = weakReference2.get()) != null && (windowManager = this.a) != null) {
                windowManager.removeView(linearLayout);
            }
            this.a = null;
            k(true);
            weakReference = this.b;
            if (weakReference == null) {
                return;
            }
        } catch (Throwable unused) {
            k(true);
            weakReference = this.b;
            if (weakReference == null) {
                return;
            }
        }
        weakReference.clear();
    }

    public final void f(int i) {
        new Handler().postDelayed(new Runnable() { // from class: cd.am
            @Override // java.lang.Runnable
            public final void run() {
                bm.this.e();
            }
        }, i * 1000);
    }

    public void g(yi yiVar) {
        if (this.c) {
            return;
        }
        k(false);
        Activity topActivity = App.getTopActivity();
        this.d = new File(topActivity.getCacheDir(), "splash");
        if (s4.k().equals(yiVar.d()) && this.d.exists() && this.d.length() > 0) {
            l(yiVar);
        } else {
            a6.b(yiVar.d(), this.d.getAbsolutePath(), 0, new a(topActivity, yiVar));
        }
    }

    public final Drawable h(File file) {
        try {
            return Drawable.createFromStream(new FileInputStream(file), "splash.jpg");
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void k(boolean z) {
        this.c = z;
        if (z) {
            an.b(this);
        } else {
            an.a(this);
        }
    }

    public final void l(yi yiVar) {
        Activity topActivity = App.getTopActivity();
        this.a = (WindowManager) topActivity.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        Drawable h = h(this.d);
        WeakReference<LinearLayout> weakReference = new WeakReference<>(new LinearLayout(topActivity));
        this.b = weakReference;
        weakReference.get().setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        ImageView imageView = new ImageView(topActivity);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        imageView.setImageDrawable(h);
        if (this.b.get() != null) {
            this.b.get().addView(imageView);
        }
        imageView.setOnClickListener(new b(yiVar.a(), yiVar.b(), topActivity));
        layoutParams.flags = 132096;
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.gravity = 17;
        LinearLayout linearLayout = this.b.get();
        if (linearLayout != null) {
            if (!j(topActivity)) {
                e();
                return;
            }
            this.a.addView(linearLayout, layoutParams);
        }
        f(yiVar.c());
        s4.t(yiVar.d());
    }
}
