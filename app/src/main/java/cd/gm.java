package cd;

import mirrorb.RefStaticInt;
import mirrorb.android.os.StrictMode;

/* loaded from: classes6.dex */
public class gm {
    public static int a;
    public static int b;

    static {
        RefStaticInt refStaticInt = StrictMode.DETECT_VM_FILE_URI_EXPOSURE;
        a = refStaticInt == null ? 8192 : refStaticInt.get();
        RefStaticInt refStaticInt2 = StrictMode.PENALTY_DEATH_ON_FILE_URI_EXPOSURE;
        b = refStaticInt2 == null ? 67108864 : refStaticInt2.get();
    }

    public static boolean a() {
        try {
            try {
                StrictMode.disableDeathOnFileUriExposure.call(new Object[0]);
                return true;
            } catch (Throwable unused) {
                StrictMode.sVmPolicyMask.set(StrictMode.sVmPolicyMask.get() & (~(a | b)));
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
