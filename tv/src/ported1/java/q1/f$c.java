package q1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$c extends kotlin.jvm.internal.r implements B6.a {
    public final q1.f e;
    public final java.util.List i;

    public f$c(q1.f item, java.util.List list) {
        super(0);
        this.e = item;
        this.i = list;
    }

    public final Boolean invokeTyped() {
        q1.f item = this.e;
        k3.a item2 = q1.f.N(item);
        java.util.List list = this.i;
        boolean flag = item2.y0(list);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
