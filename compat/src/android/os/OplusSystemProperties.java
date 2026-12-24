package android.os;

import java.lang.reflect.Method;

public class OplusSystemProperties {
    private static Method sGet;
    private static Method sGetDef;
    private static Method sGetInt;
    private static Method sGetLong;
    private static Method sGetBoolean;

    static {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            sGet = cls.getMethod("get", String.class);
            sGetDef = cls.getMethod("get", String.class, String.class);
            sGetInt = cls.getMethod("getInt", String.class, int.class);
            sGetLong = cls.getMethod("getLong", String.class, long.class);
            sGetBoolean = cls.getMethod("getBoolean", String.class, boolean.class);
        } catch (Throwable ignored) {
        }
    }

    public static String get(String key) {
        try {
            if (sGet != null) {
                Object val = sGet.invoke(null, key);
                if (val instanceof String) {
                    return (String) val;
                }
            }
        } catch (Throwable ignored) {
        }
        return "";
    }

    public static String get(String key, String def) {
        try {
            if (sGetDef != null) {
                Object val = sGetDef.invoke(null, key, def);
                if (val instanceof String) {
                    return (String) val;
                }
            }
        } catch (Throwable ignored) {
        }
        return def;
    }

    public static int getInt(String key, int def) {
        try {
            if (sGetInt != null) {
                Object val = sGetInt.invoke(null, key, def);
                if (val instanceof Integer) {
                    return (Integer) val;
                }
            }
        } catch (Throwable ignored) {
        }
        return def;
    }

    public static long getLong(String key, long def) {
        try {
            if (sGetLong != null) {
                Object val = sGetLong.invoke(null, key, def);
                if (val instanceof Long) {
                    return (Long) val;
                }
            }
        } catch (Throwable ignored) {
        }
        return def;
    }

    public static boolean getBoolean(String key, boolean def) {
        try {
            if (sGetBoolean != null) {
                Object val = sGetBoolean.invoke(null, key, def);
                if (val instanceof Boolean) {
                    return (Boolean) val;
                }
            }
        } catch (Throwable ignored) {
        }
        return def;
    }
}
