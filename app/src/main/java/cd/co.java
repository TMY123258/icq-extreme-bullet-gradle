package cd;

import android.os.Build;
import android.view.View;

/* loaded from: classes6.dex */
public class co {
    public static void a(@dd View view, @ge CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
        } else {
            Cdo.f(view, charSequence);
        }
    }
}
