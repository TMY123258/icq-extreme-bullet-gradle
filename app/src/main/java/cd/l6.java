package cd;

import android.graphics.drawable.Drawable;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class l6 {
    public static Drawable a(InputStream inputStream) {
        return Drawable.createFromStream(inputStream, "splash.jpg");
    }
}
