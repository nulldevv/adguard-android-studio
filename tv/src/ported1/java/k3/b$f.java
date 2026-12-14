package k3;

/** DatabaseAdapterImpl.kt */
public final class b$f extends kotlin.jvm.internal.r implements B6.a {
    public final k3.b e;
    public final k3.d i;

    public b$f(k3.b item, k3.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        k3.b item = this.e;
        k3.d item2 = this.i;
        boolean flag = k3.b.f(item, item2);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
