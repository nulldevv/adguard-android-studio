package y;

/** DnsFilteringManagerImpl.kt */
public final class d$a extends kotlin.jvm.internal.r implements t7.a {
    public final y.d e;

    public d$a(y.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        y.d$b item = y.d.c2();
        C3.n item2 = item.a();
        item2.debug("DNS filtering manager is initializing");
        y.d item3 = this.e;
        y.d$d item4 = y.d.O2(item3);
        item4.c();
        y.d$b item5 = y.d.c2();
        C3.n item6 = item5.a();
        item6.debug("DNS filtering manager is initialized");
    }
}
