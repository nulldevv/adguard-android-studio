package o2;

/** CatalogGenerations.kt */
public final class j {
    public final java.util.concurrent.ConcurrentHashMap a;

    public j() {
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = new java.util.concurrent.ConcurrentHashMap();
        this.a = concurrentHashMap;
    }

    public static Long a(kotlin.jvm.functions.Function2 function2, Object object, Object object2) {
        return o2.j.c(function2, object, object2);
    }

    public static final Long c(kotlin.jvm.functions.Function2 function2, Object object, Object object2) {
        kotlin.jvm.internal.p.g((Object) function2, "$tmp0");
        Object object3 = function2.invoke(object, object2);
        return (Long) object3;
    }

    public final void b(o2.A0 key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = this.a;
        Long item = Long.valueOf(1L);
        o2.j$a item2 = o2.j$a.e;
        o2.i item3 = new o2.i((kotlin.jvm.functions.Function2) item2);
        concurrentHashMap.merge((Object) key, (Object) item, (java.util.function.BiFunction) item3);
    }

    public final long d(o2.A0 key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = this.a;
        Object object = concurrentHashMap.get((Object) key);
        Long item = (Long) object;
        if (item != null) {
            return item.longValue();
        }
        return 0L;
    }
}
