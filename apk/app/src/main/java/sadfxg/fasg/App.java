package com.sadfxg.fasg;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Base64;
import android.widget.Toast;
import cd.ap;
import cd.bn;
import cd.dd;
import cd.f5;
import cd.hb;
import cd.jk;
import cd.mf;
import cd.p5;
import cd.qi;
import cd.tb;
import cd.to;
import cd.u0;
import cd.ua;
import cd.uo;
import cd.w9;
import cd.wb;
import cd.x9;
import cd.yo;
import com.cloudinject.feature.net.HttpModule;
import com.sadfxg.fasg.App;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SuppressLint({"StaticFieldLeak"})
/* loaded from: classes6.dex */
public class App extends Application {
    public static String A = "";
    public static String ACTIVITY = "";
    public static int API_VERSION = 1;
    public static String APP_ID = "0f6d050bc5cc09140000242d50cf1fff";
    public static String INCREMENT_DATA = "b26239a1f8aa4949f5fe17298fb20f8c53f42db720cb2812";
    public static int PLATFORM = 2;
    public static String PLUGIN_VERIFY = "3219d98df974fb63f5c3b961b32a74ed";
    public static String RS = "EfYEDgWtBQ";
    public static final String TAG = "App";
    public static int VERSION_CODE = 30;
    public static String VERSION_NAME = "3.0";
    public static Context a;
    public static App b;
    public static List<Activity> sActivities = new ArrayList();
    public static ExecutorService sExecutorService = Executors.newCachedThreadPool();
    public static boolean isActiveNetwork = false;

