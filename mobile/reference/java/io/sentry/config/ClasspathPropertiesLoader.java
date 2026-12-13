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
/* JADX INFO: loaded from: classes3.dex */
public final class ClasspathPropertiesLoader {

    /* JADX INFO: renamed from: a */
    public final String f35222a;

    /* JADX INFO: renamed from: b */
    public final ClassLoader f35223b;

    /* JADX INFO: renamed from: c */
    public final ILogger f35224c;

    public ClasspathPropertiesLoader(String str, ClassLoader classLoader, ILogger iLogger) {
        this.f35222a = str;
        this.f35223b = ClassLoaderUtils.m32702a(classLoader);
        this.f35224c = iLogger;
    }

    /* JADX INFO: renamed from: a */
    public Properties m31641a() {
        try {
            InputStream resourceAsStream = this.f35223b.getResourceAsStream(this.f35222a);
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
        } catch (IOException e10) {
            this.f35224c.mo30035a(SentryLevel.ERROR, e10, "Failed to load Sentry configuration from classpath resource: %s", this.f35222a);
            return null;
        }
    }

    public ClasspathPropertiesLoader(ILogger iLogger) {
        this("sentry.properties", ClasspathPropertiesLoader.class.getClassLoader(), iLogger);
    }
}
