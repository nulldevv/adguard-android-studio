package k3;

/** DatabaseAdapterImpl.kt */
public final class b$k extends kotlin.jvm.internal.r implements B6.a {
    public final k3.b e;
    public final Object i;
    public final B6.a j;

    public b$k(k3.b item, Object object, B6.a item2) {
        super(0);
        this.e = item;
        this.i = object;
        this.j = item2;
    }

    public final Object invoke() {
        k3.b item = this.e;
        h3.f item2 = k3.b.J(item);
        p2.a item3 = item2.b();
        boolean flag = item3.a();
        if (flag) {
            B6.a item4 = this.j;
            return item4.invoke();
        }
        F2.n item5 = k3.b.B();
        item5.warn("System calls are disabled, can\'t execute synchronously the block");
        return this.i;
    }
}
