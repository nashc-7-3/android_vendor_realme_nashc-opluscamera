package com.oplus.util;

public class OplusTypeCastingHelper {
    @SuppressWarnings("unchecked")
    public static <T> T typeCasting(Class<T> type, Object obj) {
        if (type != null && type.isInstance(obj)) {
            return (T) obj;
        }
        return null;
    }
}
