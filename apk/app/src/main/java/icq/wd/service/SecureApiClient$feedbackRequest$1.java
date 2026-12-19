package com.icq.wd.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: SecureApiClient.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.SecureApiClient", f = "SecureApiClient.kt", i = {0, 0, 0, 0}, l = {542}, m = "feedbackRequest", n = {"context", "fill", "signatureHash", "requestJson"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes3.dex */
final class SecureApiClient$feedbackRequest$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SecureApiClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SecureApiClient$feedbackRequest$1(SecureApiClient secureApiClient, Continuation<? super SecureApiClient$feedbackRequest$1> continuation) {
        super(continuation);
        this.this$0 = secureApiClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object feedbackRequest;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        feedbackRequest = this.this$0.feedbackRequest(null, null, this);
        return feedbackRequest;
    }
}
