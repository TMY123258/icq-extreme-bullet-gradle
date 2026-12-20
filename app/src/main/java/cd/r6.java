package cd;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;

/* loaded from: classes6.dex */
public final class r6 {
    public static final int a = 16777216;
    public static final int b = Integer.MIN_VALUE;
    public static final String[] c = new String[0];
    public static final String d = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";

    @Deprecated
    public r6() {
    }

    @dd
    public static String[] a(EditorInfo editorInfo) {
        String[] strArr;
        if (Build.VERSION.SDK_INT >= 25) {
            strArr = editorInfo.contentMimeTypes;
            return strArr != null ? strArr : c;
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            return c;
        }
        String[] stringArray = bundle.getStringArray(d);
        return stringArray != null ? stringArray : c;
    }

    public static void b(@dd EditorInfo editorInfo, @ge String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray(d, strArr);
    }
}
