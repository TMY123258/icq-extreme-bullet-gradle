package cd;

import android.R;
import android.app.SearchManager;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.support.v4.widget.CursorAdapter;
import android.support.v4.widget.ResourceCursorAdapter;
import android.support.v7.widget.SearchView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import cd.lh;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public class qm extends ResourceCursorAdapter implements View.OnClickListener {
    public static final boolean p = false;
    public static final String q = "SuggestionsAdapter";
    public static final int r = 50;
    public static final int s = 0;
    public static final int t = 1;
    public static final int u = 2;
    public static final int v = -1;
    public final SearchManager a;
    public final SearchView b;
    public final SearchableInfo c;
    public final Context d;
    public final WeakHashMap<String, Drawable.ConstantState> e;
    public final int f;
    public boolean g;
    public int h;
    public ColorStateList i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;

    public static final class a {
        public final TextView a;
        public final TextView b;
        public final ImageView c;
        public final ImageView d;
        public final ImageView e;

        public a(View view) {
            this.a = (TextView) view.findViewById(R.id.text1);
            this.b = (TextView) view.findViewById(R.id.text2);
            this.c = (ImageView) view.findViewById(R.id.icon1);
            this.d = (ImageView) view.findViewById(R.id.icon2);
            this.e = (ImageView) view.findViewById(lh.g.edit_query);
        }
    }

    public qm(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), (Cursor) null, true);
        this.g = false;
        this.h = 1;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.o = -1;
        this.a = (SearchManager) ((CursorAdapter) this).mContext.getSystemService("search");
        this.b = searchView;
        this.c = searchableInfo;
        this.f = searchView.getSuggestionCommitIconResId();
        this.d = context;
        this.e = weakHashMap;
    }

    public static String f(Cursor cursor, String str) {
        return o(cursor, cursor.getColumnIndex(str));
    }

    public static String o(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception unused) {
            return null;
        }
    }

    public final Drawable a(String str) {
        Drawable.ConstantState constantState = this.e.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    public void b() {
        changeCursor(null);
        this.g = true;
    }

    public void bindView(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i = this.o;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (aVar.a != null) {
            r(aVar.a, o(cursor, this.j));
        }
        if (aVar.b != null) {
            String o = o(cursor, this.l);
            CharSequence c = o != null ? c(o) : o(cursor, this.k);
            if (TextUtils.isEmpty(c)) {
                TextView textView = aVar.a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.a.setMaxLines(1);
                }
            }
            r(aVar.b, c);
        }
        ImageView imageView = aVar.c;
        if (imageView != null) {
            q(imageView, k(cursor), 4);
        }
        ImageView imageView2 = aVar.d;
        if (imageView2 != null) {
            q(imageView2, l(cursor), 8);
        }
        int i3 = this.h;
        if (i3 != 2 && (i3 != 1 || (i2 & 1) == 0)) {
            aVar.e.setVisibility(8);
            return;
        }
        aVar.e.setVisibility(0);
        aVar.e.setTag(aVar.a.getText());
        aVar.e.setOnClickListener(this);
    }

    public final CharSequence c(CharSequence charSequence) {
        if (this.i == null) {
            TypedValue typedValue = new TypedValue();
            ((CursorAdapter) this).mContext.getTheme().resolveAttribute(lh.b.textColorSearchUrl, typedValue, true);
            this.i = ((CursorAdapter) this).mContext.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.i, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    public void changeCursor(Cursor cursor) {
        if (this.g) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super/*android.support.v4.widget.CursorAdapter*/.changeCursor(cursor);
            if (cursor != null) {
                this.j = cursor.getColumnIndex("suggest_text_1");
                this.k = cursor.getColumnIndex("suggest_text_2");
                this.l = cursor.getColumnIndex("suggest_text_2_url");
                this.m = cursor.getColumnIndex("suggest_icon_1");
                this.n = cursor.getColumnIndex("suggest_icon_2");
                this.o = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    public CharSequence convertToString(Cursor cursor) {
        String f;
        String f2;
        if (cursor == null) {
            return null;
        }
        String f3 = f(cursor, "suggest_intent_query");
        if (f3 != null) {
            return f3;
        }
        if (this.c.shouldRewriteQueryFromData() && (f2 = f(cursor, "suggest_intent_data")) != null) {
            return f2;
        }
        if (!this.c.shouldRewriteQueryFromText() || (f = f(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return f;
    }

    public final Drawable d(ComponentName componentName) {
        PackageManager packageManager = ((CursorAdapter) this).mContext.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Invalid icon resource ");
            sb.append(iconResource);
            sb.append(" for ");
            sb.append(componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            e.toString();
            return null;
        }
    }

    public final Drawable e(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        if (!this.e.containsKey(flattenToShortString)) {
            Drawable d = d(componentName);
            this.e.put(flattenToShortString, d != null ? d.getConstantState() : null);
            return d;
        }
        Drawable.ConstantState constantState = this.e.get(flattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.d.getResources());
    }

    public final Drawable g(Cursor cursor) {
        Drawable e = e(this.c.getSearchActivity());
        return e != null ? e : ((CursorAdapter) this).mContext.getPackageManager().getDefaultActivityIcon();
    }

    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super/*android.support.v4.widget.CursorAdapter*/.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            View newDropDownView = newDropDownView(((CursorAdapter) this).mContext, ((CursorAdapter) this).mCursor, viewGroup);
            if (newDropDownView != null) {
                ((a) newDropDownView.getTag()).a.setText(e.toString());
            }
            return newDropDownView;
        }
    }

    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super/*android.support.v4.widget.CursorAdapter*/.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            View newView = newView(((CursorAdapter) this).mContext, ((CursorAdapter) this).mCursor, viewGroup);
            if (newView != null) {
                ((a) newView.getTag()).a.setText(e.toString());
            }
            return newView;
        }
    }

    public final Drawable h(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return i(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream openInputStream = this.d.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                return Drawable.createFromStream(openInputStream, null);
            } finally {
                try {
                    openInputStream.close();
                } catch (IOException unused2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Error closing icon stream for ");
                    sb.append(uri);
                }
            }
        } catch (FileNotFoundException e) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Icon not found: ");
            sb2.append(uri);
            sb2.append(", ");
            sb2.append(e.getMessage());
            return null;
        }
        StringBuilder sb22 = new StringBuilder();
        sb22.append("Icon not found: ");
        sb22.append(uri);
        sb22.append(", ");
        sb22.append(e.getMessage());
        return null;
    }

    public boolean hasStableIds() {
        return false;
    }

    public Drawable i(Uri uri) throws FileNotFoundException {
        int parseInt;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = ((CursorAdapter) this).mContext.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    parseInt = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (parseInt != 0) {
                return resourcesForApplication.getDrawable(parseInt);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    public final Drawable j(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.d.getPackageName() + "/" + parseInt;
            Drawable a2 = a(str2);
            if (a2 != null) {
                return a2;
            }
            Drawable drawable = ContextCompat.getDrawable(this.d, parseInt);
            s(str2, drawable);
            return drawable;
        } catch (Resources.NotFoundException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Icon resource not found: ");
            sb.append(str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable a3 = a(str);
            if (a3 != null) {
                return a3;
            }
            Drawable h = h(Uri.parse(str));
            s(str, h);
            return h;
        }
    }

    public final Drawable k(Cursor cursor) {
        int i = this.m;
        if (i == -1) {
            return null;
        }
        Drawable j = j(cursor.getString(i));
        return j != null ? j : g(cursor);
    }

    public final Drawable l(Cursor cursor) {
        int i = this.n;
        if (i == -1) {
            return null;
        }
        return j(cursor.getString(i));
    }

    public int m() {
        return this.h;
    }

    public Cursor n(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i > 0) {
            fragment.appendQueryParameter("limit", String.valueOf(i));
        }
        return ((CursorAdapter) this).mContext.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }

    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        View newView = super.newView(context, cursor, viewGroup);
        newView.setTag(new a(newView));
        ((ImageView) newView.findViewById(lh.g.edit_query)).setImageResource(this.f);
        return newView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void notifyDataSetChanged() {
        super/*android.widget.BaseAdapter*/.notifyDataSetChanged();
        t(getCursor());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void notifyDataSetInvalidated() {
        super/*android.widget.BaseAdapter*/.notifyDataSetInvalidated();
        t(getCursor());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.b.V((CharSequence) tag);
        }
    }

    public void p(int i) {
        this.h = i;
    }

    public final void q(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    public final void r(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    public Cursor runQueryOnBackgroundThread(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.b.getVisibility() == 0 && this.b.getWindowVisibility() == 0) {
            try {
                Cursor n = n(this.c, charSequence2, 50);
                if (n != null) {
                    n.getCount();
                    return n;
                }
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    public final void s(String str, Drawable drawable) {
        if (drawable != null) {
            this.e.put(str, drawable.getConstantState());
        }
    }

    public final void t(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }
}
