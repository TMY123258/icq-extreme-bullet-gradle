package cd;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.cloudinject.feature.ann.Dex2C;
import com.sadfxg.fasg.App;

@Dex2C
/* loaded from: classes6.dex */
public class bn {

    public class a extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            App.sActivities.clear();
            m2.k().b.set(false);
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            launchIntentForPackage.setAction("");
            launchIntentForPackage.addFlags(268435456);
            launchIntentForPackage.addFlags(32768);
            context.startActivity(launchIntentForPackage);
        }
    }

    public static void a(Context context) {
        try {
            a aVar = new a();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("cloud_inject_task_core");
            context.registerReceiver(aVar, intentFilter);
        } catch (Exception unused) {
        }
    }
}
