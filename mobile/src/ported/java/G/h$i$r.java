package G;

/** FilteringLogEvents.kt */
public final class h$i$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G.h$i$r e;

    static {
        G.h$i$r item = new G.h$i$r();
        e = item;
    }

    public h$i$r() {
        super(1);
    }

    public final G.h$m a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h$i item = G.h.e;
        G.p item2 = G.h$i.g(item, view);
        return new G.h$m(item2);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        G.h$m item2 = this.a(item);
        return item2;
    }
}
