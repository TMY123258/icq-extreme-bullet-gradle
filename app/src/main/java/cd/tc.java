package cd;

import android.content.Context;
import android.support.annotation.RestrictTo;
import android.support.v4.internal.view.SupportMenu;
import android.support.v4.internal.view.SupportMenuItem;
import android.support.v4.internal.view.SupportSubMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
/* loaded from: classes6.dex */
public final class tc {
    public static Menu a(Context context, SupportMenu supportMenu) {
        return new uc(context, supportMenu);
    }

    public static MenuItem b(Context context, SupportMenuItem supportMenuItem) {
        return new android.support.v7.view.menu.i(context, supportMenuItem);
    }

    public static SubMenu c(Context context, SupportSubMenu supportSubMenu) {
        return new pm(context, supportSubMenu);
    }
}
