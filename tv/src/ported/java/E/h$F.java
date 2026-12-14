package E;

/** FilteringLogEvents.kt */
public final class h$F extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E.h e;

    public h$F(E.h item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h$i item = E.h.e;
        E.h item2 = this.e;
        E.h$g item3 = (E.h$g) item2;
        E.n item4 = item3.c();
        E.h$i.m(item, view, item4);
        E.h item5 = this.e;
        E.h$g item6 = (E.h$g) item5;
        java.util.EnumSet enumSet = item6.b();
        if (enumSet != null) {
            java.util.List list = n6.q.Z0((Iterable) enumSet);
            E.h$F$a item7 = E.h$F$a.e;
            view.e("requestBlockedReason", (Iterable) list, (kotlin.jvm.functions.Function2) item7);
            E.h item8 = this.e;
            E.h$g item9 = (E.h$g) item8;
            boolean flag = item9.a();
            Boolean item10 = Boolean.valueOf(flag);
            view.l("requestBlockedByBrowsingSecurityModule", item10);
            return;
        }
        E.h item11 = this.e;
        E.h$g item12 = (E.h$g) item11;
        boolean flag2 = item12.a();
        Boolean item13 = Boolean.valueOf(flag2);
        view.l("requestBlockedByBrowsingSecurityModule", item13);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
