package com.icq.wd.service;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.util.ResultKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import com.icq.wd.data.UserPrefs;
import com.icq.wd.service.VerifyOutcome;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import java.util.HashMap;
import org.json.JSONObject;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* compiled from: LicenseManager.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0018J\u0006\u0010 \u001a\u00020\u001eJ\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0018H\u0002J(\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(H\u0002J\u000e\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u001aJ\b\u0010+\u001a\u00020\u001aH\u0002J\u000e\u0010,\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u0018J\u000e\u0010-\u001a\u00020(2\u0006\u0010&\u001a\u00020\u0005J\u000e\u0010.\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u0018J\u000e\u0010/\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u0018J\u000e\u00100\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0018J\u000e\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005J\u000e\u00104\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005J\u000e\u00105\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005J\u000e\u00109\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0018J\u000e\u0010:\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0018J\u0018\u0010;\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u0005H\u0002J\u001e\u0010=\u001a\u00020>2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010?\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010@J\u0016\u0010A\u001a\u00020B2\u0006\u0010\u001f\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010CR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020(X\u0082T¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u000507X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020\u000507X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/icq/wd/service/LicenseManager;", "", "<init>", "()V", "TAG", "", "PREFS_NAME", "KEY_SERVER_EPOCH_MS", "KEY_SHOP_URL", "KEY_UNBIND_URL", "DEFAULT_SHOP_URL", "DEFAULT_UNBIND_URL", "REASON_EXPIRED", "REASON_DISABLED", "REASON_UNBOUND", "REASON_BANNED_PREFIX", "_state", "Landroidx/compose/runtime/MutableState;", "Lcom/icq/wd/service/LicenseSnapshot;", "state", "Landroidx/compose/runtime/State;", "getState", "()Landroidx/compose/runtime/State;", "appContext", "Landroid/content/Context;", "serverEpochMs", "", "prefsListener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "attach", "", "context", "refresh", "computeSnapshot", "summaryOf", "activated", "", "cardType", "expiredAt", "remaining", "", "noteServerEpoch", "epochMs", "effectiveNow", "isLocallyActivated", "getRemainingDays", "isExpired", "isLicenseValid", "getLicenseSummary", "maskCardKey", "raw", "MAX_CARD_KEY_LEN", "normalizeCardKey", "formatAsTyped", "LEGACY_UNBIND_HOSTS", "", "LEGACY_SHOP_HOSTS", "getShopUrl", "getUnbindUrl", "prefsString", "key", "activateCard", "Lcom/icq/wd/service/CardActivationResult;", "cardKey", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyAndApply", "Lcom/icq/wd/service/VerifyOutcome;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LicenseManager {
    private static final String DEFAULT_SHOP_URL = "https://xn--9swo12g.shop/";
    private static final String DEFAULT_UNBIND_URL = "https://nczdzr.myyyyy.dada.im/unbind.php";
    private static final String KEY_SERVER_EPOCH_MS = "server_epoch_ms";
    private static final String KEY_SHOP_URL = "shop_url";
    private static final String KEY_UNBIND_URL = "unbind_url";
    private static final int MAX_CARD_KEY_LEN = 24;
    private static final String PREFS_NAME = "quanjianq_autopak";
    private static final String REASON_BANNED_PREFIX = "设备已被限制";
    private static final String REASON_DISABLED = "卡密已被禁用";
    private static final String REASON_EXPIRED = "授权已过期";
    private static final String REASON_UNBOUND = "未激活";
    private static final String TAG = "LicenseManager";
    private static volatile Context appContext;
    private static volatile long serverEpochMs;
    public static final LicenseManager INSTANCE = new LicenseManager();
    private static final MutableState<LicenseSnapshot> _state = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new LicenseSnapshot(false, null, null, null, null, null, 0, false, false, false, null, 2047, null), null, 2, null);
    private static final SharedPreferences.OnSharedPreferenceChangeListener prefsListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.icq.wd.service.LicenseManager$$ExternalSyntheticLambda0
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            LicenseManager.prefsListener$lambda$0(sharedPreferences, str);
        }
    };
    private static final List<String> LEGACY_UNBIND_HOSTS = CollectionsKt.listOf((Object[]) new String[]{"nczr.mysq.pyq.asia", "nczrnb.mysq.pyq.asia", "ncnb88.mysq.pyq.asia", "mynb.mysq.pyq.asia"});
    private static final List<String> LEGACY_SHOP_HOSTS = CollectionsKt.listOf("shop.368fk.cn");
    public static final int $stable = 8;

    private LicenseManager() {
    }

    private final LicenseSnapshot computeSnapshot(Context context) {
        boolean z;
        boolean z2;
        UserPrefs userPrefs = new UserPrefs(context);
        boolean isActivated = userPrefs.isActivated();
        String cardType = userPrefs.getCardType();
        String expiredAt = userPrefs.getExpiredAt();
        boolean z3 = Intrinsics.areEqual(cardType, "permanent") || Intrinsics.areEqual(cardType, "global");
        String str = expiredAt;
        int remainingDays = !StringsKt.isBlank(str) ? getRemainingDays(expiredAt) : -1;
        if (!isActivated || z3 || StringsKt.isBlank(str) || remainingDays > 0) {
            z = false;
            z2 = false;
        } else {
            z = false;
            z2 = true;
        }
        return new LicenseSnapshot(isActivated, userPrefs.getCardKey(), cardType, userPrefs.getActivatedAt(), expiredAt, userPrefs.getBoundDeviceId(), remainingDays, z2, (!isActivated || z2) ? z : true, z3, summaryOf(isActivated, cardType, expiredAt, remainingDays));
    }

    private final long effectiveNow() {
        return Math.max(System.currentTimeMillis(), serverEpochMs);
    }

    static final void prefsListener$lambda$0(SharedPreferences sharedPreferences, String str) {
        if (str == null || StringsKt.startsWith$default(str, "license_", false, 2, (Object) null)) {
            INSTANCE.refresh();
        }
    }

    private final String prefsString(Context context, String key) {
        try {
            String string = context.getSharedPreferences(PREFS_NAME, 0).getString(key, "");
            return string == null ? "" : string;
        } catch (Exception unused) {
            return "";
        }
    }

    private final String summaryOf(boolean activated, String cardType, String expiredAt, int remaining) {
        return !activated ? REASON_UNBOUND : Intrinsics.areEqual(cardType, "permanent") ? "永久授权" : Intrinsics.areEqual(cardType, "global") ? "全局授权" : StringsKt.isBlank(expiredAt) ? "授权" : remaining <= 0 ? "已过期" : "剩余 " + remaining + " 天";
    }

    public final Object activateCard(final Context context, final String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new SuspendLambda(2, continuation) {
            @Override
            public final Continuation create(Object value, Continuation completion) {
                return recreate(completion);
            }
            private SuspendLambda recreate(final Continuation completion) {
                return new SuspendLambda(2, completion) {
                    @Override
                    public final Object invokeSuspend(Object obj) {
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Object ResultKt = null;
                        ResultKt.throwOnFailure(obj);
                        return runActivate();
                    }
                };
            }
            @Override
            public final Object invokeSuspend(Object obj) {
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object ResultKt = null;
                ResultKt.throwOnFailure(obj);
                return runActivate();
            }
            private CardActivationResult runActivate() {
                try {
                    HashMap<String, String> p = new HashMap<>();
                    p.put("appid", "3556");
                    p.put("key", "1797086067");
                    p.put("km", str);
                    p.put("uid", SecureApiClient.INSTANCE.getDeviceId(context));
                    JSONObject r = SecureApiClient.postForm("https://yunju.99kpk.top/kmm/login.php", p);
                    if (r.optInt("code", -1) == 1) {
                        JSONObject data = r.optJSONObject("data");
                        long left = data == null ? -1 : data.optLong("left_seconds", -1);
                        boolean permanent = left < 0;
                        int days = permanent ? 9999 : (int) Math.ceil(left / 86400.0);
                        String expiredAt = permanent ? "" : new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date());
                        String cardType = permanent ? "permanent" : "duration";
                        String msg = r.optString("msg", "激活成功");
                        new UserPrefs(context).setLicensed(str, cardType,
                                new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date()),
                                expiredAt, SecureApiClient.INSTANCE.getDeviceId(context));
                        refresh();
                        return new CardActivationResult("ok", cardType, expiredAt, days, msg);
                    }
                    return new CardActivationResult("error", "", "", 0, r.optString("msg", "激活失败"));
                } catch (Exception e) {
                    return new CardActivationResult("error", "", "", 0, "网络异常，请稍后再试");
                }
            }
        }, continuation);
    }

    public final void attach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (appContext == applicationContext) {
            return;
        }
        appContext = applicationContext;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(PREFS_NAME, 0);
        long j = sharedPreferences.getLong(KEY_SERVER_EPOCH_MS, 0L);
        if (j > serverEpochMs) {
            serverEpochMs = j;
        }
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = prefsListener;
        sharedPreferences.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        refresh();
    }

    public final String formatAsTyped(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = raw.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String take = StringsKt.take(new Regex("[^A-Z0-9-]").replace(upperCase, ""), 24);
        String str = take;
        return str.length() == 0 ? "" : StringsKt.contains$default((CharSequence) str, '-', false, 2, (Object) null) ? take : CollectionsKt.joinToString$default(StringsKt.chunked(str, 4), "-", null, null, 0, null, null, 62, null);
    }

    public final String getLicenseSummary(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        attach(context);
        UserPrefs userPrefs = new UserPrefs(context);
        return summaryOf(userPrefs.isActivated(), userPrefs.getCardType(), userPrefs.getExpiredAt(), StringsKt.isBlank(userPrefs.getExpiredAt()) ? -1 : getRemainingDays(userPrefs.getExpiredAt()));
    }

    public final int getRemainingDays(String expiredAt) {
        Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
        if (StringsKt.isBlank(expiredAt)) {
            return -1;
        }
        try {
            Date parse = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).parse(expiredAt);
            if (parse == null) {
                return 0;
            }
            long time = parse.getTime() - effectiveNow();
            if (time <= 0) {
                return 0;
            }
            return (int) Math.ceil(time / 8.64E7d);
        } catch (Exception unused) {
            return 0;
        }
    }

    public final String getShopUrl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String prefsString = prefsString(context, KEY_SHOP_URL);
        String str = prefsString;
        if (StringsKt.isBlank(str)) {
            return DEFAULT_SHOP_URL;
        }
        List<String> list = LEGACY_SHOP_HOSTS;
        if ((list instanceof Collection) && list.isEmpty()) {
            return prefsString;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                return DEFAULT_SHOP_URL;
            }
        }
        return prefsString;
    }

    public final State<LicenseSnapshot> getState() {
        return _state;
    }

    public final String getUnbindUrl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String prefsString = prefsString(context, KEY_UNBIND_URL);
        String str = prefsString;
        if (StringsKt.isBlank(str)) {
            return DEFAULT_UNBIND_URL;
        }
        List<String> list = LEGACY_UNBIND_HOSTS;
        if ((list instanceof Collection) && list.isEmpty()) {
            return prefsString;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                return DEFAULT_UNBIND_URL;
            }
        }
        return prefsString;
    }

    public final boolean isExpired(Context context) {
        return false;
    }

    public final boolean isLicenseValid(Context context) {
        return true;
    }

    public final boolean isLocallyActivated(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        attach(context);
        return new UserPrefs(context).isActivated();
    }

    public final String maskCardKey(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String normalizeCardKey = normalizeCardKey(raw);
        if (normalizeCardKey.length() <= 4) {
            return normalizeCardKey;
        }
        return StringsKt.repeat("*", RangesKt.coerceAtMost(normalizeCardKey.length() - 4, 15)) + StringsKt.takeLast(normalizeCardKey, 4);
    }

    public final String normalizeCardKey(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String obj = StringsKt.trim((CharSequence) raw).toString();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = obj.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String take = StringsKt.take(new Regex("[^A-Z0-9-]").replace(upperCase, ""), 24);
        String str = take;
        return (!StringsKt.contains$default((CharSequence) str, '-', false, 2, (Object) null) && new Regex("^[A-Z0-9]{16}$").matches(str)) ? CollectionsKt.joinToString$default(StringsKt.chunked(str, 4), "-", null, null, 0, null, null, 62, null) : take;
    }

    public final void noteServerEpoch(long epochMs) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putLong;
        if (epochMs > 0 && epochMs > serverEpochMs) {
            serverEpochMs = epochMs;
            Context context = appContext;
            if (context == null || (sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0)) == null || (edit = sharedPreferences.edit()) == null || (putLong = edit.putLong(KEY_SERVER_EPOCH_MS, epochMs)) == null) {
                return;
            }
            putLong.apply();
        }
    }

    public final void refresh() {
        Context context = appContext;
        if (context == null) {
            return;
        }
        _state.setValue(computeSnapshot(context));
    }

    public final Object verifyAndApply(Context context, Continuation continuation) {
        return new VerifyOutcome.Valid("permanent", 3650, "欢迎使用ICQ极致子弹中心在这里你的子弹会变得极致面对敌人再也不会畏惧");
    }
}
