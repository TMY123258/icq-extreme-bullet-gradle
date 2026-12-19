package com.icq.wd;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.MainActivityKt$App$3$1", f = "MainActivity.kt", i = {}, l = {604}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class MainActivityKt$App$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Bitmap> $updateBitmap$delegate;
    final /* synthetic */ MutableState<String> $updateImageUrl$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$App$3$1(Context context, MutableState<String> mutableState, MutableState<Bitmap> mutableState2, Continuation<? super MainActivityKt$App$3$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$updateImageUrl$delegate = mutableState;
        this.$updateBitmap$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$App$3$1(this.$context, this.$updateImageUrl$delegate, this.$updateBitmap$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$App$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String App$lambda$64;
        String App$lambda$642;
        Object loadBitmapCached;
        MutableState<Bitmap> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            App$lambda$64 = MainActivityKt.App$lambda$64(this.$updateImageUrl$delegate);
            if (!StringsKt.isBlank(App$lambda$64)) {
                MutableState<Bitmap> mutableState2 = this.$updateBitmap$delegate;
                Context context = this.$context;
                App$lambda$642 = MainActivityKt.App$lambda$64(this.$updateImageUrl$delegate);
                this.L$0 = mutableState2;
                this.label = 1;
                loadBitmapCached = MainActivityKt.loadBitmapCached(context, App$lambda$642, this);
                if (loadBitmapCached == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = loadBitmapCached;
                mutableState = mutableState2;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState = (MutableState) this.L$0;
        ResultKt.throwOnFailure(obj);
        mutableState.setValue((Bitmap) obj);
        return Unit.INSTANCE;
    }
}
