package android.support.v4.view;

import android.view.View;

public class ViewPropertyAnimatorCompat {
    public ViewPropertyAnimatorCompat alpha(float value) { return this; }
    public ViewPropertyAnimatorCompat translationY(float value) { return this; }
    public ViewPropertyAnimatorCompat translationX(float value) { return this; }
    public ViewPropertyAnimatorCompat scaleX(float value) { return this; }
    public ViewPropertyAnimatorCompat scaleY(float value) { return this; }
    public ViewPropertyAnimatorCompat setDuration(long value) { return this; }
    public ViewPropertyAnimatorCompat setStartDelay(long value) { return this; }
    public ViewPropertyAnimatorCompat setListener(ViewPropertyAnimatorListener listener) { return this; }
    public ViewPropertyAnimatorCompat withEndAction(Runnable action) { return this; }
    public void start() {}
    public void cancel() {}
}
