package cd;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import com.cloudinject.CustomDialog;

/* loaded from: classes6.dex */
public final class or implements DialogInterface.OnClickListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ CustomDialog b;

    public or(CustomDialog customDialog, String str) {
        this.b = customDialog;
        this.a = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Activity activity;
        activity = CustomDialog.d;
        ((ClipboardManager) activity.getSystemService("clipboard")).setText(this.a);
    }
}
