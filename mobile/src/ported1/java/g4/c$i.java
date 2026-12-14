package g4;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
public final class c$i extends kotlin.jvm.internal.r implements t7.a {
    public final g4.c e;
    public final l4.e i;

    public c$i(g4.c item, l4.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        g4.c item = this.e;
        q4.a item2 = item.z();
        l4.e item3 = this.i;
        return ((l4.c) item2).p(item3);
    }
}
