package E;

/** FilteringLogEvents.kt */
public final class h$y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E.h e;

    public h$y(E.h item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h$i item = E.h.e;
        E.h item2 = this.e;
        E.h$a item3 = (E.h$a) item2;
        E.a item4 = item3.a();
        E.h$i.h(item, view, item4);
        E.h item5 = this.e;
        E.h$a item6 = (E.h$a) item5;
        java.util.Map map = item6.b();
        E.h$i.l(item, view, "rules", map);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
