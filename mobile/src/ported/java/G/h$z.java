package G;

/** FilteringLogEvents.kt */
public final class h$z extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G.h e;

    public h$z(G.h item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h$i item = G.h.e;
        G.h item2 = this.e;
        G.h$p item3 = (G.h$p) item2;
        G.a item4 = item3.b();
        G.h$i.h(item, view, item4);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
