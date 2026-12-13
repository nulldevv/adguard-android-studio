package io.sentry.internal.modules;

import io.sentry.ILogger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: io.sentry.internal.modules.a, reason: use source file name */
/* JADX INFO: compiled from: CompositeModulesLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CompositeModulesLoader extends ModulesLoader {

    /* JADX INFO: renamed from: d */
    public final List<IModulesLoader> f35349d;

    public CompositeModulesLoader(List<IModulesLoader> list, ILogger iLogger) {
        super(iLogger);
        this.f35349d = list;
    }

    @Override // io.sentry.internal.modules.ModulesLoader
    /* JADX INFO: renamed from: b */
    public Map<String, String> mo30971b() {
        TreeMap treeMap = new TreeMap();
        Iterator<IModulesLoader> it = this.f35349d.iterator();
        while (it.hasNext()) {
            Map<String, String> mapMo31800a = it.next().mo31800a();
            if (mapMo31800a != null) {
                treeMap.putAll(mapMo31800a);
            }
        }
        return treeMap;
    }
}
