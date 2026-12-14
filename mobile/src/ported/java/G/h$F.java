package G;

/** FilteringLogEvents.kt */
public final class h$F extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G.h e;

    public h$F(G.h item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h$i item = G.h.e;
        G.h item2 = this.e;
        G.h$g item3 = (G.h$g) item2;
        G.p item4 = item3.b();
        G.h$i.m(item, view, item4);
        G.h item5 = this.e;
        G.h$g item6 = (G.h$g) item5;
        java.util.EnumSet enumSet = item6.h();
        if (enumSet != null) {
            java.util.List list = f7.q.Z0((Iterable) enumSet);
            G.h$F$a item7 = G.h$F$a.e;
            view.h("requestBlockedReason", (Iterable) list, (kotlin.jvm.functions.Function2) item7);
            G.h item8 = this.e;
            G.h$g item9 = (G.h$g) item8;
            boolean flag = item9.f();
            Boolean item10 = Boolean.valueOf(flag);
            view.o("requestBlockedByBrowsingSecurityModule", item10);
            return;
        }
        G.h item11 = this.e;
        G.h$g item12 = (G.h$g) item11;
        boolean flag2 = item12.f();
        Boolean item13 = Boolean.valueOf(flag2);
        view.o("requestBlockedByBrowsingSecurityModule", item13);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
