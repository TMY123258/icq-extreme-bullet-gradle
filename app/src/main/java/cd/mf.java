package cd;

import android.annotation.SuppressLint;
import android.content.Context;
import com.cloudinject.feature.ann.Dex2C;
import java.io.File;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

@SuppressLint({"StaticFieldLeak"})
@Dex2C
/* loaded from: classes6.dex */
public class mf {
    public static mf c;
    public Context a;
    public final Map<String, gb> b = new Hashtable();

    public static mf a() {
        if (c == null) {
            synchronized (mf.class) {
                if (c == null) {
                    c = new mf();
                }
            }
        }
        return c;
    }

    public gb b(String str) {
        return this.b.get(str);
    }

    public List<gb> c() {
        return new ArrayList(this.b.values());
    }

    public void d(Context context) {
        this.a = context;
    }

    public gb e(File file) throws Exception {
        gb gbVar = new gb(this.a, file);
        this.b.put(gbVar.j(), gbVar);
        return gbVar;
    }
}
