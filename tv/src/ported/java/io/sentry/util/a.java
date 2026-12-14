package io.sentry.util;

/** ClassLoaderUtils.java */
public final class a {
    public a() {}

    public static ClassLoader a(ClassLoader classLoader) {
        if (classLoader != null) {
            return classLoader;
        }
        return ClassLoader.getSystemClassLoader();
    }
}
