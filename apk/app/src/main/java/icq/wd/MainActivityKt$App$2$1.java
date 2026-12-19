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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.MainActivityKt$App$2$1", f = "MainActivity.kt", i = {0}, l = {599}, m = "invokeSuspend", n = {"url"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class MainActivityKt$App$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $announceBitmap$delegate;
    final /* synthetic */ MutableState<String> $announceImageUrl$delegate;
    final /* synthetic */ MutableState<Boolean> $announceImgReady$delegate;
    final /* synthetic */ Context $context;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$App$2$1(Context context, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Bitmap> mutableState3, Continuation<? super MainActivityKt$App$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$announceImageUrl$delegate = mutableState;
        this.$announceImgReady$delegate = mutableState2;
        this.$announceBitmap$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$App$2$1(this.$context, this.$announceImageUrl$delegate, this.$announceImgReady$delegate, this.$announceBitmap$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$App$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String App$lambda$61;
        MutableState<Bitmap> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            App$lambda$61 = MainActivityKt.App$lambda$61(this.$announceImageUrl$delegate);
            boolean isBlank = StringsKt.isBlank(App$lambda$61);
            MutableState<Boolean> mutableState2 = this.$announceImgReady$delegate;
            if (isBlank) {
                MainActivityKt.App$lambda$74(mutableState2, true);
                return Unit.INSTANCE;
            }
            MainActivityKt.App$lambda$74(mutableState2, false);
            MutableState<Bitmap> mutableState3 = this.$announceBitmap$delegate;
            this.L$0 = SpillingKt.nullOutSpilledVariable(App$lambda$61);
            this.L$1 = mutableState3;
            this.label = 1;
            obj = MainActivityKt.loadBitmapCached(this.$context, App$lambda$61, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableState = mutableState3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue((Bitmap) obj);
        MainActivityKt.App$lambda$74(this.$announceImgReady$delegate, true);
        return Unit.INSTANCE;
    }
}
