package com.icq.wd.ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import com.icq.wd.service.FloatingBallService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuickSettingsTile.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0002¨\u0006\t"}, d2 = {"Lcom/icq/wd/ui/QuickSettingsTile;", "Landroid/service/quicksettings/TileService;", "<init>", "()V", "onStartListening", "", "onClick", "refreshTile", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class QuickSettingsTile extends TileService {
    public static final String ACTION_QUICK_INJECT = "com.icq.wd.action.QUICK_INJECT";
    private static final String BALL_PREFS = "float_prefs";
    private static final String BALL_VISIBLE_KEY = "ball_visible";
    public static final String SCHEME_EXTRA = "scheme";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // android.service.quicksettings.TileService
    public void onStartListening() {
        super.onStartListening();
        refreshTile();
    }

    @Override // android.service.quicksettings.TileService
    public void onClick() {
        super.onClick();
        Intent intent = new Intent("com.icq.wd.action.QUICK_INJECT");
        intent.setPackage(getPackageName());
        intent.putExtra(SCHEME_EXTRA, "");
        try {
            sendBroadcast(intent);
        } catch (Exception unused) {
        }
        refreshTile();
    }

    private final void refreshTile() {
        boolean z;
        boolean z2;
        Tile qsTile = getQsTile();
        if (qsTile == null) {
            return;
        }
        try {
            z = FloatingBallService.INSTANCE.isRunning();
        } catch (Exception unused) {
            z = false;
        }
        int i = 1;
        try {
            z2 = getSharedPreferences(BALL_PREFS, 0).getBoolean(BALL_VISIBLE_KEY, true);
        } catch (Exception unused2) {
            z2 = true;
        }
        if (z && z2) {
            i = 2;
        }
        qsTile.setState(i);
        qsTile.setLabel("快捷注入");
        if (Build.VERSION.SDK_INT >= 29) {
            qsTile.setSubtitle(z ? "上次方案" : "服务未运行");
        }
        try {
            qsTile.updateTile();
        } catch (Exception unused3) {
        }
    }

    /* compiled from: QuickSettingsTile.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/icq/wd/ui/QuickSettingsTile$Companion;", "", "<init>", "()V", "ACTION_QUICK_INJECT", "", "SCHEME_EXTRA", "BALL_PREFS", "BALL_VISIBLE_KEY", "requestTileUpdate", "", "context", "Landroid/content/Context;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void requestTileUpdate(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                TileService.requestListeningState(context.getApplicationContext(), new ComponentName(context.getApplicationContext(), (Class<?>) QuickSettingsTile.class));
            } catch (Exception unused) {
            }
        }
    }
}
