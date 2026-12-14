package q1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$l extends kotlin.jvm.internal.r implements B6.a {
    public final q1.f e;
    public final n3.a i;

    public f$l(q1.f item, n3.a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        q1.f item = this.e;
        k3.a item2 = q1.f.N(item);
        n3.a item3 = this.i;
        boolean flag = item2.l0(item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
