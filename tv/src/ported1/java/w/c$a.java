package w;

/** DnsFilteringManagerImpl.kt */
public final class c$a extends kotlin.jvm.internal.r implements B6.a {
    public final w.c e;

    public c$a(w.c item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        w.c$b item = w.c.T1();
        F2.n item2 = item.a();
        item2.debug("DNS filtering manager is initializing");
        w.c item3 = this.e;
        w.c$d item4 = w.c.V1(item3);
        item4.c();
        w.c$b item5 = w.c.T1();
        F2.n item6 = item5.a();
        item6.debug("DNS filtering manager is initialized");
    }
}
