package L6;

/** caches.kt */
public final class c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final L6.c$c e;

    static {
        L6.c$c item = new L6.c$c();
        e = item;
    }

    public c$c() {
        super(1);
    }

    public final I6.n a(Class it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        L6.k item = L6.c.a(it);
        java.util.List list = n6.q.m();
        java.util.List list2 = n6.q.m();
        return J6.e.b((I6.d) item, list, true, list2);
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        I6.n item = this.a(type);
        return item;
    }
}
