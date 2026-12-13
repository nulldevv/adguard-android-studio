package io.sentry.config;

import io.sentry.util.Objects;
import io.sentry.util.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.config.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractPropertiesProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractPropertiesProvider implements PropertiesProvider {

    /* JADX INFO: renamed from: a */
    public final String f35220a;

    /* JADX INFO: renamed from: b */
    public final Properties f35221b;

    public AbstractPropertiesProvider(String str, Properties properties) {
        this.f35220a = (String) Objects.m32754c(str, "prefix is required");
        this.f35221b = (Properties) Objects.m32754c(properties, "properties are required");
    }

    @Override // io.sentry.config.PropertiesProvider
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo31640a(String str) {
        String str2 = this.f35220a + str + ".";
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f35221b.entrySet()) {
            if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                String str3 = (String) entry.getKey();
                if (str3.startsWith(str2)) {
                    map.put(str3.substring(str2.length()), StringUtils.m32782g((String) entry.getValue(), "\""));
                }
            }
        }
        return map;
    }

    @Override // io.sentry.config.PropertiesProvider
    public String getProperty(String str) {
        return StringUtils.m32782g(this.f35221b.getProperty(this.f35220a + str), "\"");
    }

    public AbstractPropertiesProvider(Properties properties) {
        this("", properties);
    }
}
