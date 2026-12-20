package com.icq.wd.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.icq.wd.data.ModelsKt;
import com.icq.wd.data.SchemeItem;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: FloatingPanelView.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010¡\u0001\u001a\u00020\b2\u0007\u0010¢\u0001\u001a\u00020\u0015J+\u0010§\u0001\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u0007\u0010¨\u0001\u001a\u00020(2\u0007\u0010©\u0001\u001a\u00020\u0015J\u0018\u0010®\u0001\u001a\u00020\b2\u0007\u0010¢\u0001\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015J\t\u0010³\u0001\u001a\u00020\bH\u0002J\t\u0010´\u0001\u001a\u00020\bH\u0014J\t\u0010µ\u0001\u001a\u00020\bH\u0014J\u0013\u0010¼\u0001\u001a\u0002012\b\u0010½\u0001\u001a\u00030¾\u0001H\u0016J#\u0010¿\u0001\u001a\u00020\b2\b\u0010À\u0001\u001a\u00030Á\u00012\b\u0010Â\u0001\u001a\u00030Á\u0001H\u0000¢\u0006\u0003\bÃ\u0001J\u000f\u0010Ä\u0001\u001a\u00020\bH\u0000¢\u0006\u0003\bÅ\u0001R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fRN\u0010\u0013\u001a6\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\b\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\fRL\u0010!\u001a4\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\b\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dRA\u0010&\u001a\u001f\u0012\u0013\u0012\u00110(¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\b\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R7\u00100\u001a\u001f\u0012\u0013\u0012\u001101¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010-\"\u0004\b4\u0010/R\"\u00105\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\n\"\u0004\b7\u0010\fR7\u00108\u001a\u001f\u0012\u0013\u0012\u001101¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010-\"\u0004\b:\u0010/R7\u0010;\u001a\u001f\u0012\u0013\u0012\u00110(¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010-\"\u0004\b>\u0010/RL\u0010?\u001a4\u0012\u0013\u0012\u00110(¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(@\u0012\u0013\u0012\u00110(¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(A\u0012\u0004\u0012\u00020\b\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001b\"\u0004\bC\u0010\u001dR7\u0010D\u001a\u001f\u0012\u0013\u0012\u00110(¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(E\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010-\"\u0004\bG\u0010/R7\u0010H\u001a\u001f\u0012\u0013\u0012\u00110(¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(I\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010-\"\u0004\bK\u0010/R7\u0010L\u001a\u001f\u0012\u0013\u0012\u001101¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010-\"\u0004\bN\u0010/R7\u0010O\u001a\u001f\u0012\u0013\u0012\u001101¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010-\"\u0004\bQ\u0010/R7\u0010R\u001a\u001f\u0012\u0013\u0012\u001101¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010-\"\u0004\bT\u0010/R7\u0010U\u001a\u001f\u0012\u0013\u0012\u001101¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010-\"\u0004\bW\u0010/R7\u0010X\u001a\u001f\u0012\u0013\u0012\u001101¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010-\"\u0004\bZ\u0010/R7\u0010[\u001a\u001f\u0012\u0013\u0012\u001101¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010-\"\u0004\b]\u0010/R7\u0010^\u001a\u001f\u0012\u0013\u0012\u001101¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010-\"\u0004\b`\u0010/R7\u0010a\u001a\u001f\u0012\u0013\u0012\u001101¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\b\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010-\"\u0004\bc\u0010/R\u0014\u0010d\u001a\b\u0012\u0004\u0012\u0002010eX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010g\u001a\u0002012\u0006\u0010f\u001a\u0002018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0014\u0010l\u001a\b\u0012\u0004\u0012\u0002010eX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010m\u001a\u0002012\u0006\u0010f\u001a\u0002018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bn\u0010i\"\u0004\bo\u0010kR\u0014\u0010p\u001a\b\u0012\u0004\u0012\u0002010eX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010q\u001a\u0002012\u0006\u0010f\u001a\u0002018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010i\"\u0004\bs\u0010kR\u0014\u0010t\u001a\b\u0012\u0004\u0012\u0002010eX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010u\u001a\u0002012\u0006\u0010f\u001a\u0002018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bv\u0010i\"\u0004\bw\u0010kR\u0014\u0010x\u001a\b\u0012\u0004\u0012\u0002010eX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010y\u001a\u0002012\u0006\u0010f\u001a\u0002018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010i\"\u0004\b{\u0010kR\u0014\u0010|\u001a\b\u0012\u0004\u0012\u0002010eX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010}\u001a\u0002012\u0006\u0010f\u001a\u0002018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b~\u0010i\"\u0004\b\u007f\u0010kR\u0015\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u0002010eX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0081\u0001\u001a\u0002012\u0006\u0010f\u001a\u0002018F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0082\u0001\u0010i\"\u0005\b\u0083\u0001\u0010kR\u0015\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u0002010eX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0085\u0001\u001a\u0002012\u0006\u0010f\u001a\u0002018F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0086\u0001\u0010i\"\u0005\b\u0087\u0001\u0010kR\u0015\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u0002010eX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0089\u0001\u001a\u0002012\u0006\u0010f\u001a\u0002018F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008a\u0001\u0010i\"\u0005\b\u008b\u0001\u0010kR\u0015\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u0002010eX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u008d\u0001\u001a\u0002012\u0006\u0010f\u001a\u0002018F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008e\u0001\u0010i\"\u0005\b\u008f\u0001\u0010kR\u0015\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020(0eX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0091\u0001\u001a\u00020(2\u0006\u0010f\u001a\u00020(8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0015\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020(0eX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0097\u0001\u001a\u00020(2\u0006\u0010f\u001a\u00020(8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0098\u0001\u0010\u0093\u0001\"\u0006\b\u0099\u0001\u0010\u0095\u0001R\u0015\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020(0eX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u009b\u0001\u001a\u00020(2\u0006\u0010f\u001a\u00020(8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009c\u0001\u0010\u0093\u0001\"\u0006\b\u009d\u0001\u0010\u0095\u0001R\u001f\u0010\u009e\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150eX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u009f\u0001\u0010 \u0001R+\u0010£\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0005\u0012\u00030¥\u00010¤\u00010eX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¦\u0001\u0010 \u0001R\u001f\u0010ª\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150eX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b«\u0001\u0010 \u0001R\u001d\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150eX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u00ad\u0001\u0010 \u0001R\u0010\u0010¯\u0001\u001a\u00030°\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010±\u0001\u001a\u00030²\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010¶\u0001\u001a\u000201X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b·\u0001\u0010i\"\u0005\b¸\u0001\u0010kR%\u0010¹\u0001\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bº\u0001\u0010\n\"\u0005\b»\u0001\u0010\f¨\u0006Æ\u0001"}, d2 = {"Lcom/icq/wd/service/FloatingPanelView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onClose", "Lkotlin/Function0;", "", "getOnClose", "()Lkotlin/jvm/functions/Function0;", "setOnClose", "(Lkotlin/jvm/functions/Function0;)V", "onInjectYuanban", "getOnInjectYuanban", "setOnInjectYuanban", "onInjectGongneng", "getOnInjectGongneng", "setOnInjectGongneng", "onInjectScheme", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "schemeId", "subLabel", "getOnInjectScheme", "()Lkotlin/jvm/functions/Function2;", "setOnInjectScheme", "(Lkotlin/jvm/functions/Function2;)V", "onHookCheck", "getOnHookCheck", "setOnHookCheck", "onModeSelected", "modeId", "modeName", "getOnModeSelected", "setOnModeSelected", "onPageHeightChange", "Lkotlin/Function1;", "", "pageHeightDp", "getOnPageHeightChange$annotations", "()V", "getOnPageHeightChange", "()Lkotlin/jvm/functions/Function1;", "setOnPageHeightChange", "(Lkotlin/jvm/functions/Function1;)V", "onFirewallToggle", "", FloatingBallService.EXTRA_ENABLED, "getOnFirewallToggle", "setOnFirewallToggle", "onShowRange", "getOnShowRange", "setOnShowRange", "onAimCircleToggle", "getOnAimCircleToggle", "setOnAimCircleToggle", "onAimCircleSizeChange", "radiusDp", "getOnAimCircleSizeChange", "setOnAimCircleSizeChange", "onAimCirclePositionChange", "dx", "dy", "getOnAimCirclePositionChange", "setOnAimCirclePositionChange", "onAimCircleColorChange", TtmlNode.ATTR_TTS_COLOR, "getOnAimCircleColorChange", "setOnAimCircleColorChange", "onAimCircleStrokeWidthChange", "strokeWidthDp", "getOnAimCircleStrokeWidthChange", "setOnAimCircleStrokeWidthChange", "onFengbaoToggle", "getOnFengbaoToggle", "setOnFengbaoToggle", "onPerformanceToggle", "getOnPerformanceToggle", "setOnPerformanceToggle", "onHackToggle", "getOnHackToggle", "setOnHackToggle", "onHookToggle", "getOnHookToggle", "setOnHookToggle", "onVolumeKeyToggle", "getOnVolumeKeyToggle", "setOnVolumeKeyToggle", "onDynamicIslandToggle", "getOnDynamicIslandToggle", "setOnDynamicIslandToggle", "onFpsToggle", "getOnFpsToggle", "setOnFpsToggle", "onGpuToggle", "getOnGpuToggle", "setOnGpuToggle", "_dynamicIslandOn", "Landroidx/compose/runtime/MutableState;", "value", "dynamicIslandOn", "getDynamicIslandOn", "()Z", "setDynamicIslandOn", "(Z)V", "_fpsOn", "fpsOn", "getFpsOn", "setFpsOn", "_gpuOn", "gpuOn", "getGpuOn", "setGpuOn", "_firewallRunning", "firewallRunning", "getFirewallRunning", "setFirewallRunning", "_fengbaoRunning", "fengbaoRunning", "getFengbaoRunning", "setFengbaoRunning", "_performanceRunning", "performanceRunning", "getPerformanceRunning", "setPerformanceRunning", "_hackRunning", "hackRunning", "getHackRunning", "setHackRunning", "_hookRunning", "hookRunning", "getHookRunning", "setHookRunning", "_volumeKeyRunning", "volumeKeyRunning", "getVolumeKeyRunning", "setVolumeKeyRunning", "_aimCircleEnabled", "aimCircleEnabled", "getAimCircleEnabled", "setAimCircleEnabled", "_aimCircleRadius", "aimCircleRadius", "getAimCircleRadius", "()I", "setAimCircleRadius", "(I)V", "_aimCircleStrokeWidth", "aimCircleStrokeWidth", "getAimCircleStrokeWidth", "setAimCircleStrokeWidth", "_aimCircleColor", "aimCircleColor", "getAimCircleColor", "setAimCircleColor", "defaultSchemeId", "getDefaultSchemeId$app", "()Landroidx/compose/runtime/MutableState;", "setDefaultScheme", TtmlNode.ATTR_ID, "downloadProgress", "", "Lcom/icq/wd/service/DownloadProgress;", "getDownloadProgress$app", "updateDownloadProgress", "pct", "text", "selectedModeId", "getSelectedModeId$app", "selectedModeName", "getSelectedModeName$app", "selectMode", "lifecycleOwner", "Lcom/icq/wd/service/OverlayLifecycleOwner;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "applyTreeOwners", "onAttachedToWindow", "onDetachedFromWindow", "typing", "getTyping", "setTyping", "onOutsideWhileTyping", "getOnOutsideWhileTyping", "setOnOutsideWhileTyping", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "offsetWindow", "dxPx", "", "dyPx", "offsetWindow$app", "persistWindowPos", "persistWindowPos$app", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FloatingPanelView extends FrameLayout {
    public static final int $stable = 8;
    private final MutableState<Integer> _aimCircleColor;
    private final MutableState<Boolean> _aimCircleEnabled;
    private final MutableState<Integer> _aimCircleRadius;
    private final MutableState<Integer> _aimCircleStrokeWidth;
    private final MutableState<Boolean> _dynamicIslandOn;
    private final MutableState<Boolean> _fengbaoRunning;
    private final MutableState<Boolean> _firewallRunning;
    private final MutableState<Boolean> _fpsOn;
    private final MutableState<Boolean> _gpuOn;
    private final MutableState<Boolean> _hackRunning;
    private final MutableState<Boolean> _hookRunning;
    private final MutableState<Boolean> _performanceRunning;
    private final MutableState<Boolean> _volumeKeyRunning;
    private final ComposeView composeView;
    private final MutableState<String> defaultSchemeId;
    private final MutableState<Map<String, DownloadProgress>> downloadProgress;
    private OverlayLifecycleOwner lifecycleOwner;
    private Function1<? super Integer, Unit> onAimCircleColorChange;
    private Function2<? super Integer, ? super Integer, Unit> onAimCirclePositionChange;
    private Function1<? super Integer, Unit> onAimCircleSizeChange;
    private Function1<? super Integer, Unit> onAimCircleStrokeWidthChange;
    private Function1<? super Boolean, Unit> onAimCircleToggle;
    private Function0<Unit> onClose;
    private Function1<? super Boolean, Unit> onDynamicIslandToggle;
    private Function1<? super Boolean, Unit> onFengbaoToggle;
    private Function1<? super Boolean, Unit> onFirewallToggle;
    private Function1<? super Boolean, Unit> onFpsToggle;
    private Function1<? super Boolean, Unit> onGpuToggle;
    private Function1<? super Boolean, Unit> onHackToggle;
    private Function0<Unit> onHookCheck;
    private Function1<? super Boolean, Unit> onHookToggle;
    private Function0<Unit> onInjectGongneng;
    private Function2<? super String, ? super String, Unit> onInjectScheme;
    private Function0<Unit> onInjectYuanban;
    private Function2<? super String, ? super String, Unit> onModeSelected;
    private volatile Function0<Unit> onOutsideWhileTyping;
    private Function1<? super Integer, Unit> onPageHeightChange;
    private Function1<? super Boolean, Unit> onPerformanceToggle;
    private Function0<Unit> onShowRange;
    private Function1<? super Boolean, Unit> onVolumeKeyToggle;
    private final MutableState<String> selectedModeId;
    private final MutableState<String> selectedModeName;
    private volatile boolean typing;

    @Deprecated(message = "新面板自适应高度，此回调保留兼容")
    public static /* synthetic */ void getOnPageHeightChange$annotations() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingPanelView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._dynamicIslandOn = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._fpsOn = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._gpuOn = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._firewallRunning = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._fengbaoRunning = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._performanceRunning = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._hackRunning = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._hookRunning = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._volumeKeyRunning = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._aimCircleEnabled = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._aimCircleRadius = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(100, null, 2, null);
        this._aimCircleStrokeWidth = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(2, null, 2, null);
        this._aimCircleColor = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(-3561396, null, 2, null);
        MutableState<String> mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.defaultSchemeId = mutableStateOf$default;
        this.downloadProgress = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
        MutableState<String> mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.selectedModeId = mutableStateOf$default2;
        MutableState<String> mutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("未选择", null, 2, null);
        this.selectedModeName = mutableStateOf$default3;
        OverlayLifecycleOwner overlayLifecycleOwner = new OverlayLifecycleOwner();
        overlayLifecycleOwner.create();
        this.lifecycleOwner = overlayLifecycleOwner;
        SharedPreferences sharedPreferences = context.getSharedPreferences("quanjianq_autopak", 0);
        mutableStateOf$default2.setValue(sharedPreferences.getString("selected_mode", null));
        String string = sharedPreferences.getString("selected_mode_name", null);
        mutableStateOf$default3.setValue(string != null ? string : "未选择");
        mutableStateOf$default.setValue(sharedPreferences.getString("default_scheme", null));
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        this.composeView = composeView;
        applyTreeOwners();
        composeView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-822059737, true, new Function2() { // from class: com.icq.wd.service.FloatingPanelView$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FloatingPanelView._init_$lambda$6(FloatingPanelView.this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        addView(composeView);
    }

    public final Function0<Unit> getOnClose() {
        return this.onClose;
    }

    public final void setOnClose(Function0<Unit> function0) {
        this.onClose = function0;
    }

    public final Function0<Unit> getOnInjectYuanban() {
        return this.onInjectYuanban;
    }

    public final void setOnInjectYuanban(Function0<Unit> function0) {
        this.onInjectYuanban = function0;
    }

    public final Function0<Unit> getOnInjectGongneng() {
        return this.onInjectGongneng;
    }

    public final void setOnInjectGongneng(Function0<Unit> function0) {
        this.onInjectGongneng = function0;
    }

    public final Function2<String, String, Unit> getOnInjectScheme() {
        return this.onInjectScheme;
    }

    public final void setOnInjectScheme(Function2<? super String, ? super String, Unit> function2) {
        this.onInjectScheme = function2;
    }

    public final Function0<Unit> getOnHookCheck() {
        return this.onHookCheck;
    }

    public final void setOnHookCheck(Function0<Unit> function0) {
        this.onHookCheck = function0;
    }

    public final Function2<String, String, Unit> getOnModeSelected() {
        return this.onModeSelected;
    }

    public final void setOnModeSelected(Function2<? super String, ? super String, Unit> function2) {
        this.onModeSelected = function2;
    }

    public final Function1<? super Integer, Unit> getOnPageHeightChange() {
        return this.onPageHeightChange;
    }

    public final void setOnPageHeightChange(Function1<? super Integer, Unit> function1) {
        this.onPageHeightChange = function1;
    }

    public final Function1<? super Boolean, Unit> getOnFirewallToggle() {
        return this.onFirewallToggle;
    }

    public final void setOnFirewallToggle(Function1<? super Boolean, Unit> function1) {
        this.onFirewallToggle = function1;
    }

    public final Function0<Unit> getOnShowRange() {
        return this.onShowRange;
    }

    public final void setOnShowRange(Function0<Unit> function0) {
        this.onShowRange = function0;
    }

    public final Function1<? super Boolean, Unit> getOnAimCircleToggle() {
        return this.onAimCircleToggle;
    }

    public final void setOnAimCircleToggle(Function1<? super Boolean, Unit> function1) {
        this.onAimCircleToggle = function1;
    }

    public final Function1<? super Integer, Unit> getOnAimCircleSizeChange() {
        return this.onAimCircleSizeChange;
    }

    public final void setOnAimCircleSizeChange(Function1<? super Integer, Unit> function1) {
        this.onAimCircleSizeChange = function1;
    }

    public final Function2<Integer, Integer, Unit> getOnAimCirclePositionChange() {
        return this.onAimCirclePositionChange;
    }

    public final void setOnAimCirclePositionChange(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.onAimCirclePositionChange = function2;
    }

    public final Function1<? super Integer, Unit> getOnAimCircleColorChange() {
        return this.onAimCircleColorChange;
    }

    public final void setOnAimCircleColorChange(Function1<? super Integer, Unit> function1) {
        this.onAimCircleColorChange = function1;
    }

    public final Function1<? super Integer, Unit> getOnAimCircleStrokeWidthChange() {
        return this.onAimCircleStrokeWidthChange;
    }

    public final void setOnAimCircleStrokeWidthChange(Function1<? super Integer, Unit> function1) {
        this.onAimCircleStrokeWidthChange = function1;
    }

    public final Function1<? super Boolean, Unit> getOnFengbaoToggle() {
        return this.onFengbaoToggle;
    }

    public final void setOnFengbaoToggle(Function1<? super Boolean, Unit> function1) {
        this.onFengbaoToggle = function1;
    }

    public final Function1<? super Boolean, Unit> getOnPerformanceToggle() {
        return this.onPerformanceToggle;
    }

    public final void setOnPerformanceToggle(Function1<? super Boolean, Unit> function1) {
        this.onPerformanceToggle = function1;
    }

    public final Function1<? super Boolean, Unit> getOnHackToggle() {
        return this.onHackToggle;
    }

    public final void setOnHackToggle(Function1<? super Boolean, Unit> function1) {
        this.onHackToggle = function1;
    }

    public final Function1<? super Boolean, Unit> getOnHookToggle() {
        return this.onHookToggle;
    }

    public final void setOnHookToggle(Function1<? super Boolean, Unit> function1) {
        this.onHookToggle = function1;
    }

    public final Function1<? super Boolean, Unit> getOnVolumeKeyToggle() {
        return this.onVolumeKeyToggle;
    }

    public final void setOnVolumeKeyToggle(Function1<? super Boolean, Unit> function1) {
        this.onVolumeKeyToggle = function1;
    }

    public final Function1<? super Boolean, Unit> getOnDynamicIslandToggle() {
        return this.onDynamicIslandToggle;
    }

    public final void setOnDynamicIslandToggle(Function1<? super Boolean, Unit> function1) {
        this.onDynamicIslandToggle = function1;
    }

    public final Function1<? super Boolean, Unit> getOnFpsToggle() {
        return this.onFpsToggle;
    }

    public final void setOnFpsToggle(Function1<? super Boolean, Unit> function1) {
        this.onFpsToggle = function1;
    }

    public final Function1<? super Boolean, Unit> getOnGpuToggle() {
        return this.onGpuToggle;
    }

    public final void setOnGpuToggle(Function1<? super Boolean, Unit> function1) {
        this.onGpuToggle = function1;
    }

    public final boolean getDynamicIslandOn() {
        return this._dynamicIslandOn.getValue().booleanValue();
    }

    public final void setDynamicIslandOn(boolean z) {
        this._dynamicIslandOn.setValue(Boolean.valueOf(z));
    }

    public final boolean getFpsOn() {
        return this._fpsOn.getValue().booleanValue();
    }

    public final void setFpsOn(boolean z) {
        this._fpsOn.setValue(Boolean.valueOf(z));
    }

    public final boolean getGpuOn() {
        return this._gpuOn.getValue().booleanValue();
    }

    public final void setGpuOn(boolean z) {
        this._gpuOn.setValue(Boolean.valueOf(z));
    }

    public final boolean getFirewallRunning() {
        return this._firewallRunning.getValue().booleanValue();
    }

    public final void setFirewallRunning(boolean z) {
        this._firewallRunning.setValue(Boolean.valueOf(z));
    }

    public final boolean getFengbaoRunning() {
        return this._fengbaoRunning.getValue().booleanValue();
    }

    public final void setFengbaoRunning(boolean z) {
        this._fengbaoRunning.setValue(Boolean.valueOf(z));
    }

    public final boolean getPerformanceRunning() {
        return this._performanceRunning.getValue().booleanValue();
    }

    public final void setPerformanceRunning(boolean z) {
        this._performanceRunning.setValue(Boolean.valueOf(z));
    }

    public final boolean getHackRunning() {
        return this._hackRunning.getValue().booleanValue();
    }

    public final void setHackRunning(boolean z) {
        this._hackRunning.setValue(Boolean.valueOf(z));
    }

    public final boolean getHookRunning() {
        return this._hookRunning.getValue().booleanValue();
    }

    public final void setHookRunning(boolean z) {
        this._hookRunning.setValue(Boolean.valueOf(z));
    }

    public final boolean getVolumeKeyRunning() {
        return this._volumeKeyRunning.getValue().booleanValue();
    }

    public final void setVolumeKeyRunning(boolean z) {
        this._volumeKeyRunning.setValue(Boolean.valueOf(z));
    }

    public final boolean getAimCircleEnabled() {
        return this._aimCircleEnabled.getValue().booleanValue();
    }

    public final void setAimCircleEnabled(boolean z) {
        this._aimCircleEnabled.setValue(Boolean.valueOf(z));
    }

    public final int getAimCircleRadius() {
        return this._aimCircleRadius.getValue().intValue();
    }

    public final void setAimCircleRadius(int i) {
        this._aimCircleRadius.setValue(Integer.valueOf(i));
    }

    public final int getAimCircleStrokeWidth() {
        return this._aimCircleStrokeWidth.getValue().intValue();
    }

    public final void setAimCircleStrokeWidth(int i) {
        this._aimCircleStrokeWidth.setValue(Integer.valueOf(i));
    }

    public final int getAimCircleColor() {
        return this._aimCircleColor.getValue().intValue();
    }

    public final void setAimCircleColor(int i) {
        this._aimCircleColor.setValue(Integer.valueOf(i));
    }

    public final MutableState<String> getDefaultSchemeId$app() {
        return this.defaultSchemeId;
    }

    public final void setDefaultScheme(String id) {
        Object obj;
        String name;
        Intrinsics.checkNotNullParameter(id, "id");
        this.defaultSchemeId.setValue(id);
        getContext().getSharedPreferences("quanjianq_autopak", 0).edit().putString("default_scheme", id).apply();
        Iterator it = ModelsKt.getSchemeList().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (Intrinsics.areEqual(((SchemeItem) obj).getId(), id)) {
                    break;
                }
            }
        }
        SchemeItem schemeItem = (SchemeItem) obj;
        if (schemeItem != null && (name = schemeItem.getName()) != null) {
            id = name;
        }
        Toast.makeText(getContext(), "已设为默认方案：" + id, 0).show();
    }

    public final MutableState<Map<String, DownloadProgress>> getDownloadProgress$app() {
        return this.downloadProgress;
    }

    public final void updateDownloadProgress(final String schemeId, final String subLabel, final int pct, final String text) {
        Intrinsics.checkNotNullParameter(schemeId, "schemeId");
        Intrinsics.checkNotNullParameter(text, "text");
        post(new Runnable() { // from class: com.icq.wd.service.FloatingPanelView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                FloatingPanelView.updateDownloadProgress$lambda$4(schemeId, subLabel, this, pct, text);
            }
        });
    }

    static final void updateDownloadProgress$lambda$4(String str, String str2, final FloatingPanelView floatingPanelView, int i, String str3) {
        if (str2 == null) {
            str2 = "";
        }
        final String str4 = str + "|" + str2;
        Map<String, DownloadProgress> mutableMap = MapsKt.toMutableMap(floatingPanelView.downloadProgress.getValue());
        if (i >= 0 && i < 100) {
            String str5 = str3;
            if (StringsKt.isBlank(str5)) {
                str5 = i + "%";
            }
            mutableMap.put(str4, new DownloadProgress(i, str5, true, System.nanoTime()));
        } else {
            final long nanoTime = System.nanoTime();
            String str6 = str3;
            if (StringsKt.isBlank(str6)) {
                str6 = "完成";
            }
            mutableMap.put(str4, new DownloadProgress(100, str6, true, nanoTime));
            floatingPanelView.postDelayed(new Runnable() { // from class: com.icq.wd.service.FloatingPanelView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    FloatingPanelView.updateDownloadProgress$lambda$4$lambda$3(FloatingPanelView.this, str4, nanoTime);
                }
            }, 1600L);
        }
        floatingPanelView.downloadProgress.setValue(mutableMap);
    }

    static final void updateDownloadProgress$lambda$4$lambda$3(FloatingPanelView floatingPanelView, String str, long j) {
        DownloadProgress downloadProgress = floatingPanelView.downloadProgress.getValue().get(str);
        if (downloadProgress == null || downloadProgress.getToken() != j) {
            return;
        }
        MutableState<Map<String, DownloadProgress>> mutableState = floatingPanelView.downloadProgress;
        mutableState.setValue(MapsKt.minus(mutableState.getValue(), str));
    }

    public final MutableState<String> getSelectedModeId$app() {
        return this.selectedModeId;
    }

    public final MutableState<String> getSelectedModeName$app() {
        return this.selectedModeName;
    }

    public final void selectMode(String id, String name) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.selectedModeId.setValue(id);
        this.selectedModeName.setValue(name);
        Function2<? super String, ? super String, Unit> function2 = this.onModeSelected;
        if (function2 != null) {
            function2.invoke(id, name);
        }
    }

    static final Unit _init_$lambda$6(FloatingPanelView floatingPanelView, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C297@12801L33:FloatingPanelView.kt#fkiab5");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-822059737, i, -1, "com.icq.wd.service.FloatingPanelView.<anonymous> (FloatingPanelView.kt:297)");
            }
            FloatingPanelUiKt.PanelRoot(floatingPanelView, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final void applyTreeOwners() {
        FloatingPanelView floatingPanelView = this;
        ViewTreeLifecycleOwner.set(floatingPanelView, this.lifecycleOwner);
        ViewTreeSavedStateRegistryOwner.set(floatingPanelView, this.lifecycleOwner);
        ViewTreeViewModelStoreOwner.set(floatingPanelView, this.lifecycleOwner);
        ViewTreeLifecycleOwner.set(this.composeView, this.lifecycleOwner);
        ViewTreeSavedStateRegistryOwner.set(this.composeView, this.lifecycleOwner);
        ViewTreeViewModelStoreOwner.set(this.composeView, this.lifecycleOwner);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.lifecycleOwner.getIsDestroyed()) {
            OverlayLifecycleOwner overlayLifecycleOwner = new OverlayLifecycleOwner();
            overlayLifecycleOwner.create();
            this.lifecycleOwner = overlayLifecycleOwner;
            applyTreeOwners();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.lifecycleOwner.destroy();
        super.onDetachedFromWindow();
    }

    public final boolean getTyping() {
        return this.typing;
    }

    public final void setTyping(boolean z) {
        this.typing = z;
    }

    public final Function0<Unit> getOnOutsideWhileTyping() {
        return this.onOutsideWhileTyping;
    }

    public final void setOnOutsideWhileTyping(Function0<Unit> function0) {
        this.onOutsideWhileTyping = function0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 4) {
            if (this.typing) {
                try {
                    Function0<Unit> function0 = this.onOutsideWhileTyping;
                    if (function0 == null) {
                        return true;
                    }
                    function0.invoke();
                    Unit unit = Unit.INSTANCE;
                    return true;
                } catch (Exception unused) {
                    Unit unit2 = Unit.INSTANCE;
                    return true;
                }
            }
            Function0<Unit> function02 = this.onClose;
            if (function02 == null) {
                return true;
            }
            function02.invoke();
            return true;
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void offsetWindow$app(float dxPx, float dyPx) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float coerceAtLeast = RangesKt.coerceAtLeast((displayMetrics.widthPixels - getWidth()) / 2.0f, 0.0f);
        float coerceAtLeast2 = RangesKt.coerceAtLeast((displayMetrics.heightPixels - getHeight()) / 2.0f, 0.0f);
        int i = (int) coerceAtLeast;
        layoutParams2.x = RangesKt.coerceIn((int) (layoutParams2.x + dxPx), -i, i);
        int i2 = (int) (layoutParams2.y + dyPx);
        int i3 = (int) coerceAtLeast2;
        layoutParams2.y = RangesKt.coerceIn(i2, -i3, i3);
        try {
            Object systemService = getContext().getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).updateViewLayout(this, layoutParams2);
        } catch (Exception unused) {
        }
    }

    public final void persistWindowPos$app() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        getContext().getSharedPreferences("float_prefs", 0).edit().putInt("panel_x", layoutParams2.x).putInt("panel_y", layoutParams2.y).apply();
    }
}
