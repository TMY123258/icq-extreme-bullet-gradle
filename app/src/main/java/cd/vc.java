package cd;

import android.support.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes6.dex */
public class vc {
    public Map<String, Integer> a = new HashMap();
    public boolean a(String str, int i) {
        Integer num = this.a.get(str);
        int intValue = num != null ? num.intValue() : 0;
        boolean z = (intValue & i) != 0;
        this.a.put(str, Integer.valueOf(i | intValue));
        return !z;
    }
}
