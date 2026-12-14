package E;

/** FilteringLogEvents.kt */
public final class h$i$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E.h$i$b e;

    static {
        E.h$i$b item = new E.h$i$b();
        e = item;
    }

    public h$i$b() {
        super(1);
    }

    public final E.h$q a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h$i item = E.h.e;
        E.n item2 = E.h$i.g(item, view);
        return new E.h$q(item2);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        E.h$q item2 = this.a(item);
        return item2;
    }
}
