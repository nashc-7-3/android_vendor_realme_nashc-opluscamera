package com.oplus.os;

import android.content.Context;
import android.os.Environment;
import java.io.File;

public class OplusUsbEnvironment {
    public static File getExternalSdDirectory(Context ctx) {
        return null;
    }

    public static String getExternalSdState(Context ctx) {
        return Environment.MEDIA_UNMOUNTED;
    }

    public static File getInternalSdDirectory(Context ctx) {
        return Environment.getExternalStorageDirectory();
    }

    public static String getInternalSdState(Context ctx) {
        return Environment.getExternalStorageState();
    }
}
