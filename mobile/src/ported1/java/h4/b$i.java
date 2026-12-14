package h4;

/** DatabaseAdapterImpl.kt */
public final class b$i extends kotlin.jvm.internal.r implements t7.a {
    public final h4.b e;
    public final String i;

    public b$i(h4.b item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final Boolean invokeTyped() {
        h4.b item = this.e;
        String text = this.i;
        boolean flag = h4.b.n(item, text);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
