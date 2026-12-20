package android.support.v4.graphics.drawable;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.content.res.XmlPullParser;
import java.io.IOException;
import android.xml.XmlPullParserException;

public class DrawableCompat {
    public static void applyTheme(Drawable d, Resources.Theme theme) {}
    public static boolean canApplyTheme(Drawable d) { return false; }
    public static boolean isAutoMirrored(Drawable d) { return false; }
    public static void setAutoMirrored(Drawable d, boolean z) {}
    public static int getAlpha(Drawable d) { return 0; }
    public static void setTint(Drawable d, int i) {}
    public static void setTintList(Drawable d, android.content.res.ColorStateList csl) {}
    public static void setTintMode(Drawable d, PorterDuff.Mode mode) {}
    public static ColorFilter getColorFilter(Drawable d) { return null; }
    public static void setHotspot(Drawable d, float x, float y) {}
    public static void setHotspotBounds(Drawable d, int l, int t, int r, int b) {}
    public static void inflate(Drawable d, Resources res, XmlPullParser parser, AttributeSet attrs, Resources.Theme theme) throws XmlPullParserException, IOException {}
}
