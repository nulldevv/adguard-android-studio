package h4;

/** DatabaseAdapterImpl.kt */
public final class b$k extends kotlin.jvm.internal.r implements t7.a {
    public final h4.b e;
    public final Object i;
    public final t7.a j;

    public b$k(h4.b item, Object object, t7.a item2) {
        super(0);
        this.e = item;
        this.i = object;
        this.j = item2;
    }

    public final Object invoke() {
        h4.b item = this.e;
        e4.f item2 = h4.b.K(item);
        m3.a item3 = item2.c();
        boolean flag = item3.a();
        if (flag) {
            t7.a item4 = this.j;
            return item4.invoke();
        }
        C3.n item5 = h4.b.D();
        item5.warn("System calls are disabled, can\'t execute synchronously the block");
        return this.i;
    }
}
