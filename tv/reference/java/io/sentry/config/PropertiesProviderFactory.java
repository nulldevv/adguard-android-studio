package io.sentry.config;

import io.sentry.SystemOutLogger;
import java.util.ArrayList;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.config.g, reason: use source file name */
/* JADX INFO: compiled from: PropertiesProviderFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class PropertiesProviderFactory {
    /* JADX INFO: renamed from: a */
    public static PropertiesProvider m17469a() {
        Properties propertiesM17463a;
        Properties propertiesM17463a2;
        SystemOutLogger systemOutLogger = new SystemOutLogger();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SystemPropertyPropertiesProvider());
        arrayList.add(new EnvironmentVariablePropertiesProvider());
        String property = System.getProperty("sentry.properties.file");
        if (property != null && (propertiesM17463a2 = new FilesystemPropertiesLoader(property, systemOutLogger).m17463a()) != null) {
            arrayList.add(new SimplePropertiesProvider(propertiesM17463a2));
        }
        String str = System.getenv("SENTRY_PROPERTIES_FILE");
        if (str != null && (propertiesM17463a = new FilesystemPropertiesLoader(str, systemOutLogger).m17463a()) != null) {
            arrayList.add(new SimplePropertiesProvider(propertiesM17463a));
        }
        Properties propertiesM17461a = new ClasspathPropertiesLoader(systemOutLogger).m17461a();
        if (propertiesM17461a != null) {
            arrayList.add(new SimplePropertiesProvider(propertiesM17461a));
        }
        Properties propertiesM17463a3 = new FilesystemPropertiesLoader("sentry.properties", systemOutLogger).m17463a();
        if (propertiesM17463a3 != null) {
            arrayList.add(new SimplePropertiesProvider(propertiesM17463a3));
        }
        return new CompositePropertiesProvider(arrayList);
    }
}
