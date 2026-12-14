package h4;

/** DatabaseAdapterImpl.kt */
public final class b$j extends kotlin.jvm.internal.r implements t7.a {
    public final h4.b e;
    public final t7.a i;

    public b$j(h4.b item, t7.a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final e4.e a() {
        h4.b item = this.e;
        e4.f item2 = h4.b.K(item);
        m3.a item3 = item2.c();
        boolean flag = item3.a();
        if (flag) {
            t7.a item4 = this.i;
            Object object = item4.invoke();
            e4.e$b item5 = new e4.e$b(object);
            return item5;
        }
        C3.n item6 = h4.b.D();
        item6.warn("System calls are disabled, can\'t execute synchronously the block");
        e4.e$a item7 = e4.e$a.a;
        return item7;
    }

    public Object invoke() {
        e4.e item = this.a();
        return item;
    }
}
