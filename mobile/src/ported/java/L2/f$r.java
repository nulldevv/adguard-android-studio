package L2;

/** DnsServersViewModel.kt */
public final class f$r extends kotlin.jvm.internal.r implements t7.a {
    public final I3.a e;
    public final L2.f i;

    public f$r(I3.a item, L2.f item2) {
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
        I3.a item = this.e;
        int value = item.d();
        if (value != 10000) {
            L2.f item2 = this.i;
            H3.d item3 = L2.f.h(item2);
            I3.a item4 = this.e;
            L2.f item5 = this.i;
            H3.d item6 = L2.f.h(item5);
            H3.d$c item7 = item6.k();
            I3.e item8 = item3.l(item4, item7);
            if (item8 == null) {
                L2.f item9 = this.i;
                L2.f.B(item9, (w3.c) null, 1, (Object) null);
                return;
            }
            L2.f item10 = this.i;
            y.c item11 = L2.f.g(item10);
            item11.Z9((I3.b) item8);
            L2.f item12 = this.i;
            L2.f.B(item12, (w3.c) null, 1, (Object) null);
            return;
        }
        L2.f item13 = this.i;
        y.c item14 = L2.f.g(item13);
        item14.Z9((I3.b) null);
        L2.f item15 = this.i;
        L2.f.B(item15, (w3.c) null, 1, (Object) null);
    }
}
