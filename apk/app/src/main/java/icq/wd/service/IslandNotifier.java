package com.icq.wd.service;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: IslandNotifier.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0005J(\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0005J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J(\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010\u0016\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/icq/wd/service/IslandNotifier;", "", "<init>", "()V", "TAG", "", "CHANNEL_ID", "NOTIFICATION_ID", "", "post", "", "context", "Landroid/content/Context;", "title", "content", "announcement", "build", "Landroid/app/Notification;", "createChannel", "buildNotification", "checkIslandEnabled", "", "buildFocusParamJson", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class IslandNotifier {
    public static final int $stable = 0;
    public static final String CHANNEL_ID = "star_island_recognition";
    public static final IslandNotifier INSTANCE = new IslandNotifier();
    public static final int NOTIFICATION_ID = 10010;
    private static final String TAG = "IslandNotifier";

    private IslandNotifier() {
    }

    public static /* synthetic */ void post$default(IslandNotifier islandNotifier, Context context, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = "";
        }
        islandNotifier.post(context, str, str2, str3);
    }

    public final void post(Context context, String title, String content, String announcement) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(announcement, "announcement");
        try {
            createChannel(context);
            Notification buildNotification = buildNotification(context, title, content, announcement);
            Object systemService = context.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).notify(NOTIFICATION_ID, buildNotification);
        } catch (Exception e) {
            Log.e(TAG, "发送通知失败", e);
        }
    }

    public static /* synthetic */ Notification build$default(IslandNotifier islandNotifier, Context context, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = "";
        }
        return islandNotifier.build(context, str, str2, str3);
    }

    public final Notification build(Context context, String title, String content, String announcement) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(announcement, "announcement");
        createChannel(context);
        return buildNotification(context, title, content, announcement);
    }

    private final void createChannel(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel(CHANNEL_ID);
        if (notificationChannel == null || notificationChannel.getImportance() != 4) {
            NotificationChannel notificationChannel2 = new NotificationChannel(CHANNEL_ID, "超级岛通知", 4);
            notificationChannel2.setDescription("用于显示在小米超级岛上的通知");
            notificationManager.createNotificationChannel(notificationChannel2);
        }
    }

    private final Notification buildNotification(Context context, String title, String content, String announcement) {
        PendingIntent activity = PendingIntent.getActivity(context, 0, context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()), 201326592);
        boolean equals = StringsKt.equals(Build.MANUFACTURER, "Xiaomi", true);
        boolean checkIslandEnabled = checkIslandEnabled();
        Log.i(TAG, "buildNotification: isXiaomi=" + equals + ", isIslandEnabled=" + checkIslandEnabled);
        Notification.Builder addAction = new Notification.Builder(context, CHANNEL_ID).setSmallIcon(R.drawable.ic_popup_reminder).setContentTitle(title).setContentText(content).setContentIntent(activity).setOngoing(true).setShowWhen(true).setCategory(NotificationCompat.CATEGORY_MESSAGE).setVisibility(1).addAction(new Notification.Action.Builder(R.drawable.ic_menu_view, "显示/隐藏", PendingIntent.getBroadcast(context, 3311, new Intent(FloatingBallService.ACTION_TOGGLE_BALL).setPackage(context.getPackageName()), 201326592)).build()).addAction(new Notification.Action.Builder(R.drawable.ic_menu_agenda, "一键注入", PendingIntent.getBroadcast(context, 3312, new Intent("com.icq.wd.action.QUICK_INJECT").setPackage(context.getPackageName()), 201326592)).build());
        Intrinsics.checkNotNullExpressionValue(addAction, "addAction(...)");
        if (equals && checkIslandEnabled) {
            Bundle bundle = new Bundle();
            String buildFocusParamJson = buildFocusParamJson(title, content, announcement);
            Log.i(TAG, "miui.focus.param = " + buildFocusParamJson);
            bundle.putString("miui.focus.param", buildFocusParamJson);
            addAction.setExtras(bundle);
        }
        Notification build = addAction.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    private final boolean checkIslandEnabled() {
        try {
            Object invoke = Class.forName("android.os.SystemProperties").getDeclaredMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, "persist.sys.feature.island", false);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) invoke).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    private final String buildFocusParamJson(String title, String content, String announcement) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protocol", 3);
        jSONObject.put("business", "quanjianq_autopak");
        jSONObject.put("updatable", true);
        jSONObject.put("ticker", content);
        jSONObject.put("enableFloat", true);
        jSONObject.put("isShowNotification", true);
        jSONObject.put("islandFirstFloat", true);
        jSONObject.put("showSmallIcon", true);
        jSONObject.put("hideDeco", false);
        jSONObject.put("cancel", true);
        jSONObject.put("timeout", JSONObject.NULL);
        jSONObject.put("aodTitle", title);
        if (announcement.length() > 0) {
            content = announcement;
        }
        jSONObject.put("aodContent", content);
        jSONObject.put("actions", new JSONArray());
        jSONObject.put("islandProperty", 1);
        jSONObject.put("islandPriority", 2);
        jSONObject.put("needCloseAnimation", true);
        jSONObject.put("islandOrder", false);
        jSONObject.put("dismissIsland", true);
        jSONObject.put("maxSize", false);
        jSONObject.put("expandedTime", JSONObject.NULL);
        jSONObject.put("highlightColor", "#00000000");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, 1);
        jSONObject2.put("outEffectColor", "#00000000");
        jSONObject.put("paramIsland", jSONObject2);
        String jSONObject3 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject3, "toString(...)");
        return jSONObject3;
    }
}
