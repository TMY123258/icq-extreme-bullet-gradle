package android.support.v4.content.res;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.content.res.TypedArray;

public class TypedArrayUtils {
    public static boolean hasAttribute(TypedArray typedArray, int attr) {
        return false;
    }

    public static int obtainAttributes(Resources resources, Context context, AttributeSet attrs, int[] attrsList, int index) {
        return 0;
    }

    public static int getNamedInt(TypedArray typedArray, int index, int defaultResId) {
        return 0;
    }

    public static boolean getNamedBoolean(TypedArray typedArray, int index, boolean defaultVal) {
        return false;
    }

    public static float getNamedFloat(TypedArray typedArray, int index, float defaultVal) {
        return 0.0f;
    }
}
