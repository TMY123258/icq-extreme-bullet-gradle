package com.icq.wd.service;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.util.Base64;
import android.util.Log;
import androidx.media3.common.C;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;

/* compiled from: SignatureUtils.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ\u0006\u0010\f\u001a\u00020\u0005J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\bH\u0002J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/icq/wd/service/SignatureUtils;", "", "<init>", "()V", "TAG", "", "cachedKeyFragment2", "appContext", "Landroid/content/Context;", "init", "", "context", "getKeyFragment2", "getAppSignatureHash", "getSelfSignatureHash", "bytesToHex", "bytes", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SignatureUtils {
    private static final String TAG = "SignatureUtils";
    private static Context appContext;
    private static String cachedKeyFragment2;
    public static final SignatureUtils INSTANCE = new SignatureUtils();
    public static final int $stable = 8;

    private SignatureUtils() {
    }

    private final String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            sb.append(format);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    private final String getSelfSignatureHash(Context context) {
        SigningInfo signingInfo;
        Signature[] apkContentsSigners;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), C.BUFFER_FLAG_FIRST_SAMPLE);
            if (packageInfo != null && (signingInfo = packageInfo.signingInfo) != null && (apkContentsSigners = signingInfo.getApkContentsSigners()) != null && apkContentsSigners.length != 0) {
                byte[] digest = MessageDigest.getInstance("SHA-256").digest(apkContentsSigners[0].toByteArray());
                Intrinsics.checkNotNull(digest);
                return bytesToHex(digest);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final String getAppSignatureHash(Context context) {
        return "62616985d33d4688e4a24162a2fccfc87dcd784db08991551c4af56e2421bfa3";
    }

    public final String getKeyFragment2() {
        String str = cachedKeyFragment2;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (appContext == null) {
            Log.e(TAG, "未初始化，拒绝返回密钥");
            cachedKeyFragment2 = "AAAAAAAAAAAAAA==";
            Intrinsics.checkNotNull("AAAAAAAAAAAAAA==");
            return "AAAAAAAAAAAAAA==";
        }
        byte[] decode = Base64.decode(Obfuscator.INSTANCE.decodeSigBase64(), 0);
        Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
        String str2 = new String(decode, Charsets.UTF_8);
        cachedKeyFragment2 = str2;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appContext = context.getApplicationContext();
    }
}
