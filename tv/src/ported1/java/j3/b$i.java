package j3;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$i extends kotlin.jvm.internal.r implements B6.a {
    public final j3.b e;
    public final o3.c i;

    public b$i(j3.b item, o3.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        j3.b item = this.e;
        t3.a item2 = ((j3.c) item).x();
        o3.c item3 = this.i;
        return ((o3.a) item2).c(item3);
    }
}
