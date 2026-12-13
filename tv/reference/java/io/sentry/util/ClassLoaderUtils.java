package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.a, reason: use source file name */
/* JADX INFO: compiled from: ClassLoaderUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ClassLoaderUtils {
    /* JADX INFO: renamed from: a */
    public static ClassLoader m18522a(ClassLoader classLoader) {
        return classLoader == null ? ClassLoader.getSystemClassLoader() : classLoader;
    }
}
