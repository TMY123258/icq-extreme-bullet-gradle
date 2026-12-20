package com.icq.wd.service;

import com.icq.wd.service.SecureApiClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateGuard.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\r"}, d2 = {"Lcom/icq/wd/service/UpdateGuard;", "", "<init>", "()V", "isOutdated", "", "localVc", "", "latestVc", "shouldPrompt", "resp", "Lcom/icq/wd/service/SecureApiClient$ServerResponse;", "isHard", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UpdateGuard {
    public static final int $stable = 0;
    public static final UpdateGuard INSTANCE = new UpdateGuard();

    public final boolean isOutdated(int localVc, int latestVc) {
        return latestVc <= 0 || localVc < latestVc;
    }

    private UpdateGuard() {
    }

    public final boolean shouldPrompt(SecureApiClient.ServerResponse resp, int localVc) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        return resp.getNeedUpdate() && isOutdated(localVc, resp.getLatestVersionCode());
    }

    public final boolean isHard(SecureApiClient.ServerResponse resp, int localVc) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (shouldPrompt(resp, localVc)) {
            return resp.getForceUpdate() || resp.getHardLock();
        }
        return false;
    }
}
