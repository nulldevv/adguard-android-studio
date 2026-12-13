package io.sentry.config;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.util.ClassLoaderUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.config.b, reason: use source file name */
/* JADX INFO: compiled from: ClasspathPropertiesLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ClasspathPropertiesLoader {

    /* JADX INFO: renamed from: a */
    public final String f15370a;

    /* JADX INFO: renamed from: b */
    public final ClassLoader f15371b;

    /* JADX INFO: renamed from: c */
    public final ILogger f15372c;

    public ClasspathPropertiesLoader(String str, ClassLoader classLoader, ILogger iLogger) {
        this.f15370a = str;
        this.f15371b = ClassLoaderUtils.m18522a(classLoader);
        this.f15372c = iLogger;
    }

    /* JADX INFO: renamed from: a */
    public Properties m17461a() {
        try {
            InputStream resourceAsStream = this.f15371b.getResourceAsStream(this.f15370a);
            if (resourceAsStream == null) {
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                return null;
            }
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(resourceAsStream);
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    bufferedInputStream.close();
                    resourceAsStream.close();
                    return properties;
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    resourceAsStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException e9) {
            this.f15372c.mo15855a(SentryLevel.ERROR, e9, "Failed to load Sentry configuration from classpath resource: %s", this.f15370a);
            return null;
        }
    }

    public ClasspathPropertiesLoader(ILogger iLogger) {
        this("sentry.properties", ClasspathPropertiesLoader.class.getClassLoader(), iLogger);
    }
}
