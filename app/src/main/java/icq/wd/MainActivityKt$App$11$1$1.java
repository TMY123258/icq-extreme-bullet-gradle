package com.icq.wd;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import androidx.compose.runtime.MutableState;
import cd.s4;
import com.icq.wd.service.CustomBg;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.MainActivityKt$App$11$1$1", f = "MainActivity.kt", i = {0, 0}, l = {876}, m = "invokeSuspend", n = {s4.d, "maxArea"}, s = {"L$0", "I$0"})
/* loaded from: classes3.dex */
final class MainActivityKt$App$11$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $bgBitmap$delegate;
    final /* synthetic */ String $bgFile;
    final /* synthetic */ String $bgType;
    final /* synthetic */ Context $context;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$App$11$1$1(String str, String str2, Context context, MutableState<Bitmap> mutableState, Continuation<? super MainActivityKt$App$11$1$1> continuation) {
        super(2, continuation);
        this.$bgType = str;
        this.$bgFile = str2;
        this.$context = context;
        this.$bgBitmap$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$App$11$1$1(this.$bgType, this.$bgFile, this.$context, this.$bgBitmap$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$App$11$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<Bitmap> mutableState;
        Bitmap App$lambda$222$lambda$106;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$bgBitmap$delegate.setValue(null);
            if (Intrinsics.areEqual(this.$bgType, "image") && !StringsKt.isBlank(this.$bgFile)) {
                File fileOf = CustomBg.INSTANCE.fileOf(this.$context, this.$bgFile);
                DisplayMetrics displayMetrics = this.$context.getResources().getDisplayMetrics();
                int i2 = displayMetrics.widthPixels * displayMetrics.heightPixels * 2;
                MutableState<Bitmap> mutableState2 = this.$bgBitmap$delegate;
                this.L$0 = SpillingKt.nullOutSpilledVariable(fileOf);
                this.L$1 = mutableState2;
                this.I$0 = i2;
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(fileOf, i2, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableState = mutableState2;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState = (MutableState) this.L$1;
        ResultKt.throwOnFailure(obj);
        mutableState.setValue((Bitmap) obj);
        App$lambda$222$lambda$106 = MainActivityKt.App$lambda$222$lambda$106(this.$bgBitmap$delegate);
        if (App$lambda$222$lambda$106 == null) {
            CustomBg.INSTANCE.clear(this.$context);
        }
        return Unit.INSTANCE;
    }

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.icq.wd.MainActivityKt$App$11$1$1$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.icq.wd.MainActivityKt$App$11$1$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ File $f;
        final /* synthetic */ int $maxArea;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(File file, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$f = file;
            this.$maxArea = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$f, this.$maxArea, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return CustomBg.INSTANCE.decodeSampled(this.$f, this.$maxArea);
        }
    }
}
