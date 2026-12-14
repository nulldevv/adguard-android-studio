package g4;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$j extends kotlin.jvm.internal.r implements t7.a {
    public final g4.b e;
    public final l4.e i;

    public b$j(g4.b item, l4.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        g4.b item = this.e;
        q4.a item2 = ((g4.c) item).z();
        l4.e item3 = this.i;
        return ((l4.c) item2).r(item3);
    }
}
