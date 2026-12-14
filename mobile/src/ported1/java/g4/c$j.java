package g4;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
public final class c$j extends kotlin.jvm.internal.r implements t7.a {
    public final g4.c e;
    public final l4.e i;

    public c$j(g4.c item, l4.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        g4.c item = this.e;
        q4.a item2 = item.z();
        l4.e item3 = this.i;
        return ((l4.c) item2).t(item3);
    }
}
