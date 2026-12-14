package D7;

/** caches.kt */
public final class c$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final D7.c$d e;

    static {
        D7.c$d item = new D7.c$d();
        e = item;
    }

    public c$d() {
        super(1);
    }

    public final D7.k a(Class it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        return new D7.k(it);
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        D7.k item = this.a(type);
        return item;
    }
}
