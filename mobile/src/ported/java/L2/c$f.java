package L2;

/** DnsFilterViewModel.kt */
public final class c$f extends kotlin.jvm.internal.r implements t7.a {
    public final L2.c e;
    public final p1.a i;

    public c$f(L2.c item, p1.a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        L2.c item = this.e;
        y.c item2 = L2.c.d(item);
        p1.a item3 = this.i;
        boolean flag = item2.S7(item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
