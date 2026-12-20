package cd;

import java.text.NumberFormat;

/* loaded from: classes6.dex */
public class cp {
    public static String a(long j, long j2) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(2);
        return numberFormat.format((j / j2) * 100.0f);
    }

    public static float b(long j, long j2) {
        NumberFormat.getInstance().setMaximumFractionDigits(2);
        return (j / j2) * 100.0f;
    }
}
