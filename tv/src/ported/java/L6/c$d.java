package L6;

/** caches.kt */
public final class c$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final L6.c$d e;

    static {
        L6.c$d item = new L6.c$d();
        e = item;
    }

    public c$d() {
        super(1);
    }

    public final L6.k a(Class it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        return new L6.k(it);
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        L6.k item = this.a(type);
        return item;
    }
}
