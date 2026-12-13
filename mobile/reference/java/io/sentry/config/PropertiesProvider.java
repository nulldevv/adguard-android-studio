package io.sentry.config;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.config.f, reason: use source file name */
/* JADX INFO: compiled from: PropertiesProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public interface PropertiesProvider {
    /* JADX INFO: renamed from: a */
    Map<String, String> mo31640a(String str);

    /* JADX INFO: renamed from: b */
    default Boolean m31644b(String str) {
        String property = getProperty(str);
        if (property != null) {
            return Boolean.valueOf(property);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    default Long m31645c(String str) {
        String property = getProperty(str);
        if (property != null) {
            try {
                return Long.valueOf(property);
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    default Double m31646d(String str) {
        String property = getProperty(str);
        if (property != null) {
            try {
                return Double.valueOf(property);
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    default String m31647e(String str, String str2) {
        String property = getProperty(str);
        return property != null ? property : str2;
    }

    /* JADX INFO: renamed from: f */
    default List<String> m31648f(String str) {
        String property = getProperty(str);
        return property != null ? Arrays.asList(property.split(",")) : Collections.emptyList();
    }

    String getProperty(String str);
}
