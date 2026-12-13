package io.sentry.internal.modules;

import io.sentry.ILogger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: io.sentry.internal.modules.a, reason: use source file name */
/* JADX INFO: compiled from: CompositeModulesLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CompositeModulesLoader extends ModulesLoader {

    /* JADX INFO: renamed from: d */
    public final List<IModulesLoader> f15497d;

    public CompositeModulesLoader(List<IModulesLoader> list, ILogger iLogger) {
        super(iLogger);
        this.f15497d = list;
    }

    @Override // io.sentry.internal.modules.ModulesLoader
    /* JADX INFO: renamed from: b */
    public Map<String, String> mo16791b() {
        TreeMap treeMap = new TreeMap();
        Iterator<IModulesLoader> it = this.f15497d.iterator();
        while (it.hasNext()) {
            Map<String, String> mapMo17620a = it.next().mo17620a();
            if (mapMo17620a != null) {
                treeMap.putAll(mapMo17620a);
            }
        }
        return treeMap;
    }
}
