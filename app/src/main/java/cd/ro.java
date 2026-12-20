package cd;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.content.FileProvider;
import java.io.File;

/* loaded from: classes6.dex */
public class ro {
    public static /* synthetic */ void b(String str, Context context) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (Throwable unused) {
        }
    }

    public static void c(Activity activity, String str) {
        if (Build.VERSION.SDK_INT < 24) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse("file://" + str), "application/vnd.android.package-archive");
            activity.startActivity(intent);
            return;
        }
        Intent intent2 = new Intent();
        intent2.setAction("android.intent.action.VIEW");
        intent2.setFlags(1);
        intent2.addFlags(268435456);
        intent2.setDataAndType(FileProvider.getUriForFile(activity, activity.getPackageName() + ".fileprovider", new File(str)), "application/vnd.android.package-archive");
        activity.startActivity(intent2);
    }

    public static void d(@dd final Context context, @dd final String str) {
        Runnable runnable = new Runnable() { // from class: cd.qo
            @Override // java.lang.Runnable
            public final void run() {
                ro.b(str, context);
            }
        };
        if (m2.k().c.get()) {
            new Handler(Looper.getMainLooper()).postDelayed(runnable, 500L);
        } else {
            runnable.run();
        }
    }
}
