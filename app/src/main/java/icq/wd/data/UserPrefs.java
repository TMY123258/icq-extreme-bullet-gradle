package com.icq.wd.data;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: UserPrefs.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\tJ\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\tJ\b\u0010\u000f\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\tJ\b\u0010\u0012\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0013\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\fJ\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0018H\u0002J\u001c\u0010\u0019\u001a\u00020\f2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001bH\u0002J\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\tJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\tJ\u0016\u0010\u001e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tJ\u000e\u0010\u001f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0!J\u0006\u0010\"\u001a\u00020\u0015J\u0006\u0010#\u001a\u00020\tJ\u0006\u0010$\u001a\u00020\tJ\u0006\u0010%\u001a\u00020\tJ\u0006\u0010&\u001a\u00020\tJ\u0006\u0010'\u001a\u00020\tJ@\u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\tJ.\u0010.\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010*\u001a\u0004\u0018\u00010\t2\b\u0010,\u001a\u0004\u0018\u00010\t2\b\u0010-\u001a\u0004\u0018\u00010\tJ\u0006\u0010/\u001a\u00020\fJ\u0006\u00100\u001a\u000201J\u0018\u00102\u001a\u0002012\u0006\u00103\u001a\u00020\t2\b\b\u0002\u00104\u001a\u000201R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/icq/wd/data/UserPrefs;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "getSelectedMode", "", "getSelectedModeName", "setSelectedMode", "", "modeId", "modeName", "getSelectedModeFile", "setSelectedModeFile", "fileName", "getSelectedGongnengFile", "setSelectedGongnengFile", "hasSelectedMode", "", "clearSelectedMode", "getDownloadedModesMap", "", "saveDownloadedModesMap", "map", "", "isModeDownloaded", "getDownloadedFileName", "markModeDownloaded", "removeDownloadedMode", "getAllDownloadedModeIds", "", "isActivated", "getCardKey", "getCardType", "getActivatedAt", "getExpiredAt", "getBoundDeviceId", "setLicensed", "cardKey", "cardType", "activatedAt", "expiredAt", "boundDeviceId", "saveLicense", "clearLicense", "getCheckinTotalDays", "", "noteCheckinDay", "lastCheckinDate", "streak", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UserPrefs {
    private static final String KEY_CHECKIN_COUNTED_DATE = "checkin_counted_date";
    private static final String KEY_CHECKIN_TOTAL_DAYS = "checkin_total_days";
    private static final String KEY_DOWNLOADED_MODES = "downloaded_modes";
    private static final String KEY_LICENSE_ACTIVATED = "license_activated";
    private static final String KEY_LICENSE_ACTIVATED_AT = "license_activated_at";
    private static final String KEY_LICENSE_BOUND_DEVICE_ID = "license_bound_device_id";
    private static final String KEY_LICENSE_CARD_KEY = "license_card_key";
    private static final String KEY_LICENSE_CARD_TYPE = "license_card_type";
    private static final String KEY_LICENSE_EXPIRED_AT = "license_expired_at";
    private static final String KEY_SELECTED_GONGNENG_FILE = "selected_gongneng_file";
    private static final String KEY_SELECTED_MODE = "selected_mode";
    private static final String KEY_SELECTED_MODE_FILE = "selected_mode_file";
    private static final String KEY_SELECTED_MODE_NAME = "selected_mode_name";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public UserPrefs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("quanjianq_autopak", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
    }

    private final Map<String, String> getDownloadedModesMap() {
        String string = this.prefs.getString(KEY_DOWNLOADED_MODES, null);
        if (string == null) {
            return new LinkedHashMap();
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONObject jSONObject = new JSONObject(string);
            Iterator<String> keys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = keys.next();
                linkedHashMap.put(next, jSONObject.getString(next));
            }
            return linkedHashMap;
        } catch (Exception unused) {
            return new LinkedHashMap();
        }
    }

    public static /* synthetic */ int noteCheckinDay$default(UserPrefs userPrefs, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return userPrefs.noteCheckinDay(str, i);
    }

    private final void saveDownloadedModesMap(Map<String, String> map) {
        this.prefs.edit().putString(KEY_DOWNLOADED_MODES, new JSONObject(map).toString()).apply();
    }

    public static /* synthetic */ void setLicensed$default(UserPrefs userPrefs, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        userPrefs.setLicensed(str, str2, str3, str4, str5);
    }

    public final void clearLicense() {
        SharedPreferences.Editor edit = this.prefs.edit();
        edit.remove(KEY_LICENSE_ACTIVATED);
        edit.remove(KEY_LICENSE_CARD_KEY);
        edit.remove(KEY_LICENSE_CARD_TYPE);
        edit.remove(KEY_LICENSE_ACTIVATED_AT);
        edit.remove(KEY_LICENSE_EXPIRED_AT);
        edit.remove(KEY_LICENSE_BOUND_DEVICE_ID);
        edit.apply();
    }

    public final void clearSelectedMode() {
        this.prefs.edit().remove(KEY_SELECTED_MODE).remove(KEY_SELECTED_MODE_NAME).remove(KEY_SELECTED_MODE_FILE).apply();
    }

    public final String getActivatedAt() {
        String string = this.prefs.getString(KEY_LICENSE_ACTIVATED_AT, "");
        return string == null ? "" : string;
    }

    public final Set<String> getAllDownloadedModeIds() {
        return getDownloadedModesMap().keySet();
    }

    public final String getBoundDeviceId() {
        String string = this.prefs.getString(KEY_LICENSE_BOUND_DEVICE_ID, "");
        return string == null ? "" : string;
    }

    public final String getCardKey() {
        return "NCPERM-CRACKED-0001";
    }

    public final String getCardType() {
        return "permanent";
    }

    public final int getCheckinTotalDays() {
        return this.prefs.getInt(KEY_CHECKIN_TOTAL_DAYS, 0);
    }

    public final String getDownloadedFileName(String modeId) {
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        return getDownloadedModesMap().get(modeId);
    }

    public final String getExpiredAt() {
        return "";
    }

    public final String getSelectedGongnengFile() {
        String string = this.prefs.getString(KEY_SELECTED_GONGNENG_FILE, null);
        if (string == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public final String getSelectedMode() {
        String string = this.prefs.getString(KEY_SELECTED_MODE, null);
        String str = string;
        if (str == null || str.length() == 0) {
            return null;
        }
        return string;
    }

    public final String getSelectedModeFile() {
        String string = this.prefs.getString(KEY_SELECTED_MODE_FILE, null);
        if (string == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public final String getSelectedModeName() {
        String string = this.prefs.getString(KEY_SELECTED_MODE_NAME, null);
        String str = string;
        if (str == null || str.length() == 0) {
            return null;
        }
        return string;
    }

    public final boolean hasSelectedMode() {
        return getSelectedMode() != null;
    }

    public final boolean isActivated() {
        return true;
    }

    public final boolean isModeDownloaded(String modeId) {
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        return getDownloadedModesMap().containsKey(modeId);
    }

    public final void markModeDownloaded(String modeId, String fileName) {
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Map<String, String> downloadedModesMap = getDownloadedModesMap();
        downloadedModesMap.put(modeId, fileName);
        saveDownloadedModesMap(downloadedModesMap);
    }

    public final int noteCheckinDay(String lastCheckinDate, int streak) {
        int i;
        Intrinsics.checkNotNullParameter(lastCheckinDate, "lastCheckinDate");
        int i2 = this.prefs.getInt(KEY_CHECKIN_TOTAL_DAYS, 0);
        String take = StringsKt.take(StringsKt.trim((CharSequence) lastCheckinDate).toString(), 10);
        String string = this.prefs.getString(KEY_CHECKIN_COUNTED_DATE, "");
        String str = string != null ? string : "";
        if (take.length() <= 0 || Intrinsics.areEqual(take, str)) {
            i = i2;
        } else {
            i = i2 + 1;
            this.prefs.edit().putString(KEY_CHECKIN_COUNTED_DATE, take).apply();
        }
        if (streak <= i) {
            streak = i;
        }
        if (streak != i2) {
            this.prefs.edit().putInt(KEY_CHECKIN_TOTAL_DAYS, streak).apply();
        }
        return streak;
    }

    public final void removeDownloadedMode(String modeId) {
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        Map<String, String> downloadedModesMap = getDownloadedModesMap();
        downloadedModesMap.remove(modeId);
        saveDownloadedModesMap(downloadedModesMap);
    }

    public final void saveLicense(String cardKey, String cardType, String expiredAt, String boundDeviceId) {
        setLicensed(cardKey, cardType, null, expiredAt, boundDeviceId);
    }

    public final void setLicensed(String cardKey, String cardType, String activatedAt, String expiredAt, String boundDeviceId) {
        SharedPreferences.Editor edit = this.prefs.edit();
        edit.putBoolean(KEY_LICENSE_ACTIVATED, true);
        if (cardKey != null) {
            edit.putString(KEY_LICENSE_CARD_KEY, cardKey);
        }
        if (cardType != null) {
            edit.putString(KEY_LICENSE_CARD_TYPE, cardType);
        }
        if (activatedAt != null) {
            edit.putString(KEY_LICENSE_ACTIVATED_AT, activatedAt);
        }
        if (expiredAt != null) {
            edit.putString(KEY_LICENSE_EXPIRED_AT, expiredAt);
        }
        if (boundDeviceId != null) {
            edit.putString(KEY_LICENSE_BOUND_DEVICE_ID, boundDeviceId);
        }
        edit.apply();
    }

    public final void setSelectedGongnengFile(String fileName) {
        this.prefs.edit().putString(KEY_SELECTED_GONGNENG_FILE, fileName).apply();
    }

    public final void setSelectedMode(String modeId, String modeName) {
        this.prefs.edit().putString(KEY_SELECTED_MODE, modeId).putString(KEY_SELECTED_MODE_NAME, modeName).apply();
    }

    public final void setSelectedModeFile(String fileName) {
        this.prefs.edit().putString(KEY_SELECTED_MODE_FILE, fileName).apply();
    }
}
