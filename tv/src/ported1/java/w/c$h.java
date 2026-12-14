package w;

/** DnsFilteringManagerImpl.kt */
public final class c$h extends kotlin.jvm.internal.r implements B6.a {
    public final w.e e;
    public final w.c i;
    public final String j;
    public final long k;

    public c$h(w.e item, w.c item2, String text, long value) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
        this.k = value;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        w.e item = this.e;
        w.c item2 = this.i;
        String text = this.j;
        long value = this.k;
        boolean flag = w.c.O0(item2, text, value);
        item.b(flag);
    }
}
