package io.sentry.util;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.util.c, reason: use source file name */
/* JADX INFO: compiled from: DebugMetaPropertiesApplier.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DebugMetaPropertiesApplier {

    /* JADX INFO: renamed from: a */
    public static String f35862a = "sentry-debug-meta.properties";

    /* JADX INFO: renamed from: a */
    public static void m32709a(SentryOptions sentryOptions, List<Properties> list) {
        if (sentryOptions.getBundleIds().isEmpty()) {
            Iterator<Properties> it = list.iterator();
            while (it.hasNext()) {
                String property = it.next().getProperty("io.sentry.bundle-ids");
                sentryOptions.getLogger().mo30037c(SentryLevel.DEBUG, "Bundle IDs found: %s", property);
                if (property != null) {
                    for (String str : property.split(",", -1)) {
                        sentryOptions.addBundleId(str);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m32710b(SentryOptions sentryOptions, List<Properties> list) {
        if (sentryOptions.getProguardUuid() == null) {
            Iterator<Properties> it = list.iterator();
            while (it.hasNext()) {
                String strM32712d = m32712d(it.next());
                if (strM32712d != null) {
                    sentryOptions.getLogger().mo30037c(SentryLevel.DEBUG, "Proguard UUID found: %s", strM32712d);
                    sentryOptions.setProguardUuid(strM32712d);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m32711c(SentryOptions sentryOptions, List<Properties> list) {
        if (list != null) {
            m32709a(sentryOptions, list);
            m32710b(sentryOptions, list);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m32712d(Properties properties) {
        return properties.getProperty("io.sentry.ProguardUuids");
    }
}