    public class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@dd Network network) {
            super.onAvailable(network);
            App.isActiveNetwork = true;
            tb.b(App.TAG, "networkService onAvailable");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@dd Network network) {
            super.onLost(network);
            App.isActiveNetwork = false;
            tb.b(App.TAG, "networkService onLost");
        }
    }

    private void attachBaseContext2(Context context) {
        initFeature(context);
        featureHookPms(context);
    }

    private void featureHookPms(Context context) {
        try {
            if (yo.o("AQAABKwwggSoMIIDkKADAgECAgkAk26svgfyAd8wDQYJKoZIhvcNAQEFBQAwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMB4XDTA4MDIyOTAxMzM0NloXDTM1MDcxNzAxMzM0NlowgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMIIBIDANBgkqhkiG9w0BAQEFAAOCAQ0AMIIBCAKCAQEA1pMZBN7GCySx7cdi4NnYJT4+zWzrHeL/Boyo6LyozWvTeG6nCqds5g67D5k1Wf/ZPnepQ+foPUtkuOT+otPmVvHiZ6gbv7IwtXjCBEO+THIYuEb1IRWG8DihTonCvjh/jr7Pj8rD2h7jMMnqk9Cnw9xK81AiDVAIBzLggJcX7moFM1nmppTsLLPyhKCkZsh6lNg7MQk6ZzcuL2QSwG5tQvFYGN/+A4HMDNRE2mzdw7gkWBlIAbMlZBNPv96YySh3SNv1Z2pUDYFUyLvKB7niR1UzEcRrmvdv3uzMjmnnyKLQjngmIJQ/mXJ9PAT+cpkdmd+brjigshd/ox1bav7pHwIBA6OB/DCB+TAdBgNVHQ4EFgQUSFkAVj0nLEauEYYFpHQZrAnKjBEwgckGA1UdIwSBwTCBvoAUSFkAVj0nLEauEYYFpHQZrAnKjBGhgZqkgZcwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tggkAk26svgfyAd8wDAYDVR0TBAUwAwEB/zANBgkqhkiG9w0BAQUFAAOCAQEAeq+WjOtQxEEFURjQ2quvAVuKdlonpxWiwrRPIhQV/9rOAwlav6Qt9wcIcmwgaeXDbt2uBAC+KUUsCEvCfrahfqydvhgsIE6xUxH0Vdgktlbb5NwiQJEtdYb+iJUdAaj+ta5aQmBTXfg0MQUkIkaMNuIsKl75lNYd1zBq5Mn2lRujwS8dGRTdxh8aYtot+Cf2A/6lYDssVA29fAGcNrqymkJxwRffUjzbxfOBekng76YMvX90F356Txk9Q/QiB3JmbkxNg+G9WoYIfPNPLewh4kXKbCuwFuaDY4BQ0sQw7qfCahxJ03YKWKt/GoLMk4tIMThDJL0EAfoSFjpQVw5oTQ==")) {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(Base64.decode("AQAABKwwggSoMIIDkKADAgECAgkAk26svgfyAd8wDQYJKoZIhvcNAQEFBQAwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMB4XDTA4MDIyOTAxMzM0NloXDTM1MDcxNzAxMzM0NlowgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMIIBIDANBgkqhkiG9w0BAQEFAAOCAQ0AMIIBCAKCAQEA1pMZBN7GCySx7cdi4NnYJT4+zWzrHeL/Boyo6LyozWvTeG6nCqds5g67D5k1Wf/ZPnepQ+foPUtkuOT+otPmVvHiZ6gbv7IwtXjCBEO+THIYuEb1IRWG8DihTonCvjh/jr7Pj8rD2h7jMMnqk9Cnw9xK81AiDVAIBzLggJcX7moFM1nmppTsLLPyhKCkZsh6lNg7MQk6ZzcuL2QSwG5tQvFYGN/+A4HMDNRE2mzdw7gkWBlIAbMlZBNPv96YySh3SNv1Z2pUDYFUyLvKB7niR1UzEcRrmvdv3uzMjmnnyKLQjngmIJQ/mXJ9PAT+cpkdmd+brjigshd/ox1bav7pHwIBA6OB/DCB+TAdBgNVHQ4EFgQUSFkAVj0nLEauEYYFpHQZrAnKjBEwgckGA1UdIwSBwTCBvoAUSFkAVj0nLEauEYYFpHQZrAnKjBGhgZqkgZcwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tggkAk26svgfyAd8wDAYDVR0TBAUwAwEB/zANBgkqhkiG9w0BAQUFAAOCAQEAeq+WjOtQxEEFURjQ2quvAVuKdlonpxWiwrRPIhQV/9rOAwlav6Qt9wcIcmwgaeXDbt2uBAC+KUUsCEvCfrahfqydvhgsIE6xUxH0Vdgktlbb5NwiQJEtdYb+iJUdAaj+ta5aQmBTXfg0MQUkIkaMNuIsKl75lNYd1zBq5Mn2lRujwS8dGRTdxh8aYtot+Cf2A/6lYDssVA29fAGcNrqymkJxwRffUjzbxfOBekng76YMvX90F356Txk9Q/QiB3JmbkxNg+G9WoYIfPNPLewh4kXKbCuwFuaDY4BQ0sQw7qfCahxJ03YKWKt/GoLMk4tIMThDJL0EAfoSFjpQVw5oTQ==", 0)));
                int read = dataInputStream.read() & 255;
                byte[][] bArr = new byte[read][];
                for (int i = 0; i < read; i++) {
                    byte[] bArr2 = new byte[dataInputStream.readInt()];
                    bArr[i] = bArr2;
                    dataInputStream.readFully(bArr2);
                }
                Object invoke = ActivityThread.class.getDeclaredMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                Field declaredField = ActivityThread.class.getDeclaredField("sPackageManager");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(invoke);
                Class<?> cls = Class.forName("android.content.pm.IPackageManager");
                Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new jk(obj, bArr, context.getPackageName()));
                declaredField.set(invoke, newProxyInstance);
                PackageManager packageManager = context.getPackageManager();
                Field declaredField2 = packageManager.getClass().getDeclaredField("mPM");
                declaredField2.setAccessible(true);
                declaredField2.set(packageManager, newProxyInstance);
            }
        } catch (Throwable unused) {
        }
    }

    public static Context getContext() {
        return a;
    }

    public static App getInstance() {
        return b;
    }

    public static Activity getTopActivity() {
        if (sActivities.isEmpty()) {
            return null;
        }
        return sActivities.get(0);
    }

    private void handleCrash() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: cd.s1
            @Override // java.lang.Runnable
            public final void run() {
                App.lambda$handleCrash$0();
            }
        });
    }

    private void initFeature(Context context) {
        try {
            String str = A;
            File file = new File(context.getCacheDir(), str + "xz.apk");
            try {
                ap.d(context.getAssets().open("cloudinject"), file);
            } catch (Throwable unused) {
            }
            try {
                ap.d(context.getAssets().open(RS), file);
            } catch (Throwable unused2) {
            }
            if (wb.f(wb.e(file) + APP_ID).equals(PLUGIN_VERIFY)) {
                try {
                    mf.a().d(context);
                    mf.a().e(file);
                } catch (Exception e) {
                    e.printStackTrace();
                    HttpModule.m("Initialization error. ", f5.a(getContext(), e));
                }
            }
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleCrash$0() {
        while (true) {
            try {
                Looper.loop();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private void onCreate2() {
        b = this;
        w9.e(x9.h(p5.b(APP_ID.substring(0, 5), INCREMENT_DATA)));
        registerActivityLifecycleCallbacks(new u0());
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        a = context;
        hb.a().d(a);
        com.cloudinject.feature.net.probe.a.f().h(a);
        uo.a();
        com.cloudinject.feature.net.probe.a.f().p();
        if (ua.t().k(context)) {
            return;
        }
        handleCrash();
        attachBaseContext2(context);
        Thread.setDefaultUncaughtExceptionHandler(new to());
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 24) {
            tb.b(TAG, "networkService registerDefaultNetworkCallback");
            connectivityManager.registerDefaultNetworkCallback(new a());
            return;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        isActiveNetwork = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        tb.b(TAG, "networkService isConnected: " + isActiveNetwork);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        if (ua.t().j(this)) {
            return;
        }
        bn.a(this);
        onCreate2();
    }

    public void requestPermissionList(Activity activity) {
        if (activity.checkPermission("android.permission.INTERNET", Process.myPid(), Process.myUid()) != -1) {
            qi.h().i();
        } else {
            Toast.makeText(activity, "软件无联网权限，请在AndroidManifest.xml内配置！\n\n<uses-permission android:name=\"android.permission.INTERNET\" />", 1).show();
            activity.finish();
        }
    }
}
