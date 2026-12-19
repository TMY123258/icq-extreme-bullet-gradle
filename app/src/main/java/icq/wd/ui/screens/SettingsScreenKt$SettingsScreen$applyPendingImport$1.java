package com.icq.wd.ui.screens;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import com.icq.wd.service.Logger;
import com.icq.wd.utils.CustomToast;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SettingsScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.SettingsScreenKt$SettingsScreen$applyPendingImport$1", f = "SettingsScreen.kt", i = {0}, l = {407}, m = "invokeSuspend", n = {"error"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class SettingsScreenKt$SettingsScreen$applyPendingImport$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Uri> $pendingImportUri$delegate;
    final /* synthetic */ Uri $uri;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsScreenKt$SettingsScreen$applyPendingImport$1(Context context, Uri uri, MutableState<Uri> mutableState, Continuation<? super SettingsScreenKt$SettingsScreen$applyPendingImport$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$pendingImportUri$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsScreenKt$SettingsScreen$applyPendingImport$1(this.$context, this.$uri, this.$pendingImportUri$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsScreenKt$SettingsScreen$applyPendingImport$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String message;
        InputStream openInputStream;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                openInputStream = this.$context.getContentResolver().openInputStream(this.$uri);
            } catch (Exception e) {
                message = e.getMessage();
                if (message == null) {
                    message = "文件格式错误";
                }
            }
            if (openInputStream == null) {
                throw new IllegalStateException("无法读取所选文件");
            }
            InputStream inputStream = openInputStream;
            try {
                String str = new String(ByteStreamsKt.readBytes(inputStream), Charsets.UTF_8);
                CloseableKt.closeFinally(inputStream, null);
                SettingsScreenKt.restoreConfigJson(this.$context, str);
                message = null;
                this.L$0 = SpillingKt.nullOutSpilledVariable(message);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(message, this.$context, this.$pendingImportUri$delegate, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } finally {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* compiled from: SettingsScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.icq.wd.ui.screens.SettingsScreenKt$SettingsScreen$applyPendingImport$1$1", f = "SettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.icq.wd.ui.screens.SettingsScreenKt$SettingsScreen$applyPendingImport$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $error;
        final /* synthetic */ MutableState<Uri> $pendingImportUri$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Context context, MutableState<Uri> mutableState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$error = str;
            this.$context = context;
            this.$pendingImportUri$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$error, this.$context, this.$pendingImportUri$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$pendingImportUri$delegate.setValue(null);
            if (this.$error == null) {
                Logger.INSTANCE.i("设置页 - 配置导入成功");
                CustomToast.INSTANCE.show(this.$context, "导入成功，重启应用后生效");
            } else {
                Logger.INSTANCE.w("设置页 - 配置导入失败: " + this.$error);
                CustomToast.INSTANCE.show(this.$context, "导入失败: " + this.$error);
            }
            return Unit.INSTANCE;
        }
    }
}
