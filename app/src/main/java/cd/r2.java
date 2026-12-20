package cd;

import android.os.IBinder;
import android.os.IInterface;
import com.cloudinject.core.utils.compat.BuildCompat;
import mirrorb.android.app.ApplicationThreadNative;
import mirrorb.android.app.IApplicationThreadOreo;

/* loaded from: classes6.dex */
public class r2 {
    public static IInterface a(IBinder iBinder) {
        return BuildCompat.m() ? IApplicationThreadOreo.Stub.asInterface.call(iBinder) : ApplicationThreadNative.asInterface.call(iBinder);
    }
}
