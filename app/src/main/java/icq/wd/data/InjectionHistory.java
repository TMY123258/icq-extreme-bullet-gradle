package com.icq.wd.data;

import android.content.Context;
import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: InjectionHistory.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\bJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0014H\u0002J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/icq/wd/data/InjectionHistory;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_HISTORY", "MAX_RECORDS", "", "addRecord", "", "context", "Landroid/content/Context;", "schemeId", "subLabel", "success", "", "fileCount", "getRecords", "", "Lcom/icq/wd/data/InjectionHistory$Record;", "clear", "getTodayCount", "getWeekCount", "getSuccessRate", "recordToJson", "Lorg/json/JSONObject;", "record", "jsonToRecord", "json", "Record", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InjectionHistory {
    public static final int $stable = 0;
    public static final InjectionHistory INSTANCE = new InjectionHistory();
    private static final String KEY_HISTORY = "inject_history";
    private static final int MAX_RECORDS = 50;
    private static final String PREFS_NAME = "quanjianq_autopak";

    private InjectionHistory() {
    }

    /* compiled from: InjectionHistory.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003JG\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u000bHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000f¨\u0006'"}, d2 = {"Lcom/icq/wd/data/InjectionHistory$Record;", "", "schemeId", "", "schemeName", "subLabel", "timestamp", "", "success", "", "fileCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZI)V", "getSchemeId", "()Ljava/lang/String;", "getSchemeName", "getSubLabel", "getTimestamp", "()J", "getSuccess", "()Z", "getFileCount", "()I", "displayTime", "getDisplayTime", "displayName", "getDisplayName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Record {
        public static final int $stable = 0;
        private final int fileCount;
        private final String schemeId;
        private final String schemeName;
        private final String subLabel;
        private final boolean success;
        private final long timestamp;

        public static /* synthetic */ Record copy$default(Record record, String str, String str2, String str3, long j, boolean z, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = record.schemeId;
            }
            if ((i2 & 2) != 0) {
                str2 = record.schemeName;
            }
            if ((i2 & 4) != 0) {
                str3 = record.subLabel;
            }
            if ((i2 & 8) != 0) {
                j = record.timestamp;
            }
            if ((i2 & 16) != 0) {
                z = record.success;
            }
            if ((i2 & 32) != 0) {
                i = record.fileCount;
            }
            long j2 = j;
            String str4 = str3;
            return record.copy(str, str2, str4, j2, z, i);
        }

        /* renamed from: component1, reason: from getter */
        public final String getSchemeId() {
            return this.schemeId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSchemeName() {
            return this.schemeName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSubLabel() {
            return this.subLabel;
        }

        /* renamed from: component4, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* renamed from: component6, reason: from getter */
        public final int getFileCount() {
            return this.fileCount;
        }

        public final Record copy(String schemeId, String schemeName, String subLabel, long timestamp, boolean success, int fileCount) {
            Intrinsics.checkNotNullParameter(schemeId, "schemeId");
            Intrinsics.checkNotNullParameter(schemeName, "schemeName");
            return new Record(schemeId, schemeName, subLabel, timestamp, success, fileCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Record)) {
                return false;
            }
            Record record = (Record) other;
            return Intrinsics.areEqual(this.schemeId, record.schemeId) && Intrinsics.areEqual(this.schemeName, record.schemeName) && Intrinsics.areEqual(this.subLabel, record.subLabel) && this.timestamp == record.timestamp && this.success == record.success && this.fileCount == record.fileCount;
        }

        public int hashCode() {
            int hashCode = ((this.schemeId.hashCode() * 31) + this.schemeName.hashCode()) * 31;
            String str = this.subLabel;
            return ((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.timestamp)) * 31) + Boolean.hashCode(this.success)) * 31) + Integer.hashCode(this.fileCount);
        }

        public String toString() {
            return "Record(schemeId=" + this.schemeId + ", schemeName=" + this.schemeName + ", subLabel=" + this.subLabel + ", timestamp=" + this.timestamp + ", success=" + this.success + ", fileCount=" + this.fileCount + ")";
        }

        public Record(String schemeId, String schemeName, String str, long j, boolean z, int i) {
            Intrinsics.checkNotNullParameter(schemeId, "schemeId");
            Intrinsics.checkNotNullParameter(schemeName, "schemeName");
            this.schemeId = schemeId;
            this.schemeName = schemeName;
            this.subLabel = str;
            this.timestamp = j;
            this.success = z;
            this.fileCount = i;
        }

        public /* synthetic */ Record(String str, String str2, String str3, long j, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? null : str3, j, z, (i2 & 32) != 0 ? 1 : i);
        }

        public final String getDisplayTime() {
            String format = new SimpleDateFormat("MM/dd HH:mm", Locale.getDefault()).format(new Date(this.timestamp));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public final String getDisplayName() {
            String str = this.subLabel;
            String str2 = this.schemeName;
            return str != null ? str2 + " [" + str + "]" : str2;
        }
    }

    public static /* synthetic */ void addRecord$default(InjectionHistory injectionHistory, Context context, String str, String str2, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i2 & 16) != 0) {
            i = 1;
        }
        injectionHistory.addRecord(context, str, str3, z, i);
    }

    public final void addRecord(Context context, String schemeId, String subLabel, boolean success, int fileCount) {
        Object obj;
        String name;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemeId, "schemeId");
        Iterator<T> it = ModelsKt.getSchemeList().iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (Intrinsics.areEqual(((SchemeItem) obj).getId(), schemeId)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        SchemeItem schemeItem = (SchemeItem) obj;
        Record record = new Record(schemeId, (schemeItem == null || (name = schemeItem.getName()) == null) ? schemeId : name, subLabel, System.currentTimeMillis(), success, fileCount);
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0);
        String string = sharedPreferences.getString(KEY_HISTORY, "[]");
        String str = string != null ? string : "[]";
        try {
            try {
                JSONArray jSONArray = new JSONArray(str);
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put(recordToJson(record));
                int length = jSONArray.length();
                int i = 1;
                for (int i2 = 0; i2 < length && i < 50; i2++) {
                    jSONArray2.put(jSONArray.get(i2));
                    i++;
                }
                sharedPreferences.edit().putString(KEY_HISTORY, jSONArray2.toString()).apply();
            } catch (Exception unused) {
                JSONArray jSONArray3 = new JSONArray();
                jSONArray3.put(recordToJson(record));
                sharedPreferences.edit().putString(KEY_HISTORY, jSONArray3.toString()).apply();
            }
        } catch (Exception unused2) {
            sharedPreferences.edit().putString("inject_history_corrupt", str).apply();
            JSONArray jSONArray32 = new JSONArray();
            jSONArray32.put(recordToJson(record));
            sharedPreferences.edit().putString(KEY_HISTORY, jSONArray32.toString()).apply();
        }
    }

    public final List<Record> getRecords(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getSharedPreferences(PREFS_NAME, 0).getString(KEY_HISTORY, "[]");
        try {
            JSONArray jSONArray = new JSONArray(string != null ? string : "[]");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                arrayList.add(jsonToRecord(jSONObject));
            }
            return arrayList;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final void clear(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS_NAME, 0).edit().remove(KEY_HISTORY).apply();
    }

    public final int getTodayCount(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Calendar calendar = Calendar.getInstance();
        int i = 0;
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        List<Record> records = getRecords(context);
        if ((records instanceof Collection) && records.isEmpty()) {
            return 0;
        }
        Iterator<T> it = records.iterator();
        while (it.hasNext()) {
            if (((Record) it.next()).getTimestamp() >= timeInMillis && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    public final int getWeekCount(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Calendar calendar = Calendar.getInstance();
        calendar.set(7, calendar.getFirstDayOfWeek());
        int i = 0;
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        List<Record> records = getRecords(context);
        if ((records instanceof Collection) && records.isEmpty()) {
            return 0;
        }
        Iterator<T> it = records.iterator();
        while (it.hasNext()) {
            if (((Record) it.next()).getTimestamp() >= timeInMillis && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    public final int getSuccessRate(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<Record> records = getRecords(context);
        int i = 0;
        if (records.isEmpty()) {
            return 0;
        }
        List<Record> list = records;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Record) it.next()).getSuccess() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return (int) ((i * 100.0f) / records.size());
    }

    private final JSONObject recordToJson(Record record) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("schemeId", record.getSchemeId());
        jSONObject.put("schemeName", record.getSchemeName());
        String subLabel = record.getSubLabel();
        if (subLabel == null) {
            subLabel = "";
        }
        jSONObject.put("subLabel", subLabel);
        jSONObject.put("timestamp", record.getTimestamp());
        jSONObject.put("success", record.getSuccess());
        jSONObject.put("fileCount", record.getFileCount());
        return jSONObject;
    }

    private final Record jsonToRecord(JSONObject json) {
        String optString = json.optString("schemeId", "");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        String optString2 = json.optString("schemeName", "");
        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        String optString3 = json.optString("subLabel", "");
        if (StringsKt.isBlank(optString3)) {
            optString3 = null;
        }
        return new Record(optString, optString2, optString3, json.optLong("timestamp", 0L), json.optBoolean("success", false), json.optInt("fileCount", 1));
    }
}
