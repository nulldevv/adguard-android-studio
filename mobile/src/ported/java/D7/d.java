package D7;

/** CacheByClass.kt */
public final class d extends D7.a {
    public final kotlin.jvm.functions.Function1 a;
    public final java.util.concurrent.ConcurrentHashMap b;

    public d(kotlin.jvm.functions.Function1 compute) {
        super();
        kotlin.jvm.internal.p.g((Object) compute, "compute");
        this.a = compute;
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = new java.util.concurrent.ConcurrentHashMap();
        this.b = concurrentHashMap;
    }

    public Object a(Class key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = this.b;
        Object object = ((java.util.Map) concurrentHashMap).get((Object) key);
        if (object != null) {
            return object;
        }
        kotlin.jvm.functions.Function1 function1 = this.a;
        Object object2 = function1.invoke((Object) key);
        Object object3 = ((java.util.concurrent.ConcurrentMap) concurrentHashMap).putIfAbsent((Object) key, object2);
        if (object3 != null) {
            return object3;
        }
        return object2;
    }
}
