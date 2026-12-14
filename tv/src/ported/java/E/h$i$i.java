package E;

/** FilteringLogEvents.kt */
public final class h$i$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E.h$i$i e;

    static {
        E.h$i$i item = new E.h$i$i();
        e = item;
    }

    public h$i$i() {
        super(1);
    }

    public final E.h$p a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h$i item = E.h.e;
        E.a item2 = E.h$i.c(item, view);
        return new E.h$p(item2);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        E.h$p item2 = this.a(item);
        return item2;
    }
}
