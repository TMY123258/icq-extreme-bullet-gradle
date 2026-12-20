package android.support.v4.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;

public abstract class ResourceCursorAdapter extends CursorAdapter {
    public ResourceCursorAdapter(Context context, int layout, Cursor c) { super(context, c); }
    public ResourceCursorAdapter(Context context, int layout, Cursor c, int flags) { super(context, c, flags); }
    @Override public View getView(int position, View convertView, ViewGroup parent) { return null; }
}
