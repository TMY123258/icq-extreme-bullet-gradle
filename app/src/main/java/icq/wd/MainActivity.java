package com.icq.wd;

import android.content.Intent;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.compose.ComponentActivityKt;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.NotificationCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.media3.common.C;
import com.icq.wd.data.UserPrefs;
import com.icq.wd.service.AppSfx;
import com.icq.wd.service.CustomBg;
import com.icq.wd.service.FloatingBallService;
import com.icq.wd.service.LicenseManager;
import com.icq.wd.service.Logger;
import com.icq.wd.service.Obfuscator;
import com.icq.wd.service.SecurityGuard;
import com.icq.wd.service.SignatureUtils;
import com.icq.wd.service.ThemeMode;
import com.icq.wd.ui.theme.AppFont;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0002J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/icq/wd/MainActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "isSignatureValid", "", "onKeyDown", "keyCode", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MainActivity extends ComponentActivity {
    public static final int $stable = 8;

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        MainActivity mainActivity = this;
        AppCompatDelegate.setDefaultNightMode(ThemeMode.INSTANCE.toNightMode(ThemeMode.INSTANCE.getSaved(mainActivity)));
        super.onCreate(savedInstanceState);
        MainActivity mainActivity2 = this;
        EdgeToEdge.enable$default(mainActivity2, null, null, 3, null);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(false);
        insetsController.setAppearanceLightNavigationBars(false);
        SecurityGuard.INSTANCE.assertSafe();
        SignatureUtils.INSTANCE.init(mainActivity);
        LicenseManager.INSTANCE.attach(mainActivity);
        Logger.INSTANCE.init(mainActivity);
        Logger logger = Logger.INSTANCE;
        String selectedModeName = new UserPrefs(mainActivity).getSelectedModeName();
        if (selectedModeName == null) {
            selectedModeName = "未选择";
        }
        logger.i("模式: " + selectedModeName);
        AppFont.INSTANCE.loadFromPrefs(mainActivity);
        AppSfx.INSTANCE.init(mainActivity);
        CustomBg.INSTANCE.attach(mainActivity);
        ComponentActivityKt.setContent$default(mainActivity2, null, ComposableSingletons$MainActivityKt.INSTANCE.getLambda$73843152$app(), 1, null);
    }

    private final boolean isSignatureValid() {
        Signature[] apkContentsSigners;
        try {
            String decodeSigHashExpected = Obfuscator.INSTANCE.decodeSigHashExpected();
            SigningInfo signingInfo = getPackageManager().getPackageInfo(getPackageName(), C.BUFFER_FLAG_FIRST_SAMPLE).signingInfo;
            if (signingInfo != null && (apkContentsSigners = signingInfo.getApkContentsSigners()) != null) {
                byte[] digest = MessageDigest.getInstance("SHA-256").digest(apkContentsSigners[0].toByteArray());
                StringBuilder sb = new StringBuilder();
                for (byte b : digest) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    sb.append(format);
                }
                return Intrinsics.areEqual(sb.toString(), decodeSigHashExpected);
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        String str;
        if (keyCode == 24 || keyCode == 25) {
            if (getSharedPreferences("quanjianq_autopak", 0).getBoolean("volume_toggle", false)) {
                if (!LicenseManager.INSTANCE.isLicenseValid(this)) {
                    return super.onKeyDown(keyCode, event);
                }
                Intent intent = new Intent();
                if (keyCode == 24) {
                    str = FloatingBallService.ACTION_SHOW_ALL;
                } else {
                    str = FloatingBallService.ACTION_HIDE_ALL;
                }
                intent.setAction(str);
                sendBroadcast(intent);
                return true;
            }
            return super.onKeyDown(keyCode, event);
        }
        return super.onKeyDown(keyCode, event);
    }
}
