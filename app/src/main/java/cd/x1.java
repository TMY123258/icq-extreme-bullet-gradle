package cd;

import android.app.Dialog;
import android.os.Bundle;
import android.support.annotation.RestrictTo;
import android.support.v4.app.DialogFragment;

/* loaded from: classes6.dex */
public class x1 extends DialogFragment {
    public Dialog onCreateDialog(Bundle bundle) {
        return new w1(getContext(), getTheme());
    }
    public void setupDialog(Dialog dialog, int i) {
        if (!(dialog instanceof w1)) {
            super.setupDialog(dialog, i);
            return;
        }
        w1 w1Var = (w1) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        w1Var.h(1);
    }
}
