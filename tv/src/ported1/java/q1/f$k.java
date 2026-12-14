package q1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$k extends kotlin.jvm.internal.r implements B6.a {
    public final q1.f e;
    public final k3.d i;

    public f$k(q1.f item, k3.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final h3.e a() {
        q1.f item = this.e;
        k3.a item2 = q1.f.N(item);
        k3.d item3 = this.i;
        return item2.t(item3);
    }

    public Object invoke() {
        h3.e item = this.a();
        return item;
    }
}
