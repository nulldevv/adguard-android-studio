package y;

/** DnsFilteringManagerImpl.kt */
public final class d$f extends kotlin.jvm.internal.r implements t7.a {
    public final y.d e;
    public final String i;

    public d$f(y.d item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        y.d$b item = y.d.c2();
        C3.n item2 = item.a();
        item2.info("Request \'provide DNS filter info\' received");
        y.d item3 = this.e;
        m3.e item4 = y.d.K1(item3);
        y.d item5 = this.e;
        String text = this.i;
        y.b item6 = item5.ib(text);
        y.c$b item7 = new y.c$b(item6);
        Class type = y.c$b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item4.a((Object) kClass, (Object) item7);
    }
}
