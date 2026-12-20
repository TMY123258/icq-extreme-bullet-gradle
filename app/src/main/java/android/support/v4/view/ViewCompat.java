package android.support.v4.view;

import android.view.View;

public class ViewCompat {
    public static void setElevation(View view, float elevation) {}
    public static float getElevation(View view) { return 0f; }
    public static void setTranslationZ(View view, float z) {}
    public static boolean isAttachedToWindow(View view) { return false; }
    public static int getOverScrollMode(View view) { return 0; }
    public static void setOverScrollMode(View view, int mode) {}
}
