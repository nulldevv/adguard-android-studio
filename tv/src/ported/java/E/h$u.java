package E;

/** FilteringLogEvents.kt */
public final class h$u extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E.h e;

    public h$u(E.h item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h$i item = E.h.e;
        E.h item2 = this.e;
        E.h$l item3 = (E.h$l) item2;
        E.n item4 = item3.b();
        E.h$i.m(item, view, item4);
        E.h item5 = this.e;
        E.h$l item6 = (E.h$l) item5;
        java.util.EnumSet enumSet = item6.a();
        if (enumSet != null) {
            java.util.List list = n6.q.Z0((Iterable) enumSet);
            E.h$u$a item7 = E.h$u$a.e;
            view.e("requestFailedReason", (Iterable) list, (kotlin.jvm.functions.Function2) item7);
            return;
        }
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
