package E;

/** FilteringLogEvents.kt */
public final class h$i$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E.h$i$s e;

    static {
        E.h$i$s item = new E.h$i$s();
        e = item;
    }

    public h$i$s() {
        super(1);
    }

    public final E.h$j a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h$i item = E.h.e;
        E.n item2 = E.h$i.g(item, view);
        return new E.h$j(item2);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        E.h$j item2 = this.a(item);
        return item2;
    }
}
