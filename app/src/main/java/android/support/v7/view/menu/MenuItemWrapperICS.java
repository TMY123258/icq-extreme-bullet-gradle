package android.support.v7.view.menu;

import android.view.MenuItem;

public class MenuItemWrapperICS implements MenuItem {
    @Override public int getItemId() { return 0; }
    @Override public CharSequence getTitle() { return ""; }
    @Override public MenuItem setTitle(CharSequence title) { return this; }
    @Override public boolean isEnabled() { return false; }
    @Override public MenuItem setEnabled(boolean enabled) { return this; }
}
