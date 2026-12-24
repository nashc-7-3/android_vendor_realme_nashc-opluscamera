package com.oplus.app;

public class OPlusAccessControlManager {
    public static final int USER_CURRENT = -2;
    private static final OPlusAccessControlManager sInstance = new OPlusAccessControlManager();

    public static OPlusAccessControlManager getInstance() {
        return sInstance;
    }

    public boolean isEncryptPass(String pkg, int userId) {
        return true;
    }

    public boolean isEncryptedPackage(String pkg, int userId) {
        return false;
    }
}
