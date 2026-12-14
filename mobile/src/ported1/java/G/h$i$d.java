package G;

/** FilteringLogEvents.kt */
public final class h$i$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G.h$i$d e;

    static {
        G.h$i$d item = new G.h$i$d();
        e = item;
    }

    public h$i$d() {
        super(1);
    }

    public final G.h$o a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h$i item = G.h.e;
        return G.h$i.s(item, view);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        G.h$o item2 = this.a(item);
        return item2;
    }
}
