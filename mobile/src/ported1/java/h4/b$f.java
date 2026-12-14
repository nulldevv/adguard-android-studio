package h4;

/** DatabaseAdapterImpl.kt */
public final class b$f extends kotlin.jvm.internal.r implements t7.a {
    public final h4.b e;
    public final h4.d i;

    public b$f(h4.b item, h4.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        h4.b item = this.e;
        h4.d item2 = this.i;
        boolean flag = h4.b.f(item, item2);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
