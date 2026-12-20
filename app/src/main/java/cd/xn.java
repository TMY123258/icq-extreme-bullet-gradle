package cd;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.widget.SpinnerAdapter;

/* loaded from: classes6.dex */
public interface xn extends SpinnerAdapter {

    public static final class a {
        public final Context a;
        public final LayoutInflater b;
        public LayoutInflater c;

        public a(@dd Context context) {
            this.a = context;
            this.b = LayoutInflater.from(context);
        }

        @dd
        public LayoutInflater a() {
            LayoutInflater layoutInflater = this.c;
            return layoutInflater != null ? layoutInflater : this.b;
        }

        @ge
        public Resources.Theme b() {
            LayoutInflater layoutInflater = this.c;
            if (layoutInflater == null) {
                return null;
            }
            return layoutInflater.getContext().getTheme();
        }

        public void c(@ge Resources.Theme theme) {
            if (theme == null) {
                this.c = null;
            } else if (theme == this.a.getTheme()) {
                this.c = this.b;
            } else {
                this.c = LayoutInflater.from(new e5(this.a, theme));
            }
        }
    }

    @ge
    Resources.Theme getDropDownViewTheme();

    void setDropDownViewTheme(@ge Resources.Theme theme);
}
