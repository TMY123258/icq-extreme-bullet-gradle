package cd;

import com.cloudinject.CustomDialog;
import com.cloudinject.feature.ann.Dex2C;
import com.sadfxg.fasg.App;

@Dex2C
/* loaded from: classes6.dex */
public class ie {
    public static ie b;
    public boolean a = false;

    public static ie b() {
        if (b == null) {
            b = new ie();
        }
        return b;
    }

    public void a(vi viVar) {
        if (this.a) {
            return;
        }
        this.a = true;
        CustomDialog.g(App.getTopActivity(), viVar.a());
    }
}
