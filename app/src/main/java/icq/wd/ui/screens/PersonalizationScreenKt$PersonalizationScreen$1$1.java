package com.icq.wd.ui.screens;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import androidx.media3.common.MimeTypes;
import com.icq.wd.service.CustomBg;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PersonalizationScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.ui.screens.PersonalizationScreenKt$PersonalizationScreen$1$1", f = "PersonalizationScreen.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class PersonalizationScreenKt$PersonalizationScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $bgFile$delegate;
    final /* synthetic */ MutableState<Bitmap> $bgPreview$delegate;
    final /* synthetic */ MutableState<String> $bgType$delegate;
    final /* synthetic */ Context $context;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PersonalizationScreenKt$PersonalizationScreen$1$1(MutableState<Bitmap> mutableState, Context context, MutableState<String> mutableState2, MutableState<String> mutableState3, Continuation<? super PersonalizationScreenKt$PersonalizationScreen$1$1> continuation) {
        super(2, continuation);
        this.$bgPreview$delegate = mutableState;
        this.$context = context;
        this.$bgType$delegate = mutableState2;
        this.$bgFile$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PersonalizationScreenKt$PersonalizationScreen$1$1(this.$bgPreview$delegate, this.$context, this.$bgType$delegate, this.$bgFile$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PersonalizationScreenKt$PersonalizationScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<Bitmap> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$bgPreview$delegate.setValue(null);
            MutableState<Bitmap> mutableState2 = this.$bgPreview$delegate;
            this.L$0 = mutableState2;
            this.label = 1;
            Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, this.$bgType$delegate, this.$bgFile$delegate, null), this);
            if (withContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = withContext;
            mutableState = mutableState2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue((Bitmap) obj);
        return Unit.INSTANCE;
    }

    /* compiled from: PersonalizationScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.icq.wd.ui.screens.PersonalizationScreenKt$PersonalizationScreen$1$1$1", f = "PersonalizationScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.icq.wd.ui.screens.PersonalizationScreenKt$PersonalizationScreen$1$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ MutableState<String> $bgFile$delegate;
        final /* synthetic */ MutableState<String> $bgType$delegate;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$bgType$delegate = mutableState;
            this.$bgFile$delegate = mutableState2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$bgType$delegate, this.$bgFile$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String PersonalizationScreen$lambda$3;
            String PersonalizationScreen$lambda$4;
            String PersonalizationScreen$lambda$42;
            String PersonalizationScreen$lambda$43;
            String PersonalizationScreen$lambda$44;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PersonalizationScreen$lambda$3 = PersonalizationScreenKt.PersonalizationScreen$lambda$3(this.$bgType$delegate);
                if (Intrinsics.areEqual(PersonalizationScreen$lambda$3, "image")) {
                    PersonalizationScreen$lambda$43 = PersonalizationScreenKt.PersonalizationScreen$lambda$4(this.$bgFile$delegate);
                    if (StringsKt.isBlank(PersonalizationScreen$lambda$43)) {
                        return null;
                    }
                    CustomBg customBg = CustomBg.INSTANCE;
                    CustomBg customBg2 = CustomBg.INSTANCE;
                    Context context = this.$context;
                    PersonalizationScreen$lambda$44 = PersonalizationScreenKt.PersonalizationScreen$lambda$4(this.$bgFile$delegate);
                    return customBg.decodeSampled(customBg2.fileOf(context, PersonalizationScreen$lambda$44), 1200000);
                }
                if (Intrinsics.areEqual(PersonalizationScreen$lambda$3, MimeTypes.BASE_TYPE_VIDEO)) {
                    PersonalizationScreen$lambda$4 = PersonalizationScreenKt.PersonalizationScreen$lambda$4(this.$bgFile$delegate);
                    if (StringsKt.isBlank(PersonalizationScreen$lambda$4)) {
                        return null;
                    }
                    CustomBg customBg3 = CustomBg.INSTANCE;
                    CustomBg customBg4 = CustomBg.INSTANCE;
                    Context context2 = this.$context;
                    PersonalizationScreen$lambda$42 = PersonalizationScreenKt.PersonalizationScreen$lambda$4(this.$bgFile$delegate);
                    return customBg3.videoFirstFrame(customBg4.fileOf(context2, PersonalizationScreen$lambda$42));
                }
                return CustomBg.INSTANCE.defaultFrame(this.$context);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
