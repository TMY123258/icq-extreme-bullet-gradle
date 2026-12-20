package com.icq.wd.service;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.icq.wd.MainActivity;
import com.icq.wd.service.FirewallService;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: FirewallService.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\"\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¨\u0006\u0019"}, d2 = {"Lcom/icq/wd/service/FirewallService;", "Landroid/net/VpnService;", "<init>", "()V", "onCreate", "", "onStartCommand", "", "intent", "Landroid/content/Intent;", "flags", "startId", "onDestroy", "createNotification", "Landroid/app/Notification;", "startVpn", "vpnLoop", "fd", "Landroid/os/ParcelFileDescriptor;", "shouldBlock", "", "port", "proto", "", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FirewallService extends VpnService {
    private static final String PRIVATE_VLAN = "10.0.0.2";
    private static final String PRIVATE_VLAN_ROUTE = "0.0.0.0";
    private static final String TAG = "FirewallSvc";
    private static final int VPN_MTU = 1500;
    private static boolean running;
    private static ParcelFileDescriptor vpnInterface;
    private static Thread vpnThread;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final AtomicInteger blockedCount = new AtomicInteger(0);
    private static List<Companion.FilterRule> rules = CollectionsKt.emptyList();

    /* compiled from: FirewallService.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0015\u001a\u00020\u0007J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u001c\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/icq/wd/service/FirewallService$Companion;", "", "<init>", "()V", "TAG", "", "VPN_MTU", "", "PRIVATE_VLAN", "PRIVATE_VLAN_ROUTE", "vpnInterface", "Landroid/os/ParcelFileDescriptor;", "running", "", "vpnThread", "Ljava/lang/Thread;", "blockedCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "rules", "", "Lcom/icq/wd/service/FirewallService$Companion$FilterRule;", "getBlockedCount", "loadRules", "context", "Landroid/content/Context;", TtmlNode.START, "", "stop", "isRunning", "FilterRule", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getBlockedCount() {
            return FirewallService.blockedCount.get();
        }

        /* compiled from: FirewallService.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003Jm\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0013\u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014¨\u0006,"}, d2 = {"Lcom/icq/wd/service/FirewallService$Companion$FilterRule;", "", "appName", "", "port", "", "proto", "mobile", "wifi", "server", "serverStrType", "isCustom", "", "pkg1Name", "priority", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)V", "getAppName", "()Ljava/lang/String;", "getPort", "()I", "getProto", "getMobile", "getWifi", "getServer", "getServerStrType", "()Z", "getPkg1Name", "getPriority", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FilterRule {
            public static final int $stable = 0;
            private final String appName;
            private final boolean isCustom;
            private final String mobile;
            private final String pkg1Name;
            private final int port;
            private final int priority;
            private final String proto;
            private final String server;
            private final String serverStrType;
            private final String wifi;

            public static /* synthetic */ FilterRule copy$default(FilterRule filterRule, String str, int i, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = filterRule.appName;
                }
                if ((i3 & 2) != 0) {
                    i = filterRule.port;
                }
                if ((i3 & 4) != 0) {
                    str2 = filterRule.proto;
                }
                if ((i3 & 8) != 0) {
                    str3 = filterRule.mobile;
                }
                if ((i3 & 16) != 0) {
                    str4 = filterRule.wifi;
                }
                if ((i3 & 32) != 0) {
                    str5 = filterRule.server;
                }
                if ((i3 & 64) != 0) {
                    str6 = filterRule.serverStrType;
                }
                if ((i3 & 128) != 0) {
                    z = filterRule.isCustom;
                }
                if ((i3 & 256) != 0) {
                    str7 = filterRule.pkg1Name;
                }
                if ((i3 & 512) != 0) {
                    i2 = filterRule.priority;
                }
                String str8 = str7;
                int i4 = i2;
                String str9 = str6;
                boolean z2 = z;
                String str10 = str4;
                String str11 = str5;
                return filterRule.copy(str, i, str2, str3, str10, str11, str9, z2, str8, i4);
            }

            /* renamed from: component1, reason: from getter */
            public final String getAppName() {
                return this.appName;
            }

            /* renamed from: component10, reason: from getter */
            public final int getPriority() {
                return this.priority;
            }

            /* renamed from: component2, reason: from getter */
            public final int getPort() {
                return this.port;
            }

            /* renamed from: component3, reason: from getter */
            public final String getProto() {
                return this.proto;
            }

            /* renamed from: component4, reason: from getter */
            public final String getMobile() {
                return this.mobile;
            }

            /* renamed from: component5, reason: from getter */
            public final String getWifi() {
                return this.wifi;
            }

            /* renamed from: component6, reason: from getter */
            public final String getServer() {
                return this.server;
            }

            /* renamed from: component7, reason: from getter */
            public final String getServerStrType() {
                return this.serverStrType;
            }

            /* renamed from: component8, reason: from getter */
            public final boolean getIsCustom() {
                return this.isCustom;
            }

            /* renamed from: component9, reason: from getter */
            public final String getPkg1Name() {
                return this.pkg1Name;
            }

            public final FilterRule copy(String appName, int port, String proto, String mobile, String wifi, String server, String serverStrType, boolean isCustom, String pkg1Name, int priority) {
                Intrinsics.checkNotNullParameter(appName, "appName");
                Intrinsics.checkNotNullParameter(proto, "proto");
                Intrinsics.checkNotNullParameter(mobile, "mobile");
                Intrinsics.checkNotNullParameter(wifi, "wifi");
                Intrinsics.checkNotNullParameter(server, "server");
                Intrinsics.checkNotNullParameter(serverStrType, "serverStrType");
                Intrinsics.checkNotNullParameter(pkg1Name, "pkg1Name");
                return new FilterRule(appName, port, proto, mobile, wifi, server, serverStrType, isCustom, pkg1Name, priority);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FilterRule)) {
                    return false;
                }
                FilterRule filterRule = (FilterRule) other;
                return Intrinsics.areEqual(this.appName, filterRule.appName) && this.port == filterRule.port && Intrinsics.areEqual(this.proto, filterRule.proto) && Intrinsics.areEqual(this.mobile, filterRule.mobile) && Intrinsics.areEqual(this.wifi, filterRule.wifi) && Intrinsics.areEqual(this.server, filterRule.server) && Intrinsics.areEqual(this.serverStrType, filterRule.serverStrType) && this.isCustom == filterRule.isCustom && Intrinsics.areEqual(this.pkg1Name, filterRule.pkg1Name) && this.priority == filterRule.priority;
            }

            public int hashCode() {
                return (((((((((((((((((this.appName.hashCode() * 31) + Integer.hashCode(this.port)) * 31) + this.proto.hashCode()) * 31) + this.mobile.hashCode()) * 31) + this.wifi.hashCode()) * 31) + this.server.hashCode()) * 31) + this.serverStrType.hashCode()) * 31) + Boolean.hashCode(this.isCustom)) * 31) + this.pkg1Name.hashCode()) * 31) + Integer.hashCode(this.priority);
            }

            public String toString() {
                return "FilterRule(appName=" + this.appName + ", port=" + this.port + ", proto=" + this.proto + ", mobile=" + this.mobile + ", wifi=" + this.wifi + ", server=" + this.server + ", serverStrType=" + this.serverStrType + ", isCustom=" + this.isCustom + ", pkg1Name=" + this.pkg1Name + ", priority=" + this.priority + ")";
            }

            public FilterRule(String appName, int i, String proto, String mobile, String wifi, String server, String serverStrType, boolean z, String pkg1Name, int i2) {
                Intrinsics.checkNotNullParameter(appName, "appName");
                Intrinsics.checkNotNullParameter(proto, "proto");
                Intrinsics.checkNotNullParameter(mobile, "mobile");
                Intrinsics.checkNotNullParameter(wifi, "wifi");
                Intrinsics.checkNotNullParameter(server, "server");
                Intrinsics.checkNotNullParameter(serverStrType, "serverStrType");
                Intrinsics.checkNotNullParameter(pkg1Name, "pkg1Name");
                this.appName = appName;
                this.port = i;
                this.proto = proto;
                this.mobile = mobile;
                this.wifi = wifi;
                this.server = server;
                this.serverStrType = serverStrType;
                this.isCustom = z;
                this.pkg1Name = pkg1Name;
                this.priority = i2;
            }

            public final boolean isCustom() {
                return this.isCustom;
            }

        }

        public final List<FilterRule> loadRules(Context context) {
            String str = "*";
            String str2 = "none";
            Intrinsics.checkNotNullParameter(context, "context");
            ArrayList arrayList = new ArrayList();
            try {
                InputStream open = context.getAssets().open("filters.json");
                Intrinsics.checkNotNullExpressionValue(open, "open(...)");
                JSONArray jSONArray = new JSONObject(TextStreamsKt.readText(new BufferedReader(new InputStreamReader(open)))).getJSONArray("filters");
                int length = jSONArray.length();
                int i = 0;
                while (i < length) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String optString = jSONObject.optString("appName", "");
                    Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
                    int optInt = jSONObject.optInt("port", -1);
                    String optString2 = jSONObject.optString("proto", "tcp");
                    Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
                    String optString3 = jSONObject.optString("mobile", str2);
                    Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
                    String optString4 = jSONObject.optString("wifi", str2);
                    Intrinsics.checkNotNullExpressionValue(optString4, "optString(...)");
                    String optString5 = jSONObject.optString("server", str);
                    Intrinsics.checkNotNullExpressionValue(optString5, "optString(...)");
                    String str3 = str2;
                    String optString6 = jSONObject.optString("serverStrType", "ip4");
                    Intrinsics.checkNotNullExpressionValue(optString6, "optString(...)");
                    boolean optBoolean = jSONObject.optBoolean("isCustom", false);
                    String optString7 = jSONObject.optString("pkg1Name", str);
                    Intrinsics.checkNotNullExpressionValue(optString7, "optString(...)");
                    String str4 = str;
                    arrayList.add(new FilterRule(optString, optInt, optString2, optString3, optString4, optString5, optString6, optBoolean, optString7, jSONObject.optInt("priority", 0)));
                    i++;
                    str = str4;
                    str2 = str3;
                }
            } catch (Exception e) {
                Log.e(FirewallService.TAG, "loadRules error", e);
            }
            return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.icq.wd.service.FirewallService$Companion$loadRules$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(Object t, Object t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((FirewallService.Companion.FilterRule) t2).getPriority()), Integer.valueOf(((FirewallService.Companion.FilterRule) t).getPriority()));
                }
            });
        }

        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (FirewallService.running) {
                return;
            }
            FirewallService.rules = loadRules(context);
            Log.i(FirewallService.TAG, "Loaded " + FirewallService.rules.size() + " filter rules");
            FirewallService.blockedCount.set(0);
            context.startForegroundService(new Intent(context, (Class<?>) FirewallService.class));
        }

        public final void stop(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            FirewallService.running = false;
            Thread thread = FirewallService.vpnThread;
            if (thread != null) {
                thread.interrupt();
            }
            FirewallService.vpnThread = null;
            try {
                ParcelFileDescriptor parcelFileDescriptor = FirewallService.vpnInterface;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                }
            } catch (Exception unused) {
            }
            FirewallService.vpnInterface = null;
            try {
                context.stopService(new Intent(context, (Class<?>) FirewallService.class));
            } catch (Exception unused2) {
            }
        }

        public final boolean isRunning() {
            return FirewallService.running;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        List<Companion.FilterRule> loadRules = INSTANCE.loadRules(this);
        rules = loadRules;
        Log.i(TAG, "onCreate: 重新加载 " + loadRules.size() + " 条规则");
        startForeground(1002, createNotification());
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        startVpn();
        return 1;
    }

    @Override // android.app.Service
    public void onDestroy() {
        running = false;
        Thread thread = vpnThread;
        if (thread != null) {
            thread.interrupt();
        }
        try {
            ParcelFileDescriptor parcelFileDescriptor = vpnInterface;
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.close();
            }
        } catch (Exception unused) {
        }
        super.onDestroy();
    }

    private final Notification createNotification() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("firewall_svc", "防封防火墙", 2);
            notificationChannel.setDescription("防火墙规则");
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
        FirewallService firewallService = this;
        Notification build = new Notification.Builder(firewallService, "firewall_svc").setContentTitle("防封防火墙").setContentText("运行中 | 已拦截 " + blockedCount.get() + " 条").setSmallIcon(R.drawable.ic_menu_manage).setContentIntent(PendingIntent.getActivity(firewallService, 0, new Intent(firewallService, (Class<?>) MainActivity.class), 201326592)).setOngoing(true).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    private final void startVpn() {
        running = false;
        Thread thread = vpnThread;
        vpnThread = null;
        if (thread != null) {
            thread.interrupt();
        }
        try {
            ParcelFileDescriptor parcelFileDescriptor = vpnInterface;
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.close();
            }
        } catch (Exception unused) {
        }
        vpnInterface = null;
        try {
            VpnService.Builder builder = new VpnService.Builder(this);
            builder.setSession("ICQ防");
            builder.setMtu(1500);
            builder.addAddress(PRIVATE_VLAN, 24);
            builder.addRoute(PRIVATE_VLAN_ROUTE, 0);
            builder.setBlocking(true);
            final ParcelFileDescriptor establish = builder.establish();
            vpnInterface = establish;
            if (establish == null) {
                Log.e(TAG, "VPN establish returned null - 设备可能不支持VPN");
                stopSelf();
            } else {
                running = true;
                Log.i(TAG, "VPN建立成功，启动拦截线程");
                Thread thread2 = new Thread(new Runnable() { // from class: com.icq.wd.service.FirewallService$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FirewallService.this.vpnLoop(establish);
                    }
                }, "FirewallVPN");
                thread2.start();
                vpnThread = thread2;
            }
        } catch (Exception e) {
            Log.e(TAG, "VPN建立异常: " + e.getMessage(), e);
            running = false;
            try {
                ParcelFileDescriptor parcelFileDescriptor2 = vpnInterface;
                if (parcelFileDescriptor2 != null) {
                    parcelFileDescriptor2.close();
                }
            } catch (Exception unused2) {
            }
            vpnInterface = null;
            stopSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vpnLoop(ParcelFileDescriptor fd) {
        int i;
        StringBuilder sb;
        int read;
        try {
            try {
                Intrinsics.checkNotNull(fd);
                FileInputStream fileInputStream = new FileInputStream(fd.getFileDescriptor());
                FileOutputStream fileOutputStream = new FileOutputStream(fd.getFileDescriptor());
                ByteBuffer allocate = ByteBuffer.allocate(1500);
                while (running && vpnInterface == fd) {
                    try {
                        allocate.clear();
                        read = fileInputStream.getChannel().read(allocate);
                    } catch (InterruptedIOException unused) {
                    } catch (Exception e) {
                        if (!running || vpnInterface != fd) {
                            break;
                        } else {
                            Log.e(TAG, "vpnLoop packet error", e);
                        }
                    }
                    if (read < 0) {
                        break;
                    }
                    if (read != 0) {
                        allocate.flip();
                        if (allocate.remaining() >= 20) {
                            byte b = allocate.get(0);
                            if (((b & 255) >> 4) == 4) {
                                int i2 = (b & Ascii.SI) * 4;
                                int i3 = allocate.get(9) & 255;
                                if (20 <= i2 && i2 < 61 && i2 + 4 <= allocate.limit() && (i3 == 6 || i3 == 17)) {
                                    if (shouldBlock((allocate.get(i2 + 3) & 255) | ((allocate.get(i2 + 2) & 255) << 8), i3 == 17 ? "udp" : "tcp")) {
                                        blockedCount.incrementAndGet();
                                    }
                                }
                            }
                        }
                        fileOutputStream.write(allocate.array(), 0, allocate.remaining());
                    }
                }
                i = blockedCount.get();
                sb = new StringBuilder("VPN循环已退出, 共拦截");
            } catch (Exception e2) {
                Log.e(TAG, "vpnLoop init error: " + e2.getMessage(), e2);
                i = blockedCount.get();
                sb = new StringBuilder("VPN循环已退出, 共拦截");
            }
            Log.i(TAG, sb.append(i).append("条").toString());
        } catch (Throwable th) {
            Log.i(TAG, "VPN循环已退出, 共拦截" + blockedCount.get() + "条");
            throw th;
        }
    }

    private final boolean shouldBlock(int port, String proto) {
        if (port <= 0) {
            return false;
        }
        for (Companion.FilterRule filterRule : rules) {
            if (filterRule.getPort() == port && (Intrinsics.areEqual(filterRule.getProto(), proto) || Intrinsics.areEqual(filterRule.getProto(), "tcp"))) {
                return Intrinsics.areEqual(filterRule.getMobile(), "deny") || Intrinsics.areEqual(filterRule.getWifi(), "deny");
            }
        }
        return false;
    }
}
