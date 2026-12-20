package android.support.v4.view;

import android.view.KeyEvent;

public class KeyEventDispatcher {
    public interface Component {
        boolean dispatchKeyEvent(KeyEvent event);
    }
    public static boolean dispatchKeyEvent(Component component, KeyEvent event) {
        return component.dispatchKeyEvent(event);
    }
}
