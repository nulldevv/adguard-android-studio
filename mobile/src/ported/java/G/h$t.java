package G;

/** FilteringLogEvents.kt */
public final class h$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G.h e;

    public h$t(G.h item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h$i item = G.h.e;
        G.h item2 = this.e;
        G.h$q item3 = (G.h$q) item2;
        G.p item4 = item3.b();
        G.h$i.m(item, view, item4);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
