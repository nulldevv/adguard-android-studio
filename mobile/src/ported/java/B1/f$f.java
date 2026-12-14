package B1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$f extends kotlin.jvm.internal.r implements t7.a {
    public final B1.f e;
    public final h4.d i;
    public final String j;

    public f$f(B1.f item, h4.d item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public final Boolean invokeTyped() {
        B1.f item = this.e;
        h4.a item2 = B1.f.N(item);
        h4.d item3 = this.i;
        String text = this.j;
        boolean flag = item2.u0(item3, text);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
