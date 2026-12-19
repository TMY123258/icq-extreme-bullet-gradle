package com.icq.wd.ui.screens;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.icq.wd.data.InjectionHistory;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.HomeScreenKt$HomeScreen$4$1$pollJob$1", f = "HomeScreen.kt", i = {0, 0, 0, 0}, l = {465}, m = "invokeSuspend", n = {"newRecords", "svcRunning", "todayStart", "weekStart"}, s = {"L$0", "Z$0", "J$0", "J$1"})
/* loaded from: classes3.dex */
final class HomeScreenKt$HomeScreen$4$1$pollJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $ballHidden$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableIntState $firewallBlocked$delegate;
    final /* synthetic */ MutableState<Boolean> $firewallRunning$delegate;
    final /* synthetic */ SharedPreferences $floatPrefs;
    final /* synthetic */ MutableState<Boolean> $fpsDisplayOn$delegate;
    final /* synthetic */ MutableState<List<Integer>> $fpsHistory$delegate;
    final /* synthetic */ MutableState<Boolean> $gpuDisplayOn$delegate;
    final /* synthetic */ MutableState<List<Integer>> $gpuHistory$delegate;
    final /* synthetic */ MutableState<List<InjectionHistory.Record>> $historyRecords$delegate;
    final /* synthetic */ MutableState<Integer> $injectCount$delegate;
    final /* synthetic */ MutableState<Boolean> $injectProgressActive$delegate;
    final /* synthetic */ MutableIntState $injectProgressCurrent$delegate;
    final /* synthetic */ MutableIntState $injectProgressTotal$delegate;
    final /* synthetic */ MutableState<Boolean> $isMusicPlaying$delegate;
    final /* synthetic */ MutableState<Boolean> $isServiceRunning$delegate;
    final /* synthetic */ MutableState<Boolean> $islandOn$delegate;
    final /* synthetic */ MutableState<String> $lastInjectedScheme$delegate;
    final /* synthetic */ MutableState<String> $logFilterLevel$delegate;
    final /* synthetic */ MutableState<List<String>> $logLines$delegate;
    final /* synthetic */ MutableIntState $perfFps$delegate;
    final /* synthetic */ MutableIntState $perfGpu$delegate;
    final /* synthetic */ SharedPreferences $prefs;
    final /* synthetic */ MutableIntState $statsToday$delegate;
    final /* synthetic */ MutableIntState $statsWeek$delegate;
    final /* synthetic */ MutableIntState $successRate$delegate;
    long J$0;
    long J$1;
    Object L$0;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeScreenKt$HomeScreen$4$1$pollJob$1(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, Context context, MutableState<Integer> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableIntState mutableIntState, MutableState<Boolean> mutableState6, MutableIntState mutableIntState2, MutableIntState mutableIntState3, MutableState<String> mutableState7, MutableState<List<String>> mutableState8, MutableState<Boolean> mutableState9, MutableIntState mutableIntState4, MutableIntState mutableIntState5, MutableState<List<Integer>> mutableState10, MutableState<List<Integer>> mutableState11, MutableState<Boolean> mutableState12, MutableState<Boolean> mutableState13, MutableState<Boolean> mutableState14, MutableState<List<InjectionHistory.Record>> mutableState15, MutableIntState mutableIntState6, MutableIntState mutableIntState7, MutableIntState mutableIntState8, Continuation<? super HomeScreenKt$HomeScreen$4$1$pollJob$1> continuation) {
        super(2, continuation);
        this.$prefs = sharedPreferences;
        this.$floatPrefs = sharedPreferences2;
        this.$context = context;
        this.$injectCount$delegate = mutableState;
        this.$lastInjectedScheme$delegate = mutableState2;
        this.$isServiceRunning$delegate = mutableState3;
        this.$ballHidden$delegate = mutableState4;
        this.$firewallRunning$delegate = mutableState5;
        this.$firewallBlocked$delegate = mutableIntState;
        this.$injectProgressActive$delegate = mutableState6;
        this.$injectProgressCurrent$delegate = mutableIntState2;
        this.$injectProgressTotal$delegate = mutableIntState3;
        this.$logFilterLevel$delegate = mutableState7;
        this.$logLines$delegate = mutableState8;
        this.$isMusicPlaying$delegate = mutableState9;
        this.$perfFps$delegate = mutableIntState4;
        this.$perfGpu$delegate = mutableIntState5;
        this.$fpsHistory$delegate = mutableState10;
        this.$gpuHistory$delegate = mutableState11;
        this.$islandOn$delegate = mutableState12;
        this.$fpsDisplayOn$delegate = mutableState13;
        this.$gpuDisplayOn$delegate = mutableState14;
        this.$historyRecords$delegate = mutableState15;
        this.$statsToday$delegate = mutableIntState6;
        this.$statsWeek$delegate = mutableIntState7;
        this.$successRate$delegate = mutableIntState8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeScreenKt$HomeScreen$4$1$pollJob$1(this.$prefs, this.$floatPrefs, this.$context, this.$injectCount$delegate, this.$lastInjectedScheme$delegate, this.$isServiceRunning$delegate, this.$ballHidden$delegate, this.$firewallRunning$delegate, this.$firewallBlocked$delegate, this.$injectProgressActive$delegate, this.$injectProgressCurrent$delegate, this.$injectProgressTotal$delegate, this.$logFilterLevel$delegate, this.$logLines$delegate, this.$isMusicPlaying$delegate, this.$perfFps$delegate, this.$perfGpu$delegate, this.$fpsHistory$delegate, this.$gpuHistory$delegate, this.$islandOn$delegate, this.$fpsDisplayOn$delegate, this.$gpuDisplayOn$delegate, this.$historyRecords$delegate, this.$statsToday$delegate, this.$statsWeek$delegate, this.$successRate$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeScreenKt$HomeScreen$4$1$pollJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0187, code lost:
    
        if (r7 != ((com.icq.wd.data.InjectionHistory.Record) r5.get(0)).getTimestamp()) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        return null;
    }
}
