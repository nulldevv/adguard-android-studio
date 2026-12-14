package B1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$l extends kotlin.jvm.internal.r implements t7.a {
    public final B1.f e;
    public final k4.a i;

    public f$l(B1.f item, k4.a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        B1.f item = this.e;
        h4.a item2 = B1.f.N(item);
        k4.a item3 = this.i;
        boolean flag = item2.N0(item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
