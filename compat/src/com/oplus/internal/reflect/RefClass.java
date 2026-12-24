package com.oplus.internal.reflect;

public final class RefClass {
    public static Class<?> load(Class<?> mappingClass, String className) {
        try {
            return load(mappingClass, Class.forName(className));
        } catch (Throwable ignored) {
            return null;
        }
    }

    public static Class<?> load(Class<?> mappingClass, Class<?> realClass) {
        return realClass;
    }
}
