package com.icq.wd.service;

import com.icq.wd.data.SchemeItem;
import com.icq.wd.service.SecureApiClient;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FloatingBallService.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FloatingBallService$doInjectScheme$filePaths$1", f = "FloatingBallService.kt", i = {1, 1, 2, 3, 3, 3, 3, 3, 4}, l = {1917, 1966, 2053, 2068, 2082}, m = "invokeSuspend", n = {"groupResult", "matchedGroup", "sub", "sub", "files", "dir", "allItems", "dirInfo", "files"}, s = {"L$0", "L$1", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0"})
/* loaded from: classes3.dex */
final class FloatingBallService$doInjectScheme$filePaths$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
    final /* synthetic */ FloatingBallService $ctx;
    final /* synthetic */ SchemeItem $scheme;
    final /* synthetic */ String $schemeId;
    final /* synthetic */ String $subLabel;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ FloatingBallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingBallService$doInjectScheme$filePaths$1(FloatingBallService floatingBallService, String str, String str2, FloatingBallService floatingBallService2, SchemeItem schemeItem, Continuation<? super FloatingBallService$doInjectScheme$filePaths$1> continuation) {
        super(2, continuation);
        this.$ctx = floatingBallService;
        this.$subLabel = str;
        this.$schemeId = str2;
        this.this$0 = floatingBallService2;
        this.$scheme = schemeItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatingBallService$doInjectScheme$filePaths$1(this.$ctx, this.$subLabel, this.$schemeId, this.this$0, this.$scheme, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
        return ((FloatingBallService$doInjectScheme$filePaths$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0662, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.icq.wd.service.FloatingBallService$doInjectScheme$filePaths$1.AnonymousClass6(r25.this$0, r25.$subLabel, null), r25) == r3) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0762, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.icq.wd.service.FloatingBallService$doInjectScheme$filePaths$1.AnonymousClass7(r25.this$0, r7, r2, null), r25) == r3) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x07c0, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.icq.wd.service.FloatingBallService$doInjectScheme$filePaths$1.AnonymousClass8(r25.this$0, null), r25) == r3) goto L180;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x038e A[Catch: Exception -> 0x006d, CancellationException -> 0x08b8, TRY_ENTER, TryCatch #2 {CancellationException -> 0x08b8, Exception -> 0x006d, blocks: (B:22:0x0062, B:23:0x037e, B:24:0x0386, B:27:0x038e, B:54:0x03ee, B:56:0x0425, B:57:0x042f, B:29:0x03e2, B:31:0x0459, B:33:0x045f, B:35:0x046c, B:38:0x04d3, B:42:0x0525, B:44:0x054a, B:45:0x0554, B:48:0x047a, B:50:0x0482, B:62:0x058d, B:65:0x05ab, B:67:0x05c8, B:101:0x0067, B:103:0x0086, B:105:0x008a, B:106:0x00b2, B:109:0x00ba, B:111:0x00fe, B:112:0x010c, B:114:0x0112, B:117:0x0123, B:120:0x012d, B:124:0x0135, B:126:0x0139, B:127:0x0145, B:129:0x014b, B:133:0x015e, B:135:0x0163, B:140:0x01a0, B:143:0x01a6, B:144:0x01be, B:145:0x01c8, B:147:0x01ce, B:149:0x01df, B:153:0x0200, B:155:0x0205, B:161:0x0234, B:163:0x0238, B:164:0x0246, B:166:0x024c, B:168:0x0265, B:172:0x0279, B:174:0x027d, B:181:0x02ac, B:182:0x02b8, B:184:0x02be, B:188:0x02d7, B:190:0x02db, B:193:0x030d, B:195:0x0319, B:198:0x07df, B:210:0x084e, B:213:0x0073), top: B:2:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x054a A[Catch: Exception -> 0x006d, CancellationException -> 0x08b8, TryCatch #2 {CancellationException -> 0x08b8, Exception -> 0x006d, blocks: (B:22:0x0062, B:23:0x037e, B:24:0x0386, B:27:0x038e, B:54:0x03ee, B:56:0x0425, B:57:0x042f, B:29:0x03e2, B:31:0x0459, B:33:0x045f, B:35:0x046c, B:38:0x04d3, B:42:0x0525, B:44:0x054a, B:45:0x0554, B:48:0x047a, B:50:0x0482, B:62:0x058d, B:65:0x05ab, B:67:0x05c8, B:101:0x0067, B:103:0x0086, B:105:0x008a, B:106:0x00b2, B:109:0x00ba, B:111:0x00fe, B:112:0x010c, B:114:0x0112, B:117:0x0123, B:120:0x012d, B:124:0x0135, B:126:0x0139, B:127:0x0145, B:129:0x014b, B:133:0x015e, B:135:0x0163, B:140:0x01a0, B:143:0x01a6, B:144:0x01be, B:145:0x01c8, B:147:0x01ce, B:149:0x01df, B:153:0x0200, B:155:0x0205, B:161:0x0234, B:163:0x0238, B:164:0x0246, B:166:0x024c, B:168:0x0265, B:172:0x0279, B:174:0x027d, B:181:0x02ac, B:182:0x02b8, B:184:0x02be, B:188:0x02d7, B:190:0x02db, B:193:0x030d, B:195:0x0319, B:198:0x07df, B:210:0x084e, B:213:0x0073), top: B:2:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x058d A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v26, types: [java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 2234
            To view this dump add '--comments-level debug' option
        */
        return null;
    }

    /* compiled from: FloatingBallService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.icq.wd.service.FloatingBallService$doInjectScheme$filePaths$1$5", f = "FloatingBallService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.icq.wd.service.FloatingBallService$doInjectScheme$filePaths$1$5, reason: invalid class name */
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ FloatingBallService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(FloatingBallService floatingBallService, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.this$0 = floatingBallService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.showToast("正在从服务器下载文件...");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static final Unit invokeSuspend$lambda$5(FloatingBallService floatingBallService, String str, String str2, int i, String str3) {
        FloatingPanelView floatingPanelView;
        Logger.INSTANCE.i("[下载解压] " + str3);
        floatingPanelView = floatingBallService.panelRoot;
        if (floatingPanelView != null) {
            floatingPanelView.updateDownloadProgress(str, str2, i, str3);
        }
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$6(FloatingBallService floatingBallService, String str, String str2, int i, String str3) {
        FloatingPanelView floatingPanelView;
        Logger.INSTANCE.i("[下载] " + str3);
        floatingPanelView = floatingBallService.panelRoot;
        if (floatingPanelView != null) {
            floatingPanelView.updateDownloadProgress(str, str2, i, str3);
        }
        return Unit.INSTANCE;
    }

    static final CharSequence invokeSuspend$lambda$7(File file) {
        return "[" + (file.isDirectory() ? "目录" : "文件") + "]" + file.getName() + "(" + file.length() + "B)";
    }

    static final CharSequence invokeSuspend$lambda$8(SecureApiClient.SchemeGroup schemeGroup) {
        return schemeGroup.getSchemeId() + "|" + schemeGroup.getSubLabel() + "(" + schemeGroup.getFiles().size() + "文件)";
    }

    /* compiled from: FloatingBallService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.icq.wd.service.FloatingBallService$doInjectScheme$filePaths$1$6", f = "FloatingBallService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.icq.wd.service.FloatingBallService$doInjectScheme$filePaths$1$6, reason: invalid class name */
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $subLabel;
        int label;
        final /* synthetic */ FloatingBallService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(FloatingBallService floatingBallService, String str, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.this$0 = floatingBallService;
            this.$subLabel = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.this$0, this.$subLabel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.showToast("未找到子方案: " + this.$subLabel);
            return Unit.INSTANCE;
        }
    }

    static final CharSequence invokeSuspend$lambda$10(File file) {
        StringBuilder append;
        if (file.isDirectory()) {
            append = new StringBuilder("[目录]").append(file.getName());
        } else {
            String name = file.getName();
            append = new StringBuilder("[文件]").append(name).append("(").append(file.length()).append("B)");
        }
        return append.toString();
    }

    /* compiled from: FloatingBallService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.icq.wd.service.FloatingBallService$doInjectScheme$filePaths$1$7", f = "FloatingBallService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.icq.wd.service.FloatingBallService$doInjectScheme$filePaths$1$7, reason: invalid class name */
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $dir;
        final /* synthetic */ String $dirInfo;
        int label;
        final /* synthetic */ FloatingBallService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(FloatingBallService floatingBallService, File file, String str, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.this$0 = floatingBallService;
            this.$dir = file;
            this.$dirInfo = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass7(this.this$0, this.$dir, this.$dirInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.showToast("方案文件不存在\n目录: " + this.$dir.getName() + "\n内容: " + this.$dirInfo);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: FloatingBallService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.icq.wd.service.FloatingBallService$doInjectScheme$filePaths$1$8", f = "FloatingBallService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.icq.wd.service.FloatingBallService$doInjectScheme$filePaths$1$8, reason: invalid class name */
    static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ FloatingBallService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(FloatingBallService floatingBallService, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.this$0 = floatingBallService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass8(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.showToast("方案文件不存在");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
