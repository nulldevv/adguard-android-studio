package q1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$f extends kotlin.jvm.internal.r implements B6.a {
    public final q1.f e;
    public final k3.d i;
    public final String j;

    public f$f(q1.f item, k3.d item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public final Boolean invokeTyped() {
        q1.f item = this.e;
        k3.a item2 = q1.f.N(item);
        k3.d item3 = this.i;
        String text = this.j;
        boolean flag = item2.K0(item3, text);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
