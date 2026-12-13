package io.sentry.util;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.util.c, reason: use source file name */
/* JADX INFO: compiled from: DebugMetaPropertiesApplier.java */
/* JADX INFO: loaded from: classes2.dex */
public final class DebugMetaPropertiesApplier {

    /* JADX INFO: renamed from: a */
    public static String f16010a = "sentry-debug-meta.properties";

    /* JADX INFO: renamed from: a */
    public static void m18529a(SentryOptions sentryOptions, List<Properties> list) {
        if (sentryOptions.getBundleIds().isEmpty()) {
            Iterator<Properties> it = list.iterator();
            while (it.hasNext()) {
                String property = it.next().getProperty("io.sentry.bundle-ids");
                sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Bundle IDs found: %s", property);
                if (property != null) {
                    for (String str : property.split(",", -1)) {
                        sentryOptions.addBundleId(str);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18530b(SentryOptions sentryOptions, List<Properties> list) {
        if (sentryOptions.getProguardUuid() == null) {
            Iterator<Properties> it = list.iterator();
            while (it.hasNext()) {
                String strM18532d = m18532d(it.next());
                if (strM18532d != null) {
                    sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Proguard UUID found: %s", strM18532d);
                    sentryOptions.setProguardUuid(strM18532d);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m18531c(SentryOptions sentryOptions, List<Properties> list) {
        if (list != null) {
            m18529a(sentryOptions, list);
            m18530b(sentryOptions, list);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m18532d(Properties properties) {
        return properties.getProperty("io.sentry.ProguardUuids");
    }
}
