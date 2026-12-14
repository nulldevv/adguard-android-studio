package L2;

/** DnsFilterViewModel.kt */
public final class c$d extends kotlin.jvm.internal.r implements t7.a {
    public final L2.c e;
    public final o1.b i;
    public final int j;
    public final String k;

    public c$d(L2.c item, o1.b item2, int value, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = value;
        this.k = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        L2.c item = this.e;
        y.c item2 = L2.c.d(item);
        o1.b item3 = this.i;
        int value = this.j;
        String text = this.k;
        o1.b item4 = item2.r6(item3, value, text);
        if (item4 == null) {
            return;
        }
        L2.c item5 = this.e;
        L2.c.s(item5, (w3.c) null, 1, (Object) null);
    }
}
