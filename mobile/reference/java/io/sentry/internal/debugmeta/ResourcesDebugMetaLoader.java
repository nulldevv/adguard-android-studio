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
/* JADX INFO: loaded from: classes3.dex */
public final class ResourcesDebugMetaLoader implements IDebugMetaLoader {

    /* JADX INFO: renamed from: a */
    public final ILogger f35342a;

    /* JADX INFO: renamed from: b */
    public final ClassLoader f35343b;

    public ResourcesDebugMetaLoader(ILogger iLogger) {
        this(iLogger, ResourcesDebugMetaLoader.class.getClassLoader());
    }

    @Override // io.sentry.internal.debugmeta.IDebugMetaLoader
    /* JADX INFO: renamed from: a */
    public List<Properties> mo30929a() {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = this.f35343b.getResources(DebugMetaPropertiesApplier.f35862a);
            while (resources.hasMoreElements()) {
                URL urlNextElement = resources.nextElement();
                try {
                    InputStream inputStreamOpenStream = urlNextElement.openStream();
                    try {
                        Properties properties = new Properties();
                        properties.load(inputStreamOpenStream);
                        arrayList.add(properties);
                        this.f35342a.mo30037c(SentryLevel.INFO, "Debug Meta Data Properties loaded from %s", urlNextElement);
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
                } catch (RuntimeException e10) {
                    this.f35342a.mo30035a(SentryLevel.ERROR, e10, "%s file is malformed.", urlNextElement);
                }
            }
        } catch (IOException e11) {
            this.f35342a.mo30035a(SentryLevel.ERROR, e11, "Failed to load %s", DebugMetaPropertiesApplier.f35862a);
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        this.f35342a.mo30037c(SentryLevel.INFO, "No %s file was found.", DebugMetaPropertiesApplier.f35862a);
        return null;
    }

    public ResourcesDebugMetaLoader(ILogger iLogger, ClassLoader classLoader) {
        this.f35342a = iLogger;
        this.f35343b = ClassLoaderUtils.m32702a(classLoader);
    }
}
