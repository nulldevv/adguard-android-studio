package i1;

/** IPv4RoutingSupporter.kt */
public final class a$b extends kotlin.jvm.internal.r implements t7.a {
    public final i1.a e;

    public a$b(i1.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        i1.a item = this.e;
        i1.i item2 = i1.a.b(item);
        i1.a item3 = this.e;
        i1.a$b$a item4 = new i1.a$b$a(item3);
        return item2.g("/system/bin/iptables", (t7.a) item4);
    }
}
