package com.icq.wd.service;

import com.icq.wd.ui.QuickSettingsTile;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FloatingBallService.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FloatingBallService", f = "FloatingBallService.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8}, l = {1906, 1914, 2124, 2131, 2170, 2174, 2200, 2207, 2234}, m = "doInjectScheme", n = {"schemeId", "subLabel", QuickSettingsTile.SCHEME_EXTRA, "schemeId", "subLabel", QuickSettingsTile.SCHEME_EXTRA, "authMode", "ctx", "schemeId", "subLabel", QuickSettingsTile.SCHEME_EXTRA, "authMode", "ctx", "filePaths", "progressPrefs", "injStep", "progressCb", "totalFiles", "schemeId", "subLabel", QuickSettingsTile.SCHEME_EXTRA, "authMode", "ctx", "filePaths", "progressPrefs", "injStep", "progressCb", "totalFiles", "schemeId", "subLabel", QuickSettingsTile.SCHEME_EXTRA, "authMode", "ctx", "filePaths", "progressPrefs", "injStep", "progressCb", "result", "prefs", "stageWarn", "totalFiles", "count", "schemeId", "subLabel", QuickSettingsTile.SCHEME_EXTRA, "authMode", "ctx", "filePaths", "progressPrefs", "injStep", "progressCb", "result", "prefs", "stageWarn", "totalFiles", "count", "schemeId", "subLabel", QuickSettingsTile.SCHEME_EXTRA, "authMode", "ctx", "filePaths", "progressPrefs", "injStep", "progressCb", "result", "totalFiles", "schemeId", "subLabel", QuickSettingsTile.SCHEME_EXTRA, "authMode", "ctx", "filePaths", "progressPrefs", "injStep", "progressCb", "result", "totalFiles", "schemeId", "subLabel", "e"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
final class FloatingBallService$doInjectScheme$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FloatingBallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingBallService$doInjectScheme$1(FloatingBallService floatingBallService, Continuation<? super FloatingBallService$doInjectScheme$1> continuation) {
        super(continuation);
        this.this$0 = floatingBallService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object doInjectScheme;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        doInjectScheme = this.this$0.doInjectScheme(null, null, this);
        return doInjectScheme;
    }
}
