package L2;

/** DnsProviderDetailsViewModel.kt */
public final class e$d extends kotlin.jvm.internal.r implements t7.a {
    public final L2.e e;
    public final w3.e i;

    public e$d(L2.e item, w3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        L2.e item = this.e;
        Integer integer = L2.e.c(item);
        if (integer == null) {
            return;
        }
        int value = integer.intValue();
        L2.e item2 = this.e;
        w3.e item3 = this.i;
        w3.c item4 = item3.a();
        L2.e.e(item2, value, item4);
    }
}
