package c1;

/** StatisticsManager.kt */
public final class n$i extends kotlin.jvm.internal.r implements t7.a {
    public final c1.n e;
    public final Object i;

    public n$i(c1.n item, Object object) {
        super(0);
        this.e = item;
        this.i = object;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.n item = c1.n.i();
        item.debug("Request \'debounce temporary statistics merge once\' start processing");
        c1.n item2 = this.e;
        Object object = c1.n.j(item2);
        Object object2 = this.i;
        if (object == object2) {
            c1.n item3 = this.e;
            c1.n.t(item3);
            c1.n item4 = this.e;
            c1.n.w(item4, (Object) null);
            c1.n item5 = this.e;
            c1.n.v(item5, (m3.H) null);
            C3.n item6 = c1.n.i();
            item6.debug("Request \'debounce temporary statistics merge once\' processed");
            return;
        }
        C3.n item7 = c1.n.i();
        item7.info("The debounced task \'flush all finished temporary statistics\' is processed recently, do nothing");
    }
}
