package k1;

/** FiltersUpdater.kt */
public final class a$c$a extends kotlin.jvm.internal.r implements t7.a {
    public final k1.a e;

    public a$c$a(k1.a item) {
        super(0);
        this.e = item;
    }

    public final e7.n invokeTyped() {
        C3.n item = k1.a.f();
        item.debug("Standard filters: pullMetadata via FLM");
        k1.a item2 = this.e;
        E.f item3 = k1.a.e(item2);
        item3.b();
        k1.a item4 = this.e;
        p0.a item5 = k1.a.g(item4);
        item5.k8();
        k1.a item6 = this.e;
        k1.a.b(item6);
        java.util.Map map = f7.L.h();
        k1.c item7 = new k1.c(map);
        Boolean item8 = Boolean.TRUE;
        return e7.t.a((Object) item7, (Object) item8);
    }

    public Object invoke() {
        e7.n item = this.invokeTyped();
        return item;
    }
}
