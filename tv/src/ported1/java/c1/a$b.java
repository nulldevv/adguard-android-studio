package c1;

/** IPv4RoutingSupporter.kt */
public final class a$b extends kotlin.jvm.internal.r implements B6.a {
    public final c1.a e;

    public a$b(c1.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        c1.a item = this.e;
        c1.i item2 = c1.a.b(item);
        c1.a item3 = this.e;
        c1.a$b$a item4 = new c1.a$b$a(item3);
        return item2.g("/system/bin/iptables", (B6.a) item4);
    }
}
