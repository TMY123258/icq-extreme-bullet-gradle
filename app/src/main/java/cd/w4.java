package cd;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;

/* loaded from: classes6.dex */
public class w4 {
    public static ContentProviderClient a(Context context, Uri uri) {
        try {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        } catch (SecurityException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static ContentProviderClient b(Context context, String str) {
        return context.getContentResolver().acquireUnstableContentProviderClient(str);
    }

    public static ContentProviderClient c(Context context, Uri uri, int i) {
        ContentProviderClient a = a(context, uri);
        if (a == null) {
            int i2 = 0;
            while (i2 < i && a == null) {
                SystemClock.sleep(100L);
                i2++;
                a = a(context, uri);
            }
        }
        return a;
    }

    public static ContentProviderClient d(Context context, String str, int i) {
        ContentProviderClient b = b(context, str);
        if (b == null) {
            int i2 = 0;
            while (i2 < i && b == null) {
                SystemClock.sleep(100L);
                i2++;
                b = b(context, str);
            }
        }
        return b;
    }

    public static Bundle e(Context context, Uri uri, String str, String str2, Bundle bundle, int i) throws IllegalAccessException {
        ContentProviderClient c = c(context, uri, i);
        try {
            try {
                if (c != null) {
                    return c.call(str, str2, bundle);
                }
                throw new IllegalAccessException();
            } catch (RemoteException e) {
                throw new IllegalAccessException(e.getMessage());
            }
        } finally {
            f(c);
        }
    }

    public static void f(ContentProviderClient contentProviderClient) {
        if (contentProviderClient != null) {
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient.close();
                } else {
                    contentProviderClient.release();
                }
            } catch (Exception unused) {
            }
        }
    }
}
