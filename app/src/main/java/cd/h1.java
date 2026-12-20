package cd;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* loaded from: classes6.dex */
public interface h1 extends Animatable {

    public static abstract class a {
        public Animatable2.AnimationCallback a;

        /* renamed from: cd.h1$a$a, reason: collision with other inner class name */
        public class C0037a extends Animatable2.AnimationCallback {
            public C0037a() {
            }

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationEnd(Drawable drawable) {
                a.this.b(drawable);
            }

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationStart(Drawable drawable) {
                a.this.c(drawable);
            }
        }

        @bj(23)
        public Animatable2.AnimationCallback a() {
            if (this.a == null) {
                this.a = new C0037a();
            }
            return this.a;
        }

        public void b(Drawable drawable) {
        }

        public void c(Drawable drawable) {
        }
    }

    void a(@dd a aVar);

    boolean b(@dd a aVar);

    void clearAnimationCallbacks();
}
