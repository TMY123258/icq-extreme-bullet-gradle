package com.icq.wd.service;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.net.VpnService;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.Choreographer;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.C;
import androidx.media3.common.PlaybackException;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.icq.wd.data.ModeItem;
import com.icq.wd.data.ModelsKt;
import com.icq.wd.data.SchemeItem;
import com.icq.wd.ui.QuickSettingsTile;
import com.icq.wd.ui.theme.AppFont;
import com.icq.wd.utils.CustomToast;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import rikka.shizuku.Shizuku;

/* compiled from: FloatingBallService.kt */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005*\u000236\b\u0007\u0018\u0000  \u00012\u00020\u0001:\u0002 \u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u00108\u001a\u00020\u0018H\u0002J\b\u0010;\u001a\u00020\u0018H\u0002J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0018H\u0002J\u0014\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00180@H\u0002J\b\u0010A\u001a\u00020=H\u0016J\u0014\u0010B\u001a\u0004\u0018\u00010C2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\"\u0010F\u001a\u00020\u00142\b\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010G\u001a\u00020\u00142\u0006\u0010H\u001a\u00020\u0014H\u0016J\b\u0010I\u001a\u00020=H\u0002J\u0018\u0010J\u001a\u00020=2\u0006\u0010K\u001a\u00020\u00142\u0006\u0010L\u001a\u00020\u0014H\u0002J\b\u0010M\u001a\u00020=H\u0002J\b\u0010N\u001a\u00020=H\u0002J\b\u0010O\u001a\u00020PH\u0002J\u0010\u0010Q\u001a\u00020\u00142\u0006\u0010R\u001a\u00020SH\u0002J\b\u0010T\u001a\u00020=H\u0002J\b\u0010U\u001a\u00020=H\u0002J\b\u0010V\u001a\u00020=H\u0002J\b\u0010W\u001a\u00020=H\u0002J\b\u0010Z\u001a\u00020=H\u0002J\b\u0010[\u001a\u00020\u0018H\u0002J\b\u0010\\\u001a\u00020=H\u0002J\b\u0010]\u001a\u00020=H\u0002J\b\u0010^\u001a\u00020=H\u0002J\u0010\u0010_\u001a\u00020=2\u0006\u0010`\u001a\u00020\u0014H\u0002J\b\u0010a\u001a\u00020=H\u0002J\u0010\u0010b\u001a\u00020=2\u0006\u0010c\u001a\u00020\u0007H\u0002J\u0018\u0010d\u001a\u00020=2\u0006\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020hH\u0002J\u0010\u0010i\u001a\u00020=2\u0006\u0010c\u001a\u00020\u0007H\u0002J\u0012\u0010j\u001a\u00020=2\b\u0010k\u001a\u0004\u0018\u00010\u0007H\u0002J\u0018\u0010l\u001a\u00020S2\u0006\u0010m\u001a\u00020\u00072\u0006\u0010n\u001a\u00020SH\u0002J\u0018\u0010o\u001a\u00020\u00182\u0006\u0010m\u001a\u00020\u00072\u0006\u0010n\u001a\u00020\u0018H\u0002J\u0018\u0010p\u001a\u00020\u00072\u0006\u0010m\u001a\u00020\u00072\u0006\u0010n\u001a\u00020\u0007H\u0002J\b\u0010q\u001a\u00020\u0007H\u0002J\b\u0010r\u001a\u00020=H\u0002J\b\u0010s\u001a\u00020=H\u0002J\b\u0010t\u001a\u00020=H\u0002J\b\u0010u\u001a\u00020=H\u0002J\b\u0010v\u001a\u00020=H\u0002J\u0010\u0010w\u001a\u00020=2\u0006\u0010x\u001a\u00020\u0018H\u0002J\u0010\u0010y\u001a\u00020=2\u0006\u0010x\u001a\u00020\u0018H\u0002J\u0010\u0010z\u001a\u00020=2\u0006\u0010x\u001a\u00020\u0018H\u0002J\b\u0010{\u001a\u00020=H\u0002J\b\u0010|\u001a\u00020=H\u0002J\t\u0010\u0082\u0001\u001a\u00020=H\u0002J\t\u0010\u0083\u0001\u001a\u00020=H\u0002J\t\u0010\u0084\u0001\u001a\u00020\u0014H\u0002J\t\u0010\u0085\u0001\u001a\u00020\u0014H\u0002J\t\u0010\u0086\u0001\u001a\u00020=H\u0002J\u0012\u0010\u0087\u0001\u001a\u00020=2\u0007\u0010\u0088\u0001\u001a\u00020\u0014H\u0002J\u0012\u0010\u0089\u0001\u001a\u00020=2\u0007\u0010\u008a\u0001\u001a\u00020\u0014H\u0002J\t\u0010\u008b\u0001\u001a\u00020=H\u0002J\u0012\u0010\u008c\u0001\u001a\u00020=2\u0007\u0010\u008d\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u008e\u0001\u001a\u00020=H\u0002J\u0011\u0010\u008f\u0001\u001a\u00020S2\u0006\u0010Q\u001a\u00020SH\u0002J\u0019\u0010\u0090\u0001\u001a\u00020=2\u0007\u0010\u0091\u0001\u001a\u00020\u0007H\u0082@¢\u0006\u0003\u0010\u0092\u0001J\u0012\u0010\u0093\u0001\u001a\u00020=2\u0007\u0010\u0091\u0001\u001a\u00020\u0007H\u0002J\u001f\u0010\u0094\u0001\u001a\u00020=2\u0007\u0010\u0095\u0001\u001a\u00020\u00072\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\u0099\u0001\u001a\u00020=H\u0082@¢\u0006\u0003\u0010\u009a\u0001J&\u0010\u009d\u0001\u001a\u00020=2\u0007\u0010\u0095\u0001\u001a\u00020\u00072\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0003\u0010\u009e\u0001J\t\u0010\u009f\u0001\u001a\u00020=H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0004\n\u0002\u00104R\u0010\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0004\n\u0002\u00107R\u000e\u00109\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020YX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020YX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u009b\u0001\u001a\u00030\u009c\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006¡\u0001"}, d2 = {"Lcom/icq/wd/service/FloatingBallService;", "Landroid/app/Service;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "pendingInjectFile", "", "permissionListener", "Lrikka/shizuku/Shizuku$OnRequestPermissionResultListener;", "windowManager", "Landroid/view/WindowManager;", "floatingBall", "Lcom/icq/wd/service/FloatingBallView;", "ballParams", "Landroid/view/WindowManager$LayoutParams;", "panelRoot", "Lcom/icq/wd/service/FloatingPanelView;", "panelParams", "ballX", "", "ballY", "selectedMode", "isPanelShowing", "", "textOverlay", "Lcom/icq/wd/service/TextOverlayView;", "textOverlayParams", "rangeCircleView", "Landroid/view/View;", "rangeCircleParams", "rangeCircleVisible", "aimCircleView", "aimCircleParams", "aimCircleVisible", "aimCircleRadiusDp", "aimCircleOffsetX", "aimCircleOffsetY", "aimCircleColor", "aimCircleStrokeWidthDp", "ballTrailView", "Lcom/icq/wd/service/BallTrailView;", "dynamicIslandView", "Lcom/icq/wd/service/DynamicIslandView;", "dynamicIslandParams", "dynamicIslandVisible", "statsJob", "Lkotlinx/coroutines/Job;", "prefsChangeListener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "toggleBallReceiver", "com/icq/wd/service/FloatingBallService$toggleBallReceiver$1", "Lcom/icq/wd/service/FloatingBallService$toggleBallReceiver$1;", "vpnResultReceiver", "com/icq/wd/service/FloatingBallService$vpnResultReceiver$1", "Lcom/icq/wd/service/FloatingBallService$vpnResultReceiver$1;", "isTextOverlayEnabled", "injectState", "Lcom/icq/wd/service/InjectState;", "isInjected", "setInjectedState", "", "injected", "getCurrentModeInfo", "Lkotlin/Pair;", "onCreate", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "flags", "startId", "loadPosition", "savePosition", "x", "y", "startForegroundCompat", "createNotificationChannel", "createNotification", "Landroid/app/Notification;", "dp", "px", "", "showFloatingBall", "removeFloatingBall", "addBallTrail", "removeBallTrail", "lastToggleTime", "", "toggleBallVisibility", "isLicenseValid", "showAll", "hideAll", "showPanel", "animatePanelHeight", "targetPx", "hidePanel", "showToast", NotificationCompat.CATEGORY_MESSAGE, "registerProtectedReceiver", "receiver", "Landroid/content/BroadcastReceiver;", "filter", "Landroid/content/IntentFilter;", "recordInjectFailure", "handleQuickInject", "schemeExtra", "readBallFloat", "key", "def", "readBallBoolean", "readBallString", "getAppVersion", "showTextOverlay", "removeTextOverlay", "toggleRangeCircle", "showRangeCircle", "removeRangeCircle", "setIslandEnabled", FloatingBallService.EXTRA_ENABLED, "setFpsDisplay", "setGpuDisplay", "showDynamicIsland", "startStatsMonitor", "cachedFps", "fpsFrameCount", "fpsLastCheckTime", "choreographerCallback", "Landroid/view/Choreographer$FrameCallback;", "startFpsMonitor", "stopFpsMonitor", "getRealFps", "getGpuUsage", "removeDynamicIsland", "showAimCircle", "radiusDp", "updateAimCircleColor", TtmlNode.ATTR_TTS_COLOR, "removeAimCircle", "showInjectSuccessAnimation", "title", "updateTextOverlay", "dpToPx", "doInject", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryInjectOrRequestPermission", "tryInjectScheme", "schemeId", "subLabel", "pendingInjectSchemeId", "pendingInjectSubLabel", "deleteHookPakFile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "schemeInjectInFlight", "Ljava/util/concurrent/atomic/AtomicBoolean;", "doInjectScheme", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDestroy", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FloatingBallService extends Service {
    public static final String ACTION_FPS_TOGGLE = "com.icq.wd.ACTION_FPS_TOGGLE";
    public static final String ACTION_GPU_TOGGLE = "com.icq.wd.ACTION_GPU_TOGGLE";
    public static final String ACTION_HIDE_ALL = "com.icq.wd.ACTION_HIDE_ALL";
    public static final String ACTION_ISLAND_TOGGLE = "com.icq.wd.ACTION_ISLAND_TOGGLE";
    public static final String ACTION_QUICK_INJECT = "com.icq.wd.action.QUICK_INJECT";
    public static final String ACTION_SHOW_ALL = "com.icq.wd.ACTION_SHOW_ALL";
    public static final String ACTION_TOGGLE_BALL = "com.icq.wd.ACTION_TOGGLE_BALL";
    public static final String EXTRA_ENABLED = "enabled";
    private static final int REQ_SHIZUKU = 10001;
    private static final int REQ_VOLUME_KEY = 10002;
    private static final String TAG = "DBFloat";
    private static volatile boolean ballVisible;
    private static volatile boolean isRunning;
    private static volatile int lastFps;
    private int aimCircleOffsetX;
    private int aimCircleOffsetY;
    private WindowManager.LayoutParams aimCircleParams;
    private View aimCircleView;
    private boolean aimCircleVisible;
    private WindowManager.LayoutParams ballParams;
    private BallTrailView ballTrailView;
    private int ballX;
    private int ballY;
    private Choreographer.FrameCallback choreographerCallback;
    private WindowManager.LayoutParams dynamicIslandParams;
    private DynamicIslandView dynamicIslandView;
    private boolean dynamicIslandVisible;
    private FloatingBallView floatingBall;
    private int fpsFrameCount;
    private long fpsLastCheckTime;
    private boolean isPanelShowing;
    private long lastToggleTime;
    private WindowManager.LayoutParams panelParams;
    private FloatingPanelView panelRoot;
    private String pendingInjectFile;
    private String pendingInjectSchemeId;
    private String pendingInjectSubLabel;
    private WindowManager.LayoutParams rangeCircleParams;
    private View rangeCircleView;
    private boolean rangeCircleVisible;
    private Job statsJob;
    private TextOverlayView textOverlay;
    private WindowManager.LayoutParams textOverlayParams;
    private WindowManager windowManager;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static volatile int lastGpu = -1;
    private static volatile boolean trailEnabled = true;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
    private final Shizuku.OnRequestPermissionResultListener permissionListener = new Shizuku.OnRequestPermissionResultListener() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda33
        @Override // rikka.shizuku.Shizuku.OnRequestPermissionResultListener
        public final void onRequestPermissionResult(int i, int i2) {
            FloatingBallService.permissionListener$lambda$2(FloatingBallService.this, i, i2);
        }
    };
    private String selectedMode = "wending";
    private int aimCircleRadiusDp = 100;
    private int aimCircleColor = -3561396;
    private int aimCircleStrokeWidthDp = 2;
    private final SharedPreferences.OnSharedPreferenceChangeListener prefsChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda34
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            FloatingBallService.prefsChangeListener$lambda$4(FloatingBallService.this, sharedPreferences, str);
        }
    };
    private final android.content.BroadcastReceiver toggleBallReceiver = new BroadcastReceiver() { // from class: com.icq.wd.service.FloatingBallService$toggleBallReceiver$1
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                switch (action.hashCode()) {
                    case -2014863333:
                        if (action.equals(FloatingBallService.ACTION_ISLAND_TOGGLE)) {
                            FloatingBallService.this.setIslandEnabled(intent.getBooleanExtra(FloatingBallService.EXTRA_ENABLED, true));
                            break;
                        }
                        break;
                    case -1610763222:
                        if (action.equals(FloatingBallService.ACTION_GPU_TOGGLE)) {
                            FloatingBallService.this.setGpuDisplay(intent.getBooleanExtra(FloatingBallService.EXTRA_ENABLED, true));
                            break;
                        }
                        break;
                    case -604903091:
                        if (action.equals(FloatingBallService.ACTION_FPS_TOGGLE)) {
                            FloatingBallService.this.setFpsDisplay(intent.getBooleanExtra(FloatingBallService.EXTRA_ENABLED, true));
                            break;
                        }
                        break;
                    case 323237767:
                        if (action.equals(FloatingBallService.ACTION_HIDE_ALL)) {
                            FloatingBallService.this.hideAll();
                            break;
                        }
                        break;
                    case 741514901:
                        if (action.equals("com.icq.wd.action.QUICK_INJECT")) {
                            FloatingBallService.this.handleQuickInject(intent.getStringExtra(QuickSettingsTile.SCHEME_EXTRA));
                            break;
                        }
                        break;
                    case 1758322626:
                        if (action.equals(FloatingBallService.ACTION_SHOW_ALL)) {
                            FloatingBallService.this.showAll();
                            break;
                        }
                        break;
                    case 1799332519:
                        if (action.equals(FloatingBallService.ACTION_TOGGLE_BALL)) {
                            FloatingBallService.this.toggleBallVisibility();
                            break;
                        }
                        break;
                }
            }
        }
    };
    private final android.content.BroadcastReceiver vpnResultReceiver = new BroadcastReceiver() { // from class: com.icq.wd.service.FloatingBallService$vpnResultReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.areEqual(intent.getAction(), VpnPermissionActivity.ACTION_VPN_RESULT)) {
                if (intent.getBooleanExtra(VpnPermissionActivity.EXTRA_GRANTED, false)) {
                    FirewallService.INSTANCE.start(FloatingBallService.this);
                    Logger.INSTANCE.i("VPN授权成功，防火墙已启动");
                    CustomToast.INSTANCE.show(FloatingBallService.this, "防火墙已启动");
                    FloatingBallService.this.updateTextOverlay();
                    return;
                }
                Logger.INSTANCE.i("VPN授权被拒绝");
                CustomToast.INSTANCE.show(FloatingBallService.this, "VPN授权被拒绝");
            }
        }
    };
    private InjectState injectState = InjectState.IDLE;
    private int cachedFps = 60;
    private final AtomicBoolean schemeInjectInFlight = new AtomicBoolean(false);

    private final boolean isTextOverlayEnabled() {
        return false;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* compiled from: FloatingBallService.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001e\u0010#\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001c¨\u0006$"}, d2 = {"Lcom/icq/wd/service/FloatingBallService$Companion;", "", "<init>", "()V", "REQ_SHIZUKU", "", "REQ_VOLUME_KEY", "TAG", "", "ACTION_TOGGLE_BALL", "ACTION_SHOW_ALL", "ACTION_HIDE_ALL", "ACTION_ISLAND_TOGGLE", "ACTION_FPS_TOGGLE", "ACTION_GPU_TOGGLE", "ACTION_QUICK_INJECT", "EXTRA_ENABLED", "lastFps", "getLastFps", "()I", "setLastFps", "(I)V", "lastGpu", "getLastGpu", "setLastGpu", "ballVisible", "", "getBallVisible", "()Z", "setBallVisible", "(Z)V", "trailEnabled", "getTrailEnabled", "setTrailEnabled", "value", "isRunning", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getLastFps() {
            return FloatingBallService.lastFps;
        }

        public final void setLastFps(int i) {
            FloatingBallService.lastFps = i;
        }

        public final int getLastGpu() {
            return FloatingBallService.lastGpu;
        }

        public final void setLastGpu(int i) {
            FloatingBallService.lastGpu = i;
        }

        public final boolean getBallVisible() {
            return FloatingBallService.ballVisible;
        }

        public final void setBallVisible(boolean z) {
            FloatingBallService.ballVisible = z;
        }

        public final boolean getTrailEnabled() {
            return FloatingBallService.trailEnabled;
        }

        public final void setTrailEnabled(boolean z) {
            FloatingBallService.trailEnabled = z;
        }

        public final boolean isRunning() {
            return FloatingBallService.isRunning;
        }
    }

    static final void permissionListener$lambda$2(FloatingBallService floatingBallService, int i, int i2) {
        if (i != REQ_SHIZUKU || i2 != 0) {
            if (i == REQ_VOLUME_KEY && i2 == 0) {
                floatingBallService.getSharedPreferences("quanjianq_autopak", 0).edit().putBoolean("volume_toggle", true).apply();
                VolumeKeyMonitor.INSTANCE.start(floatingBallService);
                Logger.INSTANCE.i("音量键授权成功，已启动监听");
                return;
            }
            return;
        }
        String str = floatingBallService.pendingInjectFile;
        if (str != null) {
            floatingBallService.pendingInjectFile = null;
            BuildersKt__Builders_commonKt.launch$default(floatingBallService.scope, null, null, new FloatingBallService$permissionListener$1$1$1(floatingBallService, str, null), 3, null);
        }
        String str2 = floatingBallService.pendingInjectSchemeId;
        if (str2 != null) {
            String str3 = floatingBallService.pendingInjectSubLabel;
            floatingBallService.pendingInjectSchemeId = null;
            floatingBallService.pendingInjectSubLabel = null;
            BuildersKt__Builders_commonKt.launch$default(floatingBallService.scope, null, null, new FloatingBallService$permissionListener$1$2$1(floatingBallService, str2, str3, null), 3, null);
        }
    }

    static final void prefsChangeListener$lambda$4(FloatingBallService floatingBallService, SharedPreferences sharedPreferences, String str) {
        TextOverlayView textOverlayView;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode == 285928380) {
                if (str.equals("overlay_text") && (textOverlayView = floatingBallService.textOverlay) != null) {
                    String string = sharedPreferences.getString("overlay_text", "");
                    textOverlayView.setServerText(string != null ? string : "");
                    textOverlayView.requestLayout();
                    return;
                }
                return;
            }
            if (hashCode == 934064958) {
                if (str.equals("text_overlay")) {
                    if (sharedPreferences.getBoolean(str, true)) {
                        floatingBallService.showTextOverlay();
                        return;
                    } else {
                        floatingBallService.removeTextOverlay();
                        return;
                    }
                }
                return;
            }
            if (hashCode == 2127743857 && str.equals("ball_style") && floatingBallService.floatingBall != null) {
                Logger.INSTANCE.i("悬浮球样式已切换: " + floatingBallService.readBallString("ball_style", BallStyle.GOLD_GLASS.getId()));
                floatingBallService.removeFloatingBall();
                floatingBallService.showFloatingBall();
            }
        }
    }

    private final boolean isInjected() {
        return this.injectState == InjectState.SUCCESS;
    }

    private final void setInjectedState(boolean injected) {
        this.injectState = injected ? InjectState.SUCCESS : InjectState.IDLE;
    }

    private final Pair<String, Boolean> getCurrentModeInfo() {
        String string = getSharedPreferences("quanjianq_autopak", 0).getString("selected_mode_name", "未选择");
        return new Pair<>(string != null ? string : "未选择", false);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        isRunning = true;
        FloatingBallService floatingBallService = this;
        Logger.INSTANCE.init(floatingBallService);
        Logger.INSTANCE.i("===== 悬浮球服务启动 =====");
        Object systemService = getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        SharedPreferences sharedPreferences = getSharedPreferences("quanjianq_autopak", 0);
        String string = sharedPreferences.getString("selected_mode", "wending");
        this.selectedMode = string != null ? string : "wending";
        Logger.INSTANCE.i("已加载配置 - 亮度: " + this.selectedMode);
        boolean z = sharedPreferences.getBoolean("brightness_auto_apply", false);
        int i = sharedPreferences.getInt("applied_brightness", 0);
        if (z && i > 0) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new FloatingBallService$onCreate$1(this, i, null), 2, null);
        }
        createNotificationChannel();
        startForegroundCompat();
        if (ServerEcho.INSTANCE.hold(floatingBallService)) {
            Logger.INSTANCE.i("回显校验未通过，服务暂不启动");
            stopSelf();
            return;
        }
        loadPosition();
        Shizuku.addRequestPermissionResultListener(this.permissionListener);
        getSharedPreferences("quanjianq_autopak", 0).registerOnSharedPreferenceChangeListener(this.prefsChangeListener);
        FloatingBallService$toggleBallReceiver$1 floatingBallService$toggleBallReceiver$1 = this.toggleBallReceiver;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ACTION_TOGGLE_BALL);
        intentFilter.addAction(ACTION_SHOW_ALL);
        intentFilter.addAction(ACTION_HIDE_ALL);
        intentFilter.addAction(ACTION_ISLAND_TOGGLE);
        intentFilter.addAction(ACTION_FPS_TOGGLE);
        intentFilter.addAction(ACTION_GPU_TOGGLE);
        intentFilter.addAction("com.icq.wd.action.QUICK_INJECT");
        Unit unit = Unit.INSTANCE;
        registerProtectedReceiver(floatingBallService$toggleBallReceiver$1, intentFilter);
        registerProtectedReceiver(this.vpnResultReceiver, new IntentFilter(VpnPermissionActivity.ACTION_VPN_RESULT));
        if (sharedPreferences.getBoolean("volume_toggle", false)) {
            VolumeKeyMonitor.INSTANCE.start(floatingBallService);
        }
        if (readBallBoolean("ball_always_show", false) && isLicenseValid()) {
            showFloatingBall();
        }
        startFpsMonitor();
        startStatsMonitor();
        Logger.INSTANCE.i("悬浮球服务初始化完成");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Logger.INSTANCE.i("onStartCommand - flags=" + flags + " startId=" + startId);
        if (Intrinsics.areEqual(intent != null ? intent.getStringExtra("action") : null, "island_notification")) {
            String stringExtra = intent.getStringExtra("island_title");
            if (stringExtra == null) {
                stringExtra = "欢迎使用";
            }
            String stringExtra2 = intent.getStringExtra("island_content");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            String stringExtra3 = intent.getStringExtra("island_announcement");
            String str = stringExtra3 != null ? stringExtra3 : "";
            try {
                Notification build = IslandNotifier.INSTANCE.build(this, stringExtra, stringExtra2, str);
                startForeground(1001, build);
                ((NotificationManager) getSystemService(NotificationManager.class)).notify(1001, build);
                Logger.INSTANCE.i("超级岛通知: startForeground + notify 双保险");
            } catch (Exception e) {
                Logger.INSTANCE.e("超级岛通知失败: " + e.getMessage());
                IslandNotifier.INSTANCE.post(this, stringExtra, stringExtra2, str);
            }
        }
        if (intent != null && intent.getBooleanExtra("show_ball", false) && isLicenseValid()) {
            showFloatingBall();
        }
        return 1;
    }

    private final void loadPosition() {
        int i = 0;
        SharedPreferences sharedPreferences = getSharedPreferences("float_prefs", 0);
        int i2 = getResources().getDisplayMetrics().widthPixels;
        int i3 = getResources().getDisplayMetrics().heightPixels;
        float f = getResources().getDisplayMetrics().density;
        this.ballX = sharedPreferences.getInt("ball_x", i2 - ((int) ((44.0f * f) + 0.5f)));
        int i4 = sharedPreferences.getInt("ball_y", i3 / 3);
        this.ballY = i4;
        int i5 = this.ballX;
        if (i5 < 0) {
            this.ballX = 0;
            i5 = 0;
        }
        if (i5 > i2) {
            this.ballX = i2 - ((int) (42.0f * f));
        }
        if (i4 < 0) {
            this.ballY = 0;
        } else {
            i = i4;
        }
        if (i > i3) {
            this.ballY = i3 - ((int) (56.0f * f));
        }
    }

    private final void savePosition(int x, int y) {
        this.ballX = x;
        this.ballY = y;
        getSharedPreferences("float_prefs", 0).edit().putInt("ball_x", x).putInt("ball_y", y).apply();
    }

    private final void startForegroundCompat() {
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(1001, createNotification(), 1073741824);
            } else {
                startForeground(1001, createNotification());
            }
        } catch (Exception unused) {
        }
    }

    private final void createNotificationChannel() {
        NotificationManager notificationManager;
        if (Build.VERSION.SDK_INT < 26 || (notificationManager = (NotificationManager) getSystemService(NotificationManager.class)) == null) {
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel("dbfloat", "ICQ极致", 2);
        notificationChannel.setDescription("悬浮球");
        notificationManager.createNotificationChannel(notificationChannel);
    }

    private final Notification createNotification() {
        FloatingBallService floatingBallService = this;
        PendingIntent broadcast = PendingIntent.getBroadcast(floatingBallService, 3301, new Intent(ACTION_TOGGLE_BALL).setPackage(getPackageName()), 201326592);
        Notification build = new NotificationCompat.Builder(floatingBallService, "dbfloat").setContentTitle("ICQ极致").setContentText("悬浮球运行中").setSmallIcon(R.drawable.ic_menu_camera).setPriority(-1).setOngoing(true).addAction(R.drawable.ic_menu_view, "显示/隐藏", broadcast).addAction(R.drawable.ic_menu_agenda, "一键注入", PendingIntent.getBroadcast(floatingBallService, 3302, new Intent("com.icq.wd.action.QUICK_INJECT").setPackage(getPackageName()), 201326592)).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    private final int dp(float px) {
        return (int) ((px * getResources().getDisplayMetrics().density) + 0.5f);
    }

    private final void showFloatingBall() {
        removeFloatingBall();
        float coerceIn = RangesKt.coerceIn(readBallFloat("ball_size_dp", 42.0f), 16.0f, 96.0f);
        float coerceIn2 = RangesKt.coerceIn(readBallFloat("ball_alpha", 1.0f), 0.05f, 1.0f);
        final int dp = dp(coerceIn);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(dp, dp, Build.VERSION.SDK_INT >= 26 ? 2038 : PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT, 40, -3);
        layoutParams.gravity = 8388659;
        layoutParams.x = this.ballX;
        layoutParams.y = this.ballY;
        this.ballParams = layoutParams;
        final FloatingBallView floatingBallView = new FloatingBallView(this);
        floatingBallView.setLayoutParams(new FrameLayout.LayoutParams(dp, dp));
        floatingBallView.setAlpha(coerceIn2);
        floatingBallView.setStyle(BallStyle.INSTANCE.fromId(readBallString("ball_style", BallStyle.GOLD_GLASS.getId())));
        floatingBallView.setOnTap(new Function0() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FloatingBallService.showFloatingBall$lambda$13$lambda$8(FloatingBallService.this);
            }
        });
        floatingBallView.setOnDragMoved(new Function2() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FloatingBallService.showFloatingBall$lambda$13$lambda$10(FloatingBallService.this, dp, floatingBallView, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        floatingBallView.setOnDragEnd(new Function0() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FloatingBallService.showFloatingBall$lambda$13$lambda$12(FloatingBallService.this);
            }
        });
        this.floatingBall = floatingBallView;
        try {
            trailEnabled = readBallBoolean("ball_trail_on", true);
            addBallTrail();
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.addView(floatingBallView, this.ballParams);
            }
            ballVisible = true;
            getSharedPreferences("float_prefs", 0).edit().putBoolean("ball_visible", true).apply();
        } catch (Exception unused) {
        }
    }

    static final Unit showFloatingBall$lambda$13$lambda$8(FloatingBallService floatingBallService) {
        if (floatingBallService.isPanelShowing) {
            floatingBallService.hidePanel();
        } else {
            floatingBallService.showPanel();
        }
        return Unit.INSTANCE;
    }

    static final Unit showFloatingBall$lambda$13$lambda$10(FloatingBallService floatingBallService, int i, FloatingBallView floatingBallView, int i2, int i3) {
        WindowManager.LayoutParams layoutParams = floatingBallService.ballParams;
        if (layoutParams != null) {
            layoutParams.x = i2;
            layoutParams.y = i3;
            WindowManager windowManager = floatingBallService.windowManager;
            if (windowManager != null) {
                windowManager.updateViewLayout(floatingBallView, layoutParams);
            }
        }
        BallTrailView ballTrailView = floatingBallService.ballTrailView;
        if (ballTrailView != null) {
            float f = i / 2.0f;
            ballTrailView.pushPoint(i2 + f, i3 + f);
        }
        return Unit.INSTANCE;
    }

    static final Unit showFloatingBall$lambda$13$lambda$12(FloatingBallService floatingBallService) {
        WindowManager.LayoutParams layoutParams = floatingBallService.ballParams;
        if (layoutParams != null) {
            floatingBallService.savePosition(layoutParams.x, layoutParams.y);
        }
        return Unit.INSTANCE;
    }

    private final void removeFloatingBall() {
        FloatingBallView floatingBallView = this.floatingBall;
        if (floatingBallView != null) {
            try {
                WindowManager windowManager = this.windowManager;
                if (windowManager != null) {
                    windowManager.removeView(floatingBallView);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception unused) {
                Unit unit2 = Unit.INSTANCE;
            }
        }
        this.floatingBall = null;
        this.ballParams = null;
        removeBallTrail();
        if (ballVisible) {
            ballVisible = false;
            getSharedPreferences("float_prefs", 0).edit().putBoolean("ball_visible", false).apply();
        }
    }

    private final void addBallTrail() {
        if (this.ballTrailView != null) {
            return;
        }
        try {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(displayMetrics.widthPixels, displayMetrics.heightPixels, Build.VERSION.SDK_INT >= 26 ? 2038 : PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT, 536, -3);
            layoutParams.gravity = 8388659;
            layoutParams.x = 0;
            layoutParams.y = 0;
            BallTrailView ballTrailView = new BallTrailView(this);
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.addView(ballTrailView, layoutParams);
            }
            this.ballTrailView = ballTrailView;
        } catch (Exception e) {
            Logger.INSTANCE.w("拖尾覆盖层创建失败: " + e.getMessage());
        }
    }

    private final void removeBallTrail() {
        BallTrailView ballTrailView = this.ballTrailView;
        if (ballTrailView != null) {
            try {
                WindowManager windowManager = this.windowManager;
                if (windowManager != null) {
                    windowManager.removeView(ballTrailView);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception unused) {
                Unit unit2 = Unit.INSTANCE;
            }
        }
        this.ballTrailView = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleBallVisibility() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastToggleTime < 300) {
            return;
        }
        this.lastToggleTime = currentTimeMillis;
        if (this.floatingBall != null) {
            removeFloatingBall();
            showToast("悬浮球已隐藏 (・ω・)ノ");
        } else if (!isLicenseValid()) {
            showToast("请先输入卡密激活");
        } else {
            showFloatingBall();
            showToast("悬浮球已显示 (｀・ω・´)");
        }
    }

    private final boolean isLicenseValid() {
        return LicenseManager.INSTANCE.isLicenseValid(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAll() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastToggleTime < 300) {
            return;
        }
        this.lastToggleTime = currentTimeMillis;
        if (!isLicenseValid()) {
            showToast("请先输入卡密激活");
            return;
        }
        showFloatingBall();
        showPanel();
        showToast("已显示悬浮窗 (｀・ω・´)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideAll() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastToggleTime < 300) {
            return;
        }
        this.lastToggleTime = currentTimeMillis;
        hidePanel();
        removeFloatingBall();
        showToast("已隐藏悬浮窗 (・ω・)ノ");
    }

    private final void showPanel() {
        if (this.isPanelShowing) {
            return;
        }
        this.isPanelShowing = true;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams((int) ((360.0f * getResources().getDisplayMetrics().density) + 0.5f), -2, Build.VERSION.SDK_INT >= 26 ? 2038 : PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT, 262176, -3);
        layoutParams.gravity = 17;
        layoutParams.softInputMode = 16;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        SharedPreferences sharedPreferences = getSharedPreferences("float_prefs", 0);
        layoutParams.x = RangesKt.coerceIn(sharedPreferences.getInt("panel_x", 0), (-displayMetrics.widthPixels) / 2, displayMetrics.widthPixels / 2);
        layoutParams.y = RangesKt.coerceIn(sharedPreferences.getInt("panel_y", 0), (-displayMetrics.heightPixels) / 2, displayMetrics.heightPixels / 2);
        this.panelParams = layoutParams;
        SharedPreferences sharedPreferences2 = getSharedPreferences("float_prefs", 0);
        final FloatingPanelView floatingPanelView = new FloatingPanelView(this);
        floatingPanelView.setDynamicIslandOn(sharedPreferences2.getBoolean("dynamic_island_on", false));
        floatingPanelView.setFpsOn(sharedPreferences2.getBoolean("fps_on", false));
        floatingPanelView.setGpuOn(sharedPreferences2.getBoolean("gpu_on", false));
        floatingPanelView.setOnClose(new Function0() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FloatingBallService.showPanel$lambda$26$lambda$18(FloatingBallService.this);
            }
        });
        floatingPanelView.setOnInjectYuanban(new Function0() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FloatingBallService.showPanel$lambda$26$lambda$19(FloatingBallService.this);
            }
        });
        floatingPanelView.setOnInjectGongneng(new Function0() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FloatingBallService.showPanel$lambda$26$lambda$20(FloatingBallService.this);
            }
        });
        floatingPanelView.setOnInjectScheme(new Function2() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FloatingBallService.showPanel$lambda$26$lambda$21(FloatingBallService.this, (String) obj, (String) obj2);
            }
        });
        floatingPanelView.setOnHookCheck(new Function0() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FloatingBallService.showPanel$lambda$26$lambda$23$resetBrightness(FloatingBallService.this);
            }
        });
        floatingPanelView.setOnModeSelected(new Function2() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FloatingBallService.showPanel$lambda$26$lambda$25(FloatingBallService.this, (String) obj, (String) obj2);
            }
        });
        floatingPanelView.setOnFirewallToggle(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$27(FloatingBallService.this, ((Boolean) obj).booleanValue());
            }
        });
        floatingPanelView.setOnShowRange(new Function0() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FloatingBallService.showPanel$lambda$28(FloatingBallService.this);
            }
        });
        floatingPanelView.setAimCircleEnabled(this.aimCircleVisible);
        floatingPanelView.setAimCircleRadius(this.aimCircleRadiusDp);
        floatingPanelView.setOnAimCircleToggle(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$29(FloatingBallService.this, ((Boolean) obj).booleanValue());
            }
        });
        floatingPanelView.setOnAimCircleSizeChange(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$30(FloatingBallService.this, ((Integer) obj).intValue());
            }
        });
        floatingPanelView.setOnAimCirclePositionChange(new Function2() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FloatingBallService.showPanel$lambda$32(FloatingBallService.this, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        floatingPanelView.setOnAimCircleColorChange(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$33(FloatingBallService.this, ((Integer) obj).intValue());
            }
        });
        floatingPanelView.setAimCircleStrokeWidth(this.aimCircleStrokeWidthDp);
        floatingPanelView.setOnAimCircleStrokeWidthChange(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$34(FloatingBallService.this, ((Integer) obj).intValue());
            }
        });
        floatingPanelView.setOnFengbaoToggle(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$35(FloatingPanelView.this, this, ((Boolean) obj).booleanValue());
            }
        });
        floatingPanelView.setOnPerformanceToggle(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$36(FloatingPanelView.this, this, ((Boolean) obj).booleanValue());
            }
        });
        floatingPanelView.setOnHackToggle(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$37(FloatingPanelView.this, this, ((Boolean) obj).booleanValue());
            }
        });
        floatingPanelView.setOnHookToggle(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$38(FloatingPanelView.this, this, ((Boolean) obj).booleanValue());
            }
        });
        floatingPanelView.setOnVolumeKeyToggle(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$39(FloatingPanelView.this, this, ((Boolean) obj).booleanValue());
            }
        });
        floatingPanelView.setOnDynamicIslandToggle(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$40(FloatingBallService.this, ((Boolean) obj).booleanValue());
            }
        });
        floatingPanelView.setOnFpsToggle(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$41(FloatingBallService.this, ((Boolean) obj).booleanValue());
            }
        });
        floatingPanelView.setOnGpuToggle(new Function1() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FloatingBallService.showPanel$lambda$42(FloatingBallService.this, ((Boolean) obj).booleanValue());
            }
        });
        this.panelRoot = floatingPanelView;
        try {
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.addView(floatingPanelView, this.panelParams);
            }
            floatingPanelView.setAlpha(0.0f);
            floatingPanelView.setScaleX(0.88f);
            floatingPanelView.setScaleY(0.88f);
            floatingPanelView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(350L).setInterpolator(new DecelerateInterpolator()).start();
        } catch (Exception unused) {
            this.isPanelShowing = false;
        }
        floatingPanelView.setFirewallRunning(FirewallService.INSTANCE.isRunning());
        if (floatingPanelView.getDynamicIslandOn()) {
            showDynamicIsland();
            DynamicIslandView dynamicIslandView = this.dynamicIslandView;
            if (dynamicIslandView != null) {
                dynamicIslandView.toggleFps(floatingPanelView.getFpsOn());
            }
            DynamicIslandView dynamicIslandView2 = this.dynamicIslandView;
            if (dynamicIslandView2 != null) {
                dynamicIslandView2.toggleGpu(floatingPanelView.getGpuOn());
            }
        }
    }

    static final Unit showPanel$lambda$26$lambda$18(FloatingBallService floatingBallService) {
        Logger.INSTANCE.i("面板关闭");
        floatingBallService.hidePanel();
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$26$lambda$19(FloatingBallService floatingBallService) {
        Logger.INSTANCE.i("点击注入 - 原版, 模式: " + floatingBallService.selectedMode);
        BuildersKt__Builders_commonKt.launch$default(floatingBallService.scope, null, null, new FloatingBallService$showPanel$panelView$1$2$1(floatingBallService, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$26$lambda$20(FloatingBallService floatingBallService) {
        Logger.INSTANCE.i("点击注入 - 功能, 模式: " + floatingBallService.selectedMode);
        BuildersKt__Builders_commonKt.launch$default(floatingBallService.scope, null, null, new FloatingBallService$showPanel$panelView$1$3$1(floatingBallService, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$26$lambda$21(FloatingBallService floatingBallService, String schemeId, String str) {
        Intrinsics.checkNotNullParameter(schemeId, "schemeId");
        Logger.INSTANCE.i("点击注入方案: " + schemeId + " (sub=" + str + ")");
        BuildersKt__Builders_commonKt.launch$default(floatingBallService.scope, null, null, new FloatingBallService$showPanel$panelView$1$4$1(floatingBallService, schemeId, str, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$26$lambda$23$resetBrightness(FloatingBallService floatingBallService) {
        Logger.INSTANCE.i("点击重置亮度");
        BuildersKt__Builders_commonKt.launch$default(floatingBallService.scope, null, null, new FloatingBallService$showPanel$lambda$26$lambda$23$resetBrightness$1(floatingBallService, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$26$lambda$25(FloatingBallService floatingBallService, String modeId, String modeName) {
        Object obj;
        String str;
        String gongnengFileName;
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        Intrinsics.checkNotNullParameter(modeName, "modeName");
        Logger.INSTANCE.i("切换模式: " + modeId + " (" + modeName + ")");
        floatingBallService.selectedMode = modeId;
        Iterator<T> it = ModelsKt.getModeList().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((ModeItem) obj).getId(), modeId)) {
                break;
            }
        }
        ModeItem modeItem = (ModeItem) obj;
        String str2 = "";
        if (modeItem == null || (str = modeItem.getFileName()) == null) {
            str = "";
        }
        if (modeItem != null && (gongnengFileName = modeItem.getGongnengFileName()) != null) {
            str2 = gongnengFileName;
        }
        floatingBallService.getSharedPreferences("quanjianq_autopak", 0).edit().putString("selected_mode", modeId).putString("selected_mode_name", modeName).putString("selected_mode_file", str).putString("selected_gongneng_file", str2).apply();
        floatingBallService.updateTextOverlay();
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$27(FloatingBallService floatingBallService, boolean z) {
        if (z) {
            FloatingBallService floatingBallService2 = floatingBallService;
            if (VpnService.prepare(floatingBallService2) != null) {
                Intent intent = new Intent(floatingBallService2, (Class<?>) VpnPermissionActivity.class);
                intent.addFlags(268435456);
                floatingBallService.startActivity(intent);
                Logger.INSTANCE.i("VPN授权透明Activity已启动");
                CustomToast.INSTANCE.show(floatingBallService2, "请在弹出的系统窗口中授权VPN连接");
            } else {
                FirewallService.INSTANCE.start(floatingBallService2);
                Logger.INSTANCE.i("防火墙已启动");
                CustomToast.INSTANCE.show(floatingBallService2, "防火墙已启动");
            }
        } else {
            FloatingBallService floatingBallService3 = floatingBallService;
            FirewallService.INSTANCE.stop(floatingBallService3);
            Logger.INSTANCE.i("防火墙已停止");
            CustomToast.INSTANCE.show(floatingBallService3, "防火墙已关闭");
        }
        floatingBallService.updateTextOverlay();
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$28(FloatingBallService floatingBallService) {
        floatingBallService.toggleRangeCircle();
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$29(FloatingBallService floatingBallService, boolean z) {
        if (z) {
            floatingBallService.showAimCircle(floatingBallService.aimCircleRadiusDp);
            floatingBallService.showToast("自瞄圈已开启 ✓");
        } else {
            floatingBallService.removeAimCircle();
            floatingBallService.showToast("自瞄圈已关闭");
        }
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$30(FloatingBallService floatingBallService, int i) {
        floatingBallService.aimCircleRadiusDp = i;
        if (floatingBallService.aimCircleVisible) {
            floatingBallService.removeAimCircle();
            floatingBallService.showAimCircle(i);
        }
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$32(FloatingBallService floatingBallService, int i, int i2) {
        int i3;
        if (i == 0 && i2 == 0) {
            i3 = 0;
            floatingBallService.aimCircleOffsetX = 0;
            floatingBallService.aimCircleOffsetY = 0;
        } else {
            i3 = i + floatingBallService.aimCircleOffsetX;
            floatingBallService.aimCircleOffsetX = i3;
            floatingBallService.aimCircleOffsetY += i2;
        }
        WindowManager.LayoutParams layoutParams = floatingBallService.aimCircleParams;
        if (layoutParams != null) {
            layoutParams.x = i3;
            layoutParams.y = floatingBallService.aimCircleOffsetY;
            WindowManager windowManager = floatingBallService.windowManager;
            if (windowManager != null) {
                windowManager.updateViewLayout(floatingBallService.aimCircleView, layoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$33(FloatingBallService floatingBallService, int i) {
        floatingBallService.aimCircleColor = i;
        floatingBallService.updateAimCircleColor(i);
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$34(FloatingBallService floatingBallService, int i) {
        floatingBallService.aimCircleStrokeWidthDp = i;
        if (floatingBallService.aimCircleVisible) {
            floatingBallService.removeAimCircle();
            floatingBallService.showAimCircle(floatingBallService.aimCircleRadiusDp);
        }
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$35(FloatingPanelView floatingPanelView, FloatingBallService floatingBallService, boolean z) {
        floatingPanelView.setFengbaoRunning(z);
        Logger.INSTANCE.i("封包处理: " + z);
        if (z) {
            floatingBallService.showInjectSuccessAnimation("封包处理 已开启");
        }
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$36(FloatingPanelView floatingPanelView, FloatingBallService floatingBallService, boolean z) {
        floatingPanelView.setPerformanceRunning(z);
        Logger.INSTANCE.i("性能模式: " + z);
        if (z) {
            floatingBallService.showInjectSuccessAnimation("性能模式 已开启");
        }
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$37(FloatingPanelView floatingPanelView, FloatingBallService floatingBallService, boolean z) {
        floatingPanelView.setHackRunning(z);
        Logger.INSTANCE.i("黑客入侵: " + z);
        if (z) {
            floatingBallService.showInjectSuccessAnimation("黑客入侵 已开启");
        }
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$38(FloatingPanelView floatingPanelView, FloatingBallService floatingBallService, boolean z) {
        floatingPanelView.setHookRunning(z);
        Logger.INSTANCE.i("HOOK模式: " + z);
        if (z) {
            floatingBallService.showInjectSuccessAnimation("HOOK模式 已开启");
        }
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$39(FloatingPanelView floatingPanelView, FloatingBallService floatingBallService, boolean z) {
        floatingPanelView.setVolumeKeyRunning(z);
        Logger.INSTANCE.i("音量键控制: " + z);
        if (z) {
            floatingBallService.showInjectSuccessAnimation("音量键控制 已开启");
        }
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$40(FloatingBallService floatingBallService, boolean z) {
        Logger.INSTANCE.i("灵动岛: " + z);
        floatingBallService.getSharedPreferences("float_prefs", 0).edit().putBoolean("dynamic_island_on", z).apply();
        if (z) {
            floatingBallService.showDynamicIsland();
            boolean z2 = floatingBallService.getSharedPreferences("float_prefs", 0).getBoolean("fps_on", false);
            boolean z3 = floatingBallService.getSharedPreferences("float_prefs", 0).getBoolean("gpu_on", false);
            DynamicIslandView dynamicIslandView = floatingBallService.dynamicIslandView;
            if (dynamicIslandView != null) {
                dynamicIslandView.toggleFps(z2);
            }
            DynamicIslandView dynamicIslandView2 = floatingBallService.dynamicIslandView;
            if (dynamicIslandView2 != null) {
                dynamicIslandView2.toggleGpu(z3);
            }
            floatingBallService.showInjectSuccessAnimation("灵动岛 已开启");
        } else {
            floatingBallService.removeDynamicIsland();
            floatingBallService.showInjectSuccessAnimation("灵动岛 已关闭");
        }
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$41(FloatingBallService floatingBallService, boolean z) {
        Logger.INSTANCE.i("显示帧率: " + z);
        floatingBallService.getSharedPreferences("float_prefs", 0).edit().putBoolean("fps_on", z).apply();
        DynamicIslandView dynamicIslandView = floatingBallService.dynamicIslandView;
        if (dynamicIslandView != null) {
            dynamicIslandView.toggleFps(z);
        }
        if (z) {
            floatingBallService.showInjectSuccessAnimation("帧率显示 已开启");
        }
        return Unit.INSTANCE;
    }

    static final Unit showPanel$lambda$42(FloatingBallService floatingBallService, boolean z) {
        Logger.INSTANCE.i("GPU监控: " + z);
        floatingBallService.getSharedPreferences("float_prefs", 0).edit().putBoolean("gpu_on", z).apply();
        DynamicIslandView dynamicIslandView = floatingBallService.dynamicIslandView;
        if (dynamicIslandView != null) {
            dynamicIslandView.toggleGpu(z);
        }
        if (z) {
            floatingBallService.showInjectSuccessAnimation("GPU监控 已开启");
        }
        return Unit.INSTANCE;
    }

    private final void animatePanelHeight(int targetPx) {
        int i;
        final WindowManager.LayoutParams layoutParams = this.panelParams;
        if (layoutParams == null || (i = layoutParams.height) == targetPx) {
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(i, targetPx);
        ofInt.setDuration(550L);
        ofInt.setInterpolator(new OvershootInterpolator(2.0f));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda29
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FloatingBallService.animatePanelHeight$lambda$44$lambda$43(layoutParams, this, valueAnimator);
            }
        });
        ofInt.start();
    }

    static final void animatePanelHeight$lambda$44$lambda$43(WindowManager.LayoutParams layoutParams, FloatingBallService floatingBallService, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        WindowManager windowManager = floatingBallService.windowManager;
        if (windowManager != null) {
            windowManager.updateViewLayout(floatingBallService.panelRoot, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hidePanel() {
        if (this.isPanelShowing) {
            this.isPanelShowing = false;
            final FloatingPanelView floatingPanelView = this.panelRoot;
            if (floatingPanelView != null) {
                floatingPanelView.animate().alpha(0.0f).scaleX(0.88f).scaleY(0.88f).setDuration(180L).setInterpolator(new AccelerateInterpolator()).withEndAction(new Runnable() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        FloatingBallService.hidePanel$lambda$46$lambda$45(FloatingPanelView.this, this);
                    }
                }).start();
            } else {
                this.panelRoot = null;
                this.panelParams = null;
            }
        }
    }

    static final void hidePanel$lambda$46$lambda$45(FloatingPanelView floatingPanelView, FloatingBallService floatingBallService) {
        try {
            floatingPanelView.setVisibility(8);
            WindowManager windowManager = floatingBallService.windowManager;
            if (windowManager != null) {
                windowManager.removeView(floatingPanelView);
            }
        } catch (Exception unused) {
        }
        if (floatingBallService.panelRoot == floatingPanelView) {
            floatingBallService.panelRoot = null;
            floatingBallService.panelParams = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showToast(final String msg) {
        if (StringsKt.isBlank(msg)) {
            return;
        }
        try {
            final Context applicationContext = getApplicationContext();
            Runnable runnable = new Runnable() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda30
                @Override // java.lang.Runnable
                public final void run() {
                    Toast.makeText(applicationContext, msg, 0).show();
                }
            };
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                runnable.run();
            } else {
                new Handler(Looper.getMainLooper()).post(runnable);
            }
        } catch (Exception unused) {
        }
    }

    private final void registerProtectedReceiver(BroadcastReceiver receiver, IntentFilter filter) {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                registerReceiver(receiver, filter, 4);
                return;
            } catch (Exception e) {
                Logger.INSTANCE.e("NOT_EXPORTED 注册失败，回退普通注册: " + e.getMessage());
            }
        }
        registerReceiver(receiver, filter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordInjectFailure(String msg) {
        try {
            getSharedPreferences("quanjianq_autopak", 0).edit().putString("last_inject_fail_msg", msg).putLong("last_inject_fail_at", System.currentTimeMillis()).apply();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleQuickInject(String schemeExtra) {
        Object obj;
        if (!isLicenseValid()) {
            recordInjectFailure("快捷注入失败：请先输入卡密激活");
            showToast("请先输入卡密激活");
            return;
        }
        SharedPreferences sharedPreferences = getSharedPreferences("quanjianq_autopak", 0);
        String str = schemeExtra;
        if ((str == null || StringsKt.isBlank(str)) && (schemeExtra = sharedPreferences.getString("last_injected_scheme", null)) == null) {
            schemeExtra = sharedPreferences.getString("default_scheme", null);
        }
        String str2 = schemeExtra;
        if (str2 == null || StringsKt.isBlank(str2)) {
            recordInjectFailure("快捷注入失败：暂无可用方案");
            showToast("暂无上次成功的方案");
            return;
        }
        Iterator<T> it = ModelsKt.getSchemeList().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            SchemeItem schemeItem = (SchemeItem) obj;
            if (Intrinsics.areEqual(schemeItem.getId(), schemeExtra) || Intrinsics.areEqual(schemeItem.getName(), schemeExtra)) {
                break;
            }
        }
        SchemeItem schemeItem2 = (SchemeItem) obj;
        if (schemeItem2 == null) {
            recordInjectFailure("快捷注入失败：未知方案 " + schemeExtra);
            showToast("未知方案: " + schemeExtra);
        } else {
            Logger.INSTANCE.i("QUICK_INJECT: scheme=" + schemeItem2.getId());
            tryInjectScheme(schemeItem2.getId(), null);
        }
    }

    private final float readBallFloat(String key, float def) {
        SharedPreferences sharedPreferences = getSharedPreferences("quanjianq_autopak", 0);
        if (sharedPreferences.contains(key)) {
            return sharedPreferences.getFloat(key, def);
        }
        SharedPreferences sharedPreferences2 = getSharedPreferences("float_prefs", 0);
        return sharedPreferences2.contains(key) ? sharedPreferences2.getFloat(key, def) : def;
    }

    private final boolean readBallBoolean(String key, boolean def) {
        SharedPreferences sharedPreferences = getSharedPreferences("quanjianq_autopak", 0);
        if (sharedPreferences.contains(key)) {
            return sharedPreferences.getBoolean(key, def);
        }
        SharedPreferences sharedPreferences2 = getSharedPreferences("float_prefs", 0);
        return sharedPreferences2.contains(key) ? sharedPreferences2.getBoolean(key, def) : def;
    }

    private final String readBallString(String key, String def) {
        String string;
        SharedPreferences sharedPreferences = getSharedPreferences("quanjianq_autopak", 0);
        if (sharedPreferences.contains(key)) {
            String string2 = sharedPreferences.getString(key, def);
            if (string2 != null) {
                return string2;
            }
        } else {
            SharedPreferences sharedPreferences2 = getSharedPreferences("float_prefs", 0);
            if (sharedPreferences2.contains(key) && (string = sharedPreferences2.getString(key, def)) != null) {
                return string;
            }
        }
        return def;
    }

    private final String getAppVersion() {
        try {
            String str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            return str == null ? "11.0" : str;
        } catch (Exception unused) {
            return "11.0";
        }
    }

    private final void showTextOverlay() {
        if (isTextOverlayEnabled()) {
            removeTextOverlay();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT >= 26 ? 2038 : PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT, 536, -3);
            layoutParams.gravity = 8388659;
            layoutParams.x = (int) dpToPx(8.0f);
            layoutParams.y = (int) dpToPx(40.0f);
            this.textOverlayParams = layoutParams;
            Pair<String, Boolean> currentModeInfo = getCurrentModeInfo();
            String component1 = currentModeInfo.component1();
            boolean booleanValue = currentModeInfo.component2().booleanValue();
            String appVersion = getAppVersion();
            String string = getSharedPreferences("quanjianq_autopak", 0).getString("overlay_text", "");
            String str = string != null ? string : "";
            TextOverlayView textOverlayView = new TextOverlayView(this);
            textOverlayView.setAppVersion(appVersion);
            textOverlayView.setModeName(component1);
            textOverlayView.setDangerMode(booleanValue);
            textOverlayView.setInjectState(this.injectState);
            textOverlayView.setFirewallRunning(FirewallService.INSTANCE.isRunning());
            textOverlayView.setServerText(str);
            this.textOverlay = textOverlayView;
            try {
                WindowManager windowManager = this.windowManager;
                if (windowManager != null) {
                    windowManager.addView(textOverlayView, this.textOverlayParams);
                }
                Logger.INSTANCE.i("文字叠加层已显示");
            } catch (Exception e) {
                Logger.INSTANCE.e("显示文字叠加层失败", e);
            }
        }
    }

    private final void removeTextOverlay() {
        TextOverlayView textOverlayView = this.textOverlay;
        if (textOverlayView != null) {
            try {
                WindowManager windowManager = this.windowManager;
                if (windowManager != null) {
                    windowManager.removeView(textOverlayView);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception unused) {
                Unit unit2 = Unit.INSTANCE;
            }
        }
        this.textOverlay = null;
        this.textOverlayParams = null;
    }

    private final void toggleRangeCircle() {
        if (this.rangeCircleVisible) {
            removeRangeCircle();
        } else {
            showRangeCircle();
        }
    }

    private final void showRangeCircle() {
        if (this.rangeCircleVisible) {
            return;
        }
        try {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            int min = ((int) (Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) * 0.1f)) * 2;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(min, min, Build.VERSION.SDK_INT >= 26 ? 2038 : PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT, 536, -3);
            layoutParams.gravity = 17;
            layoutParams.x = 0;
            layoutParams.y = 0;
            View view = new View() { // from class: com.icq.wd.service.FloatingBallService$showRangeCircle$view$1
                private final Paint paint;

                {
                    super(FloatingBallService.this);
                    float dpToPx;
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    dpToPx = FloatingBallService.this.dpToPx(2.0f);
                    paint.setStrokeWidth(dpToPx);
                    paint.setColor(Color.argb(200, 124, 58, 237));
                    this.paint = paint;
                }

                @Override // android.view.View
                protected void onDraw(Canvas canvas) {
                    float dpToPx;
                    float dpToPx2;
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    super.onDraw(canvas);
                    float width = getWidth() / 2.0f;
                    float height = getHeight() / 2.0f;
                    dpToPx = FloatingBallService.this.dpToPx(2.0f);
                    canvas.drawCircle(width, height, (Math.min(getWidth(), getHeight()) / 2.0f) - dpToPx, this.paint);
                    Paint paint = new Paint(1);
                    paint.setColor(Color.argb(200, 124, 58, 237));
                    paint.setStyle(Paint.Style.FILL);
                    dpToPx2 = FloatingBallService.this.dpToPx(2.0f);
                    canvas.drawCircle(width, height, dpToPx2, paint);
                }
            };
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.addView(view, layoutParams);
            }
            this.rangeCircleView = view;
            this.rangeCircleParams = layoutParams;
            this.rangeCircleVisible = true;
            Logger.INSTANCE.i("范围圆圈已显示");
        } catch (Exception e) {
            Logger.INSTANCE.e("显示范围圆圈失败", e);
        }
    }

    private final void removeRangeCircle() {
        View view = this.rangeCircleView;
        if (view != null) {
            try {
                WindowManager windowManager = this.windowManager;
                if (windowManager != null) {
                    windowManager.removeView(view);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception unused) {
                Unit unit2 = Unit.INSTANCE;
            }
        }
        this.rangeCircleView = null;
        this.rangeCircleParams = null;
        this.rangeCircleVisible = false;
        Logger.INSTANCE.i("范围圆圈已移除");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setIslandEnabled(boolean enabled) {
        SharedPreferences sharedPreferences = getSharedPreferences("float_prefs", 0);
        sharedPreferences.edit().putBoolean("dynamic_island_on", enabled).apply();
        FloatingPanelView floatingPanelView = this.panelRoot;
        if (floatingPanelView != null) {
            floatingPanelView.setDynamicIslandOn(enabled);
        }
        if (enabled) {
            showDynamicIsland();
            DynamicIslandView dynamicIslandView = this.dynamicIslandView;
            if (dynamicIslandView != null) {
                dynamicIslandView.toggleFps(sharedPreferences.getBoolean("fps_on", false));
            }
            DynamicIslandView dynamicIslandView2 = this.dynamicIslandView;
            if (dynamicIslandView2 != null) {
                dynamicIslandView2.toggleGpu(sharedPreferences.getBoolean("gpu_on", false));
            }
        } else {
            removeDynamicIsland();
        }
        Logger.INSTANCE.i(enabled ? "主页 - 灵动岛已开启" : "主页 - 灵动岛已关闭");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFpsDisplay(boolean enabled) {
        getSharedPreferences("float_prefs", 0).edit().putBoolean("fps_on", enabled).apply();
        FloatingPanelView floatingPanelView = this.panelRoot;
        if (floatingPanelView != null) {
            floatingPanelView.setFpsOn(enabled);
        }
        DynamicIslandView dynamicIslandView = this.dynamicIslandView;
        if (dynamicIslandView != null) {
            dynamicIslandView.toggleFps(enabled);
        }
        Logger.INSTANCE.i("主页 - 帧率显示: " + enabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setGpuDisplay(boolean enabled) {
        getSharedPreferences("float_prefs", 0).edit().putBoolean("gpu_on", enabled).apply();
        FloatingPanelView floatingPanelView = this.panelRoot;
        if (floatingPanelView != null) {
            floatingPanelView.setGpuOn(enabled);
        }
        DynamicIslandView dynamicIslandView = this.dynamicIslandView;
        if (dynamicIslandView != null) {
            dynamicIslandView.toggleGpu(enabled);
        }
        Logger.INSTANCE.i("主页 - GPU监控: " + enabled);
    }

    private final void showDynamicIsland() {
        if (this.dynamicIslandVisible) {
            return;
        }
        try {
            float f = getResources().getDisplayMetrics().density;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams((int) ((400.0f * f) + 0.5f), (int) ((60.0f * f) + 0.5f), Build.VERSION.SDK_INT >= 26 ? 2038 : PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT, 536, -3);
            layoutParams.gravity = 49;
            layoutParams.x = 0;
            layoutParams.y = (int) ((15.0f * f) + 0.5f);
            this.dynamicIslandParams = layoutParams;
            DynamicIslandView dynamicIslandView = new DynamicIslandView(this);
            dynamicIslandView.setStyle(IslandStyle.INSTANCE.fromId(getSharedPreferences("float_prefs", 0).getString("dynamic_island_style", "classic")));
            dynamicIslandView.setFontId(AppFont.INSTANCE.currentId(this));
            this.dynamicIslandView = dynamicIslandView;
            dynamicIslandView.setScaleX(0.0f);
            dynamicIslandView.setScaleY(0.0f);
            dynamicIslandView.setAlpha(0.0f);
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.addView(dynamicIslandView, this.dynamicIslandParams);
            }
            dynamicIslandView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(400L).setInterpolator(new OvershootInterpolator(2.0f)).start();
            this.dynamicIslandVisible = true;
            Logger.INSTANCE.i("灵动岛已显示");
        } catch (Exception e) {
            Logger.INSTANCE.e("显示灵动岛失败", e);
        }
    }

    private final void startStatsMonitor() {
        Job launch$default;
        Job job = this.statsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FloatingBallService$startStatsMonitor$1(this, null), 3, null);
        this.statsJob = launch$default;
    }

    private final void startFpsMonitor() {
        if (this.choreographerCallback != null) {
            return;
        }
        this.fpsLastCheckTime = System.nanoTime();
        this.fpsFrameCount = 0;
        this.choreographerCallback = new Choreographer.FrameCallback() { // from class: com.icq.wd.service.FloatingBallService$startFpsMonitor$1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long frameTimeNanos) {
                int i;
                long j;
                int i2;
                i = FloatingBallService.this.fpsFrameCount;
                FloatingBallService.this.fpsFrameCount = i + 1;
                long nanoTime = System.nanoTime();
                j = FloatingBallService.this.fpsLastCheckTime;
                long j2 = nanoTime - j;
                if (j2 >= C.NANOS_PER_SECOND) {
                    FloatingBallService floatingBallService = FloatingBallService.this;
                    i2 = floatingBallService.fpsFrameCount;
                    floatingBallService.cachedFps = RangesKt.coerceIn((int) ((i2 * C.NANOS_PER_SECOND) / j2), 1, PsExtractor.VIDEO_STREAM_MASK);
                    FloatingBallService.this.fpsFrameCount = 0;
                    FloatingBallService.this.fpsLastCheckTime = nanoTime;
                }
                if (FloatingBallService.INSTANCE.isRunning()) {
                    Choreographer.getInstance().postFrameCallback(this);
                }
            }
        };
        Choreographer choreographer = Choreographer.getInstance();
        Choreographer.FrameCallback frameCallback = this.choreographerCallback;
        Intrinsics.checkNotNull(frameCallback);
        choreographer.postFrameCallback(frameCallback);
    }

    private final void stopFpsMonitor() {
        Choreographer.FrameCallback frameCallback = this.choreographerCallback;
        if (frameCallback != null) {
            Choreographer.getInstance().removeFrameCallback(frameCallback);
        }
        this.choreographerCallback = null;
    }

    /* renamed from: getRealFps, reason: from getter */
    private final int getCachedFps() {
        return this.cachedFps;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getGpuUsage() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/sys/class/kgsl/kgsl-3d0/gpubusy"));
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            if (readLine != null) {
                List<String> split = new Regex("\\s+").split(StringsKt.trim((CharSequence) readLine).toString(), 0);
                if (split.size() >= 2) {
                    Long longOrNull = StringsKt.toLongOrNull(split.get(0));
                    long longValue = longOrNull != null ? longOrNull.longValue() : 0L;
                    Long longOrNull2 = StringsKt.toLongOrNull(split.get(1));
                    long longValue2 = longOrNull2 != null ? longOrNull2.longValue() : 1L;
                    if (longValue2 > 0) {
                        return RangesKt.coerceIn((int) ((longValue * 100) / longValue2), 0, 100);
                    }
                }
                return 0;
            }
        } catch (Exception unused) {
        }
        return -1;
    }

    private final void removeDynamicIsland() {
        final DynamicIslandView dynamicIslandView = this.dynamicIslandView;
        if (dynamicIslandView == null) {
            return;
        }
        this.dynamicIslandView = null;
        this.dynamicIslandParams = null;
        this.dynamicIslandVisible = false;
        dynamicIslandView.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator()).withEndAction(new Runnable() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                FloatingBallService.removeDynamicIsland$lambda$56(FloatingBallService.this, dynamicIslandView);
            }
        }).start();
        Logger.INSTANCE.i("灵动岛已移除");
    }

    static final void removeDynamicIsland$lambda$56(FloatingBallService floatingBallService, DynamicIslandView dynamicIslandView) {
        try {
            WindowManager windowManager = floatingBallService.windowManager;
            if (windowManager != null) {
                windowManager.removeView(dynamicIslandView);
            }
        } catch (Exception unused) {
        }
    }

    private final void showAimCircle(int radiusDp) {
        if (this.aimCircleVisible) {
            return;
        }
        try {
            float f = getResources().getDisplayMetrics().density;
            int i = (int) ((radiusDp * f) + 0.5f);
            int i2 = (int) (((this.aimCircleStrokeWidthDp * f) / 2.0f) + 0.5f);
            int i3 = (int) ((4.0f * f) + 0.5f);
            int i4 = (i * 2) + (i2 * 2) + (i3 * 2);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i4, i4, Build.VERSION.SDK_INT >= 26 ? 2038 : PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT, 536, -3);
            layoutParams.gravity = 17;
            layoutParams.x = this.aimCircleOffsetX;
            layoutParams.y = this.aimCircleOffsetY;
            final FloatingBallService$showAimCircle$view$1 floatingBallService$showAimCircle$view$1 = new FloatingBallService$showAimCircle$view$1(this, i3);
            floatingBallService$showAimCircle$view$1.setScaleX(0.0f);
            floatingBallService$showAimCircle$view$1.setScaleY(0.0f);
            floatingBallService$showAimCircle$view$1.setAlpha(0.0f);
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.addView(floatingBallService$showAimCircle$view$1, layoutParams);
            }
            this.aimCircleView = floatingBallService$showAimCircle$view$1;
            this.aimCircleParams = layoutParams;
            this.aimCircleVisible = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(400L);
            ofFloat.setInterpolator(new OvershootInterpolator(2.5f));
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda35
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    FloatingBallService.showAimCircle$lambda$59$lambda$58(FloatingBallService$showAimCircle$view$1.this, valueAnimator);
                }
            });
            ofFloat.start();
            Logger.INSTANCE.i("自瞄圆圈已显示, 半径: " + radiusDp + "dp");
        } catch (Exception e) {
            Logger.INSTANCE.e("显示自瞄圆圈失败", e);
        }
    }

    static final void showAimCircle$lambda$59$lambda$58(FloatingBallService$showAimCircle$view$1 floatingBallService$showAimCircle$view$1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        floatingBallService$showAimCircle$view$1.setScaleX(floatValue);
        floatingBallService$showAimCircle$view$1.setScaleY(floatValue);
        floatingBallService$showAimCircle$view$1.setAlpha(floatValue);
    }

    private final void updateAimCircleColor(int color) {
        View view = this.aimCircleView;
        if (view != null) {
            view.invalidate();
        }
    }

    private final void removeAimCircle() {
        final View view = this.aimCircleView;
        if (view == null) {
            return;
        }
        this.aimCircleView = null;
        this.aimCircleParams = null;
        this.aimCircleVisible = false;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(new AccelerateInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda28
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FloatingBallService.removeAimCircle$lambda$61$lambda$60(view, valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.icq.wd.service.FloatingBallService$removeAimCircle$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                WindowManager windowManager;
                Intrinsics.checkNotNullParameter(animation, "animation");
                try {
                    windowManager = FloatingBallService.this.windowManager;
                    if (windowManager != null) {
                        windowManager.removeView(view);
                    }
                } catch (Exception unused) {
                }
            }
        });
        ofFloat.start();
        Logger.INSTANCE.i("自瞄圆圈已移除");
    }

    static final void removeAimCircle$lambda$61$lambda$60(View view, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        view.setScaleX(floatValue);
        view.setScaleY(floatValue);
        view.setAlpha(floatValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.icq.wd.service.FloatingBallService$showInjectSuccessAnimation$view$1] */
    public final void showInjectSuccessAnimation(final String title) {
        AppSfx.INSTANCE.init(this);
        AppSfx.INSTANCE.playSuccess();
        try {
            float f = getResources().getDisplayMetrics().density;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams((int) ((260.0f * f) + 0.5f), (int) ((140.0f * f) + 0.5f), Build.VERSION.SDK_INT >= 26 ? 2038 : PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT, 536, -3);
            layoutParams.gravity = 17;
            final float dpToPx = dpToPx(24.0f);
            final View r1 = new View() { // from class: com.icq.wd.service.FloatingBallService$showInjectSuccessAnimation$view$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(FloatingBallService.this);
                }

                @Override // android.view.View
                protected void onDraw(Canvas canvas) {
                    float dpToPx2;
                    float dpToPx3;
                    float dpToPx4;
                    float dpToPx5;
                    float dpToPx6;
                    float dpToPx7;
                    float dpToPx8;
                    float dpToPx9;
                    float dpToPx10;
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    float width = getWidth() / 2.0f;
                    dpToPx2 = FloatingBallService.this.dpToPx(36.0f);
                    Paint paint = new Paint(1);
                    FloatingBallService floatingBallService = FloatingBallService.this;
                    paint.setColor(-1);
                    dpToPx3 = floatingBallService.dpToPx(6.0f);
                    dpToPx4 = floatingBallService.dpToPx(2.0f);
                    paint.setShadowLayer(dpToPx3, 0.0f, dpToPx4, Color.argb(40, 0, 0, 0));
                    canvas.drawCircle(width, dpToPx2, dpToPx, paint);
                    Paint paint2 = new Paint(1);
                    FloatingBallService floatingBallService2 = FloatingBallService.this;
                    paint2.setColor(Color.parseColor("#22C55E"));
                    paint2.setStyle(Paint.Style.STROKE);
                    dpToPx5 = floatingBallService2.dpToPx(3.0f);
                    paint2.setStrokeWidth(dpToPx5);
                    paint2.setStrokeCap(Paint.Cap.ROUND);
                    dpToPx6 = FloatingBallService.this.dpToPx(10.0f);
                    Path path = new Path();
                    path.moveTo(width - dpToPx6, dpToPx2);
                    path.lineTo(width - (0.2f * dpToPx6), (0.7f * dpToPx6) + dpToPx2);
                    path.lineTo(width + dpToPx6, dpToPx2 - (dpToPx6 * 0.6f));
                    canvas.drawPath(path, paint2);
                    Paint paint3 = new Paint(1);
                    FloatingBallService floatingBallService3 = FloatingBallService.this;
                    paint3.setColor(-1);
                    dpToPx7 = floatingBallService3.dpToPx(13.0f);
                    paint3.setTextSize(dpToPx7);
                    paint3.setTextAlign(Paint.Align.CENTER);
                    AppFont appFont = AppFont.INSTANCE;
                    Context applicationContext = floatingBallService3.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    Typeface viewTypeface$default = AppFont.viewTypeface$default(appFont, applicationContext, false, 2, null);
                    if (viewTypeface$default == null) {
                        viewTypeface$default = Typeface.DEFAULT_BOLD;
                    }
                    paint3.setTypeface(viewTypeface$default);
                    dpToPx8 = floatingBallService3.dpToPx(4.0f);
                    dpToPx9 = floatingBallService3.dpToPx(1.0f);
                    paint3.setShadowLayer(dpToPx8, 0.0f, dpToPx9, Color.argb(120, 0, 0, 0));
                    float f2 = dpToPx2 + dpToPx;
                    dpToPx10 = FloatingBallService.this.dpToPx(22.0f);
                    canvas.drawText(title, width, f2 + dpToPx10, paint3);
                }
            };
            r1.setScaleX(0.0f);
            r1.setScaleY(0.0f);
            r1.setAlpha(0.0f);
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.addView((View) r1, layoutParams);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(400L);
            ofFloat.setInterpolator(new OvershootInterpolator(2.0f));
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda37
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    FloatingBallService.showInjectSuccessAnimation$lambda$64$lambda$63(FloatingBallService$showInjectSuccessAnimation$view$1.this, valueAnimator);
                }
            });
            ofFloat.start();
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    FloatingBallService.showInjectSuccessAnimation$lambda$67(FloatingBallService$showInjectSuccessAnimation$view$1.this, this);
                }
            }, 1500L);
            Logger.INSTANCE.i("注入成功动画已显示");
        } catch (Exception e) {
            Logger.INSTANCE.e("显示注入成功动画失败", e);
        }
    }

    static final void showInjectSuccessAnimation$lambda$64$lambda$63(android.view.View floatingBallService$showInjectSuccessAnimation$view$1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        floatingBallService$showInjectSuccessAnimation$view$1.setScaleX(floatValue);
        floatingBallService$showInjectSuccessAnimation$view$1.setScaleY(floatValue);
        floatingBallService$showInjectSuccessAnimation$view$1.setAlpha(floatValue);
    }

    static final void showInjectSuccessAnimation$lambda$67(final android.view.View floatingBallService$showInjectSuccessAnimation$view$1, final FloatingBallService floatingBallService) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new AccelerateInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.icq.wd.service.FloatingBallService$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FloatingBallService.showInjectSuccessAnimation$lambda$67$lambda$66$lambda$65(FloatingBallService$showInjectSuccessAnimation$view$1.this, valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.icq.wd.service.FloatingBallService$showInjectSuccessAnimation$2$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                WindowManager windowManager;
                Intrinsics.checkNotNullParameter(animation, "animation");
                try {
                    windowManager = FloatingBallService.this.windowManager;
                    if (windowManager != null) {
                        windowManager.removeView(floatingBallService$showInjectSuccessAnimation$view$1);
                    }
                } catch (Exception unused) {
                }
            }
        });
        ofFloat.start();
    }

    static final void showInjectSuccessAnimation$lambda$67$lambda$66$lambda$65(android.view.View floatingBallService$showInjectSuccessAnimation$view$1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        floatingBallService$showInjectSuccessAnimation$view$1.setScaleX(floatValue);
        floatingBallService$showInjectSuccessAnimation$view$1.setScaleY(floatValue);
        floatingBallService$showInjectSuccessAnimation$view$1.setAlpha(floatValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTextOverlay() {
        if (!isTextOverlayEnabled()) {
            removeTextOverlay();
            return;
        }
        Pair<String, Boolean> currentModeInfo = getCurrentModeInfo();
        String component1 = currentModeInfo.component1();
        boolean booleanValue = currentModeInfo.component2().booleanValue();
        String appVersion = getAppVersion();
        String string = getSharedPreferences("quanjianq_autopak", 0).getString("overlay_text", "");
        String str = string != null ? string : "";
        TextOverlayView textOverlayView = this.textOverlay;
        if (textOverlayView != null) {
            textOverlayView.setAppVersion(appVersion);
            textOverlayView.setModeName(component1);
            textOverlayView.setDangerMode(booleanValue);
            textOverlayView.setInjectState(this.injectState);
            textOverlayView.setFirewallRunning(FirewallService.INSTANCE.isRunning());
            textOverlayView.setServerText(str);
            textOverlayView.requestLayout();
            return;
        }
        showTextOverlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float dpToPx(float dp) {
        return dp * getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(2:9|(3:11|12|13)(2:31|32))(11:33|34|35|36|(1:38)(1:100)|39|(4:44|(4:46|(1:51)|91|92)(1:93)|52|(2:54|55)(13:56|57|58|59|60|61|62|63|64|65|66|67|(1:69)(1:70)))|94|(1:96)(1:99)|97|98)|14|(1:16)(2:20|(1:22)(2:23|(2:25|(1:27)(1:28))(2:29|30)))|17|18))|108|6|7|(0)(0)|14|(0)(0)|17|18) */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0346, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0347, code lost:
    
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0082, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0083, code lost:
    
        r6 = com.icq.wd.service.FloatingBallService.TAG;
        r7 = "inject_progress_active";
        r3 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0264 A[Catch: Exception -> 0x0346, TryCatch #4 {Exception -> 0x0346, blocks: (B:14:0x025e, B:16:0x0264, B:20:0x0287, B:22:0x028b, B:23:0x02e7, B:25:0x02eb, B:27:0x030d, B:28:0x032c, B:29:0x0340, B:30:0x0345, B:67:0x0256, B:94:0x0352, B:97:0x0363), top: B:7:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0287 A[Catch: Exception -> 0x0346, TryCatch #4 {Exception -> 0x0346, blocks: (B:14:0x025e, B:16:0x0264, B:20:0x0287, B:22:0x028b, B:23:0x02e7, B:25:0x02eb, B:27:0x030d, B:28:0x032c, B:29:0x0340, B:30:0x0345, B:67:0x0256, B:94:0x0352, B:97:0x0363), top: B:7:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0055  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doInject(java.lang.String r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instructions count: 1015
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    static final Unit doInject$lambda$70(FloatingBallService floatingBallService, SharedPreferences sharedPreferences, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Logger.INSTANCE.i("[进度] " + msg);
        floatingBallService.showToast(msg);
        sharedPreferences.edit().putInt("inject_progress_current", 1).apply();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryInjectOrRequestPermission(String type) {
        try {
            AuthMode saved = AuthMode.INSTANCE.getSaved(this);
            Logger.INSTANCE.i("tryInject (auth=" + saved.getDisplayName() + ", type=" + type + ")");
            if (saved == AuthMode.SHIZUKU) {
                if (ShizukuHelper.INSTANCE.isAvailable() && ShizukuHelper.INSTANCE.isPermissionGranted()) {
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FloatingBallService$tryInjectOrRequestPermission$1(this, type, null), 3, null);
                    return;
                }
                if (ShizukuHelper.INSTANCE.isAvailable()) {
                    this.pendingInjectFile = type;
                    Logger.INSTANCE.i("Shizuku 已安装但未授权，请求授权");
                    showToast("请在 Shizuku 中授权");
                    recordInjectFailure("注入未执行：请在 Shizuku 中授权");
                    ShizukuHelper.INSTANCE.requestPermission(REQ_SHIZUKU);
                    return;
                }
                Logger.INSTANCE.e("Shizuku 不可用");
                showToast("Shizuku 未就绪，请在设置中切换授权方式");
                recordInjectFailure("注入未执行：Shizuku 未就绪");
                return;
            }
            Logger.INSTANCE.i("非 Shizuku 模式，直接执行注入");
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FloatingBallService$tryInjectOrRequestPermission$2(this, type, null), 3, null);
        } catch (Exception e) {
            Logger.INSTANCE.e("tryInjectOrRequestPermission异常: " + e.getMessage());
            showToast("操作异常: " + e.getMessage());
            recordInjectFailure("操作异常: " + e.getMessage());
        }
    }

    static /* synthetic */ void tryInjectScheme$default(FloatingBallService floatingBallService, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        floatingBallService.tryInjectScheme(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryInjectScheme(String schemeId, String subLabel) {
        try {
            AuthMode saved = AuthMode.INSTANCE.getSaved(this);
            Logger.INSTANCE.i("tryInjectScheme (auth=" + saved.getDisplayName() + ", scheme=" + schemeId + ", sub=" + subLabel + ")");
            if (saved == AuthMode.SHIZUKU) {
                if (ShizukuHelper.INSTANCE.isAvailable() && ShizukuHelper.INSTANCE.isPermissionGranted()) {
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FloatingBallService$tryInjectScheme$1(this, schemeId, subLabel, null), 3, null);
                    return;
                }
                if (ShizukuHelper.INSTANCE.isAvailable()) {
                    this.pendingInjectSchemeId = schemeId;
                    this.pendingInjectSubLabel = subLabel;
                    Logger.INSTANCE.i("Shizuku 已安装但未授权，请求授权");
                    showToast("请在 Shizuku 中授权");
                    recordInjectFailure("注入未执行：请在 Shizuku 中授权");
                    ShizukuHelper.INSTANCE.requestPermission(REQ_SHIZUKU);
                    return;
                }
                Logger.INSTANCE.e("Shizuku 不可用");
                showToast("Shizuku 未就绪，请在设置中切换授权方式");
                recordInjectFailure("注入未执行：Shizuku 未就绪");
                return;
            }
            Logger.INSTANCE.i("非 Shizuku 模式，直接执行注入");
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FloatingBallService$tryInjectScheme$2(this, schemeId, subLabel, null), 3, null);
        } catch (Exception e) {
            Logger.INSTANCE.e("tryInjectScheme异常: " + e.getMessage());
            showToast("操作异常: " + e.getMessage());
            recordInjectFailure("操作异常: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object deleteHookPakFile(Continuation<? super Unit> continuation) {
        List<String> split$default;
        AuthMode saved = AuthMode.INSTANCE.getSaved(this);
        List listOf = CollectionsKt.listOf((Object[]) new String[]{"/storage/emulated/0/Android/data/com.tencent.tmgp.pubgmhd/files/UE4Game/ShadowTrackerExtra/ShadowTrackerExtra/Saved/Paks/", "/storage/emulated/999/Android/data/com.tencent.tmgp.pubgmhd/files/UE4Game/ShadowTrackerExtra/ShadowTrackerExtra/Saved/Paks/"});
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            String string = getSharedPreferences("quanjianq_autopak", 0).getString("injected_pak_names", "");
            if (string != null && (split$default = StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null)) != null) {
                for (String str : split$default) {
                    if (!StringsKt.isBlank(str)) {
                        linkedHashSet.add(StringsKt.trim((CharSequence) str).toString());
                    }
                }
            }
        } catch (Exception unused) {
        }
        Logger.INSTANCE.i("hook过检: 待删注入文件=" + linkedHashSet);
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new FloatingBallService$deleteHookPakFile$4(this, "com.tencent.tmgp.pubgmhd", saved, listOf, linkedHashSet, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x01d4: MOVE (r25 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:315:0x01d2 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x01d6: MOVE (r24 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:315:0x01d2 */
    public final java.lang.Object doInjectScheme(java.lang.String r34, java.lang.String r35, kotlin.coroutines.Continuation<? super kotlin.Unit> r36) {
        /*
            Method dump skipped, instructions count: 2210
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    static /* synthetic */ Object doInjectScheme$default(FloatingBallService floatingBallService, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return floatingBallService.doInjectScheme(str, str2, continuation);
    }

    static final Unit doInjectScheme$lambda$73(SharedPreferences sharedPreferences, int i, Ref.IntRef intRef, FloatingBallService floatingBallService, String str, String str2, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Logger.INSTANCE.i("[进度] " + msg);
        sharedPreferences.edit().putInt("inject_progress_current", RangesKt.coerceAtMost(sharedPreferences.getInt("inject_progress_current", 0) + 1, i)).apply();
        intRef.element++;
        int coerceAtMost = (StringsKt.startsWith$default(msg, "✅", false, 2, (Object) null) || StringsKt.startsWith$default(msg, "❌", false, 2, (Object) null)) ? 100 : RangesKt.coerceAtMost((intRef.element * 7) + 60, 99);
        FloatingPanelView floatingPanelView = floatingBallService.panelRoot;
        if (floatingPanelView != null) {
            floatingPanelView.updateDownloadProgress(str, str2, coerceAtMost, msg);
        }
        return Unit.INSTANCE;
    }

    @Override // android.app.Service
    public void onDestroy() {
        isRunning = false;
        Logger.INSTANCE.i("===== 悬浮球服务销毁 =====");
        VolumeKeyMonitor.INSTANCE.stop();
        getSharedPreferences("quanjianq_autopak", 0).unregisterOnSharedPreferenceChangeListener(this.prefsChangeListener);
        Shizuku.removeRequestPermissionResultListener(this.permissionListener);
        try {
            unregisterReceiver(this.toggleBallReceiver);
        } catch (Exception unused) {
        }
        try {
            unregisterReceiver(this.vpnResultReceiver);
        } catch (Exception unused2) {
        }
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        removeFloatingBall();
        removeTextOverlay();
        removeRangeCircle();
        removeAimCircle();
        removeDynamicIsland();
        Job job = this.statsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.statsJob = null;
        stopFpsMonitor();
        lastFps = 0;
        lastGpu = -1;
        if (this.isPanelShowing) {
            FloatingPanelView floatingPanelView = this.panelRoot;
            if (floatingPanelView != null) {
                try {
                    WindowManager windowManager = this.windowManager;
                    if (windowManager != null) {
                        windowManager.removeView(floatingPanelView);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Exception unused3) {
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            this.panelRoot = null;
            this.panelParams = null;
            this.isPanelShowing = false;
        }
        super.onDestroy();
    }
}
