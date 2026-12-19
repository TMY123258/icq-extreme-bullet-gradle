package com.icq.wd.service;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CheckinManager.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/icq/wd/service/CheckinManager;", "", "<init>", "()V", "TAG", "", "_state", "Landroidx/compose/runtime/MutableState;", "Lcom/icq/wd/service/CheckinSnapshot;", "state", "Landroidx/compose/runtime/State;", "getState", "()Landroidx/compose/runtime/State;", "sync", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CheckinManager {
    public static final int $stable = 0;
    private static final String TAG = "CheckinManager";
    public static final CheckinManager INSTANCE = new CheckinManager();
    private static final MutableState<CheckinSnapshot> _state = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new CheckinSnapshot(false, false, false, 0, null, false, 0, null, null, null, 1023, null), null, 2, null);

    private CheckinManager() {
    }

    public final State<CheckinSnapshot> getState() {
        return _state;
    }

    public final Object sync(Context context, Continuation<? super CheckinSnapshot> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new CheckinManager$sync$2(context, null), continuation);
    }

    public final void clear() {
        _state.setValue(new CheckinSnapshot(false, false, false, 0, null, false, 0, null, null, null, 1023, null));
    }
}
