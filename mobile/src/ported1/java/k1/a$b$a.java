package k1;

/** FiltersUpdater.kt */
public final class a$b$a extends kotlin.jvm.internal.r implements t7.a {
    public final k1.a$b e;
    public final k1.a i;

    public a$b$a(k1.a$b item, k1.a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final e7.n invokeTyped() {
        k1.a$b item = this.e;
        boolean flag = k1.a$b.O2(item);
        if (!flag) {
            C3.n item2 = k1.a.f();
            item2.debug("DNS filtering disabled, skipping DNS filters update");
            java.util.Map map = f7.L.h();
            k1.c item3 = new k1.c(map);
            Boolean item4 = Boolean.TRUE;
            return e7.t.a((Object) item3, (Object) item4);
        }
        C3.n item5 = k1.a.f();
        item5.debug("DNS filters: pullMetadata via FLM");
        k1.a item6 = this.i;
        E.f item7 = k1.a.e(item6);
        item7.a();
        k1.a item8 = this.i;
        p0.a item9 = k1.a.g(item8);
        item9.hb();
        k1.a item10 = this.i;
        k1.a.a(item10);
        java.util.Map map2 = f7.L.h();
        k1.c item11 = new k1.c(map2);
        Boolean item12 = Boolean.TRUE;
        return e7.t.a((Object) item11, (Object) item12);
    }

    public Object invoke() {
        e7.n item = this.invokeTyped();
        return item;
    }
}
