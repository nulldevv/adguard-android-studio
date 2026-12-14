package e1;

/** FiltersUpdater.kt */
public final class a$b$a extends kotlin.jvm.internal.r implements B6.a {
    public final e1.a$b e;
    public final e1.a i;

    public a$b$a(e1.a$b item, e1.a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        m6.n item = this.invokeTyped();
        return item;
    }

    public final m6.n invokeTyped() {
        e1.a$b item = this.e;
        boolean flag = e1.a$b.W1(item);
        if (!flag) {
            F2.n item2 = e1.a.f();
            item2.debug("DNS filtering disabled, skipping DNS filters update");
            java.util.Map map = n6.L.h();
            e1.c item3 = new e1.c(map);
            Boolean item4 = Boolean.TRUE;
            return m6.t.a((Object) item3, (Object) item4);
        }
        F2.n item5 = e1.a.f();
        item5.debug("DNS filters: pullMetadata via FLM");
        e1.a item6 = this.i;
        C.f item7 = e1.a.e(item6);
        item7.a();
        e1.a item8 = this.i;
        k0.a item9 = e1.a.g(item8);
        item9.M1();
        e1.a item10 = this.i;
        e1.a.a(item10);
        java.util.Map map2 = n6.L.h();
        e1.c item11 = new e1.c(map2);
        Boolean item12 = Boolean.TRUE;
        return m6.t.a((Object) item11, (Object) item12);
    }
}
