package com.oplus.orms;

import com.oplus.orms.info.OrmsNotifyParam;
import com.oplus.orms.info.OrmsSaParam;

public class OplusResourceManager {
    private static final OplusResourceManager sInstance = new OplusResourceManager();

    public static OplusResourceManager getInstance(Class<?> clazz) {
        return sInstance;
    }

    public void ormsClrSceneAction(long handle) {}
    public void ormsSetNotification(OrmsNotifyParam param) {}
    public long ormsSetSceneAction(OrmsSaParam param) { return 0L; }
}
