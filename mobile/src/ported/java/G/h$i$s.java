package G;

/** FilteringLogEvents.kt */
public final class h$i$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G.h$i$s e;

    static {
        G.h$i$s item = new G.h$i$s();
        e = item;
    }

    public h$i$s() {
        super(1);
    }

    public final G.h$j a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h$i item = G.h.e;
        G.p item2 = G.h$i.g(item, view);
        return new G.h$j(item2);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        G.h$j item2 = this.a(item);
        return item2;
    }
}
