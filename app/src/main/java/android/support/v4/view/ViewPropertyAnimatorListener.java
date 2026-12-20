package android.support.v4.view;

import android.view.View;

public interface ViewPropertyAnimatorListener {
    void onAnimationStart(View view);
    void onAnimationEnd(View view);
    void onAnimationCancel(View view);
}
