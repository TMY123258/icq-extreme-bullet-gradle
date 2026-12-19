package com.icq.wd.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: ServerEcho.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/icq/wd/service/ServerEcho;", "", "<init>", "()V", "PREFS", "", "K_SYNC", "K_LATEST", "K_URL", "K_BODY", "feed", "", "context", "Landroid/content/Context;", "json", "Lorg/json/JSONObject;", "hold", "", "url", TtmlNode.TAG_BODY, "localVc", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ServerEcho {
    public static final int $stable = 0;
    public static final ServerEcho INSTANCE = new ServerEcho();
    private static final String K_BODY = "echo_body";
    private static final String K_LATEST = "echo_latest";
    private static final String K_SYNC = "echo_sync";
    private static final String K_URL = "echo_url";
    private static final String PREFS = "quanjianq_autopak";

    private ServerEcho() {
    }

    private final int localVc(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return Build.VERSION.SDK_INT >= 28 ? (int) packageInfo.getLongVersionCode() : packageInfo.versionCode;
        } catch (Exception unused) {
            return 1;
        }
    }

    public final String body(Context context) {
        return "欢迎使用ICQ极致子弹中心在这里你的子弹会变得极致面对敌人再也不会畏惧";
    }

    public final void feed(Context context, JSONObject json) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            SharedPreferences.Editor putBoolean = context.getSharedPreferences(PREFS, 0).edit().putInt(K_SYNC, json.optInt("sync", 0)).putInt(K_LATEST, json.optInt("latestVersionCode", 0)).putBoolean("strict_mode", json.optBoolean("strictMode", false));
            if (json.has("downloadUrl")) {
                putBoolean.putString(K_URL, json.optString("downloadUrl", ""));
            }
            if (json.has("forceUpdateContent")) {
                putBoolean.putString(K_BODY, json.optString("forceUpdateContent", ""));
            }
            putBoolean.apply();
        } catch (Exception unused) {
        }
    }

    public final boolean hold(Context context) {
        String str = "";
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
            if (sharedPreferences.getInt(K_SYNC, 0) <= 0) {
                return false;
            }
            String string = sharedPreferences.getString(K_URL, "");
            if (string != null) {
                str = string;
            }
            if (StringsKt.isBlank(str)) {
                return false;
            }
            int i = sharedPreferences.getInt(K_LATEST, 0);
            if (i > 0) {
                return localVc(context) < i;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final String url(Context context) {
        return "";
    }
}
