package B1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$h extends kotlin.jvm.internal.r implements t7.a {
    public final B1.f e;
    public final String i;

    public f$h(B1.f item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final Boolean invokeTyped() {
        B1.f item = this.e;
        h4.a item2 = B1.f.N(item);
        String text = this.i;
        boolean flag = item2.M0(text);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
