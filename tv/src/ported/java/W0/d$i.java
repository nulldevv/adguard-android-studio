package W0;

/** StatisticsManager.kt */
public final class d$i extends kotlin.jvm.internal.r implements B6.a {
    public final W0.d e;
    public final Object i;

    public d$i(W0.d item, Object object) {
        super(0);
        this.e = item;
        this.i = object;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = W0.d.c();
        item.debug("Request \'debounce temporary statistics merge once\' start processing");
        W0.d item2 = this.e;
        Object object = W0.d.d(item2);
        Object object2 = this.i;
        if (object == object2) {
            W0.d item3 = this.e;
            W0.d.l(item3);
            W0.d item4 = this.e;
            W0.d.o(item4, (Object) null);
            W0.d item5 = this.e;
            W0.d.n(item5, (p2.G) null);
            F2.n item6 = W0.d.c();
            item6.debug("Request \'debounce temporary statistics merge once\' processed");
            return;
        }
        F2.n item7 = W0.d.c();
        item7.info("The debounced task \'flush all finished temporary statistics\' is processed recently, do nothing");
    }
}
