package f7;

/** MapsJVM.kt */
public class N extends f7.M {
    public N() {
        super();
    }

    public static java.util.Map b(java.util.Map builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        g7.d item = (g7.d) builder;
        return item.l();
    }

    public static java.util.Map c() {
        g7.d item = new g7.d();
        return item;
    }

    public static int d(int value) {
        if (value >= 0) {
            if (value >= 3) {
                if (value >= 0x40000000) {
                    return 0x7fffffff;
                }
                float value2 = (float) value;
                float value3 = (value2 / 0.75f);
                float value4 = (value3 + 1.0f);
                int value5 = (int) value4;
                return value5;
            }
            int value6 = (value + 1);
            return value6;
        }
        return value;
    }

    public static java.util.Map e(e7.n pair) {
        kotlin.jvm.internal.p.g((Object) pair, "pair");
        Object object = pair.c();
        Object object2 = pair.d();
        java.util.Map map = java.util.Collections.singletonMap(object, object2);
        kotlin.jvm.internal.p.f((Object) map, "singletonMap(...)");
        return map;
    }

    public static final java.util.Map f(java.util.Map map) {
        kotlin.jvm.internal.p.g((Object) map, "<this>");
        java.util.Set set = map.entrySet();
        java.util.Iterator iterator = set.iterator();
        Object object = iterator.next();
        java.util.Map.Entry entry = (java.util.Map.Entry) object;
        Object object2 = entry.getKey();
        Object object3 = entry.getValue();
        java.util.Map map2 = java.util.Collections.singletonMap(object2, object3);
        kotlin.jvm.internal.p.f((Object) map2, "with(...)");
        return map2;
    }

    public static java.util.SortedMap g(java.util.Map map, java.util.Comparator comparator) {
        kotlin.jvm.internal.p.g((Object) map, "<this>");
        kotlin.jvm.internal.p.g((Object) comparator, "comparator");
        java.util.TreeMap treeMap = new java.util.TreeMap(comparator);
        treeMap.putAll(map);
        return treeMap;
    }
}
