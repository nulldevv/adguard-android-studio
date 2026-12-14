package j3;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
public final class c$m extends kotlin.jvm.internal.r implements B6.a {
    public final j3.c e;
    public final o3.c i;
    public final byte[] j;

    public c$m(j3.c item, o3.c item2, byte[] array) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = array;
    }

    public final Boolean invokeTyped() {
        j3.c item = this.e;
        t3.a item2 = item.x();
        o3.c item3 = this.i;
        byte[] array = this.j;
        boolean flag = ((o3.a) item2).o(item3, array);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
