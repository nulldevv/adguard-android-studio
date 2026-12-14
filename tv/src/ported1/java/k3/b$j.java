package k3;

/** DatabaseAdapterImpl.kt */
public final class b$j extends kotlin.jvm.internal.r implements B6.a {
    public final k3.b e;
    public final B6.a i;

    public b$j(k3.b item, B6.a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final h3.e a() {
        k3.b item = this.e;
        h3.f item2 = k3.b.J(item);
        p2.a item3 = item2.b();
        boolean flag = item3.a();
        if (flag) {
            B6.a item4 = this.i;
            Object object = item4.invoke();
            h3.e$b item5 = new h3.e$b(object);
            return item5;
        }
        F2.n item6 = k3.b.B();
        item6.warn("System calls are disabled, can\'t execute synchronously the block");
        h3.e$a item7 = h3.e$a.a;
        return item7;
    }

    public Object invoke() {
        h3.e item = this.a();
        return item;
    }
}
