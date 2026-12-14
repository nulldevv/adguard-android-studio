package j3;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
public final class c$j extends kotlin.jvm.internal.r implements B6.a {
    public final j3.c e;
    public final o3.c i;

    public c$j(j3.c item, o3.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        j3.c item = this.e;
        t3.a item2 = item.x();
        o3.c item3 = this.i;
        return ((o3.a) item2).p(item3);
    }
}
