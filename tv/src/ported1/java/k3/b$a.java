package k3;

/** DatabaseAdapterImpl.kt */
public final class b$a extends kotlin.jvm.internal.r implements B6.a {
    public final k3.b e;

    public b$a(k3.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        k3.b item = this.e;
        item.close();
    }
}
