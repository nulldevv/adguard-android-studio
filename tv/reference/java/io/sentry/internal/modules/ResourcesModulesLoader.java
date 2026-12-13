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
/* JADX INFO: loaded from: classes2.dex */
public final class ResourcesModulesLoader extends ModulesLoader {

    /* JADX INFO: renamed from: d */
    public final ClassLoader f15507d;

    public ResourcesModulesLoader(ILogger iLogger) {
        this(iLogger, ResourcesModulesLoader.class.getClassLoader());
    }

    @Override // io.sentry.internal.modules.ModulesLoader
    /* JADX INFO: renamed from: b */
    public Map<String, String> mo16791b() {
        TreeMap treeMap = new TreeMap();
        try {
            InputStream resourceAsStream = this.f15507d.getResourceAsStream("sentry-external-modules.txt");
            try {
                if (resourceAsStream != null) {
                    Map<String, String> mapM17626c = m17626c(resourceAsStream);
                    resourceAsStream.close();
                    return mapM17626c;
                }
                this.f15504a.mo15857c(SentryLevel.INFO, "%s file was not found.", "sentry-external-modules.txt");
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
        } catch (IOException e9) {
            this.f15504a.mo15856b(SentryLevel.INFO, "Access to resources failed.", e9);
            return treeMap;
        } catch (SecurityException e10) {
            this.f15504a.mo15856b(SentryLevel.INFO, "Access to resources denied.", e10);
            return treeMap;
        }
    }

    public ResourcesModulesLoader(ILogger iLogger, ClassLoader classLoader) {
        super(iLogger);
        this.f15507d = ClassLoaderUtils.m18522a(classLoader);
    }
}
