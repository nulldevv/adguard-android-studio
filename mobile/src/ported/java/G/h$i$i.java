package G;

/** FilteringLogEvents.kt */
public final class h$i$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G.h$i$i e;

    static {
        G.h$i$i item = new G.h$i$i();
        e = item;
    }

    public h$i$i() {
        super(1);
    }

    public final G.h$p a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h$i item = G.h.e;
        G.a item2 = G.h$i.c(item, view);
        return new G.h$p(item2);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        G.h$p item2 = this.a(item);
        return item2;
    }
}
