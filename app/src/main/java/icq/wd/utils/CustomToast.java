package com.icq.wd.utils;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import android.widget.Toast;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: CustomToast.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/icq/wd/utils/CustomToast;", "", "<init>", "()V", "lastToast", "Landroid/widget/Toast;", "mainHandler", "Landroid/os/Handler;", "show", "", "context", "Landroid/content/Context;", "message", "", "buildStyledToast", "ctx", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomToast {
    private static Toast lastToast;
    public static final CustomToast INSTANCE = new CustomToast();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    public static final int $stable = 8;

    private CustomToast() {
    }

    public final void show(Context context, final String message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        if (StringsKt.isBlank(message)) {
            return;
        }
        try {
            final Context applicationContext = context.getApplicationContext();
            Runnable runnable = new Runnable() { // from class: com.icq.wd.utils.CustomToast$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CustomToast.show$lambda$0(applicationContext, message);
                }
            };
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                runnable.run();
            } else {
                mainHandler.post(runnable);
            }
        } catch (Exception unused) {
        }
    }

    static final void show$lambda$0(Context context, String str) {
        Toast makeText;
        try {
            try {
                Toast toast = lastToast;
                if (toast != null) {
                    toast.cancel();
                }
                try {
                    CustomToast customToast = INSTANCE;
                    Intrinsics.checkNotNull(context);
                    makeText = customToast.buildStyledToast(context, str);
                } catch (Exception unused) {
                    makeText = Toast.makeText(context, str, 0);
                }
                lastToast = makeText;
                makeText.show();
            } catch (Exception unused2) {
                Toast.makeText(context, str, 0).show();
            }
        } catch (Exception unused3) {
        }
    }

    private final Toast buildStyledToast(Context ctx, String message) {
        float f = ctx.getResources().getDisplayMetrics().density;
        float f2 = 16.0f * f;
        int i = (int) (f2 + 0.5f);
        int i2 = (int) ((12.0f * f) + 0.5f);
        TextView textView = new TextView(ctx);
        textView.setText(message);
        textView.setTextColor(Color.parseColor("#F5E7C6"));
        textView.setTextSize(13.0f);
        textView.setGravity(17);
        textView.setPadding(i, i2, i, i2);
        textView.setMaxLines(3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(f2);
        gradientDrawable.setColor(Color.parseColor("#F214120E"));
        gradientDrawable.setStroke((int) ((1.0f * f) + 0.5f), Color.parseColor("#80C9A84C"));
        textView.setBackground(gradientDrawable);
        Toast toast = new Toast(ctx);
        toast.setView(textView);
        toast.setDuration(0);
        toast.setGravity(17, 0, (int) (140.0f * f));
        return toast;
    }
}
