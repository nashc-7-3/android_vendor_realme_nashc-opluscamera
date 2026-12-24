package android.os;

import android.content.Context;
import android.util.ArrayMap;
import android.view.KeyEvent;

public class OplusKeyEventManager {
    private static final OplusKeyEventManager sInstance = new OplusKeyEventManager();

    public interface OnKeyEventObserver {
        void onKeyEvent(KeyEvent event);
    }

    public static OplusKeyEventManager getInstance() {
        return sInstance;
    }

    public boolean registerKeyEventInterceptor(
            Context context,
            String pkg,
            OnKeyEventObserver observer,
            ArrayMap<Integer, Integer> keys) {
        return false;
    }

    public boolean unregisterKeyEventInterceptor(
            Context context,
            String pkg,
            OnKeyEventObserver observer) {
        return false;
    }
}
