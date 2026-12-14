package L2;

/** DnsFilterViewModel.kt */
public final class c$c extends kotlin.jvm.internal.r implements t7.a {
    public final L2.c e;
    public final y.b i;

    public c$c(L2.c item, y.b item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        L2.c item = this.e;
        y.c item2 = L2.c.d(item);
        y.b item3 = this.i;
        o1.b item4 = item2.o9(item3);
        if (item4 == null) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
