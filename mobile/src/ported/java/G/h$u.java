package G;

/** FilteringLogEvents.kt */
public final class h$u extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G.h e;

    public h$u(G.h item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h$i item = G.h.e;
        G.h item2 = this.e;
        G.h$l item3 = (G.h$l) item2;
        G.p item4 = item3.b();
        G.h$i.m(item, view, item4);
        G.h item5 = this.e;
        G.h$l item6 = (G.h$l) item5;
        java.util.EnumSet enumSet = item6.f();
        if (enumSet != null) {
            java.util.List list = f7.q.Z0((Iterable) enumSet);
            G.h$u$a item7 = G.h$u$a.e;
            view.h("requestFailedReason", (Iterable) list, (kotlin.jvm.functions.Function2) item7);
            return;
        }
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
