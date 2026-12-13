package io.sentry.config;

import io.sentry.util.StringUtils;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.config.d, reason: use source file name */
/* JADX INFO: compiled from: EnvironmentVariablePropertiesProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class EnvironmentVariablePropertiesProvider implements PropertiesProvider {
    @Override // io.sentry.config.PropertiesProvider
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo31640a(String str) {
        String strM32782g;
        String str2 = m31642g(str) + "_";
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, String> entry : System.getenv().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith(str2) && (strM32782g = StringUtils.m32782g(entry.getValue(), "\"")) != null) {
                concurrentHashMap.put(key.substring(str2.length()).toLowerCase(Locale.ROOT), strM32782g);
            }
        }
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: g */
    public final String m31642g(String str) {
        return "SENTRY_" + str.replace(".", "_").replace("-", "_").toUpperCase(Locale.ROOT);
    }

    @Override // io.sentry.config.PropertiesProvider
    public String getProperty(String str) {
        return StringUtils.m32782g(System.getenv(m31642g(str)), "\"");
    }
}
