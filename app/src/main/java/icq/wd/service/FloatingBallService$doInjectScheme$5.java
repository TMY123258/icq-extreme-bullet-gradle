package com.icq.wd.service;

import com.icq.wd.data.SchemeItem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FloatingBallService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.FloatingBallService$doInjectScheme$5", f = "FloatingBallService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class FloatingBallService$doInjectScheme$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SchemeItem $scheme;
    final /* synthetic */ Ref.ObjectRef<String> $stageWarn;
    final /* synthetic */ String $subLabel;
    int label;
    final /* synthetic */ FloatingBallService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingBallService$doInjectScheme$5(FloatingBallService floatingBallService, String str, SchemeItem schemeItem, Ref.ObjectRef<String> objectRef, Continuation<? super FloatingBallService$doInjectScheme$5> continuation) {
        super(2, continuation);
        this.this$0 = floatingBallService;
        this.$subLabel = str;
        this.$scheme = schemeItem;
        this.$stageWarn = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatingBallService$doInjectScheme$5(this.this$0, this.$subLabel, this.$scheme, this.$stageWarn, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FloatingBallService$doInjectScheme$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String name;
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.hidePanel();
            String str2 = this.$subLabel;
            SchemeItem schemeItem = this.$scheme;
            if (str2 != null) {
                name = schemeItem.getName() + " [" + this.$subLabel + "]";
            } else {
                name = schemeItem.getName();
            }
            String str3 = this.$subLabel;
            if (Intrinsics.areEqual(str3, "定制版")) {
                str = "（第1段）开游戏到大厅后，再注入【原版】完成完整流程";
            } else if (Intrinsics.areEqual(str3, "原版")) {
                str = "（第2段）完整流程完成" + ((Object) this.$stageWarn.element);
            } else {
                str = "";
            }
            this.this$0.showInjectSuccessAnimation(name + " 注入成功" + str);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
