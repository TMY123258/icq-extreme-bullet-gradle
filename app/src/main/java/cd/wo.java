package cd;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import com.sadfxg.fasg.App;

/* loaded from: classes6.dex */
public class wo {
    @SuppressLint({"NewApi"})
    public static void a(String str) {
        ((ClipboardManager) App.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
    }
}
