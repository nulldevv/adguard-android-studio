package L2;

/** DnsProviderDetailsViewModel.kt */
public final class e$c extends kotlin.jvm.internal.r implements t7.a {
    public final L2.e e;

    public e$c(L2.e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        L2.e item = this.e;
        I0.d item2 = L2.e.b(item);
        boolean flag = item2.f0();
        if (flag) {
            L2.e item3 = this.e;
            Integer integer = L2.e.c(item3);
            if (integer == null) {
                return;
            }
            int value = integer.intValue();
            L2.e item4 = this.e;
            I0.d item5 = L2.e.b(item4);
            I0.c item6 = item5.h5();
            if (item6 != null) {
                I0.c$a item7 = item6.h();
                item7.n(false);
                L2.e item8 = this.e;
                I0.d item9 = L2.e.b(item8);
                item9.E7(item6, true);
                L2.e item10 = this.e;
                L2.e.m(item10, value, (w3.c) null, 2, (Object) null);
                return;
            }
            return;
        }
    }
}
