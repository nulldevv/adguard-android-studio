package e1;

/** FiltersUpdater.kt */
public final class a$c$a extends kotlin.jvm.internal.r implements B6.a {
    public final e1.a e;

    public a$c$a(e1.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        m6.n item = this.invokeTyped();
        return item;
    }

    public final m6.n invokeTyped() {
        F2.n item = e1.a.f();
        item.debug("Standard filters: pullMetadata via FLM");
        e1.a item2 = this.e;
        C.f item3 = e1.a.e(item2);
        item3.b();
        e1.a item4 = this.e;
        k0.a item5 = e1.a.g(item4);
        item5.q1();
        e1.a item6 = this.e;
        e1.a.b(item6);
        java.util.Map map = n6.L.h();
        e1.c item7 = new e1.c(map);
        Boolean item8 = Boolean.TRUE;
        return m6.t.a((Object) item7, (Object) item8);
    }
}
