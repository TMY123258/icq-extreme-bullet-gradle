package cd;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import mirrorb.android.os.BaseBundle;
import mirrorb.android.os.BundleICS;

/* loaded from: classes6.dex */
public class s3 {
    public static void a(Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInt(0);
        obtain.setDataPosition(0);
        if (BaseBundle.TYPE != null) {
            Parcel parcel = BaseBundle.mParcelledData.get(bundle);
            if (parcel != null) {
                parcel.recycle();
            }
            BaseBundle.mParcelledData.set(bundle, obtain);
            return;
        }
        if (BundleICS.TYPE != null) {
            Parcel parcel2 = BundleICS.mParcelledData.get(bundle);
            if (parcel2 != null) {
                parcel2.recycle();
            }
            BundleICS.mParcelledData.set(bundle, obtain);
        }
    }

    public static IBinder b(Intent intent, String str) {
        Bundle bundleExtra = intent.getBundleExtra(str);
        if (bundleExtra != null) {
            return c(bundleExtra, "binder");
        }
        return null;
    }

    public static IBinder c(Bundle bundle, String str) {
        return bundle.getBinder(str);
    }

    public static void d(Intent intent, String str, IBinder iBinder) {
        Bundle bundle = new Bundle();
        e(bundle, "binder", iBinder);
        intent.putExtra(str, bundle);
    }

    public static void e(Bundle bundle, String str, IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }
}
