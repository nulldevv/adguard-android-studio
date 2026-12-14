package D7;

/** caches.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final D7.c$b e;

    static {
        D7.c$b item = new D7.c$b();
        e = item;
    }

    public c$b() {
        super(1);
    }

    public final java.util.concurrent.ConcurrentHashMap a(Class it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        return new java.util.concurrent.ConcurrentHashMap();
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = this.a(type);
        return concurrentHashMap;
    }
}
