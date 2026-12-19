package com.icq.wd.components;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AvatarFrame.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\nJ\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/icq/wd/components/AvatarFrameStore;", "", "<init>", "()V", "KEY_AVATAR_FRAME", "", "PREFS_APP", "PREFS_FLOAT", "_selected", "Landroidx/compose/runtime/MutableState;", "Lcom/icq/wd/components/AvatarFrameStyle;", "attached", "", "current", "context", "Landroid/content/Context;", "set", "", TtmlNode.TAG_STYLE, "attach", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AvatarFrameStore {
    private static final String KEY_AVATAR_FRAME = "avatar_frame";
    private static final String PREFS_APP = "quanjianq_autopak";
    private static final String PREFS_FLOAT = "float_prefs";
    private static boolean attached;
    public static final AvatarFrameStore INSTANCE = new AvatarFrameStore();
    private static final MutableState<AvatarFrameStyle> _selected = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AvatarFrameStyle.NONE, null, 2, null);
    public static final int $stable = 8;

    private AvatarFrameStore() {
    }

    public final AvatarFrameStyle current(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        attach(context);
        return _selected.getValue();
    }

    public final void set(Context context, AvatarFrameStyle style) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(style, "style");
        attach(context);
        _selected.setValue(style);
        context.getApplicationContext().getSharedPreferences(PREFS_APP, 0).edit().putString(KEY_AVATAR_FRAME, style.getId()).apply();
        context.getApplicationContext().getSharedPreferences(PREFS_FLOAT, 0).edit().putString(KEY_AVATAR_FRAME, style.getId()).apply();
    }

    private final void attach(Context context) {
        String string;
        if (attached) {
            return;
        }
        attached = true;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREFS_APP, 0);
        if (sharedPreferences.contains(KEY_AVATAR_FRAME)) {
            string = sharedPreferences.getString(KEY_AVATAR_FRAME, null);
        } else {
            string = context.getApplicationContext().getSharedPreferences(PREFS_FLOAT, 0).getString(KEY_AVATAR_FRAME, null);
        }
        _selected.setValue(AvatarFrameStyle.INSTANCE.fromId(string));
    }
}
