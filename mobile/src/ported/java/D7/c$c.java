package D7;

/** caches.kt */
public final class c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final D7.c$c e;

    static {
        D7.c$c item = new D7.c$c();
        e = item;
    }

    public c$c() {
        super(1);
    }

    public final A7.n a(Class it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        D7.k item = D7.c.a(it);
        java.util.List list = f7.q.m();
        java.util.List list2 = f7.q.m();
        return B7.e.b((A7.d) item, list, true, list2);
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        A7.n item = this.a(type);
        return item;
    }
}
