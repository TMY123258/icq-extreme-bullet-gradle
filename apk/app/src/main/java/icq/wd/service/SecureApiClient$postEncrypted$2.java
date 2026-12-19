package com.icq.wd.service;

import android.content.Context;
import com.icq.wd.service.SecureApiClient;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* compiled from: SecureApiClient.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/icq/wd/service/SecureApiClient$DecryptedPayload;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.icq.wd.service.SecureApiClient$postEncrypted$2", f = "SecureApiClient.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {721}, m = "invokeSuspend", n = {"encryptedRequest", "prefs", "lastError", "e", "channel", "switched", "attempt"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2"})
/* loaded from: classes3.dex */
final class SecureApiClient$postEncrypted$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SecureApiClient.DecryptedPayload>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ JSONObject $requestJson;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SecureApiClient$postEncrypted$2(JSONObject jSONObject, Context context, Continuation<? super SecureApiClient$postEncrypted$2> continuation) {
        super(2, continuation);
        this.$requestJson = jSONObject;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SecureApiClient$postEncrypted$2(this.$requestJson, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SecureApiClient.DecryptedPayload> continuation) {
        return ((SecureApiClient$postEncrypted$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0060  */
    /* JADX WARN: Type inference failed for: r15v23, types: [int] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0231 -> B:5:0x0235). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x023d -> B:6:0x023f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        return null;
    }
}
