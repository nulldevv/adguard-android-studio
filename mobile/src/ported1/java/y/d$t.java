package y;

/** DnsFilteringManagerImpl.kt */
public final class d$t extends kotlin.jvm.internal.r implements t7.a {
    public final y.i e;
    public final y.d i;
    public final String j;
    public final long k;

    public d$t(y.i item, y.d item2, String text, long value) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
        this.k = value;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        y.i item = this.e;
        y.d item2 = this.i;
        String text = this.j;
        long value = this.k;
        boolean flag = y.d.D(item2, text, value);
        item.b(flag);
    }
}
