package com.icq.wd.service;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StartGatekeeper.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/icq/wd/service/StartGatekeeper;", "", "<init>", "()V", "allow", "", "context", "Landroid/content/Context;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StartGatekeeper {
    public static final int $stable = 0;
    public static final StartGatekeeper INSTANCE = new StartGatekeeper();

    private StartGatekeeper() {
    }

    public final boolean allow(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return true ^ context.getSharedPreferences("quanjianq_autopak", 0).getBoolean("strict_mode", false);
        } catch (Exception unused) {
            return true;
        }
    }
}
