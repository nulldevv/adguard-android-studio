package io.sentry.config;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.config.c, reason: use source file name */
/* JADX INFO: compiled from: CompositePropertiesProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CompositePropertiesProvider implements PropertiesProvider {

    /* JADX INFO: renamed from: a */
    public final List<PropertiesProvider> f15373a;

    public CompositePropertiesProvider(List<PropertiesProvider> list) {
        this.f15373a = list;
    }

    @Override // io.sentry.config.PropertiesProvider
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo17460a(String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator<PropertiesProvider> it = this.f15373a.iterator();
        while (it.hasNext()) {
            concurrentHashMap.putAll(it.next().mo17460a(str));
        }
        return concurrentHashMap;
    }

    @Override // io.sentry.config.PropertiesProvider
    public String getProperty(String str) {
        Iterator<PropertiesProvider> it = this.f15373a.iterator();
        while (it.hasNext()) {
            String property = it.next().getProperty(str);
            if (property != null) {
                return property;
            }
        }
        return null;
    }
}
