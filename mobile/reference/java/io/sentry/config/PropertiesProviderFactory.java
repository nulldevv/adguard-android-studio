package io.sentry.config;

import io.sentry.SystemOutLogger;
import java.util.ArrayList;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.config.g, reason: use source file name */
/* JADX INFO: compiled from: PropertiesProviderFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class PropertiesProviderFactory {
    /* JADX INFO: renamed from: a */
    public static PropertiesProvider m31649a() {
        Properties propertiesM31643a;
        Properties propertiesM31643a2;
        SystemOutLogger systemOutLogger = new SystemOutLogger();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SystemPropertyPropertiesProvider());
        arrayList.add(new EnvironmentVariablePropertiesProvider());
        String property = System.getProperty("sentry.properties.file");
        if (property != null && (propertiesM31643a2 = new FilesystemPropertiesLoader(property, systemOutLogger).m31643a()) != null) {
            arrayList.add(new SimplePropertiesProvider(propertiesM31643a2));
        }
        String str = System.getenv("SENTRY_PROPERTIES_FILE");
        if (str != null && (propertiesM31643a = new FilesystemPropertiesLoader(str, systemOutLogger).m31643a()) != null) {
            arrayList.add(new SimplePropertiesProvider(propertiesM31643a));
        }
        Properties propertiesM31641a = new ClasspathPropertiesLoader(systemOutLogger).m31641a();
        if (propertiesM31641a != null) {
            arrayList.add(new SimplePropertiesProvider(propertiesM31641a));
        }
        Properties propertiesM31643a3 = new FilesystemPropertiesLoader("sentry.properties", systemOutLogger).m31643a();
        if (propertiesM31643a3 != null) {
            arrayList.add(new SimplePropertiesProvider(propertiesM31643a3));
        }
        return new CompositePropertiesProvider(arrayList);
    }
}
