package q1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$e extends kotlin.jvm.internal.r implements B6.a {
    public final q1.f e;
    public final k3.d i;

    public f$e(q1.f item, k3.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        q1.f item = this.e;
        k3.a item2 = q1.f.N(item);
        k3.d item3 = this.i;
        boolean flag = item2.r0(item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
