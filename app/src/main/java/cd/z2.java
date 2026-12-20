package cd;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import com.cloudinject.feature.ann.Dex2C;

@Dex2C
/* loaded from: classes6.dex */
public class z2 extends AlertDialog {
    public View a;
    public View b;
    public View c;
    public View.OnClickListener d;
    public View.OnClickListener e;
    public View.OnClickListener f;
    public boolean g;

    public z2(Context context) {
        super(context);
        this.g = true;
    }

    public void b(String str, View.OnClickListener onClickListener) {
        this.d = onClickListener;
        setButton(-1, str, (DialogInterface.OnClickListener) null);
    }

    public void d(String str, View.OnClickListener onClickListener) {
        this.e = onClickListener;
        setButton(-2, str, (DialogInterface.OnClickListener) null);
    }

    public void f(String str) {
        super.setMessage(str);
    }

    public void g(String str, View.OnClickListener onClickListener) {
        this.f = onClickListener;
        setButton(-3, str, (DialogInterface.OnClickListener) null);
    }

    public boolean k() {
        return this.g;
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        this.g = z;
    }

    @Override // android.app.Dialog
    public void show() {
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2;
        View.OnClickListener onClickListener3;
        super.show();
        Button button = getButton(-1);
        this.a = button;
        if (button != null && (onClickListener3 = this.d) != null) {
            button.setOnClickListener(onClickListener3);
        }
        Button button2 = getButton(-2);
        this.b = button2;
        if (button2 != null && (onClickListener2 = this.e) != null) {
            button2.setOnClickListener(onClickListener2);
        }
        Button button3 = getButton(-3);
        this.c = button3;
        if (button3 == null || (onClickListener = this.f) == null) {
            return;
        }
        button3.setOnClickListener(onClickListener);
    }
}
