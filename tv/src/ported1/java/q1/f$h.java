package q1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$h extends kotlin.jvm.internal.r implements B6.a {
    public final q1.f e;
    public final String i;

    public f$h(q1.f item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final Boolean invokeTyped() {
        q1.f item = this.e;
        k3.a item2 = q1.f.N(item);
        String text = this.i;
        boolean flag = item2.F0(text);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
