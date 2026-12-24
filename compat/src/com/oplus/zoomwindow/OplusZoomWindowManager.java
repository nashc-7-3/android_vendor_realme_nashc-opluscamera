package com.oplus.zoomwindow;

import android.content.Intent;
import android.os.Bundle;

public class OplusZoomWindowManager {
    private static final OplusZoomWindowManager sInstance = new OplusZoomWindowManager();

    public static OplusZoomWindowManager getInstance() {
        return sInstance;
    }

    public OplusZoomWindowInfo getCurrentZoomWindowState() {
        return new OplusZoomWindowInfo();
    }

    public boolean isSupportZoomMode(String a, int b, String c, Bundle d) {
        return false;
    }

    public int startZoomWindow(Intent intent, Bundle b, int c, String d) {
        return -1;
    }
}
