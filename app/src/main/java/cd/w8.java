package cd;

import mirrorb.android.app.IActivityTaskManager;
import mirrorb.android.os.ServiceManager;

@sj({v0.class})
/* loaded from: classes6.dex */
public class w8 extends i3 {
    public static final String f = "ActivityTaskManager";

    public w8() {
        super(ServiceManager.getService.call("activity_task"));
    }

    @Override // cd.a9
    public void a() {
    }

    @Override // cd.a9
    public boolean b() {
        return false;
    }

    @Override // cd.a4
    public Object h() {
        return IActivityTaskManager.Stub.asInterface.call(ServiceManager.getService.call("activity_task"));
    }

    @Override // cd.a4
    public void j(Object obj, Object obj2) {
        l("activity_task");
    }
}
