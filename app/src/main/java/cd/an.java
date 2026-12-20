package cd;

import android.content.Intent;

/* loaded from: classes6.dex */
public class an {
    public static void a(Object obj) {
        if (m2.k().c.get()) {
            m2.f.add(obj.getClass().getName());
        }
    }

    public static void b(Object obj) {
        if (m2.k().b.get() && m2.k().c.get()) {
            m2.f.remove(obj.getClass().getName());
            if (m2.f.isEmpty()) {
                Intent intent = new Intent();
                intent.setAction("cloud_inject_task_core");
                y9.g().sendBroadcast(intent);
            }
        }
    }
}
