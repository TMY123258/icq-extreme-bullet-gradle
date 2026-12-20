package cd;

import com.cloudinject.feature.ann.Dex2C;
import com.sadfxg.fasg.App;

@Dex2C
/* loaded from: classes6.dex */
public class r5 extends g5 {
    public r5(String str) {
        super(str);
    }

    public static String e(String str) {
        return new r5(App.APP_ID.substring(0, 8)).b(str);
    }

    public static String f(String str) {
        return new r5(App.APP_ID.substring(0, 8)).c(str);
    }

    public static String g(String str, String str2) {
        return new r5(str).c(str2);
    }
}
