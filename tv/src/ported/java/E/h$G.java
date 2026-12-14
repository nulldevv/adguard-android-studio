package E;

/** FilteringLogEvents.kt */
public final class h$G extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E.h e;

    public h$G(E.h item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h$i item = E.h.e;
        E.h item2 = this.e;
        E.h$b item3 = (E.h$b) item2;
        E.n item4 = item3.a();
        E.h$i.m(item, view, item4);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
