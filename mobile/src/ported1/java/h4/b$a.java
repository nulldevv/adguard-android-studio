package h4;

/** DatabaseAdapterImpl.kt */
public final class b$a extends kotlin.jvm.internal.r implements t7.a {
    public final h4.b e;

    public b$a(h4.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        h4.b item = this.e;
        item.close();
    }
}
