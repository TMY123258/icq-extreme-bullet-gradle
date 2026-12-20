package cd;

import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import androidx.versionedparcelable.ParcelImpl;
import java.io.InputStream;
import java.io.OutputStream;
/* loaded from: classes6.dex */
public class ne {
    public static <T extends np> T a(InputStream inputStream) {
        return (T) new androidx.versionedparcelable.a(inputStream, null).c0();
    }

    public static <T extends np> T b(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return (T) ((ParcelImpl) parcelable).a();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    public static void c(np npVar, OutputStream outputStream) {
        androidx.versionedparcelable.a aVar = new androidx.versionedparcelable.a(null, outputStream);
        aVar.d1(npVar);
        aVar.a();
    }

    public static Parcelable d(np npVar) {
        return new ParcelImpl(npVar);
    }
}
