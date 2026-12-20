package cd;

import android.os.Build;
import android.view.DragAndDropPermissions;

/* loaded from: classes6.dex */
public final class d6 {
    public Object a;

    public d6(Object obj) {
        this.a = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        r2 = r2.requestDragAndDropPermissions(r3);
     */
    @cd.ge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static cd.d6 b(android.app.Activity r2, android.view.DragEvent r3) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 24
            if (r0 < r1) goto L12
            android.view.DragAndDropPermissions r2 = cd.c6.a(r2, r3)
            if (r2 == 0) goto L12
            cd.d6 r3 = new cd.d6
            r3.<init>(r2)
            return r3
        L12:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.d6.b(android.app.Activity, android.view.DragEvent):cd.d6");
    }

    public void a() {
        if (Build.VERSION.SDK_INT >= 24) {
            ((DragAndDropPermissions) this.a).release();
        }
    }
}
