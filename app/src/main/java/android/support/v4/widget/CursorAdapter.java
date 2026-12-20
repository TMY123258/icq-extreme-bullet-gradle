package android.support.v4.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

public abstract class CursorAdapter extends BaseAdapter {
    public CursorAdapter(Context context, Cursor c) {}
    public CursorAdapter(Context context, Cursor c, int flags) {}
    @Override public int getCount() { return 0; }
    @Override public Object getItem(int position) { return null; }
    @Override public long getItemId(int position) { return 0; }
    @Override public View getView(int position, View convertView, ViewGroup parent) { return null; }
}
