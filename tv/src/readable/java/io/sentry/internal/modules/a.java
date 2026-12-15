package io.sentry.internal.modules;

import io.sentry.ILogger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** CompositeModulesLoader.java */
public final class a extends d {
    public final List d;

    public a(List list, ILogger iLogger) {
        super(iLogger);
        this.d = list;
    }

    public Map b() {
        TreeMap treeMap = new TreeMap();
        Iterator iterator = this.d.iterator();

        while (iterator.hasNext()) {
            Map map = ((b)iterator.next()).a();
            if (map != null) {
                treeMap.putAll(map);
            }
        }

        return treeMap;
    }
}
