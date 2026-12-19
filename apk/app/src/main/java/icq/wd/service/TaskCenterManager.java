package com.icq.wd.service;

import android.content.Context;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.icq.wd.service.SecureApiClient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: TaskCenterManager.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001QB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013J\u0016\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010!J\u001e\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010!J\u0016\u0010$\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u0016\u0010%\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u0016\u0010*\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ6\u0010+\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00100J\u0016\u00101\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u0016\u00106\u001a\u0002032\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ.\u00107\u001a\u0002032\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010;J\u001e\u0010<\u001a\u0002032\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010!J\u000e\u0010@\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010A\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\"\u0010B\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010E\u001a\u00020\u0005H\u0002J\u0018\u0010F\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020DH\u0002J\u001c\u0010G\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050IJ\u0016\u0010J\u001a\u00020?2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010K\u001a\u00020\u0005J\u0006\u0010L\u001a\u00020\u0018J\u0016\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00050I2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u001e\u0010N\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00050IH\u0002J\u0018\u0010P\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\r8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000fR\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\r8F¢\u0006\u0006\u001a\u0004\b)\u0010\u000fR\u0014\u00102\u001a\b\u0012\u0004\u0012\u0002030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00104\u001a\b\u0012\u0004\u0012\u0002030\r8F¢\u0006\u0006\u001a\u0004\b5\u0010\u000fR\u000e\u0010>\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/icq/wd/service/TaskCenterManager;", "", "<init>", "()V", "TAG", "", "PREFS", "KEY_PENDING", "KEY_SKINS", "_state", "Landroidx/compose/runtime/MutableState;", "Lcom/icq/wd/service/TaskCenterManager$TaskSnapshot;", "state", "Landroidx/compose/runtime/State;", "getState", "()Landroidx/compose/runtime/State;", "_pendingOnline", "Landroidx/compose/runtime/MutableIntState;", "pendingOnline", "", "getPendingOnline", "pendingDelta", "Ljava/util/concurrent/atomic/AtomicInteger;", "tick", "", "seconds", "sync", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureSynced", "reportEvent", NotificationCompat.CATEGORY_EVENT, "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "claim", "task", "spin", "openChest", "_promo", "Lcom/icq/wd/service/SecureApiClient$PromoState;", NotificationCompat.CATEGORY_PROMO, "getPromo", "syncPromo", "submitPromo", "platform", "contentUrl", "nickname", "note", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withdrawPromo", "_feedback", "Lcom/icq/wd/service/SecureApiClient$FeedbackState;", "feedback", "getFeedback", "syncFeedback", "submitFeedback", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "content", "contact", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withdrawFeedback", "fbNo", "warmedUp", "", "warmUp", "prefetch", "mutate", "res", "Lcom/icq/wd/service/SecureApiClient$TaskState;", "fallback", "applyState", "persistSkins", "skins", "", "isSkinUnlocked", TtmlNode.ATTR_ID, "clear", "readPending", "writePending", "list", "enqueuePending", "TaskSnapshot", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TaskCenterManager {
    private static final String KEY_PENDING = "task_pending_events";
    private static final String KEY_SKINS = "task_skins";
    private static final String PREFS = "quanjianq_autopak";
    private static final String TAG = "TaskCenterManager";
    private static boolean warmedUp;
    public static final TaskCenterManager INSTANCE = new TaskCenterManager();
    private static final MutableState<TaskSnapshot> _state = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TaskSnapshot(false, false, null, null, 15, null), null, 2, null);
    private static final MutableIntState _pendingOnline = SnapshotIntStateKt.mutableIntStateOf(0);
    private static final AtomicInteger pendingDelta = new AtomicInteger(0);
    private static final MutableState<SecureApiClient.PromoState> _promo = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new SecureApiClient.PromoState(null, null, 0, false, null, null, null, false, 255, null), null, 2, null);
    private static final MutableState<SecureApiClient.FeedbackState> _feedback = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new SecureApiClient.FeedbackState(null, null, 0, 0, 0, 0, false, null, null, 0, false, 2047, null), null, 2, null);
    public static final int $stable = 8;

    private TaskCenterManager() {
    }

    /* compiled from: TaskCenterManager.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/icq/wd/service/TaskCenterManager$TaskSnapshot;", "", "loaded", "", "loading", "error", "", CmcdData.Factory.STREAMING_FORMAT_SS, "Lcom/icq/wd/service/SecureApiClient$TaskState;", "<init>", "(ZZLjava/lang/String;Lcom/icq/wd/service/SecureApiClient$TaskState;)V", "getLoaded", "()Z", "getLoading", "getError", "()Ljava/lang/String;", "getS", "()Lcom/icq/wd/service/SecureApiClient$TaskState;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TaskSnapshot {
        public static final int $stable = 8;
        private final String error;
        private final boolean loaded;
        private final boolean loading;
        private final SecureApiClient.TaskState s;

        public TaskSnapshot() {
            this(false, false, null, null, 15, null);
        }

        public static /* synthetic */ TaskSnapshot copy$default(TaskSnapshot taskSnapshot, boolean z, boolean z2, String str, SecureApiClient.TaskState taskState, int i, Object obj) {
            if ((i & 1) != 0) {
                z = taskSnapshot.loaded;
            }
            if ((i & 2) != 0) {
                z2 = taskSnapshot.loading;
            }
            if ((i & 4) != 0) {
                str = taskSnapshot.error;
            }
            if ((i & 8) != 0) {
                taskState = taskSnapshot.s;
            }
            return taskSnapshot.copy(z, z2, str, taskState);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getLoaded() {
            return this.loaded;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* renamed from: component3, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* renamed from: component4, reason: from getter */
        public final SecureApiClient.TaskState getS() {
            return this.s;
        }

        public final TaskSnapshot copy(boolean loaded, boolean loading, String error, SecureApiClient.TaskState s) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new TaskSnapshot(loaded, loading, error, s);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TaskSnapshot)) {
                return false;
            }
            TaskSnapshot taskSnapshot = (TaskSnapshot) other;
            return this.loaded == taskSnapshot.loaded && this.loading == taskSnapshot.loading && Intrinsics.areEqual(this.error, taskSnapshot.error) && Intrinsics.areEqual(this.s, taskSnapshot.s);
        }

        public int hashCode() {
            int hashCode = ((((Boolean.hashCode(this.loaded) * 31) + Boolean.hashCode(this.loading)) * 31) + this.error.hashCode()) * 31;
            SecureApiClient.TaskState taskState = this.s;
            return hashCode + (taskState == null ? 0 : taskState.hashCode());
        }

        public String toString() {
            return "TaskSnapshot(loaded=" + this.loaded + ", loading=" + this.loading + ", error=" + this.error + ", s=" + this.s + ")";
        }

        public TaskSnapshot(boolean z, boolean z2, String error, SecureApiClient.TaskState taskState) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.loaded = z;
            this.loading = z2;
            this.error = error;
            this.s = taskState;
        }

        public /* synthetic */ TaskSnapshot(boolean z, boolean z2, String str, SecureApiClient.TaskState taskState, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? null : taskState);
        }

    }

    public final State<TaskSnapshot> getState() {
        return _state;
    }

    public final State<Integer> getPendingOnline() {
        return _pendingOnline;
    }

    public final void tick(int seconds) {
        if (seconds <= 0) {
            return;
        }
        AtomicInteger atomicInteger = pendingDelta;
        atomicInteger.addAndGet(seconds);
        _pendingOnline.setIntValue(atomicInteger.get());
    }

    public final Object sync(Context context, Continuation<? super TaskSnapshot> continuation) {
        return new TaskSnapshot(true, false, null, SecureApiClient.emptyTaskState());
    }

    public final Object ensureSynced(Context context, Continuation<? super TaskSnapshot> continuation) {
        MutableState<TaskSnapshot> mutableState = _state;
        mutableState.setValue(TaskSnapshot.copy$default(mutableState.getValue(), false, true, null, null, 13, null));
        return sync(context, continuation);
    }

    public final Object reportEvent(Context context, String str, Continuation<? super TaskSnapshot> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TaskCenterManager$reportEvent$2(context, str, null), continuation);
    }

    public final Object claim(Context context, String str, Continuation<? super TaskSnapshot> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TaskCenterManager$claim$2(context, str, null), continuation);
    }

    public final Object spin(Context context, Continuation<? super TaskSnapshot> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TaskCenterManager$spin$2(context, null), continuation);
    }

    public final Object openChest(Context context, Continuation<? super TaskSnapshot> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TaskCenterManager$openChest$2(context, null), continuation);
    }

    public final State<SecureApiClient.PromoState> getPromo() {
        return _promo;
    }

    public final Object syncPromo(Context context, Continuation<? super SecureApiClient.PromoState> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TaskCenterManager$syncPromo$2(context, null), continuation);
    }

    public final Object submitPromo(Context context, String str, String str2, String str3, String str4, Continuation<? super SecureApiClient.PromoState> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TaskCenterManager$submitPromo$2(context, str, str2, str3, str4, null), continuation);
    }

    public final Object withdrawPromo(Context context, Continuation<? super SecureApiClient.PromoState> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TaskCenterManager$withdrawPromo$2(context, null), continuation);
    }

    public final State<SecureApiClient.FeedbackState> getFeedback() {
        return _feedback;
    }

    public final Object syncFeedback(Context context, Continuation<? super SecureApiClient.FeedbackState> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TaskCenterManager$syncFeedback$2(context, null), continuation);
    }

    public final Object submitFeedback(Context context, String str, String str2, String str3, Continuation<? super SecureApiClient.FeedbackState> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TaskCenterManager$submitFeedback$2(context, str, str2, str3, null), continuation);
    }

    public final Object withdrawFeedback(Context context, String str, Continuation<? super SecureApiClient.FeedbackState> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TaskCenterManager$withdrawFeedback$2(context, str, null), continuation);
    }

    public final void warmUp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (warmedUp) {
            return;
        }
        warmedUp = true;
        Context applicationContext = context.getApplicationContext();
        try {
            MutableState<SecureApiClient.PromoState> mutableState = _promo;
            if (!mutableState.getValue().getLoaded()) {
                SecureApiClient secureApiClient = SecureApiClient.INSTANCE;
                Intrinsics.checkNotNull(applicationContext);
                SecureApiClient.PromoState loadCachedPromo = secureApiClient.loadCachedPromo(applicationContext);
                if (loadCachedPromo != null) {
                    mutableState.setValue(loadCachedPromo);
                }
            }
        } catch (Exception unused) {
        }
        try {
            MutableState<SecureApiClient.FeedbackState> mutableState2 = _feedback;
            if (mutableState2.getValue().getLoaded()) {
                return;
            }
            SecureApiClient secureApiClient2 = SecureApiClient.INSTANCE;
            Intrinsics.checkNotNull(applicationContext);
            SecureApiClient.FeedbackState loadCachedFeedback = secureApiClient2.loadCachedFeedback(applicationContext);
            if (loadCachedFeedback != null) {
                mutableState2.setValue(loadCachedFeedback);
            }
        } catch (Exception unused2) {
        }
    }

    public final Object prefetch(Context context, Continuation<? super Unit> continuation) {
        Object coroutineScope = CoroutineScopeKt.coroutineScope(new TaskCenterManager$prefetch$2(context, null), continuation);
        return coroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TaskSnapshot mutate(Context context, SecureApiClient.TaskState res, String fallback) {
        if (res == null) {
            MutableState<TaskSnapshot> mutableState = _state;
            mutableState.setValue(TaskSnapshot.copy$default(mutableState.getValue(), false, false, fallback, null, 9, null));
            return mutableState.getValue();
        }
        if (!Intrinsics.areEqual(res.getStatus(), "ok")) {
            MutableState<TaskSnapshot> mutableState2 = _state;
            TaskSnapshot value = mutableState2.getValue();
            String message = res.getMessage();
            mutableState2.setValue(TaskSnapshot.copy$default(value, false, false, StringsKt.isBlank(message) ? fallback : message, null, 9, null));
            return mutableState2.getValue();
        }
        applyState(context, res);
        return _state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyState(Context context, SecureApiClient.TaskState res) {
        persistSkins(context, res.getSkins());
        _state.setValue(new TaskSnapshot(true, false, "", res));
    }

    public final void persistSkins(Context context, List<String> skins) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(skins, "skins");
        try {
            context.getSharedPreferences(PREFS, 0).edit().putString(KEY_SKINS, CollectionsKt.joinToString$default(skins, ",", null, null, 0, null, null, 62, null)).apply();
        } catch (Exception unused) {
        }
    }

    public final boolean isSkinUnlocked(Context context, String id) {
        String str = "";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        SecureApiClient.TaskState s = _state.getValue().getS();
        List<String> skins = s != null ? s.getSkins() : null;
        if (skins != null) {
            return skins.contains(id);
        }
        try {
            String string = context.getSharedPreferences(PREFS, 0).getString(KEY_SKINS, "");
            if (string != null) {
                str = string;
            }
        } catch (Exception unused) {
        }
        List split$default = StringsKt.split$default((CharSequence) str, new char[]{','}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
        Iterator it = split$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        return arrayList.contains(id);
    }

    public final void clear() {
        _state.setValue(new TaskSnapshot(false, false, null, null, 15, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> readPending(Context context) {
        String str = "";
        try {
            String string = context.getSharedPreferences(PREFS, 0).getString(KEY_PENDING, "");
            if (string != null) {
                str = string;
            }
            List split$default = StringsKt.split$default((CharSequence) str, new char[]{','}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
            Iterator it = split$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (SetsKt.setOf((Object[]) new String[]{"launch", "inject", "share"}).contains((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writePending(Context context, List<String> list) {
        try {
            context.getSharedPreferences(PREFS, 0).edit().putString(KEY_PENDING, CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null)).apply();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enqueuePending(Context context, String event) {
        List<String> mutableList = CollectionsKt.toMutableList((Collection) readPending(context));
        if (mutableList.contains(event)) {
            return;
        }
        mutableList.add(event);
        writePending(context, mutableList);
    }
}
