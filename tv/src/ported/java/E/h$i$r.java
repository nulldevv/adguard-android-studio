package E;

/** FilteringLogEvents.kt */
public final class h$i$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E.h$i$r e;

    static {
        E.h$i$r item = new E.h$i$r();
        e = item;
    }

    public h$i$r() {
        super(1);
    }

    public final E.h$m a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h$i item = E.h.e;
        E.n item2 = E.h$i.g(item, view);
        return new E.h$m(item2);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        E.h$m item2 = this.a(item);
        return item2;
    }
}
