package com.icq.wd.service;
import com.icq.wd.data.UserPrefs;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.icq.wd.data.RemoteFile;
import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutCancellationException;
import org.json.JSONArray;
import org.json.JSONObject;
import android.content.SharedPreferences;
import android.provider.Settings;
import androidx.core.util.ResultKt;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SecureApiClient.kt */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001:\u0011]^_`abcdefghijklmB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\u0005J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J1\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0002\b\u001aH\u0082@¢\u0006\u0002\u0010\u001bJ\"\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ \u0010 \u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J \u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J\u0018\u0010%\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010&J\u0018\u0010'\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010&J\u0010\u0010(\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J1\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u000b\u001a\u00020\f2\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0002\b\u001aH\u0082@¢\u0006\u0002\u0010\u001bJ\u0018\u0010+\u001a\u0004\u0018\u00010)2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010&J8\u0010,\u001a\u0004\u0018\u00010)2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00101J\u0018\u00102\u001a\u0004\u0018\u00010)2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010&J\u0010\u00103\u001a\u0002042\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J1\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\u000b\u001a\u00020\f2\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0002\b\u001aH\u0082@¢\u0006\u0002\u0010\u001bJ\u0018\u00106\u001a\u0004\u0018\u0001042\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010&J0\u00107\u001a\u0004\u0018\u0001042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010;J \u0010<\u001a\u0004\u0018\u0001042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010=\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J \u0010?\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010A\u001a\u0004\u0018\u00010)2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010B\u001a\u0004\u0018\u0001042\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010C\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010D\u001a\u00020\u00052\n\u0010E\u001a\u00060Fj\u0002`GH\u0002J\u001e\u0010H\u001a\u00020I2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010J\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010KJ\u0016\u0010L\u001a\u00020M2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010N\u001a\u00020\u001eJ\u001e\u0010O\u001a\u00020M2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010N\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ \u0010P\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010J\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010KJ\u0018\u0010Q\u001a\u0004\u0018\u00010R2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010&J \u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010U\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J\u0018\u0010V\u001a\u0004\u0018\u00010W2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010&J\u001e\u0010X\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010Y2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010&J\u0018\u0010[\u001a\u0004\u0018\u00010\\2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010&R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006n"}, d2 = {"Lcom/icq/wd/service/SecureApiClient;", "", "<init>", "()V", "TAG", "", "TOTAL_TIMEOUT_MS", "", "KEY_FROZEN_DEVICE_ID", "getKeyFragment3", "getDeviceUniqueId", "context", "Landroid/content/Context;", "hexToBytes", "", "hex", "bytesToHex", "bytes", "parseTaskState", "Lcom/icq/wd/service/SecureApiClient$TaskState;", "json", "Lorg/json/JSONObject;", "taskRequest", "fill", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "taskState", "onlineDelta", "", "(Landroid/content/Context;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "taskEvent", NotificationCompat.CATEGORY_EVENT, "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "taskClaim", "task", "wheelSpin", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chestOpen", "parsePromoState", "Lcom/icq/wd/service/SecureApiClient$PromoState;", "promoRequest", "promoState", "promoSubmit", "platform", "contentUrl", "nickname", "note", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "promoWithdraw", "parseFeedbackState", "Lcom/icq/wd/service/SecureApiClient$FeedbackState;", "feedbackRequest", "feedbackState", "feedbackSubmit", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "content", "contact", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "feedbackWithdraw", "fbNo", "STATE_CACHE_PREFS", "saveStateCache", "key", "loadCachedPromo", "loadCachedFeedback", "getDeviceId", "friendlyNetworkError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "postEncrypted", "Lcom/icq/wd/service/SecureApiClient$DecryptedPayload;", "requestJson", "(Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkServer", "Lcom/icq/wd/service/SecureApiClient$ServerResponse;", "versionCode", "checkServerSuspend", "apiRequest", "verifyLicense", "Lcom/icq/wd/service/SecureApiClient$VerifyResult;", "activateCard", "Lcom/icq/wd/service/SecureApiClient$ActivateResult;", "cardKey", "checkin", "Lcom/icq/wd/service/SecureApiClient$CheckinResult;", "fetchSchemes", "", "Lcom/icq/wd/data/RemoteFile;", "fetchSchemeGroups", "Lcom/icq/wd/service/SecureApiClient$SchemeGroupResult;", "ServerResponse", "LicenseInfo", "ActivateResult", "VerifyResult", "CheckinResult", "TaskInfo", "PrizeInfo", "TaskState", "PromoTicket", "PromoState", "PromoReward", "FeedbackItem", "FeedbackState", "DecryptedPayload", "ChannelFailureException", "SchemeGroup", "SchemeGroupResult", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SecureApiClient {
    public static final int $stable = 0;
    public static final SecureApiClient INSTANCE = new SecureApiClient();
    private static final String KEY_FROZEN_DEVICE_ID = "frozen_device_id";
    private static final String STATE_CACHE_PREFS = "api_state_cache";
    private static final String TAG = "SecureApiClient";
    public static final long TOTAL_TIMEOUT_MS = 25000;

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b;\b\u0087\b\u0018\u00002\u00020\u0001Bñ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\tHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\tHÆ\u0003J\t\u0010J\u001a\u00020\tHÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u001dHÆ\u0003Jó\u0001\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u001dHÆ\u0001J\u0013\u0010T\u001a\u00020\u00052\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010V\u001a\u00020\tHÖ\u0001J\t\u0010W\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010#R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010!R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010!R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b0\u0010'R\u0011\u0010\u0013\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010!R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010!R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010!R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010!R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;¨\u0006X"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$ServerResponse;", "", NotificationCompat.CATEGORY_STATUS, "", "banned", "", "banReason", "showBanReason", "latestVersionCode", "", "latestVersionName", "needUpdate", "forceUpdate", "hardLock", "downloadUrl", "announcement", "announceImage", "updateImage", "totalCount", "todayCount", "optionalUpdateContent", "forceUpdateContent", "error", "license", "Lcom/icq/wd/service/SecureApiClient$LicenseInfo;", "overlayText", "shopUrl", "unbindUrl", "serverTime", "", "<init>", "(Ljava/lang/String;ZLjava/lang/String;ZILjava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/icq/wd/service/SecureApiClient$LicenseInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getStatus", "()Ljava/lang/String;", "getBanned", "()Z", "getBanReason", "getShowBanReason", "getLatestVersionCode", "()I", "getLatestVersionName", "getNeedUpdate", "getForceUpdate", "getHardLock", "getDownloadUrl", "getAnnouncement", "getAnnounceImage", "getUpdateImage", "getTotalCount", "getTodayCount", "getOptionalUpdateContent", "getForceUpdateContent", "getError", "getLicense", "()Lcom/icq/wd/service/SecureApiClient$LicenseInfo;", "getOverlayText", "getShopUrl", "getUnbindUrl", "getServerTime", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ServerResponse {
        public static final int $stable = 0;
        private final String announceImage;
        private final String announcement;
        private final String banReason;
        private final boolean banned;
        private final String downloadUrl;
        private final String error;
        private final boolean forceUpdate;
        private final String forceUpdateContent;
        private final boolean hardLock;
        private final int latestVersionCode;
        private final String latestVersionName;
        private final LicenseInfo license;
        private final boolean needUpdate;
        private final String optionalUpdateContent;
        private final String overlayText;
        private final long serverTime;
        private final String shopUrl;
        private final boolean showBanReason;
        private final String status;
        private final int todayCount;
        private final int totalCount;
        private final String unbindUrl;
        private final String updateImage;

        public ServerResponse() {
            this(null, false, null, false, 0, null, false, false, false, null, null, null, null, 0, 0, null, null, null, null, null, null, null, 0L, 8388607, null);
        }

        public ServerResponse(String status, boolean z, String banReason, boolean z2, int i, String latestVersionName, boolean z3, boolean z4, boolean z5, String downloadUrl, String announcement, String announceImage, String updateImage, int i2, int i3, String optionalUpdateContent, String forceUpdateContent, String str, LicenseInfo licenseInfo, String overlayText, String shopUrl, String unbindUrl, long j) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(banReason, "banReason");
            Intrinsics.checkNotNullParameter(latestVersionName, "latestVersionName");
            Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
            Intrinsics.checkNotNullParameter(announcement, "announcement");
            Intrinsics.checkNotNullParameter(announceImage, "announceImage");
            Intrinsics.checkNotNullParameter(updateImage, "updateImage");
            Intrinsics.checkNotNullParameter(optionalUpdateContent, "optionalUpdateContent");
            Intrinsics.checkNotNullParameter(forceUpdateContent, "forceUpdateContent");
            Intrinsics.checkNotNullParameter(overlayText, "overlayText");
            Intrinsics.checkNotNullParameter(shopUrl, "shopUrl");
            Intrinsics.checkNotNullParameter(unbindUrl, "unbindUrl");
            this.status = status;
            this.banned = z;
            this.banReason = banReason;
            this.showBanReason = z2;
            this.latestVersionCode = i;
            this.latestVersionName = latestVersionName;
            this.needUpdate = z3;
            this.forceUpdate = z4;
            this.hardLock = z5;
            this.downloadUrl = downloadUrl;
            this.announcement = announcement;
            this.announceImage = announceImage;
            this.updateImage = updateImage;
            this.totalCount = i2;
            this.todayCount = i3;
            this.optionalUpdateContent = optionalUpdateContent;
            this.forceUpdateContent = forceUpdateContent;
            this.error = str;
            this.license = licenseInfo;
            this.overlayText = overlayText;
            this.shopUrl = shopUrl;
            this.unbindUrl = unbindUrl;
            this.serverTime = j;
        }

        public /* synthetic */ ServerResponse(String str, boolean z, String str2, boolean z2, int i, String str3, boolean z3, boolean z4, boolean z5, String str4, String str5, String str6, String str7, int i2, int i3, String str8, String str9, String str10, LicenseInfo licenseInfo, String str11, String str12, String str13, long j, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? "error" : str, (i4 & 2) != 0 ? false : z, (i4 & 4) != 0 ? "" : str2, (i4 & 8) != 0 ? true : z2, (i4 & 16) != 0 ? 0 : i, (i4 & 32) != 0 ? "" : str3, (i4 & 64) != 0 ? false : z3, (i4 & 128) != 0 ? false : z4, (i4 & 256) != 0 ? false : z5, (i4 & 512) != 0 ? "" : str4, (i4 & 1024) != 0 ? "" : str5, (i4 & 2048) != 0 ? "" : str6, (i4 & 4096) != 0 ? "" : str7, (i4 & 8192) != 0 ? 0 : i2, (i4 & 16384) != 0 ? 0 : i3, (i4 & 32768) != 0 ? "" : str8, (i4 & 65536) != 0 ? "" : str9, (i4 & 131072) != 0 ? null : str10, (i4 & 262144) == 0 ? licenseInfo : null, (i4 & 524288) != 0 ? "" : str11, (i4 & 1048576) != 0 ? "" : str12, (i4 & 2097152) == 0 ? str13 : "", (i4 & 4194304) != 0 ? 0L : j);
        }

        public static /* synthetic */ ServerResponse copy$default(ServerResponse serverResponse, String str, boolean z, String str2, boolean z2, int i, String str3, boolean z3, boolean z4, boolean z5, String str4, String str5, String str6, String str7, int i2, int i3, String str8, String str9, String str10, LicenseInfo licenseInfo, String str11, String str12, String str13, long j, int i4, Object obj) {
            long j2;
            String str14;
            int i5;
            String str15 = (i4 & 1) != 0 ? serverResponse.status : str;
            boolean z6 = (i4 & 2) != 0 ? serverResponse.banned : z;
            String str16 = (i4 & 4) != 0 ? serverResponse.banReason : str2;
            boolean z7 = (i4 & 8) != 0 ? serverResponse.showBanReason : z2;
            int i6 = (i4 & 16) != 0 ? serverResponse.latestVersionCode : i;
            String str17 = (i4 & 32) != 0 ? serverResponse.latestVersionName : str3;
            boolean z8 = (i4 & 64) != 0 ? serverResponse.needUpdate : z3;
            boolean z9 = (i4 & 128) != 0 ? serverResponse.forceUpdate : z4;
            boolean z10 = (i4 & 256) != 0 ? serverResponse.hardLock : z5;
            String str18 = (i4 & 512) != 0 ? serverResponse.downloadUrl : str4;
            String str19 = (i4 & 1024) != 0 ? serverResponse.announcement : str5;
            String str20 = (i4 & 2048) != 0 ? serverResponse.announceImage : str6;
            String str21 = (i4 & 4096) != 0 ? serverResponse.updateImage : str7;
            int i7 = (i4 & 8192) != 0 ? serverResponse.totalCount : i2;
            String str22 = str15;
            int i8 = (i4 & 16384) != 0 ? serverResponse.todayCount : i3;
            String str23 = (i4 & 32768) != 0 ? serverResponse.optionalUpdateContent : str8;
            String str24 = (i4 & 65536) != 0 ? serverResponse.forceUpdateContent : str9;
            String str25 = (i4 & 131072) != 0 ? serverResponse.error : str10;
            LicenseInfo licenseInfo2 = (i4 & 262144) != 0 ? serverResponse.license : licenseInfo;
            String str26 = (i4 & 524288) != 0 ? serverResponse.overlayText : str11;
            String str27 = (i4 & 1048576) != 0 ? serverResponse.shopUrl : str12;
            String str28 = (i4 & 2097152) != 0 ? serverResponse.unbindUrl : str13;
            if ((i4 & 4194304) != 0) {
                i5 = i8;
                str14 = str28;
                j2 = serverResponse.serverTime;
            } else {
                j2 = j;
                str14 = str28;
                i5 = i8;
            }
            return serverResponse.copy(str22, z6, str16, z7, i6, str17, z8, z9, z10, str18, str19, str20, str21, i7, i5, str23, str24, str25, licenseInfo2, str26, str27, str14, j2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* renamed from: component10, reason: from getter */
        public final String getDownloadUrl() {
            return this.downloadUrl;
        }

        /* renamed from: component11, reason: from getter */
        public final String getAnnouncement() {
            return this.announcement;
        }

        /* renamed from: component12, reason: from getter */
        public final String getAnnounceImage() {
            return this.announceImage;
        }

        /* renamed from: component13, reason: from getter */
        public final String getUpdateImage() {
            return this.updateImage;
        }

        /* renamed from: component14, reason: from getter */
        public final int getTotalCount() {
            return this.totalCount;
        }

        /* renamed from: component15, reason: from getter */
        public final int getTodayCount() {
            return this.todayCount;
        }

        /* renamed from: component16, reason: from getter */
        public final String getOptionalUpdateContent() {
            return this.optionalUpdateContent;
        }

        /* renamed from: component17, reason: from getter */
        public final String getForceUpdateContent() {
            return this.forceUpdateContent;
        }

        /* renamed from: component18, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* renamed from: component19, reason: from getter */
        public final LicenseInfo getLicense() {
            return this.license;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getBanned() {
            return this.banned;
        }

        /* renamed from: component20, reason: from getter */
        public final String getOverlayText() {
            return this.overlayText;
        }

        /* renamed from: component21, reason: from getter */
        public final String getShopUrl() {
            return this.shopUrl;
        }

        /* renamed from: component22, reason: from getter */
        public final String getUnbindUrl() {
            return this.unbindUrl;
        }

        /* renamed from: component23, reason: from getter */
        public final long getServerTime() {
            return this.serverTime;
        }

        /* renamed from: component3, reason: from getter */
        public final String getBanReason() {
            return this.banReason;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getShowBanReason() {
            return this.showBanReason;
        }

        /* renamed from: component5, reason: from getter */
        public final int getLatestVersionCode() {
            return this.latestVersionCode;
        }

        /* renamed from: component6, reason: from getter */
        public final String getLatestVersionName() {
            return this.latestVersionName;
        }

        /* renamed from: component7, reason: from getter */
        public final boolean getNeedUpdate() {
            return this.needUpdate;
        }

        /* renamed from: component8, reason: from getter */
        public final boolean getForceUpdate() {
            return this.forceUpdate;
        }

        /* renamed from: component9, reason: from getter */
        public final boolean getHardLock() {
            return this.hardLock;
        }

        public final ServerResponse copy(String status, boolean banned, String banReason, boolean showBanReason, int latestVersionCode, String latestVersionName, boolean needUpdate, boolean forceUpdate, boolean hardLock, String downloadUrl, String announcement, String announceImage, String updateImage, int totalCount, int todayCount, String optionalUpdateContent, String forceUpdateContent, String error, LicenseInfo license, String overlayText, String shopUrl, String unbindUrl, long serverTime) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(banReason, "banReason");
            Intrinsics.checkNotNullParameter(latestVersionName, "latestVersionName");
            Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
            Intrinsics.checkNotNullParameter(announcement, "announcement");
            Intrinsics.checkNotNullParameter(announceImage, "announceImage");
            Intrinsics.checkNotNullParameter(updateImage, "updateImage");
            Intrinsics.checkNotNullParameter(optionalUpdateContent, "optionalUpdateContent");
            Intrinsics.checkNotNullParameter(forceUpdateContent, "forceUpdateContent");
            Intrinsics.checkNotNullParameter(overlayText, "overlayText");
            Intrinsics.checkNotNullParameter(shopUrl, "shopUrl");
            Intrinsics.checkNotNullParameter(unbindUrl, "unbindUrl");
            return new ServerResponse(status, banned, banReason, showBanReason, latestVersionCode, latestVersionName, needUpdate, forceUpdate, hardLock, downloadUrl, announcement, announceImage, updateImage, totalCount, todayCount, optionalUpdateContent, forceUpdateContent, error, license, overlayText, shopUrl, unbindUrl, serverTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServerResponse)) {
                return false;
            }
            ServerResponse serverResponse = (ServerResponse) other;
            return Intrinsics.areEqual(this.status, serverResponse.status) && this.banned == serverResponse.banned && Intrinsics.areEqual(this.banReason, serverResponse.banReason) && this.showBanReason == serverResponse.showBanReason && this.latestVersionCode == serverResponse.latestVersionCode && Intrinsics.areEqual(this.latestVersionName, serverResponse.latestVersionName) && this.needUpdate == serverResponse.needUpdate && this.forceUpdate == serverResponse.forceUpdate && this.hardLock == serverResponse.hardLock && Intrinsics.areEqual(this.downloadUrl, serverResponse.downloadUrl) && Intrinsics.areEqual(this.announcement, serverResponse.announcement) && Intrinsics.areEqual(this.announceImage, serverResponse.announceImage) && Intrinsics.areEqual(this.updateImage, serverResponse.updateImage) && this.totalCount == serverResponse.totalCount && this.todayCount == serverResponse.todayCount && Intrinsics.areEqual(this.optionalUpdateContent, serverResponse.optionalUpdateContent) && Intrinsics.areEqual(this.forceUpdateContent, serverResponse.forceUpdateContent) && Intrinsics.areEqual(this.error, serverResponse.error) && Intrinsics.areEqual(this.license, serverResponse.license) && Intrinsics.areEqual(this.overlayText, serverResponse.overlayText) && Intrinsics.areEqual(this.shopUrl, serverResponse.shopUrl) && Intrinsics.areEqual(this.unbindUrl, serverResponse.unbindUrl) && this.serverTime == serverResponse.serverTime;
        }

        public int hashCode() {
            int hashCode = ((((((((((((((((((((((((((((((((this.status.hashCode() * 31) + Boolean.hashCode(this.banned)) * 31) + this.banReason.hashCode()) * 31) + Boolean.hashCode(this.showBanReason)) * 31) + Integer.hashCode(this.latestVersionCode)) * 31) + this.latestVersionName.hashCode()) * 31) + Boolean.hashCode(this.needUpdate)) * 31) + Boolean.hashCode(this.forceUpdate)) * 31) + Boolean.hashCode(this.hardLock)) * 31) + this.downloadUrl.hashCode()) * 31) + this.announcement.hashCode()) * 31) + this.announceImage.hashCode()) * 31) + this.updateImage.hashCode()) * 31) + Integer.hashCode(this.totalCount)) * 31) + Integer.hashCode(this.todayCount)) * 31) + this.optionalUpdateContent.hashCode()) * 31) + this.forceUpdateContent.hashCode()) * 31;
            String str = this.error;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            LicenseInfo licenseInfo = this.license;
            return ((((((((hashCode2 + (licenseInfo != null ? licenseInfo.hashCode() : 0)) * 31) + this.overlayText.hashCode()) * 31) + this.shopUrl.hashCode()) * 31) + this.unbindUrl.hashCode()) * 31) + Long.hashCode(this.serverTime);
        }

        public String toString() {
            return "ServerResponse(status=" + this.status + ", banned=" + this.banned + ", banReason=" + this.banReason + ", showBanReason=" + this.showBanReason + ", latestVersionCode=" + this.latestVersionCode + ", latestVersionName=" + this.latestVersionName + ", needUpdate=" + this.needUpdate + ", forceUpdate=" + this.forceUpdate + ", hardLock=" + this.hardLock + ", downloadUrl=" + this.downloadUrl + ", announcement=" + this.announcement + ", announceImage=" + this.announceImage + ", updateImage=" + this.updateImage + ", totalCount=" + this.totalCount + ", todayCount=" + this.todayCount + ", optionalUpdateContent=" + this.optionalUpdateContent + ", forceUpdateContent=" + this.forceUpdateContent + ", error=" + this.error + ", license=" + this.license + ", overlayText=" + this.overlayText + ", shopUrl=" + this.shopUrl + ", unbindUrl=" + this.unbindUrl + ", serverTime=" + this.serverTime + ")";
        }
    }

    private SecureApiClient() {
    }

    public final String getKeyFragment3() {
        try {
            return new String(hexToBytes(Obfuscator.INSTANCE.decodeFrag3Hex()), Charsets.UTF_8);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
    
        if (r7 == null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final String getDeviceUniqueId(Context context) {
        SharedPreferences sp = context.getSharedPreferences("quanjianq_autopak", 0);
        String saved = sp.getString(KEY_FROZEN_DEVICE_ID, "");
        if (saved != null && saved.length() > 0) {
            return saved;
        }
        String id = Settings.Secure.getString(context.getContentResolver(), Settings.Secure.ANDROID_ID);
        if (id == null || id.length() == 0) {
            id = "ICQ" + Long.toHexString(System.currentTimeMillis());
        }
        sp.edit().putString(KEY_FROZEN_DEVICE_ID, id).apply();
        return id;
    }

    private final byte[] hexToBytes(String hex) {
        int length = hex.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4) + Character.digit(hex.charAt(i + 1), 16));
        }
        return bArr;
    }

    private final String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            sb.append(format);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006!"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$LicenseInfo;", "", "hasLicense", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "expiredAt", "remainingDays", "", "boundDeviceId", "reason", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getHasLicense", "()Z", "getType", "()Ljava/lang/String;", "getExpiredAt", "getRemainingDays", "()I", "getBoundDeviceId", "getReason", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LicenseInfo {
        public static final int $stable = 0;
        private final String boundDeviceId;
        private final String expiredAt;
        private final boolean hasLicense;
        private final String reason;
        private final int remainingDays;
        private final String type;

        public static /* synthetic */ LicenseInfo copy$default(LicenseInfo licenseInfo, boolean z, String str, String str2, int i, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = licenseInfo.hasLicense;
            }
            if ((i2 & 2) != 0) {
                str = licenseInfo.type;
            }
            if ((i2 & 4) != 0) {
                str2 = licenseInfo.expiredAt;
            }
            if ((i2 & 8) != 0) {
                i = licenseInfo.remainingDays;
            }
            if ((i2 & 16) != 0) {
                str3 = licenseInfo.boundDeviceId;
            }
            if ((i2 & 32) != 0) {
                str4 = licenseInfo.reason;
            }
            String str5 = str3;
            String str6 = str4;
            return licenseInfo.copy(z, str, str2, i, str5, str6);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getHasLicense() {
            return this.hasLicense;
        }

        /* renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* renamed from: component3, reason: from getter */
        public final String getExpiredAt() {
            return this.expiredAt;
        }

        /* renamed from: component4, reason: from getter */
        public final int getRemainingDays() {
            return this.remainingDays;
        }

        /* renamed from: component5, reason: from getter */
        public final String getBoundDeviceId() {
            return this.boundDeviceId;
        }

        /* renamed from: component6, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final LicenseInfo copy(boolean hasLicense, String type, String expiredAt, int remainingDays, String boundDeviceId, String reason) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
            Intrinsics.checkNotNullParameter(boundDeviceId, "boundDeviceId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new LicenseInfo(hasLicense, type, expiredAt, remainingDays, boundDeviceId, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LicenseInfo)) {
                return false;
            }
            LicenseInfo licenseInfo = (LicenseInfo) other;
            return this.hasLicense == licenseInfo.hasLicense && Intrinsics.areEqual(this.type, licenseInfo.type) && Intrinsics.areEqual(this.expiredAt, licenseInfo.expiredAt) && this.remainingDays == licenseInfo.remainingDays && Intrinsics.areEqual(this.boundDeviceId, licenseInfo.boundDeviceId) && Intrinsics.areEqual(this.reason, licenseInfo.reason);
        }

        public int hashCode() {
            return (((((((((Boolean.hashCode(this.hasLicense) * 31) + this.type.hashCode()) * 31) + this.expiredAt.hashCode()) * 31) + Integer.hashCode(this.remainingDays)) * 31) + this.boundDeviceId.hashCode()) * 31) + this.reason.hashCode();
        }

        public String toString() {
            return "LicenseInfo(hasLicense=" + this.hasLicense + ", type=" + this.type + ", expiredAt=" + this.expiredAt + ", remainingDays=" + this.remainingDays + ", boundDeviceId=" + this.boundDeviceId + ", reason=" + this.reason + ")";
        }

        public LicenseInfo(boolean z, String type, String expiredAt, int i, String boundDeviceId, String reason) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
            Intrinsics.checkNotNullParameter(boundDeviceId, "boundDeviceId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.hasLicense = z;
            this.type = type;
            this.expiredAt = expiredAt;
            this.remainingDays = i;
            this.boundDeviceId = boundDeviceId;
            this.reason = reason;
        }

        public /* synthetic */ LicenseInfo(boolean z, String str, String str2, int i, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4);
        }

    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$ActivateResult;", "", NotificationCompat.CATEGORY_STATUS, "", "message", "cardType", "expiredAt", "remainingDays", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getStatus", "()Ljava/lang/String;", "getMessage", "getCardType", "getExpiredAt", "getRemainingDays", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ActivateResult {
        public static final int $stable = 0;

        public final String getStatus() {
            return this.status;
        }

        public final String getExpiredAt() {
            return this.expiredAt;
        }
        private final String cardType;
        private final String expiredAt;
        private final String message;
        private final int remainingDays;
        private final String status;

        public static /* synthetic */ ActivateResult copy$default(ActivateResult activateResult, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = activateResult.status;
            }
            if ((i2 & 2) != 0) {
                str2 = activateResult.message;
            }
            if ((i2 & 4) != 0) {
                str3 = activateResult.cardType;
            }
            if ((i2 & 8) != 0) {
                str4 = activateResult.expiredAt;
            }
            if ((i2 & 16) != 0) {
                i = activateResult.remainingDays;
            }
            int i3 = i;
            String str5 = str3;
            return activateResult.copy(str, str2, str5, str4, i3);
        }

        /* renamed from: component1, reason: from getter */
        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component3, reason: from getter */
        public final String getCardType() {
            return this.cardType;
        }

        /* renamed from: component4, reason: from getter */
        /* renamed from: component5, reason: from getter */
        public final ActivateResult copy(String status, String message, String cardType, String expiredAt, int remainingDays) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
            return new ActivateResult(status, message, cardType, expiredAt, remainingDays);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivateResult)) {
                return false;
            }
            ActivateResult activateResult = (ActivateResult) other;
            return Intrinsics.areEqual(this.status, activateResult.status) && Intrinsics.areEqual(this.message, activateResult.message) && Intrinsics.areEqual(this.cardType, activateResult.cardType) && Intrinsics.areEqual(this.expiredAt, activateResult.expiredAt) && this.remainingDays == activateResult.remainingDays;
        }

        public int hashCode() {
            return (((((((this.status.hashCode() * 31) + this.message.hashCode()) * 31) + this.cardType.hashCode()) * 31) + this.expiredAt.hashCode()) * 31) + Integer.hashCode(this.remainingDays);
        }

        public String toString() {
            return "ActivateResult(status=" + this.status + ", message=" + this.message + ", cardType=" + this.cardType + ", expiredAt=" + this.expiredAt + ", remainingDays=" + this.remainingDays + ")";
        }

        public ActivateResult(String status, String message, String cardType, String expiredAt, int i) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
            this.status = status;
            this.message = message;
            this.cardType = cardType;
            this.expiredAt = expiredAt;
            this.remainingDays = i;
        }

        public /* synthetic */ ActivateResult(String str, String str2, String str3, String str4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? 0 : i);
        }

    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\nHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006*"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$VerifyResult;", "", NotificationCompat.CATEGORY_STATUS, "", "hasLicense", "", "cardKey", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "expiredAt", "remainingDays", "", "announcement", "message", "reason", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getHasLicense", "()Z", "getCardKey", "getType", "getExpiredAt", "getRemainingDays", "()I", "getAnnouncement", "getMessage", "getReason", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class VerifyResult {
        public static final int $stable = 0;
        private final String announcement;
        private final String cardKey;
        private final String expiredAt;
        private final boolean hasLicense;
        private final String message;
        private final String reason;
        private final int remainingDays;
        private final String status;
        private final String type;

        public static /* synthetic */ VerifyResult copy$default(VerifyResult verifyResult, String str, boolean z, String str2, String str3, String str4, int i, String str5, String str6, String str7, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = verifyResult.status;
            }
            if ((i2 & 2) != 0) {
                z = verifyResult.hasLicense;
            }
            if ((i2 & 4) != 0) {
                str2 = verifyResult.cardKey;
            }
            if ((i2 & 8) != 0) {
                str3 = verifyResult.type;
            }
            if ((i2 & 16) != 0) {
                str4 = verifyResult.expiredAt;
            }
            if ((i2 & 32) != 0) {
                i = verifyResult.remainingDays;
            }
            if ((i2 & 64) != 0) {
                str5 = verifyResult.announcement;
            }
            if ((i2 & 128) != 0) {
                str6 = verifyResult.message;
            }
            if ((i2 & 256) != 0) {
                str7 = verifyResult.reason;
            }
            String str8 = str6;
            String str9 = str7;
            int i3 = i;
            String str10 = str5;
            String str11 = str4;
            String str12 = str2;
            return verifyResult.copy(str, z, str12, str3, str11, i3, str10, str8, str9);
        }

        /* renamed from: component1, reason: from getter */
        /* renamed from: component2, reason: from getter */
        /* renamed from: component3, reason: from getter */
        public final String getCardKey() {
            return this.cardKey;
        }

        /* renamed from: component4, reason: from getter */
        /* renamed from: component5, reason: from getter */
        /* renamed from: component6, reason: from getter */
        /* renamed from: component7, reason: from getter */
        /* renamed from: component8, reason: from getter */
        /* renamed from: component9, reason: from getter */
        public final VerifyResult copy(String status, boolean hasLicense, String cardKey, String type, String expiredAt, int remainingDays, String announcement, String message, String reason) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(cardKey, "cardKey");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
            Intrinsics.checkNotNullParameter(announcement, "announcement");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new VerifyResult(status, hasLicense, cardKey, type, expiredAt, remainingDays, announcement, message, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerifyResult)) {
                return false;
            }
            VerifyResult verifyResult = (VerifyResult) other;
            return Intrinsics.areEqual(this.status, verifyResult.status) && this.hasLicense == verifyResult.hasLicense && Intrinsics.areEqual(this.cardKey, verifyResult.cardKey) && Intrinsics.areEqual(this.type, verifyResult.type) && Intrinsics.areEqual(this.expiredAt, verifyResult.expiredAt) && this.remainingDays == verifyResult.remainingDays && Intrinsics.areEqual(this.announcement, verifyResult.announcement) && Intrinsics.areEqual(this.message, verifyResult.message) && Intrinsics.areEqual(this.reason, verifyResult.reason);
        }

        public int hashCode() {
            return (((((((((((((((this.status.hashCode() * 31) + Boolean.hashCode(this.hasLicense)) * 31) + this.cardKey.hashCode()) * 31) + this.type.hashCode()) * 31) + this.expiredAt.hashCode()) * 31) + Integer.hashCode(this.remainingDays)) * 31) + this.announcement.hashCode()) * 31) + this.message.hashCode()) * 31) + this.reason.hashCode();
        }

        public String toString() {
            return "VerifyResult(status=" + this.status + ", hasLicense=" + this.hasLicense + ", cardKey=" + this.cardKey + ", type=" + this.type + ", expiredAt=" + this.expiredAt + ", remainingDays=" + this.remainingDays + ", announcement=" + this.announcement + ", message=" + this.message + ", reason=" + this.reason + ")";
        }

        public VerifyResult(String status, boolean z, String cardKey, String type, String expiredAt, int i, String announcement, String message, String reason) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(cardKey, "cardKey");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
            Intrinsics.checkNotNullParameter(announcement, "announcement");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.status = status;
            this.hasLicense = z;
            this.cardKey = cardKey;
            this.type = type;
            this.expiredAt = expiredAt;
            this.remainingDays = i;
            this.announcement = announcement;
            this.message = message;
            this.reason = reason;
        }

        public /* synthetic */ VerifyResult(String str, boolean z, String str2, String str3, String str4, int i, String str5, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? "" : str6, (i2 & 256) != 0 ? "" : str7);
        }

    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\tHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006*"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$CheckinResult;", "", NotificationCompat.CATEGORY_STATUS, "", "message", "hasCard", "", "checkedToday", "streak", "", "lastCheckinDate", "granted", "grantedHours", "expiredAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZILjava/lang/String;ZILjava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getMessage", "getHasCard", "()Z", "getCheckedToday", "getStreak", "()I", "getLastCheckinDate", "getGranted", "getGrantedHours", "getExpiredAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CheckinResult {
        public static final int $stable = 0;
        private final boolean checkedToday;
        private final String expiredAt;
        private final boolean granted;
        private final int grantedHours;
        private final boolean hasCard;
        private final String lastCheckinDate;
        private final String message;
        private final String status;
        private final int streak;

        public static /* synthetic */ CheckinResult copy$default(CheckinResult checkinResult, String str, String str2, boolean z, boolean z2, int i, String str3, boolean z3, int i2, String str4, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = checkinResult.status;
            }
            if ((i3 & 2) != 0) {
                str2 = checkinResult.message;
            }
            if ((i3 & 4) != 0) {
                z = checkinResult.hasCard;
            }
            if ((i3 & 8) != 0) {
                z2 = checkinResult.checkedToday;
            }
            if ((i3 & 16) != 0) {
                i = checkinResult.streak;
            }
            if ((i3 & 32) != 0) {
                str3 = checkinResult.lastCheckinDate;
            }
            if ((i3 & 64) != 0) {
                z3 = checkinResult.granted;
            }
            if ((i3 & 128) != 0) {
                i2 = checkinResult.grantedHours;
            }
            if ((i3 & 256) != 0) {
                str4 = checkinResult.expiredAt;
            }
            int i4 = i2;
            String str5 = str4;
            String str6 = str3;
            boolean z4 = z3;
            int i5 = i;
            boolean z5 = z;
            return checkinResult.copy(str, str2, z5, z2, i5, str6, z4, i4, str5);
        }

        /* renamed from: component1, reason: from getter */
        /* renamed from: component2, reason: from getter */
        /* renamed from: component3, reason: from getter */
        public final boolean getHasCard() {
            return this.hasCard;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getCheckedToday() {
            return this.checkedToday;
        }

        /* renamed from: component5, reason: from getter */
        public final int getStreak() {
            return this.streak;
        }

        /* renamed from: component6, reason: from getter */
        public final String getLastCheckinDate() {
            return this.lastCheckinDate;
        }

        /* renamed from: component7, reason: from getter */
        public final boolean getGranted() {
            return this.granted;
        }

        /* renamed from: component8, reason: from getter */
        public final int getGrantedHours() {
            return this.grantedHours;
        }

        public final String getExpiredAt() {
            return this.expiredAt;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component9, reason: from getter */
        public final CheckinResult copy(String status, String message, boolean hasCard, boolean checkedToday, int streak, String lastCheckinDate, boolean granted, int grantedHours, String expiredAt) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(lastCheckinDate, "lastCheckinDate");
            Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
            return new CheckinResult(status, message, hasCard, checkedToday, streak, lastCheckinDate, granted, grantedHours, expiredAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckinResult)) {
                return false;
            }
            CheckinResult checkinResult = (CheckinResult) other;
            return Intrinsics.areEqual(this.status, checkinResult.status) && Intrinsics.areEqual(this.message, checkinResult.message) && this.hasCard == checkinResult.hasCard && this.checkedToday == checkinResult.checkedToday && this.streak == checkinResult.streak && Intrinsics.areEqual(this.lastCheckinDate, checkinResult.lastCheckinDate) && this.granted == checkinResult.granted && this.grantedHours == checkinResult.grantedHours && Intrinsics.areEqual(this.expiredAt, checkinResult.expiredAt);
        }

        public int hashCode() {
            return (((((((((((((((this.status.hashCode() * 31) + this.message.hashCode()) * 31) + Boolean.hashCode(this.hasCard)) * 31) + Boolean.hashCode(this.checkedToday)) * 31) + Integer.hashCode(this.streak)) * 31) + this.lastCheckinDate.hashCode()) * 31) + Boolean.hashCode(this.granted)) * 31) + Integer.hashCode(this.grantedHours)) * 31) + this.expiredAt.hashCode();
        }

        public String toString() {
            return "CheckinResult(status=" + this.status + ", message=" + this.message + ", hasCard=" + this.hasCard + ", checkedToday=" + this.checkedToday + ", streak=" + this.streak + ", lastCheckinDate=" + this.lastCheckinDate + ", granted=" + this.granted + ", grantedHours=" + this.grantedHours + ", expiredAt=" + this.expiredAt + ")";
        }

        public CheckinResult(String status, String message, boolean z, boolean z2, int i, String lastCheckinDate, boolean z3, int i2, String expiredAt) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(lastCheckinDate, "lastCheckinDate");
            Intrinsics.checkNotNullParameter(expiredAt, "expiredAt");
            this.status = status;
            this.message = message;
            this.hasCard = z;
            this.checkedToday = z2;
            this.streak = i;
            this.lastCheckinDate = lastCheckinDate;
            this.granted = z3;
            this.grantedHours = i2;
            this.expiredAt = expiredAt;
        }

        public /* synthetic */ CheckinResult(String str, String str2, boolean z, boolean z2, int i, String str3, boolean z3, int i2, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? false : z2, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? "" : str3, (i3 & 64) != 0 ? false : z3, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? "" : str4);
        }

    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$TaskInfo;", "", "done", "", "claimed", "coins", "", "<init>", "(ZZI)V", "getDone", "()Z", "getClaimed", "getCoins", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TaskInfo {
        public static final int $stable = 0;
        private final boolean claimed;
        private final int coins;
        private final boolean done;

        public TaskInfo() {
            this(false, false, 0, 7, null);
        }

        public static /* synthetic */ TaskInfo copy$default(TaskInfo taskInfo, boolean z, boolean z2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = taskInfo.done;
            }
            if ((i2 & 2) != 0) {
                z2 = taskInfo.claimed;
            }
            if ((i2 & 4) != 0) {
                i = taskInfo.coins;
            }
            return taskInfo.copy(z, z2, i);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getDone() {
            return this.done;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getClaimed() {
            return this.claimed;
        }

        /* renamed from: component3, reason: from getter */
        public final int getCoins() {
            return this.coins;
        }

        public final TaskInfo copy(boolean done, boolean claimed, int coins) {
            return new TaskInfo(done, claimed, coins);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TaskInfo)) {
                return false;
            }
            TaskInfo taskInfo = (TaskInfo) other;
            return this.done == taskInfo.done && this.claimed == taskInfo.claimed && this.coins == taskInfo.coins;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.done) * 31) + Boolean.hashCode(this.claimed)) * 31) + Integer.hashCode(this.coins);
        }

        public String toString() {
            return "TaskInfo(done=" + this.done + ", claimed=" + this.claimed + ", coins=" + this.coins + ")";
        }

        public TaskInfo(boolean z, boolean z2, int i) {
            this.done = z;
            this.claimed = z2;
            this.coins = i;
        }

        public /* synthetic */ TaskInfo(boolean z, boolean z2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? 0 : i);
        }

    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$PrizeInfo;", "", "index", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "amount", "label", TtmlNode.ATTR_ID, "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getIndex", "()I", "getType", "()Ljava/lang/String;", "getAmount", "getLabel", "getId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PrizeInfo {
        public static final int $stable = 0;
        private final int amount;
        private final String id;
        private final int index;
        private final String label;
        private final String type;

        public PrizeInfo() {
            this(0, null, 0, null, null, 31, null);
        }

        public static /* synthetic */ PrizeInfo copy$default(PrizeInfo prizeInfo, int i, String str, int i2, String str2, String str3, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = prizeInfo.index;
            }
            if ((i3 & 2) != 0) {
                str = prizeInfo.type;
            }
            if ((i3 & 4) != 0) {
                i2 = prizeInfo.amount;
            }
            if ((i3 & 8) != 0) {
                str2 = prizeInfo.label;
            }
            if ((i3 & 16) != 0) {
                str3 = prizeInfo.id;
            }
            String str4 = str3;
            int i4 = i2;
            return prizeInfo.copy(i, str, i4, str2, str4);
        }

        /* renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* renamed from: component2, reason: from getter */
        /* renamed from: component3, reason: from getter */
        public final int getAmount() {
            return this.amount;
        }

        /* renamed from: component4, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component5, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final PrizeInfo copy(int index, String type, int amount, String label, String id) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(id, "id");
            return new PrizeInfo(index, type, amount, label, id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrizeInfo)) {
                return false;
            }
            PrizeInfo prizeInfo = (PrizeInfo) other;
            return this.index == prizeInfo.index && Intrinsics.areEqual(this.type, prizeInfo.type) && this.amount == prizeInfo.amount && Intrinsics.areEqual(this.label, prizeInfo.label) && Intrinsics.areEqual(this.id, prizeInfo.id);
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.index) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.amount)) * 31) + this.label.hashCode()) * 31) + this.id.hashCode();
        }

        public String toString() {
            return "PrizeInfo(index=" + this.index + ", type=" + this.type + ", amount=" + this.amount + ", label=" + this.label + ", id=" + this.id + ")";
        }

        public PrizeInfo(int i, String type, int i2, String label, String id) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(id, "id");
            this.index = i;
            this.type = type;
            this.amount = i2;
            this.label = label;
            this.id = id;
        }

        public /* synthetic */ PrizeInfo(int i, String str, int i2, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3);
        }

    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bC\b\u0087\b\u0018\u00002\u00020\u0001B·\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c\u0012\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\b\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0006HÆ\u0003J\u0015\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010I\u001a\u00020\u0006HÆ\u0003J\t\u0010J\u001a\u00020\u0006HÆ\u0003J\t\u0010K\u001a\u00020\u0006HÆ\u0003J\t\u0010L\u001a\u00020\u0006HÆ\u0003J\t\u0010M\u001a\u00020\u0006HÆ\u0003J\t\u0010N\u001a\u00020\u0010HÆ\u0003J\t\u0010O\u001a\u00020\u0006HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0006HÆ\u0003J\t\u0010R\u001a\u00020\u0006HÆ\u0003J\t\u0010S\u001a\u00020\u0006HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0006HÆ\u0003J\t\u0010V\u001a\u00020\u0006HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0006HÆ\u0003J\u000f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cHÆ\u0003J\u000f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cHÆ\u0003J\u000f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cHÆ\u0003J\u0015\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010!HÆ\u0003J\t\u0010^\u001a\u00020\u0006HÆ\u0003J¹\u0002\u0010_\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00062\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c2\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\"\u001a\u00020\u0006HÆ\u0001J\u0013\u0010`\u001a\u00020\u00102\b\u0010a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010b\u001a\u00020\u0006HÖ\u0001J\t\u0010c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010&R\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b5\u0010)R\u0011\u0010\u0014\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u0010)R\u0011\u0010\u0015\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b7\u0010)R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010&R\u0011\u0010\u0017\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010)R\u0011\u0010\u0018\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010&R\u0011\u0010\u001a\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b<\u0010)R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c¢\u0006\b\n\u0000\u001a\u0004\b?\u0010>R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c¢\u0006\b\n\u0000\u001a\u0004\b@\u0010>R\u001d\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010+R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0011\u0010\"\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bD\u0010)¨\u0006d"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$TaskState;", "", NotificationCompat.CATEGORY_STATUS, "", "message", "coins", "", "tasks", "", "Lcom/icq/wd/service/SecureApiClient$TaskInfo;", "wheelFreeLeft", "wheelCost", "spinsTotal", "chestOnline", "chestNeed", "chestOpened", "", "rankTier", "rankTierName", "weekPoints", "prevThreshold", "nextThreshold", "nextName", "bestTier", "lastWeekPoints", "weekKey", "totalPoints", "medals", "", "skins", "newMedals", "stats", "prize", "Lcom/icq/wd/service/SecureApiClient$PrizeInfo;", "gain", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;IIIIIZILjava/lang/String;IIILjava/lang/String;IILjava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/icq/wd/service/SecureApiClient$PrizeInfo;I)V", "getStatus", "()Ljava/lang/String;", "getMessage", "getCoins", "()I", "getTasks", "()Ljava/util/Map;", "getWheelFreeLeft", "getWheelCost", "getSpinsTotal", "getChestOnline", "getChestNeed", "getChestOpened", "()Z", "getRankTier", "getRankTierName", "getWeekPoints", "getPrevThreshold", "getNextThreshold", "getNextName", "getBestTier", "getLastWeekPoints", "getWeekKey", "getTotalPoints", "getMedals", "()Ljava/util/List;", "getSkins", "getNewMedals", "getStats", "getPrize", "()Lcom/icq/wd/service/SecureApiClient$PrizeInfo;", "getGain", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TaskState {
        public static final int $stable = 8;
        private final int bestTier;
        private final int chestNeed;
        private final int chestOnline;
        private final boolean chestOpened;
        private final int coins;
        private final int gain;
        private final int lastWeekPoints;
        private final List<String> medals;
        private final String message;
        private final List<String> newMedals;
        private final String nextName;
        private final int nextThreshold;
        private final int prevThreshold;
        private final PrizeInfo prize;
        private final int rankTier;
        private final String rankTierName;
        private final List<String> skins;
        private final int spinsTotal;
        private final Map<String, Integer> stats;
        private final String status;
        private final Map<String, TaskInfo> tasks;
        private final int totalPoints;
        private final String weekKey;
        private final int weekPoints;
        private final int wheelCost;
        private final int wheelFreeLeft;

        public TaskState() {
            this(null, null, 0, null, 0, 0, 0, 0, 0, false, 0, null, 0, 0, 0, null, 0, 0, null, 0, null, null, null, null, null, 0, 67108863, null);
        }

        public static /* synthetic */ TaskState copy$default(TaskState taskState, String str, String str2, int i, Map map, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, String str3, int i8, int i9, int i10, String str4, int i11, int i12, String str5, int i13, List list, List list2, List list3, Map map2, PrizeInfo prizeInfo, int i14, int i15, Object obj) {
            int i16;
            PrizeInfo prizeInfo2;
            String str6 = (i15 & 1) != 0 ? taskState.status : str;
            String str7 = (i15 & 2) != 0 ? taskState.message : str2;
            int i17 = (i15 & 4) != 0 ? taskState.coins : i;
            Map map3 = (i15 & 8) != 0 ? taskState.tasks : map;
            int i18 = (i15 & 16) != 0 ? taskState.wheelFreeLeft : i2;
            int i19 = (i15 & 32) != 0 ? taskState.wheelCost : i3;
            int i20 = (i15 & 64) != 0 ? taskState.spinsTotal : i4;
            int i21 = (i15 & 128) != 0 ? taskState.chestOnline : i5;
            int i22 = (i15 & 256) != 0 ? taskState.chestNeed : i6;
            boolean z2 = (i15 & 512) != 0 ? taskState.chestOpened : z;
            int i23 = (i15 & 1024) != 0 ? taskState.rankTier : i7;
            String str8 = (i15 & 2048) != 0 ? taskState.rankTierName : str3;
            int i24 = (i15 & 4096) != 0 ? taskState.weekPoints : i8;
            int i25 = (i15 & 8192) != 0 ? taskState.prevThreshold : i9;
            String str9 = str6;
            int i26 = (i15 & 16384) != 0 ? taskState.nextThreshold : i10;
            String str10 = (i15 & 32768) != 0 ? taskState.nextName : str4;
            int i27 = (i15 & 65536) != 0 ? taskState.bestTier : i11;
            int i28 = (i15 & 131072) != 0 ? taskState.lastWeekPoints : i12;
            String str11 = (i15 & 262144) != 0 ? taskState.weekKey : str5;
            int i29 = (i15 & 524288) != 0 ? taskState.totalPoints : i13;
            List list4 = (i15 & 1048576) != 0 ? taskState.medals : list;
            List list5 = (i15 & 2097152) != 0 ? taskState.skins : list2;
            List list6 = (i15 & 4194304) != 0 ? taskState.newMedals : list3;
            Map map4 = (i15 & 8388608) != 0 ? taskState.stats : map2;
            PrizeInfo prizeInfo3 = (i15 & 16777216) != 0 ? taskState.prize : prizeInfo;
            if ((i15 & 33554432) != 0) {
                prizeInfo2 = prizeInfo3;
                i16 = taskState.gain;
            } else {
                i16 = i14;
                prizeInfo2 = prizeInfo3;
            }
            return taskState.copy(str9, str7, i17, map3, i18, i19, i20, i21, i22, z2, i23, str8, i24, i25, i26, str10, i27, i28, str11, i29, list4, list5, list6, map4, prizeInfo2, i16);
        }

        /* renamed from: component1, reason: from getter */
        /* renamed from: component10, reason: from getter */
        public final boolean getChestOpened() {
            return this.chestOpened;
        }

        /* renamed from: component11, reason: from getter */
        public final int getRankTier() {
            return this.rankTier;
        }

        /* renamed from: component12, reason: from getter */
        public final String getRankTierName() {
            return this.rankTierName;
        }

        /* renamed from: component13, reason: from getter */
        public final int getWeekPoints() {
            return this.weekPoints;
        }

        /* renamed from: component14, reason: from getter */
        public final int getPrevThreshold() {
            return this.prevThreshold;
        }

        /* renamed from: component15, reason: from getter */
        public final int getNextThreshold() {
            return this.nextThreshold;
        }

        /* renamed from: component16, reason: from getter */
        public final String getNextName() {
            return this.nextName;
        }

        /* renamed from: component17, reason: from getter */
        public final int getBestTier() {
            return this.bestTier;
        }

        /* renamed from: component18, reason: from getter */
        public final int getLastWeekPoints() {
            return this.lastWeekPoints;
        }

        /* renamed from: component19, reason: from getter */
        public final String getWeekKey() {
            return this.weekKey;
        }

        /* renamed from: component2, reason: from getter */
        /* renamed from: component20, reason: from getter */
        public final int getTotalPoints() {
            return this.totalPoints;
        }

        public final List<String> component21() {
            return this.medals;
        }

        public final List<String> component22() {
            return this.skins;
        }

        public final List<String> component23() {
            return this.newMedals;
        }

        public final Map<String, Integer> component24() {
            return this.stats;
        }

        /* renamed from: component25, reason: from getter */
        public final PrizeInfo getPrize() {
            return this.prize;
        }

        /* renamed from: component26, reason: from getter */
        public final int getGain() {
            return this.gain;
        }

        /* renamed from: component3, reason: from getter */
        public final Map<String, TaskInfo> component4() {
            return this.tasks;
        }

        /* renamed from: component5, reason: from getter */
        public final int getWheelFreeLeft() {
            return this.wheelFreeLeft;
        }

        /* renamed from: component6, reason: from getter */
        public final int getWheelCost() {
            return this.wheelCost;
        }

        /* renamed from: component7, reason: from getter */
        public final int getSpinsTotal() {
            return this.spinsTotal;
        }

        /* renamed from: component8, reason: from getter */
        public final int getChestOnline() {
            return this.chestOnline;
        }

        /* renamed from: component9, reason: from getter */
        public final int getChestNeed() {
            return this.chestNeed;
        }

        public final TaskState copy(String status, String message, int coins, Map<String, TaskInfo> tasks, int wheelFreeLeft, int wheelCost, int spinsTotal, int chestOnline, int chestNeed, boolean chestOpened, int rankTier, String rankTierName, int weekPoints, int prevThreshold, int nextThreshold, String nextName, int bestTier, int lastWeekPoints, String weekKey, int totalPoints, List<String> medals, List<String> skins, List<String> newMedals, Map<String, Integer> stats, PrizeInfo prize, int gain) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(tasks, "tasks");
            Intrinsics.checkNotNullParameter(rankTierName, "rankTierName");
            Intrinsics.checkNotNullParameter(nextName, "nextName");
            Intrinsics.checkNotNullParameter(weekKey, "weekKey");
            Intrinsics.checkNotNullParameter(medals, "medals");
            Intrinsics.checkNotNullParameter(skins, "skins");
            Intrinsics.checkNotNullParameter(newMedals, "newMedals");
            Intrinsics.checkNotNullParameter(stats, "stats");
            return new TaskState(status, message, coins, tasks, wheelFreeLeft, wheelCost, spinsTotal, chestOnline, chestNeed, chestOpened, rankTier, rankTierName, weekPoints, prevThreshold, nextThreshold, nextName, bestTier, lastWeekPoints, weekKey, totalPoints, medals, skins, newMedals, stats, prize, gain);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TaskState)) {
                return false;
            }
            TaskState taskState = (TaskState) other;
            return Intrinsics.areEqual(this.status, taskState.status) && Intrinsics.areEqual(this.message, taskState.message) && this.coins == taskState.coins && Intrinsics.areEqual(this.tasks, taskState.tasks) && this.wheelFreeLeft == taskState.wheelFreeLeft && this.wheelCost == taskState.wheelCost && this.spinsTotal == taskState.spinsTotal && this.chestOnline == taskState.chestOnline && this.chestNeed == taskState.chestNeed && this.chestOpened == taskState.chestOpened && this.rankTier == taskState.rankTier && Intrinsics.areEqual(this.rankTierName, taskState.rankTierName) && this.weekPoints == taskState.weekPoints && this.prevThreshold == taskState.prevThreshold && this.nextThreshold == taskState.nextThreshold && Intrinsics.areEqual(this.nextName, taskState.nextName) && this.bestTier == taskState.bestTier && this.lastWeekPoints == taskState.lastWeekPoints && Intrinsics.areEqual(this.weekKey, taskState.weekKey) && this.totalPoints == taskState.totalPoints && Intrinsics.areEqual(this.medals, taskState.medals) && Intrinsics.areEqual(this.skins, taskState.skins) && Intrinsics.areEqual(this.newMedals, taskState.newMedals) && Intrinsics.areEqual(this.stats, taskState.stats) && Intrinsics.areEqual(this.prize, taskState.prize) && this.gain == taskState.gain;
        }

        public int hashCode() {
            int hashCode = ((((((((((((((((((((((((((((((((((((((((((((((this.status.hashCode() * 31) + this.message.hashCode()) * 31) + Integer.hashCode(this.coins)) * 31) + this.tasks.hashCode()) * 31) + Integer.hashCode(this.wheelFreeLeft)) * 31) + Integer.hashCode(this.wheelCost)) * 31) + Integer.hashCode(this.spinsTotal)) * 31) + Integer.hashCode(this.chestOnline)) * 31) + Integer.hashCode(this.chestNeed)) * 31) + Boolean.hashCode(this.chestOpened)) * 31) + Integer.hashCode(this.rankTier)) * 31) + this.rankTierName.hashCode()) * 31) + Integer.hashCode(this.weekPoints)) * 31) + Integer.hashCode(this.prevThreshold)) * 31) + Integer.hashCode(this.nextThreshold)) * 31) + this.nextName.hashCode()) * 31) + Integer.hashCode(this.bestTier)) * 31) + Integer.hashCode(this.lastWeekPoints)) * 31) + this.weekKey.hashCode()) * 31) + Integer.hashCode(this.totalPoints)) * 31) + this.medals.hashCode()) * 31) + this.skins.hashCode()) * 31) + this.newMedals.hashCode()) * 31) + this.stats.hashCode()) * 31;
            PrizeInfo prizeInfo = this.prize;
            return ((hashCode + (prizeInfo == null ? 0 : prizeInfo.hashCode())) * 31) + Integer.hashCode(this.gain);
        }

        public String toString() {
            return "TaskState(status=" + this.status + ", message=" + this.message + ", coins=" + this.coins + ", tasks=" + this.tasks + ", wheelFreeLeft=" + this.wheelFreeLeft + ", wheelCost=" + this.wheelCost + ", spinsTotal=" + this.spinsTotal + ", chestOnline=" + this.chestOnline + ", chestNeed=" + this.chestNeed + ", chestOpened=" + this.chestOpened + ", rankTier=" + this.rankTier + ", rankTierName=" + this.rankTierName + ", weekPoints=" + this.weekPoints + ", prevThreshold=" + this.prevThreshold + ", nextThreshold=" + this.nextThreshold + ", nextName=" + this.nextName + ", bestTier=" + this.bestTier + ", lastWeekPoints=" + this.lastWeekPoints + ", weekKey=" + this.weekKey + ", totalPoints=" + this.totalPoints + ", medals=" + this.medals + ", skins=" + this.skins + ", newMedals=" + this.newMedals + ", stats=" + this.stats + ", prize=" + this.prize + ", gain=" + this.gain + ")";
        }

        public TaskState(String status, String message, int i, Map<String, TaskInfo> tasks, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, String rankTierName, int i8, int i9, int i10, String nextName, int i11, int i12, String weekKey, int i13, List<String> medals, List<String> skins, List<String> newMedals, Map<String, Integer> stats, PrizeInfo prizeInfo, int i14) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(tasks, "tasks");
            Intrinsics.checkNotNullParameter(rankTierName, "rankTierName");
            Intrinsics.checkNotNullParameter(nextName, "nextName");
            Intrinsics.checkNotNullParameter(weekKey, "weekKey");
            Intrinsics.checkNotNullParameter(medals, "medals");
            Intrinsics.checkNotNullParameter(skins, "skins");
            Intrinsics.checkNotNullParameter(newMedals, "newMedals");
            Intrinsics.checkNotNullParameter(stats, "stats");
            this.status = status;
            this.message = message;
            this.coins = i;
            this.tasks = tasks;
            this.wheelFreeLeft = i2;
            this.wheelCost = i3;
            this.spinsTotal = i4;
            this.chestOnline = i5;
            this.chestNeed = i6;
            this.chestOpened = z;
            this.rankTier = i7;
            this.rankTierName = rankTierName;
            this.weekPoints = i8;
            this.prevThreshold = i9;
            this.nextThreshold = i10;
            this.nextName = nextName;
            this.bestTier = i11;
            this.lastWeekPoints = i12;
            this.weekKey = weekKey;
            this.totalPoints = i13;
            this.medals = medals;
            this.skins = skins;
            this.newMedals = newMedals;
            this.stats = stats;
            this.prize = prizeInfo;
            this.gain = i14;
        }

        public /* synthetic */ TaskState(String str, String str2, int i, Map map, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, String str3, int i8, int i9, int i10, String str4, int i11, int i12, String str5, int i13, List list, List list2, List list3, Map map2, PrizeInfo prizeInfo, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this((i15 & 1) != 0 ? "error" : str, (i15 & 2) != 0 ? "" : str2, (i15 & 4) != 0 ? 0 : i, (i15 & 8) != 0 ? MapsKt.emptyMap() : map, (i15 & 16) != 0 ? 0 : i2, (i15 & 32) != 0 ? 100 : i3, (i15 & 64) != 0 ? 0 : i4, (i15 & 128) != 0 ? 0 : i5, (i15 & 256) != 0 ? 1800 : i6, (i15 & 512) != 0 ? false : z, (i15 & 1024) != 0 ? 0 : i7, (i15 & 2048) != 0 ? "青铜" : str3, (i15 & 4096) != 0 ? 0 : i8, (i15 & 8192) != 0 ? 0 : i9, (i15 & 16384) != 0 ? 0 : i10, (i15 & 32768) != 0 ? "" : str4, (i15 & 65536) != 0 ? 0 : i11, (i15 & 131072) != 0 ? 0 : i12, (i15 & 262144) == 0 ? str5 : "", (i15 & 524288) != 0 ? 0 : i13, (i15 & 1048576) != 0 ? CollectionsKt.emptyList() : list, (i15 & 2097152) != 0 ? CollectionsKt.emptyList() : list2, (i15 & 4194304) != 0 ? CollectionsKt.emptyList() : list3, (i15 & 8388608) != 0 ? MapsKt.emptyMap() : map2, (i15 & 16777216) != 0 ? null : prizeInfo, (i15 & 33554432) != 0 ? 0 : i14);
        }

        public final Map<String, TaskInfo> getTasks() {
            return this.tasks;
        }

        public final List<String> getMedals() {
            return this.medals;
        }

        public final List<String> getSkins() {
            return this.skins;
        }

        public final List<String> getNewMedals() {
            return this.newMedals;
        }

        public final Map<String, Integer> getStats() {
            return this.stats;
        }

    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v3 com.icq.wd.service.SecureApiClient$TaskState, still in use, count: 2, list:
          (r3v3 com.icq.wd.service.SecureApiClient$TaskState) from 0x0188: MOVE (r2v2 com.icq.wd.service.SecureApiClient$TaskState) = (r3v3 com.icq.wd.service.SecureApiClient$TaskState)
          (r3v3 com.icq.wd.service.SecureApiClient$TaskState) from 0x0181: MOVE (r2v31 com.icq.wd.service.SecureApiClient$TaskState) = (r3v3 com.icq.wd.service.SecureApiClient$TaskState)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public final TaskState parseTaskState(JSONObject json) {
        return emptyTaskState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0099 A[Catch: Exception -> 0x009e, TRY_LEAVE, TryCatch #0 {Exception -> 0x009e, blocks: (B:11:0x0037, B:12:0x0094, B:16:0x0099, B:22:0x0046, B:25:0x004f), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object taskRequest(Context context, Function1 fill, Continuation continuation) {
        return ioWrap(continuation, emptyTaskState());
    }

    public static /* synthetic */ Object taskState$default(SecureApiClient secureApiClient, Context context, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return secureApiClient.taskState(context, i, continuation);
    }

    public final Object taskState(Context context, final int i, Continuation continuation) {
        return taskRequest(context, new Function1() { // from class: com.icq.wd.service.SecureApiClient$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SecureApiClient.taskState$lambda$6(i, (JSONObject) obj);
            }
        }, continuation);
    }

    static final Unit taskState$lambda$6(int i, JSONObject taskRequest) {
        Intrinsics.checkNotNullParameter(taskRequest, "$this$taskRequest");
        taskRequest.put("action", "task_state");
        if (i > 0) {
            taskRequest.put("onlineDelta", i);
        }
        return Unit.INSTANCE;
    }

    public final Object taskEvent(Context context, final String str, Continuation continuation) {
        return ioWrap(continuation, emptyTaskState());
    }

    static final Unit taskEvent$lambda$7(String str, JSONObject taskRequest) {
        Intrinsics.checkNotNullParameter(taskRequest, "$this$taskRequest");
        taskRequest.put("action", "task_event");
        taskRequest.put(NotificationCompat.CATEGORY_EVENT, str);
        return Unit.INSTANCE;
    }

    public final Object taskClaim(Context context, final String str, Continuation continuation) {
        return ioWrap(continuation, emptyTaskState());
    }

    static final Unit taskClaim$lambda$8(String str, JSONObject taskRequest) {
        Intrinsics.checkNotNullParameter(taskRequest, "$this$taskRequest");
        taskRequest.put("action", "task_claim");
        taskRequest.put("task", str);
        return Unit.INSTANCE;
    }

    static final Unit wheelSpin$lambda$9(JSONObject taskRequest) {
        Intrinsics.checkNotNullParameter(taskRequest, "$this$taskRequest");
        taskRequest.put("action", "wheel_spin");
        return Unit.INSTANCE;
    }

    public final Object wheelSpin(Context context, Continuation continuation) {
        return ioWrap(continuation, emptyTaskState());
    }

    static final Unit chestOpen$lambda$10(JSONObject taskRequest) {
        Intrinsics.checkNotNullParameter(taskRequest, "$this$taskRequest");
        taskRequest.put("action", "chest_open");
        return Unit.INSTANCE;
    }

    public final Object chestOpen(Context context, Continuation continuation) {
        return ioWrap(continuation, emptyTaskState());
    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003Jw\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006."}, d2 = {"Lcom/icq/wd/service/SecureApiClient$PromoTicket;", "", "ticketNo", "", "platform", "contentUrl", "nickname", "note", NotificationCompat.CATEGORY_STATUS, "rewardType", "rewardCard", "rejectReason", "createdAt", "reviewedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTicketNo", "()Ljava/lang/String;", "getPlatform", "getContentUrl", "getNickname", "getNote", "getStatus", "getRewardType", "getRewardCard", "getRejectReason", "getCreatedAt", "getReviewedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PromoTicket {
        public static final int $stable = 0;
        private final String contentUrl;
        private final String createdAt;
        private final String nickname;
        private final String note;
        private final String platform;
        private final String rejectReason;
        private final String reviewedAt;
        private final String rewardCard;
        private final String rewardType;
        private final String status;
        private final String ticketNo;

        public PromoTicket() {
            this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }

        public static /* synthetic */ PromoTicket copy$default(PromoTicket promoTicket, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
            if ((i & 1) != 0) {
                str = promoTicket.ticketNo;
            }
            if ((i & 2) != 0) {
                str2 = promoTicket.platform;
            }
            if ((i & 4) != 0) {
                str3 = promoTicket.contentUrl;
            }
            if ((i & 8) != 0) {
                str4 = promoTicket.nickname;
            }
            if ((i & 16) != 0) {
                str5 = promoTicket.note;
            }
            if ((i & 32) != 0) {
                str6 = promoTicket.status;
            }
            if ((i & 64) != 0) {
                str7 = promoTicket.rewardType;
            }
            if ((i & 128) != 0) {
                str8 = promoTicket.rewardCard;
            }
            if ((i & 256) != 0) {
                str9 = promoTicket.rejectReason;
            }
            if ((i & 512) != 0) {
                str10 = promoTicket.createdAt;
            }
            if ((i & 1024) != 0) {
                str11 = promoTicket.reviewedAt;
            }
            String str12 = str10;
            String str13 = str11;
            String str14 = str8;
            String str15 = str9;
            String str16 = str6;
            String str17 = str7;
            String str18 = str5;
            String str19 = str3;
            return promoTicket.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTicketNo() {
            return this.ticketNo;
        }

        /* renamed from: component10, reason: from getter */
        public final String getCreatedAt() {
            return this.createdAt;
        }

        /* renamed from: component11, reason: from getter */
        public final String getReviewedAt() {
            return this.reviewedAt;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPlatform() {
            return this.platform;
        }

        /* renamed from: component3, reason: from getter */
        public final String getContentUrl() {
            return this.contentUrl;
        }

        /* renamed from: component4, reason: from getter */
        public final String getNickname() {
            return this.nickname;
        }

        /* renamed from: component5, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        /* renamed from: component6, reason: from getter */
        /* renamed from: component7, reason: from getter */
        public final String getRewardType() {
            return this.rewardType;
        }

        /* renamed from: component8, reason: from getter */
        public final String getRewardCard() {
            return this.rewardCard;
        }

        /* renamed from: component9, reason: from getter */
        public final String getRejectReason() {
            return this.rejectReason;
        }

        public final PromoTicket copy(String ticketNo, String platform, String contentUrl, String nickname, String note, String status, String rewardType, String rewardCard, String rejectReason, String createdAt, String reviewedAt) {
            Intrinsics.checkNotNullParameter(ticketNo, "ticketNo");
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(contentUrl, "contentUrl");
            Intrinsics.checkNotNullParameter(nickname, "nickname");
            Intrinsics.checkNotNullParameter(note, "note");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(rewardType, "rewardType");
            Intrinsics.checkNotNullParameter(rewardCard, "rewardCard");
            Intrinsics.checkNotNullParameter(rejectReason, "rejectReason");
            Intrinsics.checkNotNullParameter(createdAt, "createdAt");
            Intrinsics.checkNotNullParameter(reviewedAt, "reviewedAt");
            return new PromoTicket(ticketNo, platform, contentUrl, nickname, note, status, rewardType, rewardCard, rejectReason, createdAt, reviewedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PromoTicket)) {
                return false;
            }
            PromoTicket promoTicket = (PromoTicket) other;
            return Intrinsics.areEqual(this.ticketNo, promoTicket.ticketNo) && Intrinsics.areEqual(this.platform, promoTicket.platform) && Intrinsics.areEqual(this.contentUrl, promoTicket.contentUrl) && Intrinsics.areEqual(this.nickname, promoTicket.nickname) && Intrinsics.areEqual(this.note, promoTicket.note) && Intrinsics.areEqual(this.status, promoTicket.status) && Intrinsics.areEqual(this.rewardType, promoTicket.rewardType) && Intrinsics.areEqual(this.rewardCard, promoTicket.rewardCard) && Intrinsics.areEqual(this.rejectReason, promoTicket.rejectReason) && Intrinsics.areEqual(this.createdAt, promoTicket.createdAt) && Intrinsics.areEqual(this.reviewedAt, promoTicket.reviewedAt);
        }

        public int hashCode() {
            return (((((((((((((((((((this.ticketNo.hashCode() * 31) + this.platform.hashCode()) * 31) + this.contentUrl.hashCode()) * 31) + this.nickname.hashCode()) * 31) + this.note.hashCode()) * 31) + this.status.hashCode()) * 31) + this.rewardType.hashCode()) * 31) + this.rewardCard.hashCode()) * 31) + this.rejectReason.hashCode()) * 31) + this.createdAt.hashCode()) * 31) + this.reviewedAt.hashCode();
        }

        public String toString() {
            return "PromoTicket(ticketNo=" + this.ticketNo + ", platform=" + this.platform + ", contentUrl=" + this.contentUrl + ", nickname=" + this.nickname + ", note=" + this.note + ", status=" + this.status + ", rewardType=" + this.rewardType + ", rewardCard=" + this.rewardCard + ", rejectReason=" + this.rejectReason + ", createdAt=" + this.createdAt + ", reviewedAt=" + this.reviewedAt + ")";
        }

        public PromoTicket(String ticketNo, String platform, String contentUrl, String nickname, String note, String status, String rewardType, String rewardCard, String rejectReason, String createdAt, String reviewedAt) {
            Intrinsics.checkNotNullParameter(ticketNo, "ticketNo");
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(contentUrl, "contentUrl");
            Intrinsics.checkNotNullParameter(nickname, "nickname");
            Intrinsics.checkNotNullParameter(note, "note");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(rewardType, "rewardType");
            Intrinsics.checkNotNullParameter(rewardCard, "rewardCard");
            Intrinsics.checkNotNullParameter(rejectReason, "rejectReason");
            Intrinsics.checkNotNullParameter(createdAt, "createdAt");
            Intrinsics.checkNotNullParameter(reviewedAt, "reviewedAt");
            this.ticketNo = ticketNo;
            this.platform = platform;
            this.contentUrl = contentUrl;
            this.nickname = nickname;
            this.note = note;
            this.status = status;
            this.rewardType = rewardType;
            this.rewardCard = rewardCard;
            this.rejectReason = rejectReason;
            this.createdAt = createdAt;
            this.reviewedAt = reviewedAt;
        }

        public /* synthetic */ PromoTicket(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11);
        }

    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003Ja\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\bHÆ\u0001J\u0013\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0006HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018¨\u0006,"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$PromoState;", "", NotificationCompat.CATEGORY_STATUS, "", "message", "approvedCount", "", "canSubmit", "", "blockReason", "latest", "Lcom/icq/wd/service/SecureApiClient$PromoTicket;", "rewardCards", "", "Lcom/icq/wd/service/SecureApiClient$PromoReward;", "loaded", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Lcom/icq/wd/service/SecureApiClient$PromoTicket;Ljava/util/List;Z)V", "getStatus", "()Ljava/lang/String;", "getMessage", "getApprovedCount", "()I", "getCanSubmit", "()Z", "getBlockReason", "getLatest", "()Lcom/icq/wd/service/SecureApiClient$PromoTicket;", "getRewardCards", "()Ljava/util/List;", "getLoaded", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PromoState {
        public static final int $stable = 8;
        private final int approvedCount;
        private final String blockReason;
        private final boolean canSubmit;
        private final PromoTicket latest;
        private final boolean loaded;
        private final String message;
        private final List<PromoReward> rewardCards;
        private final String status;

        public PromoState() {
            this(null, null, 0, false, null, null, null, false, 255, null);
        }

        public static /* synthetic */ PromoState copy$default(PromoState promoState, String str, String str2, int i, boolean z, String str3, PromoTicket promoTicket, List list, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = promoState.status;
            }
            if ((i2 & 2) != 0) {
                str2 = promoState.message;
            }
            if ((i2 & 4) != 0) {
                i = promoState.approvedCount;
            }
            if ((i2 & 8) != 0) {
                z = promoState.canSubmit;
            }
            if ((i2 & 16) != 0) {
                str3 = promoState.blockReason;
            }
            if ((i2 & 32) != 0) {
                promoTicket = promoState.latest;
            }
            if ((i2 & 64) != 0) {
                list = promoState.rewardCards;
            }
            if ((i2 & 128) != 0) {
                z2 = promoState.loaded;
            }
            List list2 = list;
            boolean z3 = z2;
            String str4 = str3;
            PromoTicket promoTicket2 = promoTicket;
            return promoState.copy(str, str2, i, z, str4, promoTicket2, list2, z3);
        }

        /* renamed from: component1, reason: from getter */
        /* renamed from: component2, reason: from getter */
        /* renamed from: component3, reason: from getter */
        public final int getApprovedCount() {
            return this.approvedCount;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getCanSubmit() {
            return this.canSubmit;
        }

        /* renamed from: component5, reason: from getter */
        public final String getBlockReason() {
            return this.blockReason;
        }

        /* renamed from: component6, reason: from getter */
        public final PromoTicket getLatest() {
            return this.latest;
        }

        public final List<PromoReward> component7() {
            return this.rewardCards;
        }

        /* renamed from: component8, reason: from getter */
        public final boolean getLoaded() {
            return this.loaded;
        }

        public final PromoState copy(String status, String message, int approvedCount, boolean canSubmit, String blockReason, PromoTicket latest, List<PromoReward> rewardCards, boolean loaded) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(blockReason, "blockReason");
            Intrinsics.checkNotNullParameter(rewardCards, "rewardCards");
            return new PromoState(status, message, approvedCount, canSubmit, blockReason, latest, rewardCards, loaded);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PromoState)) {
                return false;
            }
            PromoState promoState = (PromoState) other;
            return Intrinsics.areEqual(this.status, promoState.status) && Intrinsics.areEqual(this.message, promoState.message) && this.approvedCount == promoState.approvedCount && this.canSubmit == promoState.canSubmit && Intrinsics.areEqual(this.blockReason, promoState.blockReason) && Intrinsics.areEqual(this.latest, promoState.latest) && Intrinsics.areEqual(this.rewardCards, promoState.rewardCards) && this.loaded == promoState.loaded;
        }

        public int hashCode() {
            int hashCode = ((((((((this.status.hashCode() * 31) + this.message.hashCode()) * 31) + Integer.hashCode(this.approvedCount)) * 31) + Boolean.hashCode(this.canSubmit)) * 31) + this.blockReason.hashCode()) * 31;
            PromoTicket promoTicket = this.latest;
            return ((((hashCode + (promoTicket == null ? 0 : promoTicket.hashCode())) * 31) + this.rewardCards.hashCode()) * 31) + Boolean.hashCode(this.loaded);
        }

        public String toString() {
            return "PromoState(status=" + this.status + ", message=" + this.message + ", approvedCount=" + this.approvedCount + ", canSubmit=" + this.canSubmit + ", blockReason=" + this.blockReason + ", latest=" + this.latest + ", rewardCards=" + this.rewardCards + ", loaded=" + this.loaded + ")";
        }

        public PromoState(String status, String message, int i, boolean z, String blockReason, PromoTicket promoTicket, List<PromoReward> rewardCards, boolean z2) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(blockReason, "blockReason");
            Intrinsics.checkNotNullParameter(rewardCards, "rewardCards");
            this.status = status;
            this.message = message;
            this.approvedCount = i;
            this.canSubmit = z;
            this.blockReason = blockReason;
            this.latest = promoTicket;
            this.rewardCards = rewardCards;
            this.loaded = z2;
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
    public /* synthetic */ PromoState(String str, String str2, int i, boolean z, String str3, PromoTicket promoTicket, List list, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, z, str3, promoTicket, list, z2);
    }
    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$PromoReward;", "", "ticketNo", "", "cardKey", "reviewedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTicketNo", "()Ljava/lang/String;", "getCardKey", "getReviewedAt", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PromoReward {
        public static final int $stable = 0;
        private final String cardKey;
        private final String reviewedAt;
        private final String ticketNo;

        public PromoReward() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ PromoReward copy$default(PromoReward promoReward, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = promoReward.ticketNo;
            }
            if ((i & 2) != 0) {
                str2 = promoReward.cardKey;
            }
            if ((i & 4) != 0) {
                str3 = promoReward.reviewedAt;
            }
            return promoReward.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        /* renamed from: component2, reason: from getter */
        /* renamed from: component3, reason: from getter */
        public final PromoReward copy(String ticketNo, String cardKey, String reviewedAt) {
            Intrinsics.checkNotNullParameter(ticketNo, "ticketNo");
            Intrinsics.checkNotNullParameter(cardKey, "cardKey");
            Intrinsics.checkNotNullParameter(reviewedAt, "reviewedAt");
            return new PromoReward(ticketNo, cardKey, reviewedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PromoReward)) {
                return false;
            }
            PromoReward promoReward = (PromoReward) other;
            return Intrinsics.areEqual(this.ticketNo, promoReward.ticketNo) && Intrinsics.areEqual(this.cardKey, promoReward.cardKey) && Intrinsics.areEqual(this.reviewedAt, promoReward.reviewedAt);
        }

        public int hashCode() {
            return (((this.ticketNo.hashCode() * 31) + this.cardKey.hashCode()) * 31) + this.reviewedAt.hashCode();
        }

        public String toString() {
            return "PromoReward(ticketNo=" + this.ticketNo + ", cardKey=" + this.cardKey + ", reviewedAt=" + this.reviewedAt + ")";
        }

        public PromoReward(String ticketNo, String cardKey, String reviewedAt) {
            Intrinsics.checkNotNullParameter(ticketNo, "ticketNo");
            Intrinsics.checkNotNullParameter(cardKey, "cardKey");
            Intrinsics.checkNotNullParameter(reviewedAt, "reviewedAt");
            this.ticketNo = ticketNo;
            this.cardKey = cardKey;
            this.reviewedAt = reviewedAt;
        }

        public /* synthetic */ PromoReward(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
        }

    }

    private final PromoState parsePromoState(JSONObject json) {
        PromoTicket promoTicket;
        boolean z;
        int i;
        String optString;
        JSONArray optJSONArray;
        JSONObject optJSONObject;
        JSONObject optJSONObject2 = json.optJSONObject(NotificationCompat.CATEGORY_PROMO);
        if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("latest")) == null) {
            promoTicket = null;
        } else {
            String optString2 = optJSONObject.optString("ticketNo", "");
            Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
            String optString3 = optJSONObject.optString("platform", "");
            Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
            String optString4 = optJSONObject.optString("contentUrl", "");
            Intrinsics.checkNotNullExpressionValue(optString4, "optString(...)");
            String optString5 = optJSONObject.optString("nickname", "");
            Intrinsics.checkNotNullExpressionValue(optString5, "optString(...)");
            String optString6 = optJSONObject.optString("note", "");
            Intrinsics.checkNotNullExpressionValue(optString6, "optString(...)");
            String optString7 = optJSONObject.optString(NotificationCompat.CATEGORY_STATUS, "");
            Intrinsics.checkNotNullExpressionValue(optString7, "optString(...)");
            String optString8 = optJSONObject.optString("rewardType", "");
            Intrinsics.checkNotNullExpressionValue(optString8, "optString(...)");
            String optString9 = optJSONObject.optString("rewardCard", "");
            Intrinsics.checkNotNullExpressionValue(optString9, "optString(...)");
            String optString10 = optJSONObject.optString("rejectReason", "");
            Intrinsics.checkNotNullExpressionValue(optString10, "optString(...)");
            String optString11 = optJSONObject.optString("createdAt", "");
            Intrinsics.checkNotNullExpressionValue(optString11, "optString(...)");
            String optString12 = optJSONObject.optString("reviewedAt", "");
            Intrinsics.checkNotNullExpressionValue(optString12, "optString(...)");
            promoTicket = new PromoTicket(optString2, optString3, optString4, optString5, optString6, optString7, optString8, optString9, optString10, optString11, optString12);
        }
        PromoTicket promoTicket2 = promoTicket;
        ArrayList arrayList = new ArrayList();
        if (optJSONObject2 != null && (optJSONArray = optJSONObject2.optJSONArray("rewardCards")) != null) {
            int length = optJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject optJSONObject3 = optJSONArray.optJSONObject(i2);
                if (optJSONObject3 != null) {
                    String optString13 = optJSONObject3.optString("ticketNo", "");
                    Intrinsics.checkNotNullExpressionValue(optString13, "optString(...)");
                    String optString14 = optJSONObject3.optString("cardKey", "");
                    Intrinsics.checkNotNullExpressionValue(optString14, "optString(...)");
                    String optString15 = optJSONObject3.optString("reviewedAt", "");
                    Intrinsics.checkNotNullExpressionValue(optString15, "optString(...)");
                    arrayList.add(new PromoReward(optString13, optString14, optString15));
                }
            }
        }
        String optString16 = json.optString(NotificationCompat.CATEGORY_STATUS, "error");
        Intrinsics.checkNotNullExpressionValue(optString16, "optString(...)");
        String optString17 = json.optString("message", "");
        Intrinsics.checkNotNullExpressionValue(optString17, "optString(...)");
        if (optJSONObject2 != null) {
            z = false;
            i = optJSONObject2.optInt("approvedCount", 0);
        } else {
            z = false;
            i = 0;
        }
        return new PromoState(optString16, optString17, i, optJSONObject2 != null ? optJSONObject2.optBoolean("canSubmit", z) : z, (optJSONObject2 == null || (optString = optJSONObject2.optString("blockReason", "")) == null) ? "" : optString, promoTicket2, arrayList, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0095 A[Catch: Exception -> 0x00ab, TryCatch #0 {Exception -> 0x00ab, blocks: (B:11:0x0037, B:12:0x0090, B:16:0x0095, B:18:0x00a5, B:24:0x0046, B:27:0x004f), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object promoRequest(Context context, Function1 fill, Continuation continuation) {
        return ioWrap(continuation, emptyPromoState());
    }

    static final Unit promoState$lambda$14(JSONObject promoRequest) {
        Intrinsics.checkNotNullParameter(promoRequest, "$this$promoRequest");
        promoRequest.put("action", "promo_state");
        return Unit.INSTANCE;
    }

    public final Object promoState(Context context, Continuation continuation) {
        return ioWrap(continuation, emptyPromoState());
    }
    public final Object promoSubmit(Context context, final String str, final String str2, final String str3, final String str4, Continuation continuation) {
        return ioWrap(continuation, emptyPromoState());
    }
    static final Unit promoSubmit$lambda$15(String str, String str2, String str3, String str4, JSONObject promoRequest) {
        Intrinsics.checkNotNullParameter(promoRequest, "$this$promoRequest");
        promoRequest.put("action", "promo_submit");
        promoRequest.put("platform", str);
        promoRequest.put("contentUrl", str2);
        if (!StringsKt.isBlank(str3)) {
            promoRequest.put("nickname", str3);
        }
        if (!StringsKt.isBlank(str4)) {
            promoRequest.put("note", str4);
        }
        return Unit.INSTANCE;
    }

    static final Unit promoWithdraw$lambda$16(JSONObject promoRequest) {
        Intrinsics.checkNotNullParameter(promoRequest, "$this$promoRequest");
        promoRequest.put("action", "promo_withdraw");
        return Unit.INSTANCE;
    }

    public final Object promoWithdraw(Context context, Continuation continuation) {
        return ioWrap(continuation, emptyPromoState());
    }
    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jm\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\tHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006,"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$FeedbackItem;", "", "fbNo", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "content", "contact", NotificationCompat.CATEGORY_STATUS, "rewardCoins", "", "adminNote", "rejectReason", "createdAt", "reviewedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFbNo", "()Ljava/lang/String;", "getType", "getContent", "getContact", "getStatus", "getRewardCoins", "()I", "getAdminNote", "getRejectReason", "getCreatedAt", "getReviewedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FeedbackItem {
        public static final int $stable = 0;
        private final String adminNote;
        private final String contact;
        private final String content;
        private final String createdAt;
        private final String fbNo;
        private final String rejectReason;
        private final String reviewedAt;
        private final int rewardCoins;
        private final String status;
        private final String type;

        public FeedbackItem() {
            this(null, null, null, null, null, 0, null, null, null, null, 1023, null);
        }

        public static /* synthetic */ FeedbackItem copy$default(FeedbackItem feedbackItem, String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, String str9, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = feedbackItem.fbNo;
            }
            if ((i2 & 2) != 0) {
                str2 = feedbackItem.type;
            }
            if ((i2 & 4) != 0) {
                str3 = feedbackItem.content;
            }
            if ((i2 & 8) != 0) {
                str4 = feedbackItem.contact;
            }
            if ((i2 & 16) != 0) {
                str5 = feedbackItem.status;
            }
            if ((i2 & 32) != 0) {
                i = feedbackItem.rewardCoins;
            }
            if ((i2 & 64) != 0) {
                str6 = feedbackItem.adminNote;
            }
            if ((i2 & 128) != 0) {
                str7 = feedbackItem.rejectReason;
            }
            if ((i2 & 256) != 0) {
                str8 = feedbackItem.createdAt;
            }
            if ((i2 & 512) != 0) {
                str9 = feedbackItem.reviewedAt;
            }
            String str10 = str8;
            String str11 = str9;
            String str12 = str6;
            String str13 = str7;
            String str14 = str5;
            int i3 = i;
            return feedbackItem.copy(str, str2, str3, str4, str14, i3, str12, str13, str10, str11);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFbNo() {
            return this.fbNo;
        }

        /* renamed from: component10, reason: from getter */
        /* renamed from: component2, reason: from getter */
        /* renamed from: component3, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* renamed from: component4, reason: from getter */
        public final String getContact() {
            return this.contact;
        }

        /* renamed from: component5, reason: from getter */
        /* renamed from: component6, reason: from getter */
        public final int getRewardCoins() {
            return this.rewardCoins;
        }

        /* renamed from: component7, reason: from getter */
        public final String getAdminNote() {
            return this.adminNote;
        }

        /* renamed from: component8, reason: from getter */
        /* renamed from: component9, reason: from getter */
        public final FeedbackItem copy(String fbNo, String type, String content, String contact, String status, int rewardCoins, String adminNote, String rejectReason, String createdAt, String reviewedAt) {
            Intrinsics.checkNotNullParameter(fbNo, "fbNo");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(contact, "contact");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(adminNote, "adminNote");
            Intrinsics.checkNotNullParameter(rejectReason, "rejectReason");
            Intrinsics.checkNotNullParameter(createdAt, "createdAt");
            Intrinsics.checkNotNullParameter(reviewedAt, "reviewedAt");
            return new FeedbackItem(fbNo, type, content, contact, status, rewardCoins, adminNote, rejectReason, createdAt, reviewedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeedbackItem)) {
                return false;
            }
            FeedbackItem feedbackItem = (FeedbackItem) other;
            return Intrinsics.areEqual(this.fbNo, feedbackItem.fbNo) && Intrinsics.areEqual(this.type, feedbackItem.type) && Intrinsics.areEqual(this.content, feedbackItem.content) && Intrinsics.areEqual(this.contact, feedbackItem.contact) && Intrinsics.areEqual(this.status, feedbackItem.status) && this.rewardCoins == feedbackItem.rewardCoins && Intrinsics.areEqual(this.adminNote, feedbackItem.adminNote) && Intrinsics.areEqual(this.rejectReason, feedbackItem.rejectReason) && Intrinsics.areEqual(this.createdAt, feedbackItem.createdAt) && Intrinsics.areEqual(this.reviewedAt, feedbackItem.reviewedAt);
        }

        public int hashCode() {
            return (((((((((((((((((this.fbNo.hashCode() * 31) + this.type.hashCode()) * 31) + this.content.hashCode()) * 31) + this.contact.hashCode()) * 31) + this.status.hashCode()) * 31) + Integer.hashCode(this.rewardCoins)) * 31) + this.adminNote.hashCode()) * 31) + this.rejectReason.hashCode()) * 31) + this.createdAt.hashCode()) * 31) + this.reviewedAt.hashCode();
        }

        public String toString() {
            return "FeedbackItem(fbNo=" + this.fbNo + ", type=" + this.type + ", content=" + this.content + ", contact=" + this.contact + ", status=" + this.status + ", rewardCoins=" + this.rewardCoins + ", adminNote=" + this.adminNote + ", rejectReason=" + this.rejectReason + ", createdAt=" + this.createdAt + ", reviewedAt=" + this.reviewedAt + ")";
        }

        public FeedbackItem(String fbNo, String type, String content, String contact, String status, int i, String adminNote, String rejectReason, String createdAt, String reviewedAt) {
            Intrinsics.checkNotNullParameter(fbNo, "fbNo");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(contact, "contact");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(adminNote, "adminNote");
            Intrinsics.checkNotNullParameter(rejectReason, "rejectReason");
            Intrinsics.checkNotNullParameter(createdAt, "createdAt");
            Intrinsics.checkNotNullParameter(reviewedAt, "reviewedAt");
            this.fbNo = fbNo;
            this.type = type;
            this.content = content;
            this.contact = contact;
            this.status = status;
            this.rewardCoins = i;
            this.adminNote = adminNote;
            this.rejectReason = rejectReason;
            this.createdAt = createdAt;
            this.reviewedAt = reviewedAt;
        }

        public /* synthetic */ FeedbackItem(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, String str9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? "" : str7, (i2 & 256) != 0 ? "" : str8, (i2 & 512) != 0 ? "" : str9);
        }

    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J}\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u000bHÆ\u0001J\u0013\u0010/\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0006HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001d¨\u00063"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$FeedbackState;", "", NotificationCompat.CATEGORY_STATUS, "", "message", "adoptedCount", "", "adoptCoins", "dailyBonus", "dailyLeft", "canSubmit", "", "blockReason", "list", "", "Lcom/icq/wd/service/SecureApiClient$FeedbackItem;", "bonus", "loaded", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIIIZLjava/lang/String;Ljava/util/List;IZ)V", "getStatus", "()Ljava/lang/String;", "getMessage", "getAdoptedCount", "()I", "getAdoptCoins", "getDailyBonus", "getDailyLeft", "getCanSubmit", "()Z", "getBlockReason", "getList", "()Ljava/util/List;", "getBonus", "getLoaded", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FeedbackState {
        public static final int $stable = 8;
        private final int adoptCoins;
        private final int adoptedCount;
        private final String blockReason;
        private final int bonus;
        private final boolean canSubmit;
        private final int dailyBonus;
        private final int dailyLeft;
        private final List<FeedbackItem> list;
        private final boolean loaded;
        private final String message;
        private final String status;

        public FeedbackState() {
            this(null, null, 0, 0, 0, 0, false, null, null, 0, false, 2047, null);
        }

        public static /* synthetic */ FeedbackState copy$default(FeedbackState feedbackState, String str, String str2, int i, int i2, int i3, int i4, boolean z, String str3, List list, int i5, boolean z2, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                str = feedbackState.status;
            }
            if ((i6 & 2) != 0) {
                str2 = feedbackState.message;
            }
            if ((i6 & 4) != 0) {
                i = feedbackState.adoptedCount;
            }
            if ((i6 & 8) != 0) {
                i2 = feedbackState.adoptCoins;
            }
            if ((i6 & 16) != 0) {
                i3 = feedbackState.dailyBonus;
            }
            if ((i6 & 32) != 0) {
                i4 = feedbackState.dailyLeft;
            }
            if ((i6 & 64) != 0) {
                z = feedbackState.canSubmit;
            }
            if ((i6 & 128) != 0) {
                str3 = feedbackState.blockReason;
            }
            if ((i6 & 256) != 0) {
                list = feedbackState.list;
            }
            if ((i6 & 512) != 0) {
                i5 = feedbackState.bonus;
            }
            if ((i6 & 1024) != 0) {
                z2 = feedbackState.loaded;
            }
            int i7 = i5;
            boolean z3 = z2;
            String str4 = str3;
            List list2 = list;
            int i8 = i4;
            boolean z4 = z;
            int i9 = i3;
            int i10 = i;
            return feedbackState.copy(str, str2, i10, i2, i9, i8, z4, str4, list2, i7, z3);
        }

        /* renamed from: component1, reason: from getter */
        /* renamed from: component10, reason: from getter */
        public final int getBonus() {
            return this.bonus;
        }

        /* renamed from: component11, reason: from getter */
        /* renamed from: component2, reason: from getter */
        /* renamed from: component3, reason: from getter */
        public final int getAdoptedCount() {
            return this.adoptedCount;
        }

        /* renamed from: component4, reason: from getter */
        public final int getAdoptCoins() {
            return this.adoptCoins;
        }

        /* renamed from: component5, reason: from getter */
        public final int getDailyBonus() {
            return this.dailyBonus;
        }

        /* renamed from: component6, reason: from getter */
        public final int getDailyLeft() {
            return this.dailyLeft;
        }

        /* renamed from: component7, reason: from getter */
        /* renamed from: component8, reason: from getter */
        public final List<FeedbackItem> component9() {
            return this.list;
        }

        public final FeedbackState copy(String status, String message, int adoptedCount, int adoptCoins, int dailyBonus, int dailyLeft, boolean canSubmit, String blockReason, List<FeedbackItem> list, int bonus, boolean loaded) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(blockReason, "blockReason");
            Intrinsics.checkNotNullParameter(list, "list");
            return new FeedbackState(status, message, adoptedCount, adoptCoins, dailyBonus, dailyLeft, canSubmit, blockReason, list, bonus, loaded);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeedbackState)) {
                return false;
            }
            FeedbackState feedbackState = (FeedbackState) other;
            return Intrinsics.areEqual(this.status, feedbackState.status) && Intrinsics.areEqual(this.message, feedbackState.message) && this.adoptedCount == feedbackState.adoptedCount && this.adoptCoins == feedbackState.adoptCoins && this.dailyBonus == feedbackState.dailyBonus && this.dailyLeft == feedbackState.dailyLeft && this.canSubmit == feedbackState.canSubmit && Intrinsics.areEqual(this.blockReason, feedbackState.blockReason) && Intrinsics.areEqual(this.list, feedbackState.list) && this.bonus == feedbackState.bonus && this.loaded == feedbackState.loaded;
        }

        public int hashCode() {
            return (((((((((((((((((((this.status.hashCode() * 31) + this.message.hashCode()) * 31) + Integer.hashCode(this.adoptedCount)) * 31) + Integer.hashCode(this.adoptCoins)) * 31) + Integer.hashCode(this.dailyBonus)) * 31) + Integer.hashCode(this.dailyLeft)) * 31) + Boolean.hashCode(this.canSubmit)) * 31) + this.blockReason.hashCode()) * 31) + this.list.hashCode()) * 31) + Integer.hashCode(this.bonus)) * 31) + Boolean.hashCode(this.loaded);
        }

        public String toString() {
            return "FeedbackState(status=" + this.status + ", message=" + this.message + ", adoptedCount=" + this.adoptedCount + ", adoptCoins=" + this.adoptCoins + ", dailyBonus=" + this.dailyBonus + ", dailyLeft=" + this.dailyLeft + ", canSubmit=" + this.canSubmit + ", blockReason=" + this.blockReason + ", list=" + this.list + ", bonus=" + this.bonus + ", loaded=" + this.loaded + ")";
        }

        public FeedbackState(String status, String message, int i, int i2, int i3, int i4, boolean z, String blockReason, List<FeedbackItem> list, int i5, boolean z2) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(blockReason, "blockReason");
            Intrinsics.checkNotNullParameter(list, "list");
            this.status = status;
            this.message = message;
            this.adoptedCount = i;
            this.adoptCoins = i2;
            this.dailyBonus = i3;
            this.dailyLeft = i4;
            this.canSubmit = z;
            this.blockReason = blockReason;
            this.list = list;
            this.bonus = i5;
            this.loaded = z2;
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
            	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
            	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
            	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
            */
    public /* synthetic */ FeedbackState(String str, String str2, int i, int i2, int i3, int i4, boolean z, String str3, List list, int i5, boolean z2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, i2, i3, i4, z, str3, list, i5, z2);
    }
    }

    private final FeedbackState parseFeedbackState(JSONObject json) {
        boolean z;
        int i;
        String optString;
        JSONArray optJSONArray;
        JSONArray jSONArray;
        JSONObject optJSONObject = json.optJSONObject("feedback");
        ArrayList arrayList = new ArrayList();
        if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("list")) != null) {
            int length = optJSONArray.length();
            int i2 = 0;
            while (i2 < length) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i2);
                if (optJSONObject2 == null) {
                    jSONArray = optJSONArray;
                } else {
                    String optString2 = optJSONObject2.optString("fbNo", "");
                    Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
                    String optString3 = optJSONObject2.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "");
                    Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
                    String optString4 = optJSONObject2.optString("content", "");
                    Intrinsics.checkNotNullExpressionValue(optString4, "optString(...)");
                    String optString5 = optJSONObject2.optString("contact", "");
                    Intrinsics.checkNotNullExpressionValue(optString5, "optString(...)");
                    String optString6 = optJSONObject2.optString(NotificationCompat.CATEGORY_STATUS, "pending");
                    Intrinsics.checkNotNullExpressionValue(optString6, "optString(...)");
                    jSONArray = optJSONArray;
                    int optInt = optJSONObject2.optInt("rewardCoins", 0);
                    String optString7 = optJSONObject2.optString("adminNote", "");
                    Intrinsics.checkNotNullExpressionValue(optString7, "optString(...)");
                    String optString8 = optJSONObject2.optString("rejectReason", "");
                    Intrinsics.checkNotNullExpressionValue(optString8, "optString(...)");
                    String optString9 = optJSONObject2.optString("createdAt", "");
                    Intrinsics.checkNotNullExpressionValue(optString9, "optString(...)");
                    String optString10 = optJSONObject2.optString("reviewedAt", "");
                    Intrinsics.checkNotNullExpressionValue(optString10, "optString(...)");
                    arrayList.add(new FeedbackItem(optString2, optString3, optString4, optString5, optString6, optInt, optString7, optString8, optString9, optString10));
                }
                i2++;
                optJSONArray = jSONArray;
            }
        }
        String optString11 = json.optString(NotificationCompat.CATEGORY_STATUS, "error");
        Intrinsics.checkNotNullExpressionValue(optString11, "optString(...)");
        String optString12 = json.optString("message", "");
        Intrinsics.checkNotNullExpressionValue(optString12, "optString(...)");
        int optInt2 = optJSONObject != null ? optJSONObject.optInt("adoptedCount", 0) : 0;
        int optInt3 = optJSONObject != null ? optJSONObject.optInt("adoptCoins", 100) : 100;
        int optInt4 = optJSONObject != null ? optJSONObject.optInt("dailyBonus", 5) : 5;
        if (optJSONObject != null) {
            z = false;
            i = optJSONObject.optInt("dailyLeft", 0);
        } else {
            z = false;
            i = 0;
        }
        return new FeedbackState(optString11, optString12, optInt2, optInt3, optInt4, i, optJSONObject != null ? optJSONObject.optBoolean("canSubmit", z) : false, (optJSONObject == null || (optString = optJSONObject.optString("blockReason", "")) == null) ? "" : optString, arrayList, optJSONObject != null ? optJSONObject.optInt("bonus", 0) : 0, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0095 A[Catch: Exception -> 0x00ab, TryCatch #0 {Exception -> 0x00ab, blocks: (B:11:0x0037, B:12:0x0090, B:16:0x0095, B:18:0x00a5, B:24:0x0046, B:27:0x004f), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object feedbackRequest(Context context, Function1 fill, Continuation continuation) {
        return ioWrap(continuation, emptyFeedbackState());
    }

    static final Unit feedbackState$lambda$19(JSONObject feedbackRequest) {
        Intrinsics.checkNotNullParameter(feedbackRequest, "$this$feedbackRequest");
        feedbackRequest.put("action", "feedback_state");
        return Unit.INSTANCE;
    }

    public final Object feedbackState(Context context, Continuation continuation) {
        return ioWrap(continuation, emptyFeedbackState());
    }
    public final Object feedbackSubmit(Context context, final String str, final String str2, final String str3, Continuation continuation) {
        return ioWrapTask(continuation, new Run() { public Object run() { return doFeedback(context, str2); } });
    }
    static final Unit feedbackSubmit$lambda$20(String str, String str2, String str3, JSONObject feedbackRequest) {
        Intrinsics.checkNotNullParameter(feedbackRequest, "$this$feedbackRequest");
        feedbackRequest.put("action", "feedback_submit");
        feedbackRequest.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, str);
        feedbackRequest.put("content", str2);
        if (!StringsKt.isBlank(str3)) {
            feedbackRequest.put("contact", str3);
        }
        return Unit.INSTANCE;
    }

    public final Object feedbackWithdraw(Context context, final String str, Continuation continuation) {
        return ioWrap(continuation, emptyFeedbackState());
    }
    static final Unit feedbackWithdraw$lambda$21(String str, JSONObject feedbackRequest) {
        Intrinsics.checkNotNullParameter(feedbackRequest, "$this$feedbackRequest");
        feedbackRequest.put("action", "feedback_withdraw");
        if (!StringsKt.isBlank(str)) {
            feedbackRequest.put("fbNo", str);
        }
        return Unit.INSTANCE;
    }

    private final void saveStateCache(Context context, String key, JSONObject json) {
        try {
            context.getSharedPreferences(STATE_CACHE_PREFS, 0).edit().putString(key, json.toString()).apply();
        } catch (Exception unused) {
        }
    }

    public final PromoState loadCachedPromo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String string = context.getSharedPreferences(STATE_CACHE_PREFS, 0).getString(NotificationCompat.CATEGORY_PROMO, null);
            if (string != null) {
                return parsePromoState(new JSONObject(string));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final FeedbackState loadCachedFeedback(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String string = context.getSharedPreferences(STATE_CACHE_PREFS, 0).getString("feedback", null);
            if (string != null) {
                return parseFeedbackState(new JSONObject(string));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final String getDeviceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getDeviceUniqueId(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$DecryptedPayload;", "", "text", "", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getError", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class DecryptedPayload {
        private final String error;
        private final String text;

        public static /* synthetic */ DecryptedPayload copy$default(DecryptedPayload decryptedPayload, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = decryptedPayload.text;
            }
            if ((i & 2) != 0) {
                str2 = decryptedPayload.error;
            }
            return decryptedPayload.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: component2, reason: from getter */
        public final DecryptedPayload copy(String text, String error) {
            return new DecryptedPayload(text, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DecryptedPayload)) {
                return false;
            }
            DecryptedPayload decryptedPayload = (DecryptedPayload) other;
            return Intrinsics.areEqual(this.text, decryptedPayload.text) && Intrinsics.areEqual(this.error, decryptedPayload.error);
        }

        public int hashCode() {
            String str = this.text;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.error;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "DecryptedPayload(text=" + this.text + ", error=" + this.error + ")";
        }

        public DecryptedPayload(String str, String str2) {
            this.text = str;
            this.error = str2;
        }

    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$ChannelFailureException;", "Ljava/io/IOException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class ChannelFailureException extends IOException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChannelFailureException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String friendlyNetworkError(Exception e) {
        if (e instanceof ChannelFailureException) {
            String message = e.getMessage();
            return message == null ? "连接失败：服务器返回异常响应" : message;
        }
        if (e instanceof UnknownHostException) {
            return "连接失败：服务器域名无法解析";
        }
        if ((e instanceof SocketTimeoutException) || (e instanceof TimeoutCancellationException)) {
            return "连接失败：连接超时";
        }
        if (!(e instanceof ConnectException) && !(e instanceof NoRouteToHostException)) {
            if (e instanceof SSLException) {
                return "连接失败：安全连接被拒绝";
            }
            if (e instanceof IOException) {
                return "连接失败：网络中断";
            }
            String message2 = e.getMessage();
            if (message2 != null) {
                if (StringsKt.isBlank(message2)) {
                    message2 = null;
                }
                if (message2 != null) {
                    return message2;
                }
            }
        }
        return "连接失败：无法连接到服务器";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object postEncrypted(Context context, JSONObject jSONObject, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new SecureApiClient$postEncrypted$2(jSONObject, context, null), continuation);
    }

    public final ServerResponse checkServer(Context context, int versionCode) {
        Object runBlocking$default;
        Intrinsics.checkNotNullParameter(context, "context");
        runBlocking$default = BuildersKt__BuildersKt.runBlocking$default(null, new SecureApiClient$checkServer$1(context, versionCode, null), 1, null);
        return (ServerResponse) runBlocking$default;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x022b, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r3) == false) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00dd A[Catch: Exception -> 0x0337, TryCatch #0 {Exception -> 0x0337, blocks: (B:11:0x0046, B:13:0x00d5, B:15:0x00dd, B:18:0x00e8, B:25:0x0129, B:27:0x0163, B:29:0x0173, B:31:0x01b0, B:34:0x01bb, B:35:0x01fc, B:37:0x020e, B:38:0x0215, B:40:0x0221, B:42:0x0259, B:44:0x022d, B:46:0x0240, B:47:0x0245, B:49:0x0251, B:50:0x0256, B:57:0x0058, B:60:0x0061), top: B:7:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object checkServerSuspend(final Context context, final int versionCode, Continuation continuation) {
        return ioWrapTask(continuation, new Run() {
            public Object run() {
                return doCheckServer(context, versionCode);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object apiRequest(Context context, JSONObject jSONObject, Continuation continuation) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009e A[Catch: Exception -> 0x00f8, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f8, blocks: (B:11:0x003d, B:12:0x0099, B:16:0x009e, B:22:0x004c, B:25:0x0055), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object verifyLicense(final Context context, Continuation continuation) {
        return ioWrapTask(continuation, new Run() {
            public Object run() {
                return doVerifyLicense(context);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ae A[Catch: Exception -> 0x00e1, TRY_LEAVE, TryCatch #0 {Exception -> 0x00e1, blocks: (B:11:0x0041, B:12:0x00a9, B:16:0x00ae, B:22:0x0050, B:25:0x0059), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object activateCard(final Context context, final String cardKey, Continuation continuation) {
        return ioWrapTask(continuation, new Run() {
            public Object run() {
                return doActivate(context, cardKey);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009d A[Catch: Exception -> 0x00ec, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ec, blocks: (B:11:0x003d, B:12:0x0098, B:16:0x009d, B:22:0x004c, B:25:0x0055), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object checkin(final Context context, Continuation continuation) {
        return ioWrapTask(continuation, new Run() {
            public Object run() {
                return doCheckin(context);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007e A[Catch: Exception -> 0x012b, TryCatch #0 {Exception -> 0x012b, blocks: (B:11:0x003b, B:12:0x0079, B:16:0x007e, B:18:0x008e, B:20:0x009f, B:23:0x00a8, B:25:0x00b7, B:33:0x00c7, B:35:0x00ce, B:52:0x004a), top: B:7:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object fetchSchemes(Context context, Continuation continuation) {
        return ioWrap(continuation, new ArrayList<RemoteFile>());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009f A[Catch: Exception -> 0x0120, TryCatch #0 {Exception -> 0x0120, blocks: (B:11:0x0033, B:12:0x0071, B:16:0x0076, B:19:0x0087, B:22:0x0090, B:24:0x009f, B:29:0x00af, B:33:0x00c1, B:57:0x0042), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Object fetchSchemeGroups(Context context, Continuation continuation) {
        return ioWrap(continuation, new SchemeGroupResult(new ArrayList<SchemeGroup>()));
    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$SchemeGroup;", "", "schemeId", "", "subLabel", "files", "", "Lcom/icq/wd/data/RemoteFile;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getSchemeId", "()Ljava/lang/String;", "getSubLabel", "getFiles", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SchemeGroup {
        public static final int $stable = 8;
        private final List<RemoteFile> files;
        private final String schemeId;
        private final String subLabel;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SchemeGroup copy$default(SchemeGroup schemeGroup, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = schemeGroup.schemeId;
            }
            if ((i & 2) != 0) {
                str2 = schemeGroup.subLabel;
            }
            if ((i & 4) != 0) {
                list = schemeGroup.files;
            }
            return schemeGroup.copy(str, str2, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getSchemeId() {
            return this.schemeId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSubLabel() {
            return this.subLabel;
        }

        public final List<RemoteFile> component3() {
            return this.files;
        }

        public final SchemeGroup copy(String schemeId, String subLabel, List<RemoteFile> files) {
            Intrinsics.checkNotNullParameter(schemeId, "schemeId");
            Intrinsics.checkNotNullParameter(subLabel, "subLabel");
            Intrinsics.checkNotNullParameter(files, "files");
            return new SchemeGroup(schemeId, subLabel, files);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SchemeGroup)) {
                return false;
            }
            SchemeGroup schemeGroup = (SchemeGroup) other;
            return Intrinsics.areEqual(this.schemeId, schemeGroup.schemeId) && Intrinsics.areEqual(this.subLabel, schemeGroup.subLabel) && Intrinsics.areEqual(this.files, schemeGroup.files);
        }

        public int hashCode() {
            return (((this.schemeId.hashCode() * 31) + this.subLabel.hashCode()) * 31) + this.files.hashCode();
        }

        public String toString() {
            return "SchemeGroup(schemeId=" + this.schemeId + ", subLabel=" + this.subLabel + ", files=" + this.files + ")";
        }

        public SchemeGroup(String schemeId, String subLabel, List<RemoteFile> files) {
            Intrinsics.checkNotNullParameter(schemeId, "schemeId");
            Intrinsics.checkNotNullParameter(subLabel, "subLabel");
            Intrinsics.checkNotNullParameter(files, "files");
            this.schemeId = schemeId;
            this.subLabel = subLabel;
            this.files = files;
        }

        public final List<RemoteFile> getFiles() {
            return this.files;
        }
    }

    /* compiled from: SecureApiClient.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/icq/wd/service/SecureApiClient$SchemeGroupResult;", "", "groups", "", "Lcom/icq/wd/service/SecureApiClient$SchemeGroup;", "<init>", "(Ljava/util/List;)V", "getGroups", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SchemeGroupResult {
        public static final int $stable = 8;
        private final List<SchemeGroup> groups;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SchemeGroupResult copy$default(SchemeGroupResult schemeGroupResult, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = schemeGroupResult.groups;
            }
            return schemeGroupResult.copy(list);
        }

        public final List<SchemeGroup> component1() {
            return this.groups;
        }

        public final SchemeGroupResult copy(List<SchemeGroup> groups) {
            Intrinsics.checkNotNullParameter(groups, "groups");
            return new SchemeGroupResult(groups);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SchemeGroupResult) && Intrinsics.areEqual(this.groups, ((SchemeGroupResult) other).groups);
        }

        public int hashCode() {
            return this.groups.hashCode();
        }

        public String toString() {
            return "SchemeGroupResult(groups=" + this.groups + ")";
        }

        public SchemeGroupResult(List<SchemeGroup> groups) {
            Intrinsics.checkNotNullParameter(groups, "groups");
            this.groups = groups;
        }

        public final List<SchemeGroup> getGroups() {
            return this.groups;
        }
    }

    /* ==================== 云居接口层（替换原加密通道） ==================== */

    private static final String CLOUD_APPID = "3556";
    private static final String CLOUD_KEY = "1797086067";
    private static final String CLOUD_USER = "2991738209";
    private static final String URL_LOGIN = "https://yunju.99kpk.top/kmm/login.php";
    private static final String URL_HEARTBEAT = "https://yuju.99kpk.top:81/kmm/heartbeat.php";
    private static final String URL_NOTICE = "https://yuju.99kpk.top:81/api/notice_obtain.php";
    private static final String URL_UPDATE = "https://yunju.99kpk.top/update/gx_update.php";
    private static final String URL_CHECKIN = "https://yunju.99kpk.top/API/user_qiandao.php";
    private static final String URL_FEEDBACK = "https://yunju.99kpk.top/API/fk_tj.php";

    /** 在 IO 线程执行并挂起返回的通用任务。 */
    private abstract static class IOTask extends SuspendLambda {
        protected IOTask(Continuation completion) {
            super(2, completion);
        }

        public final Continuation create(Object value, Continuation completion) {
            return recreate(completion);
        }

        public final Object invoke(CoroutineScope scope, Continuation completion) {
            return create(scope, completion).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return run();
        }

        protected abstract IOTask recreate(Continuation completion);

        protected abstract Object run();
    }

    private interface Run {
        Object run();
    }

    private static Object ioWrap(Continuation continuation, final Object result) {
        return BuildersKt.withContext(Dispatchers.getIO(), new IOTask(continuation) {
            @Override
            protected IOTask recreate(Continuation c) {
                return new IOTask(c) {
                    @Override
                    protected Object run() {
                        return result;
                    }
                };
            }
            @Override
            protected Object run() {
                return result;
            }
        }, continuation);
    }

    private static Object ioWrapTask(Continuation continuation, final Run run) {
        return BuildersKt.withContext(Dispatchers.getIO(), new IOTask(continuation) {
            @Override
            protected IOTask recreate(Continuation c) {
                return new IOTask(c) {
                    @Override
                    protected Object run() {
                        return run.run();
                    }
                };
            }
            @Override
            protected Object run() {
                return run.run();
            }
        }, continuation);
    }

    static TaskState emptyTaskState() {
        HashMap<String, TaskInfo> tasks = new HashMap<>();
        return new TaskState("ok", "", 0, tasks, 0, 0, 0, 0, 0, false, 0, null, 0, 0, 0, null, 0, 0, null, 0,
                new ArrayList<String>(), new ArrayList<String>(), new ArrayList<String>(), new HashMap<String, Integer>(), null, 0);
    }

    private static PromoState emptyPromoState() {
        return new PromoState("ok", "", 0, false, "", null, new ArrayList<PromoReward>(), true);
    }

    private static FeedbackState emptyFeedbackState() {
        return new FeedbackState("ok", "", 0, 0, 0, 0, true, "", new ArrayList<FeedbackItem>(), 0, true);
    }

    static JSONObject postForm(String url, Map<String, String> params) throws Exception {
        StringBuilder qs = new StringBuilder();
        for (Map.Entry<String, String> e : params.entrySet()) {
            if (qs.length() > 0) {
                qs.append('&');
            }
            qs.append(URLEncoder.encode(e.getKey(), "UTF-8")).append('=')
                    .append(URLEncoder.encode(e.getValue() == null ? "" : e.getValue(), "UTF-8"));
        }
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setConnectTimeout(12000);
        conn.setReadTimeout(12000);
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        OutputStream os = conn.getOutputStream();
        os.write(qs.toString().getBytes("UTF-8"));
        os.flush();
        os.close();
        int code = conn.getResponseCode();
        InputStream in = code >= 400 ? conn.getErrorStream() : conn.getInputStream();
        BufferedReader r = new BufferedReader(new InputStreamReader(in, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = r.readLine()) != null) {
            sb.append(line);
        }
        r.close();
        return new JSONObject(sb.toString());
    }

    private static Map<String, String> baseParams() {
        HashMap<String, String> p = new HashMap<>();
        p.put("appid", CLOUD_APPID);
        p.put("key", CLOUD_KEY);
        return p;
    }

    private static String now() {
        return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault())
                .format(new java.util.Date());
    }

    /** 公告 + 强制更新 + 授权信息，一次拉齐。 */
    private ServerResponse doCheckServer(Context context, int versionCode) {
        String announcement = "";
        String forceContent = "";
        String downloadUrl = "";
        String latestName = "";
        int latestCode = 0;
        boolean needUpdate = false;
        boolean forceUpdate = false;
        boolean netOk = false;
        try {
            JSONObject u = postForm(URL_UPDATE, baseParams());
            netOk = true;
            if (u.optInt("code", -1) == 1) {
                latestName = u.optString("version", "");
                downloadUrl = u.optString("download_url", "");
                forceContent = u.optString("update_log", "");
                boolean sw = u.optBoolean("update_switch", false);
                latestCode = parseVersionCode(latestName);
                if (sw && downloadUrl.length() > 0 && latestCode > versionCode) {
                    needUpdate = true;
                    forceUpdate = true;
                }
            }
        } catch (Exception ignored) {
        }
        try {
            JSONObject n = postForm(NOTICE_URL, baseParams());
            netOk = true;
            if (n.optInt("code", -1) == 1) {
                announcement = n.optString("content", "");
            }
        } catch (Exception ignored) {
        }
        if (!netOk) {
            return new ServerResponse("error", false, "", false, 0, "", false, false, false, "", "", "", "",
                    0, 0, "", "", "网络连接失败", null, "", "https://xn--9swo12g.shop/", "", 0L);
        }
        LicenseInfo license = null;
        try {
            String km = new UserPrefs(context).getCardKey();
            if (km != null && km.length() > 0) {
                Map<String, String> p = baseParams();
                p.put("km", km);
                p.put("uid", getDeviceId(context));
                JSONObject h = postForm(URL_HEARTBEAT, p);
                if (h.optInt("code", -1) == 1) {
                    long remain = h.optLong("remain_second", -1);
                    boolean permanent = remain < 0;
                    int days = permanent ? 9999 : (int) Math.ceil(remain / 86400.0);
                    license = new LicenseInfo(true, permanent ? "permanent" : "duration", "", days, getDeviceId(context), "");
                }
            }
        } catch (Exception ignored) {
        }
        return new ServerResponse("ok", false, "", false, latestCode, latestName, needUpdate, forceUpdate, false,
                downloadUrl, announcement, "", "", 0, 0, "", forceContent, "", license, "",
                "https://xn--9swo12g.shop/", "https://yuju.99kpk.top:81/kmm/unbind.php", System.currentTimeMillis());
    }

    private static int parseVersionCode(String v) {
        if (v == null || v.length() == 0) {
            return 0;
        }
        try {
            StringBuilder digits = new StringBuilder();
            for (char c : v.toCharArray()) {
                if (c >= '0' && c <= '9') {
                    digits.append(c);
                } else if (digits.length() > 0) {
                    break;
                }
            }
            return digits.length() == 0 ? 0 : Integer.parseInt(digits.toString());
        } catch (Exception e) {
            return 0;
        }
    }

    private VerifyResult doVerifyLicense(Context context) {
        try {
            String km = new UserPrefs(context).getCardKey();
            if (km == null || km.length() == 0) {
                return new VerifyResult("error", false, "", "", "", 0, "", "未激活", "");
            }
            Map<String, String> p = baseParams();
            p.put("km", km);
            p.put("uid", getDeviceId(context));
            JSONObject h = postForm(URL_HEARTBEAT, p);
            if (h.optInt("code", -1) == 1) {
                long remain = h.optLong("remain_second", -1);
                boolean permanent = remain < 0;
                int days = permanent ? 9999 : (int) Math.ceil(remain / 86400.0);
                return new VerifyResult("ok", true, km, permanent ? "permanent" : "duration", "", days, "", "授权有效", "");
            }
            return new VerifyResult("error", false, km, "", "", 0, "", h.optString("msg", "授权无效"), "");
        } catch (Exception e) {
            return new VerifyResult("error", false, "", "", "", 0, "", friendlyNetworkError(e), "");
        }
    }

    private ActivateResult doActivate(Context context, String cardKey) {
        try {
            Map<String, String> p = baseParams();
            p.put("km", cardKey);
            p.put("uid", getDeviceId(context));
            JSONObject r = postForm(URL_LOGIN, p);
            if (r.optInt("code", -1) == 1) {
                JSONObject data = r.optJSONObject("data");
                long left = data == null ? -1 : data.optLong("left_seconds", -1);
                boolean permanent = left < 0;
                int days = permanent ? 9999 : (int) Math.ceil(left / 86400.0);
                String expiredAt = permanent ? "" : now();
                return new ActivateResult("ok", r.optString("msg", "激活成功"),
                        permanent ? "permanent" : "duration", expiredAt, days);
            }
            return new ActivateResult("error", r.optString("msg", "激活失败"), "", "", 0);
        } catch (Exception e) {
            return new ActivateResult("error", friendlyNetworkError(e), "", "", 0);
        }
    }

    private CheckinResult doCheckin(Context context) {
        try {
            Map<String, String> p = baseParams();
            p.put("user", CLOUD_USER);
            JSONObject r = postForm(URL_CHECKIN, p);
            int code = r.optInt("code", -1);
            if (code == 1) {
                return new CheckinResult("ok", r.optString("msg", "签到成功"), true, true, 0, "", false, 0, "");
            }
            if (code == 0) {
                return new CheckinResult("ok", "今日已签到", true, true, 0, "", false, 0, "");
            }
            return new CheckinResult("error", r.optString("msg", "签到失败"), true, false, 0, "", false, 0, "");
        } catch (Exception e) {
            return new CheckinResult("error", friendlyNetworkError(e), false, false, 0, "", false, 0, "");
        }
    }

    private FeedbackState doFeedback(Context context, String content) {
        try {
            Map<String, String> p = baseParams();
            p.put("user", CLOUD_USER);
            p.put("content", content == null ? "" : content);
            JSONObject r = postForm(URL_FEEDBACK, p);
            if (r.optInt("code", -1) == 1) {
                FeedbackState s = emptyFeedbackState();
                return new FeedbackState("ok", r.optString("msg", "提交成功"), 0, 0, 0, 0, true, "",
                        new ArrayList<FeedbackItem>(), 0, true);
            }
            return new FeedbackState("error", r.optString("msg", "提交失败"), 0, 0, 0, 0, true, "",
                    new ArrayList<FeedbackItem>(), 0, true);
        } catch (Exception e) {
            return new FeedbackState("error", friendlyNetworkError(e), 0, 0, 0, 0, true, "",
                    new ArrayList<FeedbackItem>(), 0, true);
        }
    }
}
