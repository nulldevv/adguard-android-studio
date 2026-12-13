package io.sentry.config;

import io.sentry.util.Objects;
import io.sentry.util.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.config.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractPropertiesProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractPropertiesProvider implements PropertiesProvider {

    /* JADX INFO: renamed from: a */
    public final String f15368a;

    /* JADX INFO: renamed from: b */
    public final Properties f15369b;

    public AbstractPropertiesProvider(String str, Properties properties) {
        this.f15368a = (String) Objects.m18574c(str, "prefix is required");
        this.f15369b = (Properties) Objects.m18574c(properties, "properties are required");
    }

    @Override // io.sentry.config.PropertiesProvider
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo17460a(String str) {
        String str2 = this.f15368a + str + ".";
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f15369b.entrySet()) {
            if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                String str3 = (String) entry.getKey();
                if (str3.startsWith(str2)) {
                    map.put(str3.substring(str2.length()), StringUtils.m18602g((String) entry.getValue(), "\""));
                }
            }
        }
        return map;
    }

    @Override // io.sentry.config.PropertiesProvider
    public String getProperty(String str) {
        return StringUtils.m18602g(this.f15369b.getProperty(this.f15368a + str), "\"");
    }

    public AbstractPropertiesProvider(Properties properties) {
        this("", properties);
    }
}
