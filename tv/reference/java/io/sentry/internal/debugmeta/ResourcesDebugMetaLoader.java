package io.sentry.internal.debugmeta;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.util.ClassLoaderUtils;
import io.sentry.util.DebugMetaPropertiesApplier;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.internal.debugmeta.c, reason: use source file name */
/* JADX INFO: compiled from: ResourcesDebugMetaLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ResourcesDebugMetaLoader implements IDebugMetaLoader {

    /* JADX INFO: renamed from: a */
    public final ILogger f15490a;

    /* JADX INFO: renamed from: b */
    public final ClassLoader f15491b;

    public ResourcesDebugMetaLoader(ILogger iLogger) {
        this(iLogger, ResourcesDebugMetaLoader.class.getClassLoader());
    }

    @Override // io.sentry.internal.debugmeta.IDebugMetaLoader
    /* JADX INFO: renamed from: a */
    public List<Properties> mo16749a() {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = this.f15491b.getResources(DebugMetaPropertiesApplier.f16010a);
            while (resources.hasMoreElements()) {
                URL urlNextElement = resources.nextElement();
                try {
                    InputStream inputStreamOpenStream = urlNextElement.openStream();
                    try {
                        Properties properties = new Properties();
                        properties.load(inputStreamOpenStream);
                        arrayList.add(properties);
                        this.f15490a.mo15857c(SentryLevel.INFO, "Debug Meta Data Properties loaded from %s", urlNextElement);
                        if (inputStreamOpenStream != null) {
                            inputStreamOpenStream.close();
                        }
                    } catch (Throwable th) {
                        if (inputStreamOpenStream != null) {
                            try {
                                inputStreamOpenStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (RuntimeException e9) {
                    this.f15490a.mo15855a(SentryLevel.ERROR, e9, "%s file is malformed.", urlNextElement);
                }
            }
        } catch (IOException e10) {
            this.f15490a.mo15855a(SentryLevel.ERROR, e10, "Failed to load %s", DebugMetaPropertiesApplier.f16010a);
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        this.f15490a.mo15857c(SentryLevel.INFO, "No %s file was found.", DebugMetaPropertiesApplier.f16010a);
        return null;
    }

    public ResourcesDebugMetaLoader(ILogger iLogger, ClassLoader classLoader) {
        this.f15490a = iLogger;
        this.f15491b = ClassLoaderUtils.m18522a(classLoader);
    }
}
