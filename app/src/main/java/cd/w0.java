package cd;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import mirrorb.RefStaticInt;
import mirrorb.android.app.ActivityManager;
import mirrorb.android.app.ActivityManagerNative;
import mirrorb.android.app.IActivityManager;
import mirrorb.android.app.IActivityManagerL;
import mirrorb.android.app.IActivityManagerN;

/* loaded from: classes6.dex */
public class w0 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 4;
    public static final int l = 0;

    static {
        RefStaticInt refStaticInt = ActivityManager.START_SUCCESS;
        d = refStaticInt == null ? 0 : refStaticInt.get();
        RefStaticInt refStaticInt2 = ActivityManager.START_INTENT_NOT_RESOLVED;
        e = refStaticInt2 == null ? -1 : refStaticInt2.get();
        RefStaticInt refStaticInt3 = ActivityManager.START_NOT_CURRENT_USER_ACTIVITY;
        f = refStaticInt3 == null ? -8 : refStaticInt3.get();
        RefStaticInt refStaticInt4 = ActivityManager.START_TASK_TO_FRONT;
        g = refStaticInt4 == null ? 2 : refStaticInt4.get();
    }

    public static boolean a(IBinder iBinder, int i2, Intent intent) {
        return Build.VERSION.SDK_INT >= 24 ? IActivityManagerN.finishActivity.call(ActivityManagerNative.getDefault.call(new Object[0]), iBinder, Integer.valueOf(i2), intent, 0).booleanValue() : IActivityManagerL.finishActivity.call(ActivityManagerNative.getDefault.call(new Object[0]), iBinder, Integer.valueOf(i2), intent, Boolean.FALSE).booleanValue();
    }

    public static void b(Activity activity, int i2) {
        try {
            activity.setRequestedOrientation(i2);
        } catch (Throwable th) {
            th.printStackTrace();
            Activity activity2 = mirrorb.android.app.Activity.mParent.get(activity);
            while (activity2 != null) {
                activity2 = mirrorb.android.app.Activity.mParent.get(activity2);
            }
            try {
                IActivityManager.setRequestedOrientation.call(ActivityManagerNative.getDefault.call(new Object[0]), mirrorb.android.app.Activity.mToken.get(activity2), Integer.valueOf(i2));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
