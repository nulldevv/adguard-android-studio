package B1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$c extends kotlin.jvm.internal.r implements t7.a {
    public final B1.f e;
    public final java.util.List i;

    public f$c(B1.f item, java.util.List list) {
        super(0);
        this.e = item;
        this.i = list;
    }

    public final Boolean invokeTyped() {
        B1.f item = this.e;
        h4.a item2 = B1.f.N(item);
        java.util.List list = this.i;
        boolean flag = item2.C0(list);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
