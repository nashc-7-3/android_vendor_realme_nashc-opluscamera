package com.oplus.osense;

import com.oplus.osense.info.OsenseNotifyRequest;
import com.oplus.osense.info.OsenseSaRequest;

public class OsenseResClient {
    private static final OsenseResClient sInstance = new OsenseResClient();

    public static OsenseResClient get(Class<?> cls) {
        return sInstance;
    }

    public long osenseSetSceneAction(OsenseSaRequest request) {
        return 0L;
    }

    public void osenseClrSceneAction(long handle) {
    }

    public void osenseSetNotification(OsenseNotifyRequest request) {
    }
}
