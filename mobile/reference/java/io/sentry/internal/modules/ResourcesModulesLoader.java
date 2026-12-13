package io.sentry.internal.modules;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.util.ClassLoaderUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: io.sentry.internal.modules.f, reason: use source file name */
/* JADX INFO: compiled from: ResourcesModulesLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ResourcesModulesLoader extends ModulesLoader {

    /* JADX INFO: renamed from: d */
    public final ClassLoader f35359d;

    public ResourcesModulesLoader(ILogger iLogger) {
        this(iLogger, ResourcesModulesLoader.class.getClassLoader());
    }

    @Override // io.sentry.internal.modules.ModulesLoader
    /* JADX INFO: renamed from: b */
    public Map<String, String> mo30971b() {
        TreeMap treeMap = new TreeMap();
        try {
            InputStream resourceAsStream = this.f35359d.getResourceAsStream("sentry-external-modules.txt");
            try {
                if (resourceAsStream != null) {
                    Map<String, String> mapM31806c = m31806c(resourceAsStream);
                    resourceAsStream.close();
                    return mapM31806c;
                }
                this.f35356a.mo30037c(SentryLevel.INFO, "%s file was not found.", "sentry-external-modules.txt");
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                return treeMap;
            } catch (Throwable th) {
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e10) {
            this.f35356a.mo30036b(SentryLevel.INFO, "Access to resources failed.", e10);
            return treeMap;
        } catch (SecurityException e11) {
            this.f35356a.mo30036b(SentryLevel.INFO, "Access to resources denied.", e11);
            return treeMap;
        }
    }

    public ResourcesModulesLoader(ILogger iLogger, ClassLoader classLoader) {
        super(iLogger);
        this.f35359d = ClassLoaderUtils.m32702a(classLoader);
    }
}
