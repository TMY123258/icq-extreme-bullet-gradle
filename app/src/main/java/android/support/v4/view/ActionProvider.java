package android.support.v4.view;

import android.content.Context;
import android.view.SubMenu;
import android.view.View;

public abstract class ActionProvider {
    protected final Context mContext;
    public ActionProvider(Context context) {
        this.mContext = context;
    }
    public boolean hasSubMenu() {
        return false;
    }
    public boolean isVisible() {
        return true;
    }
    public abstract View onCreateActionView();
    public boolean onPerformDefaultAction() {
        return false;
    }
    public void onPrepareSubMenu(SubMenu subMenu) {}
    public boolean overridesItemVisibility() {
        return false;
    }
    public Context getContext() {
        return this.mContext;
    }
    public void setSubUiVisibilityListener(SubUiVisibilityListener listener) {}
    public void setVisibilityListener(VisibilityListener listener) {}
    public interface SubUiVisibilityListener {
        void onSubUiVisibilityChanged(boolean z);
    }
    public interface VisibilityListener {
        void onActionProviderVisibilityChanged(boolean z);
    }
}
