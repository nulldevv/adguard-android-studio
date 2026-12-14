package B1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$g extends kotlin.jvm.internal.r implements t7.a {
    public final B1.f e;
    public final h4.d i;

    public f$g(B1.f item, h4.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        B1.f item = this.e;
        h4.a item2 = B1.f.N(item);
        h4.d item3 = this.i;
        boolean flag = item2.m0(item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
