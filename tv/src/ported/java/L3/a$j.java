package L3;

/** AbstractRecyclerPackager.kt */
public final class a$j extends kotlin.jvm.internal.r implements B6.a {
    public final M3.c e;
    public final L3.n i;

    public a$j(M3.c item, L3.n item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        M3.c item = this.e;
        item.f();
        M3.c item2 = this.e;
        item2.c();
        L3.n item3 = this.i;
        M3.c item4 = this.e;
        java.util.List list = item4.e();
        item3.o(list);
    }
}
