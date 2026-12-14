package k3;

/** DatabaseAdapterImpl.kt */
public final class b$i extends kotlin.jvm.internal.r implements B6.a {
    public final k3.b e;
    public final String i;

    public b$i(k3.b item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final Boolean invokeTyped() {
        k3.b item = this.e;
        String text = this.i;
        boolean flag = k3.b.m(item, text);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
